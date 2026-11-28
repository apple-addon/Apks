package p371Re;

import android.content.ComponentCallbacks2;
import android.content.Intent;

/* JADX INFO: renamed from: Re.x3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC5384x3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ C5372v3 f18449a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ int f18450b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ C5315m0 f18451c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Intent f18452d;

    @Override // java.lang.Runnable
    public final void run() {
        C5372v3 c5372v3 = this.f18449a;
        ComponentCallbacks2 componentCallbacks2 = c5372v3.f18402a;
        int i10 = this.f18450b;
        if (((InterfaceC5389y3) componentCallbacks2).mo8015l(i10)) {
            this.f18451c.f18220H.m7867a(Integer.valueOf(i10), "Local AppMeasurementService processed last upload request. StartId");
            c5372v3.m7971a().f18220H.m7868b("Completed wakeful intent.");
            ((InterfaceC5389y3) componentCallbacks2).mo8016m(this.f18452d);
        }
    }
}
