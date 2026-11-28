package p481xg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@com.google.auto.value.AutoValue
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ck.q0 f83891a = null;

    static {
            Kg.d r0 = new Kg.d
            r0.<init>()
            xg.a r1 = p481xg.a.f83847a
            java.lang.Class<xg.l> r2 = p481xg.l.class
            r0.a(r2, r1)
            java.lang.Class<xg.b> r2 = p481xg.b.class
            r0.a(r2, r1)
            Ck.q0 r1 = new Ck.q0
            r1.<init>(r0)
            p481xg.l.f83891a = r1
            return
    }

    public l() {
            r0 = this;
            r0.<init>()
            return
    }

    public static p481xg.b a(java.lang.String r8) throws org.json.JSONException {
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>(r8)
            java.lang.String r8 = "rolloutId"
            java.lang.String r4 = r0.getString(r8)
            java.lang.String r8 = "parameterKey"
            java.lang.String r5 = r0.getString(r8)
            java.lang.String r8 = "parameterValue"
            java.lang.String r8 = r0.getString(r8)
            java.lang.String r1 = "variantId"
            java.lang.String r7 = r0.getString(r1)
            java.lang.String r1 = "templateVersion"
            long r2 = r0.getLong(r1)
            int r0 = r8.length()
            r1 = 256(0x100, float:3.59E-43)
            if (r0 <= r1) goto L30
            r0 = 0
            java.lang.String r8 = r8.substring(r0, r1)
        L30:
            r6 = r8
            xg.b r1 = new xg.b
            r1.<init>(r2, r4, r5, r6, r7)
            return r1
    }

    public abstract java.lang.String b();

    public abstract java.lang.String c();

    public abstract java.lang.String d();

    public abstract long e();

    public abstract java.lang.String f();
}
