package p293O;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: O.y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic", m24904f = "MouseWheelScrollable.kt", m24905l = {C13449BR.friendsSetting}, m24906m = "userScroll", m24907v = 1)
public final class C4267y0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f14500a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4237o0 f14501b;

    /* JADX INFO: renamed from: c */
    public int f14502c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4267y0(C4237o0 c4237o0, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f14501b = c4237o0;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f14500a = obj;
        this.f14502c |= Integer.MIN_VALUE;
        return this.f14501b.m6410g(null, null, this);
    }
}
