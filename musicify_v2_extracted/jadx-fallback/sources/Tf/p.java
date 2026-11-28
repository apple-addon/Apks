package Tf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p extends Tf.q.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Tf.q.a f21499g;

    public p(Tf.q.a r1, Tf.q r2, java.lang.CharSequence r3) {
            r0 = this;
            r0.f21499g = r1
            r0.<init>(r2, r3)
            return
    }

    @Override // Tf.q.b
    public final int a(int r1) {
            r0 = this;
            Tf.q$a r0 = r0.f21499g
            java.lang.String r0 = r0.f21503a
            int r0 = r0.length()
            int r0 = r0 + r1
            return r0
    }

    @Override // Tf.q.b
    public final int b(int r7) {
            r6 = this;
            Tf.q$a r0 = r6.f21499g
            java.lang.String r1 = r0.f21503a
            int r1 = r1.length()
            java.lang.CharSequence r6 = r6.f21504c
            int r2 = r6.length()
            int r2 = r2 - r1
        Lf:
            if (r7 > r2) goto L29
            r3 = 0
        L12:
            if (r3 >= r1) goto L28
            int r4 = r3 + r7
            char r4 = r6.charAt(r4)
            java.lang.String r5 = r0.f21503a
            char r5 = r5.charAt(r3)
            if (r4 == r5) goto L25
            int r7 = r7 + 1
            goto Lf
        L25:
            int r3 = r3 + 1
            goto L12
        L28:
            return r7
        L29:
            r6 = -1
            return r6
    }
}
