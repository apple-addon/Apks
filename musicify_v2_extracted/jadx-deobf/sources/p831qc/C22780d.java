package p831qc;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: qc.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.widget.nowplaying.NowPlayingWidget", m24904f = "NowPlayingWidget.kt", m24905l = {74}, m24906m = "provideGlance")
public final class C22780d extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f75878a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C22779c f75879b;

    /* JADX INFO: renamed from: c */
    public int f75880c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22780d(C22779c c22779c, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f75879b = c22779c;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f75878a = obj;
        this.f75880c |= Integer.MIN_VALUE;
        return this.f75879b.mo10643e(null, null, this);
    }
}
