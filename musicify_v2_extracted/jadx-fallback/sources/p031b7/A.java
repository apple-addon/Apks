package p031b7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A<T, R> implements Dh.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p031b7.A<T, R> f35110a = null;

    static {
            b7.A r0 = new b7.A
            r0.<init>()
            p031b7.A.f35110a = r0
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public final java.lang.Object mo3apply(java.lang.Object r4) {
            r3 = this;
            com.apple.android.medialibrary.results.l r4 = (com.apple.android.medialibrary.results.l) r4
            if (r4 == 0) goto L3a
            int r3 = r4.getItemCount()
            if (r3 != 0) goto Lb
            goto L3a
        Lb:
            java.util.LinkedHashMap r3 = p031b7.C3064b.f35243g     // Catch: java.lang.Throwable -> L35
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L35
            r3.<init>()     // Catch: java.lang.Throwable -> L35
            int r0 = r4.getItemCount()     // Catch: java.lang.Throwable -> L35
            r1 = 0
        L17:
            if (r1 >= r0) goto L23
            com.apple.android.music.model.CollectionItemView r2 = r4.getItemAtIndex(r1)     // Catch: java.lang.Throwable -> L35
            r3.add(r2)     // Catch: java.lang.Throwable -> L35
            int r1 = r1 + 1
            goto L17
        L23:
            java.lang.Object r3 = p042bi.v.b0(r3)     // Catch: java.lang.Throwable -> L35
            com.apple.android.music.model.CollectionItemView r3 = (com.apple.android.music.model.CollectionItemView) r3     // Catch: java.lang.Throwable -> L35
            long r0 = r3.getPersistentId()     // Catch: java.lang.Throwable -> L35
            java.lang.Long r3 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L35
            r4.release()
            return r3
        L35:
            r3 = move-exception
            r4.release()
            throw r3
        L3a:
            if (r4 == 0) goto L3f
            r4.release()
        L3f:
            r3 = 0
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            return r3
    }
}
