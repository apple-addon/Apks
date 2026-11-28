package U3;

import I3.w0;
import java.util.Objects;
import p509z3.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w0[] f22052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q[] f22053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Q f22054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t.a f22055e;

    public w(w0[] w0VarArr, q[] qVarArr, Q q2, t.a aVar) {
        F3.m.n(w0VarArr.length == qVarArr.length);
        this.f22052b = w0VarArr;
        this.f22053c = (q[]) qVarArr.clone();
        this.f22054d = q2;
        this.f22055e = aVar;
        this.f22051a = w0VarArr.length;
    }

    public final boolean a(w wVar, int i10) {
        return wVar != null && Objects.equals(this.f22052b[i10], wVar.f22052b[i10]) && Objects.equals(this.f22053c[i10], wVar.f22053c[i10]);
    }

    public final boolean b(int i10) {
        return this.f22052b[i10] != null;
    }
}
