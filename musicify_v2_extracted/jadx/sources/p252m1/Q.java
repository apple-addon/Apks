package p252m1;

import androidx.compose.ui.platform.a;
import java.util.Map;
import kotlin.Unit;
import p291o1.C5586v;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q implements InterfaceC5436b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f64896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map<AbstractC5433a, Integer> f64897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a.C0347a.c f64898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ P.c f64899e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ P f64900f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l<y0.a, Unit> f64901g;

    public Q(int i10, int i11, Map map, a.C0347a.c cVar, P.c cVar2, P p8, l lVar) {
        this.f64895a = i10;
        this.f64896b = i11;
        this.f64897c = map;
        this.f64898d = cVar;
        this.f64899e = cVar2;
        this.f64900f = p8;
        this.f64901g = lVar;
    }

    @Override // p252m1.InterfaceC5436b0
    public final int e() {
        return this.f64896b;
    }

    @Override // p252m1.InterfaceC5436b0
    public final int g() {
        return this.f64895a;
    }

    @Override // p252m1.InterfaceC5436b0
    public final Map<AbstractC5433a, Integer> j() {
        return this.f64897c;
    }

    @Override // p252m1.InterfaceC5436b0
    public final void n() {
        C5586v.a aVar;
        boolean zK0 = this.f64899e.k0();
        l<y0.a, Unit> lVar = this.f64901g;
        P p8 = this.f64900f;
        if (!zK0 || (aVar = p8.f64866a.f66494i0.f66677c.f66810A0) == null) {
            lVar.invoke(p8.f64866a.f66494i0.f66677c.f66554x);
        } else {
            lVar.invoke(aVar.f66554x);
        }
    }

    @Override // p252m1.InterfaceC5436b0
    public final l<H0, Unit> o() {
        return this.f64898d;
    }
}
