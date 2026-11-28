package kotlin.jvm.internal;

import vi.InterfaceC23815d;
import vi.InterfaceC23817f;
import vi.InterfaceC23818g;
import vi.InterfaceC23820i;
import vi.InterfaceC23821j;
import vi.InterfaceC23824m;
import vi.InterfaceC23825n;
import vi.InterfaceC23826o;

/* JADX INFO: renamed from: kotlin.jvm.internal.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C19966H {
    /* JADX INFO: renamed from: b */
    public InterfaceC23815d mo26494b(Class cls) {
        return new C19974e(cls);
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC23817f mo26495c(Class cls) {
        return new C19989t(cls);
    }

    /* JADX INFO: renamed from: i */
    public String mo26501i(InterfaceC19978i interfaceC19978i) {
        String string = interfaceC19978i.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }

    /* JADX INFO: renamed from: j */
    public String mo26502j(AbstractC19983n abstractC19983n) {
        return mo26501i(abstractC19983n);
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC23818g mo26493a(C19979j c19979j) {
        return c19979j;
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC23820i mo26496d(AbstractC19984o abstractC19984o) {
        return abstractC19984o;
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC23821j mo26497e(AbstractC19986q abstractC19986q) {
        return abstractC19986q;
    }

    /* JADX INFO: renamed from: f */
    public InterfaceC23824m mo26498f(AbstractC19990u abstractC19990u) {
        return abstractC19990u;
    }

    /* JADX INFO: renamed from: g */
    public InterfaceC23825n mo26499g(AbstractC19992w abstractC19992w) {
        return abstractC19992w;
    }

    /* JADX INFO: renamed from: h */
    public InterfaceC23826o mo26500h(AbstractC19994y abstractC19994y) {
        return abstractC19994y;
    }
}
