package Di;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f2950b;

    public /* synthetic */ r(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f2949a = r2
            r0.f2950b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r11) {
            r10 = this;
            r0 = 0
            java.lang.Object r1 = r10.f2950b
            int r10 = r10.f2949a
            switch(r10) {
                case 0: goto Led;
                case 1: goto L30;
                case 2: goto L24;
                default: goto L8;
            }
        L8:
            r2 = r11
            X0.e r2 = (X0.e) r2
            java.lang.String r10 = "$this$record"
            kotlin.jvm.internal.l.g(r2, r10)
            V0.g r3 = new V0.g
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            r3.<init>(r1)
            r6 = 0
            r9 = 62
            r4 = 0
            r7 = 0
            r8 = 0
            X0.e.U0(r2, r3, r4, r6, r7, r8, r9)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L24:
            java.lang.Number r11 = (java.lang.Number) r11
            int r10 = r11.intValue()
            java.util.List r1 = (java.util.List) r1
            r1.get(r10)
            return r0
        L30:
            r10 = r11
            dj.c r10 = (p087dj.c) r10
            kotlin.jvm.internal.l.d(r10)
            Ni.E r1 = (Ni.E) r1
            java.lang.Object r11 = r1.f13488b
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.util.Set r11 = r11.entrySet()
            java.util.Iterator r11 = r11.iterator()
        L47:
            boolean r2 = r11.hasNext()
            if (r2 == 0) goto L84
            java.lang.Object r2 = r11.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            dj.c r3 = (p087dj.c) r3
            boolean r4 = r10.equals(r3)
            if (r4 != 0) goto L78
            java.lang.String r4 = "packageName"
            kotlin.jvm.internal.l.g(r3, r4)
            dj.d r4 = r10.f56897a
            boolean r4 = r4.c()
            if (r4 == 0) goto L6e
            r4 = r0
            goto L72
        L6e:
            dj.c r4 = r10.b()
        L72:
            boolean r3 = kotlin.jvm.internal.l.c(r4, r3)
            if (r3 == 0) goto L47
        L78:
            java.lang.Object r3 = r2.getKey()
            java.lang.Object r2 = r2.getValue()
            r1.put(r3, r2)
            goto L47
        L84:
            boolean r11 = r1.isEmpty()
            if (r11 != 0) goto L8b
            goto L8c
        L8b:
            r1 = r0
        L8c:
            if (r1 != 0) goto L8f
            goto Lec
        L8f:
            java.util.Set r11 = r1.entrySet()
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Iterator r2 = r11.iterator()
            boolean r11 = r2.hasNext()
            if (r11 != 0) goto La1
            r11 = r0
            goto Le4
        La1:
            java.lang.Object r11 = r2.next()
            boolean r1 = r2.hasNext()
            if (r1 != 0) goto Lac
            goto Le4
        Lac:
            r1 = r11
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r1 = r1.getKey()
            dj.c r1 = (p087dj.c) r1
            dj.c r1 = p087dj.e.a(r1, r10)
            dj.d r1 = r1.f56897a
            java.lang.String r1 = r1.f56900a
            int r1 = r1.length()
        Lc1:
            java.lang.Object r3 = r2.next()
            r4 = r3
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r4 = r4.getKey()
            dj.c r4 = (p087dj.c) r4
            dj.c r4 = p087dj.e.a(r4, r10)
            dj.d r4 = r4.f56897a
            java.lang.String r4 = r4.f56900a
            int r4 = r4.length()
            if (r1 <= r4) goto Lde
            r11 = r3
            r1 = r4
        Lde:
            boolean r3 = r2.hasNext()
            if (r3 != 0) goto Lc1
        Le4:
            java.util.Map$Entry r11 = (java.util.Map.Entry) r11
            if (r11 == 0) goto Lec
            java.lang.Object r0 = r11.getValue()
        Lec:
            return r0
        Led:
            Ei.b r11 = (Ei.InterfaceC1069b) r11
            Ei.b$a r10 = r11.getKind()
            Ei.b$a r0 = Ei.InterfaceC1069b.a.DECLARATION
            if (r10 != r0) goto L117
            Di.t r1 = (Di.t) r1
            r1.getClass()
            Ei.k r10 = r11.d()
            java.lang.String r11 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"
            kotlin.jvm.internal.l.e(r10, r11)
            Ei.e r10 = (Ei.InterfaceC1072e) r10
            java.lang.String r11 = Di.c.f2901a
            dj.d r10 = p151gj.h.g(r10)
            java.util.HashMap<dj.d, dj.c> r11 = Di.c.f2910j
            boolean r10 = r11.containsKey(r10)
            if (r10 == 0) goto L117
            r10 = 1
            goto L118
        L117:
            r10 = 0
        L118:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            return r10
    }
}
