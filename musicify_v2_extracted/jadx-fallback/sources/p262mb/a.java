package p262mb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface a {
    static android.telephony.TelephonyManager c(android.content.Context r1) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "phone"
            java.lang.Object r1 = r1.getSystemService(r0)
            boolean r0 = r1 instanceof android.telephony.TelephonyManager
            if (r0 == 0) goto L12
            android.telephony.TelephonyManager r1 = (android.telephony.TelephonyManager) r1
            return r1
        L12:
            r1 = 0
            return r1
    }

    @p020ai.InterfaceC2824d
    static p262mb.a f() {
            lb.a r0 = Oc.c.h()
            mb.a r0 = r0.f()
            return r0
    }

    boolean a(android.content.Context r1);

    boolean b(android.content.Context r1);

    java.lang.String d(android.content.Context r1);

    boolean e(android.content.Context r1);

    boolean g(android.content.Context r1);

    boolean h(android.content.Context r1);
}
