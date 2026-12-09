package ru.quilikasa.playlistmaker.presentation.library

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.RecyclerView
import org.koin.androidx.viewmodel.ext.android.viewModel
import ru.quilikasa.playlistmaker.R
import ru.quilikasa.playlistmaker.domain.models.Track
import ru.quilikasa.playlistmaker.presentation.player.AudioplayerFragment
import ru.quilikasa.playlistmaker.presentation.search.TrackAdapter

class FavoritesFragment : Fragment() {
    private val viewModel: FavoritesViewModel by viewModel()

    private lateinit var favoritesList: RecyclerView
    private lateinit var tracksAdapter: TrackAdapter
    private lateinit var placeholderView: View

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_favorites, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        favoritesList = view.findViewById(R.id.recyclerView)
        tracksAdapter = TrackAdapter(
            onItemClick = { track ->
                openPlayer(track)
            } )
        favoritesList.adapter = tracksAdapter

        placeholderView = view.findViewById(R.id.emptyPlaceholder)

        viewModel.observeUiState().observe(getViewLifecycleOwner()) {
            when (it) {
                is FavoritesState.Empty -> {
                    placeholderView.visibility = View.VISIBLE
                    favoritesList.visibility = View.GONE
                }
                is FavoritesState.Success -> {
                    tracksAdapter.setTracks(it.tracks)
                    tracksAdapter.notifyDataSetChanged()

                    placeholderView.visibility = View.GONE
                    favoritesList.visibility = View.VISIBLE
                }
            }
        }

        viewModel.getFavorites()
    }

    private fun openPlayer(track: Track) {
        findNavController().navigate(R.id.action_global_to_audioplayerFragment,
            AudioplayerFragment.createArgs(track))
    }
}