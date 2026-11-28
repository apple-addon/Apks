package com.google.android.gms.internal.measurement;

import java.util.List;
import p210Ji.C2932d;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.Z5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17110Z5 extends AbstractC17201m {

    /* JADX INFO: renamed from: c */
    public final C2932d f55117c;

    public C17110Z5(C2932d c2932d) {
        super("internal.logger");
        this.f55117c = c2932d;
        this.f55259b.put("log", new C17126b6(this, false, true));
        this.f55259b.put("silent", new C17034O5("silent"));
        ((AbstractC17201m) this.f55259b.get("silent")).mo21462s("log", new C17126b6(this, true, true));
        this.f55259b.put("unmonitored", new C17127c("unmonitored", 1));
        ((AbstractC17201m) this.f55259b.get("unmonitored")).mo21462s("log", new C17126b6(this, false, false));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17201m
    /* JADX INFO: renamed from: a */
    public final InterfaceC17229q mo21220a(C17204m2 c17204m2, List<InterfaceC17229q> list) {
        return InterfaceC17229q.f55292v;
    }
}
