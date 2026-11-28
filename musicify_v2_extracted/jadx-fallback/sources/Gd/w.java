package Gd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@com.google.auto.value.AutoValue
public abstract class w {

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<Gd.w.a> {
        private static final /* synthetic */ Gd.w.a[] $VALUES = null;
        public static final Gd.w.a CDMA = null;
        public static final Gd.w.a COMBINED = null;
        public static final Gd.w.a EDGE = null;
        public static final Gd.w.a EHRPD = null;
        public static final Gd.w.a EVDO_0 = null;
        public static final Gd.w.a EVDO_A = null;
        public static final Gd.w.a EVDO_B = null;
        public static final Gd.w.a GPRS = null;
        public static final Gd.w.a GSM = null;
        public static final Gd.w.a HSDPA = null;
        public static final Gd.w.a HSPA = null;
        public static final Gd.w.a HSPAP = null;
        public static final Gd.w.a HSUPA = null;
        public static final Gd.w.a IDEN = null;
        public static final Gd.w.a IWLAN = null;
        public static final Gd.w.a LTE = null;
        public static final Gd.w.a LTE_CA = null;
        public static final Gd.w.a RTT = null;
        public static final Gd.w.a TD_SCDMA = null;
        public static final Gd.w.a UMTS = null;
        public static final Gd.w.a UNKNOWN_MOBILE_SUBTYPE = null;
        private static final android.util.SparseArray<Gd.w.a> valueMap = null;
        private final int value;

        static {
                Gd.w$a r1 = new Gd.w$a
                java.lang.String r0 = "UNKNOWN_MOBILE_SUBTYPE"
                r2 = 0
                r1.<init>(r0, r2, r2)
                Gd.w.a.UNKNOWN_MOBILE_SUBTYPE = r1
                r0 = r2
                Gd.w$a r2 = new Gd.w$a
                java.lang.String r3 = "GPRS"
                r4 = 1
                r2.<init>(r3, r4, r4)
                Gd.w.a.GPRS = r2
                Gd.w$a r3 = new Gd.w$a
                java.lang.String r5 = "EDGE"
                r6 = 2
                r3.<init>(r5, r6, r6)
                Gd.w.a.EDGE = r3
                r5 = r4
                Gd.w$a r4 = new Gd.w$a
                java.lang.String r7 = "UMTS"
                r8 = 3
                r4.<init>(r7, r8, r8)
                Gd.w.a.UMTS = r4
                r7 = r5
                Gd.w$a r5 = new Gd.w$a
                java.lang.String r9 = "CDMA"
                r10 = 4
                r5.<init>(r9, r10, r10)
                Gd.w.a.CDMA = r5
                r9 = r6
                Gd.w$a r6 = new Gd.w$a
                java.lang.String r11 = "EVDO_0"
                r12 = 5
                r6.<init>(r11, r12, r12)
                Gd.w.a.EVDO_0 = r6
                r11 = r7
                Gd.w$a r7 = new Gd.w$a
                java.lang.String r13 = "EVDO_A"
                r14 = 6
                r7.<init>(r13, r14, r14)
                Gd.w.a.EVDO_A = r7
                r13 = r8
                Gd.w$a r8 = new Gd.w$a
                java.lang.String r15 = "RTT"
                r0 = 7
                r8.<init>(r15, r0, r0)
                Gd.w.a.RTT = r8
                r15 = r9
                Gd.w$a r9 = new Gd.w$a
                java.lang.String r10 = "HSDPA"
                r0 = 8
                r9.<init>(r10, r0, r0)
                Gd.w.a.HSDPA = r9
                Gd.w$a r10 = new Gd.w$a
                java.lang.String r11 = "HSUPA"
                r0 = 9
                r10.<init>(r11, r0, r0)
                Gd.w.a.HSUPA = r10
                Gd.w$a r11 = new Gd.w$a
                java.lang.String r12 = "HSPA"
                r0 = 10
                r11.<init>(r12, r0, r0)
                Gd.w.a.HSPA = r11
                Gd.w$a r12 = new Gd.w$a
                java.lang.String r13 = "IDEN"
                r0 = 11
                r12.<init>(r13, r0, r0)
                Gd.w.a.IDEN = r12
                Gd.w$a r13 = new Gd.w$a
                java.lang.String r14 = "EVDO_B"
                r0 = 12
                r13.<init>(r14, r0, r0)
                Gd.w.a.EVDO_B = r13
                Gd.w$a r14 = new Gd.w$a
                java.lang.String r15 = "LTE"
                r0 = 13
                r14.<init>(r15, r0, r0)
                Gd.w.a.LTE = r14
                Gd.w$a r15 = new Gd.w$a
                java.lang.String r0 = "EHRPD"
                r22 = r1
                r1 = 14
                r15.<init>(r0, r1, r1)
                Gd.w.a.EHRPD = r15
                Gd.w$a r0 = new Gd.w$a
                java.lang.String r1 = "HSPAP"
                r23 = r2
                r2 = 15
                r0.<init>(r1, r2, r2)
                Gd.w.a.HSPAP = r0
                Gd.w$a r1 = new Gd.w$a
                java.lang.String r2 = "GSM"
                r24 = r0
                r0 = 16
                r1.<init>(r2, r0, r0)
                Gd.w.a.GSM = r1
                Gd.w$a r2 = new Gd.w$a
                java.lang.String r0 = "TD_SCDMA"
                r25 = r1
                r1 = 17
                r2.<init>(r0, r1, r1)
                Gd.w.a.TD_SCDMA = r2
                Gd.w$a r0 = new Gd.w$a
                java.lang.String r1 = "IWLAN"
                r26 = r2
                r2 = 18
                r0.<init>(r1, r2, r2)
                Gd.w.a.IWLAN = r0
                Gd.w$a r1 = new Gd.w$a
                java.lang.String r2 = "LTE_CA"
                r27 = r0
                r0 = 19
                r1.<init>(r2, r0, r0)
                Gd.w.a.LTE_CA = r1
                Gd.w$a r2 = new Gd.w$a
                r0 = 100
                r28 = r1
                java.lang.String r1 = "COMBINED"
                r29 = r3
                r3 = 20
                r2.<init>(r1, r3, r0)
                Gd.w.a.COMBINED = r2
                r21 = r2
                r1 = r22
                r2 = r23
                r16 = r24
                r17 = r25
                r18 = r26
                r19 = r27
                r20 = r28
                r3 = r29
                r0 = 0
                Gd.w$a[] r21 = new Gd.w.a[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21}
                r30 = r16
                r31 = r17
                r32 = r18
                r33 = r19
                r34 = r20
                Gd.w.a.$VALUES = r21
                android.util.SparseArray r0 = new android.util.SparseArray
                r0.<init>()
                Gd.w.a.valueMap = r0
                r17 = r15
                r15 = 0
                r0.put(r15, r1)
                r1 = 1
                r0.put(r1, r2)
                r15 = 2
                r0.put(r15, r3)
                r1 = 3
                r0.put(r1, r4)
                r1 = 4
                r0.put(r1, r5)
                r1 = 5
                r0.put(r1, r6)
                r1 = 6
                r0.put(r1, r7)
                r1 = 7
                r0.put(r1, r8)
                r1 = 8
                r0.put(r1, r9)
                r1 = 9
                r0.put(r1, r10)
                r1 = 10
                r0.put(r1, r11)
                r1 = 11
                r0.put(r1, r12)
                r1 = 12
                r0.put(r1, r13)
                r1 = 13
                r0.put(r1, r14)
                r15 = r17
                r1 = 14
                r0.put(r1, r15)
                r1 = r30
                r2 = 15
                r0.put(r2, r1)
                r1 = r31
                r2 = 16
                r0.put(r2, r1)
                r1 = r32
                r2 = 17
                r0.put(r2, r1)
                r1 = r33
                r2 = 18
                r0.put(r2, r1)
                r1 = r34
                r2 = 19
                r0.put(r2, r1)
                return
        }

        public a(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static Gd.w.a a(int r1) {
                android.util.SparseArray<Gd.w$a> r0 = Gd.w.a.valueMap
                java.lang.Object r1 = r0.get(r1)
                Gd.w$a r1 = (Gd.w.a) r1
                return r1
        }

        public static Gd.w.a valueOf(java.lang.String r1) {
                java.lang.Class<Gd.w$a> r0 = Gd.w.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Gd.w$a r1 = (Gd.w.a) r1
                return r1
        }

        public static Gd.w.a[] values() {
                Gd.w$a[] r0 = Gd.w.a.$VALUES
                java.lang.Object r0 = r0.clone()
                Gd.w$a[] r0 = (Gd.w.a[]) r0
                return r0
        }

        public final int e() {
                r0 = this;
                int r0 = r0.value
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<Gd.w.b> {
        private static final /* synthetic */ Gd.w.b[] $VALUES = null;
        public static final Gd.w.b BLUETOOTH = null;
        public static final Gd.w.b DUMMY = null;
        public static final Gd.w.b ETHERNET = null;
        public static final Gd.w.b MOBILE = null;
        public static final Gd.w.b MOBILE_CBS = null;
        public static final Gd.w.b MOBILE_DUN = null;
        public static final Gd.w.b MOBILE_EMERGENCY = null;
        public static final Gd.w.b MOBILE_FOTA = null;
        public static final Gd.w.b MOBILE_HIPRI = null;
        public static final Gd.w.b MOBILE_IA = null;
        public static final Gd.w.b MOBILE_IMS = null;
        public static final Gd.w.b MOBILE_MMS = null;
        public static final Gd.w.b MOBILE_SUPL = null;
        public static final Gd.w.b NONE = null;
        public static final Gd.w.b PROXY = null;
        public static final Gd.w.b VPN = null;
        public static final Gd.w.b WIFI = null;
        public static final Gd.w.b WIFI_P2P = null;
        public static final Gd.w.b WIMAX = null;
        private static final android.util.SparseArray<Gd.w.b> valueMap = null;
        private final int value;

        static {
                Gd.w$b r1 = new Gd.w$b
                java.lang.String r0 = "MOBILE"
                r2 = 0
                r1.<init>(r0, r2, r2)
                Gd.w.b.MOBILE = r1
                r0 = r2
                Gd.w$b r2 = new Gd.w$b
                java.lang.String r3 = "WIFI"
                r4 = 1
                r2.<init>(r3, r4, r4)
                Gd.w.b.WIFI = r2
                Gd.w$b r3 = new Gd.w$b
                java.lang.String r5 = "MOBILE_MMS"
                r6 = 2
                r3.<init>(r5, r6, r6)
                Gd.w.b.MOBILE_MMS = r3
                r5 = r4
                Gd.w$b r4 = new Gd.w$b
                java.lang.String r7 = "MOBILE_SUPL"
                r8 = 3
                r4.<init>(r7, r8, r8)
                Gd.w.b.MOBILE_SUPL = r4
                r7 = r5
                Gd.w$b r5 = new Gd.w$b
                java.lang.String r9 = "MOBILE_DUN"
                r10 = 4
                r5.<init>(r9, r10, r10)
                Gd.w.b.MOBILE_DUN = r5
                r9 = r6
                Gd.w$b r6 = new Gd.w$b
                java.lang.String r11 = "MOBILE_HIPRI"
                r12 = 5
                r6.<init>(r11, r12, r12)
                Gd.w.b.MOBILE_HIPRI = r6
                r11 = r7
                Gd.w$b r7 = new Gd.w$b
                java.lang.String r13 = "WIMAX"
                r14 = 6
                r7.<init>(r13, r14, r14)
                Gd.w.b.WIMAX = r7
                r13 = r8
                Gd.w$b r8 = new Gd.w$b
                java.lang.String r15 = "BLUETOOTH"
                r0 = 7
                r8.<init>(r15, r0, r0)
                Gd.w.b.BLUETOOTH = r8
                r15 = r9
                Gd.w$b r9 = new Gd.w$b
                java.lang.String r10 = "DUMMY"
                r0 = 8
                r9.<init>(r10, r0, r0)
                Gd.w.b.DUMMY = r9
                Gd.w$b r10 = new Gd.w$b
                java.lang.String r11 = "ETHERNET"
                r0 = 9
                r10.<init>(r11, r0, r0)
                Gd.w.b.ETHERNET = r10
                Gd.w$b r11 = new Gd.w$b
                java.lang.String r12 = "MOBILE_FOTA"
                r0 = 10
                r11.<init>(r12, r0, r0)
                Gd.w.b.MOBILE_FOTA = r11
                Gd.w$b r12 = new Gd.w$b
                java.lang.String r13 = "MOBILE_IMS"
                r0 = 11
                r12.<init>(r13, r0, r0)
                Gd.w.b.MOBILE_IMS = r12
                Gd.w$b r13 = new Gd.w$b
                java.lang.String r14 = "MOBILE_CBS"
                r0 = 12
                r13.<init>(r14, r0, r0)
                Gd.w.b.MOBILE_CBS = r13
                Gd.w$b r14 = new Gd.w$b
                java.lang.String r15 = "WIFI_P2P"
                r0 = 13
                r14.<init>(r15, r0, r0)
                Gd.w.b.WIFI_P2P = r14
                Gd.w$b r15 = new Gd.w$b
                java.lang.String r0 = "MOBILE_IA"
                r21 = r1
                r1 = 14
                r15.<init>(r0, r1, r1)
                Gd.w.b.MOBILE_IA = r15
                Gd.w$b r0 = new Gd.w$b
                java.lang.String r1 = "MOBILE_EMERGENCY"
                r22 = r2
                r2 = 15
                r0.<init>(r1, r2, r2)
                Gd.w.b.MOBILE_EMERGENCY = r0
                Gd.w$b r1 = new Gd.w$b
                java.lang.String r2 = "PROXY"
                r23 = r0
                r0 = 16
                r1.<init>(r2, r0, r0)
                Gd.w.b.PROXY = r1
                Gd.w$b r2 = new Gd.w$b
                java.lang.String r0 = "VPN"
                r24 = r1
                r1 = 17
                r2.<init>(r0, r1, r1)
                Gd.w.b.VPN = r2
                Gd.w$b r0 = new Gd.w$b
                java.lang.String r1 = "NONE"
                r25 = r2
                r2 = 18
                r26 = r3
                r3 = -1
                r0.<init>(r1, r2, r3)
                Gd.w.b.NONE = r0
                r19 = r0
                r1 = r21
                r2 = r22
                r16 = r23
                r17 = r24
                r18 = r25
                r3 = r26
                r0 = 0
                Gd.w$b[] r20 = new Gd.w.b[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19}
                r27 = r16
                r28 = r17
                r29 = r18
                r30 = r19
                Gd.w.b.$VALUES = r20
                android.util.SparseArray r0 = new android.util.SparseArray
                r0.<init>()
                Gd.w.b.valueMap = r0
                r17 = r15
                r15 = 0
                r0.put(r15, r1)
                r1 = 1
                r0.put(r1, r2)
                r15 = 2
                r0.put(r15, r3)
                r1 = 3
                r0.put(r1, r4)
                r1 = 4
                r0.put(r1, r5)
                r1 = 5
                r0.put(r1, r6)
                r1 = 6
                r0.put(r1, r7)
                r1 = 7
                r0.put(r1, r8)
                r1 = 8
                r0.put(r1, r9)
                r1 = 9
                r0.put(r1, r10)
                r1 = 10
                r0.put(r1, r11)
                r1 = 11
                r0.put(r1, r12)
                r1 = 12
                r0.put(r1, r13)
                r1 = 13
                r0.put(r1, r14)
                r15 = r17
                r1 = 14
                r0.put(r1, r15)
                r1 = r27
                r2 = 15
                r0.put(r2, r1)
                r1 = r28
                r2 = 16
                r0.put(r2, r1)
                r1 = r29
                r2 = 17
                r0.put(r2, r1)
                r1 = r30
                r2 = -1
                r0.put(r2, r1)
                return
        }

        public b(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static Gd.w.b a(int r1) {
                android.util.SparseArray<Gd.w$b> r0 = Gd.w.b.valueMap
                java.lang.Object r1 = r0.get(r1)
                Gd.w$b r1 = (Gd.w.b) r1
                return r1
        }

        public static Gd.w.b valueOf(java.lang.String r1) {
                java.lang.Class<Gd.w$b> r0 = Gd.w.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Gd.w$b r1 = (Gd.w.b) r1
                return r1
        }

        public static Gd.w.b[] values() {
                Gd.w$b[] r0 = Gd.w.b.$VALUES
                java.lang.Object r0 = r0.clone()
                Gd.w$b[] r0 = (Gd.w.b[]) r0
                return r0
        }

        public final int e() {
                r0 = this;
                int r0 = r0.value
                return r0
        }
    }

    public w() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract Gd.w.a a();

    public abstract Gd.w.b b();
}
