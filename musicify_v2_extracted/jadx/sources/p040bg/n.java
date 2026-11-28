package p040bg;

import java.security.GeneralSecurityException;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements p.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f36143a;

    public n(f fVar) {
        this.f36143a = fVar;
    }

    @Override // bg.p.a
    public final Class<?> a() {
        return this.f36143a.getClass();
    }

    @Override // bg.p.a
    public final Set<Class<?>> b() {
        return this.f36143a.f36128b.keySet();
    }

    @Override // bg.p.a
    public final d c(Class cls) throws GeneralSecurityException {
        try {
            return new d(this.f36143a, cls);
        } catch (IllegalArgumentException e10) {
            throw new GeneralSecurityException("Primitive type not supported", e10);
        }
    }

    @Override // bg.p.a
    public final d d() {
        f fVar = this.f36143a;
        return new d(fVar, fVar.f36129c);
    }
}
