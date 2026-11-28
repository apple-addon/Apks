package p421uc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class s implements p308oi.q<p135g3.k, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f76676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f76677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f76678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f76679d;

    public s(android.content.Context r1, java.util.ArrayList r2, p506z0.InterfaceC7000t0 r3, p506z0.InterfaceC7000t0 r4) {
            r0 = this;
            r0.<init>()
            r0.f76676a = r1
            r0.f76677b = r2
            r0.f76678c = r3
            r0.f76679d = r4
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(p135g3.k r7, p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
            r6 = this;
            g3.k r7 = (p135g3.k) r7
            r4 = r8
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r9 = (java.lang.Number) r9
            r9.intValue()
            java.lang.String r8 = "$this$Column"
            kotlin.jvm.internal.l.g(r7, r8)
            android.content.Context r7 = r6.f76676a
            r8 = 2132017659(0x7f1401fb, float:1.9673603E38)
            java.lang.String r7 = r7.getString(r8)
            r8 = 0
            p322pc.d0.a(r7, r4, r8)
            java.util.ArrayList r7 = r6.f76677b
            if (r7 != 0) goto L21
            goto L44
        L21:
            z0.t0 r8 = r6.f76678c
            java.lang.Object r8 = r8.getValue()
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            z0.t0 r6 = r6.f76679d
            java.lang.Object r6 = r6.getValue()
            mc.O$d r6 = (mc.O.d) r6
            java.lang.String r6 = r6.f65286c
            java.util.List r0 = p421uc.G.j(r7, r8, r6)
            H0.h r3 = p421uc.C6293a.f76581b
            r1 = 0
            r5 = 24576(0x6000, float:3.4438E-41)
            r2 = 0
            p322pc.c0.a(r0, r1, r2, r3, r4, r5)
        L44:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
