package p457wb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class s implements p476xb.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f82283a;

    public s(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f82283a = r1
            return
    }

    @Override // p476xb.d
    public final java.lang.Object a(p476xb.a r2, p150gi.c r3) {
            r1 = this;
            lb.a r2 = Oc.c.h()
            r2.e()
            java.lang.String r1 = r1.f82283a
            com.apple.android.music.viewmodel.SingleLiveEventObservable<G7.a> r2 = com.apple.android.music.utils.StoreListener.f51171a
            G7.a r2 = new G7.a
            r3 = 14
            r0 = 0
            r2.<init>(r3, r1, r0)
            com.apple.android.music.utils.StoreListener.b(r2)
            xb.d$a r1 = xb.d.a.Success
            return r1
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            r2 = 1
            return r2
        L4:
            if (r3 == 0) goto Lb
            java.lang.Class r0 = r3.getClass()
            goto Lc
        Lb:
            r0 = 0
        Lc:
            java.lang.Class<wb.s> r1 = p457wb.s.class
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L16
            r2 = 0
            return r2
        L16:
            java.lang.String r0 = "null cannot be cast to non-null type com.apple.android.music.storeapi.protocolactions.OpenUrlAction"
            kotlin.jvm.internal.l.e(r3, r0)
            wb.s r3 = (p457wb.s) r3
            java.lang.String r2 = r2.f82283a
            java.lang.String r3 = r3.f82283a
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            return r2
    }

    public final int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.f82283a
            int r0 = r0.hashCode()
            return r0
    }

    @Override // p476xb.d
    public final xb.d.c type() {
            r0 = this;
            xb.d$c r0 = xb.d.c.OpenURL
            return r0
    }
}
