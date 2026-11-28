package com.google.android.gms.internal.cast;

import android.content.Context;
import ge.C18721B;
import ge.C18732b;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p084Di.C0896s;
import p101Ed.C1059a;
import p101Ed.EnumC1063e;
import p101Ed.InterfaceC1066h;
import p163Hd.C1960w;
import p163Hd.C1961x;
import p237L3.C3457p;
import p452Ve.C7190F;
import p452Ve.C7202l;
import p452Ve.C7203m;
import p452Ve.InterfaceC7197g;
import p582ce.C10317j;
import p750le.AbstractC20376p;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.v1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16889v1 {

    /* JADX INFO: renamed from: j */
    public static final C18732b f54775j = new C18732b("ClientCastAnalytics", null);

    /* JADX INFO: renamed from: k */
    public static boolean f54776k = true;

    /* JADX INFO: renamed from: a */
    public final C10317j f54777a;

    /* JADX INFO: renamed from: b */
    public final C16726d0 f54778b;

    /* JADX INFO: renamed from: c */
    public final BinderC16531F f54779c;

    /* JADX INFO: renamed from: e */
    public Long f54781e;

    /* JADX INFO: renamed from: g */
    public InterfaceC1066h f54783g;

    /* JADX INFO: renamed from: h */
    public C16771i0 f54784h;

    /* JADX INFO: renamed from: i */
    public int f54785i = 1;

    /* JADX INFO: renamed from: d */
    public final String f54780d = UUID.randomUUID().toString();

    /* JADX INFO: renamed from: f */
    public final ExecutorService f54782f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public C16889v1(Context context, C18721B c18721b, C10317j c10317j, C16726d0 c16726d0, BinderC16531F binderC16531F) {
        this.f54777a = c10317j;
        this.f54778b = c16726d0;
        this.f54779c = binderC16531F;
    }

    /* JADX INFO: renamed from: a */
    public final void m20706a(final C16792k3 c16792k3, final int i10) {
        this.f54782f.execute(new Runnable() { // from class: com.google.android.gms.internal.cast.I0
            @Override // java.lang.Runnable
            public final void run() {
                C7190F c7190f;
                final C16889v1 c16889v1 = this.f54359a;
                final C16792k3 c16792k4 = c16792k3;
                final int i11 = i10;
                C16771i0 c16771i0 = c16889v1.f54784h;
                if (c16771i0 == null) {
                    return;
                }
                synchronized (c16771i0) {
                    final C7202l c7202l = new C7202l();
                    C16508C0 c16508c0 = c16771i0.f54597a;
                    c16508c0.getClass();
                    AbstractC20376p.a aVarM26842a = AbstractC20376p.m26842a();
                    aVarM26842a.f66090a = new C16500B0(c16508c0);
                    aVarM26842a.f66093d = 4501;
                    C7190F c7190fM26404d = c16508c0.m26404d(0, aVarM26842a.m26843a());
                    C0896s c0896s = new C0896s(c7202l, 5);
                    c7190fM26404d.getClass();
                    c7190fM26404d.mo9667g(C7203m.f24507a, c0896s);
                    c7190fM26404d.mo9664d(new C3457p(c7202l));
                    c16771i0.f54599c.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.cast.h0
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            C16771i0.f54596d.m24856a("get checkbox consent timed out", new Object[0]);
                            c7202l.m9688d(Boolean.FALSE);
                        }
                    }, c16771i0.f54598b * 1000);
                    c7190f = c7202l.f24506a;
                }
                c7190f.mo9666f(new InterfaceC7197g() { // from class: com.google.android.gms.internal.cast.V0
                    @Override // p452Ve.InterfaceC7197g
                    public final void onSuccess(Object obj) {
                        C16889v1 c16889v2 = c16889v1;
                        c16889v2.getClass();
                        if (((Boolean) obj).booleanValue()) {
                            C16783j3 c16783j3M20578r = C16792k3.m20578r(c16792k4);
                            c16783j3M20578r.m20396e();
                            C16792k3 c16792k5 = (C16792k3) c16783j3M20578r.f54358b;
                            String str = c16889v2.f54780d;
                            c16792k5.m20586u(str);
                            c16783j3M20578r.m20396e();
                            ((C16792k3) c16783j3M20578r.f54358b).m20587v(str);
                            Long l = c16889v2.f54781e;
                            if (l != null) {
                                int iLongValue = (int) l.longValue();
                                c16783j3M20578r.m20396e();
                                ((C16792k3) c16783j3M20578r.f54358b).m20588w(iLongValue);
                            }
                            C16792k3 c16792k6 = (C16792k3) c16783j3M20578r.m20398g();
                            int i12 = c16889v2.f54785i;
                            int i13 = i12 - 1;
                            if (i12 == 0) {
                                throw null;
                            }
                            int i14 = i11 - 1;
                            C1059a c1059a = (i13 == 0 || i13 != 1) ? new C1059a(Integer.valueOf(i14), c16792k6, EnumC1063e.VERY_LOW, null) : new C1059a(Integer.valueOf(i14), c16792k6, EnumC1063e.DEFAULT, null);
                            C16889v1.f54775j.m24856a("analytics event: %s", c1059a);
                            InterfaceC1066h interfaceC1066h = c16889v2.f54783g;
                            if (interfaceC1066h != null) {
                                ((C1961x) interfaceC1066h).m3268a(c1059a, new C1960w(0));
                            }
                        }
                    }
                });
            }
        });
    }
}
