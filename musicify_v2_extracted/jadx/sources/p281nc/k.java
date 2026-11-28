package p281nc;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.widget.charts.ChartsWidgetRepository", f = "ChartsWidgetRepository.kt", l = {92}, m = "getChartsList")
public final class k extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f65838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f65839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f65840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f65841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f65842e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(m mVar, c cVar) {
        super(cVar);
        this.f65841d = mVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f65840c = obj;
        this.f65842e |= Integer.MIN_VALUE;
        return this.f65841d.k(null, this);
    }
}
