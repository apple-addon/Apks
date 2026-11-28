package com.apple.android.music.player2;

import H.InterfaceC1175m;
import com.apple.android.music.R;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class v0 implements p308oi.r<InterfaceC1175m, Boolean, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f47477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FullScreenVideoViewModel f47478b;

    public v0(long j10, FullScreenVideoViewModel fullScreenVideoViewModel) {
        this.f47477a = j10;
        this.f47478b = fullScreenVideoViewModel;
    }

    @Override // p308oi.r
    public final Unit invoke(InterfaceC1175m interfaceC1175m, Boolean bool, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC1175m AnimatedContent = interfaceC1175m;
        boolean zBooleanValue = bool.booleanValue();
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        kotlin.jvm.internal.l.g(AnimatedContent, "$this$AnimatedContent");
        if (zBooleanValue) {
            interfaceC6988n2.P(-586393834);
            float f10 = H.f47262a;
            G.a(null, R.drawable.ic_video_player_volume_muted, H.a(C3998o.f47443a, 0.0f, this.f47477a, 0L, interfaceC6988n2, 58), null, false, O1.q.s(interfaceC6988n2, R.string.ax_video_player_muted), interfaceC6988n2, 48, 25);
            interfaceC6988n2.J();
        } else {
            interfaceC6988n2.P(-585964577);
            int volumeVectorResId = this.f47478b.getVolumeVectorResId();
            float f11 = H.f47262a;
            G.a(null, volumeVectorResId, H.a(C3998o.f47444b, 0.0f, this.f47477a, 0L, interfaceC6988n2, 58), null, false, O1.q.s(interfaceC6988n2, R.string.ax_video_player_volume), interfaceC6988n2, 0, 25);
            interfaceC6988n2.J();
        }
        return Unit.f62964a;
    }
}
