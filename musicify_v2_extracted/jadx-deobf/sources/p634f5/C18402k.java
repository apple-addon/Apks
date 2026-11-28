package p634f5;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: f5.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.room.coroutines.PooledConnectionImpl", m24904f = "ConnectionPoolImpl.kt", m24905l = {543}, m24906m = "endTransaction")
public final class C18402k extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C18400i f59513a;

    /* JADX INFO: renamed from: b */
    public C18396e f59514b;

    /* JADX INFO: renamed from: c */
    public boolean f59515c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f59516d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C18400i f59517e;

    /* JADX INFO: renamed from: f */
    public int f59518f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18402k(C18400i c18400i, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f59517e = c18400i;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f59516d = obj;
        this.f59518f |= Integer.MIN_VALUE;
        return this.f59517e.m24566f(false, this);
    }
}
