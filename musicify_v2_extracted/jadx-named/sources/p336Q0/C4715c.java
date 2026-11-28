package p336Q0;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p334Pj.InterfaceC4684j;

/* JADX INFO: renamed from: Q0.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.ui.contentcapture.AndroidContentCaptureManager", m24904f = "AndroidContentCaptureManager.android.kt", m24905l = {C13449BR.imageHeight, C13449BR.includedLayoutMargins}, m24906m = "boundsUpdatesEventLoop$ui", m24907v = 1)
public final class C4715c extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public InterfaceC4684j f15798a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f15799b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ViewOnAttachStateChangeListenerC4713a f15800c;

    /* JADX INFO: renamed from: d */
    public int f15801d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4715c(ViewOnAttachStateChangeListenerC4713a viewOnAttachStateChangeListenerC4713a, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f15800c = viewOnAttachStateChangeListenerC4713a;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f15799b = obj;
        this.f15801d |= Integer.MIN_VALUE;
        return this.f15800c.m6988a(this);
    }
}
