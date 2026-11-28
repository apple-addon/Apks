package p271n1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends p082de.AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p271n1.g<?> f65658b;

    @Override // p082de.AbstractC4927f
    public final boolean H0(p271n1.c<?> r1) {
            r0 = this;
            n1.g<?> r0 = r0.f65658b
            n1.h r0 = r0.getKey()
            if (r1 != r0) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }

    @Override // p082de.AbstractC4927f
    public final java.lang.Object O0(p271n1.h r2) {
            r1 = this;
            n1.g<?> r0 = r1.f65658b
            n1.h r0 = r0.getKey()
            if (r2 != r0) goto L9
            goto Le
        L9:
            java.lang.String r2 = "Check failed."
            p234l1.a.b(r2)
        Le:
            n1.g<?> r1 = r1.f65658b
            java.lang.Object r1 = r1.getValue()
            return r1
    }
}
