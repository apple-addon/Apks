package p297o7;

import android.view.View;
import androidx.lifecycle.C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface J {
    boolean didUserChangePlaylistVisibility();

    void editPlaylistSelectItem(int i10, boolean z10);

    int getDecorViewHorizontalPadding();

    C lifecycleOwner();

    void openKeyboardForTitle(View view);

    void setOnCustomImageClick();

    void setUserChangedPlaylistVisibility(boolean z10);

    void startAddMusicMode();

    void titleWasChanged(String str);
}
