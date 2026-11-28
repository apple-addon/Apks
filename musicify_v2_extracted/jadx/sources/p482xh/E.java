package p482xh;

import H0.h;
import O0.i;
import com.apple.android.music.library3.librarypin.o;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p308oi.a;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E extends n implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f83929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f83930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f83931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f83932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f83933e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a<Float> f83934f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f83935g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f83936h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f83937j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(i iVar, h hVar, h hVar2, h hVar3, h hVar4, a aVar, long j10, long j11, int i10) {
        super(2);
        this.f83929a = iVar;
        this.f83930b = hVar;
        this.f83931c = hVar2;
        this.f83932d = hVar3;
        this.f83933e = hVar4;
        this.f83934f = aVar;
        this.f83935g = j10;
        this.f83936h = j11;
        this.f83937j = i10;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        num.intValue();
        int iM = o.m(this.f83937j | 1);
        h hVar = this.f83931c;
        h hVar2 = this.f83932d;
        h hVar3 = this.f83933e;
        a<Float> aVar = this.f83934f;
        N.b(this.f83929a, this.f83930b, hVar, hVar2, hVar3, aVar, this.f83935g, this.f83936h, interfaceC6988n, iM);
        return Unit.f62964a;
    }
}
