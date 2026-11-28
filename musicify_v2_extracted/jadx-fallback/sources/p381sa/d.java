package p381sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements Jd.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object f75504b;

    public d(int r2) {
            r1 = this;
            r1.f75503a = r2
            switch(r2) {
                case 2: goto L1d;
                case 3: goto L10;
                default: goto L5;
            }
        L5:
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f75504b = r2
            return
        L10:
            r1.<init>()
            o1.H0 r2 = new o1.H0
            o1.n$a r0 = p291o1.C5577n.f66786a
            r2.<init>(r0)
            r1.f75504b = r2
            return
        L1d:
            r1.<init>()
            return
    }

    public d(Jd.c r2) {
            r1 = this;
            r0 = 1
            r1.f75503a = r0
            r1.<init>()
            r1.f75504b = r2
            return
    }

    public void a(p291o1.E r2) {
            r1 = this;
            boolean r0 = r2.b()
            if (r0 != 0) goto Lb
            java.lang.String r0 = "DepthSortedSet.add called on an unattached node"
            p234l1.a.b(r0)
        Lb:
            java.lang.Object r1 = r1.f75504b
            o1.H0 r1 = (p291o1.H0) r1
            r1.add(r2)
            return
    }

    public kotlin.Pair b() {
            r5 = this;
            r0 = 0
            r1 = r0
            r2 = r1
        L3:
            java.lang.Object r3 = r5.f75504b
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            int r3 = r3.size()
            if (r0 < r3) goto L1b
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r5.<init>(r1, r0)
            return r5
        L1b:
            java.lang.Object r3 = r5.f75504b
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            int r4 = r0 + 1
            java.lang.Object r0 = r3.get(r0)
            java.lang.Number r0 = (java.lang.Number) r0
            byte r0 = r0.byteValue()
            r3 = r0 & 127(0x7f, float:1.78E-43)
            byte r3 = (byte) r3
            int r3 = r3 << r2
            r1 = r1 | r3
            r3 = -128(0xffffffffffffff80, float:NaN)
            r0 = r0 & r3
            byte r0 = (byte) r0
            if (r0 == r3) goto L44
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            r5.<init>(r0, r1)
            return r5
        L44:
            int r2 = r2 + 7
            r0 = 63
            if (r2 > r0) goto L4c
            r0 = r4
            goto L3
        L4c:
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            java.lang.String r0 = "Malformed Protobuf"
            r5.<init>(r0)
            throw r5
    }

    public boolean c(p291o1.E r2) {
            r1 = this;
            boolean r0 = r2.b()
            if (r0 != 0) goto Lb
            java.lang.String r0 = "DepthSortedSet.remove called on an unattached node"
            p234l1.a.b(r0)
        Lb:
            java.lang.Object r1 = r1.f75504b
            o1.H0 r1 = (p291o1.H0) r1
            boolean r1 = r1.remove(r2)
            return r1
    }

    public Ei.InterfaceC1072e d(Ui.g r1) {
            r0 = this;
            java.lang.Object r0 = r0.f75504b
            L3.p r0 = (L3.p) r0
            if (r0 == 0) goto Lb
            Ei.e r0 = r0.a(r1)
            return r0
        Lb:
            java.lang.String r0 = "resolver"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    @Override // Zh.a
    public java.lang.Object get() {
            r3 = this;
            java.lang.Object r3 = r3.f75504b
            Jd.c r3 = (Jd.c) r3
            java.lang.Object r3 = r3.f9321a
            android.content.Context r3 = (android.content.Context) r3
            int r0 = Od.v.f15048d
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r0 = r0.intValue()
            Od.v r1 = new Od.v
            java.lang.String r2 = "com.google.android.datatransport.events"
            r1.<init>(r0, r3, r2)
            return r1
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.f75503a
            switch(r0) {
                case 3: goto La;
                default: goto L5;
            }
        L5:
            java.lang.String r1 = super.toString()
            return r1
        La:
            java.lang.Object r1 = r1.f75504b
            o1.H0 r1 = (p291o1.H0) r1
            java.lang.String r1 = r1.toString()
            return r1
    }
}
