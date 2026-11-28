package p276N2;

import android.content.Context;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p215K2.C3099P;
import p215K2.C3119f;
import p215K2.C3133m;
import p215K2.InterfaceC3113c;
import p215K2.InterfaceC3117e;
import p236L2.C3440a;
import p236L2.C3441b;
import p292Nj.InterfaceC4052G;
import p296O2.AbstractC4310e;
import p296O2.C4308c;
import p296O2.C4309d;
import p296O2.C4312g;
import p803oi.InterfaceC21233l;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: N2.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3806c {

    /* JADX INFO: renamed from: a */
    public final String f12819a;

    /* JADX INFO: renamed from: b */
    public final C3441b<AbstractC4310e> f12820b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC21233l<Context, List<InterfaceC3117e<AbstractC4310e>>> f12821c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC4052G f12822d;

    /* JADX INFO: renamed from: e */
    public final Object f12823e;

    /* JADX INFO: renamed from: f */
    public volatile C4308c f12824f;

    /* JADX WARN: Multi-variable type inference failed */
    public C3806c(String name, C3441b<AbstractC4310e> c3441b, InterfaceC21233l<? super Context, ? extends List<? extends InterfaceC3117e<AbstractC4310e>>> interfaceC21233l, InterfaceC4052G interfaceC4052G) {
        C19981l.m26525g(name, "name");
        this.f12819a = name;
        this.f12820b = c3441b;
        this.f12821c = interfaceC21233l;
        this.f12822d = interfaceC4052G;
        this.f12823e = new Object();
    }

    /* JADX INFO: renamed from: a */
    public final Object m5777a(Object obj, InterfaceC23823l property) {
        C4308c c4308c;
        Context thisRef = (Context) obj;
        C19981l.m26525g(thisRef, "thisRef");
        C19981l.m26525g(property, "property");
        C4308c c4308c2 = this.f12824f;
        if (c4308c2 != null) {
            return c4308c2;
        }
        synchronized (this.f12823e) {
            try {
                if (this.f12824f == null) {
                    Context applicationContext = thisRef.getApplicationContext();
                    InterfaceC3113c c3440a = this.f12820b;
                    InterfaceC21233l<Context, List<InterfaceC3117e<AbstractC4310e>>> interfaceC21233l = this.f12821c;
                    C19981l.m26524f(applicationContext, "applicationContext");
                    List<InterfaceC3117e<AbstractC4310e>> migrations = interfaceC21233l.invoke(applicationContext);
                    InterfaceC4052G interfaceC4052G = this.f12822d;
                    C3805b c3805b = new C3805b(applicationContext, this);
                    C19981l.m26525g(migrations, "migrations");
                    C3099P c3099p = new C3099P(C4312g.f14606a, new C4309d(c3805b));
                    if (c3440a == null) {
                        c3440a = new C3440a();
                    }
                    this.f12824f = new C4308c(new C4308c(new C3133m(c3099p, C0354c.m568l(new C3119f(migrations, null)), c3440a, interfaceC4052G)));
                }
                c4308c = this.f12824f;
                C19981l.m26522d(c4308c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c4308c;
    }
}
