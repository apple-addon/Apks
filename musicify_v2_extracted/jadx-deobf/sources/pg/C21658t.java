package pg;

import p195J3.C2535y;
import p307Od.C4477h;
import p331Pg.InterfaceC4661a;
import p331Pg.InterfaceC4662b;

/* JADX INFO: renamed from: pg.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C21658t<T> implements InterfaceC4662b<T>, InterfaceC4661a<T> {

    /* JADX INFO: renamed from: c */
    public static final C2535y f70290c = new C2535y();

    /* JADX INFO: renamed from: d */
    public static final C21657s f70291d = new C21657s();

    /* JADX INFO: renamed from: a */
    public InterfaceC4661a.a<T> f70292a;

    /* JADX INFO: renamed from: b */
    public volatile InterfaceC4662b<T> f70293b;

    public C21658t(C2535y c2535y, InterfaceC4662b interfaceC4662b) {
        this.f70292a = c2535y;
        this.f70293b = interfaceC4662b;
    }

    /* JADX INFO: renamed from: a */
    public final void m28316a(InterfaceC4661a.a<T> aVar) {
        InterfaceC4662b<T> interfaceC4662b;
        InterfaceC4662b<T> interfaceC4662b2;
        InterfaceC4662b<T> interfaceC4662b3 = this.f70293b;
        C21657s c21657s = f70291d;
        if (interfaceC4662b3 != c21657s) {
            aVar.mo2679d(interfaceC4662b3);
            return;
        }
        synchronized (this) {
            interfaceC4662b = this.f70293b;
            if (interfaceC4662b != c21657s) {
                interfaceC4662b2 = interfaceC4662b;
            } else {
                this.f70292a = new C4477h(this.f70292a, aVar);
                interfaceC4662b2 = null;
            }
        }
        if (interfaceC4662b2 != null) {
            aVar.mo2679d(interfaceC4662b);
        }
    }

    @Override // p331Pg.InterfaceC4662b
    public final T get() {
        return this.f70293b.get();
    }
}
