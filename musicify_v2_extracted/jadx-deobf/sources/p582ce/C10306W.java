package p582ce;

import android.os.RemoteException;
import be.C9984d;
import be.C9986e;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: renamed from: ce.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10306W extends C9986e.c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C10312e f37796a;

    public /* synthetic */ C10306W(C10312e c10312e) {
        Objects.requireNonNull(c10312e);
        this.f37796a = c10312e;
    }

    @Override // be.C9986e.c
    public final void onActiveInputStateChanged(int i10) {
        Iterator it = new HashSet(this.f37796a.f37840d).iterator();
        while (it.hasNext()) {
            ((C9986e.c) it.next()).onActiveInputStateChanged(i10);
        }
    }

    @Override // be.C9986e.c
    public final void onApplicationDisconnected(int i10) {
        C10312e c10312e = this.f37796a;
        c10312e.m14798p(i10);
        InterfaceC10288D interfaceC10288D = c10312e.f37852a;
        if (interfaceC10288D != null) {
            try {
                interfaceC10288D.mo14767i3(i10);
            } catch (RemoteException unused) {
                AbstractC10316i.f37851b.m24857b("Unable to call %s on %s.", "notifySessionEnded", InterfaceC10288D.class.getSimpleName());
            }
        }
        Iterator it = new HashSet(c10312e.f37840d).iterator();
        while (it.hasNext()) {
            ((C9986e.c) it.next()).onApplicationDisconnected(i10);
        }
    }

    @Override // be.C9986e.c
    public final void onApplicationMetadataChanged(C9984d c9984d) {
        Iterator it = new HashSet(this.f37796a.f37840d).iterator();
        while (it.hasNext()) {
            ((C9986e.c) it.next()).onApplicationMetadataChanged(c9984d);
        }
    }

    @Override // be.C9986e.c
    public final void onApplicationStatusChanged() {
        Iterator it = new HashSet(this.f37796a.f37840d).iterator();
        while (it.hasNext()) {
            ((C9986e.c) it.next()).onApplicationStatusChanged();
        }
    }

    @Override // be.C9986e.c
    public final void onStandbyStateChanged(int i10) {
        Iterator it = new HashSet(this.f37796a.f37840d).iterator();
        while (it.hasNext()) {
            ((C9986e.c) it.next()).onStandbyStateChanged(i10);
        }
    }

    @Override // be.C9986e.c
    public final void onVolumeChanged() {
        Iterator it = new HashSet(this.f37796a.f37840d).iterator();
        while (it.hasNext()) {
            ((C9986e.c) it.next()).onVolumeChanged();
        }
    }
}
