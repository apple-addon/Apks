package p322pc;

import X2.j;
import X2.s;
import Z2.C2752f;
import android.content.Context;
import android.widget.RemoteViews;
import com.apple.android.music.R;
import kotlin.Unit;
import p135g3.B;
import p135g3.t;
import p263mc.InterfaceC5482a;
import p302oc.b;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: pc.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5720y implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f68543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC5482a f68544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Integer f68545c;

    public C5720y(float f10, InterfaceC5482a interfaceC5482a, Integer num) {
        this.f68543a = f10;
        this.f68544b = interfaceC5482a;
        this.f68545c = num;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        Integer numValueOf;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            I.a(this.f68543a, this.f68544b, interfaceC6988n2, 0);
            Integer num2 = this.f68545c;
            if (num2 != null && (num2.intValue() == 2 || num2.intValue() == 1)) {
                if (num2.intValue() == 1) {
                    numValueOf = Integer.valueOf(R.drawable.library_pins_play);
                } else {
                    numValueOf = num2.intValue() == 2 ? Integer.valueOf(R.drawable.library_pins_shuffle) : null;
                }
                if (numValueOf != null) {
                    RemoteViews remoteViews = new RemoteViews(((Context) interfaceC6988n2.y(j.f25517b)).getPackageName(), R.layout.appwidget_pins_action_icon);
                    remoteViews.setImageViewResource(R.id.appwidget_pins_action_icon, numValueOf.intValue());
                    s sVarH = B.h(s.a.f25535a);
                    float f10 = b.w;
                    C2752f.a(remoteViews, t.d(sVarH, 0.0f, 0.0f, f10, f10, 3), interfaceC6988n2, 0);
                }
            }
        }
        return Unit.f62964a;
    }
}
