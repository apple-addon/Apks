package Si;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Si.d f20661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ei.g0 f20662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Si.a f20663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p426uj.Y f20664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Ui.j f20665e;

    public c(Si.d r1, Ei.g0 r2, Si.a r3, p426uj.Y r4, Ui.j r5) {
            r0 = this;
            r0.<init>()
            r0.f20661a = r1
            r0.f20662b = r2
            r0.f20663c = r3
            r0.f20664d = r4
            r0.f20665e = r5
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r14 = this;
            Si.d r0 = r14.f20661a
            uj.c0 r0 = r0.f20669d
            uj.Y r1 = r14.f20664d
            Ei.h r1 = r1.d()
            if (r1 == 0) goto L12
            uj.H r1 = r1.m()
        L10:
            r6 = r1
            goto L14
        L12:
            r1 = 0
            goto L10
        L14:
            Si.a r2 = r14.f20663c
            r4 = 0
            r7 = 31
            r3 = 0
            r5 = 0
            Si.a r8 = Si.a.a(r2, r3, r4, r5, r6, r7)
            Ui.j r1 = r14.f20665e
            boolean r10 = r1.n()
            r9 = 0
            r13 = 59
            r11 = 0
            r12 = 0
            Si.a r1 = Si.a.a(r8, r9, r10, r11, r12, r13)
            Ei.g0 r14 = r14.f20662b
            uj.z r14 = r0.b(r14, r1)
            return r14
    }
}
