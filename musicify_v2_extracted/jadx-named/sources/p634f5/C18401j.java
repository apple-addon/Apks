package p634f5;

import androidx.room.InterfaceC9464G;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: f5.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.room.coroutines.PooledConnectionImpl", m24904f = "ConnectionPoolImpl.kt", m24905l = {543}, m24906m = "beginTransaction")
public final class C18401j extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C18400i f59507a;

    /* JADX INFO: renamed from: b */
    public InterfaceC9464G.a f59508b;

    /* JADX INFO: renamed from: c */
    public C18396e f59509c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f59510d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C18400i f59511e;

    /* JADX INFO: renamed from: f */
    public int f59512f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18401j(C18400i c18400i, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f59511e = c18400i;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f59510d = obj;
        this.f59512f |= Integer.MIN_VALUE;
        return this.f59511e.m24565e(null, this);
    }
}
