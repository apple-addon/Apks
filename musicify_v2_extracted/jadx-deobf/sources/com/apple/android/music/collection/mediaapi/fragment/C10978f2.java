package com.apple.android.music.collection.mediaapi.fragment;

import android.text.TextUtils;
import com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel;
import com.apple.android.music.common.views.CustomSearchView;
import com.apple.android.music.search.C14662f;
import java.util.HashMap;
import kotlin.jvm.internal.C19981l;
import p083Dh.InterfaceC0875g;
import p230Kh.C3328i;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.f2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10978f2<T, R> implements InterfaceC0875g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SelectPlaylistFragment f40316a;

    public C10978f2(SelectPlaylistFragment selectPlaylistFragment) {
        this.f40316a = selectPlaylistFragment;
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public final Object mo32311apply(Object obj) {
        String str;
        C14662f.a searchQueryEvent = (C14662f.a) obj;
        C19981l.m26525g(searchQueryEvent, "searchQueryEvent");
        HashMap<String, String> map = SelectPlaylistFragment.f40174x;
        String str2 = searchQueryEvent.f50200a;
        C19981l.m26522d(str2);
        int length = str2.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = C19981l.m26526h(str2.charAt(!z10 ? i10 : length), 32) <= 0;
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
        SelectPlaylistFragment selectPlaylistFragment = this.f40316a;
        if (zIsEmpty && (str = selectPlaylistFragment.f40180f) != null && str.length() > 0) {
            if (selectPlaylistFragment.getView() != null) {
                SelectPlaylistViewModel.getRecentAndUserPlaylistFromLibrary$default(selectPlaylistFragment.m15552s1(), null, 1, null);
            } else {
                CustomSearchView customSearchView = selectPlaylistFragment.f40178d;
                if (customSearchView != null) {
                    customSearchView.clearFocus();
                }
            }
        }
        selectPlaylistFragment.f40180f = string;
        selectPlaylistFragment.m15552s1().getRecentAndUserPlaylistFromLibrary(string);
        return C3328i.f11205a;
    }
}
