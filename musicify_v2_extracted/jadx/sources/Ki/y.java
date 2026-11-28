package Ki;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y extends AbstractC1635h implements Ui.m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Enum<?> f11265b;

    public y(p087dj.f fVar, Enum<?> r10) {
        super(fVar);
        this.f11265b = r10;
    }

    @Override // Ui.m
    public final p087dj.b c() {
        Class<?> enclosingClass = this.f11265b.getClass();
        if (!enclosingClass.isEnum()) {
            enclosingClass = enclosingClass.getEnclosingClass();
        }
        kotlin.jvm.internal.l.d(enclosingClass);
        return C1633f.a(enclosingClass);
    }

    @Override // Ui.m
    public final p087dj.f d() {
        return p087dj.f.o(this.f11265b.name());
    }
}
