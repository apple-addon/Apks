package Ki;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f11252a = new m();

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        String simpleName = ((Class) obj).getSimpleName();
        if (!p087dj.f.p(simpleName)) {
            simpleName = null;
        }
        if (simpleName != null) {
            return p087dj.f.o(simpleName);
        }
        return null;
    }
}
