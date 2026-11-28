package com.google.android.gms.internal.cast;

import android.os.Looper;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S implements E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U f52983a;

    public S(U u9) {
        Objects.requireNonNull(u9);
        this.f52983a = u9;
    }

    @Override // com.google.android.gms.internal.cast.E
    public final void a() {
        this.f52983a.b();
    }

    @Override // com.google.android.gms.internal.cast.E
    public final void b() {
        U u9 = this.f52983a;
        u9.getClass();
        U.f53000f.a("Stopping RouteDiscovery.", new Object[0]);
        u9.f53003c.clear();
        if (Looper.myLooper() != Looper.getMainLooper()) {
            new HandlerC4496s0(Looper.getMainLooper()).post(new Re.G2(u9, 1));
            return;
        }
        C4353a0 c4353a0 = u9.f53005e;
        if (c4353a0.f53057b == null) {
            c4353a0.f53057b = N4.m.d(c4353a0.f53056a);
        }
        N4.m mVar = c4353a0.f53057b;
        if (mVar != null) {
            mVar.j(u9);
        }
    }
}
