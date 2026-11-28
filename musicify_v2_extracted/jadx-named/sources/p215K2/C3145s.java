package p215K2;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p537Zj.C8348c;

/* JADX INFO: renamed from: K2.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.datastore.core.DataStoreImpl", m24904f = "DataStoreImpl.kt", m24905l = {544}, m24906m = "incrementCollector")
public final class C3145s extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C3133m f10210a;

    /* JADX INFO: renamed from: b */
    public C8348c f10211b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f10212c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C3133m<Object> f10213d;

    /* JADX INFO: renamed from: e */
    public int f10214e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3145s(C3133m c3133m, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f10213d = c3133m;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f10212c = obj;
        this.f10214e |= Integer.MIN_VALUE;
        return C3133m.m4923d(this.f10213d, this);
    }
}
