package p341qc;

import H0.i;
import X2.s;
import Z2.H;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p135g3.B;
import p135g3.f;
import p263mc.O;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class m implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f74229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f74230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f74231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f74232d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f74233e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f74234f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f74235g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ O.c f74236h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f74237j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f74238k;
    public final /* synthetic */ boolean l;

    public m(float f10, String str, String str2, String str3, O.c cVar, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        this.f74229a = f10;
        this.f74230b = z10;
        this.f74231c = str;
        this.f74232d = str2;
        this.f74233e = str3;
        this.f74234f = z11;
        this.f74235g = z12;
        this.f74236h = cVar;
        this.f74237j = z13;
        this.f74238k = z14;
        this.l = z15;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            s sVarA = H.a(B.d(B.c(s.a.f25535a), this.f74229a), s.f74255a);
            String str = this.f74231c;
            String str2 = this.f74232d;
            boolean z10 = this.f74238k;
            boolean z11 = this.l;
            float f10 = this.f74229a;
            boolean z12 = this.f74230b;
            f.a(sVarA, null, i.c(-1954465816, true, new l(f10, str, str2, this.f74233e, this.f74236h, z12, this.f74234f, this.f74235g, this.f74237j, z10, z11), interfaceC6988n2), interfaceC6988n2, BR.showDescription, 2);
        }
        return Unit.f62964a;
    }
}
