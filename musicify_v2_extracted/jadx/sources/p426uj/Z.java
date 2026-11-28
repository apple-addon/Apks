package p426uj;

import java.util.Map;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z extends a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map<Y, d0> f77032c;

    public Z(Map map) {
        this.f77032c = map;
    }

    @Override // p426uj.g0
    public final boolean a() {
        return false;
    }

    @Override // p426uj.g0
    public final boolean e() {
        return this.f77032c.isEmpty();
    }

    @Override // p426uj.a0
    public final d0 g(Y key) {
        l.g(key, "key");
        return this.f77032c.get(key);
    }
}
