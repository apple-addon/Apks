package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class T0 implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Sb.B3<p200j8.C> f62174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<p200j8.C, kotlin.Unit> f62175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.concerts.ConcertHubLocationPickerFragment.d f62176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ N8.q f62177d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f62178e;

    public T0(Sb.B3 r1, p308oi.l r2, com.apple.android.music.concerts.ConcertHubLocationPickerFragment.d r3, N8.q r4, float r5) {
            r0 = this;
            r0.<init>()
            r0.f62174a = r1
            r0.f62175b = r2
            r0.f62176c = r3
            r0.f62177d = r4
            r0.f62178e = r5
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r7, p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
            r6 = this;
            U.d r7 = (U.InterfaceC2404d) r7
            r4 = r8
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r9 = (java.lang.Number) r9
            int r8 = r9.intValue()
            java.lang.String r9 = "$this$item"
            kotlin.jvm.internal.l.g(r7, r9)
            r7 = r8 & 17
            r8 = 16
            if (r7 != r8) goto L21
            boolean r7 = r4.j()
            if (r7 != 0) goto L1d
            goto L21
        L1d:
            r4.I()
            goto L57
        L21:
            r7 = 375050492(0x165ad0fc, float:1.7675844E-25)
            r4.P(r7)
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$d r7 = r6.f62176c
            boolean r8 = r4.O(r7)
            N8.q r9 = r6.f62177d
            boolean r0 = r4.C(r9)
            r8 = r8 | r0
            java.lang.Object r0 = r4.A()
            if (r8 != 0) goto L3e
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r8) goto L47
        L3e:
            c9.b r0 = new c9.b
            r8 = 2
            r0.<init>(r7, r8, r9)
            r4.t(r0)
        L47:
            r2 = r0
            oi.a r2 = (p308oi.a) r2
            r4.J()
            float r3 = r6.f62178e
            r5 = 0
            Sb.B3<j8.C> r0 = r6.f62174a
            oi.l<j8.C, kotlin.Unit> r1 = r6.f62175b
            p221k8.C5211n1.a(r0, r1, r2, r3, r4, r5)
        L57:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
