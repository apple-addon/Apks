package p196J4;

import com.google.android.exoplayer2.C16311C;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p987z3.C25744w;

/* JADX INFO: renamed from: J4.r3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2774r3 implements BinderC2721i4.f {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C25744w f9090a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f9091b;

    public /* synthetic */ C2774r3(C25744w c25744w, boolean z10) {
        this.f9090a = c25744w;
        this.f9091b = z10;
    }

    @Override // p196J4.BinderC2721i4.f
    /* JADX INFO: renamed from: g */
    public final Object mo1488g(C2572G2 c2572g2, C2767q2.e eVar, int i10) {
        C6809l0 c6809l0M9119E = AbstractC6765E.m9119E(this.f9090a);
        boolean z10 = this.f9091b;
        return c2572g2.m4233x(eVar, c6809l0M9119E, z10 ? -1 : c2572g2.f8187t.mo4095Z(), z10 ? C16311C.TIME_UNSET : c2572g2.f8187t.getCurrentPosition());
    }
}
