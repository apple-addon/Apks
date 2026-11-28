package Ck;

import Sb.P1;
import android.view.Surface;
import com.apple.android.music.figarometrics.events.ComponentRenderEvent;
import kotlin.Unit;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: Ck.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1019d implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2304a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f2305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2306c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2307d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2308e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f2309f;

    public /* synthetic */ C1019d(Nj.G g10, Q.k kVar, p308oi.a aVar, InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1) {
        this.f2306c = aVar;
        this.f2305b = interfaceC7000t0;
        this.f2307d = interfaceC7000t1;
        this.f2308e = g10;
        this.f2309f = kVar;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f2309f;
        Object obj3 = this.f2308e;
        Object obj4 = this.f2307d;
        Object obj5 = this.f2306c;
        switch (this.f2304a) {
            case 0:
                p506z0.S DisposableEffect = (p506z0.S) obj;
                kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
                return new C1025j((Nj.G) obj3, (Q.k) obj2, (p308oi.a) obj5, this.f2305b, (InterfaceC7000t0) obj4);
            default:
                this.f2305b.setValue(null);
                Rb.q qVar = (Rb.q) obj5;
                qVar.e((Surface) obj4);
                qVar.f();
                com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
                ComponentRenderEvent componentRenderEvent = (ComponentRenderEvent) obj3;
                componentRenderEvent.collectData();
                com.apple.android.music.metrics.f.f().d(componentRenderEvent);
                p308oi.l lVar = (p308oi.l) obj2;
                if (lVar != null) {
                    lVar.invoke(P1.Pause);
                }
                return Unit.f62964a;
        }
    }

    public /* synthetic */ C1019d(Rb.q qVar, Surface surface, ComponentRenderEvent componentRenderEvent, p308oi.l lVar, InterfaceC7000t0 interfaceC7000t0) {
        this.f2306c = qVar;
        this.f2307d = surface;
        this.f2308e = componentRenderEvent;
        this.f2309f = lVar;
        this.f2305b = interfaceC7000t0;
    }
}
