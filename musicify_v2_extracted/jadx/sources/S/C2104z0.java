package S;

/* JADX INFO: renamed from: S.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2104z0 implements t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t1 f18902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18903b;

    public C2104z0(t1 t1Var, int i10) {
        this.f18902a = t1Var;
        this.f18903b = i10;
    }

    @Override // S.t1
    public final int a(O1.c cVar) {
        if ((this.f18903b & 32) != 0) {
            return this.f18902a.a(cVar);
        }
        return 0;
    }

    @Override // S.t1
    public final int b(O1.c cVar, O1.n nVar) {
        if (((nVar == O1.n.Ltr ? 4 : 1) & this.f18903b) != 0) {
            return this.f18902a.b(cVar, nVar);
        }
        return 0;
    }

    @Override // S.t1
    public final int c(O1.c cVar, O1.n nVar) {
        if (((nVar == O1.n.Ltr ? 8 : 2) & this.f18903b) != 0) {
            return this.f18902a.c(cVar, nVar);
        }
        return 0;
    }

    @Override // S.t1
    public final int d(O1.c cVar) {
        if ((this.f18903b & 16) != 0) {
            return this.f18902a.d(cVar);
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2104z0)) {
            return false;
        }
        C2104z0 c2104z0 = (C2104z0) obj;
        if (kotlin.jvm.internal.l.c(this.f18902a, c2104z0.f18902a)) {
            if (this.f18903b == c2104z0.f18903b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f18903b) + (this.f18902a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("(");
        sb2.append(this.f18902a);
        sb2.append(" only ");
        StringBuilder sb3 = new StringBuilder("WindowInsetsSides(");
        StringBuilder sb4 = new StringBuilder();
        int i10 = this.f18903b;
        int i11 = B1.f18552a;
        if ((i10 & i11) == i11) {
            B1.a("Start", sb4);
        }
        int i12 = B1.f18554c;
        if ((i10 & i12) == i12) {
            B1.a("Left", sb4);
        }
        if ((i10 & 16) == 16) {
            B1.a("Top", sb4);
        }
        int i13 = B1.f18553b;
        if ((i10 & i13) == i13) {
            B1.a("End", sb4);
        }
        int i14 = B1.f18555d;
        if ((i10 & i14) == i14) {
            B1.a("Right", sb4);
        }
        if ((i10 & 32) == 32) {
            B1.a("Bottom", sb4);
        }
        String string = sb4.toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        sb3.append(string);
        sb3.append(')');
        sb2.append((Object) sb3.toString());
        sb2.append(')');
        return sb2.toString();
    }
}
