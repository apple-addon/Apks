package p421uc;

import Bd.c;
import android.content.Context;
import com.apple.android.music.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p042bi.v;
import p263mc.E;
import p263mc.H;
import p263mc.O;
import p308oi.p;
import p322pc.c0;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class z implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f76717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f76718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f76719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f76720d;

    public z(Context context, ArrayList arrayList, InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1) {
        this.f76717a = arrayList;
        this.f76718b = context;
        this.f76719c = interfaceC7000t0;
        this.f76720d = interfaceC7000t1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            ArrayList arrayListU0 = this.f76717a;
            if (arrayListU0 != null) {
                if (((Boolean) this.f76719c.getValue()).booleanValue()) {
                    InterfaceC7000t0 interfaceC7000t0 = this.f76720d;
                    String str = ((O.d) interfaceC7000t0.getValue()).f65286c;
                    if (str == null) {
                        H h3 = (H) v.d0(arrayListU0);
                        str = h3 != null ? h3.f65231a : null;
                        if (str == null) {
                            str = "";
                        }
                    }
                    E e10 = new E(str, ((O.d) interfaceC7000t0.getValue()).f65284a, ((O.d) interfaceC7000t0.getValue()).f65288e, ((H) v.b0(arrayListU0)).f65234d, ((O.d) interfaceC7000t0.getValue()).f65285b, this.f76718b.getString(R.string.appwidget_playing_title));
                    List listL = c.l(e10);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : arrayListU0) {
                        if (!((H) obj).f65231a.equals(e10.f65208a)) {
                            arrayList.add(obj);
                        }
                    }
                    arrayListU0 = v.u0(arrayList, listL);
                }
                c0.a(arrayListU0, null, null, C6293a.f76580a, interfaceC6988n2, 24576);
            }
        }
        return Unit.f62964a;
    }
}
