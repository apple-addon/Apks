package com.apple.mediaservices.amskit.ratings;

import ai.C8537n;
import ai.C8541r;
import bi.AbstractC10053E;
import bi.C10077p;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.bag.BagService;
import com.apple.mediaservices.amskit.bag.BagServiceImpl;
import com.apple.mediaservices.amskit.bindings.AgeGroupContentPolicyResult;
import com.apple.mediaservices.amskit.bindings.AgeGroupContentPolicyResultTask;
import com.apple.mediaservices.amskit.bindings.AgeGroupContentPolicyTaskOptions;
import com.apple.mediaservices.amskit.bindings.AgeGroupContentPolicyTaskOptionsBuilder;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ratings.AgeGroupContentPolicyTaskBindings;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p279N5.C3874b0;
import p902ui.C23537h;
import p902ui.C23538i;
import p902ui.C23539j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00070\u0006j\u0002`\b0\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\r¨\u0006\u000f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTask;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicy;", "Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyResult;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "options", "Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTask$Options;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Options", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AgeGroupContentPolicyTask {
    public static final AgeGroupContentPolicyTask INSTANCE = new AgeGroupContentPolicyTask();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTask$Options;", "", "native", "Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyTaskOptions;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyTaskOptions;)V", "getNative$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyTaskOptions;", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Options {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final AgeGroupContentPolicyTaskOptions native;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTask$Options$Companion;", "", "<init>", "()V", "build", "Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTask$Options;", "account", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "bagService", "Lcom/apple/mediaservices/amskit/bag/BagService;", "mediaType", "Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final Options build(MediaAccount account, BagService bagService, AgeGroupContentPolicyMediaType mediaType) {
                C19981l.m26525g(account, "account");
                C19981l.m26525g(bagService, "bagService");
                C19981l.m26525g(mediaType, "mediaType");
                AgeGroupContentPolicyTaskOptions ageGroupContentPolicyTaskOptionsBuild = new AgeGroupContentPolicyTaskOptionsBuilder(account.getInternal(), ((BagServiceImpl) bagService).getBag(), mediaType.getNative()).build();
                C19981l.m26524f(ageGroupContentPolicyTaskOptionsBuild, "build(...)");
                return new Options(ageGroupContentPolicyTaskOptionsBuild);
            }

            private Companion() {
            }
        }

        public Options(AgeGroupContentPolicyTaskOptions ageGroupContentPolicyTaskOptions) {
            C19981l.m26525g(ageGroupContentPolicyTaskOptions, "native");
            this.native = ageGroupContentPolicyTaskOptions;
        }

        /* JADX INFO: renamed from: getNative$AMSKit_fullRelease, reason: from getter */
        public final AgeGroupContentPolicyTaskOptions getNative() {
            return this.native;
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyTask$perform$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyTask", m24904f = "AgeGroupContentPolicyTask.kt", m24905l = {82}, m24906m = "perform")
    public static final class C159101 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C159101(Continuation<? super C159101> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AgeGroupContentPolicyTask.this.perform(null, null, this);
        }
    }

    private AgeGroupContentPolicyTask() {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object perform(AMSKit aMSKit, Options options, Continuation<? super Expected<List<AgeGroupContentPolicy>>> continuation) throws Exception {
        C159101 c159101;
        if (continuation instanceof C159101) {
            c159101 = (C159101) continuation;
            int i10 = c159101.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c159101.label = i10 - Integer.MIN_VALUE;
            } else {
                c159101 = new C159101(continuation);
            }
        } else {
            c159101 = new C159101(continuation);
        }
        Object objAwait = c159101.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c159101.label;
        if (i11 == 0) {
            C8541r.m11034b(objAwait);
            AgeGroupContentPolicyResultTask ageGroupContentPolicyResultTaskPerform = AgeGroupContentPolicyTaskBindings.perform(aMSKit.getSessionOrThrow(), options.getNative());
            c159101.label = 1;
            objAwait = ageGroupContentPolicyResultTaskPerform.await(null, c159101);
            if (objAwait == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objAwait);
        }
        Expected expected = (Expected) objAwait;
        if (!(expected instanceof Expected.Success)) {
            if (!(expected instanceof Expected.Failure)) {
                throw new C8537n();
            }
            return Expected.INSTANCE.failure(((Expected.Failure) expected).getException());
        }
        AgeGroupContentPolicyResult ageGroupContentPolicyResult = (AgeGroupContentPolicyResult) ((Expected.Success) expected).getValue();
        try {
            C23538i c23538iM29867o = C23539j.m29867o(ageGroupContentPolicyResult.size());
            ArrayList arrayList = new ArrayList(C10077p.m14397A(c23538iM29867o, 10));
            Iterator<Long> it = c23538iM29867o.iterator();
            while (((C23537h) it).f78745c) {
                com.apple.mediaservices.amskit.bindings.AgeGroupContentPolicy ageGroupContentPolicy = ageGroupContentPolicyResult.get(((AbstractC10053E) it).mo14315a());
                C19981l.m26524f(ageGroupContentPolicy, "get(...)");
                arrayList.add(AgeGroupContentPolicyTaskKt.toPublic(ageGroupContentPolicy));
            }
            ageGroupContentPolicyResult.close();
            return Expected.INSTANCE.success(arrayList);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(ageGroupContentPolicyResult, th2);
                throw th3;
            }
        }
    }
}
