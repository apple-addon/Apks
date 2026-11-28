package p012aa;

import Nj.C1699g;
import Nj.H;
import Nj.Y;
import Xj.b;
import Xj.c;
import Y9.f;
import Y9.q;
import android.media.AudioManager;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import kotlin.jvm.internal.l;
import p042bi.v;
import p320pa.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements Z9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f28926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f28927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f28928c;

    public a(f wranglerPlayerController, e remoteClient, ArrayList listeners) {
        l.g(wranglerPlayerController, "wranglerPlayerController");
        l.g(remoteClient, "remoteClient");
        l.g(listeners, "listeners");
        this.f28926a = wranglerPlayerController;
        this.f28927b = remoteClient;
        this.f28928c = v.O0(listeners);
    }

    @Override // Z9.a
    public final void a(Z9.a.InterfaceC0318a interfaceC0318a) {
        synchronized (this.f28928c) {
            this.f28928c.add(interfaceC0318a);
        }
    }

    @Override // Z9.a
    public final void b() {
        e eVar = this.f28927b;
        eVar.f68229e.c();
        if (eVar.f68231g != -1) {
            Object systemService = eVar.f68225a.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            l.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            ((AudioManager) systemService).setStreamVolume(3, eVar.f68231g, 0);
            eVar.f68231g = -1;
        }
    }

    @Override // Z9.a
    public final String c() {
        p320pa.a aVar = this.f28927b.f68229e.f75514j;
        if (aVar != null) {
            return aVar.f68202h;
        }
        return null;
    }

    @Override // Z9.a
    public final p458wc.a[] d() {
        p458wc.a[] aVarArr = this.f28927b.f68229e.f75511g;
        ArrayList arrayList = new ArrayList();
        for (p458wc.a aVar : aVarArr) {
            if (!aVar.f82304g) {
                arrayList.add(aVar);
            }
        }
        return (p458wc.a[]) arrayList.toArray(new p458wc.a[0]);
    }

    @Override // Z9.a
    public final String e() {
        String str;
        p320pa.a aVar = this.f28927b.f68229e.f75514j;
        return (aVar == null || (str = aVar.f68203i) == null) ? "" : str;
    }

    @Override // Z9.a
    public final void f(Z9.a.InterfaceC0318a listener) {
        l.g(listener, "listener");
        synchronized (this.f28928c) {
            this.f28928c.remove(listener);
        }
    }

    @Override // Z9.a
    public final boolean k() {
        return this.f28927b.f68229e.f75508d == sa.f.a.Connected;
    }

    @Override // Z9.a
    public final void setVolume(float f10) {
        if (f10 >= -0.1f) {
            f fVar = this.f28926a;
            fVar.getClass();
            c cVar = Y.f13596a;
            C1699g.c(H.a(b.f26480b), null, null, new q(fVar, f10, null), 3);
        }
    }
}
