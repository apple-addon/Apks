package p252m1;

import O0.i;
import O1.a;
import com.apple.android.music.library3.librarypin.o;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L0 extends n implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ M0 f64849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f64850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p<N0, a, InterfaceC5436b0> f64851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f64852d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L0(M0 m10, i iVar, p pVar, int i10) {
        super(2);
        this.f64849a = m10;
        this.f64850b = iVar;
        this.f64851c = pVar;
        this.f64852d = i10;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        num.intValue();
        int iM = o.m(this.f64852d | 1);
        p<N0, a, InterfaceC5436b0> pVar = this.f64851c;
        K0.b(this.f64849a, this.f64850b, pVar, interfaceC6988n, iM);
        return Unit.f62964a;
    }
}
