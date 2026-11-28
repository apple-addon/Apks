package p341qc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class o implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f74243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f74244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ X2.C2704f f74245d;

    public o(int r1, android.content.Context r2, boolean r3, X2.C2704f r4) {
            r0 = this;
            r0.<init>()
            r0.f74242a = r1
            r0.f74243b = r2
            r0.f74244c = r3
            r0.f74245d = r4
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
            r8 = this;
            r5 = r9
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r10 = (java.lang.Number) r10
            int r9 = r10.intValue()
            r9 = r9 & 3
            r10 = 2
            if (r9 != r10) goto L19
            boolean r9 = r5.j()
            if (r9 != 0) goto L15
            goto L19
        L15:
            r5.I()
            goto L44
        L19:
            X2.a r0 = new X2.a
            int r9 = r8.f74242a
            r0.<init>(r9)
            boolean r9 = r8.f74244c
            if (r9 == 0) goto L28
            r9 = 2132017756(0x7f14025c, float:1.96738E38)
            goto L2b
        L28:
            r9 = 2132017757(0x7f14025d, float:1.9673801E38)
        L2b:
            android.content.Context r10 = r8.f74243b
            java.lang.String r1 = r10.getString(r9)
            X2.s$a r9 = X2.s.a.f25535a
            float r10 = p341qc.s.f74263i
            X2.s r2 = p135g3.B.e(r9, r10)
            X2.f r4 = r8.f74245d
            r6 = 32768(0x8000, float:4.5918E-41)
            r7 = 8
            r3 = 0
            X2.D.a(r0, r1, r2, r3, r4, r5, r6, r7)
        L44:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
