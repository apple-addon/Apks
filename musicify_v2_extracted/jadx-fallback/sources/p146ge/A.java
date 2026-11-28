package p146ge;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class A implements p245le.InterfaceC5409n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f58723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.io.Serializable f58724b;

    public A() {
            r2 = this;
            r2.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r1 = 64
            r0.<init>(r1)
            r2.f58723a = r0
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            r2.f58724b = r0
            return
    }

    public /* synthetic */ A(p146ge.B r1, java.lang.String[] r2) {
            r0 = this;
            r0.<init>()
            r0.f58723a = r1
            r0.f58724b = r2
            return
    }

    public p303od.l a(java.lang.Class r4) {
            r3 = this;
            monitor-enter(r3)
            java.lang.Object r0 = r3.f58723a     // Catch: java.lang.Throwable -> L13
            java.util.HashMap r0 = (java.util.HashMap) r0     // Catch: java.lang.Throwable -> L13
            Bd.u r1 = new Bd.u     // Catch: java.lang.Throwable -> L13
            r2 = 0
            r1.<init>(r4, r2)     // Catch: java.lang.Throwable -> L13
            java.lang.Object r4 = r0.get(r1)     // Catch: java.lang.Throwable -> L13
            od.l r4 = (p303od.l) r4     // Catch: java.lang.Throwable -> L13
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L13
            return r4
        L13:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L13
            throw r4
    }

    @Override // p245le.InterfaceC5409n
    public void accept(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            Ve.l r4 = (Ve.l) r4
            ge.C r3 = (p146ge.C) r3
            ge.x r0 = new ge.x
            java.lang.Object r1 = r2.f58723a
            ge.B r1 = (p146ge.B) r1
            r0.<init>(r1, r4)
            android.os.IInterface r3 = r3.z()
            ge.m r3 = (p146ge.m) r3
            ke.c r4 = com.google.android.gms.internal.cast.C4498s2.a()
            android.os.Parcel r1 = r3.s()
            com.google.android.gms.internal.cast.C4369c0.c(r1, r0)
            java.io.Serializable r2 = r2.f58724b
            java.lang.String[] r2 = (java.lang.String[]) r2
            r1.writeStringArray(r2)
            com.google.android.gms.internal.cast.C4369c0.b(r1, r4)
            r2 = 5
            r3.M3(r1, r2)
            return
    }

    public p303od.l b(p303od.g r3) {
            r2 = this;
            monitor-enter(r2)
            java.lang.Object r0 = r2.f58723a     // Catch: java.lang.Throwable -> L12
            java.util.HashMap r0 = (java.util.HashMap) r0     // Catch: java.lang.Throwable -> L12
            Bd.u r1 = new Bd.u     // Catch: java.lang.Throwable -> L12
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L12
            java.lang.Object r3 = r0.get(r1)     // Catch: java.lang.Throwable -> L12
            od.l r3 = (p303od.l) r3     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
    }
}
