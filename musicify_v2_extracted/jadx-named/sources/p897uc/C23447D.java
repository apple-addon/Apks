package p897uc;

import android.content.Context;
import com.apple.android.music.R;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mc.C20618O;
import p480X2.C7607j;
import p480X2.InterfaceC7616s;
import p632f3.AbstractC18383a;
import p651g3.C18660t;
import p651g3.InterfaceC18651k;
import p743l3.C20124e;
import p797oc.C21181b;
import p797oc.C21182c;
import p803oi.InterfaceC21238q;
import p817pc.C21600c0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: uc.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23447D implements InterfaceC21238q<InterfaceC18651k, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ArrayList f78299a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f78300b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0 f78301c;

    public C23447D(ArrayList arrayList, InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1) {
        this.f78299a = arrayList;
        this.f78300b = interfaceC25623t0;
        this.f78301c = interfaceC25623t1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC18651k interfaceC18651k, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC18651k Column = interfaceC18651k;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num.intValue();
        C19981l.m26525g(Column, "$this$Column");
        String string = ((Context) interfaceC25604n2.mo31835y(C7607j.f25862b)).getString(R.string.appwidget_recently_played_title);
        C19981l.m26524f(string, "getString(...)");
        InterfaceC7616s.a aVar = InterfaceC7616s.a.f25880a;
        float f10 = C21181b.f69016j;
        C20124e.m26664a(string, C18660t.m24788c(aVar, f10, C21181b.f69004Y, C21181b.f69024r + f10, C21181b.f69005Z), C21182c.m27876a(C21182c.f69040h, ((AbstractC18383a) interfaceC25604n2.mo31835y(C7607j.f25865e)).f59389e, interfaceC25604n2, 4), 1, interfaceC25604n2, 3072, 0);
        ArrayList arrayList = this.f78299a;
        if (arrayList != null) {
            C21600c0.m28287a(C23450G.m29738j(arrayList, ((Boolean) this.f78300b.getValue()).booleanValue(), ((C20618O.d) this.f78301c.getValue()).f66939c), null, null, C23454a.f78331c, interfaceC25604n2, 24576);
        }
        return Unit.f64582a;
    }
}
