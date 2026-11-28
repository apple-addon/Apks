package com.google.android.gms.internal.play_billing;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC17448j0 implements Executor {
    public static final EnumC17448j0 zza;
    private static final /* synthetic */ EnumC17448j0[] zzb;

    static {
        EnumC17448j0 enumC17448j0 = new EnumC17448j0("INSTANCE", 0);
        zza = enumC17448j0;
        zzb = new EnumC17448j0[]{enumC17448j0};
    }

    public static EnumC17448j0[] values() {
        return (EnumC17448j0[]) zzb.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
