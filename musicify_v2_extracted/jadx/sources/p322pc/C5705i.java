package p322pc;

import H0.h;
import H0.i;
import X2.C2699a;
import X2.C2701c;
import X2.C2704f;
import X2.F;
import X2.s;
import android.content.Context;
import android.content.Intent;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p114f3.a;
import p135g3.B;
import p135g3.C4987a;
import p135g3.f;
import p135g3.j;
import p135g3.t;
import p263mc.O;
import p302oc.b;
import p308oi.p;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: pc.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5705i implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f68494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f68495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f68496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f68497d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f68498e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f68499f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h f68500g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f68501h;

    public C5705i(boolean z10, Context context, String str, float f10, boolean z11, String str2, h hVar, InterfaceC7000t0 interfaceC7000t0) {
        this.f68494a = z10;
        this.f68495b = context;
        this.f68496c = str;
        this.f68497d = f10;
        this.f68498e = z11;
        this.f68499f = str2;
        this.f68500g = hVar;
        this.f68501h = interfaceC7000t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            interfaceC6988n2.P(652720177);
            s.a aVar = s.a.f25535a;
            if (this.f68494a) {
                Intent intentF = O.f(O.f65263a, null, 3);
                Context context = this.f68495b;
                String string = context.getString(R.string.ax_appwidget_open_container_description, context.getString(R.string.app_name));
                l.f(string, "getString(...)");
                s sVarG = B.g(B.c(aVar));
                float f10 = b.f67349s;
                f.a(t.d(sVarG, 0.0f, f10, f10, 0.0f, 9), C4987a.f58547d, i.c(1505432306, true, new C5702f(this.f68497d, intentF, string), interfaceC6988n2), interfaceC6988n2, BR.showDescription, 0);
                interfaceC6988n2 = interfaceC6988n2;
            }
            interfaceC6988n2.J();
            InterfaceC6988n interfaceC6988n3 = interfaceC6988n2;
            j.a(null, 0, 0, i.c(146136111, true, new C5703g(this.f68498e, this.f68499f, this.f68500g), interfaceC6988n2), interfaceC6988n3, 3072, 7);
            String str = this.f68496c;
            if (str != null) {
                boolean zBooleanValue = ((Boolean) this.f68501h.getValue()).booleanValue();
                interfaceC6988n3.P(-1854281474);
                s sVarA = C2701c.a(B.b(aVar), new C2699a(R.drawable.appwidget_background_error), zBooleanValue ? new C2704f(new F(((a) interfaceC6988n3.y(X2.j.f25520e)).f57851g)) : null, 2);
                interfaceC6988n3.J();
                f.a(B.b(sVarA), C4987a.f58550g, i.c(-363264791, true, new C5704h(str), interfaceC6988n3), interfaceC6988n3, BR.showDescription, 0);
            }
        }
        return Unit.f62964a;
    }
}
