package p196J4;

import p047C3.C0519d0;
import p047C3.C0550x;
import p533Zf.InterfaceC8292l;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.H2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2577H2 implements InterfaceC8292l<C2767q2.f> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2767q2.e f8215a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f8216b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25705F.a f8217c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C2572G2 f8218d;

    public C2577H2(C2572G2 c2572g2, C2767q2.e eVar, boolean z10, InterfaceC25705F.a aVar) {
        this.f8218d = c2572g2;
        this.f8215a = eVar;
        this.f8216b = z10;
        this.f8217c = aVar;
    }

    @Override // p533Zf.InterfaceC8292l
    /* JADX INFO: renamed from: a */
    public final void mo4236a(Throwable th2) {
        if (th2 instanceof UnsupportedOperationException) {
            C0550x.m1063h("UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th2);
        } else {
            C0550x.m1060e("Failure calling MediaSession.Callback.onPlaybackResumption(): " + th2.getMessage(), th2);
        }
        C2572G2 c2572g2 = this.f8218d;
        C0519d0.m960E(c2572g2.f8187t);
        if (this.f8216b) {
            c2572g2.m4232w(this.f8215a, this.f8217c);
        }
    }

    @Override // p533Zf.InterfaceC8292l
    public final void onSuccess(C2767q2.f fVar) {
        InterfaceC25705F.a aVar = this.f8217c;
        C2572G2 c2572g2 = this.f8218d;
        c2572g2.getClass();
        C2733k4.m4490f(c2572g2.f8187t, fVar);
        C0519d0.m960E(c2572g2.f8187t);
        if (this.f8216b) {
            c2572g2.m4232w(this.f8215a, aVar);
        }
    }
}
