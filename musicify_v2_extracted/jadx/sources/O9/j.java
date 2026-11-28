package O9;

import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;
import p308oi.p;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14852a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f14853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f14854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f14855d;

    public /* synthetic */ j(p pVar, MediaEntity mediaEntity, boolean z10) {
        this.f14854c = pVar;
        this.f14855d = mediaEntity;
        this.f14853b = z10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f14852a) {
            case 0:
                ((p) this.f14854c).invoke((MediaEntity) this.f14855d, Boolean.valueOf(this.f14853b));
                break;
            default:
                if (!this.f14853b) {
                    com.apple.android.music.metrics.c.h((Q9.b) this.f14854c, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "GetGDPRDetailsLink", null, null, null, null, null, null, 1008);
                }
                ((InterfaceC7000t0) this.f14855d).setValue(Boolean.TRUE);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ j(boolean z10, Q9.b bVar, InterfaceC7000t0 interfaceC7000t0) {
        this.f14853b = z10;
        this.f14854c = bVar;
        this.f14855d = interfaceC7000t0;
    }
}
