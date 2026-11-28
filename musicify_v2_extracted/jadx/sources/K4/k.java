package K4;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ A.h f10608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g.d f10609b;

    public k(g.d dVar, A.h hVar) {
        this.f10609b = dVar;
        this.f10608a = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g.d dVar = this.f10609b;
        ArrayList arrayList = dVar.f10588a;
        boolean zIsEmpty = arrayList.isEmpty();
        A.h hVar = this.f10608a;
        if (!zIsEmpty) {
            InterfaceC1622b interfaceC1622bA = hVar.a();
            if (interfaceC1622bA != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((Bundle) it.next()).putBinder("extra_session_binder", interfaceC1622bA.asBinder());
                }
            }
            arrayList.clear();
        }
        g.d.a aVar = dVar.f10589b;
        aVar.getClass();
        aVar.setSessionToken(hVar.f10495b);
    }
}
