package com.apple.android.music.search;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f48836a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f48837b;

        public a(java.lang.String r1, boolean r2) {
                r0 = this;
                r0.<init>()
                r0.f48836a = r1
                r0.f48837b = r2
                return
        }
    }

    public static Xh.b a(androidx.appcompat.widget.SearchView r2) {
            Xh.b r0 = new Xh.b
            r0.<init>()
            com.apple.android.music.search.e r1 = new com.apple.android.music.search.e
            r1.<init>(r0)
            r2.setOnQueryTextListener(r1)
            return r0
    }
}
