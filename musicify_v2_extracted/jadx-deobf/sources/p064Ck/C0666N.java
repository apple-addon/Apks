package p064Ck;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p537Zj.InterfaceC8346a;

/* JADX INFO: renamed from: Ck.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "sh.calvin.reorderable.ReorderableLazyCollectionState", m24904f = "ReorderableLazyCollection.kt", m24905l = {846, 635, 643, 651}, m24906m = "moveItems")
public final class C0666N extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C0663K f2250a;

    /* JADX INFO: renamed from: b */
    public Object f2251b;

    /* JADX INFO: renamed from: c */
    public InterfaceC0700l f2252c;

    /* JADX INFO: renamed from: d */
    public InterfaceC8346a f2253d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f2254e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C0663K<Object> f2255f;

    /* JADX INFO: renamed from: g */
    public int f2256g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0666N(C0663K c0663k, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f2255f = c0663k;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f2254e = obj;
        this.f2256g |= Integer.MIN_VALUE;
        return C0663K.m1254b(this.f2255f, null, null, this);
    }
}
