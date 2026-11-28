package p565b7;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: b7.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.RadioMediaProvider", m24904f = "RadioMediaProvider.kt", m24905l = {C13449BR.horizontalPadding}, m24906m = "fetchStation")
public final class C9813S extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f35747a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9819Y f35748b;

    /* JADX INFO: renamed from: c */
    public int f35749c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9813S(C9819Y c9819y, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35748b = c9819y;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35747a = obj;
        this.f35749c |= Integer.MIN_VALUE;
        return this.f35748b.m14149j(null, this);
    }
}
