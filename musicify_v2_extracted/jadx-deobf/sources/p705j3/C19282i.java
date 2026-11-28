package p705j3;

import android.content.Context;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p334Pj.InterfaceC4684j;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: j3.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.session.Session", m24904f = "Session.kt", m24905l = {93, 95}, m24906m = "receiveEvents", m24907v = 1)
public final class C19282i extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Context f61646a;

    /* JADX INFO: renamed from: b */
    public InterfaceC21233l f61647b;

    /* JADX INFO: renamed from: c */
    public InterfaceC4684j f61648c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f61649d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC19283j f61650e;

    /* JADX INFO: renamed from: f */
    public int f61651f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19282i(AbstractC19283j abstractC19283j, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f61650e = abstractC19283j;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f61649d = obj;
        this.f61651f |= Integer.MIN_VALUE;
        return this.f61650e.m25629g(null, null, this);
    }
}
