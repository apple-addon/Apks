package p252m1;

import H0.h;
import O0.i;
import com.apple.android.music.library3.librarypin.o;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I extends n implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f64833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f64834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC5434a0 f64835c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(i iVar, h hVar, InterfaceC5434a0 interfaceC5434a0, int i10) {
        super(2);
        this.f64833a = iVar;
        this.f64834b = hVar;
        this.f64835c = interfaceC5434a0;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        num.intValue();
        int iM = o.m(49);
        h hVar = this.f64834b;
        InterfaceC5434a0 interfaceC5434a0 = this.f64835c;
        L.a(this.f64833a, hVar, interfaceC5434a0, interfaceC6988n, iM);
        return Unit.f62964a;
    }
}
