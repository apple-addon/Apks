package p817pc;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mc.C20618O;
import p048C4.C0558f;
import p112F3.C1255m;
import p151H0.C1852h;
import p151H0.C1853i;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p355Qj.InterfaceC4864g;
import p480X2.C7595F;
import p480X2.C7598a;
import p480X2.C7600c;
import p480X2.C7602e;
import p480X2.C7603f;
import p480X2.C7607j;
import p480X2.InterfaceC7616s;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p632f3.AbstractC18383a;
import p632f3.C18385c;
import p651g3.C18637B;
import p651g3.C18641a;
import p651g3.C18646f;
import p712ja.C19436g1;
import p712ja.C19439h1;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: pc.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21609k implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f70200a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f70201b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0 f70202c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC25623t0 f70203d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC25623t0 f70204e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ boolean f70205f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ String f70206g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ float f70207h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f70208j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f70209k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C1852h f70210l;

    public C21609k(Context context, boolean z10, InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1, InterfaceC25623t0 interfaceC25623t2, boolean z11, String str, float f10, boolean z12, String str2, C1852h c1852h) {
        this.f70200a = context;
        this.f70201b = z10;
        this.f70202c = interfaceC25623t0;
        this.f70203d = interfaceC25623t1;
        this.f70204e = interfaceC25623t2;
        this.f70205f = z11;
        this.f70206g = str;
        this.f70207h = f10;
        this.f70208j = z12;
        this.f70209k = str2;
        this.f70210l = c1852h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        boolean zBooleanValue;
        Bitmap bitmap;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            boolean zBooleanValue2 = ((Boolean) this.f70202c.getValue()).booleanValue();
            InterfaceC25623t0 interfaceC25623t0 = this.f70203d;
            boolean zBooleanValue3 = ((Boolean) interfaceC25623t0.getValue()).booleanValue();
            C20618O.d playbackInfo = (C20618O.d) this.f70204e.getValue();
            Context context = this.f70200a;
            C19981l.m26525g(context, "context");
            C19981l.m26525g(playbackInfo, "playbackInfo");
            interfaceC25604n2.mo31810P(903788654);
            InterfaceC7616s.a aVar = InterfaceC7616s.a.f25880a;
            InterfaceC7616s interfaceC7616sM10102a = C7600c.m10102a(aVar, new C7598a(R.drawable.appwidget_background), null, 6);
            interfaceC25604n2.mo31810P(-652050046);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = C19439h1.m25785a();
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            InterfaceC4864g interfaceC4864g = (InterfaceC4864g) objMo31795A;
            interfaceC25604n2.mo31804J();
            AtomicReference<Boolean> atomicReference = C19439h1.f62414f;
            Boolean bool = atomicReference.get();
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                C7858c c7858c = C4087Y.f13770a;
                Boolean bool2 = (Boolean) C4101g.m6222d(ExecutorC7857b.f26834b, new C19436g1(2, null));
                boolean zBooleanValue4 = bool2.booleanValue();
                while (!atomicReference.compareAndSet(null, bool2) && atomicReference.get() == null) {
                }
                Boolean bool3 = atomicReference.get();
                zBooleanValue = bool3 != null ? bool3.booleanValue() : zBooleanValue4;
            }
            InterfaceC25623t0 interfaceC25623t0M1088b = C0558f.m1088b(interfaceC4864g, Boolean.valueOf(zBooleanValue), null, interfaceC25604n2, 0, 2);
            if (zBooleanValue2 && this.f70201b) {
                Bitmap bitmap2 = playbackInfo.f66943g;
                if (Build.VERSION.SDK_INT < 31 || !((Boolean) interfaceC25623t0M1088b.getValue()).booleanValue() || bitmap2 == null || (bitmap = playbackInfo.f66944h) == null) {
                    int i10 = playbackInfo.f66942f;
                    interfaceC7616sM10102a = C7600c.m10102a(aVar, new C7598a(R.drawable.appwidget_background), new C7603f(new C7595F(new C18385c(C1255m.m2189c(i10), C1255m.m2189c(i10)))), 2);
                    interfaceC25604n2.mo31804J();
                } else {
                    interfaceC7616sM10102a = C7600c.m10102a(aVar, new C7602e(bitmap), null, 4);
                    interfaceC25604n2.mo31804J();
                }
            } else {
                if (zBooleanValue3) {
                    interfaceC7616sM10102a = C7600c.m10102a(aVar, new C7598a(R.drawable.appwidget_background), new C7603f(new C7595F(((AbstractC18383a) interfaceC25604n2.mo31835y(C7607j.f25865e)).f59384A)), 2);
                }
                interfaceC25604n2.mo31804J();
            }
            C18646f.m24781a(C18637B.m24769b(aVar), C18641a.f60103e, C1853i.m3073c(-876189993, true, new C21608j(interfaceC7616sM10102a, this.f70205f, this.f70200a, this.f70206g, this.f70207h, this.f70208j, this.f70209k, this.f70210l, interfaceC25623t0), interfaceC25604n2), interfaceC25604n2, C13449BR.showDescription, 0);
        }
        return Unit.f64582a;
    }
}
