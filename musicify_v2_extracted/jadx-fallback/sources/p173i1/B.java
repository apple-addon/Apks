package p173i1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p291o1.E f59419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p173i1.C5049f f59420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p173i1.y f59421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p291o1.C5585u f59422d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f59423e;

    public B(p291o1.E r2) {
            r1 = this;
            r1.<init>()
            r1.f59419a = r2
            i1.f r0 = new i1.f
            o1.b0 r2 = r2.f66494i0
            o1.v r2 = r2.f66677c
            r0.<init>(r2)
            r1.f59420b = r0
            i1.y r2 = new i1.y
            r2.<init>()
            r1.f59421c = r2
            o1.u r2 = new o1.u
            r2.<init>()
            r1.f59422d = r2
            return
    }

    public final int a(p173i1.z r18, androidx.compose.ui.platform.a r19, boolean r20) {
            r17 = this;
            r1 = r17
            r0 = 1
            o1.u r2 = r1.f59422d
            boolean r3 = r1.f59423e
            r4 = 0
            if (r3 == 0) goto Lb
            return r4
        Lb:
            r1.f59423e = r0     // Catch: java.lang.Throwable -> L33
            i1.y r3 = r1.f59421c     // Catch: java.lang.Throwable -> L33
            r5 = r18
            r6 = r19
            i1.j r3 = r3.a(r5, r6)     // Catch: java.lang.Throwable -> L33
            F.u<i1.x> r5 = r3.f59497a
            int r6 = r5.k()     // Catch: java.lang.Throwable -> L33
            r7 = r4
        L1e:
            if (r7 >= r6) goto L36
            java.lang.Object r8 = r5.l(r7)     // Catch: java.lang.Throwable -> L33
            i1.x r8 = (p173i1.x) r8     // Catch: java.lang.Throwable -> L33
            boolean r9 = r8.f59534d     // Catch: java.lang.Throwable -> L33
            if (r9 != 0) goto L31
            boolean r8 = r8.f59538h     // Catch: java.lang.Throwable -> L33
            if (r8 == 0) goto L2f
            goto L31
        L2f:
            int r7 = r7 + r0
            goto L1e
        L31:
            r6 = r4
            goto L37
        L33:
            r0 = move-exception
            goto Lc3
        L36:
            r6 = r0
        L37:
            int r7 = r5.k()     // Catch: java.lang.Throwable -> L33
            r8 = r4
        L3c:
            i1.f r9 = r1.f59420b
            if (r8 >= r7) goto L73
            java.lang.Object r10 = r5.l(r8)     // Catch: java.lang.Throwable -> L33
            i1.x r10 = (p173i1.x) r10     // Catch: java.lang.Throwable -> L33
            if (r6 != 0) goto L4e
            boolean r11 = Oc.c.e(r10)     // Catch: java.lang.Throwable -> L33
            if (r11 == 0) goto L71
        L4e:
            o1.E r11 = r1.f59419a     // Catch: java.lang.Throwable -> L33
            long r12 = r10.f59533c     // Catch: java.lang.Throwable -> L33
            o1.u r14 = r1.f59422d     // Catch: java.lang.Throwable -> L33
            int r15 = r10.f59539i     // Catch: java.lang.Throwable -> L33
            o1.E$c r16 = p291o1.E.f66463u0     // Catch: java.lang.Throwable -> L33
            r16 = 1
            r11.L(r12, r14, r15, r16)     // Catch: java.lang.Throwable -> L33
            F.H<java.lang.Object> r11 = r2.f66798a     // Catch: java.lang.Throwable -> L33
            boolean r11 = r11.d()     // Catch: java.lang.Throwable -> L33
            if (r11 != 0) goto L71
            long r11 = r10.f59531a     // Catch: java.lang.Throwable -> L33
            boolean r10 = Oc.c.e(r10)     // Catch: java.lang.Throwable -> L33
            r9.a(r11, r2, r10)     // Catch: java.lang.Throwable -> L33
            r2.clear()     // Catch: java.lang.Throwable -> L33
        L71:
            int r8 = r8 + r0
            goto L3c
        L73:
            r2 = r20
            boolean r2 = r9.b(r3, r2)     // Catch: java.lang.Throwable -> L33
            boolean r3 = r3.f59499c     // Catch: java.lang.Throwable -> L33
            if (r3 == 0) goto L7f
        L7d:
            r3 = r4
            goto La2
        L7f:
            int r3 = r5.k()     // Catch: java.lang.Throwable -> L33
            r6 = r4
        L84:
            if (r6 >= r3) goto L7d
            java.lang.Object r7 = r5.l(r6)     // Catch: java.lang.Throwable -> L33
            i1.x r7 = (p173i1.x) r7     // Catch: java.lang.Throwable -> L33
            long r8 = Oc.c.m(r7, r0)     // Catch: java.lang.Throwable -> L33
            r10 = 0
            boolean r8 = U0.c.b(r8, r10)     // Catch: java.lang.Throwable -> L33
            if (r8 != 0) goto La0
            boolean r7 = r7.b()     // Catch: java.lang.Throwable -> L33
            if (r7 == 0) goto La0
            r3 = r0
            goto La2
        La0:
            int r6 = r6 + r0
            goto L84
        La2:
            int r6 = r5.k()     // Catch: java.lang.Throwable -> L33
            r7 = r4
        La7:
            if (r7 >= r6) goto Lb9
            java.lang.Object r8 = r5.l(r7)     // Catch: java.lang.Throwable -> L33
            i1.x r8 = (p173i1.x) r8     // Catch: java.lang.Throwable -> L33
            boolean r8 = r8.b()     // Catch: java.lang.Throwable -> L33
            if (r8 == 0) goto Lb7
            r5 = r0
            goto Lba
        Lb7:
            int r7 = r7 + r0
            goto La7
        Lb9:
            r5 = r4
        Lba:
            int r0 = r3 << 1
            r0 = r0 | r2
            int r2 = r5 << 2
            r0 = r0 | r2
            r1.f59423e = r4
            return r0
        Lc3:
            r1.f59423e = r4
            throw r0
    }
}
