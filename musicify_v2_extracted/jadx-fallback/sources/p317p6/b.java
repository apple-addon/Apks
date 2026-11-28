package p317p6;

import p317p6.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b<P extends p317p6.c> extends androidx.recyclerview.widget.RecyclerView.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.airbnb.epoxy.AbstractC3229f f68103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p425ui.f f68104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p425ui.d f68105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f68106d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.LinkedHashMap f68107e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.B0 f68108f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p317p6.d f68109g;

    public b() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public b(com.airbnb.epoxy.AbstractC3229f r3, java.util.List r4) {
            r2 = this;
            r2.<init>()
            r2.f68103a = r3
            ui.f r3 = p425ui.f.f76983d
            r2.f68104b = r3
            r2.f68105c = r3
            r3 = -1
            r2.f68106d = r3
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            r3 = 10
            int r3 = p042bi.p.A(r4, r3)
            int r3 = p042bi.G.n(r3)
            r0 = 16
            if (r3 >= r0) goto L1f
            r3 = r0
        L1f:
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>(r3)
            java.util.Iterator r3 = r4.iterator()
        L28:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L3d
            java.lang.Object r4 = r3.next()
            r1 = r4
            p6.a r1 = (p317p6.a) r1
            r1.getClass()
            r1 = 0
            r0.put(r1, r4)
            goto L28
        L3d:
            r2.f68107e = r0
            com.google.android.gms.internal.cast.B0 r3 = new com.google.android.gms.internal.cast.B0
            r3.<init>()
            r2.f68108f = r3
            p6.d r3 = new p6.d
            com.airbnb.epoxy.f r4 = r2.f68103a
            r3.<init>(r4)
            r2.f68109g = r3
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "maxItemsToPreload must be greater than 0. Was 0"
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void a(androidx.recyclerview.widget.RecyclerView r1, int r2) {
            r0 = this;
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void c(androidx.recyclerview.widget.RecyclerView r13, int r14, int r15) {
            r12 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r13, r0)
            if (r14 != 0) goto La
            if (r15 != 0) goto La
            goto L59
        La:
            int r14 = java.lang.Math.abs(r14)
            r0 = 75
            if (r14 <= r0) goto L13
            return
        L13:
            int r14 = java.lang.Math.abs(r15)
            if (r14 <= r0) goto L1a
            return
        L1a:
            androidx.recyclerview.widget.RecyclerView$f r14 = r13.getAdapter()
            r15 = 0
            if (r14 == 0) goto L26
            int r14 = r14.d()
            goto L27
        L26:
            r14 = r15
        L27:
            r12.f68106d = r14
            androidx.recyclerview.widget.RecyclerView$n r13 = r13.getLayoutManager()
            java.lang.String r14 = "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager"
            kotlin.jvm.internal.l.e(r13, r14)
            androidx.recyclerview.widget.LinearLayoutManager r13 = (androidx.recyclerview.widget.LinearLayoutManager) r13
            int r14 = r13.e1()
            int r13 = r13.f1()
            r0 = -1
            if (r14 == r0) goto L185
            int r1 = r12.f68106d
            if (r14 < r1) goto L45
            goto L185
        L45:
            if (r13 == r0) goto L185
            if (r13 < r1) goto L4b
            goto L185
        L4b:
            ui.f r1 = new ui.f
            r2 = 1
            r1.<init>(r14, r13, r2)
            ui.f r3 = r12.f68104b
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L5a
        L59:
            return
        L5a:
            ui.f r3 = r12.f68104b
            int r4 = r3.f76976a
            if (r14 > r4) goto L69
            int r4 = r1.f76977b
            int r3 = r3.f76977b
            if (r4 <= r3) goto L67
            goto L69
        L67:
            r3 = r15
            goto L6a
        L69:
            r3 = r2
        L6a:
            if (r3 == 0) goto L6e
            int r13 = r13 + r2
            goto L70
        L6e:
            int r13 = r14 + (-1)
        L70:
            if (r3 == 0) goto L74
            r14 = r0
            goto L75
        L74:
            r14 = r2
        L75:
            int r14 = r14 + r13
            int r4 = r12.f68106d
            int r4 = r4 - r2
            int r13 = java.lang.Math.max(r13, r15)
            int r13 = java.lang.Math.min(r4, r13)
            int r4 = r12.f68106d
            int r4 = r4 - r2
            int r14 = java.lang.Math.max(r14, r15)
            int r14 = java.lang.Math.min(r4, r14)
            if (r3 == 0) goto L8f
            r0 = r2
        L8f:
            ui.d r15 = new ui.d
            r15.<init>(r13, r14, r0)
            ui.d r13 = r12.f68105c
            java.util.Set r13 = p042bi.v.F0(r15, r13)
            java.util.Iterator r13 = r13.iterator()
        L9e:
            boolean r14 = r13.hasNext()
            if (r14 == 0) goto L180
            java.lang.Object r14 = r13.next()
            java.lang.Number r14 = (java.lang.Number) r14
            int r14 = r14.intValue()
            com.airbnb.epoxy.f r0 = r12.f68103a
            java.lang.String r2 = "<this>"
            kotlin.jvm.internal.l.g(r0, r2)
            com.airbnb.epoxy.w r0 = r0.y(r14)
            r3 = 0
            if (r0 == 0) goto Lbd
            goto Lbe
        Lbd:
            r0 = r3
        Lbe:
            if (r0 != 0) goto Lc1
            goto L9e
        Lc1:
            java.util.LinkedHashMap r4 = r12.f68107e
            java.lang.Class r5 = r0.getClass()
            java.lang.Object r4 = r4.get(r5)
            boolean r5 = r4 instanceof p317p6.a
            if (r5 == 0) goto Ld2
            p6.a r4 = (p317p6.a) r4
            goto Ld3
        Ld2:
            r4 = r3
        Ld3:
            if (r4 != 0) goto Ld6
            goto L9e
        Ld6:
            p6.d r5 = r12.f68109g
            r5.getClass()
            p6.d$a r14 = r5.a(r4, r0, r14)
            java.util.LinkedHashMap r6 = r5.f68111b
            java.lang.Object r7 = r6.get(r14)
            if (r7 != 0) goto L14d
            com.airbnb.epoxy.f r7 = r5.f68110a
            kotlin.jvm.internal.l.g(r7, r2)
            com.airbnb.epoxy.h r2 = r7.w()
            java.lang.String r7 = "adapter.boundViewHoldersInternal()"
            kotlin.jvm.internal.l.f(r2, r7)
            com.airbnb.epoxy.h$a r7 = new com.airbnb.epoxy.h$a
            r7.<init>(r2)
        Lfa:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L135
            java.lang.Object r2 = r7.next()
            r8 = r2
            com.airbnb.epoxy.J r8 = (com.airbnb.epoxy.J) r8
            r8.s()
            com.airbnb.epoxy.w r9 = r8.f37401u
            java.lang.Class r10 = r9.getClass()
            java.lang.Class r11 = r0.getClass()
            if (r10 != r11) goto Lfa
            java.util.WeakHashMap<android.view.View, x2.Q> r10 = p468x2.E.f82782a
            android.view.View r10 = r8.f33215a
            boolean r11 = r10.isAttachedToWindow()
            if (r11 == 0) goto Lfa
            boolean r10 = r10.isLaidOut()
            if (r10 == 0) goto Lfa
            int r8 = r8.c()
            p6.d$a r8 = r5.a(r4, r9, r8)
            boolean r8 = r8.equals(r14)
            if (r8 == 0) goto Lfa
            goto L136
        L135:
            r2 = r3
        L136:
            com.airbnb.epoxy.J r2 = (com.airbnb.epoxy.J) r2
            if (r2 == 0) goto L149
            android.view.View r0 = r2.f33215a
            if (r0 != 0) goto L13f
            goto L149
        L13f:
            java.lang.Object r12 = r2.u()
            java.lang.String r13 = "objectToBind()"
            kotlin.jvm.internal.l.f(r12, r13)
            throw r3
        L149:
            r6.put(r14, r3)
            r7 = r3
        L14d:
            boolean r14 = r7 instanceof java.util.List
            if (r14 == 0) goto L154
            r3 = r7
            java.util.List r3 = (java.util.List) r3
        L154:
            if (r3 != 0) goto L158
            bi.x r3 = p042bi.x.f36258a
        L158:
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r14 = r3.iterator()
        L15e:
            boolean r0 = r14.hasNext()
            if (r0 == 0) goto L9e
            java.lang.Object r0 = r14.next()
            p6.e r0 = (p317p6.e) r0
            com.google.android.gms.internal.cast.B0 r0 = r12.f68108f
            java.lang.Object r0 = r0.f52868a
            java.util.ArrayDeque r0 = (java.util.ArrayDeque) r0
            java.lang.Object r2 = r0.poll()
            p6.c r2 = (p317p6.c) r2
            r0.offer(r2)
            r2.clear()
            r4.a()
            goto L15e
        L180:
            r12.f68104b = r1
            r12.f68105c = r15
            return
        L185:
            ui.f r13 = p425ui.f.f76983d
            r12.f68104b = r13
            r12.f68105c = r13
            return
    }
}
