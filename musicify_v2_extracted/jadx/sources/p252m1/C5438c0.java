package p252m1;

import androidx.compose.ui.platform.a;
import java.util.Map;
import kotlin.Unit;
import p291o1.L;
import p308oi.l;

/* JADX INFO: renamed from: m1.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5438c0 implements InterfaceC5436b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f64955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f64956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<AbstractC5433a, Integer> f64957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a.C0347a.c f64958d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f64959e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC5440d0 f64960f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l<y0.a, Unit> f64961g;

    public C5438c0(int i10, int i11, Map map, a.C0347a.c cVar, InterfaceC5440d0 interfaceC5440d0, l lVar) {
        this.f64959e = i10;
        this.f64960f = interfaceC5440d0;
        this.f64961g = lVar;
        this.f64955a = i10;
        this.f64956b = i11;
        this.f64957c = map;
        this.f64958d = cVar;
    }

    @Override // p252m1.InterfaceC5436b0
    public final int e() {
        return this.f64956b;
    }

    @Override // p252m1.InterfaceC5436b0
    public final int g() {
        return this.f64955a;
    }

    @Override // p252m1.InterfaceC5436b0
    public final Map<AbstractC5433a, Integer> j() {
        return this.f64957c;
    }

    @Override // p252m1.InterfaceC5436b0
    public final void n() {
        InterfaceC5440d0 interfaceC5440d0 = this.f64960f;
        boolean z10 = interfaceC5440d0 instanceof L;
        l<y0.a, Unit> lVar = this.f64961g;
        if (z10) {
            lVar.invoke(((L) interfaceC5440d0).f66554x);
            return;
        }
        lVar.invoke(new J0(this.f64959e, interfaceC5440d0.getLayoutDirection(), interfaceC5440d0.getDensity(), interfaceC5440d0.y1()));
    }

    @Override // p252m1.InterfaceC5436b0
    public final l<H0, Unit> o() {
        return this.f64958d;
    }
}
