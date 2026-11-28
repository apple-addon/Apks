package p976yd;

import java.lang.reflect.Method;
import p674hd.AbstractC18925G;
import p674hd.AbstractC18927I;
import p954xd.C25100c;

/* JADX INFO: renamed from: yd.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25385k extends AbstractC18927I {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: b */
    public final C25100c f87124b;

    public C25385k(Class<?> cls, C25100c c25100c) {
        super(cls);
        this.f87124b = c25100c;
    }

    @Override // p674hd.AbstractC18927I, p674hd.AbstractC18925G
    /* JADX INFO: renamed from: a */
    public final boolean mo25133a(AbstractC18925G<?> abstractC18925G) {
        if (abstractC18925G.getClass() == C25385k.class) {
            C25385k c25385k = (C25385k) abstractC18925G;
            if (c25385k.f60753a == this.f60753a && c25385k.f87124b == this.f87124b) {
                return true;
            }
        }
        return false;
    }

    @Override // p674hd.AbstractC18925G
    /* JADX INFO: renamed from: b */
    public final C25385k mo25134b(Class cls) {
        return cls == this.f60753a ? this : new C25385k(cls, this.f87124b);
    }

    @Override // p674hd.AbstractC18925G
    /* JADX INFO: renamed from: c */
    public final Object mo25135c(Object obj) {
        C25100c c25100c = this.f87124b;
        try {
            Method method = c25100c.f85653j;
            return method == null ? c25100c.f85654k.get(obj) : method.invoke(obj, null);
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception e11) {
            throw new IllegalStateException("Problem accessing property '" + c25100c.f85647c.f62695a + "': " + e11.getMessage(), e11);
        }
    }

    @Override // p674hd.AbstractC18925G
    /* JADX INFO: renamed from: e */
    public final C25385k mo25137e() {
        return this;
    }
}
