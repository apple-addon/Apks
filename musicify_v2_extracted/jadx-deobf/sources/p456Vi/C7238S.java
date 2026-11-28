package p456Vi;

import bi.C10077p;
import bi.C10085x;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Vi.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7238S {

    /* JADX INFO: renamed from: a */
    public final C7251c0 f24591a;

    /* JADX INFO: renamed from: b */
    public final List<C7251c0> f24592b;

    /* JADX INFO: renamed from: c */
    public final String f24593c;

    /* JADX INFO: renamed from: d */
    public final C7238S f24594d;

    public C7238S(C7251c0 c7251c0, List<C7251c0> parametersInfo, String str) {
        C19981l.m26525g(parametersInfo, "parametersInfo");
        this.f24591a = c7251c0;
        this.f24592b = parametersInfo;
        this.f24593c = str;
        C7238S c7238s = null;
        if (str != null) {
            C7251c0 c7251c0M9712a = c7251c0 != null ? c7251c0.m9712a() : null;
            List<C7251c0> list = parametersInfo;
            ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
            for (C7251c0 c7251c1 : list) {
                arrayList.add(c7251c1 != null ? c7251c1.m9712a() : null);
            }
            c7238s = new C7238S(c7251c0M9712a, arrayList, null);
        }
        this.f24594d = c7238s;
    }

    public C7238S() {
        this(null, C10085x.f36819a, null);
    }
}
