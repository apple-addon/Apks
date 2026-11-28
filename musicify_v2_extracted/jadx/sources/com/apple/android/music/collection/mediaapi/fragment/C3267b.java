package com.apple.android.music.collection.mediaapi.fragment;

import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3267b implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39087b;

    public /* synthetic */ C3267b(Object obj, int i10) {
        this.f39086a = i10;
        this.f39087b = obj;
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(Object obj) {
        Object obj2 = this.f39087b;
        switch (this.f39086a) {
            case 0:
                AddMusicPickerSheetFragment.onCreate$lambda$4((AddMusicPickerSheetFragment) obj2, ((Boolean) obj).booleanValue());
                break;
            case 1:
                PlaylistFragment.r1((PlaylistFragment) obj2, (MediaApiResponse) obj);
                break;
            case 2:
                int i10 = LibraryDetailsPageFragment.f43795w0;
                ((CustomTextButton) obj2).setText((String) obj);
                break;
            default:
                ((com.apple.android.music.player.i1) obj2).f46960f = ((Boolean) obj).booleanValue();
                break;
        }
    }
}
