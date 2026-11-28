package p215K2;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p537Zj.C8348c;

/* JADX INFO: renamed from: K2.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.datastore.core.DataStoreImpl", m24904f = "DataStoreImpl.kt", m24905l = {544}, m24906m = "decrementCollector")
public final class C3139p extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C3133m f10194a;

    /* JADX INFO: renamed from: b */
    public C8348c f10195b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f10196c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C3133m<Object> f10197d;

    /* JADX INFO: renamed from: e */
    public int f10198e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3139p(C3133m c3133m, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f10197d = c3133m;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f10196c = obj;
        this.f10198e |= Integer.MIN_VALUE;
        return C3133m.m4921b(this.f10197d, this);
    }
}
