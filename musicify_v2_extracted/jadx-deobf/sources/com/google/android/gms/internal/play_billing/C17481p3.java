package com.google.android.gms.internal.play_billing;

import java.util.Objects;
import p118F9.C1364j;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.p3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17481p3 extends C17466m3 {

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C17486q3 f55600h;

    public C17481p3(C17486q3 c17486q3) {
        Objects.requireNonNull(c17486q3);
        this.f55600h = c17486q3;
    }

    @Override // com.google.android.gms.internal.play_billing.C17466m3
    /* JADX INFO: renamed from: a */
    public final String mo22119a() {
        C17471n3 c17471n3 = (C17471n3) this.f55600h.f55607a.get();
        return c17471n3 == null ? "Completer object has been garbage collected, future will fail soon" : C1364j.m2297c("tag=[", String.valueOf(c17471n3.f55592a), "]");
    }
}
