package p757m1;

import kotlin.Unit;
import p253M0.AbstractC3574g;
import p457W.C7281C0;
import p786o1.C20956E;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25521F0;

/* JADX INFO: renamed from: m1.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20499V implements C20483M0.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C20488P f66579a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f66580b;

    public C20499V(C20488P c20488p, Object obj) {
        this.f66579a = c20488p;
        this.f66580b = obj;
    }

    @Override // p757m1.C20483M0.a
    /* JADX INFO: renamed from: a */
    public final boolean mo27030a() {
        InterfaceC25521F0 interfaceC25521F0;
        C20488P.b bVarM27053c = m27053c();
        if (bVarM27053c == null || (interfaceC25521F0 = bVarM27053c.f66536f) == null) {
            return true;
        }
        return interfaceC25521F0.mo31683a();
    }

    @Override // p757m1.C20483M0.a
    public final C20483M0.b apply() {
        C20488P.b bVarM27053c = m27053c();
        C20488P c20488p = this.f66579a;
        if (bVarM27053c != null) {
            c20488p.m27040c(bVarM27053c, false);
        }
        return c20488p.m27041f(this.f66580b);
    }

    @Override // p757m1.C20483M0.a
    /* JADX INFO: renamed from: b */
    public final boolean mo27031b(C7281C0 c7281c0) {
        C20488P.b bVarM27053c = m27053c();
        InterfaceC25521F0 interfaceC25521F0 = bVarM27053c != null ? bVarM27053c.f66536f : null;
        if (interfaceC25521F0 == null || interfaceC25521F0.mo31683a()) {
            return true;
        }
        C20488P c20488p = this.f66579a;
        AbstractC3574g abstractC3574gM5511a = AbstractC3574g.a.m5511a();
        InterfaceC21233l<Object, Unit> interfaceC21233lMo5485e = abstractC3574gM5511a != null ? abstractC3574gM5511a.mo5485e() : null;
        AbstractC3574g abstractC3574gM5512b = AbstractC3574g.a.m5512b(abstractC3574gM5511a);
        try {
            C20956E c20956e = c20488p.f66516a;
            c20956e.f68140T = true;
            try {
                boolean zMo31684b = interfaceC25521F0.mo31684b(c7281c0);
                c20956e.f68140T = false;
                AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
                return zMo31684b;
            } catch (Throwable th2) {
                bVarM27053c.getClass();
                throw th2;
            }
        } catch (Throwable th3) {
            AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
            throw th3;
        }
    }

    /* JADX INFO: renamed from: c */
    public final C20488P.b m27053c() {
        C20488P c20488p = this.f66579a;
        C20956E c20956eM2072d = c20488p.f66525k.m2072d(this.f66580b);
        if (c20956eM2072d != null) {
            return c20488p.f66521f.m2072d(c20956eM2072d);
        }
        return null;
    }

    @Override // p757m1.C20483M0.a
    public final void cancel() {
        C20488P.b bVarM27053c = m27053c();
        if ((bVarM27053c != null ? bVarM27053c.f66536f : null) != null) {
            C20488P.m27038b(this.f66579a, this.f66580b);
        }
    }
}
