package p371Re;

import android.os.SystemClock;

/* JADX INFO: renamed from: Re.G3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5147G3 extends AbstractC5368v {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C5152H3 f17506e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5147G3(C5152H3 c5152h3, InterfaceC5376w1 interfaceC5376w1) {
        super(interfaceC5376w1);
        this.f17506e = c5152h3;
    }

    @Override // p371Re.AbstractC5368v
    /* JADX INFO: renamed from: c */
    public final void mo7454c() {
        C5152H3 c5152h3 = this.f17506e;
        c5152h3.f17516d.mo7517g();
        C5122B3 c5122b3 = c5152h3.f17516d;
        c5122b3.f18376a.f17800H.getClass();
        c5152h3.m7456a(SystemClock.elapsedRealtime(), false, false);
        C5198R0 c5198r0 = c5122b3.f18376a;
        C5374w c5374w = c5198r0.f17803Q;
        C5198R0.m7581d(c5374w);
        c5198r0.f17800H.getClass();
        c5374w.m7972m(SystemClock.elapsedRealtime());
    }
}
