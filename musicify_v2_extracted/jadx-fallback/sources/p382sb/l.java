package p382sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class l implements jk.v {
    @Override // jk.v
    public final jk.D a(ok.f r5) {
            r4 = this;
            jk.A r4 = r5.f67438e
            java.util.Map<java.lang.Class<?>, java.lang.Object> r0 = r4.f61282e
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            java.lang.Object r0 = r0.get(r1)
            java.lang.Object r0 = r1.cast(r0)
            boolean r1 = r0 instanceof com.apple.android.music.storeapi.modelprivate.Request
            r2 = 0
            if (r1 == 0) goto L16
            com.apple.android.music.storeapi.modelprivate.Request r0 = (com.apple.android.music.storeapi.modelprivate.Request) r0
            goto L17
        L16:
            r0 = r2
        L17:
            if (r0 == 0) goto L22
            int r1 = r0.getReadTimeout()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L23
        L22:
            r1 = r2
        L23:
            if (r0 == 0) goto L2e
            int r3 = r0.getWriteTimeout()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L2f
        L2e:
            r3 = r2
        L2f:
            if (r0 == 0) goto L39
            int r0 = r0.getConnectTimeout()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L39:
            if (r1 == 0) goto L48
            int r0 = r1.intValue()
            if (r0 <= 0) goto L48
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.MILLISECONDS
            ok.f r0 = r5.a(r0)
            goto L49
        L48:
            r0 = r5
        L49:
            if (r3 == 0) goto L57
            int r1 = r3.intValue()
            if (r1 <= 0) goto L57
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            ok.f r0 = r5.c(r1)
        L57:
            if (r2 == 0) goto L65
            int r1 = r2.intValue()
            if (r1 <= 0) goto L65
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            ok.f r0 = r5.d(r1)
        L65:
            jk.D r4 = r0.b(r4)
            return r4
    }
}
