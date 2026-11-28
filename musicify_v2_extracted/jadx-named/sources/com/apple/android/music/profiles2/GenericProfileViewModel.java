package com.apple.android.music.profiles2;

import ai.C8535l;
import ai.C8537n;
import ai.InterfaceC8527d;
import ai.InterfaceC8534k;
import android.accounts.NetworkErrorException;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import bi.C10056H;
import bi.C10075n;
import bi.C10076o;
import bi.C10083v;
import bi.C10085x;
import bi.C10086y;
import com.apple.android.music.common.BaseViewModel;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.library.fragments.C12749g;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.Views;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.profiles.BaseProfileEpoxyController;
import com.apple.android.music.profiles.C14085d0;
import com.apple.android.music.profiles.C14107o0;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.viewmodel.InterfaceC15614a;
import com.apple.android.music.viewmodel.InterfaceC15616c;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.gms.internal.measurement.C17167h0;
import java.net.ConnectException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import la.C20215a;
import la.C20236f0;
import p032Ba.C0288K;
import p047C3.C0514b;
import p118F9.C1364j;
import p135G5.C1552h;
import p149Gj.C1732w;
import p201J9.InterfaceC2854a;
import p234L0.C3420m;
import p252M.C3564b;
import p292Nj.InterfaceC4046D;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4871j0;
import p355Qj.InterfaceC4899x0;
import p466W8.EnumC7426c;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p679hi.InterfaceC18961a;
import p803oi.InterfaceC21222a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001:\u0002¥\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b!\u0010\u001dJ\u0017\u0010#\u001a\u00020\r2\b\u0010\"\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b#\u0010 J\u000f\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b'\u0010\u001dJ\r\u0010)\u001a\u00020(¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\r2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\r¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\rH\u0004¢\u0006\u0004\b1\u00100J\u0011\u00102\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b2\u0010\u001dJ)\u0010:\u001a\u0002092\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u0002052\b\u00108\u001a\u0004\u0018\u000107H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010>\u001a\u00020\r2\u0006\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b>\u0010?J\u001f\u0010A\u001a\u00020\r2\u0006\u0010@\u001a\u0002032\u0006\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\rH\u0014¢\u0006\u0004\bC\u00100J\u0017\u0010E\u001a\u00020\r2\b\u0010D\u001a\u0004\u0018\u000109¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020\r2\b\u0010D\u001a\u0004\u0018\u000109¢\u0006\u0004\bG\u0010FJ\u0011\u0010I\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bI\u0010JJ\u0017\u0010M\u001a\u00020L2\u0006\u0010K\u001a\u00020<H\u0014¢\u0006\u0004\bM\u0010NJ\u0017\u0010O\u001a\u00020(2\u0006\u0010K\u001a\u00020<H\u0004¢\u0006\u0004\bO\u0010PJ\u001d\u0010S\u001a\b\u0012\u0004\u0012\u00020R0Q2\u0006\u0010K\u001a\u00020<H\u0014¢\u0006\u0004\bS\u0010TJ\u001f\u0010W\u001a\u00020\r2\u0006\u0010V\u001a\u00020U2\u0006\u0010,\u001a\u00020+H\u0004¢\u0006\u0004\bW\u0010XJ\u001b\u0010Z\u001a\u0004\u0018\u00010\u001b2\b\u0010Y\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\bZ\u0010[J%\u0010_\u001a\u00020\r2\f\u0010]\u001a\b\u0012\u0004\u0012\u00020<0\\2\u0006\u0010^\u001a\u00020+H\u0002¢\u0006\u0004\b_\u0010`J\u001f\u0010b\u001a\u00020\r2\u0006\u0010a\u001a\u00020U2\u0006\u0010^\u001a\u00020+H\u0002¢\u0006\u0004\bb\u0010XR/\u0010j\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010<0d0c8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\be\u0010f\u0012\u0004\bi\u00100\u001a\u0004\bg\u0010hR.\u0010m\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010U0l0k8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bm\u0010n\u0012\u0004\bq\u00100\u001a\u0004\bo\u0010pR\u0018\u0010r\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0018\u0010Y\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010tR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010tR\u0018\u0010u\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0018\u0010w\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010tR\u0016\u0010x\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u001b\u0010}\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bz\u0010f\u001a\u0004\b{\u0010|R'\u0010~\u001a\u0004\u0018\u00010<8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0005\b\u0082\u0001\u0010?R(\u0010\u0083\u0001\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0005\b\u0083\u0001\u0010*\"\u0006\b\u0085\u0001\u0010\u0086\u0001R \u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0k8\u0006¢\u0006\u000e\n\u0005\b\u0087\u0001\u0010n\u001a\u0005\b\u0088\u0001\u0010pR&\u0010\u008d\u0001\u001a\t\u0012\u0004\u0012\u00020(0\u0089\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u008a\u0001\u0010f\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001R'\u0010\u0091\u0001\u001a\n\u0012\u0005\u0012\u00030\u008e\u00010\u0089\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u008f\u0001\u0010f\u001a\u0006\b\u0090\u0001\u0010\u008c\u0001R\u001d\u0010\u0093\u0001\u001a\u00030\u0092\u00018\u0006¢\u0006\u0010\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001R\u001e\u0010\u0098\u0001\u001a\t\u0012\u0004\u0012\u00020\u000b0\u0097\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R#\u0010\u009b\u0001\u001a\t\u0012\u0004\u0012\u00020\u000b0\u009a\u00018\u0006¢\u0006\u0010\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0018\u0010 \u0001\u001a\u00030\u009f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R \u0010¢\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0097\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010\u0099\u0001R%\u0010£\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u009a\u00018\u0006¢\u0006\u0010\n\u0006\b£\u0001\u0010\u009c\u0001\u001a\u0006\b¤\u0001\u0010\u009e\u0001¨\u0006¦\u0001"}, m26487d2 = {"Lcom/apple/android/music/profiles2/GenericProfileViewModel;", "Lcom/apple/android/music/common/BaseViewModel;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "Lcom/apple/android/music/profiles2/d;", "state", "", "setUiState", "(Lcom/apple/android/music/profiles2/d;)V", "Lla/a;", "scheme", "updateColorScheme", "(Lla/a;)V", "Landroid/os/Bundle;", "arguments", "setArguments", "(Landroid/os/Bundle;)V", "", "getType", "()Ljava/lang/Integer;", "", "getUrl", "()Ljava/lang/String;", "newUrl", "setUrl", "(Ljava/lang/String;)V", "getId", "id", "setId", "", "getPersistentId", "()Ljava/lang/Long;", "getRecommendationId", "", "isEntityInFavorites", "()Z", "Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;", "requestProfileType", "getPageResponse", "(Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;)V", "reload", "()V", "setLoadingState", "getPlayActivityFeatureName", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "Landroid/content/Context;", "context", "Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;", "controllerCallbacks", "Lcom/apple/android/music/profiles/BaseProfileEpoxyController;", "getEpoxyController", "(Landroidx/lifecycle/C;Landroid/content/Context;Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;)Lcom/apple/android/music/profiles/BaseProfileEpoxyController;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "mediaEntity", "getArtistInFavorites", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "lifecycle", "setArtistInFavorites", "(Landroidx/lifecycle/C;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "onCleared", "epoxyCtrl", "onSaveInstanceState", "(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;)V", "onRestoreInstanceState", "LJ9/a;", "getPlaylistSession", "()LJ9/a;", "entity", "Lcom/apple/android/music/profiles/d0;", "createProfileHeaderData", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/profiles/d0;", "isHeroImageDark", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z", "", "Lcom/apple/android/music/profiles/o0;", "extractShelves", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/List;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "profileResponseResult", "handleProfileRequestResponse", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;)V", "url", "parseIdFromUrl", "(Ljava/lang/String;)Ljava/lang/String;", "", "profileData", "requestType", "handleProfileData", "([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;)V", "artistResponseResult", "handleRequestError", "Landroidx/lifecycle/MediatorLiveData;", "Lcom/apple/android/music/common/T0;", "mGenericProfileResult$delegate", "Lai/k;", "getMGenericProfileResult", "()Landroidx/lifecycle/MediatorLiveData;", "getMGenericProfileResult$annotations", "mGenericProfileResult", "", "Landroidx/lifecycle/H;", "mGenericProfileSources", "Ljava/util/Set;", "getMGenericProfileSources", "()Ljava/util/Set;", "getMGenericProfileSources$annotations", "type", "Ljava/lang/Integer;", "Ljava/lang/String;", "persistentId", "Ljava/lang/Long;", "recommendationId", "numOfFragmentsToPop", "I", "mEpoxyBundle$delegate", "getMEpoxyBundle", "()Landroid/os/Bundle;", "mEpoxyBundle", "data", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getData", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setData", "isAddMusicMode", "Z", "setAddMusicMode", "(Z)V", "selectedItemIds", "getSelectedItemIds", "Landroidx/lifecycle/MutableLiveData;", "invalidateMenuOptions$delegate", "getInvalidateMenuOptions", "()Landroidx/lifecycle/MutableLiveData;", "invalidateMenuOptions", "", "pushNotificationEnablerError$delegate", "getPushNotificationEnablerError", "pushNotificationEnablerError", "LNj/D;", "genericProfileErrorHandler", "LNj/D;", "getGenericProfileErrorHandler", "()LNj/D;", "LQj/j0;", "_uiState", "LQj/j0;", "LQj/x0;", "uiStateFlow", "LQj/x0;", "getUiStateFlow", "()LQj/x0;", "Ljava/util/concurrent/atomic/AtomicLong;", "responseRevision", "Ljava/util/concurrent/atomic/AtomicLong;", "_artworkColorSchemeState", "artworkColorSchemeState", "getArtworkColorSchemeState", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class GenericProfileViewModel extends BaseViewModel {
    public static final int $stable = 8;
    private final InterfaceC4871j0<C20215a> _artworkColorSchemeState;
    private final InterfaceC4871j0<AbstractC14154d> _uiState;
    private final InterfaceC4899x0<C20215a> artworkColorSchemeState;
    private MediaEntity data;
    private final InterfaceC4046D genericProfileErrorHandler;
    private String id;

    /* JADX INFO: renamed from: invalidateMenuOptions$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k invalidateMenuOptions;
    private boolean isAddMusicMode;

    /* JADX INFO: renamed from: mEpoxyBundle$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mEpoxyBundle;

    /* JADX INFO: renamed from: mGenericProfileResult$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mGenericProfileResult;
    private final Set<AbstractC9138H<MediaApiResponse>> mGenericProfileSources;
    private int numOfFragmentsToPop;
    private Long persistentId;

    /* JADX INFO: renamed from: pushNotificationEnablerError$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k pushNotificationEnablerError;
    private String recommendationId;
    private final AtomicLong responseRevision;
    private final Set<String> selectedItemIds;
    private Integer type;
    private final InterfaceC4899x0<AbstractC14154d> uiStateFlow;
    private String url;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.profiles2.GenericProfileViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC14147a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ EnumC14147a[] $VALUES;
        public static final EnumC14147a GENERIC_PROFILE;
        public static final EnumC14147a PLAYABLE_DEFAULT_CONTENT;
        public static final EnumC14147a SIMPLIFIED_RESPONSE;

        static {
            EnumC14147a enumC14147a = new EnumC14147a("GENERIC_PROFILE", 0);
            GENERIC_PROFILE = enumC14147a;
            EnumC14147a enumC14147a2 = new EnumC14147a("PLAYABLE_DEFAULT_CONTENT", 1);
            PLAYABLE_DEFAULT_CONTENT = enumC14147a2;
            EnumC14147a enumC14147a3 = new EnumC14147a("SIMPLIFIED_RESPONSE", 2);
            SIMPLIFIED_RESPONSE = enumC14147a3;
            EnumC14147a[] enumC14147aArr = {enumC14147a, enumC14147a2, enumC14147a3};
            $VALUES = enumC14147aArr;
            $ENTRIES = C17167h0.m21477e(enumC14147aArr);
        }

        public EnumC14147a() {
            throw null;
        }

        public static EnumC14147a valueOf(String str) {
            return (EnumC14147a) Enum.valueOf(EnumC14147a.class, str);
        }

        public static EnumC14147a[] values() {
            return (EnumC14147a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles2.GenericProfileViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C14148b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f49228a;

        static {
            int[] iArr = new int[EnumC14147a.values().length];
            try {
                iArr[EnumC14147a.GENERIC_PROFILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC14147a.SIMPLIFIED_RESPONSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC14147a.PLAYABLE_DEFAULT_CONTENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f49228a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles2.GenericProfileViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14149c implements InterfaceC21222a<String> {
        public C14149c() {
        }

        @Override // p803oi.InterfaceC21222a
        public final String invoke() {
            return C1364j.m2297c("Error trying to fetch Profile entity with Id (", GenericProfileViewModel.this.getId(), "): ");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles2.GenericProfileViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14150d extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ GenericProfileViewModel f49230a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C14150d(GenericProfileViewModel genericProfileViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f49230a = genericProfileViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            GenericProfileViewModel genericProfileViewModel = this.f49230a;
            C0514b.m950i(genericProfileViewModel, genericProfileViewModel.new C14149c());
            AbstractC14154d cVar = ((th2 instanceof NetworkErrorException) || (th2.getCause() instanceof NetworkErrorException) || (th2 instanceof ConnectException) || (th2.getCause() instanceof ConnectException)) ? new AbstractC14154d.c(null) : new AbstractC14154d.a(null);
            genericProfileViewModel.setUiState(cVar);
            genericProfileViewModel.getMGenericProfileResult().postValue(new C11590T0<>(cVar instanceof AbstractC14154d.c ? EnumC11592U0.NETWORK_FAIL : EnumC11592U0.FAIL, null, th2));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenericProfileViewModel(InterfaceC15614a activityLevelAttributesReaderInterface, InterfaceC15614a playerLevelAttributesReaderInterface, LibraryViewModel libraryViewModel, InterfaceC15616c notifyActivityOfChanges) {
        super(activityLevelAttributesReaderInterface, playerLevelAttributesReaderInterface, libraryViewModel, notifyActivityOfChanges);
        C19981l.m26525g(activityLevelAttributesReaderInterface, "activityLevelAttributesReaderInterface");
        C19981l.m26525g(playerLevelAttributesReaderInterface, "playerLevelAttributesReaderInterface");
        C19981l.m26525g(notifyActivityOfChanges, "notifyActivityOfChanges");
        this.mGenericProfileResult = C8535l.m11031b(new C1552h(7));
        this.mGenericProfileSources = new LinkedHashSet();
        this.mEpoxyBundle = C8535l.m11031b(new C3564b(6));
        this.selectedItemIds = new LinkedHashSet();
        this.invalidateMenuOptions = C8535l.m11031b(new C12749g(3));
        this.pushNotificationEnablerError = C8535l.m11031b(new C3420m(5));
        this.genericProfileErrorHandler = new C14150d(this);
        C4901y0 c4901y0M7132a = C4903z0.m7132a(AbstractC14154d.b.f49242a);
        this._uiState = c4901y0M7132a;
        this.uiStateFlow = C12947Q0.m16676f(c4901y0M7132a);
        this.responseRevision = new AtomicLong(0L);
        C4901y0 c4901y0M7132a2 = C4903z0.m7132a(null);
        this._artworkColorSchemeState = c4901y0M7132a2;
        this.artworkColorSchemeState = C12947Q0.m16676f(c4901y0M7132a2);
    }

    private final Bundle getMEpoxyBundle() {
        return (Bundle) this.mEpoxyBundle.getValue();
    }

    private final void handleProfileData(MediaEntity[] profileData, EnumC14147a requestType) {
        Map<String, Relationship> relationships;
        int i10 = C14148b.f49228a[requestType.ordinal()];
        Relationship relationship = null;
        if (i10 == 1 || i10 == 2) {
            if (profileData.length == 0) {
                return;
            }
            MediaEntity mediaEntity = profileData[0];
            this.data = mediaEntity;
            setUrl(mediaEntity != null ? mediaEntity.getUrl() : null);
            setUiState(new AbstractC14154d.d(mediaEntity.getId(), mediaEntity.getTitle(), createProfileHeaderData(mediaEntity), extractShelves(mediaEntity), mediaEntity, this.responseRevision.incrementAndGet()));
            getMGenericProfileResult().postValue(new C11590T0<>(EnumC11592U0.SUCCESS, profileData[0], null));
            return;
        }
        if (i10 != 3) {
            throw new C8537n();
        }
        MediaEntity mediaEntity2 = (MediaEntity) C10075n.m14359S(profileData);
        if (mediaEntity2 != null && (relationships = mediaEntity2.getRelationships()) != null) {
            relationship = relationships.get(Relationship.DEFAULT_PLAYABLE_CONTENT_RELATIONSHIP_KEY);
        }
        MediaEntity mediaEntity3 = this.data;
        if (relationship == null || mediaEntity3 == null) {
            return;
        }
        Map<String, Relationship> relationships2 = mediaEntity3.getRelationships();
        if (relationships2 == null) {
            relationships2 = C10086y.f36820a;
        }
        mediaEntity3.setRelationships(C10056H.m14328w(relationships2, new Pair(Relationship.DEFAULT_PLAYABLE_CONTENT_RELATIONSHIP_KEY, relationship)));
    }

    private static final String handleProfileData$lambda$12() {
        return "Artist default Playable content response success.";
    }

    private final void handleRequestError(MediaApiResponse artistResponseResult, EnumC14147a requestType) {
        Error error;
        MediaEntity[] data = artistResponseResult.getData();
        Error[] errors = artistResponseResult.getErrors();
        Exception exc = new Exception("Unable to find Artist in the response: " + data + "   Error: " + (errors != null ? (Error) C10075n.m14359S(errors) : null));
        C0514b.m950i(this, new C0288K(exc, 8));
        Error[] errors2 = artistResponseResult.getErrors();
        List listM26722d = errors2 != null ? C20236f0.m26722d(errors2) : null;
        Error[] errors3 = artistResponseResult.getErrors();
        if (errors3 == null || (error = (Error) C10075n.m14359S(errors3)) == null) {
            if (requestType == EnumC14147a.GENERIC_PROFILE) {
                AbstractC14154d aVar = canLoadContent() ? new AbstractC14154d.a(listM26722d) : new AbstractC14154d.c(listM26722d);
                EnumC11592U0 enumC11592U0 = canLoadContent() ? EnumC11592U0.FAIL : EnumC11592U0.NETWORK_FAIL;
                setUiState(aVar);
                getMGenericProfileResult().postValue(new C11590T0<>(enumC11592U0, null, exc));
                return;
            }
            return;
        }
        boolean zM14436T = C10083v.m14436T(C10076o.m14390t(500, Integer.valueOf(C13449BR.sortOrdering), 504), error.getStatus());
        AbstractC14154d.a aVar2 = new AbstractC14154d.a(listM26722d);
        EnumC11592U0 enumC11592U1 = zM14436T ? EnumC11592U0.FAIL_RETRY_SUGGESTED : EnumC11592U0.FAIL;
        if (requestType == EnumC14147a.GENERIC_PROFILE) {
            setUiState(aVar2);
            getMGenericProfileResult().postValue(new C11590T0<>(enumC11592U1, null, exc));
        }
    }

    private static final String handleRequestError$lambda$15$lambda$14(Error error, EnumC11592U0 enumC11592U0) {
        return "Error requesting Artist default content playable, error state:" + error.getStatus() + " failState: " + enumC11592U0;
    }

    private static final String handleRequestError$lambda$17$lambda$16() {
        return "Error requesting Artist default content playable, error state: Unknown error";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData invalidateMenuOptions_delegate$lambda$2() {
        return new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle mEpoxyBundle_delegate$lambda$1() {
        return new Bundle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediatorLiveData mGenericProfileResult_delegate$lambda$0() {
        return new MediatorLiveData();
    }

    private final String parseIdFromUrl(String url) {
        if (url == null || url.length() == 0) {
            return null;
        }
        Uri uri = Uri.parse(url);
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment != null) {
            if (TextUtils.isDigitsOnly(lastPathSegment)) {
                return lastPathSegment;
            }
            if (C1732w.m2973E(lastPathSegment, "id", false)) {
                String strSubstring = lastPathSegment.substring(2);
                C19981l.m26524f(strSubstring, "substring(...)");
                return strSubstring;
            }
        }
        if (uri.getPathSegments().contains("id")) {
            return uri.getQueryParameter("id");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData pushNotificationEnablerError_delegate$lambda$3() {
        return new MutableLiveData();
    }

    public C14085d0 createProfileHeaderData(MediaEntity entity) {
        Artwork artwork;
        EditorialNotes editorialNotes;
        C19981l.m26525g(entity, "entity");
        String id2 = entity.getId();
        Attributes attributes = entity.getAttributes();
        String bgColor = null;
        String name = attributes != null ? attributes.getName() : null;
        Attributes attributes2 = entity.getAttributes();
        String standard = (attributes2 == null || (editorialNotes = attributes2.getEditorialNotes()) == null) ? null : editorialNotes.getStandard();
        Attributes attributes3 = entity.getAttributes();
        if (attributes3 != null && (artwork = attributes3.getArtwork()) != null) {
            bgColor = artwork.getBgColor();
        }
        return new C14085d0(id2, name, standard, null, bgColor, false, null, isHeroImageDark(entity));
    }

    public List<C14107o0> extractShelves(MediaEntity entity) {
        Iterable<String> iterableM14426M0;
        Set<String> setKeySet;
        Relationship relationship;
        MediaEntity[] entities;
        Views views;
        String[] order;
        C19981l.m26525g(entity, "entity");
        Meta meta = entity.getMeta();
        if (meta == null || (views = meta.getViews()) == null || (order = views.getOrder()) == null) {
            Map<String, Relationship> relationships = entity.getRelationships();
            iterableM14426M0 = (relationships == null || (setKeySet = relationships.keySet()) == null) ? C10085x.f36819a : C10083v.m14426M0(setKeySet);
        } else {
            iterableM14426M0 = C10075n.m14379m0(order);
        }
        ArrayList arrayList = new ArrayList();
        for (String str : iterableM14426M0) {
            Map<String, Relationship> views2 = entity.getViews();
            C14107o0 c14107o0 = null;
            if (views2 == null || (relationship = views2.get(str)) == null) {
                Map<String, Relationship> relationships2 = entity.getRelationships();
                relationship = relationships2 != null ? relationships2.get(str) : null;
            }
            List listM14379m0 = (relationship == null || (entities = relationship.getEntities()) == null) ? null : C10075n.m14379m0(entities);
            List list = listM14379m0;
            if (list != null && !list.isEmpty()) {
                c14107o0 = new C14107o0(str, relationship.getTitle(), listM14379m0, C19981l.m26521c(str, BaseProfileEpoxyController.RL_LATEST_RELEASES) ? EnumC7426c.f25134a : EnumC7426c.f25137b, C19981l.m26521c(str, BaseProfileEpoxyController.RL_LATEST_RELEASES) ? 3 : 2, null, null, false, 16352);
            }
            if (c14107o0 != null) {
                arrayList.add(c14107o0);
            }
        }
        return arrayList;
    }

    public void getArtistInFavorites(MediaEntity mediaEntity) {
        C19981l.m26525g(mediaEntity, "mediaEntity");
    }

    public final InterfaceC4899x0<C20215a> getArtworkColorSchemeState() {
        return this.artworkColorSchemeState;
    }

    public final MediaEntity getData() {
        return this.data;
    }

    public BaseProfileEpoxyController getEpoxyController(InterfaceC9131C viewLifecycleOwner, Context context, BaseProfileEpoxyController.InterfaceC14029b controllerCallbacks) {
        C19981l.m26525g(viewLifecycleOwner, "viewLifecycleOwner");
        C19981l.m26525g(context, "context");
        return new BaseProfileEpoxyController(context, getPlaylistSession(), this.numOfFragmentsToPop, controllerCallbacks);
    }

    public final InterfaceC4046D getGenericProfileErrorHandler() {
        return this.genericProfileErrorHandler;
    }

    public final String getId() {
        return this.id;
    }

    public final MutableLiveData<Boolean> getInvalidateMenuOptions() {
        return (MutableLiveData) this.invalidateMenuOptions.getValue();
    }

    public final MediatorLiveData<C11590T0<MediaEntity>> getMGenericProfileResult() {
        return (MediatorLiveData) this.mGenericProfileResult.getValue();
    }

    public final Set<AbstractC9138H<MediaApiResponse>> getMGenericProfileSources() {
        return this.mGenericProfileSources;
    }

    public void getPageResponse(EnumC14147a requestProfileType) {
        C19981l.m26525g(requestProfileType, "requestProfileType");
    }

    public final Long getPersistentId() {
        return this.persistentId;
    }

    public String getPlayActivityFeatureName() {
        return null;
    }

    public InterfaceC2854a getPlaylistSession() {
        InterfaceC15614a interfaceC15614a = this.activityLevelAttributesReaderInterface;
        if (interfaceC15614a != null) {
            return (InterfaceC2854a) interfaceC15614a.getAttributeValue(32, InterfaceC2854a.class);
        }
        return null;
    }

    public final MutableLiveData<Throwable> getPushNotificationEnablerError() {
        return (MutableLiveData) this.pushNotificationEnablerError.getValue();
    }

    public final String getRecommendationId() {
        return this.recommendationId;
    }

    public final Set<String> getSelectedItemIds() {
        return this.selectedItemIds;
    }

    public final Integer getType() {
        return this.type;
    }

    public final InterfaceC4899x0<AbstractC14154d> getUiStateFlow() {
        return this.uiStateFlow;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void handleProfileRequestResponse(MediaApiResponse profileResponseResult, EnumC14147a requestProfileType) {
        C19981l.m26525g(profileResponseResult, "profileResponseResult");
        C19981l.m26525g(requestProfileType, "requestProfileType");
        MediaEntity[] data = profileResponseResult.getData();
        if (data != null) {
            handleProfileData(data, requestProfileType);
        } else {
            handleRequestError(profileResponseResult, requestProfileType);
        }
    }

    /* JADX INFO: renamed from: isAddMusicMode, reason: from getter */
    public final boolean getIsAddMusicMode() {
        return this.isAddMusicMode;
    }

    public final boolean isEntityInFavorites() {
        MediaEntity mediaEntity = this.data;
        return mediaEntity != null && mediaEntity.isFavorite();
    }

    public final boolean isHeroImageDark(MediaEntity entity) {
        String bgColor;
        String[] textGradient;
        String str;
        C19981l.m26525g(entity, "entity");
        Attributes attributes = entity.getAttributes();
        Artwork artwork = attributes != null ? attributes.getArtwork() : null;
        if (artwork != null && (textGradient = artwork.getTextGradient()) != null && (str = (String) C10075n.m14359S(textGradient)) != null) {
            C15493F.f52463a.getClass();
            return !C15493F.m19328h(str);
        }
        if (artwork == null || (bgColor = artwork.getBgColor()) == null) {
            return false;
        }
        C15493F.f52463a.getClass();
        return C15493F.m19328h(bgColor);
    }

    @Override // com.apple.android.music.common.BaseViewModel, androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        super.onCleared();
        Iterator<AbstractC9138H<MediaApiResponse>> it = this.mGenericProfileSources.iterator();
        while (it.hasNext()) {
            getMGenericProfileResult().removeSource((AbstractC9138H) it.next());
            it.remove();
        }
    }

    public final void onRestoreInstanceState(BaseProfileEpoxyController epoxyCtrl) {
        if (!getMEpoxyBundle().containsKey("saved_state_view_holders") || epoxyCtrl == null) {
            return;
        }
        epoxyCtrl.onRestoreInstanceState(getMEpoxyBundle());
    }

    public final void onSaveInstanceState(BaseProfileEpoxyController epoxyCtrl) {
        if (epoxyCtrl != null) {
            epoxyCtrl.onSaveInstanceState(getMEpoxyBundle());
        }
    }

    public final void reload() {
        setLoadingState();
        getPageResponse(EnumC14147a.GENERIC_PROFILE);
    }

    public final void setAddMusicMode(boolean z10) {
        this.isAddMusicMode = z10;
    }

    public final void setArguments(Bundle arguments) {
        this.id = arguments != null ? arguments.getString("adamId") : null;
        this.url = arguments != null ? arguments.getString("url") : null;
        this.type = arguments != null ? Integer.valueOf(arguments.getInt("intent_key_content_type")) : null;
        this.persistentId = arguments != null ? Long.valueOf(arguments.getLong("medialibrary_pid", 0L)) : null;
        this.recommendationId = arguments != null ? arguments.getString(MediaEntity.KEY_RECOMMENDATION_ID) : null;
        this.numOfFragmentsToPop = arguments != null ? arguments.getInt("intent_key_fragments_to_pop", 0) : 0;
        String str = this.url;
        if (str == null || this.id != null) {
            return;
        }
        this.id = parseIdFromUrl(str);
    }

    public void setArtistInFavorites(InterfaceC9131C lifecycle, MediaEntity mediaEntity) {
        C19981l.m26525g(lifecycle, "lifecycle");
        C19981l.m26525g(mediaEntity, "mediaEntity");
    }

    public final void setData(MediaEntity mediaEntity) {
        this.data = mediaEntity;
    }

    public final void setId(String id2) {
        this.id = id2;
    }

    public final void setLoadingState() {
        setUiState(AbstractC14154d.b.f49242a);
    }

    public final void setUiState(AbstractC14154d state) {
        C19981l.m26525g(state, "state");
        this._uiState.setValue(state);
    }

    public final void setUrl(String newUrl) {
        if (this.url == null) {
            this.url = newUrl;
        }
    }

    public final void updateColorScheme(C20215a scheme) {
        C19981l.m26525g(scheme, "scheme");
        this._artworkColorSchemeState.setValue(scheme);
    }

    @InterfaceC8527d
    public static /* synthetic */ void getMGenericProfileResult$annotations() {
    }

    @InterfaceC8527d
    public static /* synthetic */ void getMGenericProfileSources$annotations() {
    }
}
