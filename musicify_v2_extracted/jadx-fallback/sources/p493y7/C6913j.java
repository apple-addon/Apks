package p493y7;

/* JADX INFO: renamed from: y7.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6913j implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ D7.n f84997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O0.i f84998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ D7.u f84999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p493y7.Q f85000d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p493y7.P f85001e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ D7.h f85002f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Sb.C2332z5 f85003g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Sb.B5 f85004h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Sb.A5 f85005j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<p493y7.H, kotlin.Unit> f85006k;

    public C6913j(D7.n r1, O0.i r2, D7.u r3, p493y7.Q r4, p493y7.P r5, D7.h r6, Sb.C2332z5 r7, Sb.B5 r8, Sb.A5 r9, p308oi.l<? super p493y7.H, kotlin.Unit> r10) {
            r0 = this;
            r0.<init>()
            r0.f84997a = r1
            r0.f84998b = r2
            r0.f84999c = r3
            r0.f85000d = r4
            r0.f85001e = r5
            r0.f85002f = r6
            r0.f85003g = r7
            r0.f85004h = r8
            r0.f85005j = r9
            r0.f85006k = r10
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r12, java.lang.Integer r13) {
            r11 = this;
            r9 = r12
            z0.n r9 = (p506z0.InterfaceC6988n) r9
            java.lang.Number r13 = (java.lang.Number) r13
            int r12 = r13.intValue()
            r12 = r12 & 3
            r13 = 2
            if (r12 != r13) goto L19
            boolean r12 = r9.j()
            if (r12 != 0) goto L15
            goto L19
        L15:
            r9.I()
            goto L5a
        L19:
            D7.n r12 = r11.f84997a
            y7.P r3 = r11.f85001e
            y7.Q r2 = r11.f85000d
            boolean r12 = r12.f2720j
            if (r12 == 0) goto L3f
            r12 = 1130859492(0x43678be4, float:231.54645)
            r9.P(r12)
            Sb.B5 r6 = r11.f85004h
            r10 = 0
            O0.i r0 = r11.f84998b
            D7.u r1 = r11.f84999c
            D7.h r4 = r11.f85002f
            Sb.z5 r5 = r11.f85003g
            Sb.A5 r7 = r11.f85005j
            oi.l<y7.H, kotlin.Unit> r8 = r11.f85006k
            p493y7.C6911h.b(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r9.J()
            goto L5a
        L3f:
            r12 = 1131246093(0x436d720d, float:237.44551)
            r9.P(r12)
            Sb.B5 r6 = r11.f85004h
            r10 = 0
            O0.i r0 = r11.f84998b
            D7.u r1 = r11.f84999c
            D7.h r4 = r11.f85002f
            Sb.z5 r5 = r11.f85003g
            Sb.A5 r7 = r11.f85005j
            oi.l<y7.H, kotlin.Unit> r8 = r11.f85006k
            p493y7.E.b(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r9.J()
        L5a:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
