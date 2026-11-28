package Tf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends Tf.q.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Tf.o f21497g;

    public n(Tf.o r1, Tf.q r2, java.lang.CharSequence r3) {
            r0 = this;
            r0.f21497g = r1
            r0.<init>(r2, r3)
            return
    }

    @Override // Tf.q.b
    public final int a(int r1) {
            r0 = this;
            int r1 = r1 + 1
            return r1
    }

    @Override // Tf.q.b
    public final int b(int r4) {
            r3 = this;
            Tf.o r0 = r3.f21497g
            Tf.c$f r0 = r0.f21498a
            java.lang.CharSequence r3 = r3.f21504c
            int r1 = r3.length()
            F3.m.v(r4, r1)
        Ld:
            if (r4 >= r1) goto L1d
            char r2 = r3.charAt(r4)
            boolean r2 = r0.c(r2)
            if (r2 == 0) goto L1a
            return r4
        L1a:
            int r4 = r4 + 1
            goto Ld
        L1d:
            r3 = -1
            return r3
    }
}
