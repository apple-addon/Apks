package nc;

import android.content.Context;
import bi.C10077p;
import bi.C10085x;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.C13449BR;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mc.C20618O;
import mc.C20640o;
import p048C4.C0558f;
import p296O2.AbstractC4310e;
import p480X2.C7607j;
import p658gc.C18715d;
import p803oi.InterfaceC21237p;
import p950x9.C25000a2;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: nc.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C20783b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MediaEntity f67465a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f67466b;

    public C20783b(Context context, MediaEntity mediaEntity) {
        this.f67465a = mediaEntity;
        this.f67466b = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        List listM27373l;
        String title;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C20794m.f67503c.getClass();
            AbstractC4310e.a<String> aVar = C20794m.f67504d;
            interfaceC25604n2.mo31836z(1333953144);
            interfaceC25604n2.mo31836z(-534706435);
            Object objMo31835y = interfaceC25604n2.mo31835y(C7607j.f25863c);
            if (objMo31835y == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.datastore.preferences.core.Preferences");
            }
            interfaceC25604n2.mo31808N();
            Object objMo6534c = ((AbstractC4310e) objMo31835y).mo6534c(aVar);
            interfaceC25604n2.mo31808N();
            MediaEntity mediaEntityM31158a = C25000a2.m31158a((String) objMo6534c);
            if (mediaEntityM31158a == null) {
                mediaEntityM31158a = this.f67465a;
            }
            if (mediaEntityM31158a == null || (listM27373l = C20794m.m27373l(mediaEntityM31158a)) == null) {
                listM27373l = C10085x.f36819a;
            }
            C20618O.f66915a.getClass();
            InterfaceC25623t0 interfaceC25623t0M1089c = C0558f.m1089c(C20618O.f66925k, interfaceC25604n2);
            List<C20640o> list = listM27373l;
            boolean z10 = false;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((C20640o) it.next()).f67052a.equals(((C20618O.d) interfaceC25623t0M1089c.getValue()).f66940d)) {
                        z10 = true;
                        break;
                    }
                }
            }
            if (mediaEntityM31158a == null || (title = mediaEntityM31158a.getTitle()) == null) {
                title = "";
            }
            if (mediaEntityM31158a != null) {
                interfaceC25604n2.mo31810P(-1853669240);
                C20785d c20785d = C20785d.f67473c;
                listM27373l.size();
                ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
                for (C20640o c20640o : list) {
                    arrayList.add(new C20640o(c20640o.f67052a, c20640o.f67053b, c20640o.f67054c, c20640o.f67055d, c20640o.f67052a.equals(((C20618O.d) interfaceC25623t0M1089c.getValue()).f66940d), c20640o.f67057f, c20640o.f67058g, c20640o.f67059h));
                }
                C20791j.m27370a(z10, title, arrayList, null, interfaceC25604n2, 0, 8);
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31810P(-1853275168);
                C18715d.m24829d().getClass();
                Context context = this.f67466b;
                String string = !C18715d.m24831f(context) ? context.getString(R.string.appwidget_state_offline) : null;
                String string2 = context.getString(R.string.appwidget_name_charts);
                C19981l.m26524f(string2, "getString(...)");
                C20791j.m27370a(z10, string2, null, string, interfaceC25604n2, C13449BR.showDescription, 0);
                interfaceC25604n2.mo31804J();
            }
        }
        return Unit.f64582a;
    }
}
