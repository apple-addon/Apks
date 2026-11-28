package com.apple.android.music.collection.mediaapi.fragment;

import android.content.Context;
import android.os.Bundle;
import androidx.viewpager2.widget.ViewPager2;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C11378b;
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
import com.apple.android.music.search.fragments.viewpager.C14719b;
import com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment;
import com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment;
import com.apple.android.music.search.fragments.viewpager.ViewOnClickListenerC14728k;
import com.apple.android.music.settings.fragment.GiftCardRedeemDialog;
import com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.utils.ExtensionsKt;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p151H0.C1852h;
import p201J9.InterfaceC2854a;
import p378S0.C5656f;
import p398T0.InterfaceC6251o;
import p418U.InterfaceC6502E;
import p419U0.C6544d;
import p438V0.C6975V;
import p438V0.C7000k;
import p438V0.C7004m;
import p438V0.InterfaceC6977X;
import p438V0.InterfaceC6991f0;
import p786o1.C21004i;
import p792o7.C21059B;
import p803oi.InterfaceC21233l;
import p920w0.C23998T1;
import p920w0.C24066c4;
import p920w0.C24074d4;
import p963y0.C25264t;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11003m0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40398a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40399b;

    public /* synthetic */ C11003m0(Object obj, int i10) {
        this.f40398a = i10;
        this.f40399b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00c0  */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        boolean z10;
        Integer endPointType;
        int i10 = 2;
        int i11 = 1;
        Object obj2 = this.f40399b;
        switch (this.f40398a) {
            case 0:
                ((InterfaceC21233l) obj2).invoke((String) obj);
                return Unit.f64582a;
            case 1:
                return MediaApiRepositoryImpl.adjustPlaylistItemsAssociations$lambda$16((MediaApiRepositoryImpl) obj2, (Throwable) obj);
            case 2:
                ((Bundle) obj).putInt(MediaSessionConstants.METADATA_KEY_LIKE_STATE, ((MediaLibrary.EnumC10501f) obj2).m15110e());
                return Unit.f64582a;
            case 3:
                BagConfig storeConfig = (BagConfig) obj;
                int i12 = SearchActivityBaseFragment.f50314x;
                C19981l.m26525g(storeConfig, "storeConfig");
                SearchActivityBaseFragment searchActivityBaseFragment = (SearchActivityBaseFragment) obj2;
                if (searchActivityBaseFragment.canLoadContent()) {
                    CustomSearchView customSearchView = searchActivityBaseFragment.f50316b;
                    CharSequence query = customSearchView != null ? customSearchView.getQuery() : null;
                    if (query != null && !C1708A.m2860Q(query)) {
                        CustomSearchView customSearchView2 = searchActivityBaseFragment.f50316b;
                        String strValueOf = String.valueOf(customSearchView2 != null ? customSearchView2.getQuery() : null);
                        ViewPager2 viewPager2M18911v1 = searchActivityBaseFragment.m18911v1();
                        if (viewPager2M18911v1 == null || viewPager2M18911v1.getCurrentItem() != 0) {
                            Search2LibraryFragment search2LibraryFragmentM18908s1 = searchActivityBaseFragment.m18908s1();
                            if (search2LibraryFragmentM18908s1 != null) {
                                search2LibraryFragmentM18908s1.f50253h0 = true;
                            }
                            Search2LibraryFragment search2LibraryFragmentM18908s2 = searchActivityBaseFragment.m18908s1();
                            if (search2LibraryFragmentM18908s2 != null) {
                                search2LibraryFragmentM18908s2.m18898K1(strValueOf);
                            }
                        } else {
                            C14719b c14719bM18909t1 = searchActivityBaseFragment.m18909t1();
                            if (c14719bM18909t1 != null) {
                                c14719bM18909t1.f50353g0 = true;
                            }
                            C14719b c14719bM18909t2 = searchActivityBaseFragment.m18909t1();
                            if (c14719bM18909t2 != null) {
                                c14719bM18909t2.m18940K1(strValueOf);
                            }
                        }
                    }
                }
                return Unit.f64582a;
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
                            giftCardRedeemDialog.m18964e1(false);
                            ArrayList arrayList = new ArrayList(1);
                            Context context = giftCardRedeemDialog.getContext();
                            arrayList.add(new C11378b.d(context != null ? context.getString(R.string.ok) : null, new ViewOnClickListenerC14728k(giftCardRedeemDialog, i11)));
                            if (baseActivity != null) {
                                C11378b.c cVar = new C11378b.c();
                                cVar.f41406a = null;
                                cVar.f41407b = errorResponse.getUserPresentableErrorMessage();
                                baseActivity.mo15647l0(cVar);
                            }
                        }
                        if (serverException.getErrorCode() != 0) {
                            giftCardRedeemDialog.m18964e1(false);
                        }
                    }
                } else {
                    giftCardRedeemDialog.m18964e1(false);
                }
                if (giftCardRedeemDialog.m18963d1().getDismissOnError()) {
                    ExtensionsKt.m19317w(giftCardRedeemDialog);
                }
                return Unit.f64582a;
            case 5:
                Serializable value = (Serializable) obj;
                C19981l.m26525g(value, "value");
                AudioQuality audioQuality = value instanceof AudioQuality ? (AudioQuality) value : null;
                if (audioQuality != null) {
                    int i13 = AudioQualityOptionsSettingsFragment.f50669c;
                    ((AudioQualityOptionsSettingsFragment) obj2).m18996s1().onQualitySelected(audioQuality);
                }
                return Unit.f64582a;
            case 6:
                ((InterfaceC6251o) obj2).mo8556x(false);
                return Unit.f64582a;
            case 7:
                InterfaceC6502E StackedListScreen = (InterfaceC6502E) obj;
                int i14 = ConcertHubRoomFragment.f44008e;
                C19981l.m26525g(StackedListScreen, "$this$StackedListScreen");
                InterfaceC6502E.m8744f(StackedListScreen, null, new C1852h(796476336, new ConcertHubRoomFragment.C12228b((String) obj2), true), 3);
                return Unit.f64582a;
            case 8:
                MediaEntity it = (MediaEntity) obj;
                C19981l.m26525g(it, "it");
                InterfaceC2854a interfaceC2854a = ((C21059B) obj2).f68546d;
                if (interfaceC2854a != null && interfaceC2854a.mo3665C()) {
                    LibraryAttributes libraryAttributes = it.getLibraryAttributes();
                    ItemLibraryAttributes itemLibraryAttributes = libraryAttributes instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes : null;
                    z10 = itemLibraryAttributes == null || (endPointType = itemLibraryAttributes.getEndPointType()) == null || endPointType.intValue() != 2;
                }
                return Boolean.valueOf(z10);
            default:
                C5656f c5656f = (C5656f) obj;
                C23998T1 c23998t1 = (C23998T1) obj2;
                float density = c5656f.getDensity() * c23998t1.f80379c0.m3481d().f14580a;
                C7000k c7000kM9449a = C7004m.m9449a();
                InterfaceC6991f0 interfaceC6991f0M30367a = c23998t1.f80378b0;
                if (interfaceC6991f0M30367a == null) {
                    interfaceC6991f0M30367a = C24074d4.m30367a((C24066c4) C21004i.m27763a(c23998t1, C24074d4.f80856a), C25264t.f86598d);
                }
                C6975V.m9370a(c7000kM9449a, interfaceC6991f0M30367a.mo4869a(c5656f.f19163a.mo8250c(), c5656f.f19163a.getLayoutDirection(), c5656f));
                C7000k c7000kM9449a2 = C7004m.m9449a();
                c7000kM9449a2.mo9389E(new C6544d(0.0f, Float.intBitsToFloat((int) (c5656f.f19163a.mo8250c() & 4294967295L)) - density, Float.intBitsToFloat((int) (c5656f.f19163a.mo8250c() >> 32)), Float.intBitsToFloat((int) (c5656f.f19163a.mo8250c() & 4294967295L))), InterfaceC6977X.a.CounterClockwise);
                C7000k c7000kM9449a3 = C7004m.m9449a();
                c7000kM9449a3.m9443b(c7000kM9449a2, c7000kM9449a, 1);
                return c5656f.m8254d(new C10957a1(c7000kM9449a3, i10, c23998t1));
        }
    }
}
