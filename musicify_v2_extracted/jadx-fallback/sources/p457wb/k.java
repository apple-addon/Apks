package p457wb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class k implements p476xb.d {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends xb.d.b {
        @Override // xb.d.b
        public final java.util.List<p476xb.d> a(com.apple.android.music.storeapi.modelprivate.Response r2) {
                r1 = this;
                int r1 = r2.getStatusCode()
                r0 = 403(0x193, float:5.65E-43)
                if (r1 != r0) goto L27
                com.apple.android.music.storeapi.modelprivate.Headers r1 = r2.getHeaders()
                java.lang.String r2 = "x-apple-fpdiaction"
                java.lang.String r1 = r1.get(r2)
                if (r1 == 0) goto L27
                java.lang.String r2 = "RP"
                boolean r1 = r1.equalsIgnoreCase(r2)
                r2 = 1
                if (r1 != r2) goto L27
                wb.k r1 = new wb.k
                r1.<init>()
                java.util.List r1 = Bd.c.l(r1)
                return r1
            L27:
                bi.x r1 = p042bi.x.f36258a
                return r1
        }
    }

    @Override // p476xb.d
    public final java.lang.Object a(p476xb.a r1, p150gi.c r2) {
            r0 = this;
            int r0 = r1.f83731c
            com.apple.android.music.storeapi.modelprivate.Request r0 = r1.f83729a
            android.net.Uri r2 = r0.getUri()
            java.util.Objects.toString(r2)
            lb.b r2 = D1.v.e()
            lb.b$b r2 = r2.h()
            ob.b r2 = r2.f64314e
            r2.close()
            lb.b r2 = D1.v.e()
            lb.b$b r2 = r2.h()
            ob.b r2 = r2.f64313d
            r2.close()
            com.apple.android.music.storeapi.modelprivate.Headers r0 = r0.getHeaders()
            java.lang.Integer r2 = new java.lang.Integer
            int r1 = r1.f83731c
            r2.<init>(r1)
            java.lang.String r1 = "X-Apple-FPDIRetryCount"
            r0.set(r1, r2)
            xb.d$a r0 = xb.d.a.ReExecute
            return r0
    }

    @Override // p476xb.d
    public final xb.d.c type() {
            r0 = this;
            xb.d$c r0 = xb.d.c.FpdiExpiredSession
            return r0
    }
}
