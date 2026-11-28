package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p3 extends com.google.android.gms.internal.play_billing.m3 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.play_billing.q3 f54155h;

    public p3(com.google.android.gms.internal.play_billing.q3 r1) {
            r0 = this;
            java.util.Objects.requireNonNull(r1)
            r0.f54155h = r1
            r0.<init>()
            return
    }

    @Override // com.google.android.gms.internal.play_billing.m3
    public final java.lang.String a() {
            r2 = this;
            com.google.android.gms.internal.play_billing.q3 r2 = r2.f54155h
            java.lang.ref.WeakReference r2 = r2.f54162a
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.play_billing.n3 r2 = (com.google.android.gms.internal.play_billing.n3) r2
            if (r2 != 0) goto Lf
            java.lang.String r2 = "Completer object has been garbage collected, future will fail soon"
            return r2
        Lf:
            java.lang.Object r2 = r2.f54147a
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r0 = "tag=["
            java.lang.String r1 = "]"
            java.lang.String r2 = F9.j.c(r0, r2, r1)
            return r2
    }
}
