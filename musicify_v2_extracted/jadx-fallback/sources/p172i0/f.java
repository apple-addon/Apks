package p172i0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p172i0.c f59405a;

    public f(p172i0.c r1) {
            r0 = this;
            r0.<init>()
            r0.f59405a = r1
            return
    }

    @Override // p506z0.Q
    public final void dispose() {
            r0 = this;
            i0.c r0 = r0.f59405a
            z0.C0 r0 = r0.f59395c
            java.lang.Object r0 = r0.getValue()
            i0.c$a r0 = (i0.c.a) r0
            if (r0 == 0) goto Lf
            r0.close()
        Lf:
            return
    }
}
