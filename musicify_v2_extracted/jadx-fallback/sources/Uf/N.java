package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N extends Uf.AbstractC2476b<java.lang.Object> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.util.Iterator f22709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Tf.j f22710d;

    public N(java.util.Iterator r1, Tf.j r2) {
            r0 = this;
            r0.f22709c = r1
            r0.f22710d = r2
            r0.<init>()
            return
    }

    @Override // Uf.AbstractC2476b
    public final java.lang.Object a() {
            r2 = this;
        L0:
            java.util.Iterator r0 = r2.f22709c
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L15
            java.lang.Object r0 = r0.next()
            Tf.j r1 = r2.f22710d
            boolean r1 = r1.apply(r0)
            if (r1 == 0) goto L0
            return r0
        L15:
            Uf.b$b r0 = Uf.AbstractC2476b.EnumC0237b.DONE
            r2.f22738a = r0
            r2 = 0
            return r2
    }
}
