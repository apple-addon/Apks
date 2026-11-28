package p421uc;

import E1.C1059s;
import H0.i;
import I.C1260q0;
import X2.C2699a;
import X2.C2701c;
import X2.s;
import android.content.Context;
import android.graphics.Bitmap;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p005a3.m;
import p005a3.n;
import p135g3.B;
import p135g3.j;
import p135g3.z;
import p263mc.H;
import p263mc.O;
import p302oc.b;
import p308oi.a;
import p308oi.q;
import p322pc.C5708l;
import p322pc.I;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class t implements q<z, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bitmap f76680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f76681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H f76682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f76683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f76684e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f76685f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f76686g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ArrayList f76687h;

    public t(Bitmap bitmap, Context context, H h3, boolean z10, boolean z11, InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1, ArrayList arrayList) {
        float f10 = b.f67331a;
        this.f76680a = bitmap;
        this.f76681b = context;
        this.f76682c = h3;
        this.f76683d = z10;
        this.f76684e = z11;
        this.f76685f = interfaceC7000t0;
        this.f76686g = interfaceC7000t1;
        this.f76687h = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.q
    public final Unit invoke(z zVar, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC7000t0 interfaceC7000t0;
        Context context;
        z Row = zVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        l.g(Row, "$this$Row");
        InterfaceC7000t0 interfaceC7000t1 = this.f76685f;
        boolean zBooleanValue = ((Boolean) interfaceC7000t1.getValue()).booleanValue();
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        InterfaceC7000t0 interfaceC7000t2 = this.f76686g;
        Context context2 = this.f76681b;
        if (zBooleanValue) {
            interfaceC6988n2.P(1914871191);
            float f10 = b.f67331a;
            String str = ((O.d) interfaceC7000t2.getValue()).f65284a;
            String str2 = ((O.d) interfaceC7000t2.getValue()).f65285b;
            String string = context2.getString(R.string.appwidget_playing_title);
            String string2 = context2.getString(R.string.ax_appwidget_open_now_playing_description);
            l.f(string2, "getString(...)");
            O.f65263a.getClass();
            m mVarA = n.a(O.g(context2));
            boolean z10 = ((O.d) interfaceC7000t2.getValue()).f65292i;
            interfaceC6988n2.P(754527724);
            Object objA = interfaceC6988n2.A();
            if (objA == c0912a) {
                objA = new Rb.m(4);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            context = context2;
            interfaceC7000t0 = interfaceC7000t2;
            G.a(this.f76680a, R.drawable.placeholder_music_default_artwork, str, str2, string, string2, mVarA, z10, C1059s.c((a) objA, interfaceC6988n2), interfaceC6988n2, BR.textColorOverride, 0);
            interfaceC6988n2.J();
        } else {
            interfaceC7000t0 = interfaceC7000t2;
            context = context2;
            H h3 = this.f76682c;
            if (h3 != null) {
                interfaceC6988n2.P(1915765014);
                float f11 = b.f67331a;
                int iD = I.d(h3);
                String strI = G.i(h3);
                String string3 = context.getString(R.string.ax_appwidget_open_container_description, h3.f65232b);
                l.f(string3, "getString(...)");
                m mVarA2 = n.a(O.f(O.f65263a, h3.f65234d, 2));
                interfaceC6988n2.P(754554015);
                boolean zC = interfaceC6988n2.C(h3);
                Object objA2 = interfaceC6988n2.A();
                if (zC || objA2 == c0912a) {
                    objA2 = new C1260q0(h3, 13);
                    interfaceC6988n2.t(objA2);
                }
                interfaceC6988n2.J();
                G.a(this.f76680a, iD, strI, h3.f65236f, null, string3, mVarA2, false, C1059s.c((a) objA2, interfaceC6988n2), interfaceC6988n2, 100663344, 32);
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(1916543424);
                interfaceC6988n2.J();
            }
        }
        if (!this.f76683d) {
            j.a(C2701c.a(B.g(B.c(Row.a(s.a.f25535a))), new C2699a(R.drawable.widget_shield_player_landscape), C5708l.b(this.f76684e, interfaceC6988n2), 2), 2, 0, i.c(2036682750, true, new s(context, this.f76687h, interfaceC7000t1, interfaceC7000t0), interfaceC6988n2), interfaceC6988n2, 3072, 4);
        }
        return Unit.f62964a;
    }
}
