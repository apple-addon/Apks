package wj;

import Ei.InterfaceC1078k;
import Ei.U;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import p042bi.x;
import p426uj.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f82361a = new l();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f82362b = e.f82345a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f82363c = new a(p087dj.f.q(String.format(b.ERROR_CLASS.a(), Arrays.copyOf(new Object[]{"unknown class"}, 1))));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i f82364d = c(k.CYCLIC_SUPERTYPES, new String[0]);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i f82365e = c(k.ERROR_PROPERTY_TYPE, new String[0]);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Set<U> f82366f = G.b.m(new f());

    public static final g a(h kind, boolean z10, String... formatParams) {
        kotlin.jvm.internal.l.g(kind, "kind");
        kotlin.jvm.internal.l.g(formatParams, "formatParams");
        if (!z10) {
            return new g(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
        }
        String[] formatParams2 = (String[]) Arrays.copyOf(formatParams, formatParams.length);
        kotlin.jvm.internal.l.g(formatParams2, "formatParams");
        return new m(kind, (String[]) Arrays.copyOf(formatParams2, formatParams2.length));
    }

    public static final g b(h kind, String... strArr) {
        kotlin.jvm.internal.l.g(kind, "kind");
        return a(kind, false, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static final i c(k kind, String... strArr) {
        kotlin.jvm.internal.l.g(kind, "kind");
        x xVar = x.f36258a;
        String[] formatParams = (String[]) Arrays.copyOf(strArr, strArr.length);
        kotlin.jvm.internal.l.g(formatParams, "formatParams");
        return e(kind, xVar, d(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length)), (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    public static j d(k kind, String... formatParams) {
        kotlin.jvm.internal.l.g(kind, "kind");
        kotlin.jvm.internal.l.g(formatParams, "formatParams");
        return new j(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    public static i e(k kind, List list, Y y10, String... formatParams) {
        kotlin.jvm.internal.l.g(kind, "kind");
        kotlin.jvm.internal.l.g(formatParams, "formatParams");
        return new i(y10, b(h.ERROR_TYPE_SCOPE, y10.toString()), kind, list, false, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    public static final boolean f(InterfaceC1078k interfaceC1078k) {
        if (interfaceC1078k != null) {
            return (interfaceC1078k instanceof a) || (interfaceC1078k.d() instanceof a) || interfaceC1078k == f82362b;
        }
        return false;
    }
}
