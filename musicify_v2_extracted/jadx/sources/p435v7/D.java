package p435v7;

import Aa.f;
import O0.i;
import O1.a;
import O1.b;
import P0.o;
import S.InterfaceC2095v;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.q;
import p446w0.S5;
import p506z0.InterfaceC6988n;
import p507z1.T;
import p507z1.U;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D implements q<InterfaceC2095v, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f77428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I f77429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f77430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f77431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f77432e;

    public D(String str, I i10, boolean z10, f fVar, long j10) {
        this.f77428a = str;
        this.f77429b = i10;
        this.f77430c = z10;
        this.f77431d = fVar;
        this.f77432e = j10;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n, Integer num) {
        String str;
        InterfaceC2095v BoxWithConstraints = interfaceC2095v;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        l.g(BoxWithConstraints, "$this$BoxWithConstraints");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            interfaceC6988n2.P(-1626093855);
            I i10 = this.f77429b;
            X xO = o.o(i10, true, interfaceC6988n2);
            T tA = U.a(interfaceC6988n2);
            int iH = a.h(BoxWithConstraints.c());
            interfaceC6988n2.P(2118291533);
            String str2 = this.f77428a;
            boolean zE = interfaceC6988n2.e(iH) | interfaceC6988n2.O(str2) | interfaceC6988n2.O(i10) | interfaceC6988n2.O(tA);
            Object objA = interfaceC6988n2.A();
            if (zE || objA == InterfaceC6988n.a.f86081a) {
                str = str2;
                objA = Boolean.valueOf(T.a(tA, str, xO, 0, b.b(a.h(BoxWithConstraints.c()), 0, 13), 984).f86314b.f86402f == 1);
                interfaceC6988n2.t(objA);
            } else {
                str = str2;
            }
            boolean zBooleanValue = ((Boolean) objA).booleanValue();
            interfaceC6988n2.J();
            if (!zBooleanValue) {
                xO = o.o(i10, false, interfaceC6988n2);
            }
            X x10 = xO;
            interfaceC6988n2.J();
            i iVarC = i.a.f14365a;
            i iVarB = ExtensionsKt.b(iVarC, "com.apple.android.music:id/artist_name", interfaceC6988n2);
            boolean z10 = this.f77430c;
            if (z10) {
                iVarB = iVarB.d1(E.f77433a);
            }
            if (!z10) {
                iVarC = K.U.c(iVarC, false, null, null, this.f77431d, 15);
            }
            S5.b(str, iVarB.d1(iVarC), this.f77432e, 0L, null, null, null, 0L, null, null, 0L, 2, false, 3, 0, null, x10, interfaceC6988n2, 0, BR.showDescription, 110584);
        }
        return Unit.f62964a;
    }
}
