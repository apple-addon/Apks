package p817pc;

import android.content.Context;
import android.content.Intent;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mc.C20618O;
import p151H0.C1852h;
import p151H0.C1853i;
import p480X2.C7595F;
import p480X2.C7598a;
import p480X2.C7600c;
import p480X2.C7603f;
import p480X2.C7607j;
import p480X2.InterfaceC7616s;
import p632f3.AbstractC18383a;
import p651g3.C18637B;
import p651g3.C18641a;
import p651g3.C18646f;
import p651g3.C18650j;
import p651g3.C18660t;
import p797oc.C21181b;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: pc.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21607i implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f70183a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f70184b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f70185c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ float f70186d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f70187e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f70188f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C1852h f70189g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC25623t0 f70190h;

    public C21607i(boolean z10, Context context, String str, float f10, boolean z11, String str2, C1852h c1852h, InterfaceC25623t0 interfaceC25623t0) {
        this.f70183a = z10;
        this.f70184b = context;
        this.f70185c = str;
        this.f70186d = f10;
        this.f70187e = z11;
        this.f70188f = str2;
        this.f70189g = c1852h;
        this.f70190h = interfaceC25623t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            interfaceC25604n2.mo31810P(652720177);
            InterfaceC7616s.a aVar = InterfaceC7616s.a.f25880a;
            if (this.f70183a) {
                Intent intentM27177f = C20618O.m27177f(C20618O.f66915a, null, 3);
                Context context = this.f70184b;
                String string = context.getString(R.string.ax_appwidget_open_container_description, context.getString(R.string.app_name));
                C19981l.m26524f(string, "getString(...)");
                InterfaceC7616s interfaceC7616sM24774g = C18637B.m24774g(C18637B.m24770c(aVar));
                float f10 = C21181b.f69025s;
                C18646f.m24781a(C18660t.m24789d(interfaceC7616sM24774g, 0.0f, f10, f10, 0.0f, 9), C18641a.f60102d, C1853i.m3073c(1505432306, true, new C21604f(this.f70186d, intentM27177f, string), interfaceC25604n2), interfaceC25604n2, C13449BR.showDescription, 0);
                interfaceC25604n2 = interfaceC25604n2;
            }
            interfaceC25604n2.mo31804J();
            InterfaceC25604n interfaceC25604n3 = interfaceC25604n2;
            C18650j.m24782a(null, 0, 0, C1853i.m3073c(146136111, true, new C21605g(this.f70187e, this.f70188f, this.f70189g), interfaceC25604n2), interfaceC25604n3, 3072, 7);
            String str = this.f70185c;
            if (str != null) {
                boolean zBooleanValue = ((Boolean) this.f70190h.getValue()).booleanValue();
                interfaceC25604n3.mo31810P(-1854281474);
                InterfaceC7616s interfaceC7616sM10102a = C7600c.m10102a(C18637B.m24769b(aVar), new C7598a(R.drawable.appwidget_background_error), zBooleanValue ? new C7603f(new C7595F(((AbstractC18383a) interfaceC25604n3.mo31835y(C7607j.f25865e)).f59391g)) : null, 2);
                interfaceC25604n3.mo31804J();
                C18646f.m24781a(C18637B.m24769b(interfaceC7616sM10102a), C18641a.f60105g, C1853i.m3073c(-363264791, true, new C21606h(str), interfaceC25604n3), interfaceC25604n3, C13449BR.showDescription, 0);
            }
        }
        return Unit.f64582a;
    }
}
