package p024b0;

import C4.f;
import K.K0;
import K.L0;
import K.O0;
import O.e1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p308oi.p;
import p506z0.M;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I1 implements e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e1 f34255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final M f34256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final M f34257c;

    public I1(e1 e1Var, J1 j10) {
        this.f34255a = e1Var;
        this.f34256b = f.f(new K0(j10, 1));
        this.f34257c = f.f(new L0(j10, 3));
    }

    @Override // O.e1
    public final Object a(O0 o10, p<? super O.O0, ? super Continuation<? super Unit>, ? extends Object> pVar, Continuation<? super Unit> continuation) {
        return this.f34255a.a(o10, pVar, continuation);
    }

    @Override // O.e1
    public final boolean b() {
        return this.f34255a.b();
    }

    @Override // O.e1
    public final boolean c() {
        return ((Boolean) this.f34257c.getValue()).booleanValue();
    }

    @Override // O.e1
    public final boolean d() {
        return ((Boolean) this.f34256b.getValue()).booleanValue();
    }

    @Override // O.e1
    public final float e(float f10) {
        return this.f34255a.e(f10);
    }
}
