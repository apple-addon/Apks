package p252m1;

import androidx.compose.ui.platform.a;
import java.util.Map;
import kotlin.Unit;
import p308oi.l;

/* JADX INFO: renamed from: m1.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5441e implements InterfaceC5436b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f64962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f64963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<AbstractC5433a, Integer> f64964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a.C0347a.c f64965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l<y0.a, Unit> f64966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C5443f f64967f;

    public C5441e(int i10, int i11, Map map, a.C0347a.c cVar, l lVar, C5443f c5443f) {
        this.f64966e = lVar;
        this.f64967f = c5443f;
        this.f64962a = i10;
        this.f64963b = i11;
        this.f64964c = map;
        this.f64965d = cVar;
    }

    @Override // p252m1.InterfaceC5436b0
    public final int e() {
        return this.f64963b;
    }

    @Override // p252m1.InterfaceC5436b0
    public final int g() {
        return this.f64962a;
    }

    @Override // p252m1.InterfaceC5436b0
    public final Map<AbstractC5433a, Integer> j() {
        return this.f64964c;
    }

    @Override // p252m1.InterfaceC5436b0
    public final void n() {
        this.f64966e.invoke(this.f64967f.f64968a.f66554x);
    }

    @Override // p252m1.InterfaceC5436b0
    public final l<H0, Unit> o() {
        return this.f64965d;
    }
}
