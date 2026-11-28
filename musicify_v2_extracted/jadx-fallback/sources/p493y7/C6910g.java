package p493y7;

/* JADX INFO: renamed from: y7.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6910g implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ D7.h f84976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ D7.u f84977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p493y7.F f84978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Sb.C2332z5 f84979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f84980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Sb.B5 f84981f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<p493y7.H, kotlin.Unit> f84982g;

    public C6910g(D7.h r1, D7.u r2, p493y7.F r3, Sb.C2332z5 r4, boolean r5, Sb.B5 r6, p308oi.l<? super p493y7.H, kotlin.Unit> r7) {
            r0 = this;
            r0.<init>()
            r0.f84976a = r1
            r0.f84977b = r2
            r0.f84978c = r3
            r0.f84979d = r4
            r0.f84980e = r5
            r0.f84981f = r6
            r0.f84982g = r7
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r11, java.lang.Integer r12) {
            r10 = this;
            r8 = r11
            z0.n r8 = (p506z0.InterfaceC6988n) r8
            java.lang.Number r12 = (java.lang.Number) r12
            int r11 = r12.intValue()
            r11 = r11 & 3
            r12 = 2
            if (r11 != r12) goto L19
            boolean r11 = r8.j()
            if (r11 != 0) goto L15
            goto L19
        L15:
            r8.I()
            goto L30
        L19:
            Sb.B5 r11 = r10.f84981f
            boolean r6 = r11.a()
            Sb.z5 r4 = r10.f84979d
            r9 = 0
            r0 = 0
            D7.h r1 = r10.f84976a
            D7.u r2 = r10.f84977b
            y7.F r3 = r10.f84978c
            boolean r5 = r10.f84980e
            oi.l<y7.H, kotlin.Unit> r7 = r10.f84982g
            p493y7.E.d(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
        L30:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
