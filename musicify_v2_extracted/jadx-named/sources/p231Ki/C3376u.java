package p231Ki;

import dj.C18167f;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.WildcardType;
import p435Ui.InterfaceC6847h;

/* JADX INFO: renamed from: Ki.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3376u extends AbstractC3363h implements InterfaceC6847h {

    /* JADX INFO: renamed from: b */
    public final Class<?> f11387b;

    public C3376u(C18167f c18167f, Class<?> cls) {
        super(c18167f);
        this.f11387b = cls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p435Ui.InterfaceC6847h
    /* JADX INFO: renamed from: a */
    public final AbstractC3352G mo5257a() {
        Class<?> cls = this.f11387b;
        if (cls.isPrimitive()) {
            return new C3350E(cls);
        }
        if ((cls instanceof GenericArrayType) || cls.isArray()) {
            return new C3366k(cls);
        }
        return cls instanceof WildcardType ? new C3355J((WildcardType) cls) : new C3377v(cls);
    }
}
