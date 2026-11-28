package p173i1;

/* JADX INFO: renamed from: i1.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5053j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F.C1112u<p173i1.x> f59497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p173i1.z f59498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f59499c;

    public C5053j(F.C1112u<p173i1.x> r1, p173i1.z r2) {
            r0 = this;
            r0.<init>()
            r0.f59497a = r1
            r0.f59498b = r2
            return
    }

    public final boolean a(long r7) {
            r6 = this;
            i1.z r6 = r6.f59498b
            java.util.ArrayList r6 = r6.f59549a
            int r0 = r6.size()
            r1 = 0
            r2 = r1
        La:
            if (r2 >= r0) goto L1f
            java.lang.Object r3 = r6.get(r2)
            r4 = r3
            i1.A r4 = (p173i1.A) r4
            long r4 = r4.f59408a
            boolean r4 = p173i1.w.a(r4, r7)
            if (r4 == 0) goto L1c
            goto L20
        L1c:
            int r2 = r2 + 1
            goto La
        L1f:
            r3 = 0
        L20:
            i1.A r3 = (p173i1.A) r3
            if (r3 == 0) goto L27
            boolean r6 = r3.f59415h
            return r6
        L27:
            return r1
    }
}
