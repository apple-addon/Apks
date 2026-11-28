package p853rc;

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
import mc.C20609F;
import mc.C20618O;
import p048C4.C0558f;
import p296O2.AbstractC4310e;
import p347Qb.C4777a;
import p480X2.C7607j;
import p803oi.InterfaceC21237p;
import p817pc.C21574E;
import p950x9.C25000a2;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: rc.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C22944b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List<MediaEntity> f76625a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f76626b;

    public C22944b(Context context, List list) {
        this.f76625a = list;
        this.f76626b = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final boolean m29265a(InterfaceC25623t0 interfaceC25623t0, C20609F c20609f) {
        String str = ((C20618O.d) interfaceC25623t0.getValue()).f66939c;
        String str2 = ((C20618O.d) interfaceC25623t0.getValue()).f66940d;
        String str3 = c20609f.f66872g;
        String str4 = c20609f.f66866a;
        if (str4.equals(str) || str4.equals(str2)) {
            return true;
        }
        if (str3 != null) {
            return str3.equals(str2) || str3.equals(str);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005c  */
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        String string;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C22953k c22953k = C22953k.f76661c;
            c22953k.getClass();
            AbstractC4310e.a<String> aVar = C22953k.f76663e;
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
                listM31160c = this.f76625a;
            } else {
                if (listM31160c.isEmpty()) {
                    listM31160c = null;
                }
                if (listM31160c == null) {
                    listM31160c = this.f76625a;
                }
            }
            ArrayList<C20609F> arrayListM29267j = c22953k.m29267j(listM31160c);
            C20618O.f66915a.getClass();
            InterfaceC25623t0 interfaceC25623t0M1089c = C0558f.m1089c(C20618O.f66925k, interfaceC25604n2);
            String string2 = ((Context) interfaceC25604n2.mo31835y(C7607j.f25862b)).getString(R.string.appwidget_name_pins);
            C19981l.m26524f(string2, "getString(...)");
            boolean z10 = false;
            if (arrayListM29267j != null && !arrayListM29267j.isEmpty()) {
                Iterator it = arrayListM29267j.iterator();
                while (it.hasNext()) {
                    if (m29265a(interfaceC25623t0M1089c, (C20609F) it.next())) {
                        z10 = true;
                        break;
                    }
                }
            }
            if (arrayListM29267j == null || arrayListM29267j.isEmpty()) {
                interfaceC25604n2.mo31810P(1196805678);
                C20618O.f66915a.getClass();
                C4777a.f15977a.getClass();
                boolean zM7054h = C4777a.m7054h();
                Context context = this.f76626b;
                if (zM7054h) {
                    string = context.getString(R.string.appwidget_state_no_pins);
                    C19981l.m26522d(string);
                } else {
                    string = context.getString(R.string.appwidget_state_no_subscription);
                    C19981l.m26522d(string);
                }
                C21574E.m28266a(z10, string2, null, string, interfaceC25604n2, C13449BR.showDescription, 0);
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31810P(1196475404);
                ArrayList arrayList = new ArrayList(C10077p.m14397A(arrayListM29267j, 10));
                for (C20609F c20609f : arrayListM29267j) {
                    boolean zM29265a = m29265a(interfaceC25623t0M1089c, c20609f);
                    arrayList.add(new C20609F(c20609f.f66866a, c20609f.f66867b, c20609f.f66868c, c20609f.f66869d, zM29265a, c20609f.f66871f, c20609f.f66872g, c20609f.f66873h, c20609f.f66874i));
                }
                C21574E.m28266a(z10, string2, arrayList, null, interfaceC25604n2, 0, 8);
                interfaceC25604n2.mo31804J();
            }
        }
        return Unit.f64582a;
    }
}
