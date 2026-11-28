package vc;

import android.content.Context;
import bi.C10077p;
import bi.C10085x;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.playback.C13449BR;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mc.C20612I;
import mc.C20618O;
import p048C4.C0558f;
import p296O2.AbstractC4310e;
import p347Qb.C4777a;
import p480X2.C7607j;
import p658gc.C18715d;
import p803oi.InterfaceC21237p;
import p950x9.C25000a2;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: vc.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23726e implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MediaEntity f79372a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f79373b;

    public C23726e(Context context, MediaEntity mediaEntity) {
        this.f79372a = mediaEntity;
        this.f79373b = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        Iterable iterableM30084j;
        String title;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C23738q.f79413c.getClass();
            AbstractC4310e.a<String> aVar = C23738q.f79414d;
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
                mediaEntityM31158a = this.f79372a;
            }
            String string = null;
            Recommendation recommendation = mediaEntityM31158a instanceof Recommendation ? (Recommendation) mediaEntityM31158a : null;
            if (recommendation == null || (iterableM30084j = C23738q.m30084j(recommendation)) == null) {
                iterableM30084j = C10085x.f36819a;
            }
            C20618O.f66915a.getClass();
            InterfaceC25623t0 interfaceC25623t0M1089c = C0558f.m1089c(C20618O.f66925k, interfaceC25604n2);
            Iterable<C20612I> iterable = iterableM30084j;
            boolean z10 = false;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    if (((C20612I) it.next()).f66889a.equals(((C20618O.d) interfaceC25623t0M1089c.getValue()).f66939c)) {
                        z10 = true;
                        break;
                    }
                }
            }
            if (recommendation == null || (title = recommendation.getTitle()) == null) {
                title = "";
            }
            if (recommendation != null) {
                interfaceC25604n2.mo31810P(-1895383093);
                ArrayList arrayList = new ArrayList(C10077p.m14397A(iterable, 10));
                for (C20612I c20612i : iterable) {
                    arrayList.add(new C20612I(c20612i.f66889a, c20612i.f66890b, c20612i.f66891c, c20612i.f66892d, c20612i.f66889a.equals(((C20618O.d) interfaceC25623t0M1089c.getValue()).f66939c), c20612i.f66894f, c20612i.f66895g, c20612i.f66896h, c20612i.f66897i));
                }
                C23732k.m30080b(z10, title, arrayList, null, interfaceC25604n2, 0, 8);
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31810P(-1895034188);
                C18715d.m24829d().getClass();
                Context context = this.f79373b;
                boolean zM24831f = C18715d.m24831f(context);
                C20618O.f66915a.getClass();
                C4777a.f15977a.getClass();
                boolean zM7054h = C4777a.m7054h();
                if (!zM24831f) {
                    string = context.getString(R.string.appwidget_state_offline);
                } else if (!zM7054h) {
                    string = context.getString(R.string.appwidget_state_no_subscription);
                }
                String string2 = context.getString(R.string.appwidget_name_recommendations);
                C19981l.m26524f(string2, "getString(...)");
                C23732k.m30080b(z10, string2, null, string, interfaceC25604n2, C13449BR.showDescription, 0);
                interfaceC25604n2.mo31804J();
            }
        }
        return Unit.f64582a;
    }
}
