package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4574c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f53697a = 0;

    static {
            r0 = 0
            r1 = 1
            r0 = r0 | r1
            byte r0 = (byte) r0
            com.google.android.gms.internal.measurement.e0 r2 = com.google.android.gms.internal.measurement.EnumC4588e0.zza
            java.lang.String r3 = "Null fileChecks"
            if (r2 == 0) goto L95
            com.google.android.gms.internal.measurement.d0 r4 = com.google.android.gms.internal.measurement.EnumC4581d0.zza
            if (r4 == 0) goto L8d
            java.lang.String r5 = "Missing required properties:"
            java.lang.String r6 = " hasDifferentDmaOwner"
            if (r0 != r1) goto L74
            com.google.android.gms.internal.measurement.a0 r0 = new com.google.android.gms.internal.measurement.a0
            r0.<init>(r2, r4)
            r0 = 0
            r0 = r0 | r1
            byte r0 = (byte) r0
            com.google.android.gms.internal.measurement.e0 r2 = com.google.android.gms.internal.measurement.EnumC4588e0.zzc
            if (r2 == 0) goto L6e
            if (r0 != r1) goto L55
            com.google.android.gms.internal.measurement.a0 r0 = new com.google.android.gms.internal.measurement.a0
            r0.<init>(r2, r4)
            r0 = 0
            r0 = r0 | r1
            byte r0 = (byte) r0
            com.google.android.gms.internal.measurement.e0 r2 = com.google.android.gms.internal.measurement.EnumC4588e0.zzb
            if (r2 == 0) goto L4f
            if (r0 != r1) goto L36
            com.google.android.gms.internal.measurement.a0 r0 = new com.google.android.gms.internal.measurement.a0
            r0.<init>(r2, r4)
            return
        L36:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r0 = r0 & r1
            if (r0 != 0) goto L41
            r2.append(r6)
        L41:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = java.lang.String.valueOf(r2)
            java.lang.String r1 = r5.concat(r1)
            r0.<init>(r1)
            throw r0
        L4f:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r3)
            throw r0
        L55:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r0 = r0 & r1
            if (r0 != 0) goto L60
            r2.append(r6)
        L60:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = java.lang.String.valueOf(r2)
            java.lang.String r1 = r5.concat(r1)
            r0.<init>(r1)
            throw r0
        L6e:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r3)
            throw r0
        L74:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r0 = r0 & r1
            if (r0 != 0) goto L7f
            r2.append(r6)
        L7f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = java.lang.String.valueOf(r2)
            java.lang.String r1 = r5.concat(r1)
            r0.<init>(r1)
            throw r0
        L8d:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null filePurpose"
            r0.<init>(r1)
            throw r0
        L95:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r3)
            throw r0
    }

    public AbstractC4574c0() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract com.google.android.gms.internal.measurement.EnumC4588e0 a();

    public abstract com.google.android.gms.internal.measurement.EnumC4581d0 b();

    public abstract java.lang.String c();

    public abstract boolean d();
}
