package p060ce;

import android.os.RemoteException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import p038be.C3115d;
import p038be.C3116e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W extends C3116e.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3205e f37217a;

    public /* synthetic */ W(C3205e c3205e) {
        Objects.requireNonNull(c3205e);
        this.f37217a = c3205e;
    }

    @Override // p038be.C3116e.c
    public final void onActiveInputStateChanged(int i10) {
        Iterator it = new HashSet(this.f37217a.f37259d).iterator();
        while (it.hasNext()) {
            ((C3116e.c) it.next()).onActiveInputStateChanged(i10);
        }
    }

    @Override // p038be.C3116e.c
    public final void onApplicationDisconnected(int i10) {
        C3205e c3205e = this.f37217a;
        c3205e.p(i10);
        D d10 = c3205e.f37270a;
        if (d10 != null) {
            try {
                d10.i3(i10);
            } catch (RemoteException unused) {
                AbstractC3209i.f37269b.b("Unable to call %s on %s.", "notifySessionEnded", D.class.getSimpleName());
            }
        }
        Iterator it = new HashSet(c3205e.f37259d).iterator();
        while (it.hasNext()) {
            ((C3116e.c) it.next()).onApplicationDisconnected(i10);
        }
    }

    @Override // p038be.C3116e.c
    public final void onApplicationMetadataChanged(C3115d c3115d) {
        Iterator it = new HashSet(this.f37217a.f37259d).iterator();
        while (it.hasNext()) {
            ((C3116e.c) it.next()).onApplicationMetadataChanged(c3115d);
        }
    }

    @Override // p038be.C3116e.c
    public final void onApplicationStatusChanged() {
        Iterator it = new HashSet(this.f37217a.f37259d).iterator();
        while (it.hasNext()) {
            ((C3116e.c) it.next()).onApplicationStatusChanged();
        }
    }

    @Override // p038be.C3116e.c
    public final void onStandbyStateChanged(int i10) {
        Iterator it = new HashSet(this.f37217a.f37259d).iterator();
        while (it.hasNext()) {
            ((C3116e.c) it.next()).onStandbyStateChanged(i10);
        }
    }

    @Override // p038be.C3116e.c
    public final void onVolumeChanged() {
        Iterator it = new HashSet(this.f37217a.f37259d).iterator();
        while (it.hasNext()) {
            ((C3116e.c) it.next()).onVolumeChanged();
        }
    }
}
