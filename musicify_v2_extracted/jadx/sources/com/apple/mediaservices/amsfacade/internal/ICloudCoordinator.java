package com.apple.mediaservices.amsfacade.internal;

import Gj.C1150b;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudLoginResponse;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudToken;
import com.apple.mediaservices.amsfacade.AmsApi;
import com.apple.mediaservices.amsfacade.DialogHandler;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore;
import com.apple.mediaservices.amskit.idms.IdMSBagService;
import com.apple.mediaservices.amskit.network.HTTPResponse;
import com.google.gson.Gson;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.c;
import p150gi.e;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u0000 !2\u00020\u0001:\u0001!BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u001e\u0010\u000e\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001c\u0010\u001b\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u001b\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001fR,\u0010\u000e\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010 ¨\u0006\""}, d2 = {"Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;", "", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amsfacade/internal/AccountManager;", "accountManager", "Lcom/apple/mediaservices/amsfacade/DialogHandler;", "dialogHandler", "Lkotlin/Function0;", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;", "getIdmsEnvironment", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "getICloudBagUrl", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amsfacade/internal/AccountManager;Lcom/apple/mediaservices/amsfacade/DialogHandler;Loi/a;Loi/l;)V", "", "isRetry", "Lcom/apple/mediaservices/amskit/network/HTTPResponse;", "performICloudAuth", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handlePETTokenRetry", "Lcom/apple/mediaservices/amskit/AMSException;", "e", "isMissingPETToken", "(Lcom/apple/mediaservices/amskit/AMSException;)Z", "loginToICloud", "Lcom/apple/mediaservices/amskit/AMSKit;", "Lcom/apple/mediaservices/amsfacade/internal/AccountManager;", "Lcom/apple/mediaservices/amsfacade/DialogHandler;", "Loi/a;", "Loi/l;", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ICloudCoordinator {
    private final AccountManager accountManager;
    private final AMSKit amsKit;
    private final DialogHandler dialogHandler;
    private final l<Continuation<? super String>, Object> getICloudBagUrl;
    private final p308oi.a<IdMSBagService.Environment> getIdmsEnvironment;
    public static final int $stable = 8;
    private static final int IDMS_MISSING_PET_TOKEN = AppleMediaServicesCore.IdMSErrorCode.missingPETToken.value;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.ICloudCoordinator$handlePETTokenRetry$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amsfacade.internal.ICloudCoordinator", f = "ICloudCoordinator.kt", l = {103, 111}, m = "handlePETTokenRetry")
    public static final class AnonymousClass1 extends c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ICloudCoordinator.this.handlePETTokenRetry(false, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.ICloudCoordinator$loginToICloud$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amsfacade.internal.ICloudCoordinator", f = "ICloudCoordinator.kt", l = {26, 33, 35}, m = "loginToICloud")
    public static final class C42041 extends c {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C42041(Continuation<? super C42041> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ICloudCoordinator.this.loginToICloud(false, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.ICloudCoordinator$performICloudAuth$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amsfacade.internal.ICloudCoordinator", f = "ICloudCoordinator.kt", l = {54, 57, 59, 73, 75, 82}, m = "performICloudAuth")
    public static final class C42051 extends c {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        public C42051(Continuation<? super C42051> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ICloudCoordinator.this.performICloudAuth(false, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ICloudCoordinator(AMSKit amsKit, AccountManager accountManager, DialogHandler dialogHandler, p308oi.a<? extends IdMSBagService.Environment> getIdmsEnvironment, l<? super Continuation<? super String>, ? extends Object> getICloudBagUrl) {
        kotlin.jvm.internal.l.g(amsKit, "amsKit");
        kotlin.jvm.internal.l.g(accountManager, "accountManager");
        kotlin.jvm.internal.l.g(dialogHandler, "dialogHandler");
        kotlin.jvm.internal.l.g(getIdmsEnvironment, "getIdmsEnvironment");
        kotlin.jvm.internal.l.g(getICloudBagUrl, "getICloudBagUrl");
        this.amsKit = amsKit;
        this.accountManager = accountManager;
        this.dialogHandler = dialogHandler;
        this.getIdmsEnvironment = getIdmsEnvironment;
        this.getICloudBagUrl = getICloudBagUrl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object handlePETTokenRetry(boolean z10, Continuation<? super HTTPResponse> continuation) {
        AnonymousClass1 anonymousClass1;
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
        Object objPresentAuthDialog = anonymousClass1.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            r.b(objPresentAuthDialog);
            if (z10) {
                return null;
            }
            DialogHandler dialogHandler = this.dialogHandler;
            AmsApi.AuthType authType = AmsApi.AuthType.SilentPreferred;
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 1;
            objPresentAuthDialog = dialogHandler.presentAuthDialog(authType, anonymousClass1);
            if (objPresentAuthDialog != aVar) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objPresentAuthDialog);
            return objPresentAuthDialog;
        }
        this = (ICloudCoordinator) anonymousClass1.L$0;
        r.b(objPresentAuthDialog);
        if (!((Boolean) objPresentAuthDialog).booleanValue()) {
            return null;
        }
        anonymousClass1.L$0 = null;
        anonymousClass1.label = 2;
        Object objPerformICloudAuth = this.performICloudAuth(true, anonymousClass1);
        return objPerformICloudAuth == aVar ? aVar : objPerformICloudAuth;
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
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object performICloudAuth(boolean r11, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.network.HTTPResponse> r12) {
        /*
            Method dump skipped, instruction units count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amsfacade.internal.ICloudCoordinator.performICloudAuth(boolean, kotlin.coroutines.Continuation):java.lang.Object");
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
        C42041 c42041;
        ICloudToken tokens;
        Object objLoginToICloud;
        if (continuation instanceof C42041) {
            c42041 = (C42041) continuation;
            int i10 = c42041.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c42041.label = i10 - Integer.MIN_VALUE;
            } else {
                c42041 = new C42041(continuation);
            }
        } else {
            c42041 = new C42041(continuation);
        }
        Object objPerformICloudAuth = c42041.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c42041.label;
        if (i11 == 0) {
            r.b(objPerformICloudAuth);
            c42041.L$0 = this;
            c42041.Z$0 = z10;
            c42041.label = 1;
            objPerformICloudAuth = performICloudAuth(z10, c42041);
            if (objPerformICloudAuth != aVar) {
            }
            return aVar;
        }
        if (i11 == 1) {
            z10 = c42041.Z$0;
            this = (ICloudCoordinator) c42041.L$0;
            r.b(objPerformICloudAuth);
        } else {
            if (i11 != 2) {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(objPerformICloudAuth);
                return objPerformICloudAuth;
            }
            this = (ICloudCoordinator) c42041.L$0;
            r.b(objPerformICloudAuth);
        }
        if (((Boolean) objPerformICloudAuth).booleanValue()) {
            c42041.L$0 = null;
            c42041.label = 3;
            objLoginToICloud = this.loginToICloud(true, c42041);
            if (objLoginToICloud != aVar) {
                return aVar;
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
                ICloudLoginResponse iCloudLoginResponse = (ICloudLoginResponse) new Gson().fromJson(new String(body, C1150b.f5517b), ICloudLoginResponse.class);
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
            c42041.L$0 = this;
            c42041.label = 2;
            objPerformICloudAuth = dialogHandler.presentAuthDialog(authType, c42041);
            if (objPerformICloudAuth != aVar) {
                if (((Boolean) objPerformICloudAuth).booleanValue()) {
                    c42041.L$0 = null;
                    c42041.label = 3;
                    objLoginToICloud = this.loginToICloud(true, c42041);
                    if (objLoginToICloud != aVar) {
                        return objLoginToICloud;
                    }
                }
            }
            return aVar;
        }
        return null;
    }
}
