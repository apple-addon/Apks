package p446w0;

/* JADX INFO: renamed from: w0.f1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6402f1 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p446w0.C6472p1 f79128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p446w0.F0 f79129b;

    public C6402f1(p446w0.C6472p1 r1, p446w0.F0 r2) {
            r0 = this;
            r0.<init>()
            r0.f79128a = r1
            r0.f79129b = r2
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r7, java.lang.Integer r8) {
            r6 = this;
            r4 = r7
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r8 = (java.lang.Number) r8
            int r7 = r8.intValue()
            r8 = r7 & 3
            r0 = 2
            r1 = 1
            if (r8 == r0) goto L11
            r8 = r1
            goto L12
        L11:
            r8 = 0
        L12:
            r7 = r7 & r1
            boolean r7 = r4.s(r7, r8)
            if (r7 == 0) goto L48
            O0.i$a r7 = O0.i.a.f14365a
            S.T0 r8 = p446w0.U0.f78633c
            O0.i r0 = S.O0.e(r7, r8)
            w0.p1 r7 = r6.f79128a
            int r1 = r7.a()
            boolean r8 = r4.O(r7)
            java.lang.Object r2 = r4.A()
            if (r8 != 0) goto L35
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r8) goto L3f
        L35:
            K.b0 r2 = new K.b0
            r8 = 11
            r2.<init>(r7, r8)
            r4.t(r2)
        L3f:
            oi.l r2 = (p308oi.l) r2
            w0.F0 r3 = r6.f79129b
            r5 = 6
            p446w0.U0.d(r0, r1, r2, r3, r4, r5)
            goto L4b
        L48:
            r4.I()
        L4b:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
