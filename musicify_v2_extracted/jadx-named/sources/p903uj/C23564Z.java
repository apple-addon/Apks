package p903uj;

import java.util.Map;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: uj.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23564Z extends AbstractC23566a0 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Map<InterfaceC23563Y, InterfaceC23572d0> f78788c;

    public C23564Z(Map map) {
        this.f78788c = map;
    }

    @Override // p903uj.AbstractC23578g0
    /* JADX INFO: renamed from: a */
    public final boolean mo25160a() {
        return false;
    }

    @Override // p903uj.AbstractC23578g0
    /* JADX INFO: renamed from: e */
    public final boolean mo25163e() {
        return this.f78788c.isEmpty();
    }

    @Override // p903uj.AbstractC23566a0
    /* JADX INFO: renamed from: g */
    public final InterfaceC23572d0 mo29884g(InterfaceC23563Y key) {
        C19981l.m26525g(key, "key");
        return this.f78788c.get(key);
    }
}
