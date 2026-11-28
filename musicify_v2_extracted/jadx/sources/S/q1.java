package S;

import J3.C1366x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q1 implements t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p506z0.C0 f18838b;

    public q1(C2081n0 c2081n0, String str) {
        this.f18837a = str;
        this.f18838b = C4.f.h(c2081n0);
    }

    @Override // S.t1
    public final int a(O1.c cVar) {
        return e().f18823d;
    }

    @Override // S.t1
    public final int b(O1.c cVar, O1.n nVar) {
        return e().f18822c;
    }

    @Override // S.t1
    public final int c(O1.c cVar, O1.n nVar) {
        return e().f18820a;
    }

    @Override // S.t1
    public final int d(O1.c cVar) {
        return e().f18821b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C2081n0 e() {
        return (C2081n0) this.f18838b.getValue();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q1) {
            return kotlin.jvm.internal.l.c(e(), ((q1) obj).e());
        }
        return false;
    }

    public final void f(C2081n0 c2081n0) {
        this.f18838b.setValue(c2081n0);
    }

    public final int hashCode() {
        return this.f18837a.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f18837a);
        sb2.append("(left=");
        sb2.append(e().f18820a);
        sb2.append(", top=");
        sb2.append(e().f18821b);
        sb2.append(", right=");
        sb2.append(e().f18822c);
        sb2.append(", bottom=");
        return C1366x.d(sb2, e().f18823d, ')');
    }
}
