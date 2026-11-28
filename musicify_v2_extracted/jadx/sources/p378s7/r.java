package p378s7;

import O0.i;
import O1.q;
import S.C2062f1;
import S.O0;
import Tb.c;
import X0.j;
import com.apple.android.music.collection.mediaapi.viewmodel.C3348b;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import p308oi.p;
import p411u1.f;
import p446w0.R1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class r implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3348b f75428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f75429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C6283b f75430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f75431d;

    public r(C3348b c3348b, i iVar, C6283b c6283b, int i10) {
        this.f75428a = c3348b;
        this.f75429b = iVar;
        this.f75430c = c6283b;
        this.f75431d = i10;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            C3348b c3348b = this.f75428a;
            EnumC3347a enumC3347a = c3348b.f39611a;
            EnumC3347a enumC3347a2 = EnumC3347a.LOADING;
            C6283b c6283b = this.f75430c;
            if (enumC3347a == enumC3347a2 || enumC3347a == EnumC3347a.DOWNLOADING) {
                interfaceC6988n2.P(-1603227418);
                c.a(C2062f1.d(O0.f(this.f75429b, 9), 1.0f), c6283b.f75353f, c6283b.f75352e, new j(0, 0, ExtensionsKt.B(3, interfaceC6988n2), 0.0f, 30), 0.0f, 0, interfaceC6988n2, 4096);
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(-1602926160);
                R1.c(f.b(this.f75431d, interfaceC6988n2, 6), q.s(interfaceC6988n2, c3348b.f39612b), this.f75429b, c6283b.f75352e, interfaceC6988n2, 0, 0);
                interfaceC6988n2.J();
            }
        }
        return Unit.f62964a;
    }
}
