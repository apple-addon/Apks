package p1001zi;

import bi.C10083v;
import java.util.Map;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: zi.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25934c implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final Class f89491a;

    /* JADX INFO: renamed from: b */
    public final Map f89492b;

    public C25934c(Class cls, Map map) {
        this.f89491a = cls;
        this.f89492b = map;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('@');
        sb2.append(this.f89491a.getCanonicalName());
        C10083v.m14452h0(this.f89492b.entrySet(), sb2, ", ", "(", ")", C25936e.f89498a, 48);
        return sb2.toString();
    }
}
