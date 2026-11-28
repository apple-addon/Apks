package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M0 implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I.C0 f6632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I.C0.a f6633b;

    public M0(I.C0 r1, I.C0.a r2) {
            r0 = this;
            r0.<init>()
            r0.f6632a = r1
            r0.f6633b = r2
            return
    }

    @Override // p506z0.Q
    public final void dispose() {
            r1 = this;
            I.C0 r0 = r1.f6632a
            r0.getClass()
            I.C0$a r1 = r1.f6633b
            z0.C0 r1 = r1.f6570b
            java.lang.Object r1 = r1.getValue()
            I.C0$a$a r1 = (I.C0.a.C0066a) r1
            if (r1 == 0) goto L18
            I.C0<S>$d<T, V extends I.s> r1 = r1.f6572a
            M0.q<I.C0<S>$d<?, ?>> r0 = r0.f6566i
            r0.remove(r1)
        L18:
            return
    }
}
