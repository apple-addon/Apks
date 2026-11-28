package tc;

import android.content.Context;
import bi.C10077p;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.C13449BR;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mc.C20610G;
import mc.C20618O;
import p048C4.C0558f;
import p296O2.AbstractC4310e;
import p480X2.C7607j;
import p658gc.C18715d;
import p803oi.InterfaceC21237p;
import p817pc.C21574E;
import p950x9.C25000a2;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: tc.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23316b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List<MediaEntity> f77965a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f77966b;

    public C23316b(Context context, List list) {
        this.f77965a = list;
        this.f77966b = context;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005d  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C23321g c23321g = C23321g.f77983c;
            c23321g.getClass();
            AbstractC4310e.a<String> aVar = C23321g.f77985e;
            interfaceC25604n2.mo31836z(1333953144);
            interfaceC25604n2.mo31836z(-534706435);
            Object objMo31835y = interfaceC25604n2.mo31835y(C7607j.f25863c);
            if (objMo31835y == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.datastore.preferences.core.Preferences");
            }
            interfaceC25604n2.mo31808N();
            Object objMo6534c = ((AbstractC4310e) objMo31835y).mo6534c(aVar);
            interfaceC25604n2.mo31808N();
            List<MediaEntity> listM31160c = C25000a2.m31160c((String) objMo6534c);
            if (listM31160c == null) {
                listM31160c = this.f77965a;
            } else {
                if (listM31160c.isEmpty()) {
                    listM31160c = null;
                }
                if (listM31160c == null) {
                    listM31160c = this.f77965a;
                }
            }
            ArrayList<C20610G> arrayListM29627i = listM31160c != null ? c23321g.m29627i(listM31160c) : null;
            C20618O.f66915a.getClass();
            InterfaceC25623t0 interfaceC25623t0M1089c = C0558f.m1089c(C20618O.f66925k, interfaceC25604n2);
            String string = ((Context) interfaceC25604n2.mo31835y(C7607j.f25862b)).getString(R.string.appwidget_name_radio);
            C19981l.m26524f(string, "getString(...)");
            boolean z10 = false;
            if (arrayListM29627i != null && !arrayListM29627i.isEmpty()) {
                Iterator it = arrayListM29627i.iterator();
                while (it.hasNext()) {
                    if (((C20610G) it.next()).f66875a.equals(((C20618O.d) interfaceC25623t0M1089c.getValue()).f66939c)) {
                        z10 = true;
                        break;
                    }
                }
            }
            if (arrayListM29627i == null || arrayListM29627i.isEmpty()) {
                interfaceC25604n2.mo31810P(-149004741);
                C18715d.m24829d().getClass();
                Context context = this.f77966b;
                C21574E.m28266a(z10, string, null, C18715d.m24831f(context) ? null : context.getString(R.string.appwidget_state_offline), interfaceC25604n2, C13449BR.showDescription, 0);
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31810P(-149339510);
                ArrayList arrayList = new ArrayList(C10077p.m14397A(arrayListM29627i, 10));
                for (C20610G c20610g : arrayListM29627i) {
                    arrayList.add(new C20610G(c20610g.f66875a, c20610g.f66876b, c20610g.f66877c, c20610g.f66878d, c20610g.f66875a.equals(((C20618O.d) interfaceC25623t0M1089c.getValue()).f66939c), c20610g.f66880f, c20610g.f66881g, c20610g.f66882h));
                }
                C21574E.m28266a(z10, string, arrayList, null, interfaceC25604n2, 0, 8);
                interfaceC25604n2.mo31804J();
            }
        }
        return Unit.f64582a;
    }
}
