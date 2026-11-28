package Y1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class b extends Y1.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.util.ArrayList<Y1.c> f26592e;

    public b(char[] r1) {
            r0 = this;
            r0.<init>(r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f26592e = r1
            return
    }

    public final Y1.c A(int r3) throws Y1.g {
            r2 = this;
            if (r3 < 0) goto L13
            java.util.ArrayList<Y1.c> r0 = r2.f26592e
            int r0 = r0.size()
            if (r3 >= r0) goto L13
            java.util.ArrayList<Y1.c> r2 = r2.f26592e
            java.lang.Object r2 = r2.get(r3)
            Y1.c r2 = (Y1.c) r2
            return r2
        L13:
            Y1.g r0 = new Y1.g
            java.lang.String r1 = "no element at index "
            java.lang.String r3 = F9.c.a(r3, r1)
            r0.<init>(r3, r2)
            throw r0
    }

    public final Y1.c B(java.lang.String r4) throws Y1.g {
            r3 = this;
            java.util.ArrayList<Y1.c> r0 = r3.f26592e
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L32
            java.lang.Object r1 = r0.next()
            Y1.c r1 = (Y1.c) r1
            Y1.d r1 = (Y1.d) r1
            java.lang.String r2 = r1.f()
            boolean r2 = r2.equals(r4)
            if (r2 == 0) goto L6
            java.util.ArrayList<Y1.c> r3 = r1.f26592e
            int r3 = r3.size()
            if (r3 <= 0) goto L30
            java.util.ArrayList<Y1.c> r3 = r1.f26592e
            r4 = 0
            java.lang.Object r3 = r3.get(r4)
            Y1.c r3 = (Y1.c) r3
            return r3
        L30:
            r3 = 0
            return r3
        L32:
            Y1.g r0 = new Y1.g
            java.lang.String r1 = "no element for key <"
            java.lang.String r2 = ">"
            java.lang.String r4 = F9.j.c(r1, r4, r2)
            r0.<init>(r4, r3)
            throw r0
    }

    public final float D(int r3) throws Y1.g {
            r2 = this;
            Y1.c r0 = r2.A(r3)
            if (r0 == 0) goto Lb
            float r2 = r0.g()
            return r2
        Lb:
            Y1.g r0 = new Y1.g
            java.lang.String r1 = "no float at index "
            java.lang.String r3 = F9.c.a(r3, r1)
            r0.<init>(r3, r2)
            throw r0
    }

    public final float E(java.lang.String r5) throws Y1.g {
            r4 = this;
            Y1.c r0 = r4.B(r5)
            if (r0 == 0) goto Lb
            float r4 = r0.g()
            return r4
        Lb:
            Y1.g r1 = new Y1.g
            java.lang.String r2 = "no float found for key <"
            java.lang.String r3 = ">, found ["
            java.lang.StringBuilder r5 = H.C1151a.h(r2, r5, r3)
            java.lang.String r2 = r0.q()
            r5.append(r2)
            java.lang.String r2 = "] : "
            r5.append(r2)
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            r1.<init>(r5, r4)
            throw r1
    }

    public final int F(int r3) throws Y1.g {
            r2 = this;
            Y1.c r0 = r2.A(r3)
            if (r0 == 0) goto Lb
            int r2 = r0.n()
            return r2
        Lb:
            Y1.g r0 = new Y1.g
            java.lang.String r1 = "no int at index "
            java.lang.String r3 = F9.c.a(r3, r1)
            r0.<init>(r3, r2)
            throw r0
    }

    public final Y1.c H(int r2) {
            r1 = this;
            if (r2 < 0) goto L13
            java.util.ArrayList<Y1.c> r0 = r1.f26592e
            int r0 = r0.size()
            if (r2 >= r0) goto L13
            java.util.ArrayList<Y1.c> r1 = r1.f26592e
            java.lang.Object r1 = r1.get(r2)
            Y1.c r1 = (Y1.c) r1
            return r1
        L13:
            r1 = 0
            return r1
    }

    public final Y1.c I(java.lang.String r4) {
            r3 = this;
            java.util.ArrayList<Y1.c> r3 = r3.f26592e
            java.util.Iterator r3 = r3.iterator()
        L6:
            boolean r0 = r3.hasNext()
            r1 = 0
            if (r0 == 0) goto L31
            java.lang.Object r0 = r3.next()
            Y1.c r0 = (Y1.c) r0
            Y1.d r0 = (Y1.d) r0
            java.lang.String r2 = r0.f()
            boolean r2 = r2.equals(r4)
            if (r2 == 0) goto L6
            java.util.ArrayList<Y1.c> r3 = r0.f26592e
            int r3 = r3.size()
            if (r3 <= 0) goto L31
            java.util.ArrayList<Y1.c> r3 = r0.f26592e
            r4 = 0
            java.lang.Object r3 = r3.get(r4)
            Y1.c r3 = (Y1.c) r3
            return r3
        L31:
            return r1
    }

    public final java.lang.String J(int r3) throws Y1.g {
            r2 = this;
            Y1.c r0 = r2.A(r3)
            boolean r1 = r0 instanceof Y1.h
            if (r1 == 0) goto Ld
            java.lang.String r2 = r0.f()
            return r2
        Ld:
            Y1.g r0 = new Y1.g
            java.lang.String r1 = "no string at index "
            java.lang.String r3 = F9.c.a(r3, r1)
            r0.<init>(r3, r2)
            throw r0
    }

    public final java.lang.String K(java.lang.String r7) throws Y1.g {
            r6 = this;
            Y1.c r0 = r6.B(r7)
            boolean r1 = r0 instanceof Y1.h
            if (r1 == 0) goto Ld
            java.lang.String r6 = r0.f()
            return r6
        Ld:
            if (r0 == 0) goto L14
            java.lang.String r1 = r0.q()
            goto L15
        L14:
            r1 = 0
        L15:
            Y1.g r2 = new Y1.g
            java.lang.String r3 = "no string found for key <"
            java.lang.String r4 = ">, found ["
            java.lang.String r5 = "] : "
            java.lang.StringBuilder r7 = A6.m.b(r3, r7, r4, r1, r5)
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            r2.<init>(r7, r6)
            throw r2
    }

    public final java.lang.String M(java.lang.String r1) {
            r0 = this;
            Y1.c r0 = r0.I(r1)
            boolean r1 = r0 instanceof Y1.h
            if (r1 == 0) goto Ld
            java.lang.String r0 = r0.f()
            return r0
        Ld:
            r0 = 0
            return r0
    }

    public final boolean N(java.lang.String r3) {
            r2 = this;
            java.util.ArrayList<Y1.c> r2 = r2.f26592e
            java.util.Iterator r2 = r2.iterator()
        L6:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L24
            java.lang.Object r0 = r2.next()
            Y1.c r0 = (Y1.c) r0
            boolean r1 = r0 instanceof Y1.d
            if (r1 == 0) goto L6
            Y1.d r0 = (Y1.d) r0
            java.lang.String r0 = r0.f()
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L6
            r2 = 1
            return r2
        L24:
            r2 = 0
            return r2
    }

    public final java.util.ArrayList<java.lang.String> O() {
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList<Y1.c> r3 = r3.f26592e
            java.util.Iterator r3 = r3.iterator()
        Lb:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L25
            java.lang.Object r1 = r3.next()
            Y1.c r1 = (Y1.c) r1
            boolean r2 = r1 instanceof Y1.d
            if (r2 == 0) goto Lb
            Y1.d r1 = (Y1.d) r1
            java.lang.String r1 = r1.f()
            r0.add(r1)
            goto Lb
        L25:
            return r0
    }

    public final void P(java.lang.String r6, Y1.c r7) {
            r5 = this;
            java.util.ArrayList<Y1.c> r0 = r5.f26592e
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            r2 = 0
            if (r1 == 0) goto L33
            java.lang.Object r1 = r0.next()
            Y1.c r1 = (Y1.c) r1
            Y1.d r1 = (Y1.d) r1
            java.lang.String r3 = r1.f()
            boolean r3 = r3.equals(r6)
            if (r3 == 0) goto L6
            java.util.ArrayList<Y1.c> r5 = r1.f26592e
            int r5 = r5.size()
            if (r5 <= 0) goto L2d
            java.util.ArrayList<Y1.c> r5 = r1.f26592e
            r5.set(r2, r7)
            return
        L2d:
            java.util.ArrayList<Y1.c> r5 = r1.f26592e
            r5.add(r7)
            return
        L33:
            Y1.d r0 = new Y1.d
            char[] r1 = r6.toCharArray()
            r0.<init>(r1)
            r3 = 0
            r0.f26594b = r3
            int r6 = r6.length()
            int r6 = r6 + (-1)
            long r3 = (long) r6
            r0.r(r3)
            java.util.ArrayList<Y1.c> r6 = r0.f26592e
            int r6 = r6.size()
            if (r6 <= 0) goto L58
            java.util.ArrayList<Y1.c> r6 = r0.f26592e
            r6.set(r2, r7)
            goto L5d
        L58:
            java.util.ArrayList<Y1.c> r6 = r0.f26592e
            r6.add(r7)
        L5d:
            java.util.ArrayList<Y1.c> r5 = r5.f26592e
            r5.add(r0)
            return
    }

    public final void Q(java.lang.String r2, float r3) {
            r1 = this;
            Y1.e r0 = new Y1.e
            r0.<init>(r3)
            r1.P(r2, r0)
            return
    }

    public final void R(java.lang.String r4, java.lang.String r5) {
            r3 = this;
            Y1.h r0 = new Y1.h
            char[] r1 = r5.toCharArray()
            r0.<init>(r1)
            r1 = 0
            r0.f26594b = r1
            int r5 = r5.length()
            int r5 = r5 + (-1)
            long r1 = (long) r5
            r0.r(r1)
            r3.P(r4, r0)
            return
    }

    @Override // Y1.c
    public /* bridge */ /* synthetic */ java.lang.Object clone() throws java.lang.CloneNotSupportedException {
            r0 = this;
            Y1.b r0 = r0.y()
            return r0
    }

    @Override // Y1.c
    public /* bridge */ /* synthetic */ Y1.c e() {
            r0 = this;
            Y1.b r0 = r0.y()
            return r0
    }

    @Override // Y1.c
    public boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof Y1.b
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            java.util.ArrayList<Y1.c> r1 = r1.f26592e
            Y1.b r2 = (Y1.b) r2
            java.util.ArrayList<Y1.c> r2 = r2.f26592e
            boolean r1 = r1.equals(r2)
            return r1
    }

    @Override // Y1.c
    public int hashCode() {
            r1 = this;
            java.util.ArrayList<Y1.c> r0 = r1.f26592e
            int r1 = super.hashCode()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
            int r1 = java.util.Objects.hash(r1)
            return r1
    }

    public final void s(Y1.c r1) {
            r0 = this;
            java.util.ArrayList<Y1.c> r0 = r0.f26592e
            r0.add(r1)
            return
    }

    @Override // Y1.c
    public final java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.util.ArrayList<Y1.c> r1 = r4.f26592e
            java.util.Iterator r1 = r1.iterator()
        Lb:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L26
            java.lang.Object r2 = r1.next()
            Y1.c r2 = (Y1.c) r2
            int r3 = r0.length()
            if (r3 <= 0) goto L22
            java.lang.String r3 = "; "
            r0.append(r3)
        L22:
            r0.append(r2)
            goto Lb
        L26:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r4 = super.toString()
            r1.append(r4)
            java.lang.String r4 = " = <"
            r1.append(r4)
            r1.append(r0)
            java.lang.String r4 = " >"
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            return r4
    }

    public Y1.b y() {
            r3 = this;
            Y1.c r0 = super.e()
            Y1.b r0 = (Y1.b) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            java.util.ArrayList<Y1.c> r2 = r3.f26592e
            int r2 = r2.size()
            r1.<init>(r2)
            java.util.ArrayList<Y1.c> r3 = r3.f26592e
            java.util.Iterator r3 = r3.iterator()
        L17:
            boolean r2 = r3.hasNext()
            if (r2 == 0) goto L2d
            java.lang.Object r2 = r3.next()
            Y1.c r2 = (Y1.c) r2
            Y1.c r2 = r2.e()
            r2.f26596d = r0
            r1.add(r2)
            goto L17
        L2d:
            r0.f26592e = r1
            return r0
    }
}
