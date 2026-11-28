package p217K4;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Iterator;
import p047C3.C0550x;
import p217K4.AbstractServiceC3214g.c;

/* JADX INFO: renamed from: K4.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC3226s implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractServiceC3214g.j f10754a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f10755b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f10756c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f10757d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractServiceC3214g.i f10758e;

    public RunnableC3226s(AbstractServiceC3214g.i iVar, AbstractServiceC3214g.j jVar, int i10, String str, int i11, Bundle bundle) {
        this.f10758e = iVar;
        this.f10754a = jVar;
        this.f10755b = i10;
        this.f10756c = str;
        this.f10757d = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractServiceC3214g.c cVar;
        AbstractServiceC3214g.j jVar = this.f10754a;
        IBinder binder = jVar.f10725a.getBinder();
        AbstractServiceC3214g.i iVar = this.f10758e;
        AbstractServiceC3214g.this.f10691e.remove(binder);
        AbstractServiceC3214g abstractServiceC3214g = AbstractServiceC3214g.this;
        Iterator<AbstractServiceC3214g.c> it = abstractServiceC3214g.f10690d.iterator();
        while (true) {
            cVar = null;
            if (!it.hasNext()) {
                break;
            }
            AbstractServiceC3214g.c next = it.next();
            if (next.f10704c == this.f10755b) {
                if (TextUtils.isEmpty(this.f10756c) || this.f10757d <= 0) {
                    cVar = AbstractServiceC3214g.this.new c(next.f10702a, next.f10703b, next.f10704c, jVar);
                }
                it.remove();
                break;
            }
        }
        if (cVar == null) {
            cVar = AbstractServiceC3214g.this.new c(this.f10756c, this.f10757d, this.f10755b, jVar);
        }
        abstractServiceC3214g.f10691e.put(binder, cVar);
        try {
            binder.linkToDeath(cVar, 0);
        } catch (RemoteException unused) {
            C0550x.m1062g("IBinder is already dead.");
        }
    }
}
