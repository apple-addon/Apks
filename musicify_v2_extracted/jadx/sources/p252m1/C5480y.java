package p252m1;

import androidx.compose.ui.platform.a;
import java.util.Map;
import kotlin.Unit;
import p308oi.l;

/* JADX INFO: renamed from: m1.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5480y implements InterfaceC5436b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f65015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f65016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map<AbstractC5433a, Integer> f65017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a.C0347a.c f65018d;

    public C5480y(int i10, int i11, Map map, a.C0347a.c cVar) {
        this.f65015a = i10;
        this.f65016b = i11;
        this.f65017c = map;
        this.f65018d = cVar;
    }

    @Override // p252m1.InterfaceC5436b0
    public final int e() {
        return this.f65016b;
    }

    @Override // p252m1.InterfaceC5436b0
    public final int g() {
        return this.f65015a;
    }

    @Override // p252m1.InterfaceC5436b0
    public final Map<AbstractC5433a, Integer> j() {
        return this.f65017c;
    }

    @Override // p252m1.InterfaceC5436b0
    public final l<H0, Unit> o() {
        return this.f65018d;
    }

    @Override // p252m1.InterfaceC5436b0
    public final void n() {
    }
}
