package wj;

import Ei.AbstractC1083p;
import Ei.B;
import Ei.C1084q;
import Ei.InterfaceC1068a;
import Ei.InterfaceC1069b;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1080m;
import Ei.U;
import Ei.W;
import Ei.X;
import Ei.b0;
import Ei.g0;
import Ei.n0;
import Ei.r;
import Hi.A;
import Hi.T;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p042bi.x;
import p426uj.AbstractC6333z;
import p426uj.k0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ T f82349a;

    public f() {
        l lVar = l.f82361a;
        T tO0 = T.O0(l.f82363c, B.OPEN, C1084q.f3456e, true, p087dj.f.q(b.ERROR_PROPERTY.a()), InterfaceC1069b.a.DECLARATION, b0.f3431a);
        i iVar = l.f82365e;
        x xVar = x.f36258a;
        tO0.S0(iVar, xVar, null, null, xVar);
        this.f82349a = tO0;
    }

    @Override // Ei.U
    public final boolean C() {
        return this.f82349a.f6435T;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Ei.InterfaceC1069b
    public final void C0(Collection<? extends InterfaceC1069b> collection) {
        this.f82349a.l = collection;
    }

    @Override // Ei.InterfaceC1078k
    public final <R, D> R D0(InterfaceC1080m<R, D> interfaceC1080m, D d10) {
        T t9 = this.f82349a;
        t9.getClass();
        return (R) interfaceC1080m.i(t9, d10);
    }

    @Override // Ei.InterfaceC1069b
    public final InterfaceC1069b E(InterfaceC1072e interfaceC1072e, B b10, AbstractC1083p abstractC1083p, InterfaceC1069b.a aVar) {
        return this.f82349a.E(interfaceC1072e, b10, abstractC1083p, aVar);
    }

    @Override // Ei.InterfaceC1068a
    public final X L() {
        return this.f82349a.f6437V;
    }

    @Override // Ei.o0
    public final boolean N() {
        return this.f82349a.f6498f;
    }

    @Override // Ei.InterfaceC1068a
    public final X O() {
        return this.f82349a.f6438W;
    }

    @Override // Ei.U
    public final A P() {
        return this.f82349a.f6443b0;
    }

    @Override // Ei.A
    public final boolean X() {
        this.f82349a.getClass();
        return false;
    }

    @Override // Ei.InterfaceC1078k
    public final U a() {
        U uA = this.f82349a.a();
        kotlin.jvm.internal.l.f(uA, "getOriginal(...)");
        return uA;
    }

    @Override // Ei.d0
    public final U b(k0 substitutor) {
        kotlin.jvm.internal.l.g(substitutor, "substitutor");
        return this.f82349a.b(substitutor);
    }

    @Override // Ei.InterfaceC1078k
    public final InterfaceC1078k d() {
        InterfaceC1078k interfaceC1078kD = this.f82349a.d();
        kotlin.jvm.internal.l.f(interfaceC1078kD, "getContainingDeclaration(...)");
        return interfaceC1078kD;
    }

    @Override // Ei.U
    public final W e() {
        return this.f82349a.f6441Z;
    }

    @Override // Ei.InterfaceC1068a
    public final boolean e0() {
        this.f82349a.getClass();
        return false;
    }

    @Override // Ei.InterfaceC1068a
    public final List<n0> g() {
        this.f82349a.g();
        List<n0> list = Collections.EMPTY_LIST;
        kotlin.jvm.internal.l.f(list, "getValueParameters(...)");
        return list;
    }

    @Override // Ei.InterfaceC1068a
    public final <V> V g0(InterfaceC1068a.InterfaceC0042a<V> interfaceC0042a) {
        this.f82349a.getClass();
        return null;
    }

    @Override // Fi.a
    public final Fi.g getAnnotations() {
        Fi.g annotations = this.f82349a.getAnnotations();
        kotlin.jvm.internal.l.f(annotations, "<get-annotations>(...)");
        return annotations;
    }

    @Override // Ei.U
    public final Hi.U getGetter() {
        return this.f82349a.f6440Y;
    }

    @Override // Ei.InterfaceC1069b
    public final InterfaceC1069b.a getKind() {
        InterfaceC1069b.a kind = this.f82349a.getKind();
        kotlin.jvm.internal.l.f(kind, "getKind(...)");
        return kind;
    }

    @Override // Ei.InterfaceC1078k
    public final p087dj.f getName() {
        p087dj.f name = this.f82349a.getName();
        kotlin.jvm.internal.l.f(name, "getName(...)");
        return name;
    }

    @Override // Ei.InterfaceC1068a
    public final AbstractC6333z getReturnType() {
        return this.f82349a.getReturnType();
    }

    @Override // Ei.m0
    public final AbstractC6333z getType() {
        AbstractC6333z type = this.f82349a.getType();
        kotlin.jvm.internal.l.f(type, "getType(...)");
        return type;
    }

    @Override // Ei.InterfaceC1068a
    public final List<g0> getTypeParameters() {
        return this.f82349a.getTypeParameters();
    }

    @Override // Ei.InterfaceC1082o
    public final r getVisibility() {
        r visibility = this.f82349a.getVisibility();
        kotlin.jvm.internal.l.f(visibility, "getVisibility(...)");
        return visibility;
    }

    @Override // Ei.InterfaceC1081n
    public final b0 h() {
        b0 b0VarH = this.f82349a.h();
        kotlin.jvm.internal.l.f(b0VarH, "getSource(...)");
        return b0VarH;
    }

    @Override // Ei.A
    public final boolean h0() {
        return this.f82349a.f6433M;
    }

    @Override // Ei.o0
    public final boolean isConst() {
        return this.f82349a.f6432L;
    }

    @Override // Ei.A
    public final boolean isExternal() {
        return this.f82349a.isExternal();
    }

    @Override // Ei.InterfaceC1069b, Ei.InterfaceC1068a
    public final Collection<? extends U> k() {
        Collection<? extends U> collectionK = this.f82349a.k();
        kotlin.jvm.internal.l.f(collectionK, "getOverriddenDescriptors(...)");
        return collectionK;
    }

    @Override // Ei.o0
    public final p190ij.g<?> l0() {
        return this.f82349a.l0();
    }

    @Override // Ei.A
    public final B p() {
        B bP = this.f82349a.p();
        kotlin.jvm.internal.l.f(bP, "getModality(...)");
        return bP;
    }

    @Override // Ei.U
    public final ArrayList v() {
        return this.f82349a.v();
    }

    @Override // Ei.U
    public final A v0() {
        return this.f82349a.f6442a0;
    }

    @Override // Ei.InterfaceC1068a
    public final List<X> w0() {
        List<X> listW0 = this.f82349a.w0();
        kotlin.jvm.internal.l.f(listW0, "getContextReceiverParameters(...)");
        return listW0;
    }

    @Override // Ei.o0
    public final boolean x0() {
        return this.f82349a.f6431H;
    }
}
