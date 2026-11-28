package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.os.Bundle f17235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Re.D2 f17236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Re.D2 f17237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f17238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Re.F2 f17239e;

    public E2(Re.F2 r1, android.os.Bundle r2, Re.D2 r3, Re.D2 r4, long r5) {
            r0 = this;
            r0.<init>()
            r0.f17235a = r2
            r0.f17236b = r3
            r0.f17237c = r4
            r0.f17238d = r5
            r0.f17239e = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r9 = this;
            android.os.Bundle r0 = r9.f17235a
            java.lang.String r1 = "screen_name"
            r0.remove(r1)
            java.lang.String r1 = "screen_class"
            r0.remove(r1)
            Re.F2 r2 = r9.f17239e
            Re.o4 r1 = r2.e()
            r3 = 0
            r4 = 0
            java.lang.String r5 = "screen_view"
            android.os.Bundle r8 = r1.u(r5, r0, r3, r4)
            Re.D2 r3 = r9.f17236b
            Re.D2 r4 = r9.f17237c
            long r5 = r9.f17238d
            r7 = 1
            r2.q(r3, r4, r5, r7, r8)
            return
    }
}
