package com.apple.mediaservices.amsuikit.pageview.authentication;

import ai.C8537n;
import ai.C8541r;
import ai.C8549z;
import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.autofill.AutofillManager;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.accounts.AccountIdentity;
import com.apple.mediaservices.amskit.accounts.AccountProvider;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.ageassurance.CheckAgeMismatchTask;
import com.apple.mediaservices.amskit.bag.BagService;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder;
import com.apple.mediaservices.amskit.idms.IdMSBagService;
import com.apple.mediaservices.amsuikit.pageview.PageViewResult;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import com.apple.mediaservices.amsuikit.pageview.PageViewStateKt;
import com.apple.mediaservices.amsuikit.pageview.PageViewStyle;
import com.apple.mediaservices.amsuikit.pageview.Platform;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import fi.EnumC18475a;
import fk.C18517F;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p116F7.C1335r;
import p127Fi.C1443i;
import p292Nj.C4060K;
import p292Nj.C4125s;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4066N;
import p292Nj.InterfaceC4123r;
import p660gk.AbstractC18803B;
import p660gk.AbstractC18808c;
import p660gk.AbstractC18817l;
import p660gk.C18818m;
import p660gk.C18828w;
import p660gk.C18830y;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a4\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002H\u0081@¢\u0006\u0004\b\b\u0010\t\u001aB\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0083@¢\u0006\u0004\b\u000f\u0010\u0010\u001a.\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u0000H\u0083@¢\u0006\u0004\b\u0014\u0010\u0015\u001a.\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0013\u001a\u00020\u00162\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0003H\u0083@¢\u0006\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c\"\u0014\u0010\u001d\u001a\u00020\u001a8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001c¨\u0006\u001e"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;", "options", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "", "onNeedPageView", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "performAuthWithUI", "(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;", TtmlNode.TAG_STYLE, "LNj/N;", "resultHandled", "Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthPageViewOutcome;", "showLoudAuthPageView", "(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;LNj/N;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pageViewState", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "pageViewResult", "handleLoudAuthResult", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;", "loudAuthPageViewState", "handleWebContainerResult", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "TAG", "Ljava/lang/String;", "AUTHENTICATE_WITH_UI_KEY", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class LoudAuthenticationKt {
    public static final String AUTHENTICATE_WITH_UI_KEY = "launchSignIn";
    private static final String TAG = "IdMSAuthenticationTask";

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt$handleWebContainerResult$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt", m24904f = "LoudAuthentication.kt", m24905l = {C13449BR.includedLayoutMargins, C13449BR.isCloudIdUniversal, 219}, m24906m = "handleWebContainerResult")
    public static final class C160011 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C160011(Continuation<? super C160011> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LoudAuthenticationKt.handleWebContainerResult(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt$performAuthWithUI$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt", m24904f = "LoudAuthentication.kt", m24905l = {52, 59}, m24906m = "performAuthWithUI")
    public static final class C160021 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C160021(Continuation<? super C160021> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LoudAuthenticationKt.performAuthWithUI(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt$showLoudAuthPageView$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt", m24904f = "LoudAuthentication.kt", m24905l = {C13449BR.displayTextTitle}, m24906m = "showLoudAuthPageView")
    public static final class C160031 extends AbstractC18775c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C160031(Continuation<? super C160031> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LoudAuthenticationKt.showLoudAuthPageView(null, null, null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object handleLoudAuthResult(PageViewState pageViewState, PageViewResult pageViewResult, UICredentialsAuthenticationTask.Options options, Continuation<? super Expected<MediaAccount>> continuation) {
        if (pageViewResult instanceof PageViewResult.WebContainerResult) {
            return handleWebContainerResult((PageViewResult.WebContainerResult) pageViewResult, options, pageViewState, continuation);
        }
        if (pageViewResult instanceof PageViewResult.Error) {
            return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.inconsistentState, AMSException.Category.Generic, "error result returned from authentication pageview, " + pageViewResult, (String) null, ((PageViewResult.Error) pageViewResult).getException(), (AMSAnyMap) null, 40, (C19976g) null));
        }
        if (C19981l.m26521c(pageViewResult, PageViewResult.UserCancelled.INSTANCE)) {
            return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.userCancelled, AMSException.Category.Generic, "user cancelled", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
        }
        return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.inconsistentState, AMSException.Category.Generic, "unexpected result returned from authentication pageview, " + pageViewResult, (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:103:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:55:0x0100  */
    /* JADX WARN: Code duplicated, block: B:68:0x0125  */
    /* JADX WARN: Code duplicated, block: B:89:0x019e  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code duplicated, block: B:91:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:94:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:98:0x01d4  */
    public static final Object handleWebContainerResult(PageViewResult.WebContainerResult webContainerResult, UICredentialsAuthenticationTask.Options options, PageViewState pageViewState, Continuation<? super Expected<MediaAccount>> continuation) {
        C160011 c160011;
        Expected expectedFailure;
        AbstractC18817l abstractC18817l;
        String strMo25048d;
        String strMo25048d2;
        UICredentialsAuthenticationTask.Options options2;
        PageViewState pageViewState2;
        PageViewState pageViewState3;
        MediaAccount mediaAccount;
        Activity activity;
        MediaAccount mediaAccount2;
        Expected expected;
        if (continuation instanceof C160011) {
            c160011 = (C160011) continuation;
            int i10 = c160011.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c160011.label = i10 - Integer.MIN_VALUE;
            } else {
                c160011 = new C160011(continuation);
            }
        } else {
            c160011 = new C160011(continuation);
        }
        C160011 c160012 = c160011;
        Object mediaAccount3 = c160012.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c160012.label;
        if (i11 != 0) {
            if (i11 == 1) {
                strMo25048d = (String) c160012.L$2;
                pageViewState2 = (PageViewState) c160012.L$1;
                options2 = (UICredentialsAuthenticationTask.Options) c160012.L$0;
                C8541r.m11034b(mediaAccount3);
            } else {
                if (i11 == 2) {
                    MediaAccount mediaAccount4 = (MediaAccount) c160012.L$2;
                    pageViewState3 = (PageViewState) c160012.L$1;
                    UICredentialsAuthenticationTask.Options options3 = (UICredentialsAuthenticationTask.Options) c160012.L$0;
                    C8541r.m11034b(mediaAccount3);
                    options2 = options3;
                    mediaAccount = mediaAccount4;
                    activity = (Activity) mediaAccount3;
                    if (activity == null) {
                        return Expected.INSTANCE.success(mediaAccount);
                    }
                    CheckAgeMismatchTask checkAgeMismatchTask = CheckAgeMismatchTask.INSTANCE;
                    AMSKit amsKit = options2.getAmsKit();
                    BagService bag = options2.getBag();
                    CheckAgeMismatchHandler checkAgeMismatchHandler = new CheckAgeMismatchHandler(options2, pageViewState3);
                    c160012.L$0 = mediaAccount;
                    c160012.L$1 = null;
                    c160012.L$2 = null;
                    c160012.label = 3;
                    mediaAccount3 = checkAgeMismatchTask.perform(activity, amsKit, bag, mediaAccount, checkAgeMismatchHandler, c160012);
                    if (mediaAccount3 != enumC18475a) {
                        mediaAccount2 = mediaAccount;
                    }
                    return enumC18475a;
                }
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mediaAccount2 = (MediaAccount) c160012.L$0;
                C8541r.m11034b(mediaAccount3);
            }
            expected = (Expected) mediaAccount3;
            if (expected instanceof Expected.Success) {
                ((Expected.Success) expected).getValue();
            } else {
                if (expected instanceof Expected.Failure) {
                    throw new C8537n();
                }
                C4060K.m6151c(Log.e(TAG, "Age mismatch check failed", ((Expected.Failure) expected).getException()));
            }
            return Expected.INSTANCE.success(mediaAccount2);
        }
        C8541r.m11034b(mediaAccount3);
        Expected<AMSAnyMap> result = webContainerResult.getResult();
        if (!(result instanceof Expected.Success)) {
            if (result instanceof Expected.Failure) {
                return Expected.INSTANCE.failure(((Expected.Failure) result).getException());
            }
            throw new C8537n();
        }
        AMSAnyMap aMSAnyMap = (AMSAnyMap) ((Expected.Success) result).getValue();
        Expected.Companion companion = Expected.INSTANCE;
        try {
            expectedFailure = companion.success(AbstractC18808c.f60459d.m25054e(AMSAnyMap.toJson$default(aMSAnyMap, null, 1, null)));
        } catch (AMSException e10) {
            expectedFailure = companion.failure(e10);
        } catch (Throwable th2) {
            expectedFailure = companion.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th2, (AMSAnyMap) null, 40, (C19976g) null));
        }
        AbstractC18817l abstractC18817l2 = (AbstractC18817l) expectedFailure.getOrNull();
        if (abstractC18817l2 == null) {
            abstractC18817l = null;
        } else {
            C18830y c18830y = abstractC18817l2 instanceof C18830y ? (C18830y) abstractC18817l2 : null;
            if (c18830y != null) {
                abstractC18817l = (AbstractC18817l) c18830y.get("account");
            } else {
                abstractC18817l = null;
            }
        }
        C18830y c18830y2 = abstractC18817l instanceof C18830y ? (C18830y) abstractC18817l : null;
        if (c18830y2 == null) {
            return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.inconsistentState, AMSException.Category.WebContainer, "WebContainerResult missing account", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
        }
        Object obj = c18830y2.get("DSID");
        AbstractC18803B abstractC18803B = obj instanceof AbstractC18803B ? (AbstractC18803B) obj : null;
        if (abstractC18803B != null) {
            C18517F c18517f = C18818m.f60491a;
            if (abstractC18803B instanceof C18828w) {
                strMo25048d = null;
            } else {
                strMo25048d = abstractC18803B.mo25048d();
            }
        } else {
            strMo25048d = null;
        }
        C8549z c8549zM2494n = strMo25048d != null ? C1443i.m2494n(strMo25048d) : null;
        Object obj2 = c18830y2.get("username");
        AbstractC18803B abstractC18803B2 = obj2 instanceof AbstractC18803B ? (AbstractC18803B) obj2 : null;
        if (abstractC18803B2 != null) {
            C18517F c18517f2 = C18818m.f60491a;
            if (abstractC18803B2 instanceof C18828w) {
                strMo25048d2 = null;
            } else {
                strMo25048d2 = abstractC18803B2.mo25048d();
            }
        } else {
            strMo25048d2 = null;
        }
        if (c8549zM2494n == null || strMo25048d2 == null) {
            return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.invalidArgument, AMSException.Category.WebContainer, "The dsid=" + c8549zM2494n + " or username=" + strMo25048d2 + " was null", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
        }
        AccountProvider accountProvider = new AccountProvider(options.getAmsKit());
        AccountIdentity accountIdentity = new AccountIdentity(c8549zM2494n.f29544a, strMo25048d2, (C19976g) null);
        options2 = options;
        c160012.L$0 = options2;
        c160012.L$1 = pageViewState;
        c160012.L$2 = strMo25048d;
        c160012.label = 1;
        mediaAccount3 = accountProvider.getMediaAccount(accountIdentity, c160012);
        if (mediaAccount3 != enumC18475a) {
            pageViewState2 = pageViewState;
        }
        return enumC18475a;
        MediaAccount mediaAccount5 = (MediaAccount) ((Expected) mediaAccount3).getOrNull();
        if (mediaAccount5 == null) {
            return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.inconsistentState, AMSException.Category.WebContainer, C0001b.m5e("Could not find account with DSID ", strMo25048d), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
        }
        AutofillManager autofillManager = (AutofillManager) options2.getContext().getSystemService(AutofillManager.class);
        if (autofillManager != null) {
            autofillManager.commit();
        }
        c160012.L$0 = options2;
        c160012.L$1 = pageViewState2;
        c160012.L$2 = mediaAccount5;
        c160012.label = 2;
        Object objAwaitActivity = PageViewStateKt.awaitActivity(pageViewState2, c160012);
        if (objAwaitActivity != enumC18475a) {
            pageViewState3 = pageViewState2;
            mediaAccount = mediaAccount5;
            mediaAccount3 = objAwaitActivity;
            activity = (Activity) mediaAccount3;
            if (activity == null) {
                return Expected.INSTANCE.success(mediaAccount);
            }
            CheckAgeMismatchTask checkAgeMismatchTask2 = CheckAgeMismatchTask.INSTANCE;
            AMSKit amsKit2 = options2.getAmsKit();
            BagService bag2 = options2.getBag();
            CheckAgeMismatchHandler checkAgeMismatchHandler2 = new CheckAgeMismatchHandler(options2, pageViewState3);
            c160012.L$0 = mediaAccount;
            c160012.L$1 = null;
            c160012.L$2 = null;
            c160012.label = 3;
            mediaAccount3 = checkAgeMismatchTask2.perform(activity, amsKit2, bag2, mediaAccount, checkAgeMismatchHandler2, c160012);
            if (mediaAccount3 != enumC18475a) {
                mediaAccount2 = mediaAccount;
                expected = (Expected) mediaAccount3;
                if (expected instanceof Expected.Success) {
                    ((Expected.Success) expected).getValue();
                } else {
                    if (expected instanceof Expected.Failure) {
                        throw new C8537n();
                    }
                    C4060K.m6151c(Log.e(TAG, "Age mismatch check failed", ((Expected.Failure) expected).getException()));
                }
                return Expected.INSTANCE.success(mediaAccount2);
            }
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v7, types: [Nj.r] */
    /* JADX WARN: Type inference failed for: r10v8 */
    public static final Object performAuthWithUI(UICredentialsAuthenticationTask.Options options, InterfaceC21233l<? super PageViewState, Unit> interfaceC21233l, Continuation<? super Expected<MediaAccount>> continuation) {
        C160021 c160021;
        Throwable th2;
        InterfaceC4123r c4125s;
        UICredentialsAuthenticationTask.Options options2;
        Object objShowLoudAuthPageView;
        InterfaceC4123r interfaceC4123r;
        ?? r10;
        if (continuation instanceof C160021) {
            c160021 = (C160021) continuation;
            int i10 = c160021.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c160021.label = i10 - Integer.MIN_VALUE;
            } else {
                c160021 = new C160021(continuation);
            }
        } else {
            c160021 = new C160021(continuation);
        }
        Object obj = c160021.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c160021.label;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            if (interfaceC21233l == null) {
                return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.invalidArgument, AMSException.Category.Generic, "Cannot perform interactive auth in non interactive mode", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
            }
            c4125s = new C4125s();
            try {
                PageViewStyle.IdMSBagURL idMSBagURL = new PageViewStyle.IdMSBagURL(AUTHENTICATE_WITH_UI_KEY);
                c160021.L$0 = options;
                c160021.L$1 = c4125s;
                c160021.label = 1;
                objShowLoudAuthPageView = showLoudAuthPageView(options, idMSBagURL, c4125s, interfaceC21233l, c160021);
                options2 = options;
                if (objShowLoudAuthPageView == enumC18475a) {
                }
                return enumC18475a;
            } catch (Throwable th3) {
                th2 = th3;
                r10 = c4125s;
                r10.m6253u(Unit.f64582a);
                throw th2;
            }
        }
        try {
            if (i11 == 1) {
                InterfaceC4123r interfaceC4123r2 = (InterfaceC4123r) c160021.L$1;
                UICredentialsAuthenticationTask.Options options3 = (UICredentialsAuthenticationTask.Options) c160021.L$0;
                C8541r.m11034b(obj);
                c4125s = interfaceC4123r2;
                options2 = options3;
                objShowLoudAuthPageView = obj;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4123r = (InterfaceC4123r) c160021.L$0;
                C8541r.m11034b(obj);
            }
            interfaceC4123r.m6253u(Unit.f64582a);
            return obj;
        } catch (Throwable th4) {
            th2 = th4;
            r10 = options;
            r10.m6253u(Unit.f64582a);
            throw th2;
        }
        LoudAuthPageViewOutcome loudAuthPageViewOutcome = (LoudAuthPageViewOutcome) objShowLoudAuthPageView;
        PageViewState pageViewStateComponent1 = loudAuthPageViewOutcome.getPageViewState();
        PageViewResult pageViewResultComponent2 = loudAuthPageViewOutcome.getPageViewResult();
        c160021.L$0 = c4125s;
        c160021.L$1 = null;
        c160021.label = 2;
        Object objHandleLoudAuthResult = handleLoudAuthResult(pageViewStateComponent1, pageViewResultComponent2, options2, c160021);
        if (objHandleLoudAuthResult != enumC18475a) {
            InterfaceC4123r interfaceC4123r3 = c4125s;
            obj = objHandleLoudAuthResult;
            interfaceC4123r = interfaceC4123r3;
            interfaceC4123r.m6253u(Unit.f64582a);
            return obj;
        }
        return enumC18475a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object showLoudAuthPageView(UICredentialsAuthenticationTask.Options options, PageViewStyle pageViewStyle, InterfaceC4066N<Unit> interfaceC4066N, InterfaceC21233l<? super PageViewState, Unit> interfaceC21233l, Continuation<? super LoudAuthPageViewOutcome> continuation) throws Throwable {
        C160031 c160031;
        PageViewState pageViewState;
        if (continuation instanceof C160031) {
            c160031 = (C160031) continuation;
            int i10 = c160031.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c160031.label = i10 - Integer.MIN_VALUE;
            } else {
                c160031 = new C160031(continuation);
            }
        } else {
            c160031 = new C160031(continuation);
        }
        Object objM6278O = c160031.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c160031.label;
        int i12 = 1;
        if (i11 == 0) {
            C8541r.m11034b(objM6278O);
            C4125s c4125s = new C4125s();
            Context context = options.getContext();
            InterfaceC4052G scope = options.getScope();
            AMSKit amsKit = options.getAmsKit();
            BagService bag = options.getBag();
            IdMSBagService idMSBagService = options.getIdMSBagService();
            MediaAccount account = options.getAccount();
            Platform platform = options.getPlatform();
            AMSAnyMapBuilder aMSAnyMapBuilder = new AMSAnyMapBuilder();
            if (options.getAuthContext() != null) {
                aMSAnyMapBuilder.put("authContext", options.getAuthContext().toAnyMap());
            }
            PageViewState.WebContainerOptions webContainerOptions = new PageViewState.WebContainerOptions(null, aMSAnyMapBuilder.getData(), i12, 0 == true ? 1 : 0);
            AndroidBundleInfo androidBundleInfo = null;
            InterfaceC21233l interfaceC21233l2 = null;
            boolean z10 = false;
            PageViewState pageViewState2 = new PageViewState(pageViewStyle, context, scope, amsKit, bag, idMSBagService, account, androidBundleInfo, platform, new C1335r(c4125s, 12), interfaceC21233l2, options.getPageViewStateHandler(), z10, false, true, webContainerOptions, new C16004xed85c3ea(interfaceC4066N, null), 12416, null);
            interfaceC21233l.invoke(pageViewState2);
            c160031.L$0 = pageViewState2;
            c160031.label = 1;
            objM6278O = c4125s.m6278O(c160031);
            if (objM6278O == enumC18475a) {
                return enumC18475a;
            }
            pageViewState = pageViewState2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pageViewState = (PageViewState) c160031.L$0;
            C8541r.m11034b(objM6278O);
        }
        return new LoudAuthPageViewOutcome(pageViewState, (PageViewResult) objM6278O);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showLoudAuthPageView$lambda$1(InterfaceC4123r interfaceC4123r, PageViewResult pageViewResult) {
        C19981l.m26525g(pageViewResult, "pageViewResult");
        interfaceC4123r.m6253u(pageViewResult);
        return Unit.f64582a;
    }
}
