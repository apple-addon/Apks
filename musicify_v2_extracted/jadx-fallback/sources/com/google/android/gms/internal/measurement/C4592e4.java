package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4592e4 implements com.google.android.gms.internal.measurement.S3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.T3 f53728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f53729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object[] f53730c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f53731d;

    public C4592e4(com.google.android.gms.internal.measurement.T3 r4, java.lang.String r5, java.lang.Object[] r6) {
            r3 = this;
            r3.<init>()
            r3.f53728a = r4
            r3.f53729b = r5
            r3.f53730c = r6
            r4 = 0
            char r4 = r5.charAt(r4)
            r6 = 55296(0xd800, float:7.7486E-41)
            if (r4 >= r6) goto L16
            r3.f53731d = r4
            return
        L16:
            r4 = r4 & 8191(0x1fff, float:1.1478E-41)
            r0 = 1
            r1 = 13
        L1b:
            int r2 = r0 + 1
            char r0 = r5.charAt(r0)
            if (r0 < r6) goto L2b
            r0 = r0 & 8191(0x1fff, float:1.1478E-41)
            int r0 = r0 << r1
            r4 = r4 | r0
            int r1 = r1 + 13
            r0 = r2
            goto L1b
        L2b:
            int r5 = r0 << r1
            r4 = r4 | r5
            r3.f53731d = r4
            return
    }

    @Override // com.google.android.gms.internal.measurement.S3
    public final com.google.android.gms.internal.measurement.T3 a() {
            r0 = this;
            com.google.android.gms.internal.measurement.T3 r0 = r0.f53728a
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.S3
    public final com.google.android.gms.internal.measurement.EnumC4564a4 b() {
            r1 = this;
            int r1 = r1.f53731d
            r0 = r1 & 1
            if (r0 == 0) goto L9
            com.google.android.gms.internal.measurement.a4 r1 = com.google.android.gms.internal.measurement.EnumC4564a4.zza
            return r1
        L9:
            r0 = 4
            r1 = r1 & r0
            if (r1 != r0) goto L10
            com.google.android.gms.internal.measurement.a4 r1 = com.google.android.gms.internal.measurement.EnumC4564a4.zzc
            return r1
        L10:
            com.google.android.gms.internal.measurement.a4 r1 = com.google.android.gms.internal.measurement.EnumC4564a4.zzb
            return r1
    }

    @Override // com.google.android.gms.internal.measurement.S3
    public final boolean c() {
            r1 = this;
            int r1 = r1.f53731d
            r0 = 2
            r1 = r1 & r0
            if (r1 != r0) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }
}
