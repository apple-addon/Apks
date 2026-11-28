package p162hb;

import O0.c;
import O0.h;
import O0.i;
import O1.q;
import Rb.n;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import S.O0;
import Sb.C2293u1;
import Sb.G1;
import android.content.res.Resources;
import android.text.BidiFormatter;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.utils.C4153i;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import kotlin.Unit;
import p036bc.f;
import p036bc.g;
import p042bi.v;
import p183ib.d;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class l {
    public static final void a(d dVar, a<Unit> onPlayButtonClicked, InterfaceC6988n interfaceC6988n, int i10) {
        kotlin.jvm.internal.l.g(onPlayButtonClicked, "onPlayButtonClicked");
        C6994q c6994qI = interfaceC6988n.i(-972196548);
        int i11 = (c6994qI.C(dVar) ? 4 : 2) | i10 | (c6994qI.C(onPlayButtonClicked) ? 32 : 16);
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            E1 e10 = n.f17008c;
            float f10 = ((p036bc.l) c6994qI.y(e10)).f35814F - ((p036bc.l) c6994qI.y(e10)).f35817b;
            i.a aVar = i.a.f14365a;
            i iVarE = C2062f1.e(O0.j(aVar, 0.0f, k.f59155a, 0.0f, 0.0f, 13), 1.0f);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14351n, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarE, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            G1.a(O0.j(aVar, f10, 0.0f, f10, 0.0f, 10), dVar.f59764a, null, 1.0f, ((f) c6994qI.y(n.f17011f)).f35683h, false, p199j7.a.SPECIFIC_RECTANGLE.a(), dVar.f59765b, null, null, R.drawable.placeholder_music_default_artwork, null, c6994qI, 3072, 6, 2852);
            c6994qI.P(-1912452765);
            String str = dVar.f59766c;
            if (str != null) {
                S5.b(str, O0.j(aVar, 0.0f, k.f59156b, 0.0f, 0.0f, 13), ((p036bc.a) c6994qI.y(n.f17009d)).f35667z, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 2, false, 2, 0, null, ((g) c6994qI.y(n.f17010e)).f35706i.d(c6994qI), c6994qI, 48, 24960, 109560);
            }
            c6994qI.Y(false);
            i iVarJ = O0.j(aVar, 0.0f, k.f59157c, 0.0f, 0.0f, 13);
            c6994qI.P(934842075);
            ArrayList arrayList = new ArrayList();
            String str2 = dVar.f59767d;
            if (str2 != null) {
                arrayList.add(str2);
            }
            String str3 = dVar.f59768e;
            if (str3 != null) {
                arrayList.add(str3);
            }
            Date date = dVar.f59769f;
            if (date != null) {
                C4153i c4153i = C4153i.f51285a;
                String str4 = DateFormat.getDateInstance(1, Locale.getDefault()).format(date);
                kotlin.jvm.internal.l.f(str4, "format(...)");
                arrayList.add(str4);
            }
            String strUnicodeWrap = BidiFormatter.getInstance(((Resources) c6994qI.y(AndroidCompositionLocals_androidKt.f29973c)).getBoolean(R.bool.isrtl)).unicodeWrap(v.j0(arrayList, " • ", null, null, null, 62));
            kotlin.jvm.internal.l.f(strUnicodeWrap, "unicodeWrap(...)");
            c6994qI.Y(false);
            E1 e11 = n.f17010e;
            S5.b(strUnicodeWrap, iVarJ, ((p036bc.a) c6994qI.y(n.f17009d)).f35614A, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 2, false, 3, 0, null, ((g) c6994qI.y(e11)).l.d(c6994qI), c6994qI, 48, 24960, 109560);
            C2293u1.a(q.s(c6994qI, R.string.play_button), onPlayButtonClicked, O0.j(C2062f1.e(aVar, 1.0f), f10, k.f59158d, f10, 0.0f, 8), Integer.valueOf(R.drawable.button_icon_play_no_horizontal_padding), 0L, 0L, ((g) c6994qI.y(e11)).f35710n, false, c6994qI, (i11 & 112) | 12585984, 48);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new com.apple.android.music.common.fragment.d(dVar, onPlayButtonClicked, i10);
        }
    }
}
