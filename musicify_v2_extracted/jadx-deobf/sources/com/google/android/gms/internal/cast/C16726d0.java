package com.google.android.gms.internal.cast;

import android.annotation.TargetApi;
import android.os.Looper;
import be.C10007q;
import de.C18127h;
import ge.C18732b;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import ne.C20856m;
import p304Oa.RunnableC4433j;
import p399T1.C6265c;
import p582ce.AbstractC10320m;
import p582ce.C10310c;
import p582ce.C10312e;
import p582ce.C10317j;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@TargetApi(30)
public final class C16726d0 {

    /* JADX INFO: renamed from: j */
    public static final C18732b f54539j = new C18732b("SessionTransController", null);

    /* JADX INFO: renamed from: a */
    public final C10310c f54540a;

    /* JADX INFO: renamed from: f */
    public boolean f54545f;

    /* JADX INFO: renamed from: g */
    public C10317j f54546g;

    /* JADX INFO: renamed from: h */
    public C6265c.a f54547h;

    /* JADX INFO: renamed from: i */
    public C10007q f54548i;

    /* JADX INFO: renamed from: b */
    public final Set f54541b = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: e */
    public int f54544e = 0;

    /* JADX INFO: renamed from: c */
    public final HandlerC16861s0 f54542c = new HandlerC16861s0(Looper.getMainLooper());

    /* JADX INFO: renamed from: d */
    public final RunnableC4433j f54543d = new RunnableC4433j(this, 1);

    public C16726d0(C10310c c10310c) {
        this.f54540a = c10310c;
    }

    /* JADX INFO: renamed from: a */
    public final void m20515a(AbstractC10320m abstractC10320m) {
        f54539j.m24856a("register callback = %s", abstractC10320m);
        C20856m.m27423d("Must be called from the main thread.");
        C20856m.m27427h(abstractC10320m);
        this.f54541b.add(abstractC10320m);
    }

    /* JADX INFO: renamed from: b */
    public final void m20516b() {
        HandlerC16861s0 handlerC16861s0 = this.f54542c;
        C20856m.m27427h(handlerC16861s0);
        RunnableC4433j runnableC4433j = this.f54543d;
        C20856m.m27427h(runnableC4433j);
        handlerC16861s0.removeCallbacks(runnableC4433j);
        this.f54544e = 0;
        this.f54548i = null;
    }

    /* JADX INFO: renamed from: c */
    public final void m20517c(int i10) {
        C6265c.a aVar = this.f54547h;
        if (aVar != null) {
            aVar.m8606b();
        }
        f54539j.m24856a("notify failed transfer with type = %d, reason = %d", Integer.valueOf(this.f54544e), Integer.valueOf(i10));
        Iterator it = new HashSet(this.f54541b).iterator();
        while (it.hasNext()) {
            ((AbstractC10320m) it.next()).onTransferFailed(this.f54544e, i10);
        }
        m20516b();
    }

    /* JADX INFO: renamed from: d */
    public final C18127h m20518d() {
        C10317j c10317j = this.f54546g;
        C18732b c18732b = f54539j;
        if (c10317j == null) {
            c18732b.m24856a("skip transferring as SessionManager is null", new Object[0]);
            return null;
        }
        C10312e c10312eM14804c = c10317j.m14804c();
        if (c10312eM14804c != null) {
            return c10312eM14804c.m14793k();
        }
        c18732b.m24856a("skip transferring as CastSession is null", new Object[0]);
        return null;
    }
}
