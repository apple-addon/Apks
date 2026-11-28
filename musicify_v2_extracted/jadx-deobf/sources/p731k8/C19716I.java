package p731k8;

import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.Ticket;
import com.apple.android.music.metrics.C13332c;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20219b;
import mh.InterfaceC20696o;
import mh.InterfaceC20697p;
import mh.InterfaceC20698q;
import p282N8.InterfaceC3945q;
import p438V0.AbstractC6987d0;
import p438V0.C7017y;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: k8.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C19716I implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f63589a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f63590b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f63591c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f63592d;

    public /* synthetic */ C19716I(Object obj, Object obj2, Object obj3, int i10) {
        this.f63589a = i10;
        this.f63590b = obj;
        this.f63591c = obj2;
        this.f63592d = obj3;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f63592d;
        Object obj3 = this.f63591c;
        Object obj4 = this.f63590b;
        switch (this.f63589a) {
            case 0:
                Ticket ticket = (Ticket) obj;
                C19981l.m26525g(ticket, "ticket");
                String url = ticket.getUrl();
                if (url != null) {
                    ((InterfaceC21233l) obj4).invoke(url);
                    ((InterfaceC25623t0) obj3).setValue(Boolean.FALSE);
                    C13332c.m16937h((InterfaceC3945q) obj2, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, ticket.getVendor(), ticket.getVendor(), null, null, null, null, null, 992);
                }
                break;
            default:
                InterfaceC20696o hazeEffect = (InterfaceC20696o) obj;
                C19981l.m26525g(hazeEffect, "$this$hazeEffect");
                List<Pair<Float, C7017y>> list = C20219b.f65492a;
                hazeEffect.mo27241G1();
                hazeEffect.mo27242J0();
                hazeEffect.mo27244j1((InterfaceC20697p) obj4);
                hazeEffect.mo27253y((List) obj3);
                AbstractC6987d0 brush = (AbstractC6987d0) obj2;
                C19981l.m26525g(brush, "brush");
                hazeEffect.mo27245l0(new InterfaceC20698q.a(brush));
                break;
        }
        return Unit.f64582a;
    }
}
