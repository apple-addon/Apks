package com.apple.android.music.library3;

import Ck.InterfaceC1032q;
import S.C2076l;
import Sb.F5;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.library3.librarypin.LibraryPinKt;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.library3.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3715v implements p308oi.r<InterfaceC1032q, Boolean, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f44790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LibraryComposeContentFragment f44791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ F5 f44792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f44793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f44794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f44795f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List<MediaEntity> f44796g;

    public C3715v(MediaEntity mediaEntity, LibraryComposeContentFragment libraryComposeContentFragment, F5 f10, p308oi.a aVar, boolean z10, int i10, List list) {
        this.f44790a = mediaEntity;
        this.f44791b = libraryComposeContentFragment;
        this.f44792c = f10;
        this.f44793d = aVar;
        this.f44794e = z10;
        this.f44795f = i10;
        this.f44796g = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.r
    public final Unit invoke(InterfaceC1032q interfaceC1032q, Boolean bool, InterfaceC6988n interfaceC6988n, Integer num) {
        MediaEntity mediaEntity;
        Object c3709s;
        int i10 = 3;
        InterfaceC1032q ReorderableItem = interfaceC1032q;
        bool.getClass();
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(ReorderableItem, "$this$ReorderableItem");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC6988n2.O(ReorderableItem) ? 4 : 2;
        }
        if ((iIntValue & 131) == 130 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            MediaEntity mediaEntity2 = this.f44790a;
            Object[] objArr = {mediaEntity2.getId()};
            interfaceC6988n2.P(703850836);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C3713u.f44786a;
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) L0.d.d(objArr, (p308oi.a) objA, interfaceC6988n2, 48);
            O0.i.a aVar = O0.i.a.f14365a;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            p506z0.J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC = O0.h.c(aVar, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                Nj.K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar2);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            interfaceC6988n2.P(-1354283271);
            boolean zBooleanValue = ((Boolean) interfaceC7000t0.getValue()).booleanValue();
            F5 f10 = this.f44792c;
            LibraryComposeContentFragment libraryComposeContentFragment = this.f44791b;
            if (zBooleanValue) {
                LibraryViewModel libraryViewModel = libraryComposeContentFragment.getLibraryViewModel();
                C3492t0 c3492t0 = libraryComposeContentFragment.f44384M;
                interfaceC6988n2.P(-1354273549);
                boolean zC = interfaceC6988n2.C(libraryComposeContentFragment);
                Object objA2 = interfaceC6988n2.A();
                if (zC || objA2 == c0912a) {
                    objA2 = new Hi.G(libraryComposeContentFragment, 3);
                    interfaceC6988n2.t(objA2);
                }
                p308oi.a aVar3 = (p308oi.a) objA2;
                interfaceC6988n2.J();
                interfaceC6988n2.P(-1354267382);
                boolean zC2 = interfaceC6988n2.C(libraryComposeContentFragment);
                Object objA3 = interfaceC6988n2.A();
                if (zC2 || objA3 == c0912a) {
                    objA3 = new Ri.F(libraryComposeContentFragment, i10);
                    interfaceC6988n2.t(objA3);
                }
                interfaceC6988n2.J();
                com.apple.android.music.ui.modal.O0 o0B = com.apple.android.music.library3.librarypin.k.b(mediaEntity2, libraryViewModel, c3492t0, aVar3, f10, (p308oi.l) objA3, libraryComposeContentFragment, interfaceC6988n2);
                libraryComposeContentFragment = libraryComposeContentFragment;
                interfaceC6988n2 = interfaceC6988n2;
                libraryComposeContentFragment.showModalBottomSheet(o0B);
                interfaceC7000t0.setValue(Boolean.FALSE);
            }
            interfaceC6988n2.J();
            int i11 = LibraryComposeContentFragment.f44381U;
            mediaEntity2.getImageUrl();
            mediaEntity2.getFetchableArtworkToken();
            interfaceC6988n2.P(-1354241168);
            boolean zC3 = interfaceC6988n2.C(mediaEntity2);
            boolean z10 = this.f44794e;
            boolean zC4 = zC3 | interfaceC6988n2.c(z10) | interfaceC6988n2.C(libraryComposeContentFragment);
            int i12 = this.f44795f;
            boolean zE = zC4 | interfaceC6988n2.e(i12);
            List<MediaEntity> list = this.f44796g;
            boolean zC5 = zE | interfaceC6988n2.C(list);
            Object objA4 = interfaceC6988n2.A();
            if (zC5 || objA4 == c0912a) {
                mediaEntity = mediaEntity2;
                c3709s = new C3709s(mediaEntity, z10, libraryComposeContentFragment, i12, list);
                interfaceC6988n2.t(c3709s);
            } else {
                mediaEntity = mediaEntity2;
                c3709s = objA4;
            }
            p308oi.a aVar4 = (p308oi.a) c3709s;
            interfaceC6988n2.J();
            interfaceC6988n2.P(-1354213966);
            boolean zC6 = interfaceC6988n2.C(libraryComposeContentFragment) | interfaceC6988n2.c(z10) | interfaceC6988n2.O(interfaceC7000t0);
            Object objA5 = interfaceC6988n2.A();
            if (zC6 || objA5 == c0912a) {
                objA5 = new C3711t(libraryComposeContentFragment, interfaceC7000t0, z10);
                interfaceC6988n2.t(objA5);
            }
            interfaceC6988n2.J();
            LibraryPinKt.b(ReorderableItem, mediaEntity, this.f44793d, aVar4, (p308oi.a) objA5, z10, f10, interfaceC6988n2, iIntValue & 14);
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
