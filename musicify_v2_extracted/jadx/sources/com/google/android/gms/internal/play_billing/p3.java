package com.google.android.gms.internal.play_billing;

import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p3 extends m3 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ q3 f54155h;

    public p3(q3 q3Var) {
        Objects.requireNonNull(q3Var);
        this.f54155h = q3Var;
    }

    @Override // com.google.android.gms.internal.play_billing.m3
    public final String a() {
        n3 n3Var = (n3) this.f54155h.f54162a.get();
        return n3Var == null ? "Completer object has been garbage collected, future will fail soon" : F9.j.c("tag=[", String.valueOf(n3Var.f54147a), "]");
    }
}
