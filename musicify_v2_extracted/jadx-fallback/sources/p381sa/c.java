package p381sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements java.util.Iterator<byte[]>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p381sa.d f75502a;

    public c(p381sa.d r1) {
            r0 = this;
            r0.<init>()
            r0.f75502a = r1
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r3 = this;
            sa.d r3 = r3.f75502a
            kotlin.Pair r0 = r3.b()
            java.lang.Object r1 = r0.getFirst()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            java.lang.Object r2 = r0.getSecond()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            int r2 = r2 + r1
            if (r2 == 0) goto L29
            java.lang.Object r1 = r3.f75504b
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            int r1 = r1.size()
            if (r1 < r2) goto L29
            r1 = 1
            goto L2a
        L29:
            r1 = 0
        L2a:
            java.lang.Object r2 = r0.getFirst()
            java.lang.Object r0 = r0.getSecond()
            java.lang.Object r3 = r3.f75504b
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            r3.size()
            java.util.Objects.toString(r2)
            java.util.Objects.toString(r0)
            return r1
    }

    @Override // java.util.Iterator
    public final byte[] next() {
            r4 = this;
            sa.d r4 = r4.f75502a
            kotlin.Pair r0 = r4.b()
            java.lang.Object r1 = r0.getFirst()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            java.lang.Object r0 = r0.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r1 = r1 + r0
            java.lang.Object r2 = r4.f75504b
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            r2.size()
            if (r1 == 0) goto L6e
            java.lang.Object r2 = r4.f75504b
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            int r2 = r2.size()
            if (r2 < r1) goto L6e
            java.lang.Object r2 = r4.f75504b
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            java.util.List r0 = r2.subList(r0, r1)
            java.lang.Object r2 = r4.f75504b
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            java.util.List r1 = p042bi.v.V(r2, r1)
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.ArrayList r1 = p042bi.v.O0(r1)
            r4.f75504b = r1
            java.util.Collection r0 = (java.util.Collection) r0
            java.lang.String r4 = "<this>"
            kotlin.jvm.internal.l.g(r0, r4)
            int r4 = r0.size()
            byte[] r4 = new byte[r4]
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
        L58:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L6f
            java.lang.Object r2 = r0.next()
            java.lang.Number r2 = (java.lang.Number) r2
            byte r2 = r2.byteValue()
            int r3 = r1 + 1
            r4[r1] = r2
            r1 = r3
            goto L58
        L6e:
            r4 = 0
        L6f:
            if (r4 == 0) goto L72
            return r4
        L72:
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            java.lang.String r0 = "Out of bounds"
            r4.<init>(r0)
            throw r4
    }

    @Override // java.util.Iterator
    public final void remove() {
            r1 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r1.<init>(r0)
            throw r1
    }
}
