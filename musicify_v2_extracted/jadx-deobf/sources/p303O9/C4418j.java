package p303O9;

import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.metrics.C13332c;
import kotlin.Unit;
import p345Q9.C4758b;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: O9.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4418j implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15041a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f15042b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f15043c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f15044d;

    public /* synthetic */ C4418j(InterfaceC21237p interfaceC21237p, MediaEntity mediaEntity, boolean z10) {
        this.f15043c = interfaceC21237p;
        this.f15044d = mediaEntity;
        this.f15042b = z10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f15041a) {
            case 0:
                ((InterfaceC21237p) this.f15043c).invoke((MediaEntity) this.f15044d, Boolean.valueOf(this.f15042b));
                break;
            default:
                if (!this.f15042b) {
                    C13332c.m16937h((C4758b) this.f15043c, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "GetGDPRDetailsLink", null, null, null, null, null, null, 1008);
                }
                ((InterfaceC25623t0) this.f15044d).setValue(Boolean.TRUE);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C4418j(boolean z10, C4758b c4758b, InterfaceC25623t0 interfaceC25623t0) {
        this.f15042b = z10;
        this.f15043c = c4758b;
        this.f15044d = interfaceC25623t0;
    }
}
