package Je;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T implements S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1503f f9348a;

    static {
        int i10 = AbstractC1515s.f9366c;
        Object[] objArr = C1518v.f9373j;
        new C1519w("FIDO");
        f9348a = new C1503f(Boolean.FALSE);
    }

    @Override // Je.S
    public final boolean a() {
        f9348a.getClass();
        if (C1502e.f9352b == null) {
            C1502e.f9352b = new C1501d();
        }
        synchronized (C1502e.f9351a) {
        }
        throw new IllegalStateException("Must call PhenotypeContext.setContext() first");
    }
}
