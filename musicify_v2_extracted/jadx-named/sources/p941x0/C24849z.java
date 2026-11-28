package p941x0;

import kotlin.Unit;
import p212K.C3061x;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21233l;
import p920w0.C24116i6;
import p921w1.C24249H;
import p921w1.C24260a;
import p921w1.C24275p;
import p921w1.InterfaceC24253L;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: x0.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C24849z implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f84580a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4052G f84581b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C24116i6 f84582c;

    public /* synthetic */ C24849z(String str, InterfaceC4052G interfaceC4052G, C24116i6 c24116i6) {
        this.f84580a = str;
        this.f84581b = interfaceC4052G;
        this.f84582c = c24116i6;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        C3061x c3061x = new C3061x(this.f84581b, 5, this.f84582c);
        InterfaceC23823l<Object>[] interfaceC23823lArr = C24249H.f81936a;
        ((InterfaceC24253L) obj).mo11527d(C24275p.f81980c, new C24260a(this.f84580a, c3061x));
        return Unit.f64582a;
    }
}
