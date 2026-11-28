package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F1 implements Re.Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.String[] f17244b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.String[] f17245c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17246a;

    static {
            java.lang.String r13 = "session_number"
            java.lang.String r14 = "session_id"
            java.lang.String r0 = "firebase_last_notification"
            java.lang.String r1 = "first_open_time"
            java.lang.String r2 = "first_visit_time"
            java.lang.String r3 = "last_deep_link_referrer"
            java.lang.String r4 = "user_id"
            java.lang.String r5 = "last_advertising_id_reset"
            java.lang.String r6 = "first_open_after_install"
            java.lang.String r7 = "lifetime_user_engagement"
            java.lang.String r8 = "session_user_engagement"
            java.lang.String r9 = "non_personalized_ads"
            java.lang.String r10 = "ga_session_number"
            java.lang.String r11 = "ga_session_id"
            java.lang.String r12 = "last_gclid"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14}
            Re.F1.f17244b = r0
            java.lang.String r14 = "_sno"
            java.lang.String r15 = "_sid"
            java.lang.String r1 = "_ln"
            java.lang.String r2 = "_fot"
            java.lang.String r3 = "_fvt"
            java.lang.String r4 = "_ldl"
            java.lang.String r5 = "_id"
            java.lang.String r6 = "_lair"
            java.lang.String r7 = "_fi"
            java.lang.String r8 = "_lte"
            java.lang.String r9 = "_se"
            java.lang.String r10 = "_npa"
            java.lang.String r11 = "_sno"
            java.lang.String r12 = "_sid"
            java.lang.String r13 = "_lgclid"
            java.lang.String[] r0 = new java.lang.String[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15}
            Re.F1.f17245c = r0
            return
    }

    public /* synthetic */ F1(int r1) {
            r0 = this;
            r0.f17246a = r1
            r0.<init>()
            return
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f17246a
            switch(r2) {
                case 1: goto L16;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.J()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
        L16:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.n()
            int r2 = (int) r0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
    }
}
