package p869s7;

import com.apple.android.music.collection.mediaapi.viewmodel.C11148b;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11147a;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p377S.C5550O0;
import p377S.C5589f1;
import p409Tb.C6439c;
import p478X0.C7573j;
import p803oi.InterfaceC21237p;
import p888u1.C23401f;
import p920w0.C23984R1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: s7.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C23110r implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C11148b f77159a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4280i f77160b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C23094b f77161c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f77162d;

    public C23110r(C11148b c11148b, InterfaceC4280i interfaceC4280i, C23094b c23094b, int i10) {
        this.f77159a = c11148b;
        this.f77160b = interfaceC4280i;
        this.f77161c = c23094b;
        this.f77162d = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C11148b c11148b = this.f77159a;
            EnumC11147a enumC11147a = c11148b.f40789a;
            EnumC11147a enumC11147a2 = EnumC11147a.LOADING;
            C23094b c23094b = this.f77161c;
            if (enumC11147a == enumC11147a2 || enumC11147a == EnumC11147a.DOWNLOADING) {
                interfaceC25604n2.mo31810P(-1603227418);
                C6439c.m8684a(C5589f1.m8193d(C5550O0.m8148f(this.f77160b, 9), 1.0f), c23094b.f77081f, c23094b.f77080e, new C7573j(0, 0, ExtensionsKt.m19294B(3, interfaceC25604n2), 0.0f, 30), 0.0f, 0, interfaceC25604n2, 4096);
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31810P(-1602926160);
                C23984R1.m30322c(C23401f.m29694b(this.f77162d, interfaceC25604n2, 6), C4303q.m6520s(interfaceC25604n2, c11148b.f40790b), this.f77160b, c23094b.f77080e, interfaceC25604n2, 0, 0);
                interfaceC25604n2.mo31804J();
            }
        }
        return Unit.f64582a;
    }
}
