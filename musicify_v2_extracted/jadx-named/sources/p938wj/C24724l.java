package p938wj;

import bi.C10085x;
import dj.C18167f;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1124U;
import p106Ei.InterfaceC1150k;
import p129G.C1477b;
import p903uj.InterfaceC23563Y;

/* JADX INFO: renamed from: wj.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C24724l {

    /* JADX INFO: renamed from: a */
    public static final C24724l f84205a = new C24724l();

    /* JADX INFO: renamed from: b */
    public static final C24717e f84206b = C24717e.f84189a;

    /* JADX INFO: renamed from: c */
    public static final C24713a f84207c = new C24713a(C18167f.m24184q(String.format(EnumC24714b.ERROR_CLASS.m30708a(), Arrays.copyOf(new Object[]{"unknown class"}, 1))));

    /* JADX INFO: renamed from: d */
    public static final C24721i f84208d = m30716c(EnumC24723k.CYCLIC_SUPERTYPES, new String[0]);

    /* JADX INFO: renamed from: e */
    public static final C24721i f84209e = m30716c(EnumC24723k.ERROR_PROPERTY_TYPE, new String[0]);

    /* JADX INFO: renamed from: f */
    public static final Set<InterfaceC1124U> f84210f = C1477b.m2539m(new C24718f());

    /* JADX INFO: renamed from: a */
    public static final C24719g m30714a(EnumC24720h kind, boolean z10, String... formatParams) {
        C19981l.m26525g(kind, "kind");
        C19981l.m26525g(formatParams, "formatParams");
        if (!z10) {
            return new C24719g(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
        }
        String[] formatParams2 = (String[]) Arrays.copyOf(formatParams, formatParams.length);
        C19981l.m26525g(formatParams2, "formatParams");
        return new C24725m(kind, (String[]) Arrays.copyOf(formatParams2, formatParams2.length));
    }

    /* JADX INFO: renamed from: b */
    public static final C24719g m30715b(EnumC24720h kind, String... strArr) {
        C19981l.m26525g(kind, "kind");
        return m30714a(kind, false, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    /* JADX INFO: renamed from: c */
    public static final C24721i m30716c(EnumC24723k kind, String... strArr) {
        C19981l.m26525g(kind, "kind");
        C10085x c10085x = C10085x.f36819a;
        String[] formatParams = (String[]) Arrays.copyOf(strArr, strArr.length);
        C19981l.m26525g(formatParams, "formatParams");
        return m30718e(kind, c10085x, m30717d(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length)), (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    /* JADX INFO: renamed from: d */
    public static C24722j m30717d(EnumC24723k kind, String... formatParams) {
        C19981l.m26525g(kind, "kind");
        C19981l.m26525g(formatParams, "formatParams");
        return new C24722j(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    /* JADX INFO: renamed from: e */
    public static C24721i m30718e(EnumC24723k kind, List list, InterfaceC23563Y interfaceC23563Y, String... formatParams) {
        C19981l.m26525g(kind, "kind");
        C19981l.m26525g(formatParams, "formatParams");
        return new C24721i(interfaceC23563Y, m30715b(EnumC24720h.ERROR_TYPE_SCOPE, interfaceC23563Y.toString()), kind, list, false, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m30719f(InterfaceC1150k interfaceC1150k) {
        if (interfaceC1150k != null) {
            return (interfaceC1150k instanceof C24713a) || (interfaceC1150k.mo1223d() instanceof C24713a) || interfaceC1150k == f84206b;
        }
        return false;
    }
}
