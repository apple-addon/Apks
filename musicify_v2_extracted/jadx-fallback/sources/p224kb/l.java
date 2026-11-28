package p224kb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class l {
    static {
            return
    }

    public static final com.google.gson.Gson a(java.lang.String r2) {
            int r0 = r2.hashCode()
            r1 = -1097452282(0xffffffffbe963506, float:-0.2933733)
            if (r0 == r1) goto L30
            r1 = -309474065(0xffffffffed8dccef, float:-5.485642E27)
            if (r0 == r1) goto L1d
            r1 = 1446723572(0x563b3ff4, float:5.1470838E13)
            if (r0 == r1) goto L14
            goto L38
        L14:
            java.lang.String r0 = "playlist-product"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L26
            goto L38
        L1d:
            java.lang.String r0 = "product"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L26
            goto L38
        L26:
            com.google.gson.Gson r2 = com.apple.android.music.model.serialization.GsonFactory.createProductGson()
            java.lang.String r0 = "createProductGson(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            return r2
        L30:
            java.lang.String r0 = "lockup"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L42
        L38:
            com.google.gson.Gson r2 = com.apple.android.music.model.serialization.GsonFactory.createGson()
            java.lang.String r0 = "createGson(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            return r2
        L42:
            com.google.gson.Gson r2 = com.apple.android.music.model.serialization.GsonFactory.createLockupGson()
            java.lang.String r0 = "createLockupGson(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            return r2
    }

    public static final Mh.a b(java.util.Collection r2) {
            java.lang.String r0 = "itemIds"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 6
            r1 = 0
            Mh.a r2 = c(r2, r1, r0)
            return r2
    }

    public static Mh.a c(java.util.Collection r0, java.lang.String r1, int r2) {
            r2 = r2 & 2
            if (r2 == 0) goto L6
            java.lang.String r1 = "lockup"
        L6:
            com.apple.android.music.library2.j r2 = new com.apple.android.music.library2.j
            r2.<init>(r0, r1)
            Mh.a r0 = new Mh.a
            r0.<init>(r2)
            return r0
    }
}
