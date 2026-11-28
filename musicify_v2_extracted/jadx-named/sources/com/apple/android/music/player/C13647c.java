package com.apple.android.music.player;

import androidx.lifecycle.AbstractC9187u;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.PlaybackItem;
import kotlin.Unit;
import p196J4.RunnableC2709g4;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25623t0;
import p987z3.C25746y;

/* JADX INFO: renamed from: com.apple.android.music.player.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C13647c implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f47612a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f47613b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f47614c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f47615d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C13647c(String str, C25746y c25746y, PlaybackItem playbackItem) {
        this.f47613b = str;
        this.f47614c = c25746y;
        this.f47615d = (BaseContentItem) playbackItem;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f47612a) {
            case 0:
                C13653e.f47633d.post(new RunnableC2709g4((String) this.f47613b, (C25746y) this.f47614c, (BaseContentItem) this.f47615d));
                return Unit.f64582a;
            default:
                return Boolean.valueOf(((Boolean) ((InterfaceC25623t0) this.f47613b).getValue()).booleanValue() || ((Boolean) ((InterfaceC25623t0) this.f47614c).getValue()).booleanValue() || !((AbstractC9187u.b) ((InterfaceC25623t0) this.f47615d).getValue()).m12827a(AbstractC9187u.b.RESUMED));
        }
    }

    public /* synthetic */ C13647c(InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1, InterfaceC25623t0 interfaceC25623t2) {
        this.f47613b = interfaceC25623t0;
        this.f47614c = interfaceC25623t1;
        this.f47615d = interfaceC25623t2;
    }
}
