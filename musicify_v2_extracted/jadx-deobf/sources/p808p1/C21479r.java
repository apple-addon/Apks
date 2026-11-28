package p808p1;

import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: p1.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.ui.platform.AndroidComposeView", m24904f = "AndroidComposeView.android.kt", m24905l = {776}, m24906m = "textInputSession", m24907v = 1)
public final class C21479r extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f69710a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC8824a f69711b;

    /* JADX INFO: renamed from: c */
    public int f69712c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21479r(ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f69711b = viewTreeObserverOnGlobalLayoutListenerC8824a;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f69710a = obj;
        this.f69712c |= Integer.MIN_VALUE;
        return this.f69711b.mo11474b(null, this);
    }
}
