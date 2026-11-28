package p817pc;

import android.content.Context;
import android.widget.RemoteViews;
import com.apple.android.music.R;
import kotlin.Unit;
import mc.InterfaceC20626a;
import p480X2.C7607j;
import p480X2.InterfaceC7616s;
import p520Z2.C8115f;
import p651g3.C18637B;
import p651g3.C18660t;
import p797oc.C21181b;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: pc.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21623y implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ float f70233a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC20626a f70234b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Integer f70235c;

    public C21623y(float f10, InterfaceC20626a interfaceC20626a, Integer num) {
        this.f70233a = f10;
        this.f70234b = interfaceC20626a;
        this.f70235c = num;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        Integer numValueOf;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C21578I.m28281a(this.f70233a, this.f70234b, interfaceC25604n2, 0);
            Integer num2 = this.f70235c;
            if (num2 != null && (num2.intValue() == 2 || num2.intValue() == 1)) {
                if (num2.intValue() == 1) {
                    numValueOf = Integer.valueOf(R.drawable.library_pins_play);
                } else {
                    numValueOf = num2.intValue() == 2 ? Integer.valueOf(R.drawable.library_pins_shuffle) : null;
                }
                if (numValueOf != null) {
                    RemoteViews remoteViews = new RemoteViews(((Context) interfaceC25604n2.mo31835y(C7607j.f25862b)).getPackageName(), R.layout.appwidget_pins_action_icon);
                    remoteViews.setImageViewResource(R.id.appwidget_pins_action_icon, numValueOf.intValue());
                    InterfaceC7616s interfaceC7616sM24775h = C18637B.m24775h(InterfaceC7616s.a.f25880a);
                    float f10 = C21181b.f69029w;
                    C8115f.m10636a(remoteViews, C18660t.m24789d(interfaceC7616sM24775h, 0.0f, 0.0f, f10, f10, 3), interfaceC25604n2, 0);
                }
            }
        }
        return Unit.f64582a;
    }
}
