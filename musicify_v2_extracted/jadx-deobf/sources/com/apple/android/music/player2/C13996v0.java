package com.apple.android.music.player2;

import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p150H.InterfaceC1817m;
import p295O1.C4303q;
import p803oi.InterfaceC21239r;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.player2.v0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13996v0 implements InterfaceC21239r<InterfaceC1817m, Boolean, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f48764a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FullScreenVideoViewModel f48765b;

    public C13996v0(long j10, FullScreenVideoViewModel fullScreenVideoViewModel) {
        this.f48764a = j10;
        this.f48765b = fullScreenVideoViewModel;
    }

    @Override // p803oi.InterfaceC21239r
    public final Unit invoke(InterfaceC1817m interfaceC1817m, Boolean bool, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC1817m AnimatedContent = interfaceC1817m;
        boolean zBooleanValue = bool.booleanValue();
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num.intValue();
        C19981l.m26525g(AnimatedContent, "$this$AnimatedContent");
        if (zBooleanValue) {
            interfaceC25604n2.mo31810P(-586393834);
            float f10 = C13935H.f48542a;
            C13934G.m17541a(null, R.drawable.ic_video_player_volume_muted, C13935H.m17544a(C13981o.f48729a, 0.0f, this.f48764a, 0L, interfaceC25604n2, 58), null, false, C4303q.m6520s(interfaceC25604n2, R.string.ax_video_player_muted), interfaceC25604n2, 48, 25);
            interfaceC25604n2.mo31804J();
        } else {
            interfaceC25604n2.mo31810P(-585964577);
            int volumeVectorResId = this.f48765b.getVolumeVectorResId();
            float f11 = C13935H.f48542a;
            C13934G.m17541a(null, volumeVectorResId, C13935H.m17544a(C13981o.f48730b, 0.0f, this.f48764a, 0L, interfaceC25604n2, 58), null, false, C4303q.m6520s(interfaceC25604n2, R.string.ax_video_player_volume), interfaceC25604n2, 0, 25);
            interfaceC25604n2.mo31804J();
        }
        return Unit.f64582a;
    }
}
