package p217K4;

import android.os.Bundle;
import android.os.IBinder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p047C3.C0532k;
import p106Ei.C1151k0;
import p922w2.C24287b;

/* JADX INFO: renamed from: K4.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC3223p implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractServiceC3214g.j f10741a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f10742b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ IBinder f10743c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Bundle f10744d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractServiceC3214g.i f10745e;

    public RunnableC3223p(AbstractServiceC3214g.i iVar, AbstractServiceC3214g.j jVar, String str, IBinder iBinder, Bundle bundle) {
        this.f10745e = iVar;
        this.f10741a = jVar;
        this.f10742b = str;
        this.f10743c = iBinder;
        this.f10744d = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IBinder binder = this.f10741a.f10725a.getBinder();
        AbstractServiceC3214g.i iVar = this.f10745e;
        AbstractServiceC3214g.c cVar = AbstractServiceC3214g.this.f10691e.get(binder);
        String str = this.f10742b;
        if (cVar == null) {
            C0532k.m1029g("addSubscription for callback that isn't registered id=", str);
            return;
        }
        AbstractServiceC3214g abstractServiceC3214g = AbstractServiceC3214g.this;
        abstractServiceC3214g.getClass();
        HashMap<String, List<C24287b<IBinder, Bundle>>> map = cVar.f10707f;
        List<C24287b<IBinder, Bundle>> arrayList = map.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        Iterator<C24287b<IBinder, Bundle>> it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            IBinder iBinder = this.f10743c;
            Bundle bundle = this.f10744d;
            if (!zHasNext) {
                arrayList.add(new C24287b<>(iBinder, bundle));
                map.put(str, arrayList);
                abstractServiceC3214g.m5070j(str, cVar, bundle, null);
                abstractServiceC3214g.f10692f = cVar;
                abstractServiceC3214g.mo4247h(str, bundle);
                abstractServiceC3214g.f10692f = null;
                return;
            }
            C24287b<IBinder, Bundle> next = it.next();
            if (iBinder == next.f82021a && C1151k0.m1882e(bundle, next.f82022b)) {
                return;
            }
        }
    }
}
