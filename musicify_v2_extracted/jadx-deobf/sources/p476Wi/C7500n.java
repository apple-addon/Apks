package p476Wi;

import dj.C18163b;
import kotlin.jvm.internal.C19981l;
import p037Bf.C0382d;
import p210Ji.C2934f;
import p210Ji.C2935g;
import p231Ki.C3361f;
import p838qj.C22852h;
import p838qj.InterfaceC22853i;

/* JADX INFO: renamed from: Wi.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7500n implements InterfaceC22853i {

    /* JADX INFO: renamed from: a */
    public final C2935g f25467a;

    /* JADX INFO: renamed from: b */
    public final C7499m f25468b;

    public C7500n(C2935g c2935g, C7499m c7499m) {
        this.f25467a = c2935g;
        this.f25468b = c7499m;
    }

    @Override // p838qj.InterfaceC22853i
    /* JADX INFO: renamed from: a */
    public final C22852h mo9952a(C18163b classId) {
        C19981l.m26525g(classId, "classId");
        C7499m c7499m = this.f25468b;
        InterfaceC7507u interfaceC7507uM9957a = C7506t.m9957a(this.f25467a, classId, C0382d.m653d(c7499m.m9948c().f76157c));
        if (interfaceC7507uM9957a == null) {
            return null;
        }
        C3361f.m5235a(((C2934f) interfaceC7507uM9957a).f9524a).equals(classId);
        return c7499m.m9951f(interfaceC7507uM9957a);
    }
}
