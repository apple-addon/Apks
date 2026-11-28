package hk;

/* JADX INFO: renamed from: hk.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5034p extends hk.C5033o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f59367c;

    public C5034p(hk.H r1, boolean r2) {
            r0 = this;
            r0.<init>(r1)
            r0.f59367c = r2
            return
    }

    @Override // hk.C5033o
    public final void j(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r1.f59367c
            if (r0 == 0) goto Ld
            super.j(r2)
            return
        Ld:
            r1.h(r2)
            return
    }
}
