package p401tc;

import C4.f;
import O2.e;
import X2.j;
import android.content.Context;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p144gc.d;
import p263mc.G;
import p263mc.O;
import p308oi.p;
import p322pc.E;
import p474x9.a2;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List<MediaEntity> f76220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f76221b;

    public b(Context context, List list) {
        this.f76220a = list;
        this.f76221b = context;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005d  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            g gVar = g.f76238c;
            gVar.getClass();
            e.a<String> aVar = g.f76240e;
            interfaceC6988n2.z(1333953144);
            interfaceC6988n2.z(-534706435);
            Object objY = interfaceC6988n2.y(j.f25518c);
            if (objY == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.datastore.preferences.core.Preferences");
            }
            interfaceC6988n2.N();
            Object objC = ((e) objY).c(aVar);
            interfaceC6988n2.N();
            List<MediaEntity> listC = a2.c((String) objC);
            if (listC == null) {
                listC = this.f76220a;
            } else {
                if (listC.isEmpty()) {
                    listC = null;
                }
                if (listC == null) {
                    listC = this.f76220a;
                }
            }
            ArrayList<G> arrayListI = listC != null ? gVar.i(listC) : null;
            O.f65263a.getClass();
            InterfaceC7000t0 interfaceC7000t0C = f.c(O.f65273k, interfaceC6988n2);
            String string = ((Context) interfaceC6988n2.y(j.f25517b)).getString(R.string.appwidget_name_radio);
            l.f(string, "getString(...)");
            boolean z10 = false;
            if (arrayListI != null && !arrayListI.isEmpty()) {
                Iterator it = arrayListI.iterator();
                while (it.hasNext()) {
                    if (((G) it.next()).f65223a.equals(((O.d) interfaceC7000t0C.getValue()).f65286c)) {
                        z10 = true;
                        break;
                    }
                }
            }
            if (arrayListI == null || arrayListI.isEmpty()) {
                interfaceC6988n2.P(-149004741);
                d.d().getClass();
                Context context = this.f76221b;
                E.a(z10, string, null, d.f(context) ? null : context.getString(R.string.appwidget_state_offline), interfaceC6988n2, BR.showDescription, 0);
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(-149339510);
                ArrayList arrayList = new ArrayList(p042bi.p.A(arrayListI, 10));
                for (G g10 : arrayListI) {
                    arrayList.add(new G(g10.f65223a, g10.f65224b, g10.f65225c, g10.f65226d, g10.f65223a.equals(((O.d) interfaceC7000t0C.getValue()).f65286c), g10.f65228f, g10.f65229g, g10.f65230h));
                }
                E.a(z10, string, arrayList, null, interfaceC6988n2, 0, 8);
                interfaceC6988n2.J();
            }
        }
        return Unit.f62964a;
    }
}
