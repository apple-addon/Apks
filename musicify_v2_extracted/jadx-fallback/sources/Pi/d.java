package Pi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends Pi.f {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final Ei.a0 f15490e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final Ei.a0 f15491f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final Ei.U f15492g0;

    public d(Ei.InterfaceC1072e r14, Ei.a0 r15, Ei.a0 r16, Ei.U r17) {
            r13 = this;
            r12 = r16
            java.lang.String r0 = "ownerDescriptor"
            kotlin.jvm.internal.l.g(r14, r0)
            Fi.g$a$a r2 = Fi.g.a.f4448a
            Ei.B r3 = r15.p()
            Ei.r r4 = r15.getVisibility()
            if (r12 == 0) goto L16
            r0 = 1
        L14:
            r5 = r0
            goto L18
        L16:
            r0 = 0
            goto L14
        L18:
            dj.f r6 = r17.getName()
            Ei.b0 r7 = r15.h()
            Ei.b$a r9 = Ei.InterfaceC1069b.a.DECLARATION
            r11 = 0
            r8 = 0
            r10 = 0
            r0 = r13
            r1 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r13.f15490e0 = r15
            r13.f15491f0 = r12
            r1 = r17
            r13.f15492g0 = r1
            return
    }
}
