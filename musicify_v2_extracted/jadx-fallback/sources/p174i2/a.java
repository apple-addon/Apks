package p174i2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f59551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object f59552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Object f59553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.Object f59554d;

    public a() {
            r2 = this;
            r2.<init>()
            w2.c r0 = new w2.c
            r1 = 10
            r0.<init>(r1)
            r2.f59551a = r0
            F.b0 r0 = new F.b0
            r0.<init>()
            r2.f59552b = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f59553c = r0
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r2.f59554d = r0
            return
    }

    public a(p282nd.a r1, java.io.OutputStream r2) {
            r0 = this;
            r0.<init>()
            r0.f59551a = r1
            return
    }

    public void a(java.lang.Object r5, java.util.ArrayList r6, java.util.HashSet r7) {
            r4 = this;
            boolean r0 = r6.contains(r5)
            if (r0 == 0) goto L7
            return
        L7:
            boolean r0 = r7.contains(r5)
            if (r0 != 0) goto L34
            r7.add(r5)
            java.lang.Object r0 = r4.f59552b
            F.b0 r0 = (F.b0) r0
            java.lang.Object r0 = r0.get(r5)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 == 0) goto L2d
            int r1 = r0.size()
            r2 = 0
        L21:
            if (r2 >= r1) goto L2d
            java.lang.Object r3 = r0.get(r2)
            r4.a(r3, r6, r7)
            int r2 = r2 + 1
            goto L21
        L2d:
            r7.remove(r5)
            r6.add(r5)
            return
        L34:
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            java.lang.String r5 = "This graph contains cyclic dependencies"
            r4.<init>(r5)
            throw r4
    }

    public void b(byte[] r3) {
            r2 = this;
            java.lang.Object r0 = r2.f59553c
            byte[] r0 = (byte[]) r0
            if (r3 == r0) goto L13
            int r1 = r3.length
            int r0 = r0.length
            if (r1 < r0) goto Lb
            goto L13
        Lb:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Trying to release buffer smaller than original"
            r2.<init>(r3)
            throw r2
        L13:
            r0 = 0
            r2.f59553c = r0
            java.lang.Object r2 = r2.f59551a
            nd.a r2 = (p282nd.a) r2
            byte[][] r2 = r2.f65858a
            r0 = 3
            r2[r0] = r3
            return
    }
}
