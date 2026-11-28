package K9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f10728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.util.Map f10729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.util.Map f10730c;

    public int a() {
            r0 = this;
            java.lang.Object r0 = r0.f10728a
            K9.c r0 = (K9.c) r0
            java.io.Serializable r0 = r0.f10706a
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            return r0
    }

    public void b(int r2, java.lang.String r3, java.lang.String r4) {
            r1 = this;
            java.lang.Object r0 = r1.f10728a
            java.util.HashMap r0 = (java.util.HashMap) r0
            r0.put(r3, r4)
            java.util.Map r0 = r1.f10729b
            java.util.HashMap r0 = (java.util.HashMap) r0
            r0.put(r4, r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.util.Map r1 = r1.f10730c
            java.util.HashMap r1 = (java.util.HashMap) r1
            r1.put(r3, r2)
            return
    }
}
