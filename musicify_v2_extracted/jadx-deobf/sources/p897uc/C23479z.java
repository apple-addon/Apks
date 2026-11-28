package p897uc;

import android.content.Context;
import bi.C10083v;
import com.apple.android.music.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import mc.C20608E;
import mc.C20611H;
import mc.C20618O;
import p035Bd.C0354c;
import p803oi.InterfaceC21237p;
import p817pc.C21600c0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: uc.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23479z implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ArrayList f78468a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f78469b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0 f78470c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC25623t0 f78471d;

    public C23479z(Context context, ArrayList arrayList, InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1) {
        this.f78468a = arrayList;
        this.f78469b = context;
        this.f78470c = interfaceC25623t0;
        this.f78471d = interfaceC25623t1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            ArrayList arrayListM14465u0 = this.f78468a;
            if (arrayListM14465u0 != null) {
                if (((Boolean) this.f78470c.getValue()).booleanValue()) {
                    InterfaceC25623t0 interfaceC25623t0 = this.f78471d;
                    String str = ((C20618O.d) interfaceC25623t0.getValue()).f66939c;
                    if (str == null) {
                        C20611H c20611h = (C20611H) C10083v.m14448d0(arrayListM14465u0);
                        str = c20611h != null ? c20611h.f66883a : null;
                        if (str == null) {
                            str = "";
                        }
                    }
                    C20608E c20608e = new C20608E(str, ((C20618O.d) interfaceC25623t0.getValue()).f66937a, ((C20618O.d) interfaceC25623t0.getValue()).f66941e, ((C20611H) C10083v.m14446b0(arrayListM14465u0)).f66886d, ((C20618O.d) interfaceC25623t0.getValue()).f66938b, this.f78469b.getString(R.string.appwidget_playing_title));
                    List listM568l = C0354c.m568l(c20608e);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : arrayListM14465u0) {
                        if (!((C20611H) obj).f66883a.equals(c20608e.f66860a)) {
                            arrayList.add(obj);
                        }
                    }
                    arrayListM14465u0 = C10083v.m14465u0(arrayList, listM568l);
                }
                C21600c0.m28287a(arrayListM14465u0, null, null, C23454a.f78329a, interfaceC25604n2, 24576);
            }
        }
        return Unit.f64582a;
    }
}
