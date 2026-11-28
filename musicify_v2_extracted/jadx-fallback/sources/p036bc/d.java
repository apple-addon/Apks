package p036bc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p446w0.C6464o0 f35673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0.h f35674b;

    public d(p446w0.C6464o0 r1, H0.h r2) {
            r0 = this;
            r0.<init>()
            r0.f35673a = r1
            r0.f35674b = r2
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r7, java.lang.Integer r8) {
            r6 = this;
            r4 = r7
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r8 = (java.lang.Number) r8
            int r7 = r8.intValue()
            r7 = r7 & 3
            r8 = 2
            if (r7 != r8) goto L19
            boolean r7 = r4.j()
            if (r7 != 0) goto L15
            goto L19
        L15:
            r4.I()
            goto L31
        L19:
            bc.c r7 = new bc.c
            H0.h r8 = r6.f35674b
            r7.<init>(r8)
            r8 = -435702183(0xffffffffe607b659, float:-1.602208E23)
            r0 = 1
            H0.h r3 = H0.i.c(r8, r0, r7, r4)
            w0.o0 r0 = r6.f35673a
            r5 = 3072(0xc00, float:4.305E-42)
            r1 = 0
            r2 = 0
            p446w0.Z1.b(r0, r1, r2, r3, r4, r5)
        L31:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
