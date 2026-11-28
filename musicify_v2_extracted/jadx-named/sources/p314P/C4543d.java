package p314P;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: P.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior", m24904f = "SnapFlingBehavior.kt", m24905l = {114}, m24906m = "fling", m24907v = 1)
public final class C4543d extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public InterfaceC21233l f15390a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f15391b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C4548i f15392c;

    /* JADX INFO: renamed from: d */
    public int f15393d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4543d(C4548i c4548i, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f15392c = c4548i;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f15391b = obj;
        this.f15393d |= Integer.MIN_VALUE;
        return this.f15392c.m6855d(null, 0.0f, null, this);
    }
}
