package p831qc;

import android.content.Context;
import android.content.Intent;
import com.apple.android.music.R;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mc.C20618O;
import p134G4.C1516L;
import p151H0.C1853i;
import p295O1.C4292f;
import p480X2.C7607j;
import p480X2.InterfaceC7616s;
import p542a3.C8401n;
import p651g3.C18637B;
import p651g3.C18650j;
import p651g3.InterfaceC18666z;
import p803oi.InterfaceC21238q;
import p817pc.C21578I;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: qc.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C22787k implements InterfaceC21238q<InterfaceC18666z, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f75917a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f75918b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f75919c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f75920d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f75921e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ boolean f75922f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ boolean f75923g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C20618O.c f75924h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f75925j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f75926k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ boolean f75927l;

    public C22787k(float f10, String str, String str2, String str3, C20618O.c cVar, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        this.f75917a = str;
        this.f75918b = str2;
        this.f75919c = f10;
        this.f75920d = z10;
        this.f75921e = str3;
        this.f75922f = z11;
        this.f75923g = z12;
        this.f75924h = cVar;
        this.f75925j = z13;
        this.f75926k = z14;
        this.f75927l = z15;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC18666z interfaceC18666z, InterfaceC25604n interfaceC25604n, Integer num) {
        Intent intent;
        InterfaceC18666z Row = interfaceC18666z;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num.intValue();
        C19981l.m26525g(Row, "$this$Row");
        Context context = (Context) interfaceC25604n2.mo31835y(C7607j.f25862b);
        interfaceC25604n2.mo31810P(368270297);
        String str = this.f75917a;
        boolean zMo31809O = interfaceC25604n2.mo31809O(str);
        Object objMo31795A = interfaceC25604n2.mo31795A();
        if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
            if (str.length() > 0) {
                C20618O.f66915a.getClass();
                intent = C20618O.m27178g(context);
            } else {
                C20618O.f66915a.getClass();
                C19981l.m26525g(context, "context");
                intent = new Intent(context, (Class<?>) MainActivity.class);
            }
            objMo31795A = intent;
            interfaceC25604n2.mo31830t(objMo31795A);
        }
        Intent intent2 = (Intent) objMo31795A;
        interfaceC25604n2.mo31804J();
        String str2 = this.f75918b;
        if (str2.length() == 0) {
            str2 = null;
        }
        String str3 = str2;
        float f10 = C22795s.f75968c;
        InterfaceC7616s.a aVar = InterfaceC7616s.a.f25880a;
        InterfaceC7616s interfaceC7616sM2613b = C1516L.m2613b(aVar, C8401n.m10906a(intent2));
        String string = context.getString(R.string.ax_album_artwork);
        C21578I.m28282b(interfaceC7616sM2613b, this.f75919c, str3, R.drawable.placeholder_music_default_artwork, new C4292f(f10), string, interfaceC25604n2, 27648, 0);
        if (this.f75920d) {
            interfaceC25604n2.mo31810P(-1467798147);
            C22794r.m29116a(str, this.f75921e, true, this.f75922f, Row.mo24767a(C18637B.m24770c(aVar)), C8401n.m10906a(intent2), interfaceC25604n2, C13449BR.showDescription);
            InterfaceC7616s interfaceC7616sMo24767a = Row.mo24767a(C18637B.m24768a(aVar));
            C22794r.m29118c(this.f75923g, this.f75924h, this.f75925j, this.f75926k, this.f75927l, interfaceC7616sMo24767a, interfaceC25604n2, 0);
            interfaceC25604n2.mo31804J();
        } else {
            interfaceC25604n2.mo31810P(-1466950080);
            C18650j.m24782a(C18637B.m24768a(aVar), 0, 0, C1853i.m3073c(988177706, true, new C22786j(str, this.f75921e, this.f75922f, intent2, this.f75923g, this.f75924h, this.f75925j, this.f75926k, this.f75927l), interfaceC25604n2), interfaceC25604n2, 3072, 6);
            interfaceC25604n2.mo31804J();
        }
        return Unit.f64582a;
    }
}
