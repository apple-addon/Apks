package p808p1;

import androidx.compose.p555ui.platform.ViewOnAttachStateChangeListenerC8825b;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p108F.C1176C;
import p334Pj.InterfaceC4684j;

/* JADX INFO: renamed from: p1.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat", m24904f = "AndroidComposeViewAccessibilityDelegateCompat.android.kt", m24905l = {2196, 2231}, m24906m = "boundsUpdatesEventLoop$ui", m24907v = 1)
public final class C21485t extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C1176C f69718a;

    /* JADX INFO: renamed from: b */
    public InterfaceC4684j f69719b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f69720c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ViewOnAttachStateChangeListenerC8825b f69721d;

    /* JADX INFO: renamed from: e */
    public int f69722e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21485t(ViewOnAttachStateChangeListenerC8825b viewOnAttachStateChangeListenerC8825b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f69721d = viewOnAttachStateChangeListenerC8825b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f69720c = obj;
        this.f69722e |= Integer.MIN_VALUE;
        return this.f69721d.m11514l(this);
    }
}
