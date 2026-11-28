package com.apple.android.music.player2;

import H.InterfaceC1175m;
import com.apple.android.music.R;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A implements p308oi.r<InterfaceC1175m, Boolean, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H.a f47184a;

    public A(H.a aVar) {
        this.f47184a = aVar;
    }

    @Override // p308oi.r
    public final Unit invoke(InterfaceC1175m interfaceC1175m, Boolean bool, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC1175m AnimatedContent = interfaceC1175m;
        boolean zBooleanValue = bool.booleanValue();
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        kotlin.jvm.internal.l.g(AnimatedContent, "$this$AnimatedContent");
        H.a aVar = this.f47184a;
        if (zBooleanValue) {
            interfaceC6988n2.P(-318444007);
            G.a(null, R.drawable.ic_video_player_pause, aVar, null, false, O1.q.s(interfaceC6988n2, R.string.ax_video_player_pause), interfaceC6988n2, 48, 25);
            interfaceC6988n2.J();
        } else {
            interfaceC6988n2.P(-318204997);
            G.a(null, R.drawable.ic_video_player_play, aVar, null, false, O1.q.s(interfaceC6988n2, R.string.ax_video_player_play), interfaceC6988n2, 48, 25);
            interfaceC6988n2.J();
        }
        return Unit.f62964a;
    }
}
