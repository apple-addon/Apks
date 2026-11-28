package p281nc;

import C4.f;
import O2.e;
import X2.j;
import android.content.Context;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p042bi.x;
import p144gc.d;
import p263mc.C5496o;
import p263mc.O;
import p308oi.p;
import p474x9.a2;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f65809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f65810b;

    public b(Context context, MediaEntity mediaEntity) {
        this.f65809a = mediaEntity;
        this.f65810b = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        List listL;
        String title;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            m.f65847c.getClass();
            e.a<String> aVar = m.f65848d;
            interfaceC6988n2.z(1333953144);
            interfaceC6988n2.z(-534706435);
            Object objY = interfaceC6988n2.y(j.f25518c);
            if (objY == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.datastore.preferences.core.Preferences");
            }
            interfaceC6988n2.N();
            Object objC = ((e) objY).c(aVar);
            interfaceC6988n2.N();
            MediaEntity mediaEntityA = a2.a((String) objC);
            if (mediaEntityA == null) {
                mediaEntityA = this.f65809a;
            }
            if (mediaEntityA == null || (listL = m.l(mediaEntityA)) == null) {
                listL = x.f36258a;
            }
            O.f65263a.getClass();
            InterfaceC7000t0 interfaceC7000t0C = f.c(O.f65273k, interfaceC6988n2);
            List<C5496o> list = listL;
            boolean z10 = false;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((C5496o) it.next()).f65398a.equals(((O.d) interfaceC7000t0C.getValue()).f65287d)) {
                        z10 = true;
                        break;
                    }
                }
            }
            if (mediaEntityA == null || (title = mediaEntityA.getTitle()) == null) {
                title = "";
            }
            if (mediaEntityA != null) {
                interfaceC6988n2.P(-1853669240);
                d dVar = d.f65817c;
                listL.size();
                ArrayList arrayList = new ArrayList(p042bi.p.A(list, 10));
                for (C5496o c5496o : list) {
                    arrayList.add(new C5496o(c5496o.f65398a, c5496o.f65399b, c5496o.f65400c, c5496o.f65401d, c5496o.f65398a.equals(((O.d) interfaceC7000t0C.getValue()).f65287d), c5496o.f65403f, c5496o.f65404g, c5496o.f65405h));
                }
                j.a(z10, title, arrayList, null, interfaceC6988n2, 0, 8);
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(-1853275168);
                d.d().getClass();
                Context context = this.f65810b;
                String string = !d.f(context) ? context.getString(R.string.appwidget_state_offline) : null;
                String string2 = context.getString(R.string.appwidget_name_charts);
                l.f(string2, "getString(...)");
                j.a(z10, string2, null, string, interfaceC6988n2, BR.showDescription, 0);
                interfaceC6988n2.J();
            }
        }
        return Unit.f62964a;
    }
}
