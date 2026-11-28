package com.apple.android.music.collection.mediaapi.fragment;

import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.player.AbstractC13826i1;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C10959b implements InterfaceC9141K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40262a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40263b;

    public /* synthetic */ C10959b(Object obj, int i10) {
        this.f40262a = i10;
        this.f40263b = obj;
    }

    @Override // androidx.lifecycle.InterfaceC9141K
    public final void onChanged(Object obj) {
        Object obj2 = this.f40263b;
        switch (this.f40262a) {
            case 0:
                AddMusicPickerSheetFragment.onCreate$lambda$4((AddMusicPickerSheetFragment) obj2, ((Boolean) obj).booleanValue());
                break;
            case 1:
                PlaylistFragment.m15527r1((PlaylistFragment) obj2, (MediaApiResponse) obj);
                break;
            case 2:
                int i10 = LibraryDetailsPageFragment.f45021w0;
                ((CustomTextButton) obj2).setText((String) obj);
                break;
            default:
                ((AbstractC13826i1) obj2).f48234f = ((Boolean) obj).booleanValue();
                break;
        }
    }
}
