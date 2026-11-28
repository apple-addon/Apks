package com.apple.android.music.collection2.fragment;

import Rb.C1875d;
import S.J0;
import S.O0;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import p268mh.C5525w;
import p435v7.F;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class r implements p308oi.s<O0.i, Boolean, p308oi.a<? extends p397t7.b>, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B7.e f39799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AlbumPageFragment f39800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B7.d f39801c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C5525w f39802d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1875d f39803e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ F f39804f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f39805g;

    public r(B7.e eVar, AlbumPageFragment albumPageFragment, B7.d dVar, C5525w c5525w, C1875d c1875d, F f10, boolean z10) {
        this.f39799a = eVar;
        this.f39800b = albumPageFragment;
        this.f39801c = dVar;
        this.f39802d = c5525w;
        this.f39803e = c1875d;
        this.f39804f = f10;
        this.f39805g = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.s
    public final Unit k(O0.i iVar, Boolean bool, p308oi.a<? extends p397t7.b> aVar, InterfaceC6988n interfaceC6988n, Integer num) {
        int i10;
        O0.i artworkModifier = iVar;
        boolean zBooleanValue = bool.booleanValue();
        p308oi.a<? extends p397t7.b> scrollEffect = aVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(artworkModifier, "artworkModifier");
        kotlin.jvm.internal.l.g(scrollEffect, "scrollEffect");
        if ((iIntValue & 6) == 0) {
            i10 = (interfaceC6988n2.O(artworkModifier) ? 4 : 2) | iIntValue;
        } else {
            i10 = iIntValue;
        }
        if ((iIntValue & 48) == 0) {
            i10 |= interfaceC6988n2.c(zBooleanValue) ? 32 : 16;
        }
        if ((iIntValue & BR.showDescription) == 0) {
            i10 |= interfaceC6988n2.C(scrollEffect) ? 256 : 128;
        }
        if ((i10 & 1171) == 1170 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            B7.b bVar = (B7.b) this.f39799a.f942c.getValue();
            if (bVar != null) {
                int i11 = i10;
                C5525w c5525w = this.f39802d;
                B7.a aVar2 = bVar.f925a;
                B7.d dVar = this.f39801c;
                AlbumPageFragment albumPageFragment = this.f39800b;
                if (zBooleanValue) {
                    interfaceC6988n2.P(-488741563);
                    O0.i iVarB = ExtensionsKt.b(artworkModifier, "com.apple.android.music:id/collection_header_image_view", interfaceC6988n2);
                    int i12 = AlbumPageFragment.f39671k;
                    Album data = albumPageFragment.y1().getData();
                    p435v7.p.g(aVar2, scrollEffect, c5525w, iVarB, data != null ? data.getId() : null, dVar != null ? dVar.getTitle() : null, null, interfaceC6988n2, (i11 >> 3) & 112);
                    interfaceC6988n2.J();
                } else {
                    interfaceC6988n2.P(-488087587);
                    C1875d c1875d = this.f39803e;
                    long jC = F3.m.c(p258m7.g.a(F3.m.L(c1875d.f16992b), c1875d.f16991a));
                    O0.i iVarB2 = ExtensionsKt.b(artworkModifier, "com.apple.android.music:id/collection_header_image_view", interfaceC6988n2);
                    p435v7.s sVar = this.f39804f.f77444k;
                    O0.i iVarA = J0.a(O0.h(iVarB2, sVar.f77532a, 0.0f, 2), 1.0f, false);
                    float f10 = 25;
                    boolean z10 = !this.f39805g;
                    int i13 = AlbumPageFragment.f39671k;
                    Album data2 = albumPageFragment.y1().getData();
                    p435v7.p.f(iVarA, aVar2, f10, sVar.f77534c, jC, scrollEffect, c5525w, z10, data2 != null ? data2.getId() : null, dVar != null ? dVar.getTitle() : null, null, interfaceC6988n2, ((i11 << 9) & 458752) | BR.showDescription);
                    interfaceC6988n2.J();
                }
            }
        }
        return Unit.f62964a;
    }
}
