package p817pc;

import android.content.Context;
import com.apple.android.music.R;
import kotlin.Unit;
import mc.C20618O;
import p480X2.C7593D;
import p480X2.C7595F;
import p480X2.C7598a;
import p480X2.C7603f;
import p480X2.C7607j;
import p480X2.InterfaceC7616s;
import p632f3.AbstractC18383a;
import p651g3.C18637B;
import p797oc.C21181b;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: pc.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21582M implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f70078a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f70079b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f70080c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC25623t0 f70081d;

    public C21582M(int i10, Context context, boolean z10, InterfaceC25623t0 interfaceC25623t0) {
        this.f70078a = i10;
        this.f70079b = context;
        this.f70080c = z10;
        this.f70081d = interfaceC25623t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C7593D.m10093a(new C7598a(this.f70078a), this.f70079b.getString((this.f70080c && ((C20618O.d) this.f70081d.getValue()).f66945i) ? R.string.pause_button : R.string.play_button), C18637B.m24772e(InterfaceC7616s.a.f25880a, C21181b.f68992M), 0, new C7603f(new C7595F(((AbstractC18383a) interfaceC25604n2.mo31835y(C7607j.f25865e)).f59389e)), interfaceC25604n2, 32768, 8);
        }
        return Unit.f64582a;
    }
}
