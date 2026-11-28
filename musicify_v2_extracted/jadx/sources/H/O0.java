package H;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class O0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final P0 f5679a = new P0(new f1((Q0) null, (c1) null, (X) null, (V0) null, (LinkedHashMap) null, 127));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final P0 f5680b = new P0(new f1((Q0) null, (c1) null, (X) null, (V0) null, (LinkedHashMap) null, 95));

    public abstract f1 a();

    public final P0 b(O0 o10) {
        Q0 q2 = o10.a().f5792a;
        if (q2 == null) {
            q2 = a().f5792a;
        }
        c1 c1Var = o10.a().f5793b;
        if (c1Var == null) {
            c1Var = a().f5793b;
        }
        X x10 = o10.a().f5794c;
        if (x10 == null) {
            x10 = a().f5794c;
        }
        V0 v9 = o10.a().f5795d;
        if (v9 == null) {
            v9 = a().f5795d;
        }
        o10.a().getClass();
        a().getClass();
        return new P0(new f1(q2, c1Var, x10, v9, o10.a().f5796e || a().f5796e, p042bi.H.v(a().f5797f, o10.a().f5797f)));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof O0) && kotlin.jvm.internal.l.c(((O0) obj).a(), a());
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        if (equals(f5679a)) {
            return "ExitTransition.None";
        }
        if (equals(f5680b)) {
            return "ExitTransition.KeepUntilTransitionsFinished";
        }
        f1 f1VarA = a();
        StringBuilder sb2 = new StringBuilder("ExitTransition: \nFade - ");
        Q0 q2 = f1VarA.f5792a;
        sb2.append(q2 != null ? q2.toString() : null);
        sb2.append(",\nSlide - ");
        c1 c1Var = f1VarA.f5793b;
        sb2.append(c1Var != null ? c1Var.toString() : null);
        sb2.append(",\nShrink - ");
        X x10 = f1VarA.f5794c;
        sb2.append(x10 != null ? x10.toString() : null);
        sb2.append(",\nScale - ");
        V0 v9 = f1VarA.f5795d;
        sb2.append(v9 != null ? v9.toString() : null);
        sb2.append(",\nKeepUntilTransitionsFinished - ");
        sb2.append(f1VarA.f5796e);
        return sb2.toString();
    }
}
