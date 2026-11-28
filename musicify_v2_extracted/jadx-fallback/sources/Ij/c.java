package Ij;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements java.io.Externalizable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f7832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f7833b;

    public c() {
            r2 = this;
            r0 = 0
            r2.<init>(r0, r0)
            return
    }

    public c(long r1, long r3) {
            r0 = this;
            r0.<init>()
            r0.f7832a = r1
            r0.f7833b = r3
            return
    }

    private final java.lang.Object readResolve() {
            r6 = this;
            long r0 = r6.f7832a
            long r2 = r6.f7833b
            r4 = 0
            int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r6 != 0) goto L11
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 != 0) goto L11
            Ij.a r6 = Ij.a.f7829c
            goto L16
        L11:
            Ij.a r6 = new Ij.a
            r6.<init>(r0, r2)
        L16:
            return r6
    }

    @Override // java.io.Externalizable
    public final void readExternal(java.io.ObjectInput r3) {
            r2 = this;
            java.lang.String r0 = "input"
            kotlin.jvm.internal.l.g(r3, r0)
            long r0 = r3.readLong()
            r2.f7832a = r0
            long r0 = r3.readLong()
            r2.f7833b = r0
            return
    }

    @Override // java.io.Externalizable
    public final void writeExternal(java.io.ObjectOutput r3) {
            r2 = this;
            java.lang.String r0 = "output"
            kotlin.jvm.internal.l.g(r3, r0)
            long r0 = r2.f7832a
            r3.writeLong(r0)
            long r0 = r2.f7833b
            r3.writeLong(r0)
            return
    }
}
