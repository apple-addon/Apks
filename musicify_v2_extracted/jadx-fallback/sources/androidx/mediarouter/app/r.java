package androidx.mediarouter.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.mediarouter.app.q.h.c f32404a;

    public r(androidx.mediarouter.app.q.h.c r1) {
            r0 = this;
            r0.<init>()
            r0.f32404a = r1
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r7) {
            r6 = this;
            androidx.mediarouter.app.q$h$c r6 = r6.f32404a
            androidx.mediarouter.app.q$h r7 = r6.f32379A
            androidx.mediarouter.app.q r7 = r7.f32374m
            N4.m$g r0 = r6.f32384z
            N4.m r7 = r7.f32330f
            r7.getClass()
            if (r0 == 0) goto L95
            N4.m.b()
            N4.a r7 = N4.m.c()
            N4.m$g r1 = r7.f12720d
            N4.m$d r1 = r1.a()
            if (r1 != 0) goto L1f
            goto L88
        L1f:
            java.util.List r0 = java.util.Collections.singletonList(r0)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r0 = r0.iterator()
        L2c:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L52
            java.lang.Object r3 = r0.next()
            N4.m$g r3 = (N4.m.g) r3
            F.a r4 = r1.f12834x
            java.lang.String r5 = r3.f12853c
            java.lang.Object r4 = r4.get(r5)
            N4.i$b$a r4 = (N4.i.b.a) r4
            if (r4 == 0) goto L4e
            boolean r4 = r4.f12811e
            if (r4 == 0) goto L4e
            java.lang.String r3 = r3.f12852b
            r2.add(r3)
            goto L2c
        L4e:
            r3.toString()
            goto L2c
        L52:
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L59
            goto L88
        L59:
            boolean r0 = r1.g()
            if (r0 == 0) goto L73
            N4.i$e r7 = r7.f12721e
            boolean r0 = r7 instanceof N4.i.b
            if (r0 == 0) goto L6b
            N4.i$b r7 = (N4.i.b) r7
            r7.o(r2)
            goto L88
        L6b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "There is no currently selected dynamic group route."
            r6.<init>(r7)
            throw r6
        L73:
            boolean r0 = r1.n()
            if (r0 == 0) goto L85
            N4.a$g r7 = r7.f(r1)
            if (r7 != 0) goto L83
            r1.toString()
            goto L88
        L83:
            r6 = 0
            throw r6
        L85:
            r1.toString()
        L88:
            android.widget.ImageView r7 = r6.f32381v
            r0 = 4
            r7.setVisibility(r0)
            android.widget.ProgressBar r6 = r6.w
            r7 = 0
            r6.setVisibility(r7)
            return
        L95:
            java.lang.NullPointerException r6 = new java.lang.NullPointerException
            java.lang.String r7 = "route must not be null"
            r6.<init>(r7)
            throw r6
    }
}
