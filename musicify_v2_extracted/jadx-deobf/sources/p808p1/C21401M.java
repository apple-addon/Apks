package p808p1;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: p1.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.ui.platform.AndroidPlatformTextInputSession", m24904f = "AndroidPlatformTextInputSession.android.kt", m24905l = {71}, m24906m = "startInputMethod", m24907v = 1)
public final class C21401M extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f69500a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C21407P f69501b;

    /* JADX INFO: renamed from: c */
    public int f69502c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21401M(C21407P c21407p, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f69501b = c21407p;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f69500a = obj;
        this.f69502c |= Integer.MIN_VALUE;
        return this.f69501b.mo28154a(null, this);
    }
}
