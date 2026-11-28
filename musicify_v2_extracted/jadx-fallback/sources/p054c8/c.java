package p054c8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.LinkedHashSet f36619a;

    public c() {
            r1 = this;
            r1.<init>()
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r1.f36619a = r0
            return
    }

    public final void a() {
            r2 = this;
            java.util.LinkedHashSet r2 = r2.f36619a
            java.util.Iterator r2 = r2.iterator()
        L6:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L1a
            java.lang.Object r0 = r2.next()
            com.airbnb.epoxy.M r0 = (com.airbnb.epoxy.M) r0
            r0.b()
            r1 = 1
            r0.d(r1)
            goto L6
        L1a:
            return
    }
}
