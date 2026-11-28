package Ei;

import java.util.List;
import p426uj.AbstractC6333z;

/* JADX INFO: renamed from: Ei.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1070c implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g0 f3432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC1076i f3433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3434c;

    public C1070c(g0 g0Var, InterfaceC1076i declarationDescriptor, int i10) {
        kotlin.jvm.internal.l.g(declarationDescriptor, "declarationDescriptor");
        this.f3432a = g0Var;
        this.f3433b = declarationDescriptor;
        this.f3434c = i10;
    }

    @Override // Ei.g0
    public final p426uj.p0 B() {
        p426uj.p0 p0VarB = this.f3432a.B();
        kotlin.jvm.internal.l.f(p0VarB, "getVariance(...)");
        return p0VarB;
    }

    @Override // Ei.InterfaceC1078k
    public final <R, D> R D0(InterfaceC1080m<R, D> interfaceC1080m, D d10) {
        return (R) this.f3432a.D0(interfaceC1080m, d10);
    }

    @Override // Ei.g0
    public final p408tj.l M() {
        p408tj.l lVarM = this.f3432a.M();
        kotlin.jvm.internal.l.f(lVarM, "getStorageManager(...)");
        return lVarM;
    }

    @Override // Ei.g0
    public final boolean Q() {
        return true;
    }

    @Override // Ei.InterfaceC1075h, Ei.InterfaceC1078k
    public final InterfaceC1075h a() {
        return this.f3432a.a();
    }

    @Override // Ei.InterfaceC1078k
    public final InterfaceC1078k d() {
        return this.f3433b;
    }

    @Override // Fi.a
    public final Fi.g getAnnotations() {
        return this.f3432a.getAnnotations();
    }

    @Override // Ei.g0
    public final int getIndex() {
        return this.f3432a.getIndex() + this.f3434c;
    }

    @Override // Ei.InterfaceC1078k
    public final p087dj.f getName() {
        p087dj.f name = this.f3432a.getName();
        kotlin.jvm.internal.l.f(name, "getName(...)");
        return name;
    }

    @Override // Ei.g0
    public final List<AbstractC6333z> getUpperBounds() {
        List<AbstractC6333z> upperBounds = this.f3432a.getUpperBounds();
        kotlin.jvm.internal.l.f(upperBounds, "getUpperBounds(...)");
        return upperBounds;
    }

    @Override // Ei.InterfaceC1081n
    public final b0 h() {
        b0 b0VarH = this.f3432a.h();
        kotlin.jvm.internal.l.f(b0VarH, "getSource(...)");
        return b0VarH;
    }

    @Override // Ei.g0, Ei.InterfaceC1075h
    public final p426uj.Y i() {
        p426uj.Y yI = this.f3432a.i();
        kotlin.jvm.internal.l.f(yI, "getTypeConstructor(...)");
        return yI;
    }

    @Override // Ei.InterfaceC1075h
    public final p426uj.H m() {
        p426uj.H hM = this.f3432a.m();
        kotlin.jvm.internal.l.f(hM, "getDefaultType(...)");
        return hM;
    }

    public final String toString() {
        return this.f3432a + "[inner-copy]";
    }

    @Override // Ei.g0
    public final boolean x() {
        return this.f3432a.x();
    }

    @Override // Ei.InterfaceC1078k
    public final InterfaceC1078k a() {
        return this.f3432a.a();
    }

    @Override // Ei.g0, Ei.InterfaceC1075h, Ei.InterfaceC1078k
    public final g0 a() {
        return this.f3432a.a();
    }
}
