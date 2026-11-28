package Ji;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements p348qj.r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ji.i f9417b = null;

    static {
            Ji.i r0 = new Ji.i
            r0.<init>()
            Ji.i.f9417b = r0
            return
    }

    @Override // p348qj.r
    public final void a(Ei.InterfaceC1069b r3) {
            r2 = this;
            java.lang.String r2 = "descriptor"
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot infer visibility for "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
    }

    @Override // p348qj.r
    public final void b(Ei.InterfaceC1072e r3, java.util.ArrayList r4) {
            r2 = this;
            java.lang.String r2 = "descriptor"
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Incomplete hierarchy for class "
            r0.<init>(r1)
            dj.f r3 = r3.getName()
            r0.append(r3)
            java.lang.String r3 = ", unresolved classes "
            r0.append(r3)
            r0.append(r4)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
    }
}
