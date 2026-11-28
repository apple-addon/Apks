package p446w0;

import I.C1230b0;
import K.O0;
import K.Q0;
import K.R0;
import Nj.C1709l;
import Nj.H;
import kotlin.Unit;
import p129fi.a;
import p150gi.i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q0 f79264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1230b0<Boolean> f79265b = new C1230b0<>(Boolean.FALSE);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C1709l f79266c;

    public i6(Q0 q2) {
        this.f79264a = q2;
    }

    public final void a() {
        this.f79265b.I(Boolean.FALSE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean b() {
        C1230b0<Boolean> c1230b0 = this.f79265b;
        return ((Boolean) c1230b0.f6712b.getValue()).booleanValue() || ((Boolean) c1230b0.f6713c.getValue()).booleanValue();
    }

    public final Object c(O0 o10, i iVar) {
        g6 g6Var = new g6(this, new h6(this, null), o10, null);
        Q0 q2 = this.f79264a;
        q2.getClass();
        Object objE = H.e(new R0(o10, q2, g6Var, null), iVar);
        return objE == a.COROUTINE_SUSPENDED ? objE : Unit.f62964a;
    }
}
