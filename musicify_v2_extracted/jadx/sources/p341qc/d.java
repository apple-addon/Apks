package p341qc;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.widget.nowplaying.NowPlayingWidget", f = "NowPlayingWidget.kt", l = {74}, m = "provideGlance")
public final class d extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f74170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f74171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f74172c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(c cVar, c cVar2) {
        super(cVar2);
        this.f74171b = cVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f74170a = obj;
        this.f74172c |= Integer.MIN_VALUE;
        return this.f74171b.e(null, null, this);
    }
}
