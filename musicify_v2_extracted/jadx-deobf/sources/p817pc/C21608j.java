package p817pc;

import android.content.Context;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import p151H0.C1852h;
import p151H0.C1853i;
import p295O1.C4292f;
import p295O1.C4294h;
import p480X2.C7607j;
import p480X2.InterfaceC7616s;
import p520Z2.C8121h;
import p651g3.C18637B;
import p651g3.C18646f;
import p797oc.C21181b;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: pc.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21608j implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC7616s f70191a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f70192b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f70193c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f70194d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ float f70195e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ boolean f70196f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ String f70197g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C1852h f70198h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC25623t0 f70199j;

    public C21608j(InterfaceC7616s interfaceC7616s, boolean z10, Context context, String str, float f10, boolean z11, String str2, C1852h c1852h, InterfaceC25623t0 interfaceC25623t0) {
        this.f70191a = interfaceC7616s;
        this.f70192b = z10;
        this.f70193c = context;
        this.f70194d = str;
        this.f70195e = f10;
        this.f70196f = z11;
        this.f70197g = str2;
        this.f70198h = c1852h;
        this.f70199j = interfaceC25623t0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            float fM6477c = C4294h.m6477c(((C4294h) interfaceC25604n2.mo31835y(C7607j.f25861a)).f14582a);
            float f10 = C21181b.f69013g;
            int iM6471a = C4292f.m6471a(fM6477c, f10);
            InterfaceC7616s.a aVar = InterfaceC7616s.a.f25880a;
            C18646f.m24781a(this.f70191a.mo10110d(iM6471a >= 0 ? C18637B.m24774g(C18637B.m24773f(aVar, f10)) : C18637B.m24774g(C18637B.m24770c(aVar))).mo10110d(C8121h.f28153a), null, C1853i.m3073c(-261539911, true, new C21607i(this.f70192b, this.f70193c, this.f70194d, this.f70195e, this.f70196f, this.f70197g, this.f70198h, this.f70199j), interfaceC25604n2), interfaceC25604n2, C13449BR.showDescription, 2);
        }
        return Unit.f64582a;
    }
}
