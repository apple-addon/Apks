package p064Ck;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Ck.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "sh.calvin.reorderable.ReorderableLazyCollectionState", m24904f = "ReorderableLazyCollection.kt", m24905l = {508, 576}, m24906m = "moveDraggingItemToEnd")
public final class C0664L extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C0663K f2241a;

    /* JADX INFO: renamed from: b */
    public C0719u0.a f2242b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f2243c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0663K<Object> f2244d;

    /* JADX INFO: renamed from: e */
    public int f2245e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0664L(C0663K c0663k, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f2244d = c0663k;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f2243c = obj;
        this.f2245e |= Integer.MIN_VALUE;
        return C0663K.m1253a(this.f2244d, null, this);
    }
}
