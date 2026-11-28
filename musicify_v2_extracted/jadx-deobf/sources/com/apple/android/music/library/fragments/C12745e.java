package com.apple.android.music.library.fragments;

import com.apple.android.music.R;
import com.apple.android.music.library.LibraryDetailsViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p010Aa.C0100f;
import p010Aa.C0106l;
import p010Aa.C0107m;
import p151H0.C1852h;
import p304Oa.EnumC4427d;
import p389Sb.C6074j0;
import p389Sb.C6081k0;
import p418U.InterfaceC6502E;
import p610e0.InterfaceC18222g;
import p756m0.C20448q;
import p756m0.EnumC20431L;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12745e implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45220a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a f45221b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f45222c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f45223d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f45224e;

    public /* synthetic */ C12745e(LibraryDetailsViewModel libraryDetailsViewModel, InterfaceC21233l interfaceC21233l, InterfaceC21222a interfaceC21222a, InterfaceC21233l interfaceC21233l2) {
        this.f45222c = libraryDetailsViewModel;
        this.f45223d = interfaceC21233l;
        this.f45221b = interfaceC21222a;
        this.f45224e = interfaceC21233l2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f45224e;
        Object obj3 = this.f45223d;
        Object obj4 = this.f45222c;
        InterfaceC21222a interfaceC21222a = this.f45221b;
        int i10 = 4;
        switch (this.f45220a) {
            case 0:
                InterfaceC6502E LazyColumnBottomSheet = (InterfaceC6502E) obj;
                C19981l.m26525g(LazyColumnBottomSheet, "$this$LazyColumnBottomSheet");
                C12751h c12751h = C12751h.f45237a;
                Integer num = (Integer) C12751h.f45238b.getValue();
                LibraryDetailsViewModel libraryDetailsViewModel = (LibraryDetailsViewModel) obj4;
                if (num != null && num.intValue() == R.id.action_filter) {
                    Integer[] numArr = {100, 101};
                    InterfaceC6502E.m8743d(LazyColumnBottomSheet, 2, new C6081k0(numArr, 4), new C1852h(874746112, new C12753j(numArr, new C0106l((InterfaceC21233l) obj3, 3, interfaceC21222a), libraryDetailsViewModel.isOnlyFavoriteFilterActive() ? 101 : 100), true), 4);
                } else {
                    List<EnumC4427d> availableSortOptions = libraryDetailsViewModel.getAvailableSortOptions();
                    C19981l.m26524f(availableSortOptions, "getAvailableSortOptions(...)");
                    int sortOrderPosition = libraryDetailsViewModel.getSortOrderPosition();
                    EnumC4427d[] enumC4427dArrValues = EnumC4427d.values();
                    EnumC4427d enumC4427d = enumC4427dArrValues[Math.min(Math.max(sortOrderPosition - 1, 0), enumC4427dArrValues.length - 1)];
                    C19981l.m26524f(enumC4427d, "valueOf(...)");
                    InterfaceC6502E.m8743d(LazyColumnBottomSheet, availableSortOptions.size(), new C6074j0(availableSortOptions, i10), new C1852h(608552918, new C12757n(availableSortOptions, new C0107m((InterfaceC21233l) obj2, i10, interfaceC21222a), enumC4427d), true), 4);
                }
                break;
            default:
                InterfaceC18222g interfaceC18222g = (InterfaceC18222g) obj;
                interfaceC21222a.invoke();
                C0100f c0100f = (C0100f) obj4;
                if (c0100f != null ? ((Boolean) c0100f.invoke()).booleanValue() : true) {
                    interfaceC18222g.close();
                }
                ((C20448q) obj3).m26981w((EnumC20431L) obj2);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C12745e(InterfaceC21222a interfaceC21222a, C0100f c0100f, C20448q c20448q, EnumC20431L enumC20431L) {
        this.f45221b = interfaceC21222a;
        this.f45222c = c0100f;
        this.f45223d = c20448q;
        this.f45224e = enumC20431L;
    }
}
