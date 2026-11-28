package com.apple.mediaservices.amsfacade.internal;

import ai.C8541r;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudLoginResponse;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudToken;
import com.apple.mediaservices.amsfacade.AmsApi;
import com.apple.mediaservices.amsfacade.DialogHandler;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.icloud.ICloudAuthenticateTask;
import com.apple.mediaservices.amskit.idms.IdMSBagService;
import com.apple.mediaservices.amskit.network.HTTPResponse;
import com.google.gson.Gson;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.net.URL;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1711b;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u0000 !2\u00020\u0001:\u0001!BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u001e\u0010\u000e\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001c\u0010\u001b\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u001b\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001fR,\u0010\u000e\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010 ¨\u0006\""}, m26487d2 = {"Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;", "", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amsfacade/internal/AccountManager;", "accountManager", "Lcom/apple/mediaservices/amsfacade/DialogHandler;", "dialogHandler", "Lkotlin/Function0;", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;", "getIdmsEnvironment", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "getICloudBagUrl", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amsfacade/internal/AccountManager;Lcom/apple/mediaservices/amsfacade/DialogHandler;Loi/a;Loi/l;)V", "", "isRetry", "Lcom/apple/mediaservices/amskit/network/HTTPResponse;", "performICloudAuth", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handlePETTokenRetry", "Lcom/apple/mediaservices/amskit/AMSException;", "e", "isMissingPETToken", "(Lcom/apple/mediaservices/amskit/AMSException;)Z", "loginToICloud", "Lcom/apple/mediaservices/amskit/AMSKit;", "Lcom/apple/mediaservices/amsfacade/internal/AccountManager;", "Lcom/apple/mediaservices/amsfacade/DialogHandler;", "Loi/a;", "Loi/l;", "Companion", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ICloudCoordinator {
    private final AccountManager accountManager;
    private final AMSKit amsKit;
    private final DialogHandler dialogHandler;
    private final InterfaceC21233l<Continuation<? super String>, Object> getICloudBagUrl;
    private final InterfaceC21222a<IdMSBagService.Environment> getIdmsEnvironment;
    public static final int $stable = 8;
    private static final int IDMS_MISSING_PET_TOKEN = AppleMediaServicesCore.IdMSErrorCode.missingPETToken.value;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.ICloudCoordinator$handlePETTokenRetry$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsfacade.internal.ICloudCoordinator", m24904f = "ICloudCoordinator.kt", m24905l = {103, 111}, m24906m = "handlePETTokenRetry")
    public static final class C157251 extends AbstractC18775c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C157251(Continuation<? super C157251> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ICloudCoordinator.this.handlePETTokenRetry(false, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.ICloudCoordinator$loginToICloud$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsfacade.internal.ICloudCoordinator", m24904f = "ICloudCoordinator.kt", m24905l = {26, 33, 35}, m24906m = "loginToICloud")
    public static final class C157261 extends AbstractC18775c {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C157261(Continuation<? super C157261> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ICloudCoordinator.this.loginToICloud(false, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.ICloudCoordinator$performICloudAuth$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsfacade.internal.ICloudCoordinator", m24904f = "ICloudCoordinator.kt", m24905l = {54, 57, 59, 73, 75, 82}, m24906m = "performICloudAuth")
    public static final class C157271 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        public C157271(Continuation<? super C157271> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ICloudCoordinator.this.performICloudAuth(false, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ICloudCoordinator(AMSKit amsKit, AccountManager accountManager, DialogHandler dialogHandler, InterfaceC21222a<? extends IdMSBagService.Environment> getIdmsEnvironment, InterfaceC21233l<? super Continuation<? super String>, ? extends Object> getICloudBagUrl) {
        C19981l.m26525g(amsKit, "amsKit");
        C19981l.m26525g(accountManager, "accountManager");
        C19981l.m26525g(dialogHandler, "dialogHandler");
        C19981l.m26525g(getIdmsEnvironment, "getIdmsEnvironment");
        C19981l.m26525g(getICloudBagUrl, "getICloudBagUrl");
        this.amsKit = amsKit;
        this.accountManager = accountManager;
        this.dialogHandler = dialogHandler;
        this.getIdmsEnvironment = getIdmsEnvironment;
        this.getICloudBagUrl = getICloudBagUrl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object handlePETTokenRetry(boolean z10, Continuation<? super HTTPResponse> continuation) {
        C157251 c157251;
        if (continuation instanceof C157251) {
            c157251 = (C157251) continuation;
            int i10 = c157251.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c157251.label = i10 - Integer.MIN_VALUE;
            } else {
                c157251 = new C157251(continuation);
            }
        } else {
            c157251 = new C157251(continuation);
        }
        Object objPresentAuthDialog = c157251.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c157251.label;
        if (i11 == 0) {
            C8541r.m11034b(objPresentAuthDialog);
            if (z10) {
                return null;
            }
            DialogHandler dialogHandler = this.dialogHandler;
            AmsApi.AuthType authType = AmsApi.AuthType.SilentPreferred;
            c157251.L$0 = this;
            c157251.label = 1;
            objPresentAuthDialog = dialogHandler.presentAuthDialog(authType, c157251);
            if (objPresentAuthDialog != enumC18475a) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objPresentAuthDialog);
            return objPresentAuthDialog;
        }
        this = (ICloudCoordinator) c157251.L$0;
        C8541r.m11034b(objPresentAuthDialog);
        if (!((Boolean) objPresentAuthDialog).booleanValue()) {
            return null;
        }
        c157251.L$0 = null;
        c157251.label = 2;
        Object objPerformICloudAuth = this.performICloudAuth(true, c157251);
        return objPerformICloudAuth == enumC18475a ? enumC18475a : objPerformICloudAuth;
    }

    private final boolean isMissingPETToken(AMSException e10) {
        Iterator it = ICloudCoordinatorKt.amsErrorsSequence(e10).iterator();
        while (it.hasNext()) {
            if (((int) ((AMSException) it.next()).errorCode) == IDMS_MISSING_PET_TOKEN) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ Object loginToICloud$default(ICloudCoordinator iCloudCoordinator, boolean z10, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return iCloudCoordinator.loginToICloud(z10, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x008c  */
    /* JADX WARN: Code duplicated, block: B:32:0x009f  */
    /* JADX WARN: Code duplicated, block: B:35:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ca A[PHI: r10 r11 r12
      0x00ca: PHI (r10v9 ??) = (r10v22 ??), (r10v12 ??) binds: [B:28:0x008a, B:41:0x00c5] A[DONT_GENERATE, DONT_INLINE]
      0x00ca: PHI (r11v8 ??) = (r11v26 ??), (r11v11 ??) binds: [B:28:0x008a, B:41:0x00c5] A[DONT_GENERATE, DONT_INLINE]
      0x00ca: PHI (r12v18 com.apple.mediaservices.amskit.accounts.MediaAccount) = 
      (r12v10 com.apple.mediaservices.amskit.accounts.MediaAccount)
      (r12v26 com.apple.mediaservices.amskit.accounts.MediaAccount)
     binds: [B:28:0x008a, B:41:0x00c5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ff A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x0100 A[Catch: AMSException -> 0x003c, CancellationException -> 0x0124, Exception -> 0x0140, TRY_ENTER, TryCatch #2 {AMSException -> 0x003c, CancellationException -> 0x0124, Exception -> 0x0140, blocks: (B:15:0x0037, B:53:0x011b, B:50:0x0100), top: B:66:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x011a  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b9, code lost:
    
        if (r12 == r7) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x013a, code lost:
    
        if (r12 == r7) goto L62;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.apple.mediaservices.amsfacade.internal.ICloudCoordinator, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v3, types: [com.apple.mediaservices.amsfacade.internal.ICloudCoordinator, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v9, types: [com.apple.mediaservices.amsfacade.internal.ICloudCoordinator, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v1, types: [com.apple.mediaservices.amsfacade.internal.ICloudCoordinator] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v14, types: [com.apple.mediaservices.amsfacade.internal.ICloudCoordinator, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v5, types: [com.apple.mediaservices.amsfacade.internal.ICloudCoordinator, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object performICloudAuth(boolean z10, Continuation<? super HTTPResponse> continuation) {
        C157271 c157271;
        ?? r11;
        ?? r10;
        MediaAccount mediaAccount;
        ?? r12;
        boolean z11;
        boolean zBooleanValue;
        ?? r13;
        ?? r14;
        String username;
        IdMSBagService idMSBagService;
        ?? r15;
        boolean z12;
        IdMSBagService idMSBagService2;
        ?? r16;
        String str;
        String str2;
        if (continuation instanceof C157271) {
            c157271 = (C157271) continuation;
            int i10 = c157271.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c157271.label = i10 - Integer.MIN_VALUE;
            } else {
                c157271 = new C157271(continuation);
            }
        } else {
            c157271 = new C157271(continuation);
        }
        C157271 c157272 = c157271;
        Object objHandlePETTokenRetry = c157272.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        try {
            switch (c157272.label) {
                case 0:
                    C8541r.m11034b(objHandlePETTokenRetry);
                    AccountManager accountManager = this.accountManager;
                    c157272.L$0 = this;
                    c157272.Z$0 = z10;
                    c157272.label = 1;
                    objHandlePETTokenRetry = accountManager.getActiveAccount$app_fuseRelease(c157272);
                    this = this;
                    r11 = z10;
                    if (objHandlePETTokenRetry != enumC18475a) {
                        mediaAccount = (MediaAccount) objHandlePETTokenRetry;
                        r14 = r10;
                        r13 = r11;
                        if (mediaAccount == null) {
                            DialogHandler dialogHandler = r10.dialogHandler;
                            AmsApi.AuthType authType = AmsApi.AuthType.Interactive;
                            c157272.L$0 = r10;
                            c157272.Z$0 = r11;
                            c157272.label = 2;
                            objHandlePETTokenRetry = dialogHandler.presentAuthDialog(authType, c157272);
                            if (objHandlePETTokenRetry != enumC18475a) {
                                boolean z13 = r11 == true ? 1 : 0;
                                r12 = r10;
                                z11 = z13 ? 1 : 0;
                                zBooleanValue = ((Boolean) objHandlePETTokenRetry).booleanValue();
                                if (!zBooleanValue) {
                                    return null;
                                }
                                AccountManager accountManager2 = r12.accountManager;
                                c157272.L$0 = r12;
                                c157272.Z$0 = z11;
                                c157272.Z$1 = zBooleanValue;
                                c157272.label = 3;
                                objHandlePETTokenRetry = accountManager2.getActiveAccount$app_fuseRelease(c157272);
                                r16 = r12;
                            }
                        } else {
                            username = mediaAccount.getIdentity().getUsername();
                            idMSBagService = new IdMSBagService(r14.amsKit, r14.getIdmsEnvironment.invoke());
                            InterfaceC21233l<Continuation<? super String>, Object> interfaceC21233l = r14.getICloudBagUrl;
                            c157272.L$0 = r14;
                            c157272.L$1 = username;
                            c157272.L$2 = idMSBagService;
                            c157272.Z$0 = r13;
                            c157272.label = 4;
                            objHandlePETTokenRetry = interfaceC21233l.invoke(c157272);
                            if (objHandlePETTokenRetry != enumC18475a) {
                                ?? r17 = r13;
                                r15 = r14;
                                z12 = r17 == true ? 1 : 0;
                                idMSBagService2 = idMSBagService;
                                str = username;
                                str2 = (String) objHandlePETTokenRetry;
                                if (str2 == null) {
                                    return null;
                                }
                                ICloudAuthenticateTask iCloudAuthenticateTask = ICloudAuthenticateTask.INSTANCE;
                                AMSKit aMSKit = r15.amsKit;
                                URL url = new URL(str2);
                                c157272.L$0 = r15;
                                c157272.L$1 = null;
                                c157272.L$2 = null;
                                c157272.Z$0 = z12;
                                c157272.label = 5;
                                objHandlePETTokenRetry = iCloudAuthenticateTask.perform(aMSKit, idMSBagService2, url, str, c157272);
                                this = z12;
                                z10 = r15;
                                if (objHandlePETTokenRetry == enumC18475a) {
                                }
                                return (HTTPResponse) ((Expected) objHandlePETTokenRetry).getOrThrow();
                            }
                        }
                        break;
                    }
                    return enumC18475a;
                case 1:
                    boolean z14 = c157272.Z$0;
                    ICloudCoordinator iCloudCoordinator = (ICloudCoordinator) c157272.L$0;
                    C8541r.m11034b(objHandlePETTokenRetry);
                    r10 = iCloudCoordinator;
                    r11 = z14;
                    mediaAccount = (MediaAccount) objHandlePETTokenRetry;
                    r14 = r10;
                    r13 = r11;
                    if (mediaAccount == null) {
                        DialogHandler dialogHandler2 = r10.dialogHandler;
                        AmsApi.AuthType authType2 = AmsApi.AuthType.Interactive;
                        c157272.L$0 = r10;
                        c157272.Z$0 = r11;
                        c157272.label = 2;
                        objHandlePETTokenRetry = dialogHandler2.presentAuthDialog(authType2, c157272);
                        if (objHandlePETTokenRetry != enumC18475a) {
                            boolean z15 = r11 == true ? 1 : 0;
                            r12 = r10;
                            z11 = z15 ? 1 : 0;
                            zBooleanValue = ((Boolean) objHandlePETTokenRetry).booleanValue();
                            if (!zBooleanValue) {
                                return null;
                            }
                            AccountManager accountManager3 = r12.accountManager;
                            c157272.L$0 = r12;
                            c157272.Z$0 = z11;
                            c157272.Z$1 = zBooleanValue;
                            c157272.label = 3;
                            objHandlePETTokenRetry = accountManager3.getActiveAccount$app_fuseRelease(c157272);
                            r16 = r12;
                        }
                        break;
                    } else {
                        username = mediaAccount.getIdentity().getUsername();
                        idMSBagService = new IdMSBagService(r14.amsKit, r14.getIdmsEnvironment.invoke());
                        InterfaceC21233l<Continuation<? super String>, Object> interfaceC21233l2 = r14.getICloudBagUrl;
                        c157272.L$0 = r14;
                        c157272.L$1 = username;
                        c157272.L$2 = idMSBagService;
                        c157272.Z$0 = r13;
                        c157272.label = 4;
                        objHandlePETTokenRetry = interfaceC21233l2.invoke(c157272);
                        if (objHandlePETTokenRetry != enumC18475a) {
                            ?? r18 = r13;
                            r15 = r14;
                            z12 = r18 == true ? 1 : 0;
                            idMSBagService2 = idMSBagService;
                            str = username;
                            str2 = (String) objHandlePETTokenRetry;
                            if (str2 == null) {
                                return null;
                            }
                            ICloudAuthenticateTask iCloudAuthenticateTask2 = ICloudAuthenticateTask.INSTANCE;
                            AMSKit aMSKit2 = r15.amsKit;
                            URL url2 = new URL(str2);
                            c157272.L$0 = r15;
                            c157272.L$1 = null;
                            c157272.L$2 = null;
                            c157272.Z$0 = z12;
                            c157272.label = 5;
                            objHandlePETTokenRetry = iCloudAuthenticateTask2.perform(aMSKit2, idMSBagService2, url2, str, c157272);
                            this = z12;
                            z10 = r15;
                            if (objHandlePETTokenRetry == enumC18475a) {
                            }
                            return (HTTPResponse) ((Expected) objHandlePETTokenRetry).getOrThrow();
                        }
                    }
                    return enumC18475a;
                case 2:
                    z11 = c157272.Z$0;
                    ICloudCoordinator iCloudCoordinator2 = (ICloudCoordinator) c157272.L$0;
                    C8541r.m11034b(objHandlePETTokenRetry);
                    r12 = iCloudCoordinator2;
                    zBooleanValue = ((Boolean) objHandlePETTokenRetry).booleanValue();
                    if (!zBooleanValue) {
                        return null;
                    }
                    AccountManager accountManager4 = r12.accountManager;
                    c157272.L$0 = r12;
                    c157272.Z$0 = z11;
                    c157272.Z$1 = zBooleanValue;
                    c157272.label = 3;
                    objHandlePETTokenRetry = accountManager4.getActiveAccount$app_fuseRelease(c157272);
                    r16 = r12;
                    break;
                    break;
                case 3:
                    z11 = c157272.Z$0;
                    ICloudCoordinator iCloudCoordinator3 = (ICloudCoordinator) c157272.L$0;
                    C8541r.m11034b(objHandlePETTokenRetry);
                    r16 = iCloudCoordinator3;
                    mediaAccount = (MediaAccount) objHandlePETTokenRetry;
                    Objects.toString(mediaAccount);
                    if (mediaAccount == null) {
                        return null;
                    }
                    ?? r19 = r16;
                    r13 = z11;
                    r14 = r19;
                    username = mediaAccount.getIdentity().getUsername();
                    idMSBagService = new IdMSBagService(r14.amsKit, r14.getIdmsEnvironment.invoke());
                    InterfaceC21233l<Continuation<? super String>, Object> interfaceC21233l3 = r14.getICloudBagUrl;
                    c157272.L$0 = r14;
                    c157272.L$1 = username;
                    c157272.L$2 = idMSBagService;
                    c157272.Z$0 = r13;
                    c157272.label = 4;
                    objHandlePETTokenRetry = interfaceC21233l3.invoke(c157272);
                    if (objHandlePETTokenRetry != enumC18475a) {
                        ?? r110 = r13;
                        r15 = r14;
                        z12 = r110 == true ? 1 : 0;
                        idMSBagService2 = idMSBagService;
                        str = username;
                        str2 = (String) objHandlePETTokenRetry;
                        if (str2 == null) {
                            return null;
                        }
                        ICloudAuthenticateTask iCloudAuthenticateTask3 = ICloudAuthenticateTask.INSTANCE;
                        AMSKit aMSKit3 = r15.amsKit;
                        URL url3 = new URL(str2);
                        c157272.L$0 = r15;
                        c157272.L$1 = null;
                        c157272.L$2 = null;
                        c157272.Z$0 = z12;
                        c157272.label = 5;
                        objHandlePETTokenRetry = iCloudAuthenticateTask3.perform(aMSKit3, idMSBagService2, url3, str, c157272);
                        this = z12;
                        z10 = r15;
                        if (objHandlePETTokenRetry == enumC18475a) {
                        }
                        return (HTTPResponse) ((Expected) objHandlePETTokenRetry).getOrThrow();
                    }
                    return enumC18475a;
                case 4:
                    boolean z16 = c157272.Z$0;
                    IdMSBagService idMSBagService3 = (IdMSBagService) c157272.L$2;
                    username = (String) c157272.L$1;
                    ICloudCoordinator iCloudCoordinator4 = (ICloudCoordinator) c157272.L$0;
                    C8541r.m11034b(objHandlePETTokenRetry);
                    idMSBagService2 = idMSBagService3;
                    r15 = iCloudCoordinator4;
                    z12 = z16;
                    str = username;
                    str2 = (String) objHandlePETTokenRetry;
                    if (str2 == null) {
                        return null;
                    }
                    ICloudAuthenticateTask iCloudAuthenticateTask4 = ICloudAuthenticateTask.INSTANCE;
                    AMSKit aMSKit4 = r15.amsKit;
                    URL url4 = new URL(str2);
                    c157272.L$0 = r15;
                    c157272.L$1 = null;
                    c157272.L$2 = null;
                    c157272.Z$0 = z12;
                    c157272.label = 5;
                    objHandlePETTokenRetry = iCloudAuthenticateTask4.perform(aMSKit4, idMSBagService2, url4, str, c157272);
                    this = z12;
                    z10 = r15;
                    if (objHandlePETTokenRetry == enumC18475a) {
                        return enumC18475a;
                    }
                    return (HTTPResponse) ((Expected) objHandlePETTokenRetry).getOrThrow();
                case 5:
                    boolean z17 = c157272.Z$0;
                    ICloudCoordinator iCloudCoordinator5 = (ICloudCoordinator) c157272.L$0;
                    C8541r.m11034b(objHandlePETTokenRetry);
                    this = z17;
                    z10 = iCloudCoordinator5;
                    return (HTTPResponse) ((Expected) objHandlePETTokenRetry).getOrThrow();
                case 6:
                    C8541r.m11034b(objHandlePETTokenRetry);
                    return (HTTPResponse) objHandlePETTokenRetry;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (AMSException e10) {
            if (!z10.isMissingPETToken(e10)) {
                return null;
            }
            c157272.L$0 = null;
            c157272.L$1 = null;
            c157272.L$2 = null;
            c157272.label = 6;
            objHandlePETTokenRetry = z10.handlePETTokenRetry(this, c157272);
        } catch (CancellationException e11) {
            throw e11;
        } catch (Exception unused) {
            return null;
        }
    }

    public static /* synthetic */ Object performICloudAuth$default(ICloudCoordinator iCloudCoordinator, boolean z10, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return iCloudCoordinator.performICloudAuth(z10, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0092  */
    /* JADX WARN: Code duplicated, block: B:40:0x009d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object loginToICloud(boolean z10, Continuation<? super String> continuation) {
        C157261 c157261;
        ICloudToken tokens;
        Object objLoginToICloud;
        if (continuation instanceof C157261) {
            c157261 = (C157261) continuation;
            int i10 = c157261.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c157261.label = i10 - Integer.MIN_VALUE;
            } else {
                c157261 = new C157261(continuation);
            }
        } else {
            c157261 = new C157261(continuation);
        }
        Object objPerformICloudAuth = c157261.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c157261.label;
        if (i11 == 0) {
            C8541r.m11034b(objPerformICloudAuth);
            c157261.L$0 = this;
            c157261.Z$0 = z10;
            c157261.label = 1;
            objPerformICloudAuth = performICloudAuth(z10, c157261);
            if (objPerformICloudAuth != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            z10 = c157261.Z$0;
            this = (ICloudCoordinator) c157261.L$0;
            C8541r.m11034b(objPerformICloudAuth);
        } else {
            if (i11 != 2) {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objPerformICloudAuth);
                return objPerformICloudAuth;
            }
            this = (ICloudCoordinator) c157261.L$0;
            C8541r.m11034b(objPerformICloudAuth);
        }
        if (((Boolean) objPerformICloudAuth).booleanValue()) {
            c157261.L$0 = null;
            c157261.label = 3;
            objLoginToICloud = this.loginToICloud(true, c157261);
            if (objLoginToICloud != enumC18475a) {
                return enumC18475a;
            }
            return objLoginToICloud;
        }
        return null;
        HTTPResponse hTTPResponse = (HTTPResponse) objPerformICloudAuth;
        if (hTTPResponse == null) {
            return null;
        }
        hTTPResponse.isStatusCodeSuccessful();
        hTTPResponse.getStatusCode();
        if (hTTPResponse.isStatusCodeSuccessful()) {
            try {
                byte[] body = hTTPResponse.getBody();
                if (body == null) {
                    return null;
                }
                ICloudLoginResponse iCloudLoginResponse = (ICloudLoginResponse) new Gson().fromJson(new String(body, C1711b.f5563b), ICloudLoginResponse.class);
                if (iCloudLoginResponse != null && (tokens = iCloudLoginResponse.getTokens()) != null) {
                    return tokens.getFamilyAuthAndroidToken();
                }
            } catch (Exception unused) {
            }
            return null;
        }
        if ((hTTPResponse.getStatusCode() == 401 || hTTPResponse.getStatusCode() == 422) && !z10) {
            DialogHandler dialogHandler = this.dialogHandler;
            AmsApi.AuthType authType = AmsApi.AuthType.SilentPreferred;
            c157261.L$0 = this;
            c157261.label = 2;
            objPerformICloudAuth = dialogHandler.presentAuthDialog(authType, c157261);
            if (objPerformICloudAuth != enumC18475a) {
                if (((Boolean) objPerformICloudAuth).booleanValue()) {
                    c157261.L$0 = null;
                    c157261.label = 3;
                    objLoginToICloud = this.loginToICloud(true, c157261);
                    if (objLoginToICloud != enumC18475a) {
                        return objLoginToICloud;
                    }
                }
            }
            return enumC18475a;
        }
        return null;
    }
}
