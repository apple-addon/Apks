package p362rc;

import C4.f;
import O2.e;
import Qb.a;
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
import p263mc.F;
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
    public final /* synthetic */ List<MediaEntity> f74903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f74904b;

    public b(Context context, List list) {
        this.f74903a = list;
        this.f74904b = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean a(InterfaceC7000t0 interfaceC7000t0, F f10) {
        String str = ((O.d) interfaceC7000t0.getValue()).f65286c;
        String str2 = ((O.d) interfaceC7000t0.getValue()).f65287d;
        String str3 = f10.f65220g;
        String str4 = f10.f65214a;
        if (str4.equals(str) || str4.equals(str2)) {
            return true;
        }
        if (str3 != null) {
            return str3.equals(str2) || str3.equals(str);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005c  */
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        String string;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            k kVar = k.f74939c;
            kVar.getClass();
            e.a<String> aVar = k.f74941e;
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
                listC = this.f74903a;
            } else {
                if (listC.isEmpty()) {
                    listC = null;
                }
                if (listC == null) {
                    listC = this.f74903a;
                }
            }
            ArrayList<F> arrayListJ = kVar.j(listC);
            O.f65263a.getClass();
            InterfaceC7000t0 interfaceC7000t0C = f.c(O.f65273k, interfaceC6988n2);
            String string2 = ((Context) interfaceC6988n2.y(j.f25517b)).getString(R.string.appwidget_name_pins);
            l.f(string2, "getString(...)");
            boolean z10 = false;
            if (arrayListJ != null && !arrayListJ.isEmpty()) {
                Iterator it = arrayListJ.iterator();
                while (it.hasNext()) {
                    if (a(interfaceC7000t0C, (F) it.next())) {
                        z10 = true;
                        break;
                    }
                }
            }
            if (arrayListJ == null || arrayListJ.isEmpty()) {
                interfaceC6988n2.P(1196805678);
                O.f65263a.getClass();
                a.f15781a.getClass();
                boolean zH = a.h();
                Context context = this.f74904b;
                if (zH) {
                    string = context.getString(R.string.appwidget_state_no_pins);
                    l.d(string);
                } else {
                    string = context.getString(R.string.appwidget_state_no_subscription);
                    l.d(string);
                }
                E.a(z10, string2, null, string, interfaceC6988n2, BR.showDescription, 0);
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(1196475404);
                ArrayList arrayList = new ArrayList(p042bi.p.A(arrayListJ, 10));
                for (F f10 : arrayListJ) {
                    boolean zA = a(interfaceC7000t0C, f10);
                    arrayList.add(new F(f10.f65214a, f10.f65215b, f10.f65216c, f10.f65217d, zA, f10.f65219f, f10.f65220g, f10.f65221h, f10.f65222i));
                }
                E.a(z10, string2, arrayList, null, interfaceC6988n2, 0, 8);
                interfaceC6988n2.J();
            }
        }
        return Unit.f62964a;
    }
}
