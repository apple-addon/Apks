package W4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f24760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f24761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.content.SharedPreferences f24762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.content.SharedPreferences.Editor f24763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f24764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.String f24765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.preference.PreferenceScreen f24766g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.preference.b f24767h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.preference.b f24768i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public androidx.preference.b f24769j;

    public f(android.content.Context r3) {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.f24761b = r0
            r2.f24760a = r3
            java.lang.String r3 = a(r3)
            r2.f24765f = r3
            r3 = 0
            r2.f24762c = r3
            return
    }

    public static java.lang.String a(android.content.Context r1) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r1.getPackageName()
            r0.append(r1)
            java.lang.String r1 = "_preferences"
            r0.append(r1)
            java.lang.String r1 = r0.toString()
            return r1
    }

    public final android.content.SharedPreferences.Editor b() {
            r1 = this;
            boolean r0 = r1.f24764e
            if (r0 == 0) goto L15
            android.content.SharedPreferences$Editor r0 = r1.f24763d
            if (r0 != 0) goto L12
            android.content.SharedPreferences r0 = r1.c()
            android.content.SharedPreferences$Editor r0 = r0.edit()
            r1.f24763d = r0
        L12:
            android.content.SharedPreferences$Editor r1 = r1.f24763d
            return r1
        L15:
            android.content.SharedPreferences r1 = r1.c()
            android.content.SharedPreferences$Editor r1 = r1.edit()
            return r1
    }

    public final android.content.SharedPreferences c() {
            r3 = this;
            android.content.SharedPreferences r0 = r3.f24762c
            if (r0 != 0) goto Lf
            java.lang.String r0 = r3.f24765f
            r1 = 0
            android.content.Context r2 = r3.f24760a
            android.content.SharedPreferences r0 = r2.getSharedPreferences(r0, r1)
            r3.f24762c = r0
        Lf:
            android.content.SharedPreferences r3 = r3.f24762c
            return r3
    }
}
