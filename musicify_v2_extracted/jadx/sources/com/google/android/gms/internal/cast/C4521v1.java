package com.google.android.gms.internal.cast;

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p060ce.C3210j;
import p146ge.C4993b;
import p245le.AbstractC5411p;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.v1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4521v1 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C4993b f53334j = new C4993b("ClientCastAnalytics", null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static boolean f53335k = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3210j f53336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4377d0 f53337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F f53338c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Long f53340e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Ed.h f53342g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C4417i0 f53343h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f53344i = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f53339d = UUID.randomUUID().toString();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ExecutorService f53341f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public C4521v1(Context context, p146ge.B b10, C3210j c3210j, C4377d0 c4377d0, F f10) {
        this.f53336a = c3210j;
        this.f53337b = c4377d0;
        this.f53338c = f10;
    }

    public final void a(final C4436k3 c4436k3, final int i10) {
        this.f53341f.execute(new Runnable() { // from class: com.google.android.gms.internal.cast.I0
            @Override // java.lang.Runnable
            public final void run() {
                Ve.F f10;
                final C4521v1 c4521v1 = this.f52923a;
                final C4436k3 c4436k4 = c4436k3;
                final int i11 = i10;
                C4417i0 c4417i0 = c4521v1.f53343h;
                if (c4417i0 == null) {
                    return;
                }
                synchronized (c4417i0) {
                    final Ve.l lVar = new Ve.l();
                    C0 c10 = c4417i0.f53158a;
                    c10.getClass();
                    AbstractC5411p.a aVarA = AbstractC5411p.a();
                    aVarA.f64446a = new B0(c10);
                    aVarA.f64449d = 4501;
                    Ve.F fD = c10.d(0, aVarA.a());
                    Di.s sVar = new Di.s(lVar, 5);
                    fD.getClass();
                    fD.g(Ve.m.f24188a, sVar);
                    fD.d(new L3.p(lVar));
                    c4417i0.f53160c.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.cast.h0
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            C4417i0.f53157d.a("get checkbox consent timed out", new Object[0]);
                            lVar.d(Boolean.FALSE);
                        }
                    }, c4417i0.f53159b * 1000);
                    f10 = lVar.f24187a;
                }
                f10.f(new Ve.g() { // from class: com.google.android.gms.internal.cast.V0
                    @Override // Ve.g
                    public final void onSuccess(Object obj) {
                        C4521v1 c4521v2 = c4521v1;
                        c4521v2.getClass();
                        if (((Boolean) obj).booleanValue()) {
                            C4428j3 c4428j3R = C4436k3.r(c4436k4);
                            c4428j3R.e();
                            C4436k3 c4436k5 = (C4436k3) c4428j3R.f52922b;
                            String str = c4521v2.f53339d;
                            c4436k5.u(str);
                            c4428j3R.e();
                            ((C4436k3) c4428j3R.f52922b).v(str);
                            Long l = c4521v2.f53340e;
                            if (l != null) {
                                int iLongValue = (int) l.longValue();
                                c4428j3R.e();
                                ((C4436k3) c4428j3R.f52922b).w(iLongValue);
                            }
                            C4436k3 c4436k6 = (C4436k3) c4428j3R.g();
                            int i12 = c4521v2.f53344i;
                            int i13 = i12 - 1;
                            if (i12 == 0) {
                                throw null;
                            }
                            int i14 = i11 - 1;
                            Ed.a aVar = (i13 == 0 || i13 != 1) ? new Ed.a(Integer.valueOf(i14), c4436k6, Ed.e.VERY_LOW, null) : new Ed.a(Integer.valueOf(i14), c4436k6, Ed.e.DEFAULT, null);
                            C4521v1.f53334j.a("analytics event: %s", aVar);
                            Ed.h hVar = c4521v2.f53342g;
                            if (hVar != null) {
                                ((Hd.x) hVar).a(aVar, new Hd.w(0));
                            }
                        }
                    }
                });
            }
        });
    }
}
