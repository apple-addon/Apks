package Sb;

/* JADX INFO: renamed from: Sb.t4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2289t4 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f20484b;

    public /* synthetic */ C2289t4(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f20483a = r2
            r0.f20484b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r9, java.lang.Object r10) {
            r8 = this;
            int r0 = r8.f20483a
            switch(r0) {
                case 0: goto L2e;
                default: goto L5;
            }
        L5:
            r6 = r9
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            java.lang.Number r10 = (java.lang.Number) r10
            int r9 = r10.intValue()
            r9 = r9 & 3
            r10 = 2
            if (r9 != r10) goto L1e
            boolean r9 = r6.j()
            if (r9 != 0) goto L1a
            goto L1e
        L1a:
            r6.I()
            goto L2b
        L1e:
            java.lang.Object r8 = r8.f20484b
            r2 = r8
            java.lang.String r2 = (java.lang.String) r2
            r7 = 0
            r1 = 0
            r3 = 0
            r4 = 0
            p014ac.g.a(r1, r2, r3, r4, r6, r7)
        L2b:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L2e:
            z0.n r9 = (p506z0.InterfaceC6988n) r9
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            r10 = r10 & 3
            r0 = 2
            if (r10 != r0) goto L46
            boolean r10 = r9.j()
            if (r10 != 0) goto L42
            goto L46
        L42:
            r9.I()
            goto L57
        L46:
            java.lang.Object r8 = r8.f20484b
            Sb.m4 r8 = (Sb.C2241m4) r8
            H0.h r8 = r8.f20316a
            if (r8 != 0) goto L4f
            goto L57
        L4f:
            r10 = 0
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r8.invoke(r9, r10)
        L57:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
