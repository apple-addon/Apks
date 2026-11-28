package com.apple.android.music.library.fragments;

import C3.C0993k;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2100x0;
import S.O0;
import S.Y0;
import U.InterfaceC2404d;
import V0.C2558y;
import androidx.lifecycle.InterfaceC2919q;
import com.apple.android.music.R;
import com.apple.android.music.library.LibraryDetailsViewModel;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p312p1.C5675o0;
import p446w0.R1;
import p446w0.S5;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3627j implements p308oi.r<InterfaceC2404d, Integer, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Integer[] f44017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Aa.l f44018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f44019c;

    public C3627j(Integer[] numArr, Aa.l lVar, int i10) {
        this.f44017a = numArr;
        this.f44018b = lVar;
        this.f44019c = i10;
    }

    @Override // p308oi.r
    public final Unit invoke(InterfaceC2404d interfaceC2404d, Integer num, InterfaceC6988n interfaceC6988n, Integer num2) {
        String strB;
        InterfaceC2404d items = interfaceC2404d;
        int iIntValue = num.intValue();
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue2 = num2.intValue();
        kotlin.jvm.internal.l.g(items, "$this$items");
        if ((iIntValue2 & 48) == 0) {
            iIntValue2 |= interfaceC6988n2.e(iIntValue) ? 32 : 16;
        }
        if ((iIntValue2 & BR.footerAction) == 144 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            androidx.lifecycle.g0 g0VarA = p393t3.a.a(interfaceC6988n2);
            if (g0VarA == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            LibraryDetailsViewModel libraryDetailsViewModel = (LibraryDetailsViewModel) p393t3.b.a(kotlin.jvm.internal.G.f62970a.b(LibraryDetailsViewModel.class), g0VarA, g0VarA instanceof InterfaceC2919q ? ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b, interfaceC6988n2);
            final int iIntValue3 = this.f44017a[iIntValue].intValue();
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarF = C2062f1.f(C2062f1.e(aVar, 1.0f), com.apple.android.music.ui.modal.H.f50681b);
            interfaceC6988n2.P(-455000571);
            final Aa.l lVar = this.f44018b;
            boolean zO = interfaceC6988n2.O(lVar) | interfaceC6988n2.e(iIntValue3);
            Object objA = interfaceC6988n2.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = new p308oi.a() { // from class: com.apple.android.music.library.fragments.i
                    @Override // p308oi.a
                    public final Object invoke() {
                        lVar.invoke(Integer.valueOf(iIntValue3));
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            O0.i iVarC = K.U.c(iVarF, false, null, null, (p308oi.a) objA, 15);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, O0.c.a.f14349k, interfaceC6988n2, 54);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC2 = O0.h.c(iVarC, interfaceC6988n2);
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
            H1.c(c2047a1A, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
            H1.c(iVarC2, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            float fY1 = ((O1.c) interfaceC6988n2.y(C5675o0.f67966h)).y1();
            if (iIntValue3 == 100) {
                interfaceC6988n2.P(673997081);
                Integer allItemsMenuItemTitle = libraryDetailsViewModel.getAllItemsMenuItemTitle();
                strB = allItemsMenuItemTitle != null ? O1.q.s(interfaceC6988n2, allItemsMenuItemTitle.intValue()) : null;
                interfaceC6988n2.J();
            } else {
                strB = C0993k.b(interfaceC6988n2, 674112463, R.string.library_filter_favorites, interfaceC6988n2);
            }
            String str = strB;
            boolean z10 = this.f44019c == iIntValue3;
            float f10 = com.apple.android.music.ui.modal.H.f50686g * fY1;
            O0.i iVarF2 = C2062f1.f(aVar, f10);
            E1 e10 = Rb.n.f17008c;
            O0.i iVarJ = O0.j(iVarF2, 0.0f, 0.0f, ((p036bc.l) interfaceC6988n2.y(e10)).f35822g, 0.0f, 11);
            p025b1.d dVarB = p411u1.f.b(R.drawable.ic_actionsheet_check, interfaceC6988n2, 54);
            interfaceC6988n2.P(-255331071);
            long j10 = z10 ? ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35667z : C2558y.f23310h;
            interfaceC6988n2.J();
            R1.c(dVarB, str, iVarJ, j10, interfaceC6988n2, 0, 0);
            O0.i iVarJ2 = O0.j(C2062f1.f(aVar, f10), 0.0f, 0.0f, ((p036bc.l) interfaceC6988n2.y(e10)).f35822g, 0.0f, 11);
            p025b1.d dVarB2 = p411u1.f.b(iIntValue3 == 100 ? libraryDetailsViewModel.getAllItemsMenuItemIcon() : R.drawable.library_menu_item_favorited, interfaceC6988n2, 6);
            E1 e11 = Rb.n.f17009d;
            R1.c(dVarB2, str, iVarJ2, ((p036bc.a) interfaceC6988n2.y(e11)).f35667z, interfaceC6988n2, 0, 0);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            String str2 = str;
            C2100x0 c2100x0 = new C2100x0(1.0f, false);
            if (str2 == null) {
                str2 = "";
            }
            S5.b(str2, c2100x0, ((p036bc.a) interfaceC6988n2.y(e11)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).l.d(interfaceC6988n2), interfaceC6988n2, 0, 0, 131064);
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
