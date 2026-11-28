package com.apple.android.music.search;

import androidx.appcompat.widget.SearchView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f48836a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f48837b;

        public a(String str, boolean z10) {
            this.f48836a = str;
            this.f48837b = z10;
        }
    }

    public static Xh.b a(SearchView searchView) {
        Xh.b bVar = new Xh.b();
        searchView.setOnQueryTextListener(new e(bVar));
        return bVar;
    }
}
