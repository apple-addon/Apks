package p906v1;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p002A1.C0032m;

/* JADX INFO: renamed from: v1.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.ui.scrollcapture.RelativeScroller", m24904f = "ComposeScrollCaptureCallback.android.kt", m24905l = {324}, m24906m = "scrollBy", m24907v = 1)
public final class C23629g extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f78931a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0032m f78932b;

    /* JADX INFO: renamed from: c */
    public int f78933c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23629g(C0032m c0032m, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f78932b = c0032m;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f78931a = obj;
        this.f78933c |= Integer.MIN_VALUE;
        return this.f78932b.m110b(0.0f, this);
    }
}
