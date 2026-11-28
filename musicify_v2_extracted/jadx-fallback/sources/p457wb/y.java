package p457wb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class y implements p476xb.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f82295a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends xb.d.b {
        @Override // xb.d.b
        public final java.util.List<p476xb.d> a(com.apple.android.music.storeapi.modelprivate.Response r5) {
                r4 = this;
                com.apple.android.music.storeapi.modelprivate.Headers r4 = r5.getHeaders()
                java.util.Iterator r4 = r4.iterator()
            L8:
                boolean r5 = r4.hasNext()
                r0 = 0
                if (r5 == 0) goto L26
                java.lang.Object r5 = r4.next()
                r1 = r5
                kotlin.Pair r1 = (kotlin.Pair) r1
                java.lang.Object r1 = r1.getFirst()
                java.lang.String r1 = (java.lang.String) r1
                java.lang.String r2 = "X-Set-Apple-Store-Front"
                r3 = 1
                boolean r1 = Gj.w.y(r1, r2, r3)
                if (r1 == 0) goto L8
                goto L27
            L26:
                r5 = r0
            L27:
                kotlin.Pair r5 = (kotlin.Pair) r5
                if (r5 == 0) goto L42
                java.lang.Object r4 = r5.getSecond()
                boolean r5 = r4 instanceof java.lang.String
                if (r5 == 0) goto L36
                r0 = r4
                java.lang.String r0 = (java.lang.String) r0
            L36:
                if (r0 == 0) goto L42
                wb.y r4 = new wb.y
                r4.<init>(r0)
                java.util.List r4 = Bd.c.l(r4)
                return r4
            L42:
                bi.x r4 = p042bi.x.f36258a
                return r4
        }
    }

    public y(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f82295a = r1
            return
    }

    @Override // p476xb.d
    public final java.lang.Object a(p476xb.a r1, p150gi.c r2) {
            r0 = this;
            lb.b r1 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface r1 = r1.f()
            java.lang.String r0 = r0.f82295a
            java.lang.String r2 = "StoreFrontIdentifier"
            r1.setValueForKey(r2, r0)
            lb.b r1 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r1 = r1.a()
            com.apple.android.music.storeapi.model.Account r1 = r1.activeAccount()
            if (r1 == 0) goto L2b
            r1.setStoreFront(r0)
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
            r0.addAccount(r1)
        L2b:
            jb.i r0 = p203jb.i.f61050a
            r0.getClass()
            p203jb.i.a()
            xb.d$a r0 = xb.d.a.Success
            return r0
    }

    @Override // p476xb.d
    public final xb.d.c type() {
            r0 = this;
            xb.d$c r0 = xb.d.c.SetStoreFront
            return r0
    }
}
