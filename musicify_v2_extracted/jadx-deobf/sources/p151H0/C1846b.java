package p151H0;

import kotlin.Unit;
import kotlin.jvm.internal.C19962D;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: H0.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1846b implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1847c.a f5958a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1847c f5959b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19962D f5960c;

    public /* synthetic */ C1846b(C1847c.a aVar, C1847c c1847c, C19962D c19962d) {
        this.f5958a = aVar;
        this.f5959b = c1847c;
        this.f5960c = c19962d;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        int i10;
        this.f5958a.mo3060a();
        C1845a c1845a = this.f5959b.f5963c;
        int i11 = this.f5960c.f64585a;
        do {
            i10 = c1845a.get();
        } while (!c1845a.compareAndSet(i10, ((i10 >>> 27) & 15) == i11 ? i10 - 1 : i10));
        return Unit.f64582a;
    }
}
