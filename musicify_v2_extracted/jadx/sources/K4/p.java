package K4;

import C3.C0993k;
import Ei.k0;
import android.os.Bundle;
import android.os.IBinder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g.j f10619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f10620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ IBinder f10621c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f10622d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g.i f10623e;

    public p(g.i iVar, g.j jVar, String str, IBinder iBinder, Bundle bundle) {
        this.f10623e = iVar;
        this.f10619a = jVar;
        this.f10620b = str;
        this.f10621c = iBinder;
        this.f10622d = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IBinder binder = this.f10619a.f10603a.getBinder();
        g.i iVar = this.f10623e;
        g.c cVar = g.this.f10569e.get(binder);
        String str = this.f10620b;
        if (cVar == null) {
            C0993k.g("addSubscription for callback that isn't registered id=", str);
            return;
        }
        g gVar = g.this;
        gVar.getClass();
        HashMap<String, List<p448w2.b<IBinder, Bundle>>> map = cVar.f10585f;
        List<p448w2.b<IBinder, Bundle>> arrayList = map.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        Iterator<p448w2.b<IBinder, Bundle>> it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            IBinder iBinder = this.f10621c;
            Bundle bundle = this.f10622d;
            if (!zHasNext) {
                arrayList.add(new p448w2.b<>(iBinder, bundle));
                map.put(str, arrayList);
                gVar.j(str, cVar, bundle, null);
                gVar.f10570f = cVar;
                gVar.h(str, bundle);
                gVar.f10570f = null;
                return;
            }
            p448w2.b<IBinder, Bundle> next = it.next();
            if (iBinder == next.f80194a && k0.e(bundle, next.f80195b)) {
                return;
            }
        }
    }
}
