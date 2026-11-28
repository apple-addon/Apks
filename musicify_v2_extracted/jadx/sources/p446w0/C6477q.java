package p446w0;

import H0.h;
import I.C1230b0;
import K.p1;
import O0.i;
import V0.f0;
import V0.l0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p308oi.p;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: w0.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6477q implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f79628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1230b0<Boolean> f79629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<l0> f79630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f79631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f79632e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f79633f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f79634g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f79635h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ h f79636j;

    public C6477q(i iVar, C1230b0 c1230b0, InterfaceC7000t0 interfaceC7000t0, p1 p1Var, f0 f0Var, long j10, float f10, float f11, h hVar) {
        this.f79628a = iVar;
        this.f79629b = c1230b0;
        this.f79630c = interfaceC7000t0;
        this.f79631d = p1Var;
        this.f79632e = f0Var;
        this.f79633f = j10;
        this.f79634g = f10;
        this.f79635h = f11;
        this.f79636j = hVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            C6431j2.a(this.f79628a, this.f79629b, this.f79630c, this.f79631d, this.f79632e, this.f79633f, this.f79634g, this.f79635h, this.f79636j, interfaceC6988n2, BR.showDescription);
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
