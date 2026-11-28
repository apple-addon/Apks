package Vi;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c0 f24272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<c0> f24273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final S f24275d;

    public S(c0 c0Var, List<c0> parametersInfo, String str) {
        kotlin.jvm.internal.l.g(parametersInfo, "parametersInfo");
        this.f24272a = c0Var;
        this.f24273b = parametersInfo;
        this.f24274c = str;
        S s10 = null;
        if (str != null) {
            c0 c0VarA = c0Var != null ? c0Var.a() : null;
            List<c0> list = parametersInfo;
            ArrayList arrayList = new ArrayList(p042bi.p.A(list, 10));
            for (c0 c0Var2 : list) {
                arrayList.add(c0Var2 != null ? c0Var2.a() : null);
            }
            s10 = new S(c0VarA, arrayList, null);
        }
        this.f24275d = s10;
    }

    public S() {
        this(null, p042bi.x.f36258a, null);
    }
}
