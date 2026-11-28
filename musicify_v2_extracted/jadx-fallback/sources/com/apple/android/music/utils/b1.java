package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.ConcurrentHashMap<java.lang.String, android.graphics.Typeface> f51234a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.utils.b1 f51235a = null;

        static {
                com.apple.android.music.utils.b1 r0 = new com.apple.android.music.utils.b1
                r0.<init>()
                com.apple.android.music.utils.b1.a.f51235a = r0
                return
        }
    }

    public b1() {
            r1 = this;
            r1.<init>()
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r1.f51234a = r0
            return
    }

    public static android.graphics.Typeface a(android.content.Context r2, java.lang.String r3) {
            com.apple.android.music.utils.b1 r0 = com.apple.android.music.utils.b1.a.f51235a
            java.util.concurrent.ConcurrentHashMap<java.lang.String, android.graphics.Typeface> r0 = r0.f51234a
            if (r0 == 0) goto L1d
            java.lang.Object r1 = r0.get(r3)
            android.graphics.Typeface r1 = (android.graphics.Typeface) r1
            if (r1 != 0) goto L1c
            android.content.res.AssetManager r2 = r2.getAssets()
            android.graphics.Typeface r2 = android.graphics.Typeface.createFromAsset(r2, r3)
            if (r2 == 0) goto L1b
            r0.put(r3, r2)
        L1b:
            return r2
        L1c:
            return r1
        L1d:
            r2 = 0
            return r2
    }
}
