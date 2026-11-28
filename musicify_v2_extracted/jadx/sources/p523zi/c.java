package p523zi;

import java.util.Map;
import p042bi.v;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f87540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f87541b;

    public c(Class cls, Map map) {
        this.f87540a = cls;
        this.f87541b = map;
    }

    @Override // p308oi.a
    public final Object invoke() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('@');
        sb2.append(this.f87540a.getCanonicalName());
        v.h0(this.f87541b.entrySet(), sb2, ", ", "(", ")", e.f87547a, 48);
        return sb2.toString();
    }
}
