package R0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements android.view.View.OnDragListener, R0.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final R0.h f16285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F.C1094b<R0.k> f16286b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final R0.a f16287c;

    public b(androidx.compose.ui.platform.a.f r3) {
            r2 = this;
            r2.<init>()
            R0.h r3 = new R0.h
            r0 = 0
            r1 = 3
            r3.<init>(r0, r1)
            r2.f16285a = r3
            F.b r3 = new F.b
            r3.<init>(r0)
            r2.f16286b = r3
            R0.a r3 = new R0.a
            r3.<init>(r2)
            r2.f16287c = r3
            return
    }

    @Override // R0.e
    public final void a(R0.h r1) {
            r0 = this;
            F.b<R0.k> r0 = r0.f16286b
            r0.add(r1)
            return
    }

    @Override // R0.e
    public final boolean b(R0.h r1) {
            r0 = this;
            F.b<R0.k> r0 = r0.f16286b
            boolean r0 = r0.contains(r1)
            return r0
    }

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(android.view.View r5, android.view.DragEvent r6) {
            r4 = this;
            R0.d r5 = new R0.d
            r5.<init>(r6)
            int r6 = r6.getAction()
            F.b<R0.k> r0 = r4.f16286b
            r1 = 0
            R0.h r4 = r4.f16285a
            switch(r6) {
                case 1: goto L2a;
                case 2: goto L26;
                case 3: goto L21;
                case 4: goto L1a;
                case 5: goto L16;
                case 6: goto L12;
                default: goto L11;
            }
        L11:
            return r1
        L12:
            r4.t1(r5)
            return r1
        L16:
            r4.z1(r5)
            return r1
        L1a:
            r4.B0(r5)
            r0.clear()
            return r1
        L21:
            boolean r4 = r4.Q(r5)
            return r4
        L26:
            r4.A0(r5)
            return r1
        L2a:
            r4.getClass()
            kotlin.jvm.internal.B r6 = new kotlin.jvm.internal.B
            r6.<init>()
            R0.g r1 = new R0.g
            r1.<init>(r5, r4, r6)
            java.lang.Object r2 = r1.invoke(r4)
            o1.K0 r3 = p291o1.K0.ContinueTraversal
            if (r2 == r3) goto L40
            goto L43
        L40:
            R6.b.l(r4, r1)
        L43:
            boolean r4 = r6.f62965a
            r0.getClass()
            F.b$a r6 = new F.b$a
            r6.<init>(r0)
        L4d:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L5d
            java.lang.Object r0 = r6.next()
            R0.k r0 = (R0.k) r0
            r0.i1(r5)
            goto L4d
        L5d:
            return r4
    }
}
