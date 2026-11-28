package com.apple.android.music.collection2.fragment;

import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p029B7.C0257b;
import p029B7.C0260e;
import p029B7.InterfaceC0256a;
import p029B7.InterfaceC0259d;
import p112F3.C1255m;
import p294O0.InterfaceC4280i;
import p368Rb.C5058d;
import p377S.C5540J0;
import p377S.C5550O0;
import p763m7.C20588g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21240s;
import p880t7.C23292b;
import p912v7.C23681F;
import p912v7.C23701p;
import p912v7.C23704s;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.collection2.fragment.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11208r implements InterfaceC21240s<InterfaceC4280i, Boolean, InterfaceC21222a<? extends C23292b>, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0260e f40979a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AlbumPageFragment f40980b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC0259d f40981c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C20704w f40982d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C5058d f40983e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C23681F f40984f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ boolean f40985g;

    public C11208r(C0260e c0260e, AlbumPageFragment albumPageFragment, InterfaceC0259d interfaceC0259d, C20704w c20704w, C5058d c5058d, C23681F c23681f, boolean z10) {
        this.f40979a = c0260e;
        this.f40980b = albumPageFragment;
        this.f40981c = interfaceC0259d;
        this.f40982d = c20704w;
        this.f40983e = c5058d;
        this.f40984f = c23681f;
        this.f40985g = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21240s
    /* JADX INFO: renamed from: k */
    public final Unit mo3070k(InterfaceC4280i interfaceC4280i, Boolean bool, InterfaceC21222a<? extends C23292b> interfaceC21222a, InterfaceC25604n interfaceC25604n, Integer num) {
        int i10;
        InterfaceC4280i artworkModifier = interfaceC4280i;
        boolean zBooleanValue = bool.booleanValue();
        InterfaceC21222a<? extends C23292b> scrollEffect = interfaceC21222a;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(artworkModifier, "artworkModifier");
        C19981l.m26525g(scrollEffect, "scrollEffect");
        if ((iIntValue & 6) == 0) {
            i10 = (interfaceC25604n2.mo31809O(artworkModifier) ? 4 : 2) | iIntValue;
        } else {
            i10 = iIntValue;
        }
        if ((iIntValue & 48) == 0) {
            i10 |= interfaceC25604n2.mo31813c(zBooleanValue) ? 32 : 16;
        }
        if ((iIntValue & C13449BR.showDescription) == 0) {
            i10 |= interfaceC25604n2.mo31797C(scrollEffect) ? 256 : 128;
        }
        if ((i10 & 1171) == 1170 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C0257b c0257b = (C0257b) this.f40979a.f924c.getValue();
            if (c0257b != null) {
                int i11 = i10;
                C20704w c20704w = this.f40982d;
                InterfaceC0256a interfaceC0256a = c0257b.f907a;
                InterfaceC0259d interfaceC0259d = this.f40981c;
                AlbumPageFragment albumPageFragment = this.f40980b;
                if (zBooleanValue) {
                    interfaceC25604n2.mo31810P(-488741563);
                    InterfaceC4280i interfaceC4280iM19296b = ExtensionsKt.m19296b(artworkModifier, "com.apple.android.music:id/collection_header_image_view", interfaceC25604n2);
                    int i12 = AlbumPageFragment.f40849k;
                    Album data = albumPageFragment.m15607y1().getData();
                    C23701p.m30062g(interfaceC0256a, scrollEffect, c20704w, interfaceC4280iM19296b, data != null ? data.getId() : null, interfaceC0259d != null ? interfaceC0259d.getTitle() : null, null, interfaceC25604n2, (i11 >> 3) & 112);
                    interfaceC25604n2.mo31804J();
                } else {
                    interfaceC25604n2.mo31810P(-488087587);
                    C5058d c5058d = this.f40983e;
                    long jM2189c = C1255m.m2189c(C20588g.m27137a(C1255m.m2187L(c5058d.f17208b), c5058d.f17207a));
                    InterfaceC4280i interfaceC4280iM19296b2 = ExtensionsKt.m19296b(artworkModifier, "com.apple.android.music:id/collection_header_image_view", interfaceC25604n2);
                    C23704s c23704s = this.f40984f.f79201k;
                    InterfaceC4280i interfaceC4280iM8136a = C5540J0.m8136a(C5550O0.m8150h(interfaceC4280iM19296b2, c23704s.f79291a, 0.0f, 2), 1.0f, false);
                    float f10 = 25;
                    boolean z10 = !this.f40985g;
                    int i13 = AlbumPageFragment.f40849k;
                    Album data2 = albumPageFragment.m15607y1().getData();
                    C23701p.m30061f(interfaceC4280iM8136a, interfaceC0256a, f10, c23704s.f79293c, jM2189c, scrollEffect, c20704w, z10, data2 != null ? data2.getId() : null, interfaceC0259d != null ? interfaceC0259d.getTitle() : null, null, interfaceC25604n2, ((i11 << 9) & 458752) | C13449BR.showDescription);
                    interfaceC25604n2.mo31804J();
                }
            }
        }
        return Unit.f64582a;
    }
}
