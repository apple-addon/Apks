package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum EnumC4777j0 extends java.lang.Enum implements java.util.concurrent.Executor {
    public static final com.google.android.gms.internal.play_billing.EnumC4777j0 zza = null;
    private static final /* synthetic */ com.google.android.gms.internal.play_billing.EnumC4777j0[] zzb = null;

    static {
            com.google.android.gms.internal.play_billing.j0 r0 = new com.google.android.gms.internal.play_billing.j0
            java.lang.String r1 = "INSTANCE"
            r2 = 0
            r0.<init>(r1, r2)
            com.google.android.gms.internal.play_billing.EnumC4777j0.zza = r0
            com.google.android.gms.internal.play_billing.j0[] r0 = new com.google.android.gms.internal.play_billing.EnumC4777j0[]{r0}
            com.google.android.gms.internal.play_billing.EnumC4777j0.zzb = r0
            return
    }

    public static com.google.android.gms.internal.play_billing.EnumC4777j0[] values() {
            com.google.android.gms.internal.play_billing.j0[] r0 = com.google.android.gms.internal.play_billing.EnumC4777j0.zzb
            java.lang.Object r0 = r0.clone()
            com.google.android.gms.internal.play_billing.j0[] r0 = (com.google.android.gms.internal.play_billing.EnumC4777j0[]) r0
            return r0
    }

    @Override // java.util.concurrent.Executor
    public final void execute(java.lang.Runnable r1) {
            r0 = this;
            r1.run()
            return
    }

    @Override // java.lang.Enum
    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "MoreExecutors.directExecutor()"
            return r0
    }
}
