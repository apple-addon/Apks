package com.apple.mediaservices.amskit.accounts;

import Zj.a;
import Zj.d;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.AccountProviderOverride;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.Subject;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p020ai.n;
import p020ai.r;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 -2\u00020\u0001:\u0002.-B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\nH\u0082@¢\u0006\u0004\b\r\u0010\fJ\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u0012\u0010\u0011J&\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019J \u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00162\u0006\u0010\u001b\u001a\u00020\u001aH\u0097@¢\u0006\u0004\b\u001c\u0010\u001dJ\u001e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00162\u0006\u0010\u0013\u001a\u00020\nH\u0097@¢\u0006\u0004\b\u001f\u0010\u0011J \u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00162\u0006\u0010\u001b\u001a\u00020\u001aH\u0097@¢\u0006\u0004\b \u0010\u001dJ \u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00162\u0006\u0010\"\u001a\u00020!H\u0097@¢\u0006\u0004\b#\u0010$J\u001c\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0016H\u0097@¢\u0006\u0004\b%\u0010\fJ\u001e\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00162\u0006\u0010\u0013\u001a\u00020\nH\u0097@¢\u0006\u0004\b&\u0010\u0011J&\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00162\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0097@¢\u0006\u0004\b'\u0010\u0019R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010(R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;", "Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;", "Lcom/apple/mediaservices/amskit/Subject;", "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;", "accountChangedSubject", "Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;", "storage", "<init>", "(Lcom/apple/mediaservices/amskit/Subject;Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;)V", "", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "getStoredAccounts", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOrInsertLocalAccount", "modifiedAccount", "", "updateLocalAccountStorefront", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateOtherAccountsActiveState", "mediaAccount", "Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;", "option", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$UpdateType;", "updateAccountInternal", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "clientIdentifier", "getActiveMediaAccount", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;", "getCookieProvider", "getLocalMediaAccount", "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "identity", "getMediaAccount", "(Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMediaAccounts", "removeAccount", "saveAccount", "Lcom/apple/mediaservices/amskit/Subject;", "Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;", "LZj/a;", "mutex", "LZj/a;", "Companion", "UpdateType", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class BasicAccountProvider implements IAccountProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Subject<AccountChangedSubject.AccountChangedEvent> accountChangedSubject;
    private final a mutex;
    private final IBasicAccountProviderStorage storage;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$Companion;", "", "<init>", "()V", "make", "Lcom/apple/mediaservices/amskit/AccountProviderOverride;", "storage", "Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;", "accountChangedSubject", "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public static /* synthetic */ AccountProviderOverride make$default(Companion companion, IBasicAccountProviderStorage iBasicAccountProviderStorage, AccountChangedSubject accountChangedSubject, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                accountChangedSubject = new AccountChangedSubject();
            }
            return companion.make(iBasicAccountProviderStorage, accountChangedSubject);
        }

        public final AccountProviderOverride make(IBasicAccountProviderStorage storage, AccountChangedSubject accountChangedSubject) {
            l.g(storage, "storage");
            l.g(accountChangedSubject, "accountChangedSubject");
            return new AccountProviderOverride(new BasicAccountProvider(accountChangedSubject, storage), accountChangedSubject);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$UpdateType;", "", "<init>", "(Ljava/lang/String;I)V", "NewAccountSaved", "ExistingAccountUpdated", "NoChanges", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum UpdateType {
        NewAccountSaved,
        ExistingAccountUpdated,
        NoChanges;

        private static final /* synthetic */ p169hi.a $ENTRIES = C4609h0.e(values());

        public static p169hi.a<UpdateType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[UpdateType.values().length];
            try {
                iArr[UpdateType.NewAccountSaved.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UpdateType.ExistingAccountUpdated.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UpdateType.NoChanges.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[IAccountProvider.AccountSaveOption.values().length];
            try {
                iArr2[IAccountProvider.AccountSaveOption.Update.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[IAccountProvider.AccountSaveOption.Create.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getActiveMediaAccount$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.accounts.BasicAccountProvider", f = "BasicAccountProvider.kt", l = {BR.text, 55}, m = "getActiveMediaAccount$suspendImpl")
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
            return BasicAccountProvider.getActiveMediaAccount$suspendImpl(BasicAccountProvider.this, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getCookieProvider$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.accounts.BasicAccountProvider", f = "BasicAccountProvider.kt", l = {BR.text}, m = "getCookieProvider$suspendImpl")
    public static final class C42071 extends c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C42071(Continuation<? super C42071> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BasicAccountProvider.getCookieProvider$suspendImpl(BasicAccountProvider.this, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getLocalMediaAccount$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.accounts.BasicAccountProvider", f = "BasicAccountProvider.kt", l = {BR.text, 73}, m = "getLocalMediaAccount$suspendImpl")
    public static final class C42081 extends c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C42081(Continuation<? super C42081> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BasicAccountProvider.getLocalMediaAccount$suspendImpl(BasicAccountProvider.this, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getMediaAccount$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.accounts.BasicAccountProvider", f = "BasicAccountProvider.kt", l = {BR.text, 80}, m = "getMediaAccount$suspendImpl")
    public static final class C42091 extends c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C42091(Continuation<? super C42091> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BasicAccountProvider.getMediaAccount$suspendImpl(BasicAccountProvider.this, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getMediaAccounts$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.accounts.BasicAccountProvider", f = "BasicAccountProvider.kt", l = {BR.text, 95}, m = "getMediaAccounts$suspendImpl")
    public static final class C42101 extends c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C42101(Continuation<? super C42101> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BasicAccountProvider.getMediaAccounts$suspendImpl(BasicAccountProvider.this, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getOrInsertLocalAccount$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.accounts.BasicAccountProvider", f = "BasicAccountProvider.kt", l = {37, 45}, m = "getOrInsertLocalAccount")
    public static final class C42111 extends c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C42111(Continuation<? super C42111> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BasicAccountProvider.this.getOrInsertLocalAccount(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getStoredAccounts$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.accounts.BasicAccountProvider", f = "BasicAccountProvider.kt", l = {29}, m = "getStoredAccounts")
    public static final class C42121 extends c {
        int label;
        /* synthetic */ Object result;

        public C42121(Continuation<? super C42121> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BasicAccountProvider.this.getStoredAccounts(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProvider$removeAccount$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.accounts.BasicAccountProvider", f = "BasicAccountProvider.kt", l = {BR.text, 104, BR.drawableResId, BR.duration}, m = "removeAccount$suspendImpl")
    public static final class C42131 extends c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C42131(Continuation<? super C42131> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BasicAccountProvider.removeAccount$suspendImpl(BasicAccountProvider.this, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProvider$saveAccount$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.accounts.BasicAccountProvider", f = "BasicAccountProvider.kt", l = {BR.fullName}, m = "saveAccount$suspendImpl")
    public static final class C42141 extends c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C42141(Continuation<? super C42141> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BasicAccountProvider.saveAccount$suspendImpl(BasicAccountProvider.this, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProvider$updateAccountInternal$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.accounts.BasicAccountProvider", f = "BasicAccountProvider.kt", l = {BR.text, BR.isInitialized, BR.isSeeAllVisible, BR.minHeightCollapsingToolbar, BR.nrPlayShareParticipants, BR.nrPlayShareParticipantsText}, m = "updateAccountInternal")
    public static final class C42151 extends c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C42151(Continuation<? super C42151> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BasicAccountProvider.this.updateAccountInternal(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProvider$updateLocalAccountStorefront$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.accounts.BasicAccountProvider", f = "BasicAccountProvider.kt", l = {BR.hideSchedule, BR.imageUrl}, m = "updateLocalAccountStorefront")
    public static final class C42161 extends c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C42161(Continuation<? super C42161> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BasicAccountProvider.this.updateLocalAccountStorefront(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProvider$updateOtherAccountsActiveState$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.accounts.BasicAccountProvider", f = "BasicAccountProvider.kt", l = {BR.invitee_first_name, BR.isDarkBG}, m = "updateOtherAccountsActiveState")
    public static final class C42171 extends c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C42171(Continuation<? super C42171> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BasicAccountProvider.this.updateOtherAccountsActiveState(null, this);
        }
    }

    public BasicAccountProvider(Subject<AccountChangedSubject.AccountChangedEvent> accountChangedSubject, IBasicAccountProviderStorage storage) {
        l.g(accountChangedSubject, "accountChangedSubject");
        l.g(storage, "storage");
        this.accountChangedSubject = accountChangedSubject;
        this.storage = storage;
        this.mutex = d.a();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0082 A[Catch: all -> 0x0033, TryCatch #1 {all -> 0x0033, blocks: (B:13:0x002f, B:27:0x0076, B:28:0x007c, B:30:0x0082, B:32:0x008f, B:36:0x0097, B:38:0x009b, B:41:0x00a5), top: B:51:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:38:0x009b A[Catch: all -> 0x0033, TRY_LEAVE, TryCatch #1 {all -> 0x0033, blocks: (B:13:0x002f, B:27:0x0076, B:28:0x007c, B:30:0x0082, B:32:0x008f, B:36:0x0097, B:38:0x009b, B:41:0x00a5), top: B:51:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a5 A[Catch: all -> 0x0033, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0033, blocks: (B:13:0x002f, B:27:0x0076, B:28:0x007c, B:30:0x0082, B:32:0x008f, B:36:0x0097, B:38:0x009b, B:41:0x00a5), top: B:51:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0096 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object getActiveMediaAccount$suspendImpl(BasicAccountProvider basicAccountProvider, String str, Continuation<? super Expected<MediaAccount>> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        a aVar;
        Throwable th2;
        a aVar2;
        Iterator it;
        Object next;
        MediaAccount mediaAccount;
        MediaAccount mediaAccount2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = basicAccountProvider.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = basicAccountProvider.new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        p129fi.a aVar3 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass1.label;
        try {
            if (i11 == 0) {
                r.b(obj);
                aVar = basicAccountProvider.mutex;
                anonymousClass1.L$0 = basicAccountProvider;
                anonymousClass1.L$1 = str;
                anonymousClass1.L$2 = aVar;
                anonymousClass1.label = 1;
                if (aVar.a(anonymousClass1) != aVar3) {
                }
                return aVar3;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = (a) anonymousClass1.L$1;
                str = (String) anonymousClass1.L$0;
                try {
                    r.b(obj);
                    it = ((Iterable) obj).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        mediaAccount2 = (MediaAccount) next;
                        if (!mediaAccount2.getIsActive(str) && !mediaAccount2.getIsLocal()) {
                            break;
                        }
                    }
                    mediaAccount = (MediaAccount) next;
                    if (mediaAccount == null) {
                        Expected expectedSuccess = Expected.INSTANCE.success(null);
                        aVar2.b(null);
                        return expectedSuccess;
                    }
                    Expected expectedSuccess2 = Expected.INSTANCE.success(mediaAccount);
                    aVar2.b(null);
                    return expectedSuccess2;
                } catch (Throwable th3) {
                    th2 = th3;
                    aVar = aVar2;
                    aVar.b(null);
                    throw th2;
                }
            }
            a aVar4 = (a) anonymousClass1.L$2;
            str = (String) anonymousClass1.L$1;
            BasicAccountProvider basicAccountProvider2 = (BasicAccountProvider) anonymousClass1.L$0;
            r.b(obj);
            aVar = aVar4;
            basicAccountProvider = basicAccountProvider2;
            anonymousClass1.L$0 = str;
            anonymousClass1.L$1 = aVar;
            anonymousClass1.L$2 = null;
            anonymousClass1.label = 2;
            Object storedAccounts = basicAccountProvider.getStoredAccounts(anonymousClass1);
            if (storedAccounts != aVar3) {
                a aVar5 = aVar;
                obj = storedAccounts;
                aVar2 = aVar5;
                it = ((Iterable) obj).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    mediaAccount2 = (MediaAccount) next;
                    if (!mediaAccount2.getIsActive(str)) {
                    }
                }
                mediaAccount = (MediaAccount) next;
                if (mediaAccount == null) {
                    Expected expectedSuccess3 = Expected.INSTANCE.success(null);
                    aVar2.b(null);
                    return expectedSuccess3;
                }
                Expected expectedSuccess4 = Expected.INSTANCE.success(mediaAccount);
                aVar2.b(null);
                return expectedSuccess4;
            }
            return aVar3;
        } catch (Throwable th4) {
            th2 = th4;
            aVar.b(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object getCookieProvider$suspendImpl(BasicAccountProvider basicAccountProvider, MediaAccount mediaAccount, Continuation<? super Expected<ICookieProvider>> continuation) {
        C42071 c42071;
        a aVar;
        if (continuation instanceof C42071) {
            c42071 = (C42071) continuation;
            int i10 = c42071.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c42071.label = i10 - Integer.MIN_VALUE;
            } else {
                c42071 = basicAccountProvider.new C42071(continuation);
            }
        } else {
            c42071 = basicAccountProvider.new C42071(continuation);
        }
        Object obj = c42071.result;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c42071.label;
        if (i11 == 0) {
            r.b(obj);
            aVar = basicAccountProvider.mutex;
            c42071.L$0 = basicAccountProvider;
            c42071.L$1 = mediaAccount;
            c42071.L$2 = aVar;
            c42071.label = 1;
            if (aVar.a(c42071) == aVar2) {
                return aVar2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            a aVar3 = (a) c42071.L$2;
            mediaAccount = (MediaAccount) c42071.L$1;
            BasicAccountProvider basicAccountProvider2 = (BasicAccountProvider) c42071.L$0;
            r.b(obj);
            aVar = aVar3;
            basicAccountProvider = basicAccountProvider2;
        }
        try {
            return Expected.INSTANCE.success(new BasicAccountProviderCookieProvider(basicAccountProvider.mutex, mediaAccount.getIdentity().m198getDsidsVKNKU(), basicAccountProvider.storage, null));
        } finally {
            aVar.b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object getLocalMediaAccount$suspendImpl(BasicAccountProvider basicAccountProvider, String str, Continuation<? super Expected<MediaAccount>> continuation) throws Throwable {
        C42081 c42081;
        a aVar;
        Throwable th2;
        a aVar2;
        if (continuation instanceof C42081) {
            c42081 = (C42081) continuation;
            int i10 = c42081.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c42081.label = i10 - Integer.MIN_VALUE;
            } else {
                c42081 = basicAccountProvider.new C42081(continuation);
            }
        } else {
            c42081 = basicAccountProvider.new C42081(continuation);
        }
        Object obj = c42081.result;
        p129fi.a aVar3 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c42081.label;
        try {
            if (i11 == 0) {
                r.b(obj);
                aVar = basicAccountProvider.mutex;
                c42081.L$0 = basicAccountProvider;
                c42081.L$1 = aVar;
                c42081.label = 1;
                if (aVar.a(c42081) != aVar3) {
                }
                return aVar3;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = (a) c42081.L$0;
                try {
                    r.b(obj);
                    Expected expectedSuccess = Expected.INSTANCE.success((MediaAccount) obj);
                    aVar2.b(null);
                    return expectedSuccess;
                } catch (Throwable th3) {
                    th2 = th3;
                    aVar = aVar2;
                    aVar.b(null);
                    throw th2;
                }
            }
            a aVar4 = (a) c42081.L$1;
            BasicAccountProvider basicAccountProvider2 = (BasicAccountProvider) c42081.L$0;
            r.b(obj);
            aVar = aVar4;
            basicAccountProvider = basicAccountProvider2;
            c42081.L$0 = aVar;
            c42081.L$1 = null;
            c42081.label = 2;
            Object orInsertLocalAccount = basicAccountProvider.getOrInsertLocalAccount(c42081);
            if (orInsertLocalAccount != aVar3) {
                a aVar5 = aVar;
                obj = orInsertLocalAccount;
                aVar2 = aVar5;
                Expected expectedSuccess2 = Expected.INSTANCE.success((MediaAccount) obj);
                aVar2.b(null);
                return expectedSuccess2;
            }
            return aVar3;
        } catch (Throwable th4) {
            th2 = th4;
            aVar.b(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0082 A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:13:0x002f, B:27:0x0076, B:28:0x007c, B:30:0x0082, B:34:0x0091, B:36:0x0095, B:37:0x009c), top: B:45:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0095 A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:13:0x002f, B:27:0x0076, B:28:0x007c, B:30:0x0082, B:34:0x0091, B:36:0x0095, B:37:0x009c), top: B:45:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:37:0x009c A[Catch: all -> 0x0033, TRY_LEAVE, TryCatch #0 {all -> 0x0033, blocks: (B:13:0x002f, B:27:0x0076, B:28:0x007c, B:30:0x0082, B:34:0x0091, B:36:0x0095, B:37:0x009c), top: B:45:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object getMediaAccount$suspendImpl(BasicAccountProvider basicAccountProvider, AccountIdentity accountIdentity, Continuation<? super Expected<MediaAccount>> continuation) throws Throwable {
        C42091 c42091;
        a aVar;
        Throwable th2;
        a aVar2;
        Iterator it;
        Object next;
        MediaAccount mediaAccount;
        Expected expectedSuccess;
        if (continuation instanceof C42091) {
            c42091 = (C42091) continuation;
            int i10 = c42091.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c42091.label = i10 - Integer.MIN_VALUE;
            } else {
                c42091 = basicAccountProvider.new C42091(continuation);
            }
        } else {
            c42091 = basicAccountProvider.new C42091(continuation);
        }
        Object obj = c42091.result;
        p129fi.a aVar3 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c42091.label;
        try {
            if (i11 == 0) {
                r.b(obj);
                aVar = basicAccountProvider.mutex;
                c42091.L$0 = basicAccountProvider;
                c42091.L$1 = accountIdentity;
                c42091.L$2 = aVar;
                c42091.label = 1;
                if (aVar.a(c42091) != aVar3) {
                }
                return aVar3;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = (a) c42091.L$1;
                accountIdentity = (AccountIdentity) c42091.L$0;
                try {
                    r.b(obj);
                    it = ((List) obj).iterator();
                    do {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!((MediaAccount) next).equals(accountIdentity));
                    mediaAccount = (MediaAccount) next;
                    if (mediaAccount != null) {
                        expectedSuccess = Expected.INSTANCE.success(mediaAccount);
                    } else {
                        expectedSuccess = Expected.INSTANCE.success(null);
                    }
                    aVar2.b(null);
                    return expectedSuccess;
                } catch (Throwable th3) {
                    th2 = th3;
                    aVar = aVar2;
                    aVar.b(null);
                    throw th2;
                }
            }
            a aVar4 = (a) c42091.L$2;
            accountIdentity = (AccountIdentity) c42091.L$1;
            BasicAccountProvider basicAccountProvider2 = (BasicAccountProvider) c42091.L$0;
            r.b(obj);
            aVar = aVar4;
            basicAccountProvider = basicAccountProvider2;
            c42091.L$0 = accountIdentity;
            c42091.L$1 = aVar;
            c42091.L$2 = null;
            c42091.label = 2;
            Object storedAccounts = basicAccountProvider.getStoredAccounts(c42091);
            if (storedAccounts != aVar3) {
                a aVar5 = aVar;
                obj = storedAccounts;
                aVar2 = aVar5;
                it = ((List) obj).iterator();
                do {
                    if (it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!((MediaAccount) next).equals(accountIdentity));
                mediaAccount = (MediaAccount) next;
                if (mediaAccount != null) {
                    expectedSuccess = Expected.INSTANCE.success(mediaAccount);
                } else {
                    expectedSuccess = Expected.INSTANCE.success(null);
                }
                aVar2.b(null);
                return expectedSuccess;
            }
            return aVar3;
        } catch (Throwable th4) {
            th2 = th4;
            aVar.b(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007a A[Catch: all -> 0x002f, TryCatch #1 {all -> 0x002f, blocks: (B:13:0x002b, B:27:0x0069, B:28:0x0074, B:30:0x007a, B:32:0x0087, B:33:0x008b), top: B:42:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0087 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0074 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object getMediaAccounts$suspendImpl(BasicAccountProvider basicAccountProvider, Continuation<? super Expected<List<MediaAccount>>> continuation) throws Throwable {
        C42101 c42101;
        a aVar;
        a aVar2;
        ArrayList arrayList;
        if (continuation instanceof C42101) {
            c42101 = (C42101) continuation;
            int i10 = c42101.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c42101.label = i10 - Integer.MIN_VALUE;
            } else {
                c42101 = basicAccountProvider.new C42101(continuation);
            }
        } else {
            c42101 = basicAccountProvider.new C42101(continuation);
        }
        Object obj = c42101.result;
        p129fi.a aVar3 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c42101.label;
        try {
            if (i11 == 0) {
                r.b(obj);
                aVar = basicAccountProvider.mutex;
                c42101.L$0 = basicAccountProvider;
                c42101.L$1 = aVar;
                c42101.label = 1;
                if (aVar.a(c42101) != aVar3) {
                }
                return aVar3;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = (a) c42101.L$0;
                try {
                    r.b(obj);
                    arrayList = new ArrayList();
                    for (Object obj2 : (Iterable) obj) {
                        if (!((MediaAccount) obj2).getIsLocal()) {
                            arrayList.add(obj2);
                        }
                    }
                    Expected expectedSuccess = Expected.INSTANCE.success(arrayList);
                    aVar2.b(null);
                    return expectedSuccess;
                } catch (Throwable th2) {
                    aVar = aVar2;
                    th = th2;
                    aVar.b(null);
                    throw th;
                }
            }
            a aVar4 = (a) c42101.L$1;
            BasicAccountProvider basicAccountProvider2 = (BasicAccountProvider) c42101.L$0;
            r.b(obj);
            aVar = aVar4;
            basicAccountProvider = basicAccountProvider2;
            c42101.L$0 = aVar;
            c42101.L$1 = null;
            c42101.label = 2;
            Object storedAccounts = basicAccountProvider.getStoredAccounts(c42101);
            if (storedAccounts != aVar3) {
                a aVar5 = aVar;
                obj = storedAccounts;
                aVar2 = aVar5;
                arrayList = new ArrayList();
                while (r8.hasNext()) {
                    if (!((MediaAccount) obj2).getIsLocal()) {
                        arrayList.add(obj2);
                    }
                }
                Expected expectedSuccess2 = Expected.INSTANCE.success(arrayList);
                aVar2.b(null);
                return expectedSuccess2;
            }
            return aVar3;
        } catch (Throwable th3) {
            th = th3;
            aVar.b(null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getOrInsertLocalAccount(Continuation<? super MediaAccount> continuation) throws Exception {
        C42111 c42111;
        Object next;
        MediaAccount mediaAccount;
        MediaAccount mediaAccount2;
        if (continuation instanceof C42111) {
            c42111 = (C42111) continuation;
            int i10 = c42111.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c42111.label = i10 - Integer.MIN_VALUE;
            } else {
                c42111 = new C42111(continuation);
            }
        } else {
            c42111 = new C42111(continuation);
        }
        Object storedAccounts = c42111.result;
        Object obj = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c42111.label;
        if (i11 == 0) {
            r.b(storedAccounts);
            c42111.label = 1;
            storedAccounts = getStoredAccounts(c42111);
            if (storedAccounts != obj) {
            }
            return obj;
        }
        if (i11 == 1) {
            r.b(storedAccounts);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mediaAccount = (MediaAccount) c42111.L$1;
            mediaAccount2 = (MediaAccount) c42111.L$0;
            r.b(storedAccounts);
        }
        mediaAccount.clearChanges();
        return mediaAccount2;
        Iterator it = ((Iterable) storedAccounts).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((MediaAccount) next).getIsLocal());
        MediaAccount mediaAccount3 = (MediaAccount) next;
        if (mediaAccount3 != null) {
            return mediaAccount3;
        }
        MediaAccount mediaAccount4 = new MediaAccount(AccountIdentity.INSTANCE.local(), null, 2, null);
        for (String str : AndroidBundleInfo.getKnownClientIds()) {
            l.d(str);
            mediaAccount4.setIsLocal(true, str);
        }
        IBasicAccountProviderStorage iBasicAccountProviderStorage = this.storage;
        c42111.L$0 = mediaAccount4;
        c42111.L$1 = mediaAccount4;
        c42111.label = 2;
        if (iBasicAccountProviderStorage.saveNewAccount(mediaAccount4, c42111) != obj) {
            mediaAccount = mediaAccount4;
            mediaAccount2 = mediaAccount;
            mediaAccount.clearChanges();
            return mediaAccount2;
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getStoredAccounts(Continuation<? super List<MediaAccount>> continuation) throws Exception {
        C42121 c42121;
        if (continuation instanceof C42121) {
            c42121 = (C42121) continuation;
            int i10 = c42121.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c42121.label = i10 - Integer.MIN_VALUE;
            } else {
                c42121 = new C42121(continuation);
            }
        } else {
            c42121 = new C42121(continuation);
        }
        Object accounts = c42121.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c42121.label;
        if (i11 == 0) {
            r.b(accounts);
            IBasicAccountProviderStorage iBasicAccountProviderStorage = this.storage;
            c42121.label = 1;
            accounts = iBasicAccountProviderStorage.getAccounts(c42121);
            if (accounts == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(accounts);
        }
        Iterable iterable = (Iterable) accounts;
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            ((MediaAccount) it.next()).clearChanges();
        }
        return iterable;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00c1 A[Catch: all -> 0x0060, TryCatch #0 {all -> 0x0060, blocks: (B:22:0x005b, B:53:0x0117, B:27:0x0071, B:37:0x00b5, B:38:0x00bb, B:40:0x00c1, B:44:0x00d0, B:46:0x00d4, B:49:0x0101), top: B:64:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00d4 A[Catch: all -> 0x0060, TRY_LEAVE, TryCatch #0 {all -> 0x0060, blocks: (B:22:0x005b, B:53:0x0117, B:27:0x0071, B:37:0x00b5, B:38:0x00bb, B:40:0x00c1, B:44:0x00d0, B:46:0x00d4, B:49:0x0101), top: B:64:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0101 A[Catch: all -> 0x0060, TRY_ENTER, TryCatch #0 {all -> 0x0060, blocks: (B:22:0x005b, B:53:0x0117, B:27:0x0071, B:37:0x00b5, B:38:0x00bb, B:40:0x00c1, B:44:0x00d0, B:46:0x00d4, B:49:0x0101), top: B:64:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0115  */
    /* JADX WARN: Code duplicated, block: B:52:0x0116  */
    /* JADX WARN: Code duplicated, block: B:56:0x0130  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x00d4, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10, types: [Zj.a] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v2, types: [Zj.a] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [Zj.a] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    public static Object removeAccount$suspendImpl(BasicAccountProvider basicAccountProvider, MediaAccount mediaAccount, Continuation<? super Expected<Unit>> continuation) throws Throwable {
        C42131 c42131;
        ?? r10;
        a aVar;
        MediaAccount mediaAccount2;
        BasicAccountProvider basicAccountProvider2;
        MediaAccount mediaAccount3;
        a aVar2;
        Iterator it;
        Object next;
        MediaAccount mediaAccount4;
        IBasicAccountProviderStorage iBasicAccountProviderStorage;
        String identifier;
        BasicAccountProvider basicAccountProvider3;
        IBasicAccountProviderStorage iBasicAccountProviderStorage2;
        long jM198getDsidsVKNKU;
        BasicAccountProvider basicAccountProvider4;
        BasicAccountProvider basicAccountProvider5 = basicAccountProvider;
        if (continuation instanceof C42131) {
            c42131 = (C42131) continuation;
            int i10 = c42131.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c42131.label = i10 - Integer.MIN_VALUE;
            } else {
                c42131 = basicAccountProvider5.new C42131(continuation);
            }
        } else {
            c42131 = basicAccountProvider5.new C42131(continuation);
        }
        Object obj = c42131.result;
        p129fi.a aVar3 = p129fi.a.COROUTINE_SUSPENDED;
        ?? r11 = c42131.label;
        try {
            try {
                if (r11 == 0) {
                    r.b(obj);
                    aVar = basicAccountProvider5.mutex;
                    c42131.L$0 = basicAccountProvider5;
                    mediaAccount2 = mediaAccount;
                    c42131.L$1 = mediaAccount2;
                    c42131.L$2 = aVar;
                    c42131.label = 1;
                    if (aVar.a(c42131) != aVar3) {
                    }
                    return aVar3;
                }
                if (r11 != 1) {
                    if (r11 != 2) {
                        if (r11 != 3) {
                            if (r11 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            r10 = (a) c42131.L$2;
                            mediaAccount3 = (MediaAccount) c42131.L$1;
                            basicAccountProvider4 = (BasicAccountProvider) c42131.L$0;
                            try {
                                r.b(obj);
                                r10 = r10;
                                Unit unit = Unit.f62964a;
                                r10.b(null);
                                basicAccountProvider4.accountChangedSubject.notify(new AccountChangedSubject.AccountChangedEvent(mediaAccount3.getIdentifier(), new AccountChangedMetadata(AccountChangedMetadata.Type.Removed, mediaAccount3.getIdentity())));
                                return Expected.INSTANCE.success(unit);
                            } catch (Throwable th2) {
                                th = th2;
                                r10.b(null);
                                throw th;
                            }
                        }
                        aVar2 = (a) c42131.L$2;
                        mediaAccount3 = (MediaAccount) c42131.L$1;
                        basicAccountProvider3 = (BasicAccountProvider) c42131.L$0;
                        r.b(obj);
                        iBasicAccountProviderStorage2 = basicAccountProvider3.storage;
                        jM198getDsidsVKNKU = mediaAccount3.getIdentity().m198getDsidsVKNKU();
                        c42131.L$0 = basicAccountProvider3;
                        c42131.L$1 = mediaAccount3;
                        c42131.L$2 = aVar2;
                        c42131.label = 4;
                        if (iBasicAccountProviderStorage2.mo201removeAllCookieForAccount4PLdz1A(jM198getDsidsVKNKU, c42131) != aVar3) {
                            r10 = aVar2;
                            basicAccountProvider4 = basicAccountProvider3;
                            Unit unit2 = Unit.f62964a;
                            r10.b(null);
                            basicAccountProvider4.accountChangedSubject.notify(new AccountChangedSubject.AccountChangedEvent(mediaAccount3.getIdentifier(), new AccountChangedMetadata(AccountChangedMetadata.Type.Removed, mediaAccount3.getIdentity())));
                            return Expected.INSTANCE.success(unit2);
                        }
                        return aVar3;
                    }
                    aVar2 = (a) c42131.L$2;
                    mediaAccount3 = (MediaAccount) c42131.L$1;
                    basicAccountProvider2 = (BasicAccountProvider) c42131.L$0;
                    r.b(obj);
                    it = ((List) obj).iterator();
                    do {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!l.c((MediaAccount) next, mediaAccount3));
                    mediaAccount4 = (MediaAccount) next;
                    if (mediaAccount4 == null) {
                        Expected expectedFailure = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.notFound, AMSException.Category.Generic, "Attempting to delete a non-existent account. account = " + mediaAccount3, "", (Throwable) null, (AMSAnyMap) null, 48, (C5263g) null));
                        aVar2.b(null);
                        return expectedFailure;
                    }
                    iBasicAccountProviderStorage = basicAccountProvider2.storage;
                    identifier = mediaAccount4.getIdentifier();
                    c42131.L$0 = basicAccountProvider2;
                    c42131.L$1 = mediaAccount3;
                    c42131.L$2 = aVar2;
                    c42131.label = 3;
                    if (iBasicAccountProviderStorage.removeAccount(identifier, c42131) == aVar3) {
                        basicAccountProvider3 = basicAccountProvider2;
                        iBasicAccountProviderStorage2 = basicAccountProvider3.storage;
                        jM198getDsidsVKNKU = mediaAccount3.getIdentity().m198getDsidsVKNKU();
                        c42131.L$0 = basicAccountProvider3;
                        c42131.L$1 = mediaAccount3;
                        c42131.L$2 = aVar2;
                        c42131.label = 4;
                        if (iBasicAccountProviderStorage2.mo201removeAllCookieForAccount4PLdz1A(jM198getDsidsVKNKU, c42131) != aVar3) {
                            r10 = aVar2;
                            basicAccountProvider4 = basicAccountProvider3;
                            Unit unit3 = Unit.f62964a;
                            r10.b(null);
                            basicAccountProvider4.accountChangedSubject.notify(new AccountChangedSubject.AccountChangedEvent(mediaAccount3.getIdentifier(), new AccountChangedMetadata(AccountChangedMetadata.Type.Removed, mediaAccount3.getIdentity())));
                            return Expected.INSTANCE.success(unit3);
                        }
                    }
                    return aVar3;
                }
                a aVar4 = (a) c42131.L$2;
                mediaAccount2 = (MediaAccount) c42131.L$1;
                BasicAccountProvider basicAccountProvider6 = (BasicAccountProvider) c42131.L$0;
                r.b(obj);
                aVar = aVar4;
                basicAccountProvider5 = basicAccountProvider6;
                c42131.L$0 = basicAccountProvider5;
                c42131.L$1 = mediaAccount2;
                c42131.L$2 = aVar;
                c42131.label = 2;
                Object storedAccounts = basicAccountProvider5.getStoredAccounts(c42131);
                if (storedAccounts != aVar3) {
                    basicAccountProvider2 = basicAccountProvider5;
                    mediaAccount3 = mediaAccount2;
                    aVar2 = aVar;
                    obj = storedAccounts;
                    it = ((List) obj).iterator();
                    do {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!l.c((MediaAccount) next, mediaAccount3));
                    mediaAccount4 = (MediaAccount) next;
                    if (mediaAccount4 == null) {
                        Expected expectedFailure2 = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.notFound, AMSException.Category.Generic, "Attempting to delete a non-existent account. account = " + mediaAccount3, "", (Throwable) null, (AMSAnyMap) null, 48, (C5263g) null));
                        aVar2.b(null);
                        return expectedFailure2;
                    }
                    iBasicAccountProviderStorage = basicAccountProvider2.storage;
                    identifier = mediaAccount4.getIdentifier();
                    c42131.L$0 = basicAccountProvider2;
                    c42131.L$1 = mediaAccount3;
                    c42131.L$2 = aVar2;
                    c42131.label = 3;
                    if (iBasicAccountProviderStorage.removeAccount(identifier, c42131) == aVar3) {
                        basicAccountProvider3 = basicAccountProvider2;
                        iBasicAccountProviderStorage2 = basicAccountProvider3.storage;
                        jM198getDsidsVKNKU = mediaAccount3.getIdentity().m198getDsidsVKNKU();
                        c42131.L$0 = basicAccountProvider3;
                        c42131.L$1 = mediaAccount3;
                        c42131.L$2 = aVar2;
                        c42131.label = 4;
                        if (iBasicAccountProviderStorage2.mo201removeAllCookieForAccount4PLdz1A(jM198getDsidsVKNKU, c42131) != aVar3) {
                            r10 = aVar2;
                            basicAccountProvider4 = basicAccountProvider3;
                            Unit unit4 = Unit.f62964a;
                            r10.b(null);
                            basicAccountProvider4.accountChangedSubject.notify(new AccountChangedSubject.AccountChangedEvent(mediaAccount3.getIdentifier(), new AccountChangedMetadata(AccountChangedMetadata.Type.Removed, mediaAccount3.getIdentity())));
                            return Expected.INSTANCE.success(unit4);
                        }
                    }
                }
                return aVar3;
            } catch (Throwable th3) {
                th = th3;
                r10 = aVar;
                r10.b(null);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            r10 = r11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object saveAccount$suspendImpl(BasicAccountProvider basicAccountProvider, MediaAccount mediaAccount, IAccountProvider.AccountSaveOption accountSaveOption, Continuation<? super Expected<Unit>> continuation) throws Throwable {
        C42141 c42141;
        AccountChangedMetadata.Type type;
        if (continuation instanceof C42141) {
            c42141 = (C42141) continuation;
            int i10 = c42141.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c42141.label = i10 - Integer.MIN_VALUE;
            } else {
                c42141 = basicAccountProvider.new C42141(continuation);
            }
        } else {
            c42141 = basicAccountProvider.new C42141(continuation);
        }
        Object objUpdateAccountInternal = c42141.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c42141.label;
        if (i11 == 0) {
            r.b(objUpdateAccountInternal);
            if (mediaAccount.getIsLocal() && !mediaAccount.getActiveClients().isEmpty()) {
                return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.invalidAccountState, AMSException.Category.Accounts, "Account save failed, the account is a local account but it is an active state", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null));
            }
            c42141.L$0 = basicAccountProvider;
            c42141.L$1 = mediaAccount;
            c42141.label = 1;
            objUpdateAccountInternal = basicAccountProvider.updateAccountInternal(mediaAccount, accountSaveOption, c42141);
            if (objUpdateAccountInternal == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mediaAccount = (MediaAccount) c42141.L$1;
            basicAccountProvider = (BasicAccountProvider) c42141.L$0;
            r.b(objUpdateAccountInternal);
        }
        Expected expected = (Expected) objUpdateAccountInternal;
        if (!(expected instanceof Expected.Success)) {
            if (!(expected instanceof Expected.Failure)) {
                throw new n();
            }
            return Expected.INSTANCE.failure(((Expected.Failure) expected).getException());
        }
        int i12 = WhenMappings.$EnumSwitchMapping$0[((UpdateType) ((Expected.Success) expected).getValue()).ordinal()];
        if (i12 == 1) {
            type = AccountChangedMetadata.Type.Added;
        } else {
            if (i12 != 2) {
                if (i12 == 3) {
                    return Expected.INSTANCE.success(Unit.f62964a);
                }
                throw new n();
            }
            type = AccountChangedMetadata.Type.Modified;
        }
        basicAccountProvider.accountChangedSubject.notify(new AccountChangedSubject.AccountChangedEvent(mediaAccount.getIdentifier(), new AccountChangedMetadata(type, mediaAccount.getIdentity())));
        return Expected.INSTANCE.success(Unit.f62964a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:102:0x0246 A[EXC_TOP_SPLITTER, PHI: r1 r4 r6
      0x0246: PHI (r1v22 com.apple.mediaservices.amskit.accounts.BasicAccountProvider$UpdateType) = 
      (r1v19 com.apple.mediaservices.amskit.accounts.BasicAccountProvider$UpdateType)
      (r1v23 com.apple.mediaservices.amskit.accounts.BasicAccountProvider$UpdateType)
     binds: [B:86:0x0243, B:19:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x0246: PHI (r4v18 Zj.a) = (r4v13 Zj.a), (r4v21 Zj.a) binds: [B:86:0x0243, B:19:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x0246: PHI (r6v10 com.apple.mediaservices.amskit.accounts.MediaAccount) = 
      (r6v8 com.apple.mediaservices.amskit.accounts.MediaAccount)
      (r6v12 com.apple.mediaservices.amskit.accounts.MediaAccount)
     binds: [B:86:0x0243, B:19:0x004f] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x00df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d1 A[Catch: all -> 0x0063, TryCatch #1 {all -> 0x0063, blocks: (B:23:0x005e, B:84:0x0232, B:85:0x0236, B:28:0x006f, B:57:0x0108, B:31:0x0080, B:41:0x00c5, B:42:0x00cb, B:44:0x00d1, B:48:0x00e0, B:50:0x00e8, B:53:0x00f4, B:59:0x010d, B:60:0x0112, B:61:0x0113, B:64:0x012f, B:66:0x013d, B:67:0x018f, B:69:0x01a3, B:72:0x01e0, B:74:0x01e6, B:76:0x01fc, B:79:0x0213, B:80:0x0217), top: B:104:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00e8 A[Catch: all -> 0x0063, TryCatch #1 {all -> 0x0063, blocks: (B:23:0x005e, B:84:0x0232, B:85:0x0236, B:28:0x006f, B:57:0x0108, B:31:0x0080, B:41:0x00c5, B:42:0x00cb, B:44:0x00d1, B:48:0x00e0, B:50:0x00e8, B:53:0x00f4, B:59:0x010d, B:60:0x0112, B:61:0x0113, B:64:0x012f, B:66:0x013d, B:67:0x018f, B:69:0x01a3, B:72:0x01e0, B:74:0x01e6, B:76:0x01fc, B:79:0x0213, B:80:0x0217), top: B:104:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00f4 A[Catch: all -> 0x0063, TryCatch #1 {all -> 0x0063, blocks: (B:23:0x005e, B:84:0x0232, B:85:0x0236, B:28:0x006f, B:57:0x0108, B:31:0x0080, B:41:0x00c5, B:42:0x00cb, B:44:0x00d1, B:48:0x00e0, B:50:0x00e8, B:53:0x00f4, B:59:0x010d, B:60:0x0112, B:61:0x0113, B:64:0x012f, B:66:0x013d, B:67:0x018f, B:69:0x01a3, B:72:0x01e0, B:74:0x01e6, B:76:0x01fc, B:79:0x0213, B:80:0x0217), top: B:104:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0105  */
    /* JADX WARN: Code duplicated, block: B:56:0x0107  */
    /* JADX WARN: Code duplicated, block: B:59:0x010d A[Catch: all -> 0x0063, TryCatch #1 {all -> 0x0063, blocks: (B:23:0x005e, B:84:0x0232, B:85:0x0236, B:28:0x006f, B:57:0x0108, B:31:0x0080, B:41:0x00c5, B:42:0x00cb, B:44:0x00d1, B:48:0x00e0, B:50:0x00e8, B:53:0x00f4, B:59:0x010d, B:60:0x0112, B:61:0x0113, B:64:0x012f, B:66:0x013d, B:67:0x018f, B:69:0x01a3, B:72:0x01e0, B:74:0x01e6, B:76:0x01fc, B:79:0x0213, B:80:0x0217), top: B:104:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0113 A[Catch: all -> 0x0063, TRY_LEAVE, TryCatch #1 {all -> 0x0063, blocks: (B:23:0x005e, B:84:0x0232, B:85:0x0236, B:28:0x006f, B:57:0x0108, B:31:0x0080, B:41:0x00c5, B:42:0x00cb, B:44:0x00d1, B:48:0x00e0, B:50:0x00e8, B:53:0x00f4, B:59:0x010d, B:60:0x0112, B:61:0x0113, B:64:0x012f, B:66:0x013d, B:67:0x018f, B:69:0x01a3, B:72:0x01e0, B:74:0x01e6, B:76:0x01fc, B:79:0x0213, B:80:0x0217), top: B:104:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x012f A[Catch: all -> 0x0063, TRY_ENTER, TryCatch #1 {all -> 0x0063, blocks: (B:23:0x005e, B:84:0x0232, B:85:0x0236, B:28:0x006f, B:57:0x0108, B:31:0x0080, B:41:0x00c5, B:42:0x00cb, B:44:0x00d1, B:48:0x00e0, B:50:0x00e8, B:53:0x00f4, B:59:0x010d, B:60:0x0112, B:61:0x0113, B:64:0x012f, B:66:0x013d, B:67:0x018f, B:69:0x01a3, B:72:0x01e0, B:74:0x01e6, B:76:0x01fc, B:79:0x0213, B:80:0x0217), top: B:104:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x013d A[Catch: all -> 0x0063, TryCatch #1 {all -> 0x0063, blocks: (B:23:0x005e, B:84:0x0232, B:85:0x0236, B:28:0x006f, B:57:0x0108, B:31:0x0080, B:41:0x00c5, B:42:0x00cb, B:44:0x00d1, B:48:0x00e0, B:50:0x00e8, B:53:0x00f4, B:59:0x010d, B:60:0x0112, B:61:0x0113, B:64:0x012f, B:66:0x013d, B:67:0x018f, B:69:0x01a3, B:72:0x01e0, B:74:0x01e6, B:76:0x01fc, B:79:0x0213, B:80:0x0217), top: B:104:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x018f A[Catch: all -> 0x0063, TryCatch #1 {all -> 0x0063, blocks: (B:23:0x005e, B:84:0x0232, B:85:0x0236, B:28:0x006f, B:57:0x0108, B:31:0x0080, B:41:0x00c5, B:42:0x00cb, B:44:0x00d1, B:48:0x00e0, B:50:0x00e8, B:53:0x00f4, B:59:0x010d, B:60:0x0112, B:61:0x0113, B:64:0x012f, B:66:0x013d, B:67:0x018f, B:69:0x01a3, B:72:0x01e0, B:74:0x01e6, B:76:0x01fc, B:79:0x0213, B:80:0x0217), top: B:104:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01a3 A[Catch: all -> 0x0063, TRY_LEAVE, TryCatch #1 {all -> 0x0063, blocks: (B:23:0x005e, B:84:0x0232, B:85:0x0236, B:28:0x006f, B:57:0x0108, B:31:0x0080, B:41:0x00c5, B:42:0x00cb, B:44:0x00d1, B:48:0x00e0, B:50:0x00e8, B:53:0x00f4, B:59:0x010d, B:60:0x0112, B:61:0x0113, B:64:0x012f, B:66:0x013d, B:67:0x018f, B:69:0x01a3, B:72:0x01e0, B:74:0x01e6, B:76:0x01fc, B:79:0x0213, B:80:0x0217), top: B:104:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x01e0 A[Catch: all -> 0x0063, TRY_ENTER, TryCatch #1 {all -> 0x0063, blocks: (B:23:0x005e, B:84:0x0232, B:85:0x0236, B:28:0x006f, B:57:0x0108, B:31:0x0080, B:41:0x00c5, B:42:0x00cb, B:44:0x00d1, B:48:0x00e0, B:50:0x00e8, B:53:0x00f4, B:59:0x010d, B:60:0x0112, B:61:0x0113, B:64:0x012f, B:66:0x013d, B:67:0x018f, B:69:0x01a3, B:72:0x01e0, B:74:0x01e6, B:76:0x01fc, B:79:0x0213, B:80:0x0217), top: B:104:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x01e6 A[Catch: all -> 0x0063, TryCatch #1 {all -> 0x0063, blocks: (B:23:0x005e, B:84:0x0232, B:85:0x0236, B:28:0x006f, B:57:0x0108, B:31:0x0080, B:41:0x00c5, B:42:0x00cb, B:44:0x00d1, B:48:0x00e0, B:50:0x00e8, B:53:0x00f4, B:59:0x010d, B:60:0x0112, B:61:0x0113, B:64:0x012f, B:66:0x013d, B:67:0x018f, B:69:0x01a3, B:72:0x01e0, B:74:0x01e6, B:76:0x01fc, B:79:0x0213, B:80:0x0217), top: B:104:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:82:0x0230  */
    /* JADX WARN: Code duplicated, block: B:83:0x0231  */
    /* JADX WARN: Code duplicated, block: B:91:0x0256  */
    /* JADX WARN: Instruction removed from duplicated block: B:66:0x013d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:69:0x01a3, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v0, types: [com.apple.mediaservices.amskit.accounts.BasicAccountProvider] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20, types: [Zj.a] */
    /* JADX WARN: Type inference failed for: r2v22, types: [Zj.a] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [Zj.a] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    public final Object updateAccountInternal(MediaAccount mediaAccount, IAccountProvider.AccountSaveOption accountSaveOption, Continuation<? super Expected<UpdateType>> continuation) throws Throwable {
        C42151 c42151;
        ?? r10;
        a aVar;
        MediaAccount mediaAccount2;
        IAccountProvider.AccountSaveOption accountSaveOption2;
        a aVar2;
        Object storedAccounts;
        a aVar3;
        MediaAccount mediaAccount3;
        Iterator it;
        Object next;
        MediaAccount mediaAccount4;
        AMSAnyMap aMSAnyMapTakeModifiedProperties;
        IBasicAccountProviderStorage iBasicAccountProviderStorage;
        String identifier;
        AccountIdentity identity;
        MediaAccount mediaAccount5;
        UpdateType updateType;
        MediaAccount mediaAccount6;
        Expected expectedFailure;
        int i10;
        IBasicAccountProviderStorage iBasicAccountProviderStorage2;
        UpdateType updateType2;
        if (continuation instanceof C42151) {
            c42151 = (C42151) continuation;
            int i11 = c42151.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c42151.label = i11 - Integer.MIN_VALUE;
            } else {
                c42151 = new C42151(continuation);
            }
        } else {
            c42151 = new C42151(continuation);
        }
        Object obj = c42151.result;
        p129fi.a aVar4 = p129fi.a.COROUTINE_SUSPENDED;
        ?? r11 = c42151.label;
        try {
            switch (r11) {
                case 0:
                    r.b(obj);
                    aVar = this.mutex;
                    mediaAccount2 = mediaAccount;
                    c42151.L$0 = mediaAccount2;
                    accountSaveOption2 = accountSaveOption;
                    c42151.L$1 = accountSaveOption2;
                    c42151.L$2 = aVar;
                    c42151.label = 1;
                    if (aVar.a(c42151) != aVar4) {
                        try {
                            c42151.L$0 = mediaAccount2;
                            c42151.L$1 = accountSaveOption2;
                            c42151.L$2 = aVar;
                            c42151.label = 2;
                            storedAccounts = getStoredAccounts(c42151);
                            if (storedAccounts != aVar4) {
                                MediaAccount mediaAccount7 = mediaAccount2;
                                aVar3 = aVar;
                                obj = storedAccounts;
                                mediaAccount3 = mediaAccount7;
                                it = ((List) obj).iterator();
                                do {
                                    if (it.hasNext()) {
                                        next = it.next();
                                    } else {
                                        next = null;
                                    }
                                    mediaAccount4 = (MediaAccount) next;
                                    aMSAnyMapTakeModifiedProperties = mediaAccount3.takeModifiedProperties();
                                    if (mediaAccount4 == null) {
                                        if (!l.c(mediaAccount3.getIdentifier(), mediaAccount4.getIdentifier())) {
                                            expectedFailure = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.mismatchAccountIdentifier, AMSException.Category.Accounts, "Account save failed, the account identifier appears to have changed. expected " + mediaAccount4.getIdentifier() + " for identity " + mediaAccount4.getIdentity() + " but found " + mediaAccount3.getIdentifier() + " with identity " + mediaAccount3.getIdentity(), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null));
                                        } else if (mediaAccount3.getIdentity().m198getDsidsVKNKU() != mediaAccount4.getIdentity().m198getDsidsVKNKU()) {
                                            expectedFailure = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.mismatchAccountDSID, AMSException.Category.Accounts, "Account save failed, the account DSID appears to have changed. expected " + mediaAccount4.getIdentity() + " but found identity " + mediaAccount4.getIdentity(), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null));
                                        } else if (!aMSAnyMapTakeModifiedProperties.isEmpty() && l.c(mediaAccount3.getIdentity().getUsername(), mediaAccount4.getIdentity().getUsername()) && l.c(mediaAccount3.getIdentity().getAltDSID(), mediaAccount4.getIdentity().getAltDSID())) {
                                            updateType = UpdateType.NoChanges;
                                            mediaAccount6 = mediaAccount3;
                                            c42151.L$0 = mediaAccount6;
                                            c42151.L$1 = aVar3;
                                            c42151.L$2 = updateType;
                                            c42151.label = 5;
                                            if (updateLocalAccountStorefront(mediaAccount6, c42151) != aVar4) {
                                                c42151.L$0 = aVar3;
                                                c42151.L$1 = updateType;
                                                c42151.L$2 = null;
                                                c42151.label = 6;
                                                if (updateOtherAccountsActiveState(mediaAccount6, c42151) != aVar4) {
                                                    updateType2 = updateType;
                                                    r10 = aVar3;
                                                    Expected expectedSuccess = Expected.INSTANCE.success(updateType2);
                                                    r10.b(null);
                                                    return expectedSuccess;
                                                }
                                            }
                                        } else {
                                            iBasicAccountProviderStorage = this.storage;
                                            identifier = mediaAccount3.getIdentifier();
                                            identity = mediaAccount3.getIdentity();
                                            c42151.L$0 = mediaAccount3;
                                            c42151.L$1 = aVar3;
                                            c42151.L$2 = null;
                                            c42151.label = 4;
                                            if (iBasicAccountProviderStorage.updateAccount(identifier, identity, aMSAnyMapTakeModifiedProperties, c42151) == aVar4) {
                                                mediaAccount5 = mediaAccount3;
                                                updateType = UpdateType.ExistingAccountUpdated;
                                                mediaAccount6 = mediaAccount5;
                                                c42151.L$0 = mediaAccount6;
                                                c42151.L$1 = aVar3;
                                                c42151.L$2 = updateType;
                                                c42151.label = 5;
                                                if (updateLocalAccountStorefront(mediaAccount6, c42151) != aVar4) {
                                                    c42151.L$0 = aVar3;
                                                    c42151.L$1 = updateType;
                                                    c42151.L$2 = null;
                                                    c42151.label = 6;
                                                    if (updateOtherAccountsActiveState(mediaAccount6, c42151) != aVar4) {
                                                        updateType2 = updateType;
                                                        r10 = aVar3;
                                                        Expected expectedSuccess2 = Expected.INSTANCE.success(updateType2);
                                                        r10.b(null);
                                                        return expectedSuccess2;
                                                    }
                                                }
                                            }
                                        }
                                        aVar3.b(null);
                                        return expectedFailure;
                                    }
                                    i10 = WhenMappings.$EnumSwitchMapping$1[accountSaveOption2.ordinal()];
                                    if (i10 != 1) {
                                        Expected expectedFailure2 = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.mismatchAccount, AMSException.Category.Accounts, "Failed to update account because the account doesn't exist", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null));
                                        aVar3.b(null);
                                        return expectedFailure2;
                                    }
                                    if (i10 == 2) {
                                        throw new n();
                                    }
                                    iBasicAccountProviderStorage2 = this.storage;
                                    c42151.L$0 = mediaAccount3;
                                    c42151.L$1 = aVar3;
                                    c42151.L$2 = null;
                                    c42151.label = 3;
                                    if (iBasicAccountProviderStorage2.saveNewAccount(mediaAccount3, c42151) == aVar4) {
                                        mediaAccount5 = mediaAccount3;
                                        updateType = UpdateType.NewAccountSaved;
                                        mediaAccount6 = mediaAccount5;
                                        c42151.L$0 = mediaAccount6;
                                        c42151.L$1 = aVar3;
                                        c42151.L$2 = updateType;
                                        c42151.label = 5;
                                        if (updateLocalAccountStorefront(mediaAccount6, c42151) != aVar4) {
                                            try {
                                                c42151.L$0 = aVar3;
                                                c42151.L$1 = updateType;
                                                c42151.L$2 = null;
                                                c42151.label = 6;
                                                if (updateOtherAccountsActiveState(mediaAccount6, c42151) != aVar4) {
                                                    updateType2 = updateType;
                                                    r10 = aVar3;
                                                    Expected expectedSuccess3 = Expected.INSTANCE.success(updateType2);
                                                    r10.b(null);
                                                    return expectedSuccess3;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                aVar2 = aVar3;
                                                r10 = aVar2;
                                                r10.b(null);
                                                throw th;
                                            }
                                        }
                                    }
                                } while (!l.c((MediaAccount) next, mediaAccount3));
                                mediaAccount4 = (MediaAccount) next;
                                aMSAnyMapTakeModifiedProperties = mediaAccount3.takeModifiedProperties();
                                if (mediaAccount4 == null) {
                                    if (!l.c(mediaAccount3.getIdentifier(), mediaAccount4.getIdentifier())) {
                                        expectedFailure = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.mismatchAccountIdentifier, AMSException.Category.Accounts, "Account save failed, the account identifier appears to have changed. expected " + mediaAccount4.getIdentifier() + " for identity " + mediaAccount4.getIdentity() + " but found " + mediaAccount3.getIdentifier() + " with identity " + mediaAccount3.getIdentity(), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null));
                                    } else if (mediaAccount3.getIdentity().m198getDsidsVKNKU() != mediaAccount4.getIdentity().m198getDsidsVKNKU()) {
                                        expectedFailure = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.mismatchAccountDSID, AMSException.Category.Accounts, "Account save failed, the account DSID appears to have changed. expected " + mediaAccount4.getIdentity() + " but found identity " + mediaAccount4.getIdentity(), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null));
                                    } else {
                                        if (!aMSAnyMapTakeModifiedProperties.isEmpty()) {
                                        }
                                        iBasicAccountProviderStorage = this.storage;
                                        identifier = mediaAccount3.getIdentifier();
                                        identity = mediaAccount3.getIdentity();
                                        c42151.L$0 = mediaAccount3;
                                        c42151.L$1 = aVar3;
                                        c42151.L$2 = null;
                                        c42151.label = 4;
                                        if (iBasicAccountProviderStorage.updateAccount(identifier, identity, aMSAnyMapTakeModifiedProperties, c42151) == aVar4) {
                                            mediaAccount5 = mediaAccount3;
                                            updateType = UpdateType.ExistingAccountUpdated;
                                            mediaAccount6 = mediaAccount5;
                                            c42151.L$0 = mediaAccount6;
                                            c42151.L$1 = aVar3;
                                            c42151.L$2 = updateType;
                                            c42151.label = 5;
                                            if (updateLocalAccountStorefront(mediaAccount6, c42151) != aVar4) {
                                                c42151.L$0 = aVar3;
                                                c42151.L$1 = updateType;
                                                c42151.L$2 = null;
                                                c42151.label = 6;
                                                if (updateOtherAccountsActiveState(mediaAccount6, c42151) != aVar4) {
                                                    updateType2 = updateType;
                                                    r10 = aVar3;
                                                    Expected expectedSuccess4 = Expected.INSTANCE.success(updateType2);
                                                    r10.b(null);
                                                    return expectedSuccess4;
                                                }
                                            }
                                        }
                                    }
                                    aVar3.b(null);
                                    return expectedFailure;
                                }
                                i10 = WhenMappings.$EnumSwitchMapping$1[accountSaveOption2.ordinal()];
                                if (i10 != 1) {
                                    Expected expectedFailure3 = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.mismatchAccount, AMSException.Category.Accounts, "Failed to update account because the account doesn't exist", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null));
                                    aVar3.b(null);
                                    return expectedFailure3;
                                }
                                if (i10 == 2) {
                                    throw new n();
                                }
                                iBasicAccountProviderStorage2 = this.storage;
                                c42151.L$0 = mediaAccount3;
                                c42151.L$1 = aVar3;
                                c42151.L$2 = null;
                                c42151.label = 3;
                                if (iBasicAccountProviderStorage2.saveNewAccount(mediaAccount3, c42151) == aVar4) {
                                    mediaAccount5 = mediaAccount3;
                                    updateType = UpdateType.NewAccountSaved;
                                    mediaAccount6 = mediaAccount5;
                                    c42151.L$0 = mediaAccount6;
                                    c42151.L$1 = aVar3;
                                    c42151.L$2 = updateType;
                                    c42151.label = 5;
                                    if (updateLocalAccountStorefront(mediaAccount6, c42151) != aVar4) {
                                        c42151.L$0 = aVar3;
                                        c42151.L$1 = updateType;
                                        c42151.L$2 = null;
                                        c42151.label = 6;
                                        if (updateOtherAccountsActiveState(mediaAccount6, c42151) != aVar4) {
                                            updateType2 = updateType;
                                            r10 = aVar3;
                                            Expected expectedSuccess5 = Expected.INSTANCE.success(updateType2);
                                            r10.b(null);
                                            return expectedSuccess5;
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            aVar2 = aVar;
                            r10 = aVar2;
                            r10.b(null);
                            throw th;
                        }
                    }
                    return aVar4;
                case 1:
                    a aVar5 = (a) c42151.L$2;
                    accountSaveOption2 = (IAccountProvider.AccountSaveOption) c42151.L$1;
                    MediaAccount mediaAccount8 = (MediaAccount) c42151.L$0;
                    r.b(obj);
                    aVar = aVar5;
                    mediaAccount2 = mediaAccount8;
                    c42151.L$0 = mediaAccount2;
                    c42151.L$1 = accountSaveOption2;
                    c42151.L$2 = aVar;
                    c42151.label = 2;
                    storedAccounts = getStoredAccounts(c42151);
                    if (storedAccounts != aVar4) {
                        MediaAccount mediaAccount9 = mediaAccount2;
                        aVar3 = aVar;
                        obj = storedAccounts;
                        mediaAccount3 = mediaAccount9;
                        it = ((List) obj).iterator();
                        do {
                            if (it.hasNext()) {
                                next = it.next();
                            } else {
                                next = null;
                            }
                            mediaAccount4 = (MediaAccount) next;
                            aMSAnyMapTakeModifiedProperties = mediaAccount3.takeModifiedProperties();
                            if (mediaAccount4 == null) {
                                if (!l.c(mediaAccount3.getIdentifier(), mediaAccount4.getIdentifier())) {
                                    if (mediaAccount3.getIdentity().m198getDsidsVKNKU() != mediaAccount4.getIdentity().m198getDsidsVKNKU()) {
                                        expectedFailure = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.mismatchAccountDSID, AMSException.Category.Accounts, "Account save failed, the account DSID appears to have changed. expected " + mediaAccount4.getIdentity() + " but found identity " + mediaAccount4.getIdentity(), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null));
                                    } else {
                                        if (!aMSAnyMapTakeModifiedProperties.isEmpty()) {
                                        }
                                        iBasicAccountProviderStorage = this.storage;
                                        identifier = mediaAccount3.getIdentifier();
                                        identity = mediaAccount3.getIdentity();
                                        c42151.L$0 = mediaAccount3;
                                        c42151.L$1 = aVar3;
                                        c42151.L$2 = null;
                                        c42151.label = 4;
                                        if (iBasicAccountProviderStorage.updateAccount(identifier, identity, aMSAnyMapTakeModifiedProperties, c42151) == aVar4) {
                                            mediaAccount5 = mediaAccount3;
                                            updateType = UpdateType.ExistingAccountUpdated;
                                            mediaAccount6 = mediaAccount5;
                                            c42151.L$0 = mediaAccount6;
                                            c42151.L$1 = aVar3;
                                            c42151.L$2 = updateType;
                                            c42151.label = 5;
                                            if (updateLocalAccountStorefront(mediaAccount6, c42151) != aVar4) {
                                                c42151.L$0 = aVar3;
                                                c42151.L$1 = updateType;
                                                c42151.L$2 = null;
                                                c42151.label = 6;
                                                if (updateOtherAccountsActiveState(mediaAccount6, c42151) != aVar4) {
                                                    updateType2 = updateType;
                                                    r10 = aVar3;
                                                    Expected expectedSuccess6 = Expected.INSTANCE.success(updateType2);
                                                    r10.b(null);
                                                    return expectedSuccess6;
                                                }
                                            }
                                        }
                                    }
                                    break;
                                } else {
                                    expectedFailure = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.mismatchAccountIdentifier, AMSException.Category.Accounts, "Account save failed, the account identifier appears to have changed. expected " + mediaAccount4.getIdentifier() + " for identity " + mediaAccount4.getIdentity() + " but found " + mediaAccount3.getIdentifier() + " with identity " + mediaAccount3.getIdentity(), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null));
                                }
                                aVar3.b(null);
                                return expectedFailure;
                            }
                            i10 = WhenMappings.$EnumSwitchMapping$1[accountSaveOption2.ordinal()];
                            if (i10 != 1) {
                                Expected expectedFailure4 = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.mismatchAccount, AMSException.Category.Accounts, "Failed to update account because the account doesn't exist", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null));
                                aVar3.b(null);
                                return expectedFailure4;
                            }
                            if (i10 == 2) {
                                throw new n();
                            }
                            iBasicAccountProviderStorage2 = this.storage;
                            c42151.L$0 = mediaAccount3;
                            c42151.L$1 = aVar3;
                            c42151.L$2 = null;
                            c42151.label = 3;
                            if (iBasicAccountProviderStorage2.saveNewAccount(mediaAccount3, c42151) == aVar4) {
                                mediaAccount5 = mediaAccount3;
                                updateType = UpdateType.NewAccountSaved;
                                mediaAccount6 = mediaAccount5;
                                c42151.L$0 = mediaAccount6;
                                c42151.L$1 = aVar3;
                                c42151.L$2 = updateType;
                                c42151.label = 5;
                                if (updateLocalAccountStorefront(mediaAccount6, c42151) != aVar4) {
                                    c42151.L$0 = aVar3;
                                    c42151.L$1 = updateType;
                                    c42151.L$2 = null;
                                    c42151.label = 6;
                                    if (updateOtherAccountsActiveState(mediaAccount6, c42151) != aVar4) {
                                        updateType2 = updateType;
                                        r10 = aVar3;
                                        Expected expectedSuccess7 = Expected.INSTANCE.success(updateType2);
                                        r10.b(null);
                                        return expectedSuccess7;
                                    }
                                }
                            }
                        } while (!l.c((MediaAccount) next, mediaAccount3));
                        mediaAccount4 = (MediaAccount) next;
                        aMSAnyMapTakeModifiedProperties = mediaAccount3.takeModifiedProperties();
                        if (mediaAccount4 == null) {
                            if (!l.c(mediaAccount3.getIdentifier(), mediaAccount4.getIdentifier())) {
                                if (mediaAccount3.getIdentity().m198getDsidsVKNKU() != mediaAccount4.getIdentity().m198getDsidsVKNKU()) {
                                    expectedFailure = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.mismatchAccountDSID, AMSException.Category.Accounts, "Account save failed, the account DSID appears to have changed. expected " + mediaAccount4.getIdentity() + " but found identity " + mediaAccount4.getIdentity(), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null));
                                } else {
                                    if (!aMSAnyMapTakeModifiedProperties.isEmpty()) {
                                    }
                                    iBasicAccountProviderStorage = this.storage;
                                    identifier = mediaAccount3.getIdentifier();
                                    identity = mediaAccount3.getIdentity();
                                    c42151.L$0 = mediaAccount3;
                                    c42151.L$1 = aVar3;
                                    c42151.L$2 = null;
                                    c42151.label = 4;
                                    if (iBasicAccountProviderStorage.updateAccount(identifier, identity, aMSAnyMapTakeModifiedProperties, c42151) == aVar4) {
                                        mediaAccount5 = mediaAccount3;
                                        updateType = UpdateType.ExistingAccountUpdated;
                                        mediaAccount6 = mediaAccount5;
                                        c42151.L$0 = mediaAccount6;
                                        c42151.L$1 = aVar3;
                                        c42151.L$2 = updateType;
                                        c42151.label = 5;
                                        if (updateLocalAccountStorefront(mediaAccount6, c42151) != aVar4) {
                                            c42151.L$0 = aVar3;
                                            c42151.L$1 = updateType;
                                            c42151.L$2 = null;
                                            c42151.label = 6;
                                            if (updateOtherAccountsActiveState(mediaAccount6, c42151) != aVar4) {
                                                updateType2 = updateType;
                                                r10 = aVar3;
                                                Expected expectedSuccess8 = Expected.INSTANCE.success(updateType2);
                                                r10.b(null);
                                                return expectedSuccess8;
                                            }
                                        }
                                    }
                                }
                                break;
                            } else {
                                expectedFailure = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.mismatchAccountIdentifier, AMSException.Category.Accounts, "Account save failed, the account identifier appears to have changed. expected " + mediaAccount4.getIdentifier() + " for identity " + mediaAccount4.getIdentity() + " but found " + mediaAccount3.getIdentifier() + " with identity " + mediaAccount3.getIdentity(), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null));
                            }
                            aVar3.b(null);
                            return expectedFailure;
                        }
                        i10 = WhenMappings.$EnumSwitchMapping$1[accountSaveOption2.ordinal()];
                        if (i10 != 1) {
                            Expected expectedFailure5 = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.mismatchAccount, AMSException.Category.Accounts, "Failed to update account because the account doesn't exist", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null));
                            aVar3.b(null);
                            return expectedFailure5;
                        }
                        if (i10 == 2) {
                            throw new n();
                        }
                        iBasicAccountProviderStorage2 = this.storage;
                        c42151.L$0 = mediaAccount3;
                        c42151.L$1 = aVar3;
                        c42151.L$2 = null;
                        c42151.label = 3;
                        if (iBasicAccountProviderStorage2.saveNewAccount(mediaAccount3, c42151) == aVar4) {
                            mediaAccount5 = mediaAccount3;
                            updateType = UpdateType.NewAccountSaved;
                            mediaAccount6 = mediaAccount5;
                            c42151.L$0 = mediaAccount6;
                            c42151.L$1 = aVar3;
                            c42151.L$2 = updateType;
                            c42151.label = 5;
                            if (updateLocalAccountStorefront(mediaAccount6, c42151) != aVar4) {
                                c42151.L$0 = aVar3;
                                c42151.L$1 = updateType;
                                c42151.L$2 = null;
                                c42151.label = 6;
                                if (updateOtherAccountsActiveState(mediaAccount6, c42151) != aVar4) {
                                    updateType2 = updateType;
                                    r10 = aVar3;
                                    Expected expectedSuccess9 = Expected.INSTANCE.success(updateType2);
                                    r10.b(null);
                                    return expectedSuccess9;
                                }
                            }
                        }
                    }
                    return aVar4;
                case 2:
                    aVar3 = (a) c42151.L$2;
                    accountSaveOption2 = (IAccountProvider.AccountSaveOption) c42151.L$1;
                    mediaAccount3 = (MediaAccount) c42151.L$0;
                    r.b(obj);
                    it = ((List) obj).iterator();
                    do {
                        if (it.hasNext()) {
                            next = it.next();
                        } else {
                            next = null;
                        }
                        mediaAccount4 = (MediaAccount) next;
                        aMSAnyMapTakeModifiedProperties = mediaAccount3.takeModifiedProperties();
                        if (mediaAccount4 == null) {
                            if (!l.c(mediaAccount3.getIdentifier(), mediaAccount4.getIdentifier())) {
                                if (mediaAccount3.getIdentity().m198getDsidsVKNKU() != mediaAccount4.getIdentity().m198getDsidsVKNKU()) {
                                    expectedFailure = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.mismatchAccountDSID, AMSException.Category.Accounts, "Account save failed, the account DSID appears to have changed. expected " + mediaAccount4.getIdentity() + " but found identity " + mediaAccount4.getIdentity(), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null));
                                } else {
                                    if (!aMSAnyMapTakeModifiedProperties.isEmpty()) {
                                    }
                                    iBasicAccountProviderStorage = this.storage;
                                    identifier = mediaAccount3.getIdentifier();
                                    identity = mediaAccount3.getIdentity();
                                    c42151.L$0 = mediaAccount3;
                                    c42151.L$1 = aVar3;
                                    c42151.L$2 = null;
                                    c42151.label = 4;
                                    if (iBasicAccountProviderStorage.updateAccount(identifier, identity, aMSAnyMapTakeModifiedProperties, c42151) == aVar4) {
                                        mediaAccount5 = mediaAccount3;
                                        updateType = UpdateType.ExistingAccountUpdated;
                                        mediaAccount6 = mediaAccount5;
                                        c42151.L$0 = mediaAccount6;
                                        c42151.L$1 = aVar3;
                                        c42151.L$2 = updateType;
                                        c42151.label = 5;
                                        if (updateLocalAccountStorefront(mediaAccount6, c42151) != aVar4) {
                                            c42151.L$0 = aVar3;
                                            c42151.L$1 = updateType;
                                            c42151.L$2 = null;
                                            c42151.label = 6;
                                            if (updateOtherAccountsActiveState(mediaAccount6, c42151) != aVar4) {
                                                updateType2 = updateType;
                                                r10 = aVar3;
                                                Expected expectedSuccess10 = Expected.INSTANCE.success(updateType2);
                                                r10.b(null);
                                                return expectedSuccess10;
                                            }
                                        }
                                    }
                                }
                                break;
                            } else {
                                expectedFailure = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.mismatchAccountIdentifier, AMSException.Category.Accounts, "Account save failed, the account identifier appears to have changed. expected " + mediaAccount4.getIdentifier() + " for identity " + mediaAccount4.getIdentity() + " but found " + mediaAccount3.getIdentifier() + " with identity " + mediaAccount3.getIdentity(), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null));
                            }
                            aVar3.b(null);
                            return expectedFailure;
                        }
                        i10 = WhenMappings.$EnumSwitchMapping$1[accountSaveOption2.ordinal()];
                        if (i10 != 1) {
                            Expected expectedFailure6 = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.mismatchAccount, AMSException.Category.Accounts, "Failed to update account because the account doesn't exist", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null));
                            aVar3.b(null);
                            return expectedFailure6;
                        }
                        if (i10 == 2) {
                            throw new n();
                        }
                        iBasicAccountProviderStorage2 = this.storage;
                        c42151.L$0 = mediaAccount3;
                        c42151.L$1 = aVar3;
                        c42151.L$2 = null;
                        c42151.label = 3;
                        if (iBasicAccountProviderStorage2.saveNewAccount(mediaAccount3, c42151) == aVar4) {
                            mediaAccount5 = mediaAccount3;
                            updateType = UpdateType.NewAccountSaved;
                            mediaAccount6 = mediaAccount5;
                            c42151.L$0 = mediaAccount6;
                            c42151.L$1 = aVar3;
                            c42151.L$2 = updateType;
                            c42151.label = 5;
                            if (updateLocalAccountStorefront(mediaAccount6, c42151) != aVar4) {
                                c42151.L$0 = aVar3;
                                c42151.L$1 = updateType;
                                c42151.L$2 = null;
                                c42151.label = 6;
                                if (updateOtherAccountsActiveState(mediaAccount6, c42151) != aVar4) {
                                    updateType2 = updateType;
                                    r10 = aVar3;
                                    Expected expectedSuccess11 = Expected.INSTANCE.success(updateType2);
                                    r10.b(null);
                                    return expectedSuccess11;
                                }
                            }
                        }
                        return aVar4;
                    } while (!l.c((MediaAccount) next, mediaAccount3));
                    mediaAccount4 = (MediaAccount) next;
                    aMSAnyMapTakeModifiedProperties = mediaAccount3.takeModifiedProperties();
                    if (mediaAccount4 == null) {
                        if (!l.c(mediaAccount3.getIdentifier(), mediaAccount4.getIdentifier())) {
                            if (mediaAccount3.getIdentity().m198getDsidsVKNKU() != mediaAccount4.getIdentity().m198getDsidsVKNKU()) {
                                expectedFailure = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.mismatchAccountDSID, AMSException.Category.Accounts, "Account save failed, the account DSID appears to have changed. expected " + mediaAccount4.getIdentity() + " but found identity " + mediaAccount4.getIdentity(), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null));
                            } else {
                                if (!aMSAnyMapTakeModifiedProperties.isEmpty()) {
                                }
                                iBasicAccountProviderStorage = this.storage;
                                identifier = mediaAccount3.getIdentifier();
                                identity = mediaAccount3.getIdentity();
                                c42151.L$0 = mediaAccount3;
                                c42151.L$1 = aVar3;
                                c42151.L$2 = null;
                                c42151.label = 4;
                                if (iBasicAccountProviderStorage.updateAccount(identifier, identity, aMSAnyMapTakeModifiedProperties, c42151) == aVar4) {
                                    mediaAccount5 = mediaAccount3;
                                    updateType = UpdateType.ExistingAccountUpdated;
                                    mediaAccount6 = mediaAccount5;
                                    c42151.L$0 = mediaAccount6;
                                    c42151.L$1 = aVar3;
                                    c42151.L$2 = updateType;
                                    c42151.label = 5;
                                    if (updateLocalAccountStorefront(mediaAccount6, c42151) != aVar4) {
                                        c42151.L$0 = aVar3;
                                        c42151.L$1 = updateType;
                                        c42151.L$2 = null;
                                        c42151.label = 6;
                                        if (updateOtherAccountsActiveState(mediaAccount6, c42151) != aVar4) {
                                            updateType2 = updateType;
                                            r10 = aVar3;
                                            Expected expectedSuccess12 = Expected.INSTANCE.success(updateType2);
                                            r10.b(null);
                                            return expectedSuccess12;
                                        }
                                    }
                                }
                            }
                            break;
                        } else {
                            expectedFailure = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.mismatchAccountIdentifier, AMSException.Category.Accounts, "Account save failed, the account identifier appears to have changed. expected " + mediaAccount4.getIdentifier() + " for identity " + mediaAccount4.getIdentity() + " but found " + mediaAccount3.getIdentifier() + " with identity " + mediaAccount3.getIdentity(), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null));
                        }
                        aVar3.b(null);
                        return expectedFailure;
                    }
                    i10 = WhenMappings.$EnumSwitchMapping$1[accountSaveOption2.ordinal()];
                    if (i10 != 1) {
                        Expected expectedFailure7 = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.mismatchAccount, AMSException.Category.Accounts, "Failed to update account because the account doesn't exist", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null));
                        aVar3.b(null);
                        return expectedFailure7;
                    }
                    if (i10 == 2) {
                        throw new n();
                    }
                    iBasicAccountProviderStorage2 = this.storage;
                    c42151.L$0 = mediaAccount3;
                    c42151.L$1 = aVar3;
                    c42151.L$2 = null;
                    c42151.label = 3;
                    if (iBasicAccountProviderStorage2.saveNewAccount(mediaAccount3, c42151) == aVar4) {
                        mediaAccount5 = mediaAccount3;
                        updateType = UpdateType.NewAccountSaved;
                        mediaAccount6 = mediaAccount5;
                        c42151.L$0 = mediaAccount6;
                        c42151.L$1 = aVar3;
                        c42151.L$2 = updateType;
                        c42151.label = 5;
                        if (updateLocalAccountStorefront(mediaAccount6, c42151) != aVar4) {
                            c42151.L$0 = aVar3;
                            c42151.L$1 = updateType;
                            c42151.L$2 = null;
                            c42151.label = 6;
                            if (updateOtherAccountsActiveState(mediaAccount6, c42151) != aVar4) {
                                updateType2 = updateType;
                                r10 = aVar3;
                                Expected expectedSuccess13 = Expected.INSTANCE.success(updateType2);
                                r10.b(null);
                                return expectedSuccess13;
                            }
                        }
                    }
                    return aVar4;
                case 3:
                    aVar3 = (a) c42151.L$1;
                    mediaAccount5 = (MediaAccount) c42151.L$0;
                    r.b(obj);
                    updateType = UpdateType.NewAccountSaved;
                    mediaAccount6 = mediaAccount5;
                    c42151.L$0 = mediaAccount6;
                    c42151.L$1 = aVar3;
                    c42151.L$2 = updateType;
                    c42151.label = 5;
                    if (updateLocalAccountStorefront(mediaAccount6, c42151) != aVar4) {
                        c42151.L$0 = aVar3;
                        c42151.L$1 = updateType;
                        c42151.L$2 = null;
                        c42151.label = 6;
                        if (updateOtherAccountsActiveState(mediaAccount6, c42151) != aVar4) {
                            updateType2 = updateType;
                            r10 = aVar3;
                            Expected expectedSuccess14 = Expected.INSTANCE.success(updateType2);
                            r10.b(null);
                            return expectedSuccess14;
                        }
                    }
                    return aVar4;
                case 4:
                    aVar3 = (a) c42151.L$1;
                    mediaAccount5 = (MediaAccount) c42151.L$0;
                    r.b(obj);
                    updateType = UpdateType.ExistingAccountUpdated;
                    mediaAccount6 = mediaAccount5;
                    c42151.L$0 = mediaAccount6;
                    c42151.L$1 = aVar3;
                    c42151.L$2 = updateType;
                    c42151.label = 5;
                    if (updateLocalAccountStorefront(mediaAccount6, c42151) != aVar4) {
                        c42151.L$0 = aVar3;
                        c42151.L$1 = updateType;
                        c42151.L$2 = null;
                        c42151.label = 6;
                        if (updateOtherAccountsActiveState(mediaAccount6, c42151) != aVar4) {
                            updateType2 = updateType;
                            r10 = aVar3;
                            Expected expectedSuccess15 = Expected.INSTANCE.success(updateType2);
                            r10.b(null);
                            return expectedSuccess15;
                        }
                    }
                    return aVar4;
                case 5:
                    UpdateType updateType3 = (UpdateType) c42151.L$2;
                    aVar2 = (a) c42151.L$1;
                    mediaAccount6 = (MediaAccount) c42151.L$0;
                    try {
                        r.b(obj);
                        updateType = updateType3;
                        aVar3 = aVar2;
                        c42151.L$0 = aVar3;
                        c42151.L$1 = updateType;
                        c42151.L$2 = null;
                        c42151.label = 6;
                        if (updateOtherAccountsActiveState(mediaAccount6, c42151) != aVar4) {
                            updateType2 = updateType;
                            r10 = aVar3;
                            Expected expectedSuccess16 = Expected.INSTANCE.success(updateType2);
                            r10.b(null);
                            return expectedSuccess16;
                        }
                        return aVar4;
                    } catch (Throwable th4) {
                        th = th4;
                        r10 = aVar2;
                        r10.b(null);
                        throw th;
                    }
                case 6:
                    updateType2 = (UpdateType) c42151.L$1;
                    r10 = (a) c42151.L$0;
                    try {
                        r.b(obj);
                        r10 = r10;
                        Expected expectedSuccess17 = Expected.INSTANCE.success(updateType2);
                        r10.b(null);
                        return expectedSuccess17;
                    } catch (Throwable th5) {
                        th = th5;
                        r10.b(null);
                        throw th;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th6) {
            th = th6;
            r10 = r11;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008e, code lost:
    
        if (r6.updateAccount(r2, r8, r7, r0) == r1) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object updateLocalAccountStorefront(com.apple.mediaservices.amskit.accounts.MediaAccount r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) throws java.lang.Exception {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.apple.mediaservices.amskit.accounts.BasicAccountProvider.C42161
            if (r0 == 0) goto L13
            r0 = r8
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider$updateLocalAccountStorefront$1 r0 = (com.apple.mediaservices.amskit.accounts.BasicAccountProvider.C42161) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider$updateLocalAccountStorefront$1 r0 = new com.apple.mediaservices.amskit.accounts.BasicAccountProvider$updateLocalAccountStorefront$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p020ai.r.b(r8)
            goto L91
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            java.lang.Object r7 = r0.L$0
            com.apple.mediaservices.amskit.accounts.MediaAccount r7 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r7
            p020ai.r.b(r8)
            goto L48
        L3a:
            p020ai.r.b(r8)
            r0.L$0 = r7
            r0.label = r4
            java.lang.Object r8 = r6.getOrInsertLocalAccount(r0)
            if (r8 != r1) goto L48
            goto L90
        L48:
            com.apple.mediaservices.amskit.accounts.MediaAccount r8 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r8
            java.util.List r2 = r7.getActiveClients()
            boolean r4 = r2.isEmpty()
            if (r4 == 0) goto L57
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L57:
            java.util.Iterator r2 = r2.iterator()
        L5b:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L71
            java.lang.Object r4 = r2.next()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r5 = r7.getStorefront(r4)
            if (r5 == 0) goto L5b
            r8.setStorefront(r5, r4)
            goto L5b
        L71:
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r7 = r8.takeModifiedProperties()
            boolean r2 = r7.isEmpty()
            if (r2 != 0) goto L94
            com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage r6 = r6.storage
            java.lang.String r2 = r8.getIdentifier()
            com.apple.mediaservices.amskit.accounts.AccountIdentity r8 = r8.getIdentity()
            r4 = 0
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r6 = r6.updateAccount(r2, r8, r7, r0)
            if (r6 != r1) goto L91
        L90:
            return r1
        L91:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L94:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amskit.accounts.BasicAccountProvider.updateLocalAccountStorefront(com.apple.mediaservices.amskit.accounts.MediaAccount, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x0068  */
    /* JADX WARN: Code duplicated, block: B:23:0x0080  */
    /* JADX WARN: Code duplicated, block: B:27:0x0092  */
    /* JADX WARN: Code duplicated, block: B:41:0x009f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x008c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x008c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object updateOtherAccountsActiveState(com.apple.mediaservices.amskit.accounts.MediaAccount r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amskit.accounts.BasicAccountProvider.updateOtherAccountsActiveState(com.apple.mediaservices.amskit.accounts.MediaAccount, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.apple.mediaservices.amskit.accounts.IAccountProvider
    public Object getActiveMediaAccount(String str, Continuation<? super Expected<MediaAccount>> continuation) {
        return getActiveMediaAccount$suspendImpl(this, str, continuation);
    }

    @Override // com.apple.mediaservices.amskit.accounts.IAccountProvider
    public Object getCookieProvider(MediaAccount mediaAccount, Continuation<? super Expected<ICookieProvider>> continuation) {
        return getCookieProvider$suspendImpl(this, mediaAccount, continuation);
    }

    @Override // com.apple.mediaservices.amskit.accounts.IAccountProvider
    public Object getLocalMediaAccount(String str, Continuation<? super Expected<MediaAccount>> continuation) {
        return getLocalMediaAccount$suspendImpl(this, str, continuation);
    }

    @Override // com.apple.mediaservices.amskit.accounts.IAccountProvider
    public Object getMediaAccount(AccountIdentity accountIdentity, Continuation<? super Expected<MediaAccount>> continuation) {
        return getMediaAccount$suspendImpl(this, accountIdentity, continuation);
    }

    @Override // com.apple.mediaservices.amskit.accounts.IAccountProvider
    public Object getMediaAccounts(Continuation<? super Expected<List<MediaAccount>>> continuation) {
        return getMediaAccounts$suspendImpl(this, continuation);
    }

    @Override // com.apple.mediaservices.amskit.accounts.IAccountProvider
    public Object removeAccount(MediaAccount mediaAccount, Continuation<? super Expected<Unit>> continuation) {
        return removeAccount$suspendImpl(this, mediaAccount, continuation);
    }

    @Override // com.apple.mediaservices.amskit.accounts.IAccountProvider
    public Object saveAccount(MediaAccount mediaAccount, IAccountProvider.AccountSaveOption accountSaveOption, Continuation<? super Expected<Unit>> continuation) {
        return saveAccount$suspendImpl(this, mediaAccount, accountSaveOption, continuation);
    }
}
