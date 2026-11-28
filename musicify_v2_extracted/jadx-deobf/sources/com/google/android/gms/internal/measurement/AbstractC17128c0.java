package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC17128c0 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f55141a = 0;

    static {
        byte b10 = (byte) (0 | 1);
        EnumC17144e0 enumC17144e0 = EnumC17144e0.zza;
        if (enumC17144e0 == null) {
            throw new NullPointerException("Null fileChecks");
        }
        EnumC17136d0 enumC17136d0 = EnumC17136d0.zza;
        if (enumC17136d0 == null) {
            throw new NullPointerException("Null filePurpose");
        }
        if (b10 != 1) {
            StringBuilder sb2 = new StringBuilder();
            if ((b10 & 1) == 0) {
                sb2.append(" hasDifferentDmaOwner");
            }
            throw new IllegalStateException("Missing required properties:".concat(String.valueOf(sb2)));
        }
        new C17112a0(enumC17144e0, enumC17136d0);
        byte b11 = (byte) (0 | 1);
        EnumC17144e0 enumC17144e1 = EnumC17144e0.zzc;
        if (enumC17144e1 == null) {
            throw new NullPointerException("Null fileChecks");
        }
        if (b11 != 1) {
            StringBuilder sb3 = new StringBuilder();
            if ((b11 & 1) == 0) {
                sb3.append(" hasDifferentDmaOwner");
            }
            throw new IllegalStateException("Missing required properties:".concat(String.valueOf(sb3)));
        }
        new C17112a0(enumC17144e1, enumC17136d0);
        byte b12 = (byte) (0 | 1);
        EnumC17144e0 enumC17144e2 = EnumC17144e0.zzb;
        if (enumC17144e2 == null) {
            throw new NullPointerException("Null fileChecks");
        }
        if (b12 == 1) {
            new C17112a0(enumC17144e2, enumC17136d0);
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        if ((b12 & 1) == 0) {
            sb4.append(" hasDifferentDmaOwner");
        }
        throw new IllegalStateException("Missing required properties:".concat(String.valueOf(sb4)));
    }

    /* JADX INFO: renamed from: a */
    public abstract EnumC17144e0 mo21391a();

    /* JADX INFO: renamed from: b */
    public abstract EnumC17136d0 mo21392b();

    /* JADX INFO: renamed from: c */
    public abstract String mo21393c();

    /* JADX INFO: renamed from: d */
    public abstract boolean mo21394d();
}
