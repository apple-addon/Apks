package p477X;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p170I.InterfaceC2125l;

/* JADX INFO: renamed from: X.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.pager.PagerState", m24904f = "PagerState.kt", m24905l = {663, 670}, m24906m = "animateScrollToPage", m24907v = 1)
public final class C7528P extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public int f25547a;

    /* JADX INFO: renamed from: b */
    public InterfaceC2125l f25548b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f25549c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC7532U f25550d;

    /* JADX INFO: renamed from: e */
    public int f25551e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7528P(AbstractC7532U abstractC7532U, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f25550d = abstractC7532U;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f25549c = obj;
        this.f25551e |= Integer.MIN_VALUE;
        return this.f25550d.m9979f(0, null, this);
    }
}
