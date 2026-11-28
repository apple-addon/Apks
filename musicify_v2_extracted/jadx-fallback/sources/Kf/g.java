package Kf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g {
    public g() {
            r0 = this;
            r0.<init>()
            return
    }

    public static java.lang.Integer g(java.lang.String r1, android.os.Bundle r2) {
            boolean r0 = r2.containsKey(r1)
            if (r0 == 0) goto Lf
            int r1 = r2.getInt(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            return r1
        Lf:
            r1 = 0
            return r1
    }

    public abstract java.lang.Integer a();

    public abstract java.lang.Integer b();

    public abstract java.lang.Integer c();

    public abstract java.lang.String d();

    public abstract java.util.Date e();

    public abstract java.lang.Integer f();
}
