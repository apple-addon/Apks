package L4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class h implements L4.m, Bd.a, Ei.InterfaceC1080m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object f11578b;

    public /* synthetic */ h() {
            r1 = this;
            r0 = 1
            r1.f11577a = r0
            r1.<init>()
            return
    }

    public h(android.content.res.Resources r2) {
            r1 = this;
            r0 = 0
            r1.f11577a = r0
            r1.<init>()
            r2.getClass()
            r1.f11578b = r2
            return
    }

    public h(java.util.HashMap r2) {
            r1 = this;
            r0 = 1
            r1.f11577a = r0
            r1.<init>()
            r1.f11578b = r2
            return
    }

    public h(p503yi.E r2) {
            r1 = this;
            r0 = 2
            r1.f11577a = r0
            java.lang.String r0 = "container"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f11578b = r2
            return
    }

    public static L4.h s(L4.h r3, L4.h r4) {
            if (r3 == 0) goto L69
            java.lang.Object r0 = r3.f11578b
            java.util.HashMap r0 = (java.util.HashMap) r0
            if (r0 == 0) goto L69
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lf
            goto L69
        Lf:
            if (r4 == 0) goto L68
            java.lang.Object r0 = r4.f11578b
            java.util.HashMap r0 = (java.util.HashMap) r0
            if (r0 == 0) goto L68
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L1e
            goto L68
        L1e:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.Object r4 = r4.f11578b
            java.util.HashMap r4 = (java.util.HashMap) r4
            java.util.Collection r4 = r4.values()
            java.util.Iterator r4 = r4.iterator()
        L2f:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L43
            java.lang.Object r1 = r4.next()
            java.lang.annotation.Annotation r1 = (java.lang.annotation.Annotation) r1
            java.lang.Class r2 = r1.annotationType()
            r0.put(r2, r1)
            goto L2f
        L43:
            java.lang.Object r3 = r3.f11578b
            java.util.HashMap r3 = (java.util.HashMap) r3
            java.util.Collection r3 = r3.values()
            java.util.Iterator r3 = r3.iterator()
        L4f:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L63
            java.lang.Object r4 = r3.next()
            java.lang.annotation.Annotation r4 = (java.lang.annotation.Annotation) r4
            java.lang.Class r1 = r4.annotationType()
            r0.put(r1, r4)
            goto L4f
        L63:
            L4.h r3 = new L4.h
            r3.<init>(r0)
        L68:
            return r3
        L69:
            return r4
    }

    @Override // Bd.a
    public java.lang.annotation.Annotation a(java.lang.Class r1) {
            r0 = this;
            java.lang.Object r0 = r0.f11578b
            java.util.HashMap r0 = (java.util.HashMap) r0
            if (r0 != 0) goto L8
            r0 = 0
            return r0
        L8:
            java.lang.Object r0 = r0.get(r1)
            java.lang.annotation.Annotation r0 = (java.lang.annotation.Annotation) r0
            return r0
    }

    @Override // Ei.InterfaceC1080m
    public java.lang.Object b(Hi.J r1, java.lang.Object r2) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1080m
    public java.lang.Object c(Hi.N r1, java.lang.Object r2) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1080m
    public java.lang.Object d(Hi.P r1, java.lang.Object r2) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // L4.m
    public java.lang.String e(p509z3.r r15) {
            r14 = this;
            java.lang.String r0 = r15.f86915o
            int r0 = p509z3.A.h(r0)
            r1 = -1
            r2 = 1
            r3 = 2
            int r4 = r15.f86885G
            int r5 = r15.w
            int r6 = r15.f86922v
            if (r0 == r1) goto L13
            goto L67
        L13:
            r0 = 0
            r7 = 0
            java.lang.String r8 = r15.f86912k
            if (r8 != 0) goto L1b
        L19:
            r12 = r7
            goto L35
        L1b:
            java.lang.String[] r9 = C3.d0.Z(r8)
            int r10 = r9.length
            r11 = r0
        L21:
            if (r11 >= r10) goto L19
            r12 = r9[r11]
            java.lang.String r12 = p509z3.A.d(r12)
            if (r12 == 0) goto L32
            boolean r13 = p509z3.A.m(r12)
            if (r13 == 0) goto L32
            goto L35
        L32:
            int r11 = r11 + 1
            goto L21
        L35:
            if (r12 == 0) goto L39
        L37:
            r0 = r3
            goto L67
        L39:
            if (r8 != 0) goto L3c
            goto L56
        L3c:
            java.lang.String[] r8 = C3.d0.Z(r8)
            int r9 = r8.length
        L41:
            if (r0 >= r9) goto L56
            r10 = r8[r0]
            java.lang.String r10 = p509z3.A.d(r10)
            if (r10 == 0) goto L53
            boolean r11 = p509z3.A.i(r10)
            if (r11 == 0) goto L53
            r7 = r10
            goto L56
        L53:
            int r0 = r0 + 1
            goto L41
        L56:
            if (r7 == 0) goto L5a
        L58:
            r0 = r2
            goto L67
        L5a:
            if (r6 != r1) goto L37
            if (r5 == r1) goto L5f
            goto L37
        L5f:
            if (r4 != r1) goto L58
            int r0 = r15.f86886H
            if (r0 == r1) goto L66
            goto L58
        L66:
            r0 = r1
        L67:
            r7 = 2132018448(0x7f140510, float:1.9675203E38)
            r8 = 1232348160(0x49742400, float:1000000.0)
            java.lang.Object r9 = r14.f11578b
            android.content.res.Resources r9 = (android.content.res.Resources) r9
            java.lang.String r10 = ""
            int r11 = r15.f86911j
            if (r0 != r3) goto Laf
            java.lang.String r0 = r14.q(r15)
            if (r6 == r1) goto L94
            if (r5 != r1) goto L80
            goto L94
        L80:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r6)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3}
            r3 = 2132018450(0x7f140512, float:1.9675207E38)
            java.lang.String r2 = r9.getString(r3, r2)
            goto L95
        L94:
            r2 = r10
        L95:
            if (r11 != r1) goto L98
            goto La6
        L98:
            float r1 = (float) r11
            float r1 = r1 / r8
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r10 = r9.getString(r7, r1)
        La6:
            java.lang.String[] r0 = new java.lang.String[]{r0, r2, r10}
            java.lang.String r14 = r14.r(r0)
            goto L10f
        Laf:
            if (r0 != r2) goto L10b
            java.lang.String r0 = r14.p(r15)
            if (r4 == r1) goto Lf0
            if (r4 >= r2) goto Lba
            goto Lf0
        Lba:
            if (r4 == r2) goto Le8
            if (r4 == r3) goto Le0
            r2 = 6
            if (r4 == r2) goto Ld8
            r2 = 7
            if (r4 == r2) goto Ld8
            r2 = 8
            if (r4 == r2) goto Ld0
            r2 = 2132018459(0x7f14051b, float:1.9675225E38)
            java.lang.String r2 = r9.getString(r2)
            goto Lf1
        Ld0:
            r2 = 2132018461(0x7f14051d, float:1.967523E38)
            java.lang.String r2 = r9.getString(r2)
            goto Lf1
        Ld8:
            r2 = 2132018460(0x7f14051c, float:1.9675227E38)
            java.lang.String r2 = r9.getString(r2)
            goto Lf1
        Le0:
            r2 = 2132018458(0x7f14051a, float:1.9675223E38)
            java.lang.String r2 = r9.getString(r2)
            goto Lf1
        Le8:
            r2 = 2132018449(0x7f140511, float:1.9675205E38)
            java.lang.String r2 = r9.getString(r2)
            goto Lf1
        Lf0:
            r2 = r10
        Lf1:
            if (r11 != r1) goto Lf4
            goto L102
        Lf4:
            float r1 = (float) r11
            float r1 = r1 / r8
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r10 = r9.getString(r7, r1)
        L102:
            java.lang.String[] r0 = new java.lang.String[]{r0, r2, r10}
            java.lang.String r14 = r14.r(r0)
            goto L10f
        L10b:
            java.lang.String r14 = r14.p(r15)
        L10f:
            boolean r0 = r14.isEmpty()
            if (r0 != 0) goto L116
            return r14
        L116:
            java.lang.String r14 = r15.f86905d
            if (r14 == 0) goto L131
            java.lang.String r15 = r14.trim()
            boolean r15 = r15.isEmpty()
            if (r15 == 0) goto L125
            goto L131
        L125:
            r15 = 2132018463(0x7f14051f, float:1.9675233E38)
            java.lang.Object[] r14 = new java.lang.Object[]{r14}
            java.lang.String r14 = r9.getString(r15, r14)
            return r14
        L131:
            r14 = 2132018462(0x7f14051e, float:1.9675231E38)
            java.lang.String r14 = r9.getString(r14)
            return r14
    }

    @Override // Ei.InterfaceC1080m
    public java.lang.Object f(Hi.H r1, java.lang.Object r2) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1080m
    public java.lang.Object g(Hi.AbstractC1215n r1, java.lang.Object r2) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1080m
    public java.lang.Object h(Hi.AbstractC1207f r1, java.lang.Object r2) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1080m
    public java.lang.Object i(Hi.T r4, java.lang.Object r5) {
            r3 = this;
            kotlin.Unit r5 = (kotlin.Unit) r5
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "data"
            kotlin.jvm.internal.l.g(r5, r0)
            Ei.X r5 = r4.f6437V
            r0 = 0
            r1 = 1
            if (r5 == 0) goto L14
            r5 = r1
            goto L15
        L14:
            r5 = r0
        L15:
            Hi.W r2 = r4.f6438W
            if (r2 == 0) goto L1a
            r0 = r1
        L1a:
            int r5 = r5 + r0
            boolean r0 = r4.f6498f
            r2 = 2
            java.lang.Object r3 = r3.f11578b
            yi.E r3 = (p503yi.E) r3
            if (r0 == 0) goto L3c
            if (r5 == 0) goto L36
            if (r5 == r1) goto L30
            if (r5 != r2) goto L48
            yi.N r5 = new yi.N
            r5.<init>(r3, r4)
            return r5
        L30:
            yi.L r5 = new yi.L
            r5.<init>(r3, r4)
            return r5
        L36:
            yi.J r5 = new yi.J
            r5.<init>(r3, r4)
            return r5
        L3c:
            if (r5 == 0) goto L62
            if (r5 == r1) goto L5c
            if (r5 != r2) goto L48
            yi.Z r5 = new yi.Z
            r5.<init>(r3, r4)
            return r5
        L48:
            yi.h0 r3 = new yi.h0
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "Unsupported property: "
            r5.<init>(r0)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r3.<init>(r4)
            throw r3
        L5c:
            yi.Y r5 = new yi.Y
            r5.<init>(r3, r4)
            return r5
        L62:
            yi.X r5 = new yi.X
            r5.<init>(r3, r4)
            return r5
    }

    @Override // Ei.InterfaceC1080m
    public java.lang.Object j(Hi.U r1, java.lang.Object r2) {
            r0 = this;
            java.lang.Object r0 = r0.k(r1, r2)
            return r0
    }

    @Override // Ei.InterfaceC1080m
    public java.lang.Object k(Ei.InterfaceC1088v r2, java.lang.Object r3) {
            r1 = this;
            kotlin.Unit r3 = (kotlin.Unit) r3
            java.lang.String r0 = "data"
            kotlin.jvm.internal.l.g(r3, r0)
            yi.H r3 = new yi.H
            java.lang.Object r1 = r1.f11578b
            yi.E r1 = (p503yi.E) r1
            r3.<init>(r1, r2)
            return r3
    }

    @Override // Ei.InterfaceC1080m
    public java.lang.Object l(Hi.AbstractC1211j r1, java.lang.Object r2) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1080m
    public java.lang.Object m(Hi.e0 r1, java.lang.Object r2) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1080m
    public java.lang.Object n(Hi.C1216o r1, java.lang.Object r2) {
            r0 = this;
            java.lang.Object r0 = r0.k(r1, r2)
            return r0
    }

    @Override // Ei.InterfaceC1080m
    public java.lang.Object o(Hi.V r1, java.lang.Object r2) {
            r0 = this;
            java.lang.Object r0 = r0.k(r1, r2)
            return r0
    }

    public java.lang.String p(p509z3.r r7) {
            r6 = this;
            java.lang.String r0 = r7.f86905d
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            java.lang.String r2 = ""
            if (r1 != 0) goto L29
            java.lang.String r1 = "und"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L13
            goto L29
        L13:
            java.util.Locale r0 = java.util.Locale.forLanguageTag(r0)
            int r1 = C3.d0.f1720a
            java.util.Locale$Category r1 = java.util.Locale.Category.DISPLAY
            java.util.Locale r1 = java.util.Locale.getDefault(r1)
            java.lang.String r0 = r0.getDisplayName(r1)
            boolean r3 = android.text.TextUtils.isEmpty(r0)
            if (r3 == 0) goto L2b
        L29:
            r0 = r2
            goto L4c
        L2b:
            r3 = 1
            r4 = 0
            int r3 = r0.offsetByCodePoints(r4, r3)     // Catch: java.lang.IndexOutOfBoundsException -> L4c
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.IndexOutOfBoundsException -> L4c
            r5.<init>()     // Catch: java.lang.IndexOutOfBoundsException -> L4c
            java.lang.String r4 = r0.substring(r4, r3)     // Catch: java.lang.IndexOutOfBoundsException -> L4c
            java.lang.String r1 = r4.toUpperCase(r1)     // Catch: java.lang.IndexOutOfBoundsException -> L4c
            r5.append(r1)     // Catch: java.lang.IndexOutOfBoundsException -> L4c
            java.lang.String r1 = r0.substring(r3)     // Catch: java.lang.IndexOutOfBoundsException -> L4c
            r5.append(r1)     // Catch: java.lang.IndexOutOfBoundsException -> L4c
            java.lang.String r0 = r5.toString()     // Catch: java.lang.IndexOutOfBoundsException -> L4c
        L4c:
            java.lang.String r1 = r6.q(r7)
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            java.lang.String r6 = r6.r(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 == 0) goto L69
            java.lang.String r6 = r7.f86903b
            boolean r7 = android.text.TextUtils.isEmpty(r6)
            if (r7 == 0) goto L67
            goto L68
        L67:
            r2 = r6
        L68:
            r6 = r2
        L69:
            return r6
    }

    public java.lang.String q(p509z3.r r4) {
            r3 = this;
            int r0 = r4.f86907f
            r0 = r0 & 2
            java.lang.Object r1 = r3.f11578b
            android.content.res.Resources r1 = (android.content.res.Resources) r1
            if (r0 == 0) goto L12
            r0 = 2132018451(0x7f140513, float:1.967521E38)
            java.lang.String r0 = r1.getString(r0)
            goto L14
        L12:
            java.lang.String r0 = ""
        L14:
            int r4 = r4.f86907f
            r2 = r4 & 4
            if (r2 == 0) goto L29
            r2 = 2132018454(0x7f140516, float:1.9675215E38)
            java.lang.String r2 = r1.getString(r2)
            java.lang.String[] r0 = new java.lang.String[]{r0, r2}
            java.lang.String r0 = r3.r(r0)
        L29:
            r2 = r4 & 8
            if (r2 == 0) goto L3c
            r2 = 2132018453(0x7f140515, float:1.9675213E38)
            java.lang.String r2 = r1.getString(r2)
            java.lang.String[] r0 = new java.lang.String[]{r0, r2}
            java.lang.String r0 = r3.r(r0)
        L3c:
            r4 = r4 & 1088(0x440, float:1.525E-42)
            if (r4 == 0) goto L50
            r4 = 2132018452(0x7f140514, float:1.9675211E38)
            java.lang.String r4 = r1.getString(r4)
            java.lang.String[] r4 = new java.lang.String[]{r0, r4}
            java.lang.String r3 = r3.r(r4)
            return r3
        L50:
            return r0
    }

    public java.lang.String r(java.lang.String... r6) {
            r5 = this;
            int r0 = r6.length
            java.lang.String r1 = ""
            r2 = 0
        L4:
            if (r2 >= r0) goto L28
            r3 = r6[r2]
            boolean r4 = r3.isEmpty()
            if (r4 != 0) goto L25
            boolean r4 = android.text.TextUtils.isEmpty(r1)
            if (r4 == 0) goto L16
            r1 = r3
            goto L25
        L16:
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r3}
            java.lang.Object r3 = r5.f11578b
            android.content.res.Resources r3 = (android.content.res.Resources) r3
            r4 = 2132018447(0x7f14050f, float:1.96752E38)
            java.lang.String r1 = r3.getString(r4, r1)
        L25:
            int r2 = r2 + 1
            goto L4
        L28:
            return r1
    }

    @Override // Bd.a
    public int size() {
            r0 = this;
            java.lang.Object r0 = r0.f11578b
            java.util.HashMap r0 = (java.util.HashMap) r0
            if (r0 != 0) goto L8
            r0 = 0
            return r0
        L8:
            int r0 = r0.size()
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.f11577a
            switch(r0) {
                case 1: goto La;
                default: goto L5;
            }
        L5:
            java.lang.String r1 = super.toString()
            return r1
        La:
            java.lang.Object r1 = r1.f11578b
            java.util.HashMap r1 = (java.util.HashMap) r1
            if (r1 != 0) goto L13
            java.lang.String r1 = "[null]"
            goto L17
        L13:
            java.lang.String r1 = r1.toString()
        L17:
            return r1
    }
}
