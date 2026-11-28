package Hd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class v implements Ed.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Set<Ed.c> f6292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Hd.l f6293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Hd.y f6294c;

    public v(java.util.Set r1, Hd.l r2, Hd.y r3) {
            r0 = this;
            r0.<init>()
            r0.f6292a = r1
            r0.f6293b = r2
            r0.f6294c = r3
            return
    }

    @Override // Ed.i
    public final Hd.x a(java.lang.String r9, Ed.c r10, Ed.g r11) {
            r8 = this;
            java.util.Set<Ed.c> r0 = r8.f6292a
            boolean r1 = r0.contains(r10)
            if (r1 == 0) goto L15
            Hd.x r2 = new Hd.x
            Hd.l r3 = r8.f6293b
            Hd.y r7 = r8.f6294c
            r4 = r9
            r5 = r10
            r6 = r11
            r2.<init>(r3, r4, r5, r6, r7)
            return r2
        L15:
            r5 = r10
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "%s is not supported byt this factory. Supported encodings are: %s."
            java.lang.Object[] r10 = new java.lang.Object[]{r5, r0}
            java.lang.String r9 = java.lang.String.format(r9, r10)
            r8.<init>(r9)
            throw r8
    }
}
