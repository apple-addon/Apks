package Re;

/* JADX INFO: renamed from: Re.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC2010z implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f18238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f18239c;

    public RunnableC2010z(Re.D0 r1, com.google.android.gms.internal.measurement.X r2, Re.D0 r3) {
            r0 = this;
            r3 = 1
            r0.f18237a = r3
            r0.<init>()
            r0.f18238b = r2
            r0.f18239c = r1
            return
    }

    public RunnableC2010z(Re.AbstractC1990v r2, Re.InterfaceC1997w1 r3) {
            r1 = this;
            r0 = 0
            r1.f18237a = r0
            r1.<init>()
            r1.f18238b = r3
            r1.f18239c = r2
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r5 = this;
            int r0 = r5.f18237a
            switch(r0) {
                case 0: goto L59;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r5.f18239c
            Re.D0 r0 = (Re.D0) r0
            Re.C0 r1 = r0.f17219b
            Re.R0 r2 = r1.f17206a
            Re.O0 r3 = r2.f17601k
            Re.R0.h(r3)
            r3.g()
            java.lang.Object r5 = r5.f18238b
            com.google.android.gms.internal.measurement.X r5 = (com.google.android.gms.internal.measurement.X) r5
            Re.m0 r2 = r2.f17600j
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            java.lang.String r4 = "package_name"
            java.lang.String r0 = r0.f17218a
            r3.putString(r4, r0)
            android.os.Bundle r5 = r5.o(r3)     // Catch: java.lang.Exception -> L38
            if (r5 != 0) goto L47
            Re.R0.h(r2)     // Catch: java.lang.Exception -> L38
            Re.o0 r5 = r2.f17991f     // Catch: java.lang.Exception -> L38
            java.lang.String r0 = "Install Referrer Service returned a null response"
            r5.b(r0)     // Catch: java.lang.Exception -> L38
            goto L47
        L38:
            r5 = move-exception
            Re.R0.h(r2)
            java.lang.String r5 = r5.getMessage()
            Re.o0 r0 = r2.f17991f
            java.lang.String r2 = "Exception occurred while retrieving the Install Referrer"
            r0.a(r5, r2)
        L47:
            Re.R0 r5 = r1.f17206a
            Re.O0 r5 = r5.f17601k
            Re.R0.h(r5)
            r5.g()
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "Unexpected call on client side"
            r5.<init>(r0)
            throw r5
        L59:
            java.lang.Object r0 = r5.f18238b
            Re.w1 r0 = (Re.InterfaceC1997w1) r0
            r0.f()
            boolean r0 = Re.C1906e.g()
            if (r0 == 0) goto L72
            java.lang.Object r0 = r5.f18238b
            Re.w1 r0 = (Re.InterfaceC1997w1) r0
            Re.O0 r0 = r0.k()
            r0.r(r5)
            goto L90
        L72:
            java.lang.Object r0 = r5.f18239c
            Re.v r0 = (Re.AbstractC1990v) r0
            long r0 = r0.f18155c
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L80
            r0 = 1
            goto L81
        L80:
            r0 = 0
        L81:
            java.lang.Object r1 = r5.f18239c
            Re.v r1 = (Re.AbstractC1990v) r1
            r1.f18155c = r2
            if (r0 == 0) goto L90
            java.lang.Object r5 = r5.f18239c
            Re.v r5 = (Re.AbstractC1990v) r5
            r5.c()
        L90:
            return
    }
}
