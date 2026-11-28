package p469Wb;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Wb.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.ui.component.swipeactions.SwipeActionsState", m24904f = "SwipeActionsState.kt", m24905l = {383}, m24906m = "settle")
public final class C7463z extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C7435A f25318a;

    /* JADX INFO: renamed from: b */
    public float f25319b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f25320c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C7435A f25321d;

    /* JADX INFO: renamed from: e */
    public int f25322e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7463z(C7435A c7435a, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f25321d = c7435a;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f25320c = obj;
        this.f25322e |= Integer.MIN_VALUE;
        return this.f25321d.m9886g(0.0f, this);
    }
}
