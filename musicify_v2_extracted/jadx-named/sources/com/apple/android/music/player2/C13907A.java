package com.apple.android.music.player2;

import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p150H.InterfaceC1817m;
import p295O1.C4303q;
import p803oi.InterfaceC21239r;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.player2.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13907A implements InterfaceC21239r<InterfaceC1817m, Boolean, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C13935H.a f48464a;

    public C13907A(C13935H.a aVar) {
        this.f48464a = aVar;
    }

    @Override // p803oi.InterfaceC21239r
    public final Unit invoke(InterfaceC1817m interfaceC1817m, Boolean bool, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC1817m AnimatedContent = interfaceC1817m;
        boolean zBooleanValue = bool.booleanValue();
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num.intValue();
        C19981l.m26525g(AnimatedContent, "$this$AnimatedContent");
        C13935H.a aVar = this.f48464a;
        if (zBooleanValue) {
            interfaceC25604n2.mo31810P(-318444007);
            C13934G.m17541a(null, R.drawable.ic_video_player_pause, aVar, null, false, C4303q.m6520s(interfaceC25604n2, R.string.ax_video_player_pause), interfaceC25604n2, 48, 25);
            interfaceC25604n2.mo31804J();
        } else {
            interfaceC25604n2.mo31810P(-318204997);
            C13934G.m17541a(null, R.drawable.ic_video_player_play, aVar, null, false, C4303q.m6520s(interfaceC25604n2, R.string.ax_video_player_play), interfaceC25604n2, 48, 25);
            interfaceC25604n2.mo31804J();
        }
        return Unit.f64582a;
    }
}
