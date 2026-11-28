package com.google.android.gms.internal.cast;

import android.os.Looper;
import java.util.Objects;
import p278N4.C3832m;
import p371Re.RunnableC5146G2;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16634S implements InterfaceC16523E {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16650U f54419a;

    public C16634S(C16650U c16650u) {
        Objects.requireNonNull(c16650u);
        this.f54419a = c16650u;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16523E
    /* JADX INFO: renamed from: a */
    public final void mo20380a() {
        this.f54419a.m20459b();
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16523E
    /* JADX INFO: renamed from: b */
    public final void mo20381b() {
        C16650U c16650u = this.f54419a;
        c16650u.getClass();
        C16650U.f54436f.m24856a("Stopping RouteDiscovery.", new Object[0]);
        c16650u.f54439c.clear();
        if (Looper.myLooper() != Looper.getMainLooper()) {
            new HandlerC16861s0(Looper.getMainLooper()).post(new RunnableC5146G2(c16650u, 1));
            return;
        }
        C16699a0 c16699a0 = c16650u.f54441e;
        if (c16699a0.f54494b == null) {
            c16699a0.f54494b = C3832m.m5880d(c16699a0.f54493a);
        }
        C3832m c3832m = c16699a0.f54494b;
        if (c3832m != null) {
            c3832m.m5890j(c16650u);
        }
    }
}
