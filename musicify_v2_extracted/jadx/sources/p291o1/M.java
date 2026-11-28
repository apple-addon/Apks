package p291o1;

import androidx.compose.ui.platform.a;
import java.util.Map;
import kotlin.Unit;
import p252m1.AbstractC5433a;
import p252m1.H0;
import p252m1.InterfaceC5436b0;
import p252m1.y0;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M implements InterfaceC5436b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f66566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map<AbstractC5433a, Integer> f66567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a.C0347a.c f66568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l<y0.a, Unit> f66569e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ L f66570f;

    public M(int i10, int i11, Map map, a.C0347a.c cVar, l lVar, L l) {
        this.f66565a = i10;
        this.f66566b = i11;
        this.f66567c = map;
        this.f66568d = cVar;
        this.f66569e = lVar;
        this.f66570f = l;
    }

    @Override // p252m1.InterfaceC5436b0
    public final int e() {
        return this.f66566b;
    }

    @Override // p252m1.InterfaceC5436b0
    public final int g() {
        return this.f66565a;
    }

    @Override // p252m1.InterfaceC5436b0
    public final Map<AbstractC5433a, Integer> j() {
        return this.f66567c;
    }

    @Override // p252m1.InterfaceC5436b0
    public final void n() {
        this.f66569e.invoke(this.f66570f.f66554x);
    }

    @Override // p252m1.InterfaceC5436b0
    public final l<H0, Unit> o() {
        return this.f66568d;
    }
}
