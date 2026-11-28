package U4;

import Qj.C1822a0;
import Qj.InterfaceC1832g;
import Qj.n0;
import T4.C2364n;
import androidx.paging.C2951y;
import androidx.paging.W;
import androidx.paging.Y;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p042bi.v;
import p312p1.T;
import p506z0.C0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1832g<W<T>> f22064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p108ei.e f22065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f22066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0 f22067d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0 f22068e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Y<T> {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final /* synthetic */ e<T> f22069m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(e<T> eVar, p108ei.e eVar2, W<T> w) {
            super(eVar2, w);
            this.f22069m = eVar;
        }

        @Override // androidx.paging.Y
        public final Unit b() {
            e<T> eVar = this.f22069m;
            eVar.f22067d.setValue(eVar.f22066c.c());
            return Unit.f62964a;
        }
    }

    public e(InterfaceC1832g<W<T>> flow) {
        l.g(flow, "flow");
        this.f22064a = flow;
        p108ei.e eVar = (p108ei.e) T.f67837x.getValue();
        this.f22065b = eVar;
        a aVar = new a(this, eVar, flow instanceof n0 ? (W) v.d0(((n0) flow).d()) : null);
        this.f22066c = aVar;
        this.f22067d = C4.f.h(aVar.c());
        C2364n c2364n = (C2364n) aVar.f32668k.f16135a.getValue();
        if (c2364n == null) {
            C2951y c2951y = h.f22080a;
            c2364n = new C2364n(c2951y.f32879a, c2951y.f32880b, c2951y.f32881c, c2951y, null);
        }
        this.f22068e = C4.f.h(c2364n);
    }

    public final Object a(p150gi.i iVar) {
        Object objCollect = this.f22066c.f32668k.f16135a.collect(new C1822a0.a(new c(this)), iVar);
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        if (objCollect != aVar) {
            objCollect = Unit.f62964a;
        }
        return objCollect == aVar ? objCollect : Unit.f62964a;
    }
}
