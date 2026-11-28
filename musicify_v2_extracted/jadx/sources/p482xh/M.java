package p482xh;

import H0.h;
import V0.f0;
import com.apple.android.music.library3.librarypin.o;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p308oi.l;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class M extends n implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Q<Object> f83955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l<Integer, Y<Object>> f83956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f83957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f83958d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f83959e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f83960f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f83961g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f83962h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f83963j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ h f83964k;
    public final /* synthetic */ h l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(Q q2, l lVar, float f10, boolean z10, f0 f0Var, long j10, long j11, float f11, float f12, h hVar, h hVar2, int i10) {
        super(2);
        this.f83955a = q2;
        this.f83956b = lVar;
        this.f83957c = f10;
        this.f83958d = z10;
        this.f83959e = f0Var;
        this.f83960f = j10;
        this.f83961g = j11;
        this.f83962h = f11;
        this.f83963j = f12;
        this.f83964k = hVar;
        this.l = hVar2;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        num.intValue();
        int iM = o.m(1);
        h hVar = this.f83964k;
        h hVar2 = this.l;
        float f10 = this.f83962h;
        float f11 = this.f83963j;
        N.c(this.f83955a, this.f83956b, this.f83957c, this.f83958d, this.f83959e, this.f83960f, this.f83961g, f10, f11, hVar, hVar2, interfaceC6988n, iM);
        return Unit.f62964a;
    }
}
