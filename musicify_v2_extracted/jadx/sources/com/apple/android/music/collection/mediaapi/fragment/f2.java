package com.apple.android.music.collection.mediaapi.fragment;

import android.text.TextUtils;
import com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel;
import com.apple.android.music.common.views.CustomSearchView;
import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f2<T, R> implements Dh.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SelectPlaylistFragment f39139a;

    public f2(SelectPlaylistFragment selectPlaylistFragment) {
        this.f39139a = selectPlaylistFragment;
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public final Object mo3apply(Object obj) {
        String str;
        com.apple.android.music.search.f.a searchQueryEvent = (com.apple.android.music.search.f.a) obj;
        kotlin.jvm.internal.l.g(searchQueryEvent, "searchQueryEvent");
        HashMap<String, String> map = SelectPlaylistFragment.f38999x;
        String str2 = searchQueryEvent.f48836a;
        kotlin.jvm.internal.l.d(str2);
        int length = str2.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = kotlin.jvm.internal.l.h(str2.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        String string = str2.subSequence(i10, length + 1).toString();
        boolean zIsEmpty = TextUtils.isEmpty(string);
        SelectPlaylistFragment selectPlaylistFragment = this.f39139a;
        if (zIsEmpty && (str = selectPlaylistFragment.f39005f) != null && str.length() > 0) {
            if (selectPlaylistFragment.getView() != null) {
                SelectPlaylistViewModel.getRecentAndUserPlaylistFromLibrary$default(selectPlaylistFragment.s1(), null, 1, null);
            } else {
                CustomSearchView customSearchView = selectPlaylistFragment.f39003d;
                if (customSearchView != null) {
                    customSearchView.clearFocus();
                }
            }
        }
        selectPlaylistFragment.f39005f = string;
        selectPlaylistFragment.s1().getRecentAndUserPlaylistFromLibrary(string);
        return Kh.i.f11080a;
    }
}
