package p476xb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    public static final java.util.Map<java.lang.String, java.lang.Object> a(com.apple.android.music.storeapi.modelprivate.Response r3) {
            java.io.InputStream r0 = r3.getBodyStream()
            com.apple.android.music.storeapi.modelprivate.Response$Companion r1 = com.apple.android.music.storeapi.modelprivate.Response.Companion
            java.io.ByteArrayInputStream r1 = r1.getEmptyStream()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L4d
            byte[] r0 = r3.getBody()
            int r0 = r0.length
            if (r0 != 0) goto L4d
            java.lang.String r0 = r3.contentType()
            if (r0 == 0) goto L4d
            java.lang.String r1 = "xml"
            r2 = 0
            boolean r1 = Gj.A.F(r0, r1, r2)
            if (r1 != 0) goto L36
            java.lang.String r1 = "json"
            boolean r1 = Gj.A.F(r0, r1, r2)
            if (r1 != 0) goto L36
            java.lang.String r1 = "plist"
            boolean r0 = Gj.A.F(r0, r1, r2)
            if (r0 == 0) goto L4d
        L36:
            java.io.InputStream r0 = r3.getBodyStream()
            byte[] r0 = F3.m.G(r0)
            r3.setBody(r0)
            java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream
            byte[] r1 = r3.getBody()
            r0.<init>(r1)
            r3.setBodyStream(r0)
        L4d:
            java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream
            byte[] r3 = r3.getBody()
            r0.<init>(r3)
            java.util.Map r3 = Pb.e.e(r0)     // Catch: java.lang.Exception -> L5b
            return r3
        L5b:
            java.util.List<xb.d$b> r3 = p476xb.h.f83749a
            java.util.List<xb.d$b> r3 = p476xb.h.f83749a
            r3 = 0
            return r3
    }
}
