package p178i6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f59666a;

    public q(int r2) {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r2)
            r1.f59666a = r0
            return
    }

    public q(android.view.View r1, Nj.O r2) {
            r0 = this;
            r0.<init>()
            r0.f59666a = r1
            return
    }

    public void a(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f59666a
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r1)
            return
    }

    public void b(java.lang.Object r3) {
            r2 = this;
            if (r3 != 0) goto L3
            goto L53
        L3:
            boolean r0 = r3 instanceof java.lang.Object[]
            java.lang.Object r2 = r2.f59666a
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            if (r0 == 0) goto L1d
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            int r0 = r3.length
            if (r0 <= 0) goto L53
            int r0 = r2.size()
            int r1 = r3.length
            int r0 = r0 + r1
            r2.ensureCapacity(r0)
            java.util.Collections.addAll(r2, r3)
            return
        L1d:
            boolean r0 = r3 instanceof java.util.Collection
            if (r0 == 0) goto L27
            java.util.Collection r3 = (java.util.Collection) r3
            r2.addAll(r3)
            return
        L27:
            boolean r0 = r3 instanceof java.lang.Iterable
            if (r0 == 0) goto L3f
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L31:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L53
            java.lang.Object r0 = r3.next()
            r2.add(r0)
            goto L31
        L3f:
            boolean r0 = r3 instanceof java.util.Iterator
            if (r0 == 0) goto L54
            java.util.Iterator r3 = (java.util.Iterator) r3
        L45:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L53
            java.lang.Object r0 = r3.next()
            r2.add(r0)
            goto L45
        L53:
            return
        L54:
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Don't know how to spread "
            r0.<init>(r1)
            java.lang.Class r3 = r3.getClass()
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
    }
}
