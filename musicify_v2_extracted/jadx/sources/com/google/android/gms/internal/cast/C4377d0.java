package com.google.android.gms.internal.cast;

import android.annotation.TargetApi;
import android.os.Looper;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p038be.C3128q;
import p060ce.AbstractC3213m;
import p060ce.C3203c;
import p060ce.C3205e;
import p060ce.C3210j;
import p082de.C4929h;
import p146ge.C4993b;
import p283ne.C5538m;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@TargetApi(30)
public final class C4377d0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C4993b f53100j = new C4993b("SessionTransController", null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3203c f53101a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f53106f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C3210j f53107g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public T1.c.a f53108h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C3128q f53109i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f53102b = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f53105e = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HandlerC4496s0 f53103c = new HandlerC4496s0(Looper.getMainLooper());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Oa.j f53104d = new Oa.j(this, 1);

    public C4377d0(C3203c c3203c) {
        this.f53101a = c3203c;
    }

    public final void a(AbstractC3213m abstractC3213m) {
        f53100j.a("register callback = %s", abstractC3213m);
        C5538m.d("Must be called from the main thread.");
        C5538m.h(abstractC3213m);
        this.f53102b.add(abstractC3213m);
    }

    public final void b() {
        HandlerC4496s0 handlerC4496s0 = this.f53103c;
        C5538m.h(handlerC4496s0);
        Oa.j jVar = this.f53104d;
        C5538m.h(jVar);
        handlerC4496s0.removeCallbacks(jVar);
        this.f53105e = 0;
        this.f53109i = null;
    }

    public final void c(int i10) {
        T1.c.a aVar = this.f53108h;
        if (aVar != null) {
            aVar.b();
        }
        f53100j.a("notify failed transfer with type = %d, reason = %d", Integer.valueOf(this.f53105e), Integer.valueOf(i10));
        Iterator it = new HashSet(this.f53102b).iterator();
        while (it.hasNext()) {
            ((AbstractC3213m) it.next()).onTransferFailed(this.f53105e, i10);
        }
        b();
    }

    public final C4929h d() {
        C3210j c3210j = this.f53107g;
        C4993b c4993b = f53100j;
        if (c3210j == null) {
            c4993b.a("skip transferring as SessionManager is null", new Object[0]);
            return null;
        }
        C3205e c3205eC = c3210j.c();
        if (c3205eC != null) {
            return c3205eC.k();
        }
        c4993b.a("skip transferring as CastSession is null", new Object[0]);
        return null;
    }
}
