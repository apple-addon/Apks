package com.apple.android.music.library.fragments;

import Sb.C2216j0;
import Sb.C2223k0;
import com.apple.android.music.R;
import com.apple.android.music.library.LibraryDetailsViewModel;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3622e implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43994a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f43995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f43996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f43997d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f43998e;

    public /* synthetic */ C3622e(LibraryDetailsViewModel libraryDetailsViewModel, p308oi.l lVar, p308oi.a aVar, p308oi.l lVar2) {
        this.f43996c = libraryDetailsViewModel;
        this.f43997d = lVar;
        this.f43995b = aVar;
        this.f43998e = lVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f43998e;
        Object obj3 = this.f43997d;
        Object obj4 = this.f43996c;
        p308oi.a aVar = this.f43995b;
        int i10 = 4;
        switch (this.f43994a) {
            case 0:
                U.E LazyColumnBottomSheet = (U.E) obj;
                kotlin.jvm.internal.l.g(LazyColumnBottomSheet, "$this$LazyColumnBottomSheet");
                C3625h c3625h = C3625h.f44011a;
                Integer num = (Integer) C3625h.f44012b.getValue();
                LibraryDetailsViewModel libraryDetailsViewModel = (LibraryDetailsViewModel) obj4;
                if (num != null && num.intValue() == R.id.action_filter) {
                    Integer[] numArr = {100, 101};
                    U.E.d(LazyColumnBottomSheet, 2, new C2223k0(numArr, 4), new H0.h(874746112, new C3627j(numArr, new Aa.l((p308oi.l) obj3, 3, aVar), libraryDetailsViewModel.isOnlyFavoriteFilterActive() ? 101 : 100), true), 4);
                } else {
                    List<Oa.d> availableSortOptions = libraryDetailsViewModel.getAvailableSortOptions();
                    kotlin.jvm.internal.l.f(availableSortOptions, "getAvailableSortOptions(...)");
                    int sortOrderPosition = libraryDetailsViewModel.getSortOrderPosition();
                    Oa.d[] dVarArrValues = Oa.d.values();
                    Oa.d dVar = dVarArrValues[Math.min(Math.max(sortOrderPosition - 1, 0), dVarArrValues.length - 1)];
                    kotlin.jvm.internal.l.f(dVar, "valueOf(...)");
                    U.E.d(LazyColumnBottomSheet, availableSortOptions.size(), new C2216j0(availableSortOptions, i10), new H0.h(608552918, new C3631n(availableSortOptions, new Aa.m((p308oi.l) obj2, i10, aVar), dVar), true), 4);
                }
                break;
            default:
                p090e0.g gVar = (p090e0.g) obj;
                aVar.invoke();
                Aa.f fVar = (Aa.f) obj4;
                if (fVar != null ? ((Boolean) fVar.invoke()).booleanValue() : true) {
                    gVar.close();
                }
                ((p251m0.q) obj3).w((p251m0.L) obj2);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ C3622e(p308oi.a aVar, Aa.f fVar, p251m0.q qVar, p251m0.L l) {
        this.f43995b = aVar;
        this.f43996c = fVar;
        this.f43997d = qVar;
        this.f43998e = l;
    }
}
