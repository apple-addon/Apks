package p217K4;

import android.os.Bundle;
import android.os.IBinder;
import p047C3.C0550x;
import p590d.C18028b;

/* JADX INFO: renamed from: K4.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC3229v implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractServiceC3214g.j f10766a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f10767b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Bundle f10768c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C18028b f10769d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractServiceC3214g.i f10770e;

    public RunnableC3229v(AbstractServiceC3214g.i iVar, AbstractServiceC3214g.j jVar, String str, Bundle bundle, C18028b c18028b) {
        this.f10770e = iVar;
        this.f10766a = jVar;
        this.f10767b = str;
        this.f10768c = bundle;
        this.f10769d = c18028b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IBinder binder = this.f10766a.f10725a.getBinder();
        AbstractServiceC3214g.i iVar = this.f10770e;
        AbstractServiceC3214g.c cVar = AbstractServiceC3214g.this.f10691e.get(binder);
        Bundle bundle = this.f10768c;
        String str = this.f10767b;
        if (cVar == null) {
            C0550x.m1062g("sendCustomAction for callback that isn't registered action=" + str + ", extras=" + bundle);
            return;
        }
        AbstractServiceC3214g abstractServiceC3214g = AbstractServiceC3214g.this;
        abstractServiceC3214g.getClass();
        C3217j c3217j = new C3217j(str, this.f10769d);
        abstractServiceC3214g.f10692f = cVar;
        abstractServiceC3214g.mo4241b(str, bundle == null ? Bundle.EMPTY : bundle, c3217j);
        abstractServiceC3214g.f10692f = null;
        if (c3217j.m5073b()) {
            return;
        }
        throw new IllegalStateException("onCustomAction must call detach() or sendResult() or sendError() before returning for action=" + str + " extras=" + bundle);
    }
}
