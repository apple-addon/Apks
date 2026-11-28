package p498yd;

import java.lang.reflect.Method;
import p164hd.G;
import p164hd.I;
import p478xd.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends I {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f85230b;

    public k(Class<?> cls, c cVar) {
        super(cls);
        this.f85230b = cVar;
    }

    @Override // p164hd.I, p164hd.G
    public final boolean a(G<?> g10) {
        if (g10.getClass() == k.class) {
            k kVar = (k) g10;
            if (kVar.f59193a == this.f59193a && kVar.f85230b == this.f85230b) {
                return true;
            }
        }
        return false;
    }

    @Override // p164hd.G
    public final k b(Class cls) {
        return cls == this.f59193a ? this : new k(cls, this.f85230b);
    }

    @Override // p164hd.G
    public final Object c(Object obj) {
        c cVar = this.f85230b;
        try {
            Method method = cVar.f83798j;
            return method == null ? cVar.f83799k.get(obj) : method.invoke(obj, null);
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception e11) {
            throw new IllegalStateException("Problem accessing property '" + cVar.f83792c.f61106a + "': " + e11.getMessage(), e11);
        }
    }

    @Override // p164hd.G
    public final k e() {
        return this;
    }
}
