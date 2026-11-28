package com.apple.android.music.profiles2;

import D0.g;
import Gj.f;
import N5.Y;
import O0.i;
import Rb.C1874c;
import Sb.C2189f1;
import Sb.E1;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.g0;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.model.EditorialImageType;
import com.apple.android.music.social.fragments.onboarding.v;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import p020ai.n;
import p020ai.t;
import p242la.B;
import p242la.C5319a;
import p242la.C5328d;
import p242la.E;
import p242la.m2;
import p268mh.C5525w;
import p308oi.l;
import p308oi.p;
import p506z0.F;
import p506z0.InterfaceC6988n;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArtistViewModel f47941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C5328d f47942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.b f47943c;

    public a(ArtistViewModel artistViewModel, C5328d c5328d, com.apple.android.music.collection.mediaapi.controller.b bVar) {
        this.f47941a = artistViewModel;
        this.f47942b = c5328d;
        this.f47943c = bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        Artwork artwork;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            ArtistViewModel artistViewModel = this.f47941a;
            d dVar = (d) p333q3.b.c(artistViewModel.getUiStateFlow(), interfaceC6988n2).getValue();
            if (dVar instanceof d.b) {
                interfaceC6988n2.P(531797377);
                E1.a(ExtensionsKt.b(i.a.f14365a, "artist_details_loading_state", interfaceC6988n2), interfaceC6988n2, 0, 0);
                interfaceC6988n2.J();
            } else {
                if (dVar instanceof d.a) {
                    interfaceC6988n2.P(532071231);
                    C2189f1.d(((d.a) dVar).f47951a, null, interfaceC6988n2, 0, 2);
                    interfaceC6988n2.J();
                } else {
                    boolean z10 = dVar instanceof d.c;
                    InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                    C5328d c5328d = this.f47942b;
                    if (z10) {
                        interfaceC6988n2.P(532287673);
                        List<Error> list = ((d.c) dVar).f47953a;
                        interfaceC6988n2.P(-1091204262);
                        boolean zO = interfaceC6988n2.O(c5328d);
                        Object objA = interfaceC6988n2.A();
                        if (zO || objA == c0912a) {
                            objA = new Y(c5328d, 9);
                            interfaceC6988n2.t(objA);
                        }
                        interfaceC6988n2.J();
                        C2189f1.d(list, (p308oi.a) objA, interfaceC6988n2, 0, 0);
                        interfaceC6988n2.J();
                    } else {
                        if (!(dVar instanceof d.C0559d)) {
                            interfaceC6988n2.P(-1091215913);
                            interfaceC6988n2.J();
                            throw new n();
                        }
                        interfaceC6988n2.P(532869295);
                        MediaEntity mediaEntity = ((d.C0559d) dVar).f47958e;
                        com.apple.android.music.collection.mediaapi.controller.b bVar = this.f47943c;
                        com.apple.android.music.collection.mediaapi.controller.b.a aVarS = bVar.s(mediaEntity);
                        String url = (aVarS == null || (artwork = aVarS.f38576a) == null) ? null : artwork.getUrl();
                        m2 m2Var = new m2(url, aVarS != null ? aVarS.f38578c : null);
                        String id2 = mediaEntity.getId();
                        Long persistentId = mediaEntity.getPersistentId();
                        interfaceC6988n2.P(-1091175612);
                        boolean zC = interfaceC6988n2.C(bVar) | interfaceC6988n2.C(mediaEntity) | interfaceC6988n2.C(artistViewModel);
                        Object objA2 = interfaceC6988n2.A();
                        if (zC || objA2 == c0912a) {
                            objA2 = new B(bVar, mediaEntity, artistViewModel, null);
                            interfaceC6988n2.t(objA2);
                        }
                        interfaceC6988n2.J();
                        V.e(id2, persistentId, url, (p) objA2, interfaceC6988n2);
                        String id3 = mediaEntity.getId();
                        interfaceC6988n2.P(-1091169018);
                        boolean zO2 = interfaceC6988n2.O(c5328d);
                        Object objA3 = interfaceC6988n2.A();
                        if (zO2 || objA3 == c0912a) {
                            objA3 = new g(c5328d, 8);
                            interfaceC6988n2.t(objA3);
                        }
                        interfaceC6988n2.J();
                        V.c(id3, (l) objA3, interfaceC6988n2);
                        C5319a c5319a = (C5319a) p333q3.b.c(artistViewModel.getArtworkColorSchemeState(), interfaceC6988n2).getValue();
                        if (c5319a == null) {
                            interfaceC6988n2.J();
                        } else {
                            String id4 = mediaEntity.getId();
                            Long persistentId2 = mediaEntity.getPersistentId();
                            Attributes attributes = mediaEntity.getAttributes();
                            Map<String, Artwork> editorialArtwork = attributes != null ? attributes.getEditorialArtwork() : null;
                            Attributes attributes2 = mediaEntity.getAttributes();
                            Artwork hero = attributes2 != null ? attributes2.getHero() : null;
                            interfaceC6988n2.P(-1091158846);
                            boolean zO3 = interfaceC6988n2.O(id4) | interfaceC6988n2.O(persistentId2) | interfaceC6988n2.O(editorialArtwork) | interfaceC6988n2.O(hero);
                            Object objA4 = interfaceC6988n2.A();
                            if (zO3 || objA4 == c0912a) {
                                t tVar = p223ka.d.f62653a;
                                Artwork artworkB = ka.d.a.b(mediaEntity, EditorialImageType.ARTIST_LOGO);
                                String url2 = artworkB != null ? artworkB.getUrl() : null;
                                interfaceC6988n2.t(url2);
                                objA4 = url2;
                            }
                            String str = (String) objA4;
                            interfaceC6988n2.J();
                            C5525w c5525wM = f.m(interfaceC6988n2);
                            C5525w c5525wM2 = f.m(interfaceC6988n2);
                            g0 g0VarA = p393t3.a.a(interfaceC6988n2);
                            if (g0VarA == null) {
                                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                            }
                            FloatingElementsViewModel floatingElementsViewModel = (FloatingElementsViewModel) p393t3.b.a(G.f62970a.b(FloatingElementsViewModel.class), g0VarA, g0VarA instanceof InterfaceC2919q ? ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b, interfaceC6988n2);
                            interfaceC6988n2.P(-1091141636);
                            boolean zC2 = interfaceC6988n2.C(floatingElementsViewModel) | interfaceC6988n2.C(c5319a) | interfaceC6988n2.O(c5328d);
                            Object objA5 = interfaceC6988n2.A();
                            if (zC2 || objA5 == c0912a) {
                                objA5 = new v(floatingElementsViewModel, c5319a, c5328d, 2);
                                interfaceC6988n2.t(objA5);
                            }
                            interfaceC6988n2.J();
                            V.c(c5319a, (l) objA5, interfaceC6988n2);
                            F.a(Rb.n.l.b(C1874c.c(c5319a, interfaceC6988n2)), H0.i.c(-484006291, true, new E(c5525wM, c5319a, this.f47942b, mediaEntity, c5525wM2, this.f47943c, url, aVarS, this.f47941a, m2Var, str), interfaceC6988n2), interfaceC6988n2, 56);
                            interfaceC6988n2.J();
                        }
                    }
                }
            }
        }
        return Unit.f62964a;
    }
}
