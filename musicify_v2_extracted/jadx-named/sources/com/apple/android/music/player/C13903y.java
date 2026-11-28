package com.apple.android.music.player;

import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p388Sa.C5775L;
import p432Ud.C6755c;
import p803oi.InterfaceC21233l;
import p829q8.AbstractC22569o9;
import p837qi.C22829a;
import p920w0.C23953M4;
import p921w1.C24249H;
import p921w1.C24260a;
import p921w1.C24275p;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: com.apple.android.music.player.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C13903y implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f48442a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f48443b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f48444c;

    public /* synthetic */ C13903y(int i10, Object obj, boolean z10) {
        this.f48442a = i10;
        this.f48443b = z10;
        this.f48444c = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f48442a) {
            case 0:
                C6755c flexLine = (C6755c) obj;
                C19981l.m26525g(flexLine, "flexLine");
                return Boolean.valueOf(!this.f48443b || ((AbstractC22569o9) this.f48444c).f74837Y.getChildAt(flexLine.f22931o).findViewById(R.id.lyrics_translation_line) == null);
            default:
                InterfaceC24253L interfaceC24253L = (InterfaceC24253L) obj;
                if (!this.f48443b) {
                    C24249H.m30461a(interfaceC24253L);
                }
                C23953M4 c23953m4 = (C23953M4) this.f48444c;
                C24249H.m30476p(String.valueOf(C22829a.m29134b(c23953m4.f80164d.mo31756a() * 100) / 100.0f), interfaceC24253L);
                interfaceC24253L.mo11527d(C24275p.f81986i, new C24260a(null, new C5775L(c23953m4, 9)));
                return Unit.f64582a;
        }
    }
}
