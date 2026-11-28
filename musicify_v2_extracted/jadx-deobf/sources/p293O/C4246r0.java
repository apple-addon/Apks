package p293O;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.jvm.internal.C19961C;

/* JADX INFO: renamed from: O.r0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic", m24904f = "MouseWheelScrollable.kt", m24905l = {C13449BR.menuAction, C13449BR.querySummarizationLink}, m24906m = "dispatchMouseWheelScroll", m24907v = 1)
public final class C4246r0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C4232m1 f14401a;

    /* JADX INFO: renamed from: b */
    public C19961C f14402b;

    /* JADX INFO: renamed from: c */
    public float f14403c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f14404d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C4237o0 f14405e;

    /* JADX INFO: renamed from: f */
    public int f14406f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4246r0(C4237o0 c4237o0, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f14405e = c4237o0;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f14404d = obj;
        this.f14406f |= Integer.MIN_VALUE;
        return C4237o0.m6404a(this.f14405e, null, null, 0.0f, 0.0f, this);
    }
}
