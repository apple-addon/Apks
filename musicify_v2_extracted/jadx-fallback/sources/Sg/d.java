package Sg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@com.google.auto.value.AutoValue
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f20645a = 0;

    /* JADX INFO: compiled from: MusicApp */
    @com.google.auto.value.AutoValue.Builder
    public static abstract class a {
    }

    static {
            Sg.c$a r2 = Sg.c.a.ATTEMPT_MIGRATION
            if (r2 == 0) goto L12
            Sg.a r0 = new Sg.a
            r5 = 0
            r7 = 0
            r1 = 0
            r3 = 0
            r4 = 0
            r9 = 0
            r0.<init>(r1, r2, r3, r4, r5, r7, r9)
            return
        L12:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null registrationStatus"
            r0.<init>(r1)
            throw r0
    }

    public d() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract java.lang.String a();

    public abstract long b();

    public abstract java.lang.String c();

    public abstract java.lang.String d();

    public abstract java.lang.String e();

    public abstract Sg.c.a f();

    public abstract long g();
}
