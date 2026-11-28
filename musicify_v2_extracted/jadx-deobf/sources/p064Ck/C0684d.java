package p064Ck;

import android.view.Surface;
import com.apple.android.music.figarometrics.events.ComponentRenderEvent;
import com.apple.android.music.metrics.C13335f;
import com.apple.android.music.metrics.EnumC13331b;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p335Q.InterfaceC4709k;
import p368Rb.C5071q;
import p389Sb.EnumC5929P1;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p984z0.C25549S;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ck.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C0684d implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2303a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f2304b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f2305c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f2306d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f2307e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f2308f;

    public /* synthetic */ C0684d(InterfaceC4052G interfaceC4052G, InterfaceC4709k interfaceC4709k, InterfaceC21222a interfaceC21222a, InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1) {
        this.f2305c = interfaceC21222a;
        this.f2304b = interfaceC25623t0;
        this.f2306d = interfaceC25623t1;
        this.f2307e = interfaceC4052G;
        this.f2308f = interfaceC4709k;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f2308f;
        Object obj3 = this.f2307e;
        Object obj4 = this.f2306d;
        Object obj5 = this.f2305c;
        switch (this.f2303a) {
            case 0:
                C25549S DisposableEffect = (C25549S) obj;
                C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
                return new C0696j((InterfaceC4052G) obj3, (InterfaceC4709k) obj2, (InterfaceC21222a) obj5, this.f2304b, (InterfaceC25623t0) obj4);
            default:
                this.f2304b.setValue(null);
                C5071q c5071q = (C5071q) obj5;
                c5071q.m7366e((Surface) obj4);
                c5071q.m7367f();
                EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
                ComponentRenderEvent componentRenderEvent = (ComponentRenderEvent) obj3;
                componentRenderEvent.collectData();
                C13335f.m16940f().m6046d(componentRenderEvent);
                InterfaceC21233l interfaceC21233l = (InterfaceC21233l) obj2;
                if (interfaceC21233l != null) {
                    interfaceC21233l.invoke(EnumC5929P1.Pause);
                }
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C0684d(C5071q c5071q, Surface surface, ComponentRenderEvent componentRenderEvent, InterfaceC21233l interfaceC21233l, InterfaceC25623t0 interfaceC25623t0) {
        this.f2305c = c5071q;
        this.f2306d = surface;
        this.f2307e = componentRenderEvent;
        this.f2308f = interfaceC21233l;
        this.f2304b = interfaceC25623t0;
    }
}
