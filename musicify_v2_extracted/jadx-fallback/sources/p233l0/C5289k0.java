package p233l0;

/* JADX INFO: renamed from: l0.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5289k0 implements E1.InterfaceC1051j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E1.InterfaceC1051j[] f63309a;

    public C5289k0(E1.InterfaceC1051j[] r1) {
            r0 = this;
            r0.<init>()
            r0.f63309a = r1
            return
    }

    @Override // E1.InterfaceC1051j
    public final void a(E1.C1054m r4) {
            r3 = this;
            E1.j[] r3 = r3.f63309a
            int r0 = r3.length
            r1 = 0
        L4:
            if (r1 >= r0) goto Le
            r2 = r3[r1]
            r2.a(r4)
            int r1 = r1 + 1
            goto L4
        Le:
            return
    }
}
