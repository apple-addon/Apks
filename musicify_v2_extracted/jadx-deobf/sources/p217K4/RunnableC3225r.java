package p217K4;

import android.os.IBinder;
import p000A.C0001b;
import p047C3.C0532k;
import p590d.C18028b;

/* JADX INFO: renamed from: K4.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC3225r implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractServiceC3214g.j f10750a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f10751b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C18028b f10752c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractServiceC3214g.i f10753d;

    public RunnableC3225r(AbstractServiceC3214g.i iVar, AbstractServiceC3214g.j jVar, String str, C18028b c18028b) {
        this.f10753d = iVar;
        this.f10750a = jVar;
        this.f10751b = str;
        this.f10752c = c18028b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IBinder binder = this.f10750a.f10725a.getBinder();
        AbstractServiceC3214g.i iVar = this.f10753d;
        AbstractServiceC3214g.c cVar = AbstractServiceC3214g.this.f10691e.get(binder);
        String str = this.f10751b;
        if (cVar == null) {
            C0532k.m1029g("getMediaItem for callback that isn't registered id=", str);
            return;
        }
        AbstractServiceC3214g abstractServiceC3214g = AbstractServiceC3214g.this;
        abstractServiceC3214g.getClass();
        C3215h c3215h = new C3215h(str, this.f10752c);
        abstractServiceC3214g.f10692f = cVar;
        abstractServiceC3214g.mo4245f(str, c3215h);
        abstractServiceC3214g.f10692f = null;
        if (!c3215h.m5073b()) {
            throw new IllegalStateException(C0001b.m5e("onLoadItem must call detach() or sendResult() before returning for id=", str));
        }
    }
}
