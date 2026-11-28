package p506z0;

/* JADX INFO: renamed from: z0.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7011z implements N0.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p506z0.InterfaceC7005w f86222a;

    public C7011z(p506z0.InterfaceC7005w r1) {
            r0 = this;
            r0.<init>()
            r0.f86222a = r1
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p506z0.C7011z
            if (r0 == 0) goto L12
            z0.z r2 = (p506z0.C7011z) r2
            z0.w r2 = r2.f86222a
            z0.w r1 = r1.f86222a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r0 = this;
            z0.w r0 = r0.f86222a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            return r0
    }
}
