package p322pc;

import H0.i;
import X2.s;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p135g3.B;
import p135g3.f;
import p135g3.j;
import p135g3.t;
import p135g3.z;
import p263mc.InterfaceC5482a;
import p302oc.b;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: pc.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5715t implements q<z, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f68530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC5482a f68531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f68532c;

    public C5715t(float f10, InterfaceC5482a interfaceC5482a, float f11) {
        this.f68530a = f10;
        this.f68531b = interfaceC5482a;
        this.f68532c = f11;
    }

    @Override // p308oi.q
    public final Unit invoke(z zVar, InterfaceC6988n interfaceC6988n, Integer num) {
        z Row = zVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        l.g(Row, "$this$Row");
        s.a aVar = s.a.f25535a;
        float f10 = b.f67343m;
        s sVarD = t.d(aVar, 0.0f, f10, 0.0f, f10, 5);
        float f11 = this.f68530a;
        InterfaceC5482a interfaceC5482a = this.f68531b;
        f.a(sVarD, null, i.c(-1926436667, true, new r(f11, interfaceC5482a), interfaceC6988n2), interfaceC6988n2, BR.showDescription, 2);
        j.a(Row.a(t.d(B.g(aVar), b.l, 0.0f, b.f67345o, 0.0f, 10)), 1, 0, i.c(1268710317, true, new C5714s(this.f68532c, interfaceC5482a), interfaceC6988n2), interfaceC6988n2, 3072, 4);
        return Unit.f62964a;
    }
}
