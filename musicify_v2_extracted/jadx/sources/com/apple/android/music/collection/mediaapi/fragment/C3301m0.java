package com.apple.android.music.collection.mediaapi.fragment;

import T0.InterfaceC2347o;
import V0.C2545k;
import V0.C2547m;
import android.content.Context;
import android.os.Bundle;
import androidx.viewpager2.widget.ViewPager2;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.views.CustomSearchView;
import com.apple.android.music.concerts.ConcertHubRoomFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl;
import com.apple.android.music.model.BaseResponse;
import com.apple.android.music.model.ServerException;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.model.AudioQuality;
import com.apple.android.music.search.fragments.viewpager.C4063b;
import com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment;
import com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment;
import com.apple.android.music.settings.fragment.GiftCardRedeemDialog;
import com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.utils.ExtensionsKt;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.Unit;
import p291o1.C5567i;
import p446w0.C6384c4;
import p446w0.C6391d4;
import p486y0.C6899t;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3301m0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39221b;

    public /* synthetic */ C3301m0(Object obj, int i10) {
        this.f39220a = i10;
        this.f39221b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00c0  */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        boolean z10;
        Integer endPointType;
        int i10 = 2;
        int i11 = 1;
        Object obj2 = this.f39221b;
        switch (this.f39220a) {
            case 0:
                ((p308oi.l) obj2).invoke((String) obj);
                return Unit.f62964a;
            case 1:
                return MediaApiRepositoryImpl.adjustPlaylistItemsAssociations$lambda$16((MediaApiRepositoryImpl) obj2, (Throwable) obj);
            case 2:
                ((Bundle) obj).putInt(MediaSessionConstants.METADATA_KEY_LIKE_STATE, ((MediaLibrary.f) obj2).e());
                return Unit.f62964a;
            case 3:
                BagConfig storeConfig = (BagConfig) obj;
                int i12 = SearchActivityBaseFragment.f48948x;
                kotlin.jvm.internal.l.g(storeConfig, "storeConfig");
                SearchActivityBaseFragment searchActivityBaseFragment = (SearchActivityBaseFragment) obj2;
                if (searchActivityBaseFragment.canLoadContent()) {
                    CustomSearchView customSearchView = searchActivityBaseFragment.f48950b;
                    CharSequence query = customSearchView != null ? customSearchView.getQuery() : null;
                    if (query != null && !Gj.A.Q(query)) {
                        CustomSearchView customSearchView2 = searchActivityBaseFragment.f48950b;
                        String strValueOf = String.valueOf(customSearchView2 != null ? customSearchView2.getQuery() : null);
                        ViewPager2 viewPager2V1 = searchActivityBaseFragment.v1();
                        if (viewPager2V1 == null || viewPager2V1.getCurrentItem() != 0) {
                            Search2LibraryFragment search2LibraryFragmentS1 = searchActivityBaseFragment.s1();
                            if (search2LibraryFragmentS1 != null) {
                                search2LibraryFragmentS1.f48888h0 = true;
                            }
                            Search2LibraryFragment search2LibraryFragmentS2 = searchActivityBaseFragment.s1();
                            if (search2LibraryFragmentS2 != null) {
                                search2LibraryFragmentS2.K1(strValueOf);
                            }
                        } else {
                            C4063b c4063bT1 = searchActivityBaseFragment.t1();
                            if (c4063bT1 != null) {
                                c4063bT1.f48986g0 = true;
                            }
                            C4063b c4063bT2 = searchActivityBaseFragment.t1();
                            if (c4063bT2 != null) {
                                c4063bT2.K1(strValueOf);
                            }
                        }
                    }
                }
                return Unit.f62964a;
            case 4:
                Throwable th2 = (Throwable) obj;
                Objects.toString(th2);
                GiftCardRedeemDialog giftCardRedeemDialog = (GiftCardRedeemDialog) obj2;
                if (th2 instanceof ServerException) {
                    ServerException serverException = (ServerException) th2;
                    serverException.getErrorCode();
                    BaseResponse errorResponse = serverException.getErrorResponse();
                    Objects.toString(serverException.getErrorResponse());
                    if (errorResponse != null) {
                        Objects.toString(errorResponse.getDialog());
                        if (errorResponse.getDialog() == null && (giftCardRedeemDialog.getActivity() instanceof BaseActivity)) {
                            BaseActivity baseActivity = (BaseActivity) giftCardRedeemDialog.getActivity();
                            giftCardRedeemDialog.e1(false);
                            ArrayList arrayList = new ArrayList(1);
                            Context context = giftCardRedeemDialog.getContext();
                            arrayList.add(new C3368b.d(context != null ? context.getString(R.string.ok) : null, new com.apple.android.music.search.fragments.viewpager.k(giftCardRedeemDialog, i11)));
                            if (baseActivity != null) {
                                C3368b.c cVar = new C3368b.c();
                                cVar.f40223a = null;
                                cVar.f40224b = errorResponse.getUserPresentableErrorMessage();
                                baseActivity.l0(cVar);
                            }
                        }
                        if (serverException.getErrorCode() != 0) {
                            giftCardRedeemDialog.e1(false);
                        }
                    }
                } else {
                    giftCardRedeemDialog.e1(false);
                }
                if (giftCardRedeemDialog.d1().getDismissOnError()) {
                    ExtensionsKt.w(giftCardRedeemDialog);
                }
                return Unit.f62964a;
            case 5:
                Serializable value = (Serializable) obj;
                kotlin.jvm.internal.l.g(value, "value");
                AudioQuality audioQuality = value instanceof AudioQuality ? (AudioQuality) value : null;
                if (audioQuality != null) {
                    int i13 = AudioQualityOptionsSettingsFragment.f49300c;
                    ((AudioQualityOptionsSettingsFragment) obj2).s1().onQualitySelected(audioQuality);
                }
                return Unit.f62964a;
            case 6:
                ((InterfaceC2347o) obj2).x(false);
                return Unit.f62964a;
            case 7:
                U.E StackedListScreen = (U.E) obj;
                int i14 = ConcertHubRoomFragment.f42801e;
                kotlin.jvm.internal.l.g(StackedListScreen, "$this$StackedListScreen");
                U.E.f(StackedListScreen, null, new H0.h(796476336, new ConcertHubRoomFragment.b((String) obj2), true), 3);
                return Unit.f62964a;
            case 8:
                MediaEntity it = (MediaEntity) obj;
                kotlin.jvm.internal.l.g(it, "it");
                J9.a aVar = ((p297o7.B) obj2).f66872d;
                if (aVar != null && aVar.C()) {
                    LibraryAttributes libraryAttributes = it.getLibraryAttributes();
                    ItemLibraryAttributes itemLibraryAttributes = libraryAttributes instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes : null;
                    z10 = itemLibraryAttributes == null || (endPointType = itemLibraryAttributes.getEndPointType()) == null || endPointType.intValue() != 2;
                }
                return Boolean.valueOf(z10);
            default:
                S0.f fVar = (S0.f) obj;
                p446w0.T1 t9 = (p446w0.T1) obj2;
                float density = fVar.getDensity() * t9.f78597c0.d().f14397a;
                C2545k c2545kA = C2547m.a();
                V0.f0 f0VarA = t9.f78596b0;
                if (f0VarA == null) {
                    f0VarA = C6391d4.a((C6384c4) C5567i.a(t9, C6391d4.f79061a), C6899t.f84718d);
                }
                V0.V.a(c2545kA, f0VarA.a(fVar.f18920a.c(), fVar.f18920a.getLayoutDirection(), fVar));
                C2545k c2545kA2 = C2547m.a();
                c2545kA2.E(new U0.d(0.0f, Float.intBitsToFloat((int) (fVar.f18920a.c() & 4294967295L)) - density, Float.intBitsToFloat((int) (fVar.f18920a.c() >> 32)), Float.intBitsToFloat((int) (fVar.f18920a.c() & 4294967295L))), V0.X.a.CounterClockwise);
                C2545k c2545kA3 = C2547m.a();
                c2545kA3.b(c2545kA2, c2545kA, 1);
                return fVar.d(new C3266a1(c2545kA3, i10, t9));
        }
    }
}
