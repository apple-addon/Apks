package p441ve;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface a extends android.os.IInterface {

    /* JADX INFO: renamed from: ve.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractBinderC0855a extends Ie.i implements p441ve.a {
        public static p441ve.a A(android.os.IBinder r3) {
                if (r3 != 0) goto L4
                r3 = 0
                return r3
            L4:
                java.lang.String r0 = "com.google.android.gms.dynamic.IObjectWrapper"
                android.os.IInterface r1 = r3.queryLocalInterface(r0)
                boolean r2 = r1 instanceof p441ve.a
                if (r2 == 0) goto L11
                ve.a r1 = (p441ve.a) r1
                return r1
            L11:
                ve.c r1 = new ve.c
                r1.<init>(r3, r0)
                return r1
        }
    }
}
