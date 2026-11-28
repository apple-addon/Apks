package com.apple.android.music.search;

import androidx.appcompat.widget.SearchView;
import p494Xh.C7846b;

/* JADX INFO: renamed from: com.apple.android.music.search.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14662f {

    /* JADX INFO: renamed from: com.apple.android.music.search.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f50200a;

        /* JADX INFO: renamed from: b */
        public final boolean f50201b;

        public a(String str, boolean z10) {
            this.f50200a = str;
            this.f50201b = z10;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C7846b m18874a(SearchView searchView) {
        C7846b c7846b = new C7846b();
        searchView.setOnQueryTextListener(new C14661e(c7846b));
        return c7846b;
    }
}
