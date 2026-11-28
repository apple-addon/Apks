package p897uc;

import android.content.Context;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import mc.C20618O;
import p296O2.AbstractC4310e;
import p347Qb.C4777a;
import p480X2.C7607j;
import p803oi.InterfaceC21237p;
import p950x9.C25000a2;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: uc.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23456c implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List<MediaEntity> f78339a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f78340b;

    public C23456c(Context context, List list) {
        this.f78339a = list;
        this.f78340b = context;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0057  */
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C23453J c23453j = C23453J.f78323c;
            c23453j.getClass();
            AbstractC4310e.a<String> aVar = C23453J.f78325e;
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
                listM31160c = this.f78339a;
            } else {
                if (listM31160c.isEmpty()) {
                    listM31160c = null;
                }
                if (listM31160c == null) {
                    listM31160c = this.f78339a;
                }
            }
            ArrayList arrayListM29746j = listM31160c != null ? c23453j.m29746j(listM31160c) : null;
            if (arrayListM29746j == null || arrayListM29746j.isEmpty()) {
                interfaceC25604n2.mo31810P(1471145704);
                C20618O.f66915a.getClass();
                C4777a.f15977a.getClass();
                boolean zM7054h = C4777a.m7054h();
                Context context = this.f78340b;
                C23450G.m29733e(arrayListM29746j, !zM7054h ? context.getString(R.string.appwidget_state_no_subscription) : context.getString(R.string.appwidget_state_no_recently_played), interfaceC25604n2, 6, 0);
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31810P(1470963269);
                C23450G.m29733e(arrayListM29746j, null, interfaceC25604n2, 6, 4);
                interfaceC25604n2.mo31804J();
            }
        }
        return Unit.f64582a;
    }
}
