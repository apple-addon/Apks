package p281nc;

import kotlin.jvm.internal.F;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.widget.charts.ChartsWidgetRepository", f = "ChartsWidgetRepository.kt", l = {40, 46}, m = "queryPlaylist")
public final class l extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public F f65843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f65844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f65845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f65846d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, c cVar) {
        super(cVar);
        this.f65845c = mVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f65844b = obj;
        this.f65846d |= Integer.MIN_VALUE;
        return this.f65845c.m(null, this);
    }
}
