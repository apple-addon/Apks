package p341qc;

import G4.L;
import H0.i;
import O1.f;
import X2.j;
import X2.s;
import android.content.Context;
import android.content.Intent;
import com.apple.android.music.R;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p005a3.n;
import p135g3.B;
import p135g3.z;
import p263mc.O;
import p308oi.q;
import p322pc.I;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class k implements q<z, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f74209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f74210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f74211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f74212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f74213e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f74214f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f74215g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ O.c f74216h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f74217j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f74218k;
    public final /* synthetic */ boolean l;

    public k(float f10, String str, String str2, String str3, O.c cVar, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        this.f74209a = str;
        this.f74210b = str2;
        this.f74211c = f10;
        this.f74212d = z10;
        this.f74213e = str3;
        this.f74214f = z11;
        this.f74215g = z12;
        this.f74216h = cVar;
        this.f74217j = z13;
        this.f74218k = z14;
        this.l = z15;
    }

    @Override // p308oi.q
    public final Unit invoke(z zVar, InterfaceC6988n interfaceC6988n, Integer num) {
        Intent intent;
        z Row = zVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        l.g(Row, "$this$Row");
        Context context = (Context) interfaceC6988n2.y(j.f25517b);
        interfaceC6988n2.P(368270297);
        String str = this.f74209a;
        boolean zO = interfaceC6988n2.O(str);
        Object objA = interfaceC6988n2.A();
        if (zO || objA == InterfaceC6988n.a.f86081a) {
            if (str.length() > 0) {
                O.f65263a.getClass();
                intent = O.g(context);
            } else {
                O.f65263a.getClass();
                l.g(context, "context");
                intent = new Intent(context, (Class<?>) MainActivity.class);
            }
            objA = intent;
            interfaceC6988n2.t(objA);
        }
        Intent intent2 = (Intent) objA;
        interfaceC6988n2.J();
        String str2 = this.f74210b;
        if (str2.length() == 0) {
            str2 = null;
        }
        String str3 = str2;
        float f10 = s.f74257c;
        s.a aVar = s.a.f25535a;
        s sVarB = L.b(aVar, n.a(intent2));
        String string = context.getString(R.string.ax_album_artwork);
        I.b(sVarB, this.f74211c, str3, R.drawable.placeholder_music_default_artwork, new f(f10), string, interfaceC6988n2, 27648, 0);
        if (this.f74212d) {
            interfaceC6988n2.P(-1467798147);
            r.a(str, this.f74213e, true, this.f74214f, Row.a(B.c(aVar)), n.a(intent2), interfaceC6988n2, BR.showDescription);
            s sVarA = Row.a(B.a(aVar));
            r.c(this.f74215g, this.f74216h, this.f74217j, this.f74218k, this.l, sVarA, interfaceC6988n2, 0);
            interfaceC6988n2.J();
        } else {
            interfaceC6988n2.P(-1466950080);
            p135g3.j.a(B.a(aVar), 0, 0, i.c(988177706, true, new j(str, this.f74213e, this.f74214f, intent2, this.f74215g, this.f74216h, this.f74217j, this.f74218k, this.l), interfaceC6988n2), interfaceC6988n2, 3072, 6);
            interfaceC6988n2.J();
        }
        return Unit.f62964a;
    }
}
