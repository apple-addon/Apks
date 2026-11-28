package com.apple.mediaservices.amsuikit.pageview.authentication;

import A.b;
import Fi.i;
import Nj.C1722s;
import Nj.G;
import Nj.K;
import Nj.N;
import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.autofill.AutofillManager;
import com.apple.android.music.playback.BR;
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
import fk.F;
import gk.AbstractC5005c;
import gk.B;
import gk.m;
import gk.w;
import gk.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p020ai.n;
import p020ai.r;
import p020ai.z;
import p129fi.a;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a4\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002H\u0081@¢\u0006\u0004\b\b\u0010\t\u001aB\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0083@¢\u0006\u0004\b\u000f\u0010\u0010\u001a.\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u0000H\u0083@¢\u0006\u0004\b\u0014\u0010\u0015\u001a.\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0013\u001a\u00020\u00162\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0003H\u0083@¢\u0006\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c\"\u0014\u0010\u001d\u001a\u00020\u001a8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;", "options", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "", "onNeedPageView", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "performAuthWithUI", "(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;", TtmlNode.TAG_STYLE, "LNj/N;", "resultHandled", "Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthPageViewOutcome;", "showLoudAuthPageView", "(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;LNj/N;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pageViewState", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "pageViewResult", "handleLoudAuthResult", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;", "loudAuthPageViewState", "handleWebContainerResult", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult$WebContainerResult;Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "TAG", "Ljava/lang/String;", "AUTHENTICATE_WITH_UI_KEY", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LoudAuthenticationKt {
    public static final String AUTHENTICATE_WITH_UI_KEY = "launchSignIn";
    private static final String TAG = "IdMSAuthenticationTask";

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt$handleWebContainerResult$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt", f = "LoudAuthentication.kt", l = {BR.includedLayoutMargins, BR.isCloudIdUniversal, 219}, m = "handleWebContainerResult")
    public static final class AnonymousClass1 extends c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LoudAuthenticationKt.handleWebContainerResult(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt$performAuthWithUI$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt", f = "LoudAuthentication.kt", l = {52, 59}, m = "performAuthWithUI")
    public static final class C42731 extends c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C42731(Continuation<? super C42731> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LoudAuthenticationKt.performAuthWithUI(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt$showLoudAuthPageView$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt", f = "LoudAuthentication.kt", l = {BR.displayTextTitle}, m = "showLoudAuthPageView")
    public static final class C42741 extends c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C42741(Continuation<? super C42741> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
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
            return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.inconsistentState, AMSException.Category.Generic, "error result returned from authentication pageview, " + pageViewResult, (String) null, ((PageViewResult.Error) pageViewResult).getException(), (AMSAnyMap) null, 40, (C5263g) null));
        }
        if (l.c(pageViewResult, PageViewResult.UserCancelled.INSTANCE)) {
            return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.userCancelled, AMSException.Category.Generic, "user cancelled", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null));
        }
        return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.inconsistentState, AMSException.Category.Generic, "unexpected result returned from authentication pageview, " + pageViewResult, (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null));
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
        AnonymousClass1 anonymousClass1;
        Expected expectedFailure;
        gk.l lVar;
        String strD;
        String strD2;
        UICredentialsAuthenticationTask.Options options2;
        PageViewState pageViewState2;
        PageViewState pageViewState3;
        MediaAccount mediaAccount;
        Activity activity;
        MediaAccount mediaAccount2;
        Expected expected;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object mediaAccount3 = anonymousClass2.result;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass2.label;
        if (i11 != 0) {
            if (i11 == 1) {
                strD = (String) anonymousClass2.L$2;
                pageViewState2 = (PageViewState) anonymousClass2.L$1;
                options2 = (UICredentialsAuthenticationTask.Options) anonymousClass2.L$0;
                r.b(mediaAccount3);
            } else {
                if (i11 == 2) {
                    MediaAccount mediaAccount4 = (MediaAccount) anonymousClass2.L$2;
                    pageViewState3 = (PageViewState) anonymousClass2.L$1;
                    UICredentialsAuthenticationTask.Options options3 = (UICredentialsAuthenticationTask.Options) anonymousClass2.L$0;
                    r.b(mediaAccount3);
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
                    anonymousClass2.L$0 = mediaAccount;
                    anonymousClass2.L$1 = null;
                    anonymousClass2.L$2 = null;
                    anonymousClass2.label = 3;
                    mediaAccount3 = checkAgeMismatchTask.perform(activity, amsKit, bag, mediaAccount, checkAgeMismatchHandler, anonymousClass2);
                    if (mediaAccount3 != aVar) {
                        mediaAccount2 = mediaAccount;
                    }
                    return aVar;
                }
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mediaAccount2 = (MediaAccount) anonymousClass2.L$0;
                r.b(mediaAccount3);
            }
            expected = (Expected) mediaAccount3;
            if (expected instanceof Expected.Success) {
                ((Expected.Success) expected).getValue();
            } else {
                if (expected instanceof Expected.Failure) {
                    throw new n();
                }
                K.c(Log.e(TAG, "Age mismatch check failed", ((Expected.Failure) expected).getException()));
            }
            return Expected.INSTANCE.success(mediaAccount2);
        }
        r.b(mediaAccount3);
        Expected<AMSAnyMap> result = webContainerResult.getResult();
        if (!(result instanceof Expected.Success)) {
            if (result instanceof Expected.Failure) {
                return Expected.INSTANCE.failure(((Expected.Failure) result).getException());
            }
            throw new n();
        }
        AMSAnyMap aMSAnyMap = (AMSAnyMap) ((Expected.Success) result).getValue();
        Expected.Companion companion = Expected.INSTANCE;
        try {
            expectedFailure = companion.success(AbstractC5005c.f58899d.e(AMSAnyMap.toJson$default(aMSAnyMap, null, 1, null)));
        } catch (AMSException e10) {
            expectedFailure = companion.failure(e10);
        } catch (Throwable th2) {
            expectedFailure = companion.failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th2, (AMSAnyMap) null, 40, (C5263g) null));
        }
        gk.l lVar2 = (gk.l) expectedFailure.getOrNull();
        if (lVar2 == null) {
            lVar = null;
        } else {
            y yVar = lVar2 instanceof y ? (y) lVar2 : null;
            if (yVar != null) {
                lVar = (gk.l) yVar.get("account");
            } else {
                lVar = null;
            }
        }
        y yVar2 = lVar instanceof y ? (y) lVar : null;
        if (yVar2 == null) {
            return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.inconsistentState, AMSException.Category.WebContainer, "WebContainerResult missing account", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null));
        }
        Object obj = yVar2.get("DSID");
        B b10 = obj instanceof B ? (B) obj : null;
        if (b10 != null) {
            F f10 = m.f58931a;
            if (b10 instanceof w) {
                strD = null;
            } else {
                strD = b10.d();
            }
        } else {
            strD = null;
        }
        z zVarN = strD != null ? i.n(strD) : null;
        Object obj2 = yVar2.get("username");
        B b11 = obj2 instanceof B ? (B) obj2 : null;
        if (b11 != null) {
            F f11 = m.f58931a;
            if (b11 instanceof w) {
                strD2 = null;
            } else {
                strD2 = b11.d();
            }
        } else {
            strD2 = null;
        }
        if (zVarN == null || strD2 == null) {
            return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.invalidArgument, AMSException.Category.WebContainer, "The dsid=" + zVarN + " or username=" + strD2 + " was null", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null));
        }
        AccountProvider accountProvider = new AccountProvider(options.getAmsKit());
        AccountIdentity accountIdentity = new AccountIdentity(zVarN.f29130a, strD2, (C5263g) null);
        options2 = options;
        anonymousClass2.L$0 = options2;
        anonymousClass2.L$1 = pageViewState;
        anonymousClass2.L$2 = strD;
        anonymousClass2.label = 1;
        mediaAccount3 = accountProvider.getMediaAccount(accountIdentity, anonymousClass2);
        if (mediaAccount3 != aVar) {
            pageViewState2 = pageViewState;
        }
        return aVar;
        MediaAccount mediaAccount5 = (MediaAccount) ((Expected) mediaAccount3).getOrNull();
        if (mediaAccount5 == null) {
            return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.inconsistentState, AMSException.Category.WebContainer, b.e("Could not find account with DSID ", strD), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null));
        }
        AutofillManager autofillManager = (AutofillManager) options2.getContext().getSystemService(AutofillManager.class);
        if (autofillManager != null) {
            autofillManager.commit();
        }
        anonymousClass2.L$0 = options2;
        anonymousClass2.L$1 = pageViewState2;
        anonymousClass2.L$2 = mediaAccount5;
        anonymousClass2.label = 2;
        Object objAwaitActivity = PageViewStateKt.awaitActivity(pageViewState2, anonymousClass2);
        if (objAwaitActivity != aVar) {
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
            anonymousClass2.L$0 = mediaAccount;
            anonymousClass2.L$1 = null;
            anonymousClass2.L$2 = null;
            anonymousClass2.label = 3;
            mediaAccount3 = checkAgeMismatchTask2.perform(activity, amsKit2, bag2, mediaAccount, checkAgeMismatchHandler2, anonymousClass2);
            if (mediaAccount3 != aVar) {
                mediaAccount2 = mediaAccount;
                expected = (Expected) mediaAccount3;
                if (expected instanceof Expected.Success) {
                    ((Expected.Success) expected).getValue();
                } else {
                    if (expected instanceof Expected.Failure) {
                        throw new n();
                    }
                    K.c(Log.e(TAG, "Age mismatch check failed", ((Expected.Failure) expected).getException()));
                }
                return Expected.INSTANCE.success(mediaAccount2);
            }
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v7, types: [Nj.r] */
    /* JADX WARN: Type inference failed for: r10v8 */
    public static final Object performAuthWithUI(UICredentialsAuthenticationTask.Options options, p308oi.l<? super PageViewState, Unit> lVar, Continuation<? super Expected<MediaAccount>> continuation) {
        C42731 c42731;
        Throwable th2;
        Nj.r c1722s;
        UICredentialsAuthenticationTask.Options options2;
        Object objShowLoudAuthPageView;
        Nj.r rVar;
        ?? r10;
        if (continuation instanceof C42731) {
            c42731 = (C42731) continuation;
            int i10 = c42731.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c42731.label = i10 - Integer.MIN_VALUE;
            } else {
                c42731 = new C42731(continuation);
            }
        } else {
            c42731 = new C42731(continuation);
        }
        Object obj = c42731.result;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = c42731.label;
        if (i11 == 0) {
            r.b(obj);
            if (lVar == null) {
                return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.invalidArgument, AMSException.Category.Generic, "Cannot perform interactive auth in non interactive mode", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null));
            }
            c1722s = new C1722s();
            try {
                PageViewStyle.IdMSBagURL idMSBagURL = new PageViewStyle.IdMSBagURL(AUTHENTICATE_WITH_UI_KEY);
                c42731.L$0 = options;
                c42731.L$1 = c1722s;
                c42731.label = 1;
                objShowLoudAuthPageView = showLoudAuthPageView(options, idMSBagURL, c1722s, lVar, c42731);
                options2 = options;
                if (objShowLoudAuthPageView == aVar) {
                }
                return aVar;
            } catch (Throwable th3) {
                th2 = th3;
                r10 = c1722s;
                r10.u(Unit.f62964a);
                throw th2;
            }
        }
        try {
            if (i11 == 1) {
                Nj.r rVar2 = (Nj.r) c42731.L$1;
                UICredentialsAuthenticationTask.Options options3 = (UICredentialsAuthenticationTask.Options) c42731.L$0;
                r.b(obj);
                c1722s = rVar2;
                options2 = options3;
                objShowLoudAuthPageView = obj;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                rVar = (Nj.r) c42731.L$0;
                r.b(obj);
            }
            rVar.u(Unit.f62964a);
            return obj;
        } catch (Throwable th4) {
            th2 = th4;
            r10 = options;
            r10.u(Unit.f62964a);
            throw th2;
        }
        LoudAuthPageViewOutcome loudAuthPageViewOutcome = (LoudAuthPageViewOutcome) objShowLoudAuthPageView;
        PageViewState pageViewStateComponent1 = loudAuthPageViewOutcome.getPageViewState();
        PageViewResult pageViewResultComponent2 = loudAuthPageViewOutcome.getPageViewResult();
        c42731.L$0 = c1722s;
        c42731.L$1 = null;
        c42731.label = 2;
        Object objHandleLoudAuthResult = handleLoudAuthResult(pageViewStateComponent1, pageViewResultComponent2, options2, c42731);
        if (objHandleLoudAuthResult != aVar) {
            Nj.r rVar3 = c1722s;
            obj = objHandleLoudAuthResult;
            rVar = rVar3;
            rVar.u(Unit.f62964a);
            return obj;
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object showLoudAuthPageView(UICredentialsAuthenticationTask.Options options, PageViewStyle pageViewStyle, N<Unit> n10, p308oi.l<? super PageViewState, Unit> lVar, Continuation<? super LoudAuthPageViewOutcome> continuation) throws Throwable {
        C42741 c42741;
        PageViewState pageViewState;
        if (continuation instanceof C42741) {
            c42741 = (C42741) continuation;
            int i10 = c42741.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c42741.label = i10 - Integer.MIN_VALUE;
            } else {
                c42741 = new C42741(continuation);
            }
        } else {
            c42741 = new C42741(continuation);
        }
        Object objO = c42741.result;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = c42741.label;
        int i12 = 1;
        if (i11 == 0) {
            r.b(objO);
            C1722s c1722s = new C1722s();
            Context context = options.getContext();
            G scope = options.getScope();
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
            p308oi.l lVar2 = null;
            boolean z10 = false;
            PageViewState pageViewState2 = new PageViewState(pageViewStyle, context, scope, amsKit, bag, idMSBagService, account, androidBundleInfo, platform, new F7.r(c1722s, 12), lVar2, options.getPageViewStateHandler(), z10, false, true, webContainerOptions, new LoudAuthenticationKt$showLoudAuthPageView$loudAuthPageViewState$3(n10, null), 12416, null);
            lVar.invoke(pageViewState2);
            c42741.L$0 = pageViewState2;
            c42741.label = 1;
            objO = c1722s.O(c42741);
            if (objO == aVar) {
                return aVar;
            }
            pageViewState = pageViewState2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pageViewState = (PageViewState) c42741.L$0;
            r.b(objO);
        }
        return new LoudAuthPageViewOutcome(pageViewState, (PageViewResult) objO);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showLoudAuthPageView$lambda$1(Nj.r rVar, PageViewResult pageViewResult) {
        l.g(pageViewResult, "pageViewResult");
        rVar.u(pageViewResult);
        return Unit.f62964a;
    }
}
