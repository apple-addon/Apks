package p897uc;

import android.content.Context;
import android.graphics.Bitmap;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mc.C20611H;
import mc.C20618O;
import p089E1.C0984s;
import p151H0.C1853i;
import p170I.C2141q0;
import p368Rb.C5067m;
import p480X2.C7598a;
import p480X2.C7600c;
import p480X2.InterfaceC7616s;
import p542a3.C8400m;
import p542a3.C8401n;
import p651g3.C18637B;
import p651g3.C18650j;
import p651g3.InterfaceC18666z;
import p797oc.C21181b;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;
import p817pc.C21578I;
import p817pc.C21610l;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: uc.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23473t implements InterfaceC21238q<InterfaceC18666z, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Bitmap f78431a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f78432b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C20611H f78433c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f78434d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f78435e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC25623t0 f78436f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC25623t0 f78437g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ ArrayList f78438h;

    public C23473t(Bitmap bitmap, Context context, C20611H c20611h, boolean z10, boolean z11, InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1, ArrayList arrayList) {
        float f10 = C21181b.f69006a;
        this.f78431a = bitmap;
        this.f78432b = context;
        this.f78433c = c20611h;
        this.f78434d = z10;
        this.f78435e = z11;
        this.f78436f = interfaceC25623t0;
        this.f78437g = interfaceC25623t1;
        this.f78438h = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC18666z interfaceC18666z, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25623t0 interfaceC25623t0;
        Context context;
        InterfaceC18666z Row = interfaceC18666z;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num.intValue();
        C19981l.m26525g(Row, "$this$Row");
        InterfaceC25623t0 interfaceC25623t1 = this.f78436f;
        boolean zBooleanValue = ((Boolean) interfaceC25623t1.getValue()).booleanValue();
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        InterfaceC25623t0 interfaceC25623t2 = this.f78437g;
        Context context2 = this.f78432b;
        if (zBooleanValue) {
            interfaceC25604n2.mo31810P(1914871191);
            float f10 = C21181b.f69006a;
            String str = ((C20618O.d) interfaceC25623t2.getValue()).f66937a;
            String str2 = ((C20618O.d) interfaceC25623t2.getValue()).f66938b;
            String string = context2.getString(R.string.appwidget_playing_title);
            String string2 = context2.getString(R.string.ax_appwidget_open_now_playing_description);
            C19981l.m26524f(string2, "getString(...)");
            C20618O.f66915a.getClass();
            C8400m c8400mM10906a = C8401n.m10906a(C20618O.m27178g(context2));
            boolean z10 = ((C20618O.d) interfaceC25623t2.getValue()).f66945i;
            interfaceC25604n2.mo31810P(754527724);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (objMo31795A == c26305a) {
                objMo31795A = new C5067m(4);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            context = context2;
            interfaceC25623t0 = interfaceC25623t2;
            C23450G.m29729a(this.f78431a, R.drawable.placeholder_music_default_artwork, str, str2, string, string2, c8400mM10906a, z10, C0984s.m1701c((InterfaceC21222a) objMo31795A, interfaceC25604n2), interfaceC25604n2, C13449BR.textColorOverride, 0);
            interfaceC25604n2.mo31804J();
        } else {
            interfaceC25623t0 = interfaceC25623t2;
            context = context2;
            C20611H c20611h = this.f78433c;
            if (c20611h != null) {
                interfaceC25604n2.mo31810P(1915765014);
                float f11 = C21181b.f69006a;
                int iM28284d = C21578I.m28284d(c20611h);
                String strM29737i = C23450G.m29737i(c20611h);
                String string3 = context.getString(R.string.ax_appwidget_open_container_description, c20611h.f66884b);
                C19981l.m26524f(string3, "getString(...)");
                C8400m c8400mM10906a2 = C8401n.m10906a(C20618O.m27177f(C20618O.f66915a, c20611h.f66886d, 2));
                interfaceC25604n2.mo31810P(754554015);
                boolean zMo31797C = interfaceC25604n2.mo31797C(c20611h);
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                if (zMo31797C || objMo31795A2 == c26305a) {
                    objMo31795A2 = new C2141q0(c20611h, 13);
                    interfaceC25604n2.mo31830t(objMo31795A2);
                }
                interfaceC25604n2.mo31804J();
                C23450G.m29729a(this.f78431a, iM28284d, strM29737i, c20611h.f66888f, null, string3, c8400mM10906a2, false, C0984s.m1701c((InterfaceC21222a) objMo31795A2, interfaceC25604n2), interfaceC25604n2, 100663344, 32);
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31810P(1916543424);
                interfaceC25604n2.mo31804J();
            }
        }
        if (!this.f78434d) {
            C18650j.m24782a(C7600c.m10102a(C18637B.m24774g(C18637B.m24770c(Row.mo24767a(InterfaceC7616s.a.f25880a))), new C7598a(R.drawable.widget_shield_player_landscape), C21610l.m28290b(this.f78435e, interfaceC25604n2), 2), 2, 0, C1853i.m3073c(2036682750, true, new C23472s(context, this.f78438h, interfaceC25623t1, interfaceC25623t0), interfaceC25604n2), interfaceC25604n2, 3072, 4);
        }
        return Unit.f64582a;
    }
}
