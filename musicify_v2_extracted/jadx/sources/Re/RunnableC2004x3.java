package Re;

import android.content.ComponentCallbacks2;
import android.content.Intent;

/* JADX INFO: renamed from: Re.x3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC2004x3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ C1994v3 f18213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ int f18214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ C1947m0 f18215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Intent f18216d;

    @Override // java.lang.Runnable
    public final void run() {
        C1994v3 c1994v3 = this.f18213a;
        ComponentCallbacks2 componentCallbacks2 = c1994v3.f18167a;
        int i10 = this.f18214b;
        if (((InterfaceC2009y3) componentCallbacks2).l(i10)) {
            this.f18215c.f17987H.a(Integer.valueOf(i10), "Local AppMeasurementService processed last upload request. StartId");
            c1994v3.a().f17987H.b("Completed wakeful intent.");
            ((InterfaceC2009y3) componentCallbacks2).m(this.f18216d);
        }
    }
}
