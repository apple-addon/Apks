package p326pg;

import J3.C1367y;
import Od.h;
import Pg.a;
import Pg.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t<T> implements b<T>, a<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C1367y f68599c = new C1367y();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final s f68600d = new s();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a.InterfaceC0161a<T> f68601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile b<T> f68602b;

    public t(C1367y c1367y, b bVar) {
        this.f68601a = c1367y;
        this.f68602b = bVar;
    }

    public final void a(a.InterfaceC0161a<T> interfaceC0161a) {
        b<T> bVar;
        b<T> bVar2;
        b<T> bVar3 = this.f68602b;
        s sVar = f68600d;
        if (bVar3 != sVar) {
            interfaceC0161a.d(bVar3);
            return;
        }
        synchronized (this) {
            bVar = this.f68602b;
            if (bVar != sVar) {
                bVar2 = bVar;
            } else {
                this.f68601a = new h(this.f68601a, interfaceC0161a);
                bVar2 = null;
            }
        }
        if (bVar2 != null) {
            interfaceC0161a.d(bVar);
        }
    }

    @Override // Pg.b
    public final T get() {
        return this.f68602b.get();
    }
}
