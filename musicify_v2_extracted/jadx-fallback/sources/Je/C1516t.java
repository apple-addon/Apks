package Je;

/* JADX INFO: renamed from: Je.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1516t extends Je.AbstractC1520x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.Object f9368b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f9369a;

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            Je.C1516t.f9368b = r0
            return
    }

    public C1516t(java.lang.Object r1) {
            r0 = this;
            r0.<init>()
            r0.f9369a = r1
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r1 = this;
            java.lang.Object r1 = r1.f9369a
            java.lang.Object r0 = Je.C1516t.f9368b
            if (r1 == r0) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
            r2 = this;
            java.lang.Object r0 = r2.f9369a
            java.lang.Object r1 = Je.C1516t.f9368b
            if (r0 == r1) goto L9
            r2.f9369a = r1
            return r0
        L9:
            java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
            r2.<init>()
            throw r2
    }
}
