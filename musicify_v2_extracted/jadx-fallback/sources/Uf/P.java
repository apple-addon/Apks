package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class P extends Uf.z0<java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f22712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f22713b;

    public P(java.lang.Object r1) {
            r0 = this;
            r0.<init>()
            r0.f22713b = r1
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r0 = this;
            boolean r0 = r0.f22712a
            r0 = r0 ^ 1
            return r0
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
            r1 = this;
            boolean r0 = r1.f22712a
            if (r0 != 0) goto La
            r0 = 1
            r1.f22712a = r0
            java.lang.Object r1 = r1.f22713b
            return r1
        La:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            r1.<init>()
            throw r1
    }
}
