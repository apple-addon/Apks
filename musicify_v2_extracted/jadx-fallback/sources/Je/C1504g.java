package Je;

/* JADX INFO: renamed from: Je.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1504g extends Je.AbstractC1506i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Je.C1504g f9354a = null;

    static {
            Je.g r0 = new Je.g
            r0.<init>()
            Je.C1504g.f9354a = r0
            return
    }

    @Override // Je.AbstractC1506i
    public final java.lang.Object a() {
            r1 = this;
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Optional.get() cannot be called on an absent value"
            r1.<init>(r0)
            throw r1
    }

    @Override // Je.AbstractC1506i
    public final boolean b() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final boolean equals(java.lang.Object r1) {
            r0 = this;
            if (r1 != r0) goto L4
            r0 = 1
            return r0
        L4:
            r0 = 0
            return r0
    }

    public final int hashCode() {
            r0 = this;
            r0 = 2040732332(0x79a31aac, float:1.0586067E35)
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "Optional.absent()"
            return r0
    }
}
