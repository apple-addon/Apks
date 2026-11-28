package p288nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f66121b;

    public /* synthetic */ e(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f66120a = r2
            r0.f66121b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r13 = this;
            int r0 = r13.f66120a
            switch(r0) {
                case 0: goto L12;
                default: goto L5;
            }
        L5:
            java.lang.Object r13 = r13.f66121b
            yi.V r13 = (p503yi.V) r13
            Ei.Q r13 = r13.g()
            java.util.ArrayList r13 = p503yi.p0.d(r13)
            return r13
        L12:
            java.lang.Object r13 = r13.f66121b
            nj.g r13 = (p288nj.g) r13
            java.util.List r0 = r13.h()
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 3
            r2.<init>(r3)
            Hi.d r4 = r13.f66125b
            uj.Y r4 = r4.i()
            java.util.Collection r4 = r4.b()
            java.lang.String r5 = "getSupertypes(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r4 = r4.iterator()
        L3d:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L58
            java.lang.Object r6 = r4.next()
            uj.z r6 = (p426uj.AbstractC6333z) r6
            nj.l r6 = r6.l()
            r7 = 0
            java.util.Collection r6 = nj.o.a.a(r6, r7, r3)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            p042bi.s.D(r6, r5)
            goto L3d
        L58:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r4 = r5.iterator()
        L61:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L73
            java.lang.Object r5 = r4.next()
            boolean r6 = r5 instanceof Ei.InterfaceC1069b
            if (r6 == 0) goto L61
            r3.add(r5)
            goto L61
        L73:
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            java.util.Iterator r3 = r3.iterator()
        L7c:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto La1
            java.lang.Object r5 = r3.next()
            r6 = r5
            Ei.b r6 = (Ei.InterfaceC1069b) r6
            dj.f r6 = r6.getName()
            java.lang.Object r7 = r4.get(r6)
            if (r7 != 0) goto L9b
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r4.put(r6, r7)
        L9b:
            java.util.List r7 = (java.util.List) r7
            r7.add(r5)
            goto L7c
        La1:
            java.util.Set r3 = r4.entrySet()
            java.util.Iterator r3 = r3.iterator()
        La9:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L15b
            java.lang.Object r4 = r3.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getKey()
            java.lang.String r6 = "component1(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            r8 = r5
            dj.f r8 = (p087dj.f) r8
            java.lang.Object r4 = r4.getValue()
            java.util.List r4 = (java.util.List) r4
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            java.util.Iterator r4 = r4.iterator()
        Ld2:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto Lf9
            java.lang.Object r6 = r4.next()
            r7 = r6
            Ei.b r7 = (Ei.InterfaceC1069b) r7
            boolean r7 = r7 instanceof Ei.InterfaceC1088v
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            java.lang.Object r9 = r5.get(r7)
            if (r9 != 0) goto Lf3
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            r5.put(r7, r9)
        Lf3:
            java.util.List r9 = (java.util.List) r9
            r9.add(r6)
            goto Ld2
        Lf9:
            java.util.Set r4 = r5.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L101:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto La9
            java.lang.Object r5 = r4.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r6 = r5.getKey()
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            java.lang.Object r5 = r5.getValue()
            java.util.List r5 = (java.util.List) r5
            gj.l r7 = p151gj.l.f58877e
            r9 = r5
            java.util.Collection r9 = (java.util.Collection) r9
            if (r6 == 0) goto L14b
            r5 = r0
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r5 = r5.iterator()
        L130:
            boolean r10 = r5.hasNext()
            if (r10 == 0) goto L14d
            java.lang.Object r10 = r5.next()
            r11 = r10
            Ei.v r11 = (Ei.InterfaceC1088v) r11
            dj.f r11 = r11.getName()
            boolean r11 = kotlin.jvm.internal.l.c(r11, r8)
            if (r11 == 0) goto L130
            r6.add(r10)
            goto L130
        L14b:
            bi.x r6 = p042bi.x.f36258a
        L14d:
            r10 = r6
            java.util.Collection r10 = (java.util.Collection) r10
            nj.f r12 = new nj.f
            r12.<init>(r2, r13)
            Hi.d r11 = r13.f66125b
            r7.h(r8, r9, r10, r11, r12)
            goto L101
        L15b:
            java.util.List r13 = B3.h.h(r2)
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.ArrayList r13 = p042bi.v.u0(r13, r1)
            return r13
    }
}
