package p221k8;

import N8.q;
import V0.C2558y;
import V0.d0;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.Ticket;
import com.apple.android.music.metrics.c;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import p242la.C5322b;
import p268mh.InterfaceC5518o;
import p268mh.InterfaceC5519p;
import p268mh.InterfaceC5520q;
import p308oi.l;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class I implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f61984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f61985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f61986d;

    public /* synthetic */ I(Object obj, Object obj2, Object obj3, int i10) {
        this.f61983a = i10;
        this.f61984b = obj;
        this.f61985c = obj2;
        this.f61986d = obj3;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f61986d;
        Object obj3 = this.f61985c;
        Object obj4 = this.f61984b;
        switch (this.f61983a) {
            case 0:
                Ticket ticket = (Ticket) obj;
                kotlin.jvm.internal.l.g(ticket, "ticket");
                String url = ticket.getUrl();
                if (url != null) {
                    ((l) obj4).invoke(url);
                    ((InterfaceC7000t0) obj3).setValue(Boolean.FALSE);
                    c.h((q) obj2, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, ticket.getVendor(), ticket.getVendor(), null, null, null, null, null, 992);
                }
                break;
            default:
                InterfaceC5518o hazeEffect = (InterfaceC5518o) obj;
                kotlin.jvm.internal.l.g(hazeEffect, "$this$hazeEffect");
                List<Pair<Float, C2558y>> list = C5322b.f63858a;
                hazeEffect.G1();
                hazeEffect.J0();
                hazeEffect.j1((InterfaceC5519p) obj4);
                hazeEffect.y((List) obj3);
                d0 brush = (d0) obj2;
                kotlin.jvm.internal.l.g(brush, "brush");
                hazeEffect.l0(new InterfaceC5520q.a(brush));
                break;
        }
        return Unit.f62964a;
    }
}
