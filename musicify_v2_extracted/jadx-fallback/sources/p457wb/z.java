package p457wb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class z implements p476xb.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f82296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.String f82297b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends xb.d.b {
        @Override // xb.d.b
        public final java.util.List<p476xb.d> a(com.apple.android.music.storeapi.modelprivate.Response r3) {
                r2 = this;
                java.util.Map r2 = p476xb.e.a(r3)
                r3 = 0
                if (r2 == 0) goto Le
                java.lang.String r0 = "set-auth-token"
                java.lang.Object r2 = r2.get(r0)
                goto Lf
            Le:
                r2 = r3
            Lf:
                boolean r0 = r2 instanceof java.util.Map
                if (r0 == 0) goto L16
                java.util.Map r2 = (java.util.Map) r2
                goto L17
            L16:
                r2 = r3
            L17:
                if (r2 == 0) goto L20
                java.lang.String r0 = "dsid"
                java.lang.Object r0 = r2.get(r0)
                goto L21
            L20:
                r0 = r3
            L21:
                boolean r1 = r0 instanceof java.lang.Long
                if (r1 == 0) goto L28
                java.lang.Long r0 = (java.lang.Long) r0
                goto L29
            L28:
                r0 = r3
            L29:
                if (r2 == 0) goto L32
                java.lang.String r1 = "token"
                java.lang.Object r2 = r2.get(r1)
                goto L33
            L32:
                r2 = r3
            L33:
                boolean r1 = r2 instanceof java.lang.String
                if (r1 == 0) goto L3a
                r3 = r2
                java.lang.String r3 = (java.lang.String) r3
            L3a:
                if (r0 == 0) goto L50
                if (r3 == 0) goto L50
                wb.z r2 = new wb.z
                long r0 = r0.longValue()
                r2.<init>()
                r2.f82296a = r0
                r2.f82297b = r3
                java.util.List r2 = Bd.c.l(r2)
                return r2
            L50:
                bi.x r2 = p042bi.x.f36258a
                return r2
        }
    }

    @Override // p476xb.d
    public final java.lang.Object a(p476xb.a r3, p150gi.c r4) {
            r2 = this;
            lb.b r3 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r3 = r3.a()
            long r0 = r2.f82296a
            com.apple.android.music.storeapi.model.Account r3 = r3.account(r0)
            if (r3 == 0) goto L28
            lb.b r4 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface r4 = r4.f()
            java.lang.String r2 = r2.f82297b
            r3.setxToken(r4, r2)
            lb.b r2 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r2 = r2.a()
            r2.addAccount(r3)
        L28:
            xb.d$a r2 = xb.d.a.Success
            return r2
    }

    @Override // p476xb.d
    public final xb.d.c type() {
            r0 = this;
            xb.d$c r0 = xb.d.c.SetXToken
            return r0
    }
}
