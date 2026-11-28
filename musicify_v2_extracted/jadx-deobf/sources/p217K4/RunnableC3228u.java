package p217K4;

import android.os.Bundle;
import android.os.IBinder;
import p000A.C0001b;
import p047C3.C0532k;
import p590d.C18028b;

/* JADX INFO: renamed from: K4.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC3228u implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractServiceC3214g.j f10761a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f10762b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Bundle f10763c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C18028b f10764d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractServiceC3214g.i f10765e;

    public RunnableC3228u(AbstractServiceC3214g.i iVar, AbstractServiceC3214g.j jVar, String str, Bundle bundle, C18028b c18028b) {
        this.f10765e = iVar;
        this.f10761a = jVar;
        this.f10762b = str;
        this.f10763c = bundle;
        this.f10764d = c18028b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IBinder binder = this.f10761a.f10725a.getBinder();
        AbstractServiceC3214g.i iVar = this.f10765e;
        AbstractServiceC3214g.c cVar = AbstractServiceC3214g.this.f10691e.get(binder);
        String str = this.f10762b;
        if (cVar == null) {
            C0532k.m1029g("search for callback that isn't registered query=", str);
            return;
        }
        AbstractServiceC3214g abstractServiceC3214g = AbstractServiceC3214g.this;
        abstractServiceC3214g.getClass();
        C3216i c3216i = new C3216i(str, this.f10764d);
        abstractServiceC3214g.f10692f = cVar;
        abstractServiceC3214g.mo4246g(str, this.f10763c, c3216i);
        abstractServiceC3214g.f10692f = null;
        if (!c3216i.m5073b()) {
            throw new IllegalStateException(C0001b.m5e("onSearch must call detach() or sendResult() before returning for query=", str));
        }
    }
}
