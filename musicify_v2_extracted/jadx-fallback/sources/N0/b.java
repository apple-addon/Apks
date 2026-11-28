package N0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f12644a;

    public b() {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f12644a = r0
            return
    }

    public final boolean a(int r8, p506z0.C6954a0 r9, java.lang.Object r10) {
            r7 = this;
            java.util.ArrayList<java.lang.Object> r0 = r9.f85996a
            r1 = 1
            r2 = 0
            if (r0 != 0) goto Lb
            r10 = 0
            r7.b(r8, r9, r10)
            return r1
        Lb:
            int r3 = r0.size()
            r4 = r2
        L10:
            if (r4 >= r3) goto L50
            java.lang.Object r5 = r0.get(r4)
            boolean r6 = r5 instanceof p506z0.C6953a
            if (r6 == 0) goto L24
            boolean r6 = kotlin.jvm.internal.l.c(r5, r10)
            if (r6 == 0) goto L35
            r7.b(r2, r9, r5)
            return r1
        L24:
            boolean r6 = r5 instanceof p506z0.C6954a0
            if (r6 == 0) goto L38
            r6 = r5
            z0.a0 r6 = (p506z0.C6954a0) r6
            boolean r6 = r7.a(r8, r6, r10)
            if (r6 == 0) goto L35
            r7.b(r2, r9, r5)
            return r1
        L35:
            int r4 = r4 + 1
            goto L10
        L38:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Unexpected child source info "
            r8.<init>(r9)
            r8.append(r5)
            java.lang.String r8 = r8.toString()
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L50:
            return r2
    }

    public final void b(int r1, p506z0.C6954a0 r2, java.lang.Object r3) {
            r0 = this;
            N0.d r2 = new N0.d
            r3 = 0
            r2.<init>(r1, r3, r3)
            java.util.ArrayList r0 = r0.f12644a
            r0.add(r2)
            return
    }

    public final void c(int r2, java.lang.Object r3, p506z0.C6954a0 r4, java.lang.Object r5) {
            r1 = this;
            if (r4 != 0) goto Lb
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            boolean r3 = kotlin.jvm.internal.l.c(r3, r0)
            if (r3 != 0) goto Lb
            goto L19
        Lb:
            if (r5 == 0) goto L1a
            if (r4 != 0) goto L10
            goto L1a
        L10:
            boolean r3 = r1.a(r2, r4, r5)
            if (r3 != 0) goto L19
            r1.b(r2, r4, r5)
        L19:
            return
        L1a:
            r3 = 0
            r1.b(r2, r4, r3)
            return
    }
}
