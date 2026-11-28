package com.apple.mediaservices.amskit.idms;

import ai.C8541r;
import android.content.Context;
import androidx.work.AbstractC9554c;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.apple.mediaservices.amskit.accounts.AccountProvider;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.authentication.AuthenticateResult;
import com.apple.mediaservices.amskit.authentication.bootstrap.BootstrapAuthenticateTask;
import com.apple.mediaservices.amskit.bag.BagService;
import com.apple.mediaservices.amskit.bindings.Chrono;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAny;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1732w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\bH&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/idms/LivenessWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Ljava/lang/Class;", "getSelf", "()Ljava/lang/Class;", "Lcom/apple/mediaservices/amskit/AMSKit;", "getAMSKit", "()Lcom/apple/mediaservices/amskit/AMSKit;", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "getIdMSBagService", "()Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "Lcom/apple/mediaservices/amskit/bag/BagService;", "getBagService", "()Lcom/apple/mediaservices/amskit/bag/BagService;", "Landroidx/work/c$a;", "doWork", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class LivenessWorker extends CoroutineWorker {
    private static final String TAG = "LivenessWorker";

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.idms.LivenessWorker$doWork$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.idms.LivenessWorker", m24904f = "LivenessWorker.kt", m24905l = {78, 89, 103}, m24906m = "doWork$suspendImpl")
    public static final class C158711 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C158711(Continuation<? super C158711> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LivenessWorker.doWork$suspendImpl(LivenessWorker.this, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivenessWorker(Context context, WorkerParameters params) {
        super(context, params);
        C19981l.m26525g(context, "context");
        C19981l.m26525g(params, "params");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00da, code lost:
    
        if (r9 == r0) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object doWork$suspendImpl(LivenessWorker livenessWorker, Continuation<? super AbstractC9554c.a> continuation) {
        C158711 c158711;
        AMSKit aMSKit;
        MediaAccount account;
        LivenessWorker livenessWorker2;
        AMSKit aMSKit2;
        if (continuation instanceof C158711) {
            c158711 = (C158711) continuation;
            int i10 = c158711.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c158711.label = i10 - Integer.MIN_VALUE;
            } else {
                c158711 = livenessWorker.new C158711(continuation);
            }
        } else {
            c158711 = livenessWorker.new C158711(continuation);
        }
        C158711 c158712 = c158711;
        Object objPerform = c158712.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c158712.label;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objPerform);
                AMSKit aMSKit3 = livenessWorker.getAMSKit();
                AccountProvider accountProvider = new AccountProvider(aMSKit3);
                String accountClientIdentifier = aMSKit3.getBundleInfo().getAccountClientIdentifier();
                C19981l.m26524f(accountClientIdentifier, "getAccountClientIdentifier(...)");
                c158712.L$0 = livenessWorker;
                c158712.L$1 = aMSKit3;
                c158712.label = 1;
                Object activeMediaAccount = accountProvider.getActiveMediaAccount(accountClientIdentifier, c158712);
                if (activeMediaAccount != enumC18475a) {
                    aMSKit = aMSKit3;
                    objPerform = activeMediaAccount;
                }
                return enumC18475a;
            }
            if (i11 == 1) {
                AMSKit aMSKit4 = (AMSKit) c158712.L$1;
                LivenessWorker livenessWorker3 = (LivenessWorker) c158712.L$0;
                C8541r.m11034b(objPerform);
                aMSKit = aMSKit4;
                livenessWorker = livenessWorker3;
            } else if (i11 == 2) {
                aMSKit2 = (AMSKit) c158712.L$1;
                livenessWorker2 = (LivenessWorker) c158712.L$0;
                C8541r.m11034b(objPerform);
                account = ((AuthenticateResult) ((Expected) objPerform).getOrThrow()).getAccount();
                aMSKit = aMSKit2;
                livenessWorker = livenessWorker2;
                HeartBeatTask heartBeatTask = HeartBeatTask.INSTANCE;
                IdMSBagService idMSBagService = livenessWorker.getIdMSBagService();
                c158712.L$0 = livenessWorker;
                c158712.L$1 = null;
                c158712.label = 3;
                objPerform = heartBeatTask.perform(aMSKit, idMSBagService, account, c158712);
            } else {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                livenessWorker = (LivenessWorker) c158712.L$0;
                C8541r.m11034b(objPerform);
            }
            Chrono.TimePoint timePoint = (Chrono.TimePoint) ((Expected) objPerform).getOrThrow();
            Class<? extends LivenessWorker> self = livenessWorker.getSelf();
            Context applicationContext = livenessWorker.getApplicationContext();
            C19981l.m26524f(applicationContext, "getApplicationContext(...)");
            LivenessWorkerKt.scheduleNextLiveness(self, applicationContext, timePoint);
            return new AbstractC9554c.a.c();
            account = (MediaAccount) ((Expected) objPerform).getOrNull();
            if (account == null) {
                return new AbstractC9554c.a.C26114a();
            }
            if (C19981l.m26521c(account.getProperty(AccountProperties.HeartBeatToken), new AMSAny())) {
                BootstrapAuthenticateTask bootstrapAuthenticateTask = BootstrapAuthenticateTask.INSTANCE;
                BagService bagService = livenessWorker.getBagService();
                IdMSBagService idMSBagService2 = livenessWorker.getIdMSBagService();
                c158712.L$0 = livenessWorker;
                c158712.L$1 = aMSKit;
                c158712.label = 2;
                objPerform = bootstrapAuthenticateTask.perform(aMSKit, bagService, idMSBagService2, account, c158712);
                if (objPerform != enumC18475a) {
                    livenessWorker2 = livenessWorker;
                    aMSKit2 = aMSKit;
                    account = ((AuthenticateResult) ((Expected) objPerform).getOrThrow()).getAccount();
                    aMSKit = aMSKit2;
                    livenessWorker = livenessWorker2;
                    HeartBeatTask heartBeatTask2 = HeartBeatTask.INSTANCE;
                    IdMSBagService idMSBagService3 = livenessWorker.getIdMSBagService();
                    c158712.L$0 = livenessWorker;
                    c158712.L$1 = null;
                    c158712.label = 3;
                    objPerform = heartBeatTask2.perform(aMSKit, idMSBagService3, account, c158712);
                }
            } else {
                HeartBeatTask heartBeatTask3 = HeartBeatTask.INSTANCE;
                IdMSBagService idMSBagService4 = livenessWorker.getIdMSBagService();
                c158712.L$0 = livenessWorker;
                c158712.L$1 = null;
                c158712.label = 3;
                objPerform = heartBeatTask3.perform(aMSKit, idMSBagService4, account, c158712);
            }
            return enumC18475a;
        } catch (AMSException e10) {
            return C1732w.m2979x(e10.errorChain, "301_401", false) ? new AbstractC9554c.a.C26114a() : new AbstractC9554c.a.b();
        } catch (Exception unused) {
            return new AbstractC9554c.a.b();
        }
    }

    @Override // androidx.work.CoroutineWorker
    public Object doWork(Continuation<? super AbstractC9554c.a> continuation) {
        return doWork$suspendImpl(this, continuation);
    }

    public abstract AMSKit getAMSKit();

    public abstract BagService getBagService();

    public abstract IdMSBagService getIdMSBagService();

    public abstract Class<? extends LivenessWorker> getSelf();
}
