package com.apple.mediaservices.amskit.fairplay;

import Nj.G;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.accounts.AccountIdentity;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.bag.BagImpl;
import com.apple.mediaservices.amskit.bindings.BundleInfoWrapper;
import com.apple.mediaservices.amskit.bindings.DataBuffer;
import com.apple.mediaservices.amskit.bindings.Error;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.bindings.ExpectedOTPResponse;
import com.apple.mediaservices.amskit.bindings.ExpectedUnit;
import com.apple.mediaservices.amskit.bindings.IBag;
import com.apple.mediaservices.amskit.bindings.OTPResponseTask;
import com.apple.mediaservices.amskit.bindings.Session;
import com.apple.mediaservices.amskit.bindings.TaskKt;
import com.apple.mediaservices.amskit.bindings.UnitTask;
import com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl;
import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import p020ai.n;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"IAnisetteProvider"})
@Namespace("AMSCore")
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ?\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$¨\u0006%"}, d2 = {"Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderAdaptor;", "Lcom/apple/mediaservices/amskit/bindings/IAnisetteProvider;", "Lcom/apple/mediaservices/amskit/fairplay/IAnisetteProvider;", "anisetteProvider", "LNj/G;", "scope", "<init>", "(Lcom/apple/mediaservices/amskit/fairplay/IAnisetteProvider;LNj/G;)V", "", AccountProperties.DSID, "Lcom/apple/mediaservices/amskit/bindings/OTPResponseTask;", "request", "(J)Lcom/apple/mediaservices/amskit/bindings/OTPResponseTask;", "Lcom/apple/mediaservices/amskit/bindings/Session;", "session", "Lcom/apple/mediaservices/amskit/bindings/DataBuffer;", "sim", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;", "identity", "", "type", "Lcom/apple/mediaservices/amskit/bindings/IBag;", "bag", "Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;", "bundleInfo", "Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "synchronize", "(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/DataBuffer;Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;ILcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "spim", "Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;", "account", "provision", "(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/DataBuffer;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;ILcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "eraseProvisioning", "(J)Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "Lcom/apple/mediaservices/amskit/fairplay/IAnisetteProvider;", "LNj/G;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AnisetteProviderAdaptor extends com.apple.mediaservices.amskit.bindings.IAnisetteProvider {
    private final IAnisetteProvider anisetteProvider;
    private final G scope;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor$eraseProvisioning$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor$eraseProvisioning$1", f = "IAnisetteProvider.kt", l = {BR.footerAction}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ UnitTask.Completable $completable;
        final /* synthetic */ long $dsid;
        int label;
        final /* synthetic */ AnisetteProviderAdaptor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(UnitTask.Completable completable, AnisetteProviderAdaptor anisetteProviderAdaptor, long j10, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$completable = completable;
            this.this$0 = anisetteProviderAdaptor;
            this.$dsid = j10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$completable, this.this$0, this.$dsid, continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            ExpectedUnit expectedUnit;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    Expected.Companion companion = Expected.INSTANCE;
                    AnisetteProviderAdaptor anisetteProviderAdaptor = this.this$0;
                    long j10 = this.$dsid;
                    IAnisetteProvider iAnisetteProvider = anisetteProviderAdaptor.anisetteProvider;
                    this.label = 1;
                    obj = iAnisetteProvider.mo215eraseProvisioning4PLdz1A(j10, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                Expected expected = (Expected) obj;
                if (expected instanceof Expected.Failure) {
                    expectedUnit = new ExpectedUnit(Error.INSTANCE.exceptionToError(((Expected.Failure) expected).getException()));
                } else {
                    if (!(expected instanceof Expected.Success)) {
                        throw new n();
                    }
                    expectedUnit = new ExpectedUnit((Unit) ((Expected.Success) expected).getValue());
                }
            } catch (Throwable th2) {
                expectedUnit = new ExpectedUnit(Error.INSTANCE.exceptionToError(th2));
            }
            this.$completable.complete(expectedUnit);
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor$provision$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor$provision$1", f = "IAnisetteProvider.kt", l = {125}, m = "invokeSuspend")
    public static final class C42391 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ MediaAccountAdaptor $account;
        final /* synthetic */ IBag $bag;
        final /* synthetic */ BundleInfoWrapper $bundleInfo;
        final /* synthetic */ UnitTask.Completable $completable;
        final /* synthetic */ DataBuffer $spim;
        final /* synthetic */ int $type;
        int label;
        final /* synthetic */ AnisetteProviderAdaptor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C42391(UnitTask.Completable completable, AnisetteProviderAdaptor anisetteProviderAdaptor, DataBuffer dataBuffer, MediaAccountAdaptor mediaAccountAdaptor, int i10, IBag iBag, BundleInfoWrapper bundleInfoWrapper, Continuation<? super C42391> continuation) {
            super(2, continuation);
            this.$completable = completable;
            this.this$0 = anisetteProviderAdaptor;
            this.$spim = dataBuffer;
            this.$account = mediaAccountAdaptor;
            this.$type = i10;
            this.$bag = iBag;
            this.$bundleInfo = bundleInfoWrapper;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C42391(this.$completable, this.this$0, this.$spim, this.$account, this.$type, this.$bag, this.$bundleInfo, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0059 A[Catch: all -> 0x006b, TryCatch #1 {all -> 0x006b, blocks: (B:17:0x0053, B:19:0x0059, B:22:0x006e, B:24:0x0072, B:25:0x0080, B:26:0x0085, B:14:0x004c), top: B:34:0x004c }] */
        /* JADX WARN: Code duplicated, block: B:22:0x006e A[Catch: all -> 0x006b, TryCatch #1 {all -> 0x006b, blocks: (B:17:0x0053, B:19:0x0059, B:22:0x006e, B:24:0x0072, B:25:0x0080, B:26:0x0085, B:14:0x004c), top: B:34:0x004c }] */
        /* JADX WARN: Code duplicated, block: B:24:0x0072 A[Catch: all -> 0x006b, TryCatch #1 {all -> 0x006b, blocks: (B:17:0x0053, B:19:0x0059, B:22:0x006e, B:24:0x0072, B:25:0x0080, B:26:0x0085, B:14:0x004c), top: B:34:0x004c }] */
        /* JADX WARN: Code duplicated, block: B:25:0x0080 A[Catch: all -> 0x006b, TryCatch #1 {all -> 0x006b, blocks: (B:17:0x0053, B:19:0x0059, B:22:0x006e, B:24:0x0072, B:25:0x0080, B:26:0x0085, B:14:0x004c), top: B:34:0x004c }] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            C42391 c42391;
            Throwable th2;
            ExpectedUnit expectedUnit;
            Expected expected;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                Expected.Companion companion = Expected.INSTANCE;
                AnisetteProviderAdaptor anisetteProviderAdaptor = this.this$0;
                DataBuffer dataBuffer = this.$spim;
                MediaAccountAdaptor mediaAccountAdaptor = this.$account;
                int i11 = this.$type;
                IBag iBag = this.$bag;
                BundleInfoWrapper bundleInfoWrapper = this.$bundleInfo;
                try {
                    IAnisetteProvider iAnisetteProvider = anisetteProviderAdaptor.anisetteProvider;
                    byte[] data = dataBuffer.getData();
                    MediaAccount mediaAccount = new MediaAccount(mediaAccountAdaptor);
                    EncodeHTTPRequestTask.AnisetteType anisetteTypeFromByte$AMSKit_fullRelease = EncodeHTTPRequestTask.AnisetteType.INSTANCE.fromByte$AMSKit_fullRelease((byte) i11);
                    BagImpl bagImpl = new BagImpl(iBag);
                    AndroidBundleInfo androidBundleInfo = bundleInfoWrapper.toAndroidBundleInfo();
                    this.label = 1;
                    c42391 = this;
                    try {
                        obj = iAnisetteProvider.provisioning(data, mediaAccount, anisetteTypeFromByte$AMSKit_fullRelease, bagImpl, androidBundleInfo, c42391);
                        if (obj == aVar) {
                            return aVar;
                        }
                        expected = (Expected) obj;
                        if (expected instanceof Expected.Failure) {
                            expectedUnit = new ExpectedUnit(Error.INSTANCE.exceptionToError(((Expected.Failure) expected).getException()));
                        } else {
                            if (expected instanceof Expected.Success) {
                                throw new n();
                            }
                            expectedUnit = new ExpectedUnit((Unit) ((Expected.Success) expected).getValue());
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        th2 = th;
                        expectedUnit = new ExpectedUnit(Error.INSTANCE.exceptionToError(th2));
                    }
                } catch (Throwable th4) {
                    th = th4;
                    c42391 = this;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    r.b(obj);
                    c42391 = this;
                    expected = (Expected) obj;
                    if (expected instanceof Expected.Failure) {
                        expectedUnit = new ExpectedUnit(Error.INSTANCE.exceptionToError(((Expected.Failure) expected).getException()));
                    } else {
                        if (expected instanceof Expected.Success) {
                            throw new n();
                        }
                        expectedUnit = new ExpectedUnit((Unit) ((Expected.Success) expected).getValue());
                    }
                } catch (Throwable th5) {
                    th2 = th5;
                    c42391 = this;
                    expectedUnit = new ExpectedUnit(Error.INSTANCE.exceptionToError(th2));
                }
            }
            c42391.$completable.complete(expectedUnit);
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C42391) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor$request$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor$request$1", f = "IAnisetteProvider.kt", l = {73}, m = "invokeSuspend")
    public static final class C42401 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ OTPResponseTask.Completable $completable;
        final /* synthetic */ long $dsid;
        int label;
        final /* synthetic */ AnisetteProviderAdaptor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C42401(OTPResponseTask.Completable completable, AnisetteProviderAdaptor anisetteProviderAdaptor, long j10, Continuation<? super C42401> continuation) {
            super(2, continuation);
            this.$completable = completable;
            this.this$0 = anisetteProviderAdaptor;
            this.$dsid = j10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.OTPResponse invokeSuspend$lambda$3$lambda$2(INativeAnisetteProvider.OTPResponse oTPResponse) {
            com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.OTPResponse oTPResponse2 = new com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.OTPResponse();
            oTPResponse2.mid(new DataBuffer(oTPResponse.getMid()));
            oTPResponse2.otp(new DataBuffer(oTPResponse.getOtp()));
            return oTPResponse2;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C42401(this.$completable, this.this$0, this.$dsid, continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            ExpectedOTPResponse expectedOTPResponse;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    Expected.Companion companion = Expected.INSTANCE;
                    AnisetteProviderAdaptor anisetteProviderAdaptor = this.this$0;
                    long j10 = this.$dsid;
                    IAnisetteProvider iAnisetteProvider = anisetteProviderAdaptor.anisetteProvider;
                    this.label = 1;
                    obj = iAnisetteProvider.mo216request4PLdz1A(j10, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                Expected map = ExpectedKt.map((Expected) obj, new a());
                if (map instanceof Expected.Failure) {
                    expectedOTPResponse = new ExpectedOTPResponse(Error.INSTANCE.exceptionToError(((Expected.Failure) map).getException()));
                } else {
                    if (!(map instanceof Expected.Success)) {
                        throw new n();
                    }
                    expectedOTPResponse = new ExpectedOTPResponse((com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.OTPResponse) ((Expected.Success) map).getValue());
                }
            } catch (Throwable th2) {
                expectedOTPResponse = new ExpectedOTPResponse(Error.INSTANCE.exceptionToError(th2));
            }
            this.$completable.complete(expectedOTPResponse);
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C42401) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor$synchronize$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor$synchronize$1", f = "IAnisetteProvider.kt", l = {98}, m = "invokeSuspend")
    public static final class C42411 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ IBag $bag;
        final /* synthetic */ BundleInfoWrapper $bundleInfo;
        final /* synthetic */ UnitTask.Completable $completable;
        final /* synthetic */ AccountIdentityImpl $identity;
        final /* synthetic */ DataBuffer $sim;
        final /* synthetic */ int $type;
        int label;
        final /* synthetic */ AnisetteProviderAdaptor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C42411(UnitTask.Completable completable, AnisetteProviderAdaptor anisetteProviderAdaptor, DataBuffer dataBuffer, AccountIdentityImpl accountIdentityImpl, int i10, IBag iBag, BundleInfoWrapper bundleInfoWrapper, Continuation<? super C42411> continuation) {
            super(2, continuation);
            this.$completable = completable;
            this.this$0 = anisetteProviderAdaptor;
            this.$sim = dataBuffer;
            this.$identity = accountIdentityImpl;
            this.$type = i10;
            this.$bag = iBag;
            this.$bundleInfo = bundleInfoWrapper;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C42411(this.$completable, this.this$0, this.$sim, this.$identity, this.$type, this.$bag, this.$bundleInfo, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0059 A[Catch: all -> 0x006b, TryCatch #1 {all -> 0x006b, blocks: (B:17:0x0053, B:19:0x0059, B:22:0x006e, B:24:0x0072, B:25:0x0080, B:26:0x0085, B:14:0x004c), top: B:34:0x004c }] */
        /* JADX WARN: Code duplicated, block: B:22:0x006e A[Catch: all -> 0x006b, TryCatch #1 {all -> 0x006b, blocks: (B:17:0x0053, B:19:0x0059, B:22:0x006e, B:24:0x0072, B:25:0x0080, B:26:0x0085, B:14:0x004c), top: B:34:0x004c }] */
        /* JADX WARN: Code duplicated, block: B:24:0x0072 A[Catch: all -> 0x006b, TryCatch #1 {all -> 0x006b, blocks: (B:17:0x0053, B:19:0x0059, B:22:0x006e, B:24:0x0072, B:25:0x0080, B:26:0x0085, B:14:0x004c), top: B:34:0x004c }] */
        /* JADX WARN: Code duplicated, block: B:25:0x0080 A[Catch: all -> 0x006b, TryCatch #1 {all -> 0x006b, blocks: (B:17:0x0053, B:19:0x0059, B:22:0x006e, B:24:0x0072, B:25:0x0080, B:26:0x0085, B:14:0x004c), top: B:34:0x004c }] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            C42411 c42411;
            Throwable th2;
            ExpectedUnit expectedUnit;
            Expected expected;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                Expected.Companion companion = Expected.INSTANCE;
                AnisetteProviderAdaptor anisetteProviderAdaptor = this.this$0;
                DataBuffer dataBuffer = this.$sim;
                AccountIdentityImpl accountIdentityImpl = this.$identity;
                int i11 = this.$type;
                IBag iBag = this.$bag;
                BundleInfoWrapper bundleInfoWrapper = this.$bundleInfo;
                try {
                    IAnisetteProvider iAnisetteProvider = anisetteProviderAdaptor.anisetteProvider;
                    byte[] data = dataBuffer.getData();
                    AccountIdentity accountIdentity = new AccountIdentity(accountIdentityImpl);
                    EncodeHTTPRequestTask.AnisetteType anisetteTypeFromByte$AMSKit_fullRelease = EncodeHTTPRequestTask.AnisetteType.INSTANCE.fromByte$AMSKit_fullRelease((byte) i11);
                    BagImpl bagImpl = new BagImpl(iBag);
                    AndroidBundleInfo androidBundleInfo = bundleInfoWrapper.toAndroidBundleInfo();
                    this.label = 1;
                    c42411 = this;
                    try {
                        obj = iAnisetteProvider.synchronize(data, accountIdentity, anisetteTypeFromByte$AMSKit_fullRelease, bagImpl, androidBundleInfo, c42411);
                        if (obj == aVar) {
                            return aVar;
                        }
                        expected = (Expected) obj;
                        if (expected instanceof Expected.Failure) {
                            expectedUnit = new ExpectedUnit(Error.INSTANCE.exceptionToError(((Expected.Failure) expected).getException()));
                        } else {
                            if (expected instanceof Expected.Success) {
                                throw new n();
                            }
                            expectedUnit = new ExpectedUnit((Unit) ((Expected.Success) expected).getValue());
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        th2 = th;
                        expectedUnit = new ExpectedUnit(Error.INSTANCE.exceptionToError(th2));
                    }
                } catch (Throwable th4) {
                    th = th4;
                    c42411 = this;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    r.b(obj);
                    c42411 = this;
                    expected = (Expected) obj;
                    if (expected instanceof Expected.Failure) {
                        expectedUnit = new ExpectedUnit(Error.INSTANCE.exceptionToError(((Expected.Failure) expected).getException()));
                    } else {
                        if (expected instanceof Expected.Success) {
                            throw new n();
                        }
                        expectedUnit = new ExpectedUnit((Unit) ((Expected.Success) expected).getValue());
                    }
                } catch (Throwable th5) {
                    th2 = th5;
                    c42411 = this;
                    expectedUnit = new ExpectedUnit(Error.INSTANCE.exceptionToError(th2));
                }
            }
            c42411.$completable.complete(expectedUnit);
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C42411) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    public AnisetteProviderAdaptor(IAnisetteProvider anisetteProvider, G scope) {
        l.g(anisetteProvider, "anisetteProvider");
        l.g(scope, "scope");
        this.anisetteProvider = anisetteProvider;
        this.scope = scope;
    }

    @Override // com.apple.mediaservices.amskit.bindings.IAnisetteProvider
    public UnitTask eraseProvisioning(long dsid) {
        UnitTask.Completable completableMake = UnitTask.Completable.make();
        G g10 = this.scope;
        l.d(completableMake);
        TaskKt.launchCatching(g10, completableMake, new AnonymousClass1(completableMake, this, dsid, null));
        UnitTask unitTaskTakeTask = completableMake.takeTask();
        l.f(unitTaskTakeTask, "takeTask(...)");
        return unitTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.IAnisetteProvider
    public UnitTask provision(Session session, DataBuffer spim, MediaAccountAdaptor account, int type, IBag bag, BundleInfoWrapper bundleInfo) {
        l.g(session, "session");
        l.g(spim, "spim");
        l.g(account, "account");
        l.g(bag, "bag");
        l.g(bundleInfo, "bundleInfo");
        UnitTask.Completable completableMake = UnitTask.Completable.make();
        G g10 = this.scope;
        l.d(completableMake);
        TaskKt.launchCatching(g10, completableMake, new C42391(completableMake, this, spim, account, type, bag, bundleInfo, null));
        UnitTask unitTaskTakeTask = completableMake.takeTask();
        l.f(unitTaskTakeTask, "takeTask(...)");
        return unitTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.IAnisetteProvider
    public OTPResponseTask request(long dsid) {
        OTPResponseTask.Completable completableMake = OTPResponseTask.Completable.make();
        G g10 = this.scope;
        l.d(completableMake);
        TaskKt.launchCatching(g10, completableMake, new C42401(completableMake, this, dsid, null));
        OTPResponseTask oTPResponseTaskTakeTask = completableMake.takeTask();
        l.f(oTPResponseTaskTakeTask, "takeTask(...)");
        return oTPResponseTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.IAnisetteProvider
    public UnitTask synchronize(Session session, DataBuffer sim, AccountIdentityImpl identity, int type, IBag bag, BundleInfoWrapper bundleInfo) {
        l.g(session, "session");
        l.g(sim, "sim");
        l.g(identity, "identity");
        l.g(bag, "bag");
        l.g(bundleInfo, "bundleInfo");
        UnitTask.Completable completableMake = UnitTask.Completable.make();
        G g10 = this.scope;
        l.d(completableMake);
        TaskKt.launchCatching(g10, completableMake, new C42411(completableMake, this, sim, identity, type, bag, bundleInfo, null));
        UnitTask unitTaskTakeTask = completableMake.takeTask();
        l.f(unitTaskTakeTask, "takeTask(...)");
        return unitTaskTakeTask;
    }
}
