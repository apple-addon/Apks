package Ae;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b extends Ke.a implements Ae.c {
    public b() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "com.google.android.gms.flags.IFlagProvider"
            r1.attachInterface(r1, r0)
            return
    }

    public static Ae.c asInterface(android.os.IBinder r2) {
            if (r2 != 0) goto L4
            r2 = 0
            return r2
        L4:
            java.lang.String r0 = "com.google.android.gms.flags.IFlagProvider"
            android.os.IInterface r0 = r2.queryLocalInterface(r0)
            boolean r1 = r0 instanceof Ae.c
            if (r1 == 0) goto L11
            Ae.c r0 = (Ae.c) r0
            return r0
        L11:
            Ae.a r0 = new Ae.a
            r0.<init>(r2)
            return r0
    }
}
