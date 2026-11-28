package p021aj;

import Yi.u;
import Yi.v;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f29181b = new h(x.f36258a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<u> f29182a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static h a(v table) {
            l.g(table, "table");
            if (table.f27425b.size() == 0) {
                return h.f29181b;
            }
            List<u> list = table.f27425b;
            l.f(list, "getRequirementList(...)");
            return new h(list);
        }
    }

    public h(List<u> list) {
        this.f29182a = list;
    }
}
