package p217K4;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: K4.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC3218k implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3202A.h f10730a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractServiceC3214g.d f10731b;

    public RunnableC3218k(AbstractServiceC3214g.d dVar, C3202A.h hVar) {
        this.f10731b = dVar;
        this.f10730a = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractServiceC3214g.d dVar = this.f10731b;
        ArrayList arrayList = dVar.f10710a;
        boolean zIsEmpty = arrayList.isEmpty();
        C3202A.h hVar = this.f10730a;
        if (!zIsEmpty) {
            InterfaceC3209b interfaceC3209bM5050a = hVar.m5050a();
            if (interfaceC3209bM5050a != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((Bundle) it.next()).putBinder("extra_session_binder", interfaceC3209bM5050a.asBinder());
                }
            }
            arrayList.clear();
        }
        AbstractServiceC3214g.d.a aVar = dVar.f10711b;
        aVar.getClass();
        aVar.setSessionToken(hVar.f10616b);
    }
}
