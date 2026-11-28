package Ee;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public /* synthetic */ class f implements p245le.InterfaceC5409n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f3372a;

    public /* synthetic */ f(Ee.l r1, Xd.a r2) {
            r0 = this;
            r0.<init>()
            r0.f3372a = r2
            return
    }

    public /* synthetic */ f(java.lang.Object r1) {
            r0 = this;
            r0.f3372a = r1
            r0.<init>()
            return
    }

    public f(p406th.a r2) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "Base64 argument cannot be null"
            E1.M.n(r2, r0)
            r1.f3372a = r2
            return
    }

    public static void b(Ee.f r0, java.lang.String r1, K6.a r2, int r3) {
            r3 = r3 & 2
            if (r3 == 0) goto L6
            K6.a r2 = K6.a.SESSION
        L6:
            r0.getClass()
            java.lang.String r3 = "errorMessage"
            kotlin.jvm.internal.l.g(r1, r3)
            java.lang.String r1 = "errorType"
            kotlin.jvm.internal.l.g(r2, r1)
            com.apple.android.medialibrary.playlist.events.b r1 = new com.apple.android.medialibrary.playlist.events.b
            java.lang.String r3 = ""
            r1.<init>(r2, r3)
            java.lang.Object r0 = r0.f3372a
            androidx.lifecycle.MutableLiveData r0 = (androidx.lifecycle.MutableLiveData) r0
            r0.postValue(r1)
            return
    }

    @Override // p245le.InterfaceC5409n
    public void accept(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            Ee.m r3 = (Ee.m) r3
            Ve.l r4 = (Ve.l) r4
            Ee.i r0 = new Ee.i
            r0.<init>(r4)
            android.os.IInterface r3 = r3.z()
            Ee.z r3 = (Ee.z) r3
            java.lang.Object r2 = r2.f3372a
            Xd.a r2 = (Xd.a) r2
            android.os.Parcel r4 = r3.s()
            int r1 = Ee.q.f3384a
            r4.writeStrongBinder(r0)
            Ee.q.c(r4, r2)
            r2 = 1
            r3.A(r4, r2)
            return
    }
}
