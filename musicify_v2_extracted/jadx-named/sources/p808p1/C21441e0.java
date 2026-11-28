package p808p1;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: p1.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2$scope$1", m24904f = "PlatformTextInputModifierNode.kt", m24905l = {C13449BR.isHidden}, m24906m = "startInputMethod", m24907v = 1)
public final class C21441e0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f69588a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C21450h0.a f69589b;

    /* JADX INFO: renamed from: c */
    public int f69590c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21441e0(C21450h0.a aVar, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f69589b = aVar;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f69588a = obj;
        this.f69590c |= Integer.MIN_VALUE;
        return this.f69589b.mo28154a(null, this);
    }
}
