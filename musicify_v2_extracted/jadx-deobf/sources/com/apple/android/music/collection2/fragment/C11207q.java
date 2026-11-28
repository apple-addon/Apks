package com.apple.android.music.collection2.fragment;

import com.apple.android.music.collection.mediaapi.viewmodel.C11148b;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import mh.C20704w;
import p029B7.C0258c;
import p803oi.InterfaceC21237p;
import p912v7.C23681F;
import p912v7.C23703r;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.collection2.fragment.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11207q implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23681F f40975a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0258c f40976b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C20704w f40977c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC25623t0 f40978d;

    public C11207q(C23681F c23681f, C0258c c0258c, C20704w c20704w, InterfaceC25623t0 interfaceC25623t0) {
        this.f40975a = c23681f;
        this.f40976b = c0258c;
        this.f40977c = c20704w;
        this.f40978d = interfaceC25623t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            int i10 = AlbumPageFragment.f40849k;
            C11148b c11148b = (C11148b) this.f40978d.getValue();
            C23703r.m30064a(this.f40975a, c11148b, this.f40976b, this.f40977c, interfaceC25604n2, C13449BR.showDescription);
        }
        return Unit.f64582a;
    }
}
