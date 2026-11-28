package bg;

import java.security.GeneralSecurityException;
import java.util.Set;

/* JADX INFO: renamed from: bg.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10035n implements C10037p.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC10027f f36704a;

    public C10035n(AbstractC10027f abstractC10027f) {
        this.f36704a = abstractC10027f;
    }

    @Override // bg.C10037p.a
    /* JADX INFO: renamed from: a */
    public final Class<?> mo14293a() {
        return this.f36704a.getClass();
    }

    @Override // bg.C10037p.a
    /* JADX INFO: renamed from: b */
    public final Set<Class<?>> mo14294b() {
        return this.f36704a.f36689b.keySet();
    }

    @Override // bg.C10037p.a
    /* JADX INFO: renamed from: c */
    public final C10025d mo14295c(Class cls) throws GeneralSecurityException {
        try {
            return new C10025d(this.f36704a, cls);
        } catch (IllegalArgumentException e10) {
            throw new GeneralSecurityException("Primitive type not supported", e10);
        }
    }

    @Override // bg.C10037p.a
    /* JADX INFO: renamed from: d */
    public final C10025d mo14296d() {
        AbstractC10027f abstractC10027f = this.f36704a;
        return new C10025d(abstractC10027f, abstractC10027f.f36690c);
    }
}
