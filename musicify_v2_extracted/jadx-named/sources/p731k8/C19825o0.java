package p731k8;

import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.metrics.C13332c;
import java.util.Map;
import kotlin.Unit;
import p282N8.C3932d;
import p282N8.InterfaceC3945q;
import p368Rb.C5054I;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: k8.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C19825o0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f64079a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f64080b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f64081c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f64082d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f64083e;

    public /* synthetic */ C19825o0(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.f64079a = i10;
        this.f64080b = obj;
        this.f64081c = obj2;
        this.f64082d = obj3;
        this.f64083e = obj4;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f64079a) {
            case 0:
                ((InterfaceC21233l) this.f64080b).invoke(((InterfaceC25623t0) this.f64081c).getValue());
                ((InterfaceC21222a) this.f64082d).invoke();
                C13332c.m16937h((InterfaceC3945q) this.f64083e, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SUBMIT, "ShowConcerts", null, null, null, null, null, null, 992);
                break;
            default:
                MediaEntity mediaEntity = (MediaEntity) this.f64081c;
                C5054I.m7347c((String) this.f64080b, 0, "EditorialHero", mediaEntity.getContentType(), mediaEntity.getKind(), mediaEntity.getTitle(), null, null, false, (Map) this.f64082d, (C3932d) this.f64083e, null, null, 6592);
                break;
        }
        return Unit.f64582a;
    }
}
