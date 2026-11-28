package Sb;

import S.InterfaceC2050b1;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.l3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2233l3 implements p308oi.q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f20307b;

    public C2233l3(int i10, String str) {
        this.f20306a = i10;
        this.f20307b = str;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2050b1 interfaceC2050b1, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC2050b1 OutlinedButton = interfaceC2050b1;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(OutlinedButton, "$this$OutlinedButton");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            interfaceC6988n2.P(-1491224793);
            int i10 = this.f20306a;
            if (i10 != -1) {
                p446w0.R1.c(p411u1.f.b(i10, interfaceC6988n2, 6), null, S.O0.j(O0.i.a.f14365a, 0.0f, 0.0f, C2247n3.f20336c, 0.0f, 11), 0L, interfaceC6988n2, BR.textColorOverride, 8);
            }
            interfaceC6988n2.J();
            p446w0.S5.b(this.f20307b, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).f35710n.d(interfaceC6988n2), interfaceC6988n2, 0, 0, 131070);
        }
        return Unit.f62964a;
    }
}
