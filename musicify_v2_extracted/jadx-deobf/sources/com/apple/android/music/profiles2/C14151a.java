package com.apple.android.music.profiles2;

import ai.C8537n;
import ai.C8543t;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.model.EditorialImageType;
import com.apple.android.music.social.fragments.onboarding.C15207v;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import la.C20141B;
import la.C20150E;
import la.C20215a;
import la.C20227d;
import la.C20266m2;
import mh.C20704w;
import p066D0.C0737g;
import p149Gj.C1715f;
import p151H0.C1853i;
import p279N5.C3869Y;
import p294O0.InterfaceC4280i;
import p368Rb.C5057c;
import p368Rb.C5068n;
import p389Sb.C5852E1;
import p389Sb.C6045f1;
import p733ka.C19876d;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p824q3.C21844b;
import p865s3.AbstractC23015a;
import p876t3.C23264a;
import p876t3.C23265b;
import p984z0.C25520F;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.profiles2.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C14151a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ArtistViewModel f49231a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C20227d f49232b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C10746b f49233c;

    public C14151a(ArtistViewModel artistViewModel, C20227d c20227d, C10746b c10746b) {
        this.f49231a = artistViewModel;
        this.f49232b = c20227d;
        this.f49233c = c10746b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        Artwork artwork;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            ArtistViewModel artistViewModel = this.f49231a;
            AbstractC14154d abstractC14154d = (AbstractC14154d) C21844b.m28510c(artistViewModel.getUiStateFlow(), interfaceC25604n2).getValue();
            if (abstractC14154d instanceof AbstractC14154d.b) {
                interfaceC25604n2.mo31810P(531797377);
                C5852E1.m8325a(ExtensionsKt.m19296b(InterfaceC4280i.a.f14547a, "artist_details_loading_state", interfaceC25604n2), interfaceC25604n2, 0, 0);
                interfaceC25604n2.mo31804J();
            } else {
                if (abstractC14154d instanceof AbstractC14154d.a) {
                    interfaceC25604n2.mo31810P(532071231);
                    C6045f1.m8398d(((AbstractC14154d.a) abstractC14154d).f49241a, null, interfaceC25604n2, 0, 2);
                    interfaceC25604n2.mo31804J();
                } else {
                    boolean z10 = abstractC14154d instanceof AbstractC14154d.c;
                    InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                    C20227d c20227d = this.f49232b;
                    if (z10) {
                        interfaceC25604n2.mo31810P(532287673);
                        List<Error> list = ((AbstractC14154d.c) abstractC14154d).f49243a;
                        interfaceC25604n2.mo31810P(-1091204262);
                        boolean zMo31809O = interfaceC25604n2.mo31809O(c20227d);
                        Object objMo31795A = interfaceC25604n2.mo31795A();
                        if (zMo31809O || objMo31795A == c26305a) {
                            objMo31795A = new C3869Y(c20227d, 9);
                            interfaceC25604n2.mo31830t(objMo31795A);
                        }
                        interfaceC25604n2.mo31804J();
                        C6045f1.m8398d(list, (InterfaceC21222a) objMo31795A, interfaceC25604n2, 0, 0);
                        interfaceC25604n2.mo31804J();
                    } else {
                        if (!(abstractC14154d instanceof AbstractC14154d.d)) {
                            interfaceC25604n2.mo31810P(-1091215913);
                            interfaceC25604n2.mo31804J();
                            throw new C8537n();
                        }
                        interfaceC25604n2.mo31810P(532869295);
                        MediaEntity mediaEntity = ((AbstractC14154d.d) abstractC14154d).f49248e;
                        C10746b c10746b = this.f49233c;
                        C10746b.a aVarM15429s = c10746b.m15429s(mediaEntity);
                        String url = (aVarM15429s == null || (artwork = aVarM15429s.f39745a) == null) ? null : artwork.getUrl();
                        C20266m2 c20266m2 = new C20266m2(url, aVarM15429s != null ? aVarM15429s.f39747c : null);
                        String id2 = mediaEntity.getId();
                        Long persistentId = mediaEntity.getPersistentId();
                        interfaceC25604n2.mo31810P(-1091175612);
                        boolean zMo31797C = interfaceC25604n2.mo31797C(c10746b) | interfaceC25604n2.mo31797C(mediaEntity) | interfaceC25604n2.mo31797C(artistViewModel);
                        Object objMo31795A2 = interfaceC25604n2.mo31795A();
                        if (zMo31797C || objMo31795A2 == c26305a) {
                            objMo31795A2 = new C20141B(c10746b, mediaEntity, artistViewModel, null);
                            interfaceC25604n2.mo31830t(objMo31795A2);
                        }
                        interfaceC25604n2.mo31804J();
                        C25555V.m31752e(id2, persistentId, url, (InterfaceC21237p) objMo31795A2, interfaceC25604n2);
                        String id3 = mediaEntity.getId();
                        interfaceC25604n2.mo31810P(-1091169018);
                        boolean zMo31809O2 = interfaceC25604n2.mo31809O(c20227d);
                        Object objMo31795A3 = interfaceC25604n2.mo31795A();
                        if (zMo31809O2 || objMo31795A3 == c26305a) {
                            objMo31795A3 = new C0737g(c20227d, 8);
                            interfaceC25604n2.mo31830t(objMo31795A3);
                        }
                        interfaceC25604n2.mo31804J();
                        C25555V.m31750c(id3, (InterfaceC21233l) objMo31795A3, interfaceC25604n2);
                        C20215a c20215a = (C20215a) C21844b.m28510c(artistViewModel.getArtworkColorSchemeState(), interfaceC25604n2).getValue();
                        if (c20215a == null) {
                            interfaceC25604n2.mo31804J();
                        } else {
                            String id4 = mediaEntity.getId();
                            Long persistentId2 = mediaEntity.getPersistentId();
                            Attributes attributes = mediaEntity.getAttributes();
                            Map<String, Artwork> editorialArtwork = attributes != null ? attributes.getEditorialArtwork() : null;
                            Attributes attributes2 = mediaEntity.getAttributes();
                            Artwork hero = attributes2 != null ? attributes2.getHero() : null;
                            interfaceC25604n2.mo31810P(-1091158846);
                            boolean zMo31809O3 = interfaceC25604n2.mo31809O(id4) | interfaceC25604n2.mo31809O(persistentId2) | interfaceC25604n2.mo31809O(editorialArtwork) | interfaceC25604n2.mo31809O(hero);
                            Object objMo31795A4 = interfaceC25604n2.mo31795A();
                            if (zMo31809O3 || objMo31795A4 == c26305a) {
                                C8543t c8543t = C19876d.f64268a;
                                Artwork artworkM26334b = C19876d.a.m26334b(mediaEntity, EditorialImageType.ARTIST_LOGO);
                                String url2 = artworkM26334b != null ? artworkM26334b.getUrl() : null;
                                interfaceC25604n2.mo31830t(url2);
                                objMo31795A4 = url2;
                            }
                            String str = (String) objMo31795A4;
                            interfaceC25604n2.mo31804J();
                            C20704w c20704wM2927m = C1715f.m2927m(interfaceC25604n2);
                            C20704w c20704wM2927m2 = C1715f.m2927m(interfaceC25604n2);
                            InterfaceC9169g0 interfaceC9169g0M29555a = C23264a.m29555a(interfaceC25604n2);
                            if (interfaceC9169g0M29555a == null) {
                                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                            }
                            FloatingElementsViewModel floatingElementsViewModel = (FloatingElementsViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(FloatingElementsViewModel.class), interfaceC9169g0M29555a, interfaceC9169g0M29555a instanceof InterfaceC9183q ? ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b, interfaceC25604n2);
                            interfaceC25604n2.mo31810P(-1091141636);
                            boolean zMo31797C2 = interfaceC25604n2.mo31797C(floatingElementsViewModel) | interfaceC25604n2.mo31797C(c20215a) | interfaceC25604n2.mo31809O(c20227d);
                            Object objMo31795A5 = interfaceC25604n2.mo31795A();
                            if (zMo31797C2 || objMo31795A5 == c26305a) {
                                objMo31795A5 = new C15207v(floatingElementsViewModel, c20215a, c20227d, 2);
                                interfaceC25604n2.mo31830t(objMo31795A5);
                            }
                            interfaceC25604n2.mo31804J();
                            C25555V.m31750c(c20215a, (InterfaceC21233l) objMo31795A5, interfaceC25604n2);
                            C25520F.m31681a(C5068n.f17233l.mo31680b(C5057c.m7360c(c20215a, interfaceC25604n2)), C1853i.m3073c(-484006291, true, new C20150E(c20704wM2927m, c20215a, this.f49232b, mediaEntity, c20704wM2927m2, this.f49233c, url, aVarM15429s, this.f49231a, c20266m2, str), interfaceC25604n2), interfaceC25604n2, 56);
                            interfaceC25604n2.mo31804J();
                        }
                    }
                }
            }
        }
        return Unit.f64582a;
    }
}
