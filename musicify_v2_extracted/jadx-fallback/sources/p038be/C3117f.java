package p038be;

/* JADX INFO: renamed from: be.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3117f {
    public static java.lang.String a(java.lang.String r2) throws java.lang.IllegalArgumentException {
            if (r2 == 0) goto Ld
            be.m0 r0 = new be.m0
            r1 = 0
            r0.<init>(r2, r1)
            java.lang.String r2 = r0.a()
            return r2
        Ld:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "applicationId cannot be null"
            r2.<init>(r0)
            throw r2
    }
}
