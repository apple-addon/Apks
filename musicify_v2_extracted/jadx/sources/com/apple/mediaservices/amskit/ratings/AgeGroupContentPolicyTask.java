package com.apple.mediaservices.amskit.ratings;

import N5.b0;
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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p020ai.n;
import p020ai.r;
import p042bi.E;
import p042bi.p;
import p129fi.a;
import p150gi.c;
import p150gi.e;
import p425ui.h;
import p425ui.i;
import p425ui.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00070\u0006j\u0002`\b0\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTask;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicy;", "Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyResult;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "options", "Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTask$Options;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Options", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AgeGroupContentPolicyTask {
    public static final AgeGroupContentPolicyTask INSTANCE = new AgeGroupContentPolicyTask();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTask$Options;", "", "native", "Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyTaskOptions;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyTaskOptions;)V", "getNative$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyTaskOptions;", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Options {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final AgeGroupContentPolicyTaskOptions native;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTask$Options$Companion;", "", "<init>", "()V", "build", "Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTask$Options;", "account", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "bagService", "Lcom/apple/mediaservices/amskit/bag/BagService;", "mediaType", "Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C5263g c5263g) {
                this();
            }

            public final Options build(MediaAccount account, BagService bagService, AgeGroupContentPolicyMediaType mediaType) {
                l.g(account, "account");
                l.g(bagService, "bagService");
                l.g(mediaType, "mediaType");
                AgeGroupContentPolicyTaskOptions ageGroupContentPolicyTaskOptionsBuild = new AgeGroupContentPolicyTaskOptionsBuilder(account.getInternal(), ((BagServiceImpl) bagService).getBag(), mediaType.getNative()).build();
                l.f(ageGroupContentPolicyTaskOptionsBuild, "build(...)");
                return new Options(ageGroupContentPolicyTaskOptionsBuild);
            }

            private Companion() {
            }
        }

        public Options(AgeGroupContentPolicyTaskOptions ageGroupContentPolicyTaskOptions) {
            l.g(ageGroupContentPolicyTaskOptions, "native");
            this.native = ageGroupContentPolicyTaskOptions;
        }

        /* JADX INFO: renamed from: getNative$AMSKit_fullRelease, reason: from getter */
        public final AgeGroupContentPolicyTaskOptions getNative() {
            return this.native;
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyTask$perform$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyTask", f = "AgeGroupContentPolicyTask.kt", l = {82}, m = "perform")
    public static final class AnonymousClass1 extends c {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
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
        Object objAwait = anonymousClass1.result;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            r.b(objAwait);
            AgeGroupContentPolicyResultTask ageGroupContentPolicyResultTaskPerform = AgeGroupContentPolicyTaskBindings.perform(aMSKit.getSessionOrThrow(), options.getNative());
            anonymousClass1.label = 1;
            objAwait = ageGroupContentPolicyResultTaskPerform.await(null, anonymousClass1);
            if (objAwait == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objAwait);
        }
        Expected expected = (Expected) objAwait;
        if (!(expected instanceof Expected.Success)) {
            if (!(expected instanceof Expected.Failure)) {
                throw new n();
            }
            return Expected.INSTANCE.failure(((Expected.Failure) expected).getException());
        }
        AgeGroupContentPolicyResult ageGroupContentPolicyResult = (AgeGroupContentPolicyResult) ((Expected.Success) expected).getValue();
        try {
            i iVarO = j.o(ageGroupContentPolicyResult.size());
            ArrayList arrayList = new ArrayList(p.A(iVarO, 10));
            Iterator<Long> it = iVarO.iterator();
            while (((h) it).f76989c) {
                com.apple.mediaservices.amskit.bindings.AgeGroupContentPolicy ageGroupContentPolicy = ageGroupContentPolicyResult.get(((E) it).a());
                l.f(ageGroupContentPolicy, "get(...)");
                arrayList.add(AgeGroupContentPolicyTaskKt.toPublic(ageGroupContentPolicy));
            }
            ageGroupContentPolicyResult.close();
            return Expected.INSTANCE.success(arrayList);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                b0.b(ageGroupContentPolicyResult, th2);
                throw th3;
            }
        }
    }
}
