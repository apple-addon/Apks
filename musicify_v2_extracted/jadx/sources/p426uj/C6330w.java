package p426uj;

import Ei.InterfaceC1075h;
import Ei.g0;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: uj.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6330w extends g0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g0[] f77081b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0[] f77082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f77083d;

    public C6330w() {
        throw null;
    }

    public C6330w(g0[] parameters, d0[] arguments, boolean z10) {
        l.g(parameters, "parameters");
        l.g(arguments, "arguments");
        this.f77081b = parameters;
        this.f77082c = arguments;
        this.f77083d = z10;
    }

    @Override // p426uj.g0
    public final boolean b() {
        return this.f77083d;
    }

    @Override // p426uj.g0
    public final d0 d(AbstractC6333z abstractC6333z) {
        InterfaceC1075h interfaceC1075hD = abstractC6333z.n0().d();
        g0 g0Var = interfaceC1075hD instanceof g0 ? (g0) interfaceC1075hD : null;
        if (g0Var != null) {
            int index = g0Var.getIndex();
            g0[] g0VarArr = this.f77081b;
            if (index < g0VarArr.length && l.c(g0VarArr[index].i(), g0Var.i())) {
                return this.f77082c[index];
            }
        }
        return null;
    }

    @Override // p426uj.g0
    public final boolean e() {
        return this.f77082c.length == 0;
    }
}
