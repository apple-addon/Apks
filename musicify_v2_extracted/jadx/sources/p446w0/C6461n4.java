package p446w0;

import I.A0;
import I.C1251m;
import I.E;
import I.InterfaceC1249l;
import K.O0;
import kotlin.Unit;
import p150gi.i;
import p308oi.a;
import p308oi.l;
import p466x0.C6752v;
import p466x0.V;

/* JADX INFO: renamed from: w0.n4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6461n4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f79429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l<EnumC6468o4, Boolean> f79430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InterfaceC1249l<Float> f79431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C6752v<EnumC6468o4> f79432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public E<Float> f79433e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public E<Float> f79434f;

    public C6461n4(boolean z10, a aVar, a aVar2, EnumC6468o4 enumC6468o4, l lVar) {
        this.f79429a = z10;
        this.f79430b = lVar;
        if (z10 && enumC6468o4 == EnumC6468o4.PartiallyExpanded) {
            throw new IllegalArgumentException("The initial value must not be set to PartiallyExpanded if skipPartiallyExpanded is set to true.");
        }
        this.f79431c = C6440k4.f79332b;
        this.f79432d = new C6752v<>(enumC6468o4, new p035bb.a(aVar, 7), aVar2, new A0(this, 17), lVar);
        this.f79433e = C1251m.d();
        this.f79434f = C1251m.d();
    }

    public static Object a(C6461n4 c6461n4, EnumC6468o4 enumC6468o4, E e10, i iVar) {
        float fA = c6461n4.f79432d.f82719k.a();
        c6461n4.getClass();
        Object objB = c6461n4.f79432d.b(enumC6468o4, O0.Default, new C6454m4(c6461n4, fA, e10, null), iVar);
        return objB == p129fi.a.COROUTINE_SUSPENDED ? objB : Unit.f62964a;
    }

    public final Object b(i iVar) {
        EnumC6468o4 enumC6468o4 = EnumC6468o4.Expanded;
        if (!this.f79430b.invoke(enumC6468o4).booleanValue()) {
            return Unit.f62964a;
        }
        Object objA = a(this, enumC6468o4, this.f79433e, iVar);
        return objA == p129fi.a.COROUTINE_SUSPENDED ? objA : Unit.f62964a;
    }

    public final Object c(i iVar) {
        EnumC6468o4 enumC6468o4 = EnumC6468o4.Hidden;
        if (!this.f79430b.invoke(enumC6468o4).booleanValue()) {
            return Unit.f62964a;
        }
        Object objA = a(this, enumC6468o4, this.f79434f, iVar);
        return objA == p129fi.a.COROUTINE_SUSPENDED ? objA : Unit.f62964a;
    }

    public final boolean d() {
        return this.f79432d.f82715g.getValue() != EnumC6468o4.Hidden;
    }

    public final Object e(i iVar) {
        if (this.f79429a) {
            throw new IllegalStateException("Attempted to animate to partial expanded when skipPartiallyExpanded was enabled. Set skipPartiallyExpanded to false to use this function.");
        }
        EnumC6468o4 enumC6468o4 = EnumC6468o4.PartiallyExpanded;
        if (!this.f79430b.invoke(enumC6468o4).booleanValue()) {
            return Unit.f62964a;
        }
        Object objA = a(this, enumC6468o4, this.f79434f, iVar);
        return objA == p129fi.a.COROUTINE_SUSPENDED ? objA : Unit.f62964a;
    }

    public final Object f(i iVar) {
        V<EnumC6468o4> vE = this.f79432d.e();
        EnumC6468o4 enumC6468o4 = EnumC6468o4.PartiallyExpanded;
        if (!vE.f(enumC6468o4)) {
            enumC6468o4 = EnumC6468o4.Expanded;
        }
        if (!this.f79430b.invoke(enumC6468o4).booleanValue()) {
            return Unit.f62964a;
        }
        Object objA = a(this, enumC6468o4, this.f79433e, iVar);
        return objA == p129fi.a.COROUTINE_SUSPENDED ? objA : Unit.f62964a;
    }
}
