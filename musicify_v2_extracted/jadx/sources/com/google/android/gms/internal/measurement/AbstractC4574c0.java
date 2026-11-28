package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4574c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f53697a = 0;

    static {
        byte b10 = (byte) (0 | 1);
        EnumC4588e0 enumC4588e0 = EnumC4588e0.zza;
        if (enumC4588e0 == null) {
            throw new NullPointerException("Null fileChecks");
        }
        EnumC4581d0 enumC4581d0 = EnumC4581d0.zza;
        if (enumC4581d0 == null) {
            throw new NullPointerException("Null filePurpose");
        }
        if (b10 != 1) {
            StringBuilder sb2 = new StringBuilder();
            if ((b10 & 1) == 0) {
                sb2.append(" hasDifferentDmaOwner");
            }
            throw new IllegalStateException("Missing required properties:".concat(String.valueOf(sb2)));
        }
        new C4560a0(enumC4588e0, enumC4581d0);
        byte b11 = (byte) (0 | 1);
        EnumC4588e0 enumC4588e1 = EnumC4588e0.zzc;
        if (enumC4588e1 == null) {
            throw new NullPointerException("Null fileChecks");
        }
        if (b11 != 1) {
            StringBuilder sb3 = new StringBuilder();
            if ((b11 & 1) == 0) {
                sb3.append(" hasDifferentDmaOwner");
            }
            throw new IllegalStateException("Missing required properties:".concat(String.valueOf(sb3)));
        }
        new C4560a0(enumC4588e1, enumC4581d0);
        byte b12 = (byte) (0 | 1);
        EnumC4588e0 enumC4588e2 = EnumC4588e0.zzb;
        if (enumC4588e2 == null) {
            throw new NullPointerException("Null fileChecks");
        }
        if (b12 == 1) {
            new C4560a0(enumC4588e2, enumC4581d0);
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        if ((b12 & 1) == 0) {
            sb4.append(" hasDifferentDmaOwner");
        }
        throw new IllegalStateException("Missing required properties:".concat(String.valueOf(sb4)));
    }

    public abstract EnumC4588e0 a();

    public abstract EnumC4581d0 b();

    public abstract String c();

    public abstract boolean d();
}
