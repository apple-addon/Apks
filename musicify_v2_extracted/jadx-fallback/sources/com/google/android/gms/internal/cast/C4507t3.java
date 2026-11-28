package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.t3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4507t3 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final p146ge.C4993b f53309i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final java.lang.String f53310j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static com.google.android.gms.internal.cast.C4507t3 f53311k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.C4521v1 f53312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.content.SharedPreferences f53313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f53314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.W2 f53315d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.HandlerC4496s0 f53316e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.HashSet f53317f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.HashSet f53318g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f53319h;

    static {
            ge.b r0 = new ge.b
            r1 = 0
            java.lang.String r2 = "FeatureUsageAnalytics"
            r0.<init>(r2, r1)
            com.google.android.gms.internal.cast.C4507t3.f53309i = r0
            java.lang.String r0 = "22.2.0"
            com.google.android.gms.internal.cast.C4507t3.f53310j = r0
            return
    }

    public C4507t3(android.content.SharedPreferences r1, com.google.android.gms.internal.cast.C4521v1 r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.f53313b = r1
            r0.f53312a = r2
            r0.f53314c = r3
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            r0.f53317f = r1
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            r0.f53318g = r1
            com.google.android.gms.internal.cast.s0 r1 = new com.google.android.gms.internal.cast.s0
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            r1.<init>(r2)
            r0.f53316e = r1
            com.google.android.gms.internal.cast.W2 r1 = new com.google.android.gms.internal.cast.W2
            r1.<init>(r0)
            r0.f53315d = r1
            return
    }

    public static void a(com.google.android.gms.internal.cast.N2 r5) {
            boolean r0 = com.google.android.gms.internal.cast.C4521v1.f53335k
            if (r0 == 0) goto L41
            com.google.android.gms.internal.cast.t3 r0 = com.google.android.gms.internal.cast.C4507t3.f53311k
            if (r0 != 0) goto L9
            goto L41
        L9:
            int r1 = r5.a()
            java.lang.String r1 = java.lang.Integer.toString(r1)
            android.content.SharedPreferences r2 = r0.f53313b
            android.content.SharedPreferences$Editor r3 = r2.edit()
            java.lang.String r4 = "feature_usage_timestamp_reported_feature_"
            java.lang.String r4 = A.b.e(r4, r1)
            boolean r2 = r2.contains(r4)
            if (r2 == 0) goto L24
            goto L2a
        L24:
            java.lang.String r2 = "feature_usage_timestamp_detected_feature_"
            java.lang.String r4 = A.b.e(r2, r1)
        L2a:
            long r1 = java.lang.System.currentTimeMillis()
            android.content.SharedPreferences$Editor r1 = r3.putLong(r4, r1)
            r1.apply()
            java.util.HashSet r1 = r0.f53317f
            r1.add(r5)
            com.google.android.gms.internal.cast.s0 r5 = r0.f53316e
            com.google.android.gms.internal.cast.W2 r0 = r0.f53315d
            r5.post(r0)
        L41:
            return
    }

    public static com.google.android.gms.internal.cast.N2 c(java.lang.String r0) {
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> Lb7
            switch(r0) {
                case 0: goto Lb4;
                case 1: goto Lb1;
                case 2: goto Lae;
                case 3: goto Lab;
                case 4: goto La8;
                case 5: goto La5;
                case 6: goto La2;
                case 7: goto L9f;
                case 8: goto L9c;
                case 9: goto L99;
                case 10: goto L96;
                case 11: goto L93;
                case 12: goto L90;
                case 13: goto L8d;
                case 14: goto L8a;
                case 15: goto L87;
                case 16: goto L84;
                case 17: goto L81;
                case 18: goto L7e;
                case 19: goto L7b;
                case 20: goto L78;
                case 21: goto L75;
                case 22: goto L72;
                case 23: goto L6f;
                case 24: goto L6c;
                case 25: goto L69;
                case 26: goto L66;
                case 27: goto L63;
                case 28: goto L60;
                case 29: goto L5d;
                case 30: goto L5a;
                case 31: goto L57;
                case 32: goto L54;
                case 33: goto L51;
                case 34: goto L4e;
                case 35: goto L4b;
                case 36: goto L48;
                case 37: goto L45;
                case 38: goto L42;
                case 39: goto L3f;
                case 40: goto L3c;
                case 41: goto L39;
                case 42: goto L36;
                case 43: goto L33;
                case 44: goto L30;
                case 45: goto L2d;
                case 46: goto L2a;
                case 47: goto L27;
                case 48: goto L24;
                case 49: goto L21;
                case 50: goto L1e;
                case 51: goto L1b;
                case 52: goto L18;
                case 53: goto L15;
                case 54: goto L12;
                case 55: goto Lf;
                case 56: goto Lc;
                case 57: goto L9;
                default: goto L7;
            }     // Catch: java.lang.NumberFormatException -> Lb7
        L7:
            r0 = 0
            return r0
        L9:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzaf     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        Lc:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzae     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        Lf:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzad     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L12:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzac     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L15:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzab     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L18:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzaa     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L1b:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzZ     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L1e:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzY     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L21:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzX     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L24:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzW     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L27:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzV     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L2a:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzU     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L2d:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzT     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L30:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzS     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L33:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzR     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L36:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzQ     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L39:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzP     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L3c:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzO     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L3f:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzN     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L42:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzM     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L45:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzL     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L48:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzK     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L4b:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzJ     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L4e:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzI     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L51:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzH     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L54:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzG     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L57:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzF     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L5a:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzE     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L5d:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzD     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L60:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzC     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L63:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzB     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L66:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzA     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L69:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzz     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L6c:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzy     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L6f:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzx     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L72:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzw     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L75:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzv     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L78:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzu     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L7b:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzt     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L7e:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzs     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L81:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzr     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L84:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzq     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L87:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzp     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L8a:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzo     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L8d:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzn     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L90:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzm     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L93:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzl     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L96:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzk     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L99:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzj     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L9c:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzi     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        L9f:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzh     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        La2:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzg     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        La5:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzf     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        La8:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zze     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        Lab:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzd     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        Lae:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzc     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        Lb1:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zzb     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        Lb4:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zza     // Catch: java.lang.NumberFormatException -> Lb7
            return r0
        Lb7:
            com.google.android.gms.internal.cast.N2 r0 = com.google.android.gms.internal.cast.N2.zza
            return r0
    }

    public final void b(java.util.HashSet r2) {
            r1 = this;
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L7
            return
        L7:
            android.content.SharedPreferences r1 = r1.f53313b
            android.content.SharedPreferences$Editor r1 = r1.edit()
            java.util.Iterator r2 = r2.iterator()
        L11:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L21
            java.lang.Object r0 = r2.next()
            java.lang.String r0 = (java.lang.String) r0
            r1.remove(r0)
            goto L11
        L21:
            r1.apply()
            return
    }
}
