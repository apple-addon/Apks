package com.apple.android.music.library3;

import com.apple.android.music.common.C11950t0;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.library3.librarypin.C13013k;
import com.apple.android.music.library3.librarypin.LibraryPinKt;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.p586ui.modal.C15390O0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p064Ck.InterfaceC0710q;
import p168Hi.C1983G;
import p234L0.C3411d;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p375Ri.C5442F;
import p377S.C5605l;
import p389Sb.C5863F5;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21239r;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.library3.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13038v implements InterfaceC21239r<InterfaceC0710q, Boolean, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MediaEntity f46021a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LibraryComposeContentFragment f46022b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5863F5 f46023c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21222a<Unit> f46024d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f46025e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f46026f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ List<MediaEntity> f46027g;

    public C13038v(MediaEntity mediaEntity, LibraryComposeContentFragment libraryComposeContentFragment, C5863F5 c5863f5, InterfaceC21222a interfaceC21222a, boolean z10, int i10, List list) {
        this.f46021a = mediaEntity;
        this.f46022b = libraryComposeContentFragment;
        this.f46023c = c5863f5;
        this.f46024d = interfaceC21222a;
        this.f46025e = z10;
        this.f46026f = i10;
        this.f46027g = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21239r
    public final Unit invoke(InterfaceC0710q interfaceC0710q, Boolean bool, InterfaceC25604n interfaceC25604n, Integer num) {
        MediaEntity mediaEntity;
        Object c13032s;
        int i10 = 3;
        InterfaceC0710q ReorderableItem = interfaceC0710q;
        bool.getClass();
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(ReorderableItem, "$this$ReorderableItem");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC25604n2.mo31809O(ReorderableItem) ? 4 : 2;
        }
        if ((iIntValue & 131) == 130 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            MediaEntity mediaEntity2 = this.f46021a;
            Object[] objArr = {mediaEntity2.getId()};
            interfaceC25604n2.mo31810P(703850836);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C13036u.f46017a;
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) C3411d.m5323d(objArr, (InterfaceC21222a) objMo31795A, interfaceC25604n2, 48);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, interfaceC25604n2);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            if (interfaceC25604n2.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n2.mo31801G();
            if (interfaceC25604n2.mo31817g()) {
                interfaceC25604n2.mo31802H(aVar2);
            } else {
                interfaceC25604n2.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
            interfaceC25604n2.mo31810P(-1354283271);
            boolean zBooleanValue = ((Boolean) interfaceC25623t0.getValue()).booleanValue();
            C5863F5 c5863f5 = this.f46023c;
            LibraryComposeContentFragment libraryComposeContentFragment = this.f46022b;
            if (zBooleanValue) {
                LibraryViewModel libraryViewModel = libraryComposeContentFragment.getLibraryViewModel();
                C11950t0 c11950t0 = libraryComposeContentFragment.f45613M;
                interfaceC25604n2.mo31810P(-1354273549);
                boolean zMo31797C = interfaceC25604n2.mo31797C(libraryComposeContentFragment);
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                if (zMo31797C || objMo31795A2 == c26305a) {
                    objMo31795A2 = new C1983G(libraryComposeContentFragment, 3);
                    interfaceC25604n2.mo31830t(objMo31795A2);
                }
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A2;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(-1354267382);
                boolean zMo31797C2 = interfaceC25604n2.mo31797C(libraryComposeContentFragment);
                Object objMo31795A3 = interfaceC25604n2.mo31795A();
                if (zMo31797C2 || objMo31795A3 == c26305a) {
                    objMo31795A3 = new C5442F(libraryComposeContentFragment, i10);
                    interfaceC25604n2.mo31830t(objMo31795A3);
                }
                interfaceC25604n2.mo31804J();
                C15390O0 c15390o0M16726b = C13013k.m16726b(mediaEntity2, libraryViewModel, c11950t0, interfaceC21222a, c5863f5, (InterfaceC21233l) objMo31795A3, libraryComposeContentFragment, interfaceC25604n2);
                libraryComposeContentFragment = libraryComposeContentFragment;
                interfaceC25604n2 = interfaceC25604n2;
                libraryComposeContentFragment.showModalBottomSheet(c15390o0M16726b);
                interfaceC25623t0.setValue(Boolean.FALSE);
            }
            interfaceC25604n2.mo31804J();
            int i11 = LibraryComposeContentFragment.f45610U;
            mediaEntity2.getImageUrl();
            mediaEntity2.getFetchableArtworkToken();
            interfaceC25604n2.mo31810P(-1354241168);
            boolean zMo31797C3 = interfaceC25604n2.mo31797C(mediaEntity2);
            boolean z10 = this.f46025e;
            boolean zMo31813c = zMo31797C3 | interfaceC25604n2.mo31813c(z10) | interfaceC25604n2.mo31797C(libraryComposeContentFragment);
            int i12 = this.f46026f;
            boolean zMo31815e = zMo31813c | interfaceC25604n2.mo31815e(i12);
            List<MediaEntity> list = this.f46027g;
            boolean zMo31797C4 = zMo31815e | interfaceC25604n2.mo31797C(list);
            Object objMo31795A4 = interfaceC25604n2.mo31795A();
            if (zMo31797C4 || objMo31795A4 == c26305a) {
                mediaEntity = mediaEntity2;
                c13032s = new C13032s(mediaEntity, z10, libraryComposeContentFragment, i12, list);
                interfaceC25604n2.mo31830t(c13032s);
            } else {
                mediaEntity = mediaEntity2;
                c13032s = objMo31795A4;
            }
            InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) c13032s;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(-1354213966);
            boolean zMo31797C5 = interfaceC25604n2.mo31797C(libraryComposeContentFragment) | interfaceC25604n2.mo31813c(z10) | interfaceC25604n2.mo31809O(interfaceC25623t0);
            Object objMo31795A5 = interfaceC25604n2.mo31795A();
            if (zMo31797C5 || objMo31795A5 == c26305a) {
                objMo31795A5 = new C13034t(libraryComposeContentFragment, interfaceC25623t0, z10);
                interfaceC25604n2.mo31830t(objMo31795A5);
            }
            interfaceC25604n2.mo31804J();
            LibraryPinKt.m16712b(ReorderableItem, mediaEntity, this.f46024d, interfaceC21222a2, (InterfaceC21222a) objMo31795A5, z10, c5863f5, interfaceC25604n2, iIntValue & 14);
            interfaceC25604n2.mo31831u();
        }
        return Unit.f64582a;
    }
}
