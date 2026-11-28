package p634f5;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: f5.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.room.coroutines.PooledConnectionImpl", m24904f = "ConnectionPoolImpl.kt", m24905l = {554}, m24906m = "usePrepared")
public final class C18404m<R> extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C18400i f59525a;

    /* JADX INFO: renamed from: b */
    public String f59526b;

    /* JADX INFO: renamed from: c */
    public InterfaceC21233l f59527c;

    /* JADX INFO: renamed from: d */
    public C18396e f59528d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f59529e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C18400i f59530f;

    /* JADX INFO: renamed from: g */
    public int f59531g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18404m(C18400i c18400i, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f59530f = c18400i;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f59529e = obj;
        this.f59531g |= Integer.MIN_VALUE;
        return this.f59530f.mo13856c(null, null, this);
    }
}
