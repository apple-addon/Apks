package p186ie;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f59831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ve.l f59832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f59833c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.os.Bundle f59834d;

    public w(int r2, int r3, android.os.Bundle r4) {
            r1 = this;
            r1.<init>()
            Ve.l r0 = new Ve.l
            r0.<init>()
            r1.f59832b = r0
            r1.f59831a = r2
            r1.f59833c = r3
            r1.f59834d = r4
            return
    }

    public abstract void a(android.os.Bundle r1);

    public abstract boolean b();

    public final void c(p186ie.x r3) {
            r2 = this;
            java.lang.String r0 = "MessengerIpcClient"
            r1 = 3
            boolean r0 = android.util.Log.isLoggable(r0, r1)
            if (r0 == 0) goto Lf
            r2.toString()
            r3.toString()
        Lf:
            Ve.l r2 = r2.f59832b
            r2.a(r3)
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Request { what="
            r0.<init>(r1)
            int r1 = r2.f59833c
            r0.append(r1)
            java.lang.String r1 = " id="
            r0.append(r1)
            int r1 = r2.f59831a
            r0.append(r1)
            java.lang.String r1 = " oneWay="
            r0.append(r1)
            boolean r2 = r2.b()
            r0.append(r2)
            java.lang.String r2 = "}"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
