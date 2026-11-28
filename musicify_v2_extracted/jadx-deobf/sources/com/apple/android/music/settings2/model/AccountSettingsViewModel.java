package com.apple.android.music.settings2.model;

import ai.C8535l;
import ai.C8541r;
import ai.InterfaceC8534k;
import android.app.Application;
import android.content.Context;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import bi.C10055G;
import bi.C10075n;
import bi.C10076o;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.commerce.model.CommerceOffersResponse;
import com.apple.android.music.commerce.model.UserInfo;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.mediaapi.models.internals.SubscriptionOffers;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.model.subscription.MusicReason;
import com.apple.android.music.model.subscription.MusicStatus;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily;
import com.apple.android.music.storeapi.stores.ConfigurationStore;
import com.apple.android.music.utils.C15500I0;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.viewmodel.EnumC15618e;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p047C3.C0514b;
import p064Ck.C0708p;
import p067D1.C0767v;
import p135G5.C1550f;
import p135G5.C1552h;
import p149Gj.C1708A;
import p149Gj.C1709B;
import p149Gj.C1710a;
import p149Gj.C1732w;
import p150H.C1787a;
import p169Hj.C2035a;
import p169Hj.EnumC2037c;
import p170I.C2112g1;
import p170I.C2115h1;
import p195J3.C2446B;
import p195J3.C2448C;
import p195J3.C2454F;
import p199J7.C2850b;
import p234L0.C3423p;
import p252M.C3564b;
import p292Nj.C4075S;
import p292Nj.C4076S0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p296O2.AbstractC4310e;
import p324P9.C4589a;
import p324P9.C4594f;
import p347Qb.C4777a;
import p347Qb.C4779c;
import p355Qj.C4859d0;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4871j0;
import p355Qj.InterfaceC4879n0;
import p355Qj.InterfaceC4899x0;
import p361R4.C5005b;
import p387S9.C5761d;
import p387S9.C5762e;
import p388Sa.C5795d;
import p388Sa.C5797e;
import p388Sa.C5799f;
import p388Sa.C5800f0;
import p388Sa.C5801g;
import p388Sa.C5803h;
import p388Sa.C5804i;
import p388Sa.C5805j;
import p388Sa.C5806k;
import p388Sa.C5807l;
import p388Sa.C5808m;
import p388Sa.C5809n;
import p484X6.C7680e;
import p487Xa.C7754c;
import p487Xa.C7768q;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p712ja.C19374E0;
import p712ja.C19418a1;
import p712ja.C19430e1;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21239r;
import p890u3.C23408a;
import p929w9.InterfaceC24474a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u0094\u00012\u00020\u0001:\u0004\u0095\u0001\u0096\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u009f\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00070\u00142\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00070\u00142\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0015¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0015¢\u0006\u0004\b\"\u0010 J\r\u0010#\u001a\u00020\u0007¢\u0006\u0004\b#\u0010$J\u001d\u0010&\u001a\u00020\u00072\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u0015¢\u0006\u0004\b)\u0010 J\u0011\u0010+\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b+\u0010,J/\u00102\u001a\u0002012\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010/\u001a\u00020\u00152\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u000201H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0007H\u0002¢\u0006\u0004\b6\u0010$J\u001d\u00107\u001a\u0002012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b7\u00108J\u007f\u0010@\u001a\u0002012\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b@\u0010AJ\u001f\u0010C\u001a\u0004\u0018\u00010B2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\bC\u0010DJ'\u0010G\u001a\u0004\u0018\u00010B2\u0006\u0010F\u001a\u00020E2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\bG\u0010HJ'\u0010I\u001a\u0004\u0018\u00010B2\u0006\u0010F\u001a\u00020E2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\bI\u0010HJ\u001d\u0010J\u001a\u0002012\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\bJ\u00108JA\u0010M\u001a\u0002012\b\u0010.\u001a\u0004\u0018\u00010-2\u0012\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00070\u00142\u0012\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00070\u0014H\u0002¢\u0006\u0004\bM\u0010NJ\u001f\u0010R\u001a\u00020\u00072\u0006\u0010P\u001a\u00020O2\u0006\u0010Q\u001a\u00020\u0015H\u0002¢\u0006\u0004\bR\u0010SJ+\u0010T\u001a\u0002012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\u0007H\u0002¢\u0006\u0004\bV\u0010$J\u0018\u0010Y\u001a\u00020\u00072\u0006\u0010X\u001a\u00020WH\u0082@¢\u0006\u0004\bY\u0010ZJ\u001f\u0010^\u001a\u00020O2\u0006\u0010\\\u001a\u00020[2\u0006\u0010]\u001a\u00020\u0015H\u0002¢\u0006\u0004\b^\u0010_J \u0010`\u001a\u00020O2\u0006\u0010\\\u001a\u00020[2\u0006\u0010]\u001a\u00020\u0015H\u0082@¢\u0006\u0004\b`\u0010aJ\"\u0010b\u001a\u0004\u0018\u00010O2\u0006\u0010\\\u001a\u00020[2\u0006\u0010]\u001a\u00020\u0015H\u0082@¢\u0006\u0004\bb\u0010aJ\u0010\u0010c\u001a\u00020\u0015H\u0082@¢\u0006\u0004\bc\u0010dJ\u0018\u0010e\u001a\u00020\u00152\u0006\u0010]\u001a\u00020\u0015H\u0082@¢\u0006\u0004\be\u0010fJ>\u0010l\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010g2\u0006\u0010h\u001a\u00020O2\u001c\u0010k\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000i\u0012\u0006\u0012\u0004\u0018\u00010j0\u0014H\u0082@¢\u0006\u0004\bl\u0010mJ\u000f\u0010n\u001a\u00020\u0007H\u0002¢\u0006\u0004\bn\u0010$J\u000f\u0010o\u001a\u00020OH\u0002¢\u0006\u0004\bo\u0010pR\u0017\u0010r\u001a\u00020q8\u0006¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u0010uR\u001c\u0010x\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010w0v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u001f\u0010{\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010w0z8\u0006¢\u0006\f\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~R\u001a\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020\u00150v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u007f\u0010yR \u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150z8\u0006¢\u0006\u000e\n\u0005\b\u0080\u0001\u0010|\u001a\u0005\b\u0080\u0001\u0010~R\"\u0010\u0081\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010-0z8\u0006¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010|\u001a\u0005\b\u0082\u0001\u0010~R\u001c\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150v8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010yR \u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150z8\u0006¢\u0006\u000e\n\u0005\b\u0084\u0001\u0010|\u001a\u0005\b\u0084\u0001\u0010~R%\u0010\u0086\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030\u0085\u0001\u0018\u00010\u001a0v8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010yR)\u0010\u0087\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030\u0085\u0001\u0018\u00010\u001a0z8\u0006¢\u0006\u000e\n\u0005\b\u0087\u0001\u0010|\u001a\u0005\b\u0088\u0001\u0010~R\u001c\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020E0v8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0089\u0001\u0010yR \u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00020E0z8\u0006¢\u0006\u000e\n\u0005\b\u008a\u0001\u0010|\u001a\u0005\b\u008b\u0001\u0010~R!\u0010\u0091\u0001\u001a\u00030\u008c\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0019\u0010\u0092\u0001\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001¨\u0006\u0097\u0001"}, m26487d2 = {"Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Lkotlin/Function0;", "", "onProfileClicked", "onEditProfileClicked", "onSocialOnboardingClicked", "onSubscriptionOfferClicked", "onSubscriptionUpgradeFamilyClicked", "onSubscriptionManageClicked", "onSubscriptionFamilyClicked", "onSubscriptionPaymentClicked", "onSubscriptionCountryClicked", "onSubscriptionRedeemClicked", "onPaymentHistoryClicked", "onNotificationsManageClicked", "Lkotlin/Function1;", "", "onFriendsContactsToggled", "onFriendsAllowToggled", "onSdkAppsClicked", "onSignOutClicked", "", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "(Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/l;Loi/a;Loi/a;)Ljava/util/List;", "isAllowed", "setContactCheckAllowed", "(Z)V", "isDiscoverable", "setDiscoverableByContact", "loadInitialDataIfNeeded", "()V", "onSignOut", "signOut", "(Loi/a;)V", "isOpen", "setSignOutDialogOpen", "Lcom/apple/android/music/storeapi/model/UserProfile;", "getProfile", "()Lcom/apple/android/music/storeapi/model/UserProfile;", "Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;", "profile", "isSocialOnboarded", "onClick", "Lcom/apple/android/music/settings2/model/b$a;", "getUserProfilePreference", "(Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;ZLoi/a;)Lcom/apple/android/music/settings2/model/b$a;", "getSignedOutAccountPreference", "()Lcom/apple/android/music/settings2/model/b$a;", "signIn", "getSocialCategory", "(Loi/a;)Lcom/apple/android/music/settings2/model/b$a;", "onOfferClicked", "onUpgradeFamilyClicked", "onManageClicked", "onFamilyClicked", "onPaymentClicked", "onCountryClicked", "onRedeemClicked", "getSubscriptionCategory", "(Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;", "Lcom/apple/android/music/settings2/model/b$b;", "familyItem", "(Loi/a;)Lcom/apple/android/music/settings2/model/b$b;", "LSa/f0;", "state", "upgradeToFamilyItem", "(LSa/f0;Loi/a;)Lcom/apple/android/music/settings2/model/b$b;", "subscribeItem", "getNotificationsCategory", "onContactsToggled", "onAllowToggled", "getFriendsCategory", "(Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;Loi/l;Loi/l;)Lcom/apple/android/music/settings2/model/b$a;", "", "attribute", "value", "updateProfile", "(Ljava/lang/String;Z)V", "getOthersCategory", "(Loi/a;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;", "loadSocialProfile", "Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$d;", "inputs", "resolveSubscriptionOfferState", "(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "context", "isPlayBilling", "fallbackPurchaseTitle", "(Landroid/content/Context;Z)Ljava/lang/String;", "resolvePurchaseTitle", "(Landroid/content/Context;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolveUpgradeSummary", "awaitBagConfig", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isEligibleForFreeTrial", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "what", "Lkotlin/coroutines/Continuation;", "", "block", "catchingNonCancellation", "(Ljava/lang/String;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLinkedApps", "getLinkedAppsSummary", "()Ljava/lang/String;", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "LQj/j0;", "LO2/e;", "_preferencesStateFlow", "LQj/j0;", "LQj/x0;", "preferencesStateFlow", "LQj/x0;", "getPreferencesStateFlow", "()LQj/x0;", "_isSignOutDialogOpen", "isSignOutDialogOpen", "socialProfile", "getSocialProfile", "_isLoggedIn", "isLoggedIn", "LS9/e;", "_musicSDKAccessList", "musicSDKAccessList", "getMusicSDKAccessList", "_subscriptionOfferState", "subscriptionOfferState", "getSubscriptionOfferState", "Lw9/a;", "mediaApi$delegate", "Lai/k;", "getMediaApi", "()Lw9/a;", "mediaApi", "hasLoadedInitialData", "Z", "Companion", "c", "d", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AccountSettingsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final long ACCOUNT_CHANGE_TIMEOUT = 15000;
    private static final long BAG_CONFIG_TIMEOUT = 5000;
    private static final String PRICE_DIFF_TOKEN = "@@priceDiff@@";
    private static final String TAG = "AccountSettingsViewModel";
    private static final String UPGRADE_FAMILY_LOC_KEY = "FUSE.Settings.Upsell.Subscribed.UpgradeFamily.explanation";
    private final InterfaceC4871j0<Boolean> _isLoggedIn;
    private final InterfaceC4871j0<Boolean> _isSignOutDialogOpen;
    private final InterfaceC4871j0<List<C5762e>> _musicSDKAccessList;
    private final InterfaceC4871j0<AbstractC4310e> _preferencesStateFlow;
    private final InterfaceC4871j0<C5800f0> _subscriptionOfferState;
    private volatile boolean hasLoadedInitialData;
    private final InterfaceC4899x0<Boolean> isLoggedIn;
    private final InterfaceC4899x0<Boolean> isSignOutDialogOpen;

    /* JADX INFO: renamed from: mediaApi$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mediaApi;
    private final InterfaceC4899x0<List<C5762e>> musicSDKAccessList;
    private final InterfaceC4899x0<AbstractC4310e> preferencesStateFlow;
    private final C19374E0 settingsManager;
    private final InterfaceC4899x0<PersonalSocialProfile> socialProfile;
    private final InterfaceC4899x0<C5800f0> subscriptionOfferState;

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$A */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$signOut$2", m24904f = "AccountSettingsViewModel.kt", m24905l = {936, 944}, m24906m = "invokeSuspend")
    public static final class C14982A extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f50966a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21222a<Unit> f50967b;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$A$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$signOut$2$1", m24904f = "AccountSettingsViewModel.kt", m24905l = {947}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super C4589a>, Object> {

            /* JADX INFO: renamed from: a */
            public int f50968a;

            /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$A$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C26183a implements InterfaceC4864g<C4589a> {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC4879n0 f50969a;

                /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$A$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                public static final class C26184a<T> implements InterfaceC4866h {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ InterfaceC4866h f50970a;

                    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$A$a$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: MusicApp */
                    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$signOut$2$1$invokeSuspend$$inlined$filter$1$2", m24904f = "AccountSettingsViewModel.kt", m24905l = {50}, m24906m = "emit")
                    public static final class C26185a extends AbstractC18775c {

                        /* JADX INFO: renamed from: a */
                        public /* synthetic */ Object f50971a;

                        /* JADX INFO: renamed from: b */
                        public int f50972b;

                        public C26185a(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // gi.AbstractC18773a
                        public final Object invokeSuspend(Object obj) {
                            this.f50971a = obj;
                            this.f50972b |= Integer.MIN_VALUE;
                            return C26184a.this.emit(null, this);
                        }
                    }

                    public C26184a(InterfaceC4866h interfaceC4866h) {
                        this.f50970a = interfaceC4866h;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Override // p355Qj.InterfaceC4866h
                    public final Object emit(Object obj, Continuation continuation) {
                        C26185a c26185a;
                        if (continuation instanceof C26185a) {
                            c26185a = (C26185a) continuation;
                            int i10 = c26185a.f50972b;
                            if ((i10 & Integer.MIN_VALUE) != 0) {
                                c26185a.f50972b = i10 - Integer.MIN_VALUE;
                            } else {
                                c26185a = new C26185a(continuation);
                            }
                        } else {
                            c26185a = new C26185a(continuation);
                        }
                        Object obj2 = c26185a.f50971a;
                        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                        int i11 = c26185a.f50972b;
                        if (i11 == 0) {
                            C8541r.m11034b(obj2);
                            if (((C4589a) obj).f15516a == EnumC15618e.ACCOUNT_CHANGE) {
                                c26185a.f50972b = 1;
                                if (this.f50970a.emit(obj, c26185a) == enumC18475a) {
                                    return enumC18475a;
                                }
                            }
                        } else {
                            if (i11 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            C8541r.m11034b(obj2);
                        }
                        return Unit.f64582a;
                    }
                }

                public C26183a(InterfaceC4879n0 interfaceC4879n0) {
                    this.f50969a = interfaceC4879n0;
                }

                @Override // p355Qj.InterfaceC4864g
                public final Object collect(InterfaceC4866h<? super C4589a> interfaceC4866h, Continuation continuation) {
                    Object objCollect = this.f50969a.collect(new C26184a(interfaceC4866h), continuation);
                    return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
                }
            }

            public a() {
                throw null;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(2, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super C4589a> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f50968a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                    return obj;
                }
                C8541r.m11034b(obj);
                C4594f.f15522a.getClass();
                C26183a c26183a = new C26183a(C4594f.f15531j);
                this.f50968a = 1;
                Object objM16692v = C12947Q0.m16692v(c26183a, this);
                return objM16692v == enumC18475a ? enumC18475a : objM16692v;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14982A(InterfaceC21222a<Unit> interfaceC21222a, Continuation<? super C14982A> continuation) {
            super(2, continuation);
            this.f50967b = interfaceC21222a;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14982A(this.f50967b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14982A) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
        
            if (p292Nj.C4076S0.m6185d(p292Nj.C4075S.m6181e(r1), r6, r5) == r0) goto L15;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50966a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C7680e c7680e = C7680e.f26212a;
                this.f50966a = 1;
                if (c7680e.m10215d(this) != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            this.f50967b.invoke();
            return Unit.f64582a;
            int i11 = C2035a.f6615d;
            long jM2908v = C1710a.m2908v(AccountSettingsViewModel.ACCOUNT_CHANGE_TIMEOUT, EnumC2037c.MILLISECONDS);
            a aVar = new a(2, null);
            this.f50966a = 2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$B */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14983B extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AccountSettingsViewModel f50974a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f50975b;

        /* JADX WARN: Illegal instructions before constructor call */
        public C14983B(AccountSettingsViewModel accountSettingsViewModel, String str) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f50974a = accountSettingsViewModel;
            this.f50975b = str;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            C0514b.m950i(this.f50974a, new C14985D(this.f50975b));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$C */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$updateProfile$1", m24904f = "AccountSettingsViewModel.kt", m24905l = {661}, m24906m = "invokeSuspend")
    public static final class C14984C extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f50976a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f50977b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f50978c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14984C(String str, boolean z10, Continuation<? super C14984C> continuation) {
            super(2, continuation);
            this.f50977b = str;
            this.f50978c = z10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14984C(this.f50977b, this.f50978c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14984C) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50976a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C7768q c7768q = C7768q.f26510a;
                Map mapM14318o = C10055G.m14318o(new Pair(this.f50977b, Boolean.valueOf(this.f50978c)));
                this.f50976a = 1;
                c7768q.getClass();
                if (C7768q.m10245d(mapM14318o, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$D */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14985D implements InterfaceC21222a<String> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f50979a;

        public C14985D(String str) {
            this.f50979a = str;
        }

        @Override // p803oi.InterfaceC21222a
        public final String invoke() {
            return "updateProfile: failed to update " + this.f50979a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$1", m24904f = "AccountSettingsViewModel.kt", m24905l = {127}, m24906m = "invokeSuspend")
    public static final class C14986a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f50980a;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$a$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AccountSettingsViewModel f50982a;

            public a(AccountSettingsViewModel accountSettingsViewModel) {
                this.f50982a = accountSettingsViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                Object objEmit = this.f50982a._preferencesStateFlow.emit((AbstractC4310e) obj, continuation);
                return objEmit == EnumC18475a.COROUTINE_SUSPENDED ? objEmit : Unit.f64582a;
            }
        }

        public C14986a(Continuation<? super C14986a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AccountSettingsViewModel.this.new C14986a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14986a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50980a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                AccountSettingsViewModel accountSettingsViewModel = AccountSettingsViewModel.this;
                InterfaceC4864g<AbstractC4310e> data = accountSettingsViewModel.getSettingsManager().f61991a.getData();
                a aVar = new a(accountSettingsViewModel);
                this.f50980a = 1;
                if (data.collect(aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$2", m24904f = "AccountSettingsViewModel.kt", m24905l = {C13449BR.foregroundDrawable}, m24906m = "invokeSuspend")
    public static final class C14987b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f50983a;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$b$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$2$1", m24904f = "AccountSettingsViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21239r<MusicStatus, String, String, Continuation<? super C14989d>, Object> {

            /* JADX INFO: renamed from: a */
            public /* synthetic */ MusicStatus f50985a;

            /* JADX INFO: renamed from: b */
            public /* synthetic */ String f50986b;

            /* JADX INFO: renamed from: c */
            public /* synthetic */ String f50987c;

            @Override // p803oi.InterfaceC21239r
            public final Object invoke(MusicStatus musicStatus, String str, String str2, Continuation<? super C14989d> continuation) {
                a aVar = new a(4, continuation);
                aVar.f50985a = musicStatus;
                aVar.f50986b = str;
                aVar.f50987c = str2;
                return aVar.invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                return new C14989d(this.f50985a, this.f50986b, this.f50987c);
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$b$b */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$2$2", m24904f = "AccountSettingsViewModel.kt", m24905l = {C13449BR.foregroundDrawable}, m24906m = "invokeSuspend")
        public static final class b extends AbstractC18781i implements InterfaceC21237p<C14989d, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f50988a;

            /* JADX INFO: renamed from: b */
            public /* synthetic */ Object f50989b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ AccountSettingsViewModel f50990c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(AccountSettingsViewModel accountSettingsViewModel, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f50990c = accountSettingsViewModel;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                b bVar = new b(this.f50990c, continuation);
                bVar.f50989b = obj;
                return bVar;
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(C14989d c14989d, Continuation<? super Unit> continuation) {
                return ((b) create(c14989d, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f50988a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C14989d c14989d = (C14989d) this.f50989b;
                    this.f50988a = 1;
                    if (this.f50990c.resolveSubscriptionOfferState(c14989d, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
        }

        public C14987b(Continuation<? super C14987b> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AccountSettingsViewModel.this.new C14987b(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14987b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50983a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C19418a1.f62237a.getClass();
                InterfaceC4864g interfaceC4864gM16685o = C12947Q0.m16685o(new C4859d0(new InterfaceC4864g[]{new C19430e1(C19418a1.m25769j().m25678c(C19418a1.f62231D, C19418a1.f62232E)), C19418a1.m25760a(), C19418a1.m25769j().m25678c(C19418a1.f62262z, "")}, new a(4, null)));
                b bVar = new b(AccountSettingsViewModel.this, null);
                this.f50983a = 1;
                if (C12947Q0.m16681k(interfaceC4864gM16685o, bVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14989d {

        /* JADX INFO: renamed from: a */
        public final MusicStatus f50991a;

        /* JADX INFO: renamed from: b */
        public final String f50992b;

        /* JADX INFO: renamed from: c */
        public final String f50993c;

        public C14989d(MusicStatus status, String cipOfferProductCode, String subscriptionPartner) {
            C19981l.m26525g(status, "status");
            C19981l.m26525g(cipOfferProductCode, "cipOfferProductCode");
            C19981l.m26525g(subscriptionPartner, "subscriptionPartner");
            this.f50991a = status;
            this.f50992b = cipOfferProductCode;
            this.f50993c = subscriptionPartner;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C14989d)) {
                return false;
            }
            C14989d c14989d = (C14989d) obj;
            return this.f50991a == c14989d.f50991a && C19981l.m26521c(this.f50992b, c14989d.f50992b) && C19981l.m26521c(this.f50993c, c14989d.f50993c);
        }

        public final int hashCode() {
            return this.f50993c.hashCode() + C2448C.m3853a(this.f50991a.hashCode() * 31, 31, this.f50992b);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("OfferInputs(status=");
            sb2.append(this.f50991a);
            sb2.append(", cipOfferProductCode=");
            sb2.append(this.f50992b);
            sb2.append(", subscriptionPartner=");
            return C2446B.m3847a(sb2, this.f50993c, ")");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C14990e {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f50994a;

        static {
            int[] iArr = new int[MusicReason.values().length];
            try {
                iArr[MusicReason.FAMILY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MusicReason.MEMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MusicReason.STUDENT_INDIVIDUAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MusicReason.INDIVIDUAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f50994a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.AccountSettingsViewModel", m24904f = "AccountSettingsViewModel.kt", m24905l = {862}, m24906m = "awaitBagConfig")
    public static final class C14991f extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f50995a;

        /* JADX INFO: renamed from: c */
        public int f50997c;

        public C14991f(Continuation<? super C14991f> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f50995a = obj;
            this.f50997c |= Integer.MIN_VALUE;
            return AccountSettingsViewModel.this.awaitBagConfig(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$awaitBagConfig$2", m24904f = "AccountSettingsViewModel.kt", m24905l = {863}, m24906m = "invokeSuspend")
    public static final class C14992g extends AbstractC18781i implements InterfaceC21233l<Continuation<? super BagConfig>, Object> {

        /* JADX INFO: renamed from: a */
        public int f50998a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ConfigurationStore f50999b;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$g$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$awaitBagConfig$2$1", m24904f = "AccountSettingsViewModel.kt", m24905l = {864, 864}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super BagConfig>, Object> {

            /* JADX INFO: renamed from: a */
            public int f51000a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ ConfigurationStore f51001b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ConfigurationStore configurationStore, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f51001b = configurationStore;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f51001b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super BagConfig> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f51000a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    this.f51000a = 1;
                    obj = ConfigurationStore.bagConfigFlow$default(this.f51001b, false, this, 1, null);
                    if (obj != enumC18475a) {
                    }
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                    return obj;
                }
                C8541r.m11034b(obj);
                this.f51000a = 2;
                Object objM16692v = C12947Q0.m16692v((InterfaceC4864g) obj, this);
                return objM16692v == enumC18475a ? enumC18475a : objM16692v;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14992g(ConfigurationStore configurationStore, Continuation<? super C14992g> continuation) {
            super(1, continuation);
            this.f50999b = configurationStore;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C14992g(this.f50999b, continuation);
        }

        @Override // p803oi.InterfaceC21233l
        public final Object invoke(Continuation<? super BagConfig> continuation) {
            return ((C14992g) create(continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50998a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            int i11 = C2035a.f6615d;
            long jM2908v = C1710a.m2908v(5000L, EnumC2037c.MILLISECONDS);
            a aVar = new a(this.f50999b, null);
            this.f50998a = 1;
            Object objM6185d = C4076S0.m6185d(C4075S.m6181e(jM2908v), aVar, this);
            return objM6185d == enumC18475a ? enumC18475a : objM6185d;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.AccountSettingsViewModel", m24904f = "AccountSettingsViewModel.kt", m24905l = {885}, m24906m = "catchingNonCancellation")
    public static final class C14993h<T> extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f51002a;

        /* JADX INFO: renamed from: c */
        public int f51004c;

        public C14993h(Continuation<? super C14993h> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f51002a = obj;
            this.f51004c |= Integer.MIN_VALUE;
            return AccountSettingsViewModel.this.catchingNonCancellation(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14994i extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = AccountSettingsViewModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$j */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$getLinkedApps$1", m24904f = "AccountSettingsViewModel.kt", m24905l = {902}, m24906m = "invokeSuspend")
    public static final class C14995j extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public InterfaceC4871j0 f51005a;

        /* JADX INFO: renamed from: b */
        public int f51006b;

        public C14995j(Continuation<? super C14995j> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AccountSettingsViewModel.this.new C14995j(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14995j) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4871j0 interfaceC4871j0;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51006b;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                AccountSettingsViewModel accountSettingsViewModel = AccountSettingsViewModel.this;
                InterfaceC4871j0 interfaceC4871j1 = accountSettingsViewModel._musicSDKAccessList;
                InterfaceC24474a mediaApi = accountSettingsViewModel.getMediaApi();
                this.f51005a = interfaceC4871j1;
                this.f51006b = 1;
                obj = mediaApi.mo30567E(this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
                interfaceC4871j0 = interfaceC4871j1;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4871j0 = this.f51005a;
                C8541r.m11034b(obj);
            }
            C5761d c5761d = (C5761d) obj;
            List<C5762e> list = c5761d != null ? c5761d.f19445c : null;
            if (list == null) {
                list = C10085x.f36819a;
            }
            interfaceC4871j0.setValue(list);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$k */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.AccountSettingsViewModel", m24904f = "AccountSettingsViewModel.kt", m24905l = {870}, m24906m = "isEligibleForFreeTrial")
    public static final class C14996k extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f51008a;

        /* JADX INFO: renamed from: c */
        public int f51010c;

        public C14996k(Continuation<? super C14996k> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f51008a = obj;
            this.f51010c |= Integer.MIN_VALUE;
            return AccountSettingsViewModel.this.isEligibleForFreeTrial(false, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$l */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$isEligibleForFreeTrial$response$1", m24904f = "AccountSettingsViewModel.kt", m24905l = {872}, m24906m = "invokeSuspend")
    public static final class C14997l extends AbstractC18781i implements InterfaceC21233l<Continuation<? super CommerceOffersResponse>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51011a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f51013c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14997l(boolean z10, Continuation<? super C14997l> continuation) {
            super(1, continuation);
            this.f51013c = z10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AccountSettingsViewModel.this.new C14997l(this.f51013c, continuation);
        }

        @Override // p803oi.InterfaceC21233l
        public final Object invoke(Continuation<? super CommerceOffersResponse> continuation) {
            return ((C14997l) create(continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51011a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            Context applicationContext = AccountSettingsViewModel.this.getApplication().getApplicationContext();
            C19981l.m26524f(applicationContext, "getApplicationContext(...)");
            C2850b.f9349c = this.f51013c;
            synchronized (C19965G.f64588a.mo26494b(C2850b.class)) {
                try {
                    if (C2850b.f9350d == null) {
                        C2850b.f9350d = new C2850b(applicationContext);
                    }
                    Unit unit = Unit.f64582a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            C2850b c2850b = C2850b.f9350d;
            if (c2850b == null) {
                C19981l.m26531m("INSTANCE");
                throw null;
            }
            this.f51011a = 1;
            Object offers = c2850b.getOffers(this);
            return offers == enumC18475a ? enumC18475a : offers;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14998m extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AccountSettingsViewModel f51014a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C14998m(AccountSettingsViewModel accountSettingsViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f51014a = accountSettingsViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            C0514b.m950i(this.f51014a, C15000o.f51016a);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$n */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$loadSocialProfile$1", m24904f = "AccountSettingsViewModel.kt", m24905l = {722}, m24906m = "invokeSuspend")
    public static final class C14999n extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51015a;

        public C14999n() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14999n(2, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14999n) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51015a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C7768q c7768q = C7768q.f26510a;
                this.f51015a = 1;
                if (c7768q.m10246b(false, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$o */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15000o implements InterfaceC21222a<String> {

        /* JADX INFO: renamed from: a */
        public static final C15000o f51016a = new C15000o();

        @Override // p803oi.InterfaceC21222a
        public final /* bridge */ /* synthetic */ String invoke() {
            return "loadSocialProfile: Error when fetching user social profile";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$p */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.AccountSettingsViewModel", m24904f = "AccountSettingsViewModel.kt", m24905l = {815, 822, 826}, m24906m = "resolvePurchaseTitle")
    public static final class C15001p extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public Object f51017a;

        /* JADX INFO: renamed from: b */
        public Context f51018b;

        /* JADX INFO: renamed from: c */
        public boolean f51019c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f51020d;

        /* JADX INFO: renamed from: f */
        public int f51022f;

        public C15001p(Continuation<? super C15001p> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f51020d = obj;
            this.f51022f |= Integer.MIN_VALUE;
            return AccountSettingsViewModel.this.resolvePurchaseTitle(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$q */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$resolvePurchaseTitle$offerString$1", m24904f = "AccountSettingsViewModel.kt", m24905l = {816}, m24906m = "invokeSuspend")
    public static final class C15002q extends AbstractC18781i implements InterfaceC21233l<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51023a;

        public C15002q() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C15002q(1, continuation);
        }

        @Override // p803oi.InterfaceC21233l
        public final Object invoke(Continuation<? super String> continuation) {
            return ((C15002q) create(continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Throwable {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51023a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            C4777a c4777a = C4777a.f15977a;
            this.f51023a = 1;
            c4777a.getClass();
            C7858c c7858c = C4087Y.f13770a;
            Object objM6224f = C4101g.m6224f(ExecutorC7857b.f26834b, new C4779c("FUSE.UpsellBanner.Subscribe.Short", null), this);
            return objM6224f == enumC18475a ? enumC18475a : objM6224f;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$r */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$resolveSubscriptionOfferState$2", m24904f = "AccountSettingsViewModel.kt", m24905l = {780, 783}, m24906m = "invokeSuspend")
    public static final class C15003r extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51024a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C14989d f51026c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15003r(C14989d c14989d, Continuation<? super C15003r> continuation) {
            super(2, continuation);
            this.f51026c = c14989d;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AccountSettingsViewModel.this.new C15003r(this.f51026c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15003r) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:35:0x0078  */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x00a1, code lost:
        
            if (r14 == r0) goto L57;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x00c8, code lost:
        
            if (r14 == r0) goto L57;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            boolean z10;
            Object value;
            Object value2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51024a;
            AccountSettingsViewModel accountSettingsViewModel = AccountSettingsViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                Context applicationContext = accountSettingsViewModel.getApplication().getApplicationContext();
                C19981l.m26522d(applicationContext);
                boolean zM19439v = C15564i.m19439v(applicationContext);
                C14989d c14989d = this.f51026c;
                boolean z11 = false;
                boolean z12 = c14989d.f50992b.length() > 0;
                String str = c14989d.f50993c;
                boolean z13 = z12 || (str.length() > 0 && !C19981l.m26521c(str, "google-play"));
                MusicStatus musicStatus = MusicStatus.ENABLED;
                MusicStatus musicStatus2 = c14989d.f50991a;
                boolean z14 = (musicStatus2 == musicStatus || musicStatus2 == MusicStatus.UNLINKED) ? false : true;
                if (musicStatus2 == musicStatus) {
                    C4777a.f15977a.getClass();
                    if (C4777a.m7055i()) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                } else {
                    z10 = false;
                }
                String unused = AccountSettingsViewModel.TAG;
                Objects.toString(musicStatus2);
                if (z14 && !z13) {
                    z11 = true;
                }
                accountSettingsViewModel._subscriptionOfferState.setValue(new C5800f0(4, z11 ? accountSettingsViewModel.fallbackPurchaseTitle(applicationContext, zM19439v) : null, z13));
                if (z11) {
                    this.f51024a = 1;
                    obj = accountSettingsViewModel.resolvePurchaseTitle(applicationContext, zM19439v, this);
                } else if (z10 && !z13) {
                    this.f51024a = 2;
                    obj = accountSettingsViewModel.resolveUpgradeSummary(applicationContext, zM19439v, this);
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
                String str2 = (String) obj;
                InterfaceC4871j0 interfaceC4871j0 = accountSettingsViewModel._subscriptionOfferState;
                do {
                    value = interfaceC4871j0.getValue();
                } while (!interfaceC4871j0.compareAndSet(value, C5800f0.m8309a((C5800f0) value, str2, null, 5)));
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                String str3 = (String) obj;
                InterfaceC4871j0 interfaceC4871j1 = accountSettingsViewModel._subscriptionOfferState;
                do {
                    value2 = interfaceC4871j1.getValue();
                } while (!interfaceC4871j1.compareAndSet(value2, C5800f0.m8309a((C5800f0) value2, null, str3, 3)));
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$s */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.AccountSettingsViewModel", m24904f = "AccountSettingsViewModel.kt", m24905l = {841, 845, 849}, m24906m = "resolveUpgradeSummary")
    public static final class C15004s extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public Object f51027a;

        /* JADX INFO: renamed from: b */
        public Context f51028b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f51029c;

        /* JADX INFO: renamed from: e */
        public int f51031e;

        public C15004s(Continuation<? super C15004s> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f51029c = obj;
            this.f51031e |= Integer.MIN_VALUE;
            return AccountSettingsViewModel.this.resolveUpgradeSummary(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$t */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$resolveUpgradeSummary$2", m24904f = "AccountSettingsViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C15005t extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super String>, Object> {
        public C15005t() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C15005t(2, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super String> continuation) {
            return ((C15005t) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            C19418a1.f62237a.getClass();
            return (String) C19418a1.m25769j().m25679d(C19418a1.f62234G, "");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$u */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$resolveUpgradeSummary$locString$1", m24904f = "AccountSettingsViewModel.kt", m24905l = {850}, m24906m = "invokeSuspend")
    public static final class C15006u extends AbstractC18781i implements InterfaceC21233l<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51032a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Context f51033b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15006u(Context context, Continuation<? super C15006u> continuation) {
            super(1, continuation);
            this.f51033b = context;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C15006u(this.f51033b, continuation);
        }

        @Override // p803oi.InterfaceC21233l
        public final Object invoke(Continuation<? super String> continuation) {
            return ((C15006u) create(continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51032a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            C15500I0 c15500i0 = C15500I0.f52516a;
            this.f51032a = 1;
            c15500i0.getClass();
            C19981l.m26524f(this.f51033b.getApplicationContext(), "getApplicationContext(...)");
            Object objM19346k = C15500I0.m19346k(AccountSettingsViewModel.UPGRADE_FAMILY_LOC_KEY, true, this);
            return objM19346k == enumC18475a ? enumC18475a : objM19346k;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$v */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$resolveUpgradeSummary$priceDiff$1", m24904f = "AccountSettingsViewModel.kt", m24905l = {846}, m24906m = "invokeSuspend")
    public static final class C15007v extends AbstractC18781i implements InterfaceC21233l<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51034a;

        public C15007v() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C15007v(1, continuation);
        }

        @Override // p803oi.InterfaceC21233l
        public final Object invoke(Continuation<? super String> continuation) {
            return ((C15007v) create(continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51034a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4777a c4777a = C4777a.f15977a;
                this.f51034a = 1;
                c4777a.getClass();
                obj = C4777a.m7053g(true, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return ((SubscriptionOffers) obj).getFormattedPriceDiff();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$w */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15008w extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AccountSettingsViewModel f51035a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C15008w(AccountSettingsViewModel accountSettingsViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f51035a = accountSettingsViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            C0514b.m950i(this.f51035a, C15010y.f51038a);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$x */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.AccountSettingsViewModel$signIn$1", m24904f = "AccountSettingsViewModel.kt", m24905l = {C13449BR.pointerCenterX}, m24906m = "invokeSuspend")
    public static final class C15009x extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51036a;

        public C15009x(Continuation<? super C15009x> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AccountSettingsViewModel.this.new C15009x(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15009x) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51036a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C7680e c7680e = C7680e.f26212a;
                this.f51036a = 1;
                obj = C7680e.m10212c(c7680e, null, this, 3);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            AccountSettingsViewModel.this._isLoggedIn.setValue(bool);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$y */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15010y implements InterfaceC21222a<String> {

        /* JADX INFO: renamed from: a */
        public static final C15010y f51038a = new C15010y();

        @Override // p803oi.InterfaceC21222a
        public final /* bridge */ /* synthetic */ String invoke() {
            return "signIn: failed";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AccountSettingsViewModel$z */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15011z extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC21222a f51039a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C15011z(InterfaceC21222a interfaceC21222a) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f51039a = interfaceC21222a;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = AccountSettingsViewModel.TAG;
            this.f51039a.invoke();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountSettingsViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.settingsManager = ((AppleMusicApplication) application).m15187e();
        C4901y0 c4901y0M7132a = C4903z0.m7132a(null);
        this._preferencesStateFlow = c4901y0M7132a;
        this.preferencesStateFlow = C12947Q0.m16676f(c4901y0M7132a);
        C4901y0 c4901y0M7132a2 = C4903z0.m7132a(Boolean.FALSE);
        this._isSignOutDialogOpen = c4901y0M7132a2;
        this.isSignOutDialogOpen = C12947Q0.m16676f(c4901y0M7132a2);
        C7768q.f26510a.getClass();
        this.socialProfile = C7768q.f26513d;
        C4901y0 c4901y0M7132a3 = C4903z0.m7132a(Boolean.valueOf(C0767v.m1394e().m26791a().isLoggedIn()));
        this._isLoggedIn = c4901y0M7132a3;
        this.isLoggedIn = C12947Q0.m16676f(c4901y0M7132a3);
        C4901y0 c4901y0M7132a4 = C4903z0.m7132a(null);
        this._musicSDKAccessList = c4901y0M7132a4;
        this.musicSDKAccessList = C12947Q0.m16676f(c4901y0M7132a4);
        C4901y0 c4901y0M7132a5 = C4903z0.m7132a(new C5800f0(7, (String) null, false));
        this._subscriptionOfferState = c4901y0M7132a5;
        this.subscriptionOfferState = C12947Q0.m16676f(c4901y0M7132a5);
        this.mediaApi = C8535l.m11031b(new C5805j(0));
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C14986a(null), 3);
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C14987b(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object awaitBagConfig(Continuation<? super Boolean> continuation) {
        C14991f c14991f;
        if (continuation instanceof C14991f) {
            c14991f = (C14991f) continuation;
            int i10 = c14991f.f50997c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c14991f.f50997c = i10 - Integer.MIN_VALUE;
            } else {
                c14991f = new C14991f(continuation);
            }
        } else {
            c14991f = new C14991f(continuation);
        }
        Object objCatchingNonCancellation = c14991f.f50995a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c14991f.f50997c;
        if (i11 == 0) {
            C8541r.m11034b(objCatchingNonCancellation);
            ConfigurationStore configurationStoreM26792d = C0767v.m1394e().m26792d();
            if (configurationStoreM26792d.lastBagConfig() != null) {
                return Boolean.TRUE;
            }
            C14992g c14992g = new C14992g(configurationStoreM26792d, null);
            c14991f.f50997c = 1;
            objCatchingNonCancellation = catchingNonCancellation("awaitBagConfig", c14992g, c14991f);
            if (objCatchingNonCancellation == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objCatchingNonCancellation);
        }
        return Boolean.valueOf(objCatchingNonCancellation != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final <T> Object catchingNonCancellation(String str, InterfaceC21233l<? super Continuation<? super T>, ? extends Object> interfaceC21233l, Continuation<? super T> continuation) {
        C14993h c14993h;
        if (continuation instanceof C14993h) {
            c14993h = (C14993h) continuation;
            int i10 = c14993h.f51004c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c14993h.f51004c = i10 - Integer.MIN_VALUE;
            } else {
                c14993h = new C14993h(continuation);
            }
        } else {
            c14993h = new C14993h(continuation);
        }
        Object obj = c14993h.f51002a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c14993h.f51004c;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            c14993h.f51004c = 1;
            Object objInvoke = interfaceC21233l.invoke(c14993h);
            return objInvoke == enumC18475a ? enumC18475a : objInvoke;
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String fallbackPurchaseTitle(Context context, boolean isPlayBilling) {
        if (!isPlayBilling) {
            String string = context.getString(R.string.default_welcome_button);
            C19981l.m26524f(string, "getString(...)");
            return string;
        }
        if (C19418a1.m25763d()) {
            String string2 = context.getString(R.string.upsell_button_freetrial);
            C19981l.m26522d(string2);
            return string2;
        }
        String string3 = context.getString(R.string.upsell_button_no_freetrial);
        C19981l.m26522d(string3);
        return string3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000f  */
    private final AbstractC15100b.b familyItem(InterfaceC21222a<Unit> onClick) {
        boolean z10;
        Boolean bool;
        SubscriptionStatusFamily subscriptionStatusFamilyM25764e = C19418a1.m25764e();
        boolean zBooleanValue = false;
        if (subscriptionStatusFamilyM25764e != null) {
            z10 = subscriptionStatusFamilyM25764e.getHasFamily();
        }
        if (!z10) {
            AbstractC4310e abstractC4310e = (AbstractC4310e) C19418a1.f62235H.getValue();
            if (abstractC4310e != null && (bool = (Boolean) abstractC4310e.mo6534c(C19418a1.f62247k)) != null) {
                zBooleanValue = bool.booleanValue();
            }
            if (!zBooleanValue) {
                return null;
            }
        }
        String string = getApplication().getApplicationContext().getString(z10 ? R.string.account_settings_subscription_active_family_setup : R.string.account_settings_subscription_active_family_not_setup);
        C19981l.m26524f(string, "getString(...)");
        return new AbstractC15100b.b.C26191b(string, null, false, null, null, onClick, 382);
    }

    private final AbstractC15100b.a getFriendsCategory(PersonalSocialProfile profile, InterfaceC21233l<? super Boolean, Unit> onContactsToggled, InterfaceC21233l<? super Boolean, Unit> onAllowToggled) {
        boolean z10 = false;
        boolean z11 = profile != null && profile.isContactCheckAllowed();
        if (profile != null && profile.isDiscoverableByContact()) {
            z10 = true;
        }
        String string = getApplication().getApplicationContext().getString(R.string.account_settings_social_find_friends);
        C19981l.m26524f(string, "getString(...)");
        String string2 = getApplication().getApplicationContext().getString(R.string.account_settings_social_find_friends_contacts_title);
        C19981l.m26524f(string2, "getString(...)");
        AbstractC15100b.b.e eVar = new AbstractC15100b.b.e(z11, string2, getApplication().getApplicationContext().getString(R.string.account_settings_social_find_friends_contacts_summary), false, onContactsToggled, 8);
        String string3 = getApplication().getApplicationContext().getString(R.string.account_settings_social_find_friends_allow_find_title);
        C19981l.m26524f(string3, "getString(...)");
        return new AbstractC15100b.a(string, C10076o.m14390t(eVar, new AbstractC15100b.b.e(z10, string3, getApplication().getApplicationContext().getString(R.string.account_settings_social_find_friends_allow_find_summary), false, onAllowToggled, 8)), null, 58);
    }

    private final void getLinkedApps() {
        C14994i c14994i = new C14994i(InterfaceC4046D.a.f13735a);
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(c14994i), null, new C14995j(null), 2);
    }

    private final String getLinkedAppsSummary() {
        List<C5762e> value = this._musicSDKAccessList.getValue();
        int size = value != null ? value.size() : 0;
        if (size != 1) {
            return size != 2 ? getApplication().getApplicationContext().getResources().getQuantityString(R.plurals.account_settings_sdk_apps_summary, size, Integer.valueOf(size)) : getApplication().getApplicationContext().getString(R.string.account_settings_sdk_apps_summary_two);
        }
        return getApplication().getApplicationContext().getString(R.string.account_settings_sdk_apps_summary_one);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC24474a getMediaApi() {
        return (InterfaceC24474a) this.mediaApi.getValue();
    }

    private final AbstractC15100b.a getNotificationsCategory(InterfaceC21222a<Unit> onManageClicked) {
        String string = getApplication().getApplicationContext().getString(R.string.account_settings_category_notifications);
        C19981l.m26524f(string, "getString(...)");
        String string2 = getApplication().getApplicationContext().getString(R.string.account_settings_category_notifications_summary);
        String string3 = getApplication().getApplicationContext().getString(R.string.account_settings_notifications_manage);
        C19981l.m26524f(string3, "getString(...)");
        return new AbstractC15100b.a(string, C0354c.m568l(new AbstractC15100b.b.C26191b(string3, null, false, null, null, onManageClicked, 382)), string2, 50);
    }

    private final AbstractC15100b.a getOthersCategory(InterfaceC21222a<Unit> onSdkAppsClicked, InterfaceC21222a<Unit> onSignOutClicked) {
        ArrayList arrayList = new ArrayList();
        List<C5762e> value = this._musicSDKAccessList.getValue();
        if (value != null && !value.isEmpty()) {
            String string = getApplication().getApplicationContext().getString(R.string.account_settings_sdk_apps_title);
            C19981l.m26524f(string, "getString(...)");
            arrayList.add(new AbstractC15100b.b.C26191b(string, getLinkedAppsSummary(), false, null, null, onSdkAppsClicked, C13449BR.sharedPlaylist));
        }
        if (this._isLoggedIn.getValue().booleanValue()) {
            String string2 = getApplication().getApplicationContext().getString(R.string.account_sign_out);
            C19981l.m26524f(string2, "getString(...)");
            arrayList.add(new AbstractC15100b.b.C26191b(string2, C0767v.m1394e().m26791a().userEmail(), false, null, null, onSignOutClicked, 506));
        }
        return new AbstractC15100b.a(null, arrayList, null, 59);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List getPreferenceItems$default(AccountSettingsViewModel accountSettingsViewModel, InterfaceC21222a interfaceC21222a, InterfaceC21222a interfaceC21222a2, InterfaceC21222a interfaceC21222a3, InterfaceC21222a interfaceC21222a4, InterfaceC21222a interfaceC21222a5, InterfaceC21222a interfaceC21222a6, InterfaceC21222a interfaceC21222a7, InterfaceC21222a interfaceC21222a8, InterfaceC21222a interfaceC21222a9, InterfaceC21222a interfaceC21222a10, InterfaceC21222a interfaceC21222a11, InterfaceC21222a interfaceC21222a12, InterfaceC21233l interfaceC21233l, InterfaceC21233l interfaceC21233l2, InterfaceC21222a interfaceC21222a13, InterfaceC21222a interfaceC21222a14, int i10, Object obj) {
        InterfaceC21222a c5806k;
        InterfaceC21222a interfaceC21222a15;
        InterfaceC21222a c5005b = (i10 & 1) != 0 ? new C5005b(1) : interfaceC21222a;
        InterfaceC21222a c5807l = (i10 & 2) != 0 ? new C5807l(0) : interfaceC21222a2;
        InterfaceC21222a c5808m = (i10 & 4) != 0 ? new C5808m(0) : interfaceC21222a3;
        InterfaceC21222a c5809n = (i10 & 8) != 0 ? new C5809n(0) : interfaceC21222a4;
        InterfaceC21222a c5795d = (i10 & 16) != 0 ? new C5795d(0) : interfaceC21222a5;
        InterfaceC21222a c5797e = (i10 & 32) != 0 ? new C5797e(0) : interfaceC21222a6;
        InterfaceC21222a c5799f = (i10 & 64) != 0 ? new C5799f(0) : interfaceC21222a7;
        InterfaceC21222a c0708p = (i10 & 128) != 0 ? new C0708p(1) : interfaceC21222a8;
        InterfaceC21222a c5801g = (i10 & 256) != 0 ? new C5801g(0) : interfaceC21222a9;
        InterfaceC21222a c5803h = (i10 & 512) != 0 ? new C5803h(0) : interfaceC21222a10;
        InterfaceC21222a c1552h = (i10 & 1024) != 0 ? new C1552h(1) : interfaceC21222a11;
        InterfaceC21222a c3564b = (i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? new C3564b(1) : interfaceC21222a12;
        InterfaceC21233l c2112g1 = (i10 & 4096) != 0 ? new C2112g1(2) : interfaceC21233l;
        InterfaceC21233l c2115h1 = (i10 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 ? new C2115h1(1) : interfaceC21233l2;
        InterfaceC21222a c3423p = (i10 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 ? new C3423p(1) : interfaceC21222a13;
        if ((i10 & 32768) != 0) {
            interfaceC21222a15 = c5005b;
            c5806k = new C5806k(0);
        } else {
            c5806k = interfaceC21222a14;
            interfaceC21222a15 = c5005b;
        }
        return accountSettingsViewModel.getPreferenceItems(interfaceC21222a15, c5807l, c5808m, c5809n, c5795d, c5797e, c5799f, c0708p, c5801g, c5803h, c1552h, c3564b, c2112g1, c2115h1, c3423p, c5806k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$13(boolean z10) {
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$14(boolean z10) {
        return Unit.f64582a;
    }

    private final UserProfile getProfile() {
        return C0767v.m1394e().m26797i().userProfile(C2454F.m3864b());
    }

    private final AbstractC15100b.a getSignedOutAccountPreference() {
        String string = getApplication().getApplicationContext().getString(R.string.sign_in);
        C19981l.m26524f(string, "getString(...)");
        return new AbstractC15100b.a(null, C0354c.m568l(new AbstractC15100b.b.C26191b(string, null, false, null, null, new C1550f(this, 1), 382)), null, 59);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getSignedOutAccountPreference$lambda$19(AccountSettingsViewModel accountSettingsViewModel) {
        accountSettingsViewModel.signIn();
        return Unit.f64582a;
    }

    private final AbstractC15100b.a getSocialCategory(InterfaceC21222a<Unit> onSocialOnboardingClicked) {
        String string = getApplication().getApplicationContext().getString(R.string.account_settings_social_onboarding);
        C19981l.m26524f(string, "getString(...)");
        return new AbstractC15100b.a(null, C0354c.m568l(new AbstractC15100b.b.C26191b(string, getApplication().getApplicationContext().getString(R.string.account_settings_social_onboarding_summary), false, null, null, onSocialOnboardingClicked, C13449BR.sharedPlaylist)), null, 59);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0075  */
    private final AbstractC15100b.a getSubscriptionCategory(InterfaceC21222a<Unit> onOfferClicked, InterfaceC21222a<Unit> onUpgradeFamilyClicked, InterfaceC21222a<Unit> onManageClicked, InterfaceC21222a<Unit> onFamilyClicked, InterfaceC21222a<Unit> onPaymentClicked, InterfaceC21222a<Unit> onCountryClicked, InterfaceC21222a<Unit> onRedeemClicked, InterfaceC21222a<Unit> onPaymentHistoryClicked) {
        boolean z10;
        Collection collectionM568l;
        Boolean bool;
        Boolean bool2;
        Context applicationContext = getApplication().getApplicationContext();
        BagConfig bagConfigM3016b = C1787a.m3016b();
        boolean z11 = bagConfigM3016b != null && bagConfigM3016b.getConsumptionOnlyMode();
        C5800f0 value = this._subscriptionOfferState.getValue();
        C19981l.m26522d(applicationContext);
        boolean zM19439v = C15564i.m19439v(applicationContext);
        C4901y0 c4901y0 = C19418a1.f62235H;
        AbstractC4310e abstractC4310e = (AbstractC4310e) c4901y0.getValue();
        boolean zBooleanValue = (abstractC4310e == null || (bool2 = (Boolean) abstractC4310e.mo6534c(C19418a1.f62247k)) == null) ? false : bool2.booleanValue();
        C4777a.f15977a.getClass();
        if (C4777a.m7055i()) {
            z10 = false;
        } else {
            if (zBooleanValue) {
                AbstractC4310e abstractC4310e2 = (AbstractC4310e) c4901y0.getValue();
                if (!((abstractC4310e2 == null || (bool = (Boolean) abstractC4310e2.mo6534c(C19418a1.f62260x)) == null) ? false : bool.booleanValue())) {
                    z10 = false;
                }
            }
            z10 = true;
        }
        if (C4777a.m7054h() && !C4777a.m7055i()) {
            int i10 = C14990e.f50994a[C19418a1.m25767h().ordinal()];
            if (i10 == 1) {
                collectionM568l = C10075n.m14356P(new AbstractC15100b.b[]{getSubscriptionCategory$item(applicationContext, R.string.account_settings_subscription_manage, onManageClicked), getSubscriptionCategory$item(applicationContext, R.string.account_settings_subscription_active_family_setup, onFamilyClicked), getSubscriptionCategory$paymentInfoItem(z10, onPaymentClicked, applicationContext)});
            } else if (i10 != 2) {
                collectionM568l = C10085x.f36819a;
                if ((i10 == 3 || i10 == 4) && !z11) {
                    collectionM568l = C10075n.m14356P(new AbstractC15100b.b[]{upgradeToFamilyItem(value, onUpgradeFamilyClicked), getSubscriptionCategory$item(applicationContext, R.string.account_settings_subscription_manage, onManageClicked), getSubscriptionCategory$paymentInfoItem(z10, onPaymentClicked, applicationContext)});
                }
            } else {
                collectionM568l = C0354c.m568l(getSubscriptionCategory$item(applicationContext, R.string.account_settings_subscription_active_family_setup, onFamilyClicked));
            }
        } else if (C4777a.m7056j()) {
            collectionM568l = C4777a.m7055i() ? C0354c.m568l(getSubscriptionCategory$item(applicationContext, R.string.account_settings_subscription_active_family_setup, onFamilyClicked)) : C10076o.m14391u(familyItem(onFamilyClicked));
        } else {
            collectionM568l = C10075n.m14356P(new AbstractC15100b.b[]{subscribeItem(value, onOfferClicked), familyItem(onFamilyClicked)});
        }
        ArrayList arrayList = new ArrayList();
        if (z10) {
            arrayList.add(getSubscriptionCategory$item(applicationContext, R.string.account_country_region, onCountryClicked));
        }
        BagConfig bagConfigM3016b2 = C1787a.m3016b();
        if (bagConfigM3016b2 != null && bagConfigM3016b2.isReceiptsEnabled()) {
            arrayList.add(getSubscriptionCategory$item(applicationContext, R.string.account_payment_history, onPaymentHistoryClicked));
        }
        boolean z12 = !zM19439v || C15564i.m19438u();
        if (!z11 && z12) {
            arrayList.add(getSubscriptionCategory$item(applicationContext, R.string.account_settings_subscription_redeem_code, onRedeemClicked));
        }
        String string = applicationContext.getString(R.string.account_settings_category_subscription);
        C19981l.m26524f(string, "getString(...)");
        return new AbstractC15100b.a(string, C10083v.m14465u0(arrayList, collectionM568l), null, 58);
    }

    private static final AbstractC15100b.b.C26191b getSubscriptionCategory$item(Context context, int i10, InterfaceC21222a<Unit> interfaceC21222a) {
        String string = context.getString(i10);
        C19981l.m26524f(string, "getString(...)");
        return new AbstractC15100b.b.C26191b(string, null, false, null, null, interfaceC21222a, 382);
    }

    private static final AbstractC15100b.b getSubscriptionCategory$paymentInfoItem(boolean z10, InterfaceC21222a<Unit> interfaceC21222a, Context context) {
        String str;
        AbstractC4310e abstractC4310e = (AbstractC4310e) C19418a1.f62235H.getValue();
        if (abstractC4310e == null || (str = (String) abstractC4310e.mo6534c(C19418a1.f62262z)) == null) {
            str = "";
        }
        boolean zM2860Q = C1708A.m2860Q(str);
        if (z10 && zM2860Q) {
            return getSubscriptionCategory$item(context, R.string.account_payment_information, interfaceC21222a);
        }
        return null;
    }

    private final AbstractC15100b.a getUserProfilePreference(PersonalSocialProfile profile, boolean isSocialOnboarded, InterfaceC21222a<Unit> onClick) {
        String str;
        String title = profile != null ? profile.getTitle() : null;
        if (title == null) {
            title = "";
        }
        if (title.length() == 0) {
            UserProfile profile2 = getProfile();
            String name = profile2 != null ? profile2.getName() : null;
            str = name != null ? name : "";
        } else {
            str = title;
        }
        String imageUrl = profile != null ? profile.getImageUrl() : null;
        List listM2871b0 = C1708A.m2871b0(str, new char[]{' '});
        ArrayList arrayList = new ArrayList();
        Iterator it = listM2871b0.iterator();
        while (it.hasNext()) {
            Character chM2884o0 = C1709B.m2884o0((String) it.next());
            String string = chM2884o0 != null ? Character.valueOf(Character.toUpperCase(chM2884o0.charValue())).toString() : null;
            if (string != null) {
                arrayList.add(string);
            }
        }
        return new AbstractC15100b.a(null, C0354c.m568l(new AbstractC15100b.b.a(str, profile != null ? profile.getSubtitle() : null, C10083v.m14454j0(C10083v.m14420G0(arrayList, 2), "", null, null, null, 62), imageUrl, isSocialOnboarded ? null : getApplication().getApplicationContext().getString(R.string.headers_edit), onClick, 650)), null, 59);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object isEligibleForFreeTrial(boolean z10, Continuation<? super Boolean> continuation) {
        C14996k c14996k;
        UserInfo userInfo;
        if (continuation instanceof C14996k) {
            c14996k = (C14996k) continuation;
            int i10 = c14996k.f51010c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c14996k.f51010c = i10 - Integer.MIN_VALUE;
            } else {
                c14996k = new C14996k(continuation);
            }
        } else {
            c14996k = new C14996k(continuation);
        }
        Object objCatchingNonCancellation = c14996k.f51008a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c14996k.f51010c;
        if (i11 == 0) {
            C8541r.m11034b(objCatchingNonCancellation);
            C14997l c14997l = new C14997l(z10, null);
            c14996k.f51010c = 1;
            objCatchingNonCancellation = catchingNonCancellation("isEligibleForFreeTrial", c14997l, c14996k);
            if (objCatchingNonCancellation == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objCatchingNonCancellation);
        }
        CommerceOffersResponse commerceOffersResponse = (CommerceOffersResponse) objCatchingNonCancellation;
        return Boolean.valueOf((commerceOffersResponse == null || (userInfo = commerceOffersResponse.getUserInfo()) == null || !userInfo.isEligibleForFreeTrial()) ? false : true);
    }

    private final void loadSocialProfile() {
        C14998m c14998m = new C14998m(this);
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(c14998m), null, new C14999n(2, null), 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC24474a mediaApi_delegate$lambda$0() {
        return MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:40:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0077, code lost:
    
        if (r12 == r1) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object resolvePurchaseTitle(Context context, boolean z10, Continuation<? super String> continuation) {
        C15001p c15001p;
        Context context2;
        if (continuation instanceof C15001p) {
            c15001p = (C15001p) continuation;
            int i10 = c15001p.f51022f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c15001p.f51022f = i10 - Integer.MIN_VALUE;
            } else {
                c15001p = new C15001p(continuation);
            }
        } else {
            c15001p = new C15001p(continuation);
        }
        Object objAwaitBagConfig = c15001p.f51020d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c15001p.f51022f;
        if (i11 == 0) {
            C8541r.m11034b(objAwaitBagConfig);
            if (z10) {
                c15001p.f51017a = this;
                c15001p.f51018b = context;
                c15001p.f51019c = z10;
                c15001p.f51022f = 2;
                objAwaitBagConfig = awaitBagConfig(c15001p);
                if (objAwaitBagConfig != enumC18475a) {
                    if (!((Boolean) objAwaitBagConfig).booleanValue()) {
                        return this.fallbackPurchaseTitle(context, z10);
                    }
                    c15001p.f51017a = context;
                    c15001p.f51018b = null;
                    c15001p.f51022f = 3;
                    objAwaitBagConfig = this.isEligibleForFreeTrial(z10, c15001p);
                    if (objAwaitBagConfig != enumC18475a) {
                        context2 = context;
                        if (((Boolean) objAwaitBagConfig).booleanValue()) {
                            String string = context2.getString(R.string.upsell_button_freetrial);
                            C19981l.m26522d(string);
                            return string;
                        }
                        String string2 = context2.getString(R.string.upsell_button_no_freetrial);
                        C19981l.m26522d(string2);
                        return string2;
                    }
                }
            } else {
                if (!C19418a1.m25763d()) {
                    String string3 = context.getString(R.string.default_welcome_button);
                    C19981l.m26524f(string3, "getString(...)");
                    return string3;
                }
                C15002q c15002q = new C15002q(1, null);
                c15001p.f51017a = context;
                c15001p.f51022f = 1;
                objAwaitBagConfig = catchingNonCancellation("resolvePurchaseTitle: offer string lookup", c15002q, c15001p);
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            context = (Context) c15001p.f51017a;
            C8541r.m11034b(objAwaitBagConfig);
            String str = (String) objAwaitBagConfig;
            if (str == null) {
                str = "";
            }
            if (str.length() != 0) {
                return str;
            }
            String string4 = context.getString(R.string.default_welcome_button);
            C19981l.m26524f(string4, "getString(...)");
            return string4;
        }
        if (i11 == 2) {
            z10 = c15001p.f51019c;
            context = c15001p.f51018b;
            this = (AccountSettingsViewModel) c15001p.f51017a;
            C8541r.m11034b(objAwaitBagConfig);
            if (!((Boolean) objAwaitBagConfig).booleanValue()) {
                return this.fallbackPurchaseTitle(context, z10);
            }
            c15001p.f51017a = context;
            c15001p.f51018b = null;
            c15001p.f51022f = 3;
            objAwaitBagConfig = this.isEligibleForFreeTrial(z10, c15001p);
            if (objAwaitBagConfig != enumC18475a) {
                context2 = context;
            }
            return enumC18475a;
        }
        if (i11 != 3) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        context2 = (Context) c15001p.f51017a;
        C8541r.m11034b(objAwaitBagConfig);
        if (((Boolean) objAwaitBagConfig).booleanValue()) {
            String string5 = context2.getString(R.string.upsell_button_freetrial);
            C19981l.m26522d(string5);
            return string5;
        }
        String string6 = context2.getString(R.string.upsell_button_no_freetrial);
        C19981l.m26522d(string6);
        return string6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object resolveSubscriptionOfferState(C14989d c14989d, Continuation<? super Unit> continuation) throws Throwable {
        C7858c c7858c = C4087Y.f13770a;
        Object objM6224f = C4101g.m6224f(ExecutorC7857b.f26834b, new C15003r(c14989d, null), continuation);
        return objM6224f == EnumC18475a.COROUTINE_SUSPENDED ? objM6224f : Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x0083  */
    /* JADX WARN: Code duplicated, block: B:36:0x0097  */
    /* JADX WARN: Code duplicated, block: B:39:0x009c  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
    
        if (r10 == r1) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object resolveUpgradeSummary(Context context, boolean z10, Continuation<? super String> continuation) throws Throwable {
        C15004s c15004s;
        String str;
        String str2;
        String str3;
        if (continuation instanceof C15004s) {
            c15004s = (C15004s) continuation;
            int i10 = c15004s.f51031e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c15004s.f51031e = i10 - Integer.MIN_VALUE;
            } else {
                c15004s = new C15004s(continuation);
            }
        } else {
            c15004s = new C15004s(continuation);
        }
        Object objCatchingNonCancellation = c15004s.f51029c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c15004s.f51031e;
        if (i11 == 0) {
            C8541r.m11034b(objCatchingNonCancellation);
            if (z10) {
                C7858c c7858c = C4087Y.f13770a;
                ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                C15005t c15005t = new C15005t(2, null);
                c15004s.f51031e = 1;
                objCatchingNonCancellation = C4101g.m6224f(executorC7857b, c15005t, c15004s);
            } else {
                C15007v c15007v = new C15007v(1, null);
                c15004s.f51027a = this;
                c15004s.f51028b = context;
                c15004s.f51031e = 2;
                objCatchingNonCancellation = catchingNonCancellation("resolveUpgradeSummary: subscription offers lookup", c15007v, c15004s);
                if (objCatchingNonCancellation != enumC18475a) {
                    str = (String) objCatchingNonCancellation;
                    if (str != null) {
                        C15006u c15006u = new C15006u(context, null);
                        c15004s.f51027a = str;
                        c15004s.f51028b = null;
                        c15004s.f51031e = 3;
                        objCatchingNonCancellation = this.catchingNonCancellation("resolveUpgradeSummary: loc lookup", c15006u, c15004s);
                        if (objCatchingNonCancellation != enumC18475a) {
                            str2 = str;
                            str3 = (String) objCatchingNonCancellation;
                            if (str3 == null) {
                                str3 = "";
                            }
                            if (str3.length() != 0) {
                                return C1732w.m2970B(str3, PRICE_DIFF_TOKEN, str2);
                            }
                        }
                    }
                }
            }
            return enumC18475a;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                context = c15004s.f51028b;
                this = (AccountSettingsViewModel) c15004s.f51027a;
                C8541r.m11034b(objCatchingNonCancellation);
                str = (String) objCatchingNonCancellation;
                if (str != null) {
                    C15006u c15006u2 = new C15006u(context, null);
                    c15004s.f51027a = str;
                    c15004s.f51028b = null;
                    c15004s.f51031e = 3;
                    objCatchingNonCancellation = this.catchingNonCancellation("resolveUpgradeSummary: loc lookup", c15006u2, c15004s);
                    if (objCatchingNonCancellation != enumC18475a) {
                        str2 = str;
                    }
                    return enumC18475a;
                }
            } else {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = (String) c15004s.f51027a;
                C8541r.m11034b(objCatchingNonCancellation);
            }
            str3 = (String) objCatchingNonCancellation;
            if (str3 == null) {
                str3 = "";
            }
            if (str3.length() != 0) {
                return C1732w.m2970B(str3, PRICE_DIFF_TOKEN, str2);
            }
        } else {
            C8541r.m11034b(objCatchingNonCancellation);
            CharSequence charSequence = (CharSequence) objCatchingNonCancellation;
            if (charSequence.length() != 0) {
                return charSequence;
            }
        }
        return null;
    }

    private final void signIn() {
        C4101g.m6221c(C9161c0.m12808a(this), new C15008w(this), null, new C15009x(null), 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void signOut$default(AccountSettingsViewModel accountSettingsViewModel, InterfaceC21222a interfaceC21222a, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            interfaceC21222a = new C5804i(0);
        }
        accountSettingsViewModel.signOut(interfaceC21222a);
    }

    private final AbstractC15100b.b subscribeItem(C5800f0 state, InterfaceC21222a<Unit> onClick) {
        String str;
        if (state.f19534a || (str = state.f19535b) == null) {
            return null;
        }
        return new AbstractC15100b.b.C26191b(str, null, false, null, null, onClick, 382);
    }

    private final void updateProfile(String attribute, boolean value) {
        C14983B c14983b = new C14983B(this, attribute);
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(c14983b), null, new C14984C(attribute, value, null), 2);
    }

    private final AbstractC15100b.b upgradeToFamilyItem(C5800f0 state, InterfaceC21222a<Unit> onClick) {
        if (state.f19534a) {
            return null;
        }
        String string = getApplication().getApplicationContext().getString(R.string.account_settings_subscription_active_individual_upgrade);
        C19981l.m26524f(string, "getString(...)");
        return new AbstractC15100b.b.C26191b(string, state.f19536c, false, null, null, onClick, C13449BR.sharedPlaylist);
    }

    public final InterfaceC4899x0<List<C5762e>> getMusicSDKAccessList() {
        return this.musicSDKAccessList;
    }

    public final List<AbstractC15100b> getPreferenceItems(InterfaceC21222a<Unit> onProfileClicked, InterfaceC21222a<Unit> onEditProfileClicked, InterfaceC21222a<Unit> onSocialOnboardingClicked, InterfaceC21222a<Unit> onSubscriptionOfferClicked, InterfaceC21222a<Unit> onSubscriptionUpgradeFamilyClicked, InterfaceC21222a<Unit> onSubscriptionManageClicked, InterfaceC21222a<Unit> onSubscriptionFamilyClicked, InterfaceC21222a<Unit> onSubscriptionPaymentClicked, InterfaceC21222a<Unit> onSubscriptionCountryClicked, InterfaceC21222a<Unit> onSubscriptionRedeemClicked, InterfaceC21222a<Unit> onPaymentHistoryClicked, InterfaceC21222a<Unit> onNotificationsManageClicked, InterfaceC21233l<? super Boolean, Unit> onFriendsContactsToggled, InterfaceC21233l<? super Boolean, Unit> onFriendsAllowToggled, InterfaceC21222a<Unit> onSdkAppsClicked, InterfaceC21222a<Unit> onSignOutClicked) {
        C19981l.m26525g(onProfileClicked, "onProfileClicked");
        C19981l.m26525g(onEditProfileClicked, "onEditProfileClicked");
        C19981l.m26525g(onSocialOnboardingClicked, "onSocialOnboardingClicked");
        C19981l.m26525g(onSubscriptionOfferClicked, "onSubscriptionOfferClicked");
        C19981l.m26525g(onSubscriptionUpgradeFamilyClicked, "onSubscriptionUpgradeFamilyClicked");
        C19981l.m26525g(onSubscriptionManageClicked, "onSubscriptionManageClicked");
        C19981l.m26525g(onSubscriptionFamilyClicked, "onSubscriptionFamilyClicked");
        C19981l.m26525g(onSubscriptionPaymentClicked, "onSubscriptionPaymentClicked");
        C19981l.m26525g(onSubscriptionCountryClicked, "onSubscriptionCountryClicked");
        C19981l.m26525g(onSubscriptionRedeemClicked, "onSubscriptionRedeemClicked");
        C19981l.m26525g(onPaymentHistoryClicked, "onPaymentHistoryClicked");
        C19981l.m26525g(onNotificationsManageClicked, "onNotificationsManageClicked");
        C19981l.m26525g(onFriendsContactsToggled, "onFriendsContactsToggled");
        C19981l.m26525g(onFriendsAllowToggled, "onFriendsAllowToggled");
        C19981l.m26525g(onSdkAppsClicked, "onSdkAppsClicked");
        C19981l.m26525g(onSignOutClicked, "onSignOutClicked");
        getApplication().getApplicationContext();
        boolean zM10237e = C7754c.m10237e();
        PersonalSocialProfile value = this.socialProfile.getValue();
        boolean z10 = value != null && value.isOnboarded();
        boolean zBooleanValue = this._isLoggedIn.getValue().booleanValue();
        ArrayList arrayList = new ArrayList();
        if (!zBooleanValue) {
            arrayList.add(getSignedOutAccountPreference());
            return arrayList;
        }
        arrayList.add(getUserProfilePreference(value, z10, z10 ? onProfileClicked : onEditProfileClicked));
        if (zM10237e && !z10) {
            arrayList.add(getSocialCategory(onSocialOnboardingClicked));
        }
        boolean z11 = z10;
        arrayList.add(getSubscriptionCategory(onSubscriptionOfferClicked, onSubscriptionUpgradeFamilyClicked, onSubscriptionManageClicked, onSubscriptionFamilyClicked, onSubscriptionPaymentClicked, onSubscriptionCountryClicked, onSubscriptionRedeemClicked, onPaymentHistoryClicked));
        arrayList.add(getNotificationsCategory(onNotificationsManageClicked));
        if (zM10237e && z11) {
            arrayList.add(getFriendsCategory(value, onFriendsContactsToggled, onFriendsAllowToggled));
        }
        arrayList.add(getOthersCategory(onSdkAppsClicked, onSignOutClicked));
        return arrayList;
    }

    public final InterfaceC4899x0<AbstractC4310e> getPreferencesStateFlow() {
        return this.preferencesStateFlow;
    }

    public final C19374E0 getSettingsManager() {
        return this.settingsManager;
    }

    public final InterfaceC4899x0<PersonalSocialProfile> getSocialProfile() {
        return this.socialProfile;
    }

    public final InterfaceC4899x0<C5800f0> getSubscriptionOfferState() {
        return this.subscriptionOfferState;
    }

    public final InterfaceC4899x0<Boolean> isLoggedIn() {
        return this.isLoggedIn;
    }

    public final InterfaceC4899x0<Boolean> isSignOutDialogOpen() {
        return this.isSignOutDialogOpen;
    }

    public final void loadInitialDataIfNeeded() {
        if (this.hasLoadedInitialData) {
            return;
        }
        this.hasLoadedInitialData = true;
        loadSocialProfile();
        getLinkedApps();
    }

    public final void setContactCheckAllowed(boolean isAllowed) {
        updateProfile(PersonalSocialProfile.Attribute.IS_CONTACT_CHECK_ALLOWED, isAllowed);
    }

    public final void setDiscoverableByContact(boolean isDiscoverable) {
        updateProfile(PersonalSocialProfile.Attribute.IS_DISCOVERABLE_BY_CONTACT, isDiscoverable);
    }

    public final void setSignOutDialogOpen(boolean isOpen) {
        Boolean value;
        InterfaceC4871j0<Boolean> interfaceC4871j0 = this._isSignOutDialogOpen;
        do {
            value = interfaceC4871j0.getValue();
            value.getClass();
        } while (!interfaceC4871j0.compareAndSet(value, Boolean.valueOf(isOpen)));
    }

    public final void signOut(InterfaceC21222a<Unit> onSignOut) {
        C19981l.m26525g(onSignOut, "onSignOut");
        C4101g.m6221c(C9161c0.m12808a(this), new C15011z(onSignOut), null, new C14982A(onSignOut, null), 2);
    }
}
