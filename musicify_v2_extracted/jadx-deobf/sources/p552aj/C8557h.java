package p552aj;

import bi.C10085x;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p515Yi.C8016u;
import p515Yi.C8017v;

/* JADX INFO: renamed from: aj.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8557h {

    /* JADX INFO: renamed from: b */
    public static final C8557h f29597b = new C8557h(C10085x.f36819a);

    /* JADX INFO: renamed from: a */
    public final List<C8016u> f29598a;

    /* JADX INFO: renamed from: aj.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static C8557h m11053a(C8017v table) {
            C19981l.m26525g(table, "table");
            if (table.f27812b.size() == 0) {
                return C8557h.f29597b;
            }
            List<C8016u> list = table.f27812b;
            C19981l.m26524f(list, "getRequirementList(...)");
            return new C8557h(list);
        }
    }

    public C8557h(List<C8016u> list) {
        this.f29598a = list;
    }
}
