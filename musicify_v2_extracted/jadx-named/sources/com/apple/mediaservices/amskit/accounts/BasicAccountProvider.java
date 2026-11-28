package com.apple.mediaservices.amskit.accounts;

import ai.C8537n;
import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.AccountProviderOverride;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.Subject;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p537Zj.C8349d;
import p537Zj.InterfaceC8346a;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 -2\u00020\u0001:\u0002.-B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\nH\u0082@¢\u0006\u0004\b\r\u0010\fJ\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u0012\u0010\u0011J&\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019J \u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00162\u0006\u0010\u001b\u001a\u00020\u001aH\u0097@¢\u0006\u0004\b\u001c\u0010\u001dJ\u001e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00162\u0006\u0010\u0013\u001a\u00020\nH\u0097@¢\u0006\u0004\b\u001f\u0010\u0011J \u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00162\u0006\u0010\u001b\u001a\u00020\u001aH\u0097@¢\u0006\u0004\b \u0010\u001dJ \u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00162\u0006\u0010\"\u001a\u00020!H\u0097@¢\u0006\u0004\b#\u0010$J\u001c\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0016H\u0097@¢\u0006\u0004\b%\u0010\fJ\u001e\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00162\u0006\u0010\u0013\u001a\u00020\nH\u0097@¢\u0006\u0004\b&\u0010\u0011J&\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00162\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0097@¢\u0006\u0004\b'\u0010\u0019R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010(R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006/"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;", "Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;", "Lcom/apple/mediaservices/amskit/Subject;", "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;", "accountChangedSubject", "Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;", "storage", "<init>", "(Lcom/apple/mediaservices/amskit/Subject;Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;)V", "", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "getStoredAccounts", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOrInsertLocalAccount", "modifiedAccount", "", "updateLocalAccountStorefront", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateOtherAccountsActiveState", "mediaAccount", "Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;", "option", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$UpdateType;", "updateAccountInternal", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "clientIdentifier", "getActiveMediaAccount", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;", "getCookieProvider", "getLocalMediaAccount", "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "identity", "getMediaAccount", "(Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMediaAccounts", "removeAccount", "saveAccount", "Lcom/apple/mediaservices/amskit/Subject;", "Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;", "LZj/a;", "mutex", "LZj/a;", "Companion", "UpdateType", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class BasicAccountProvider implements IAccountProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Subject<AccountChangedSubject.AccountChangedEvent> accountChangedSubject;
    private final InterfaceC8346a mutex;
    private final IBasicAccountProviderStorage storage;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t¨\u0006\n"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$Companion;", "", "<init>", "()V", "make", "Lcom/apple/mediaservices/amskit/AccountProviderOverride;", "storage", "Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;", "accountChangedSubject", "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public static /* synthetic */ AccountProviderOverride make$default(Companion companion, IBasicAccountProviderStorage iBasicAccountProviderStorage, AccountChangedSubject accountChangedSubject, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                accountChangedSubject = new AccountChangedSubject();
            }
            return companion.make(iBasicAccountProviderStorage, accountChangedSubject);
        }

        public final AccountProviderOverride make(IBasicAccountProviderStorage storage, AccountChangedSubject accountChangedSubject) {
            C19981l.m26525g(storage, "storage");
            C19981l.m26525g(accountChangedSubject, "accountChangedSubject");
            return new AccountProviderOverride(new BasicAccountProvider(accountChangedSubject, storage), accountChangedSubject);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$UpdateType;", "", "<init>", "(Ljava/lang/String;I)V", "NewAccountSaved", "ExistingAccountUpdated", "NoChanges", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum UpdateType {
        NewAccountSaved,
        ExistingAccountUpdated,
        NoChanges;

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

        public static InterfaceC18961a<UpdateType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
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

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getActiveMediaAccount$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.accounts.BasicAccountProvider", m24904f = "BasicAccountProvider.kt", m24905l = {C13449BR.text, 55}, m24906m = "getActiveMediaAccount$suspendImpl")
    public static final class C157411 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C157411(Continuation<? super C157411> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BasicAccountProvider.getActiveMediaAccount$suspendImpl(BasicAccountProvider.this, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getCookieProvider$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.accounts.BasicAccountProvider", m24904f = "BasicAccountProvider.kt", m24905l = {C13449BR.text}, m24906m = "getCookieProvider$suspendImpl")
    public static final class C157421 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C157421(Continuation<? super C157421> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BasicAccountProvider.getCookieProvider$suspendImpl(BasicAccountProvider.this, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getLocalMediaAccount$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.accounts.BasicAccountProvider", m24904f = "BasicAccountProvider.kt", m24905l = {C13449BR.text, 73}, m24906m = "getLocalMediaAccount$suspendImpl")
    public static final class C157431 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C157431(Continuation<? super C157431> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BasicAccountProvider.getLocalMediaAccount$suspendImpl(BasicAccountProvider.this, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getMediaAccount$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.accounts.BasicAccountProvider", m24904f = "BasicAccountProvider.kt", m24905l = {C13449BR.text, 80}, m24906m = "getMediaAccount$suspendImpl")
    public static final class C157441 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C157441(Continuation<? super C157441> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BasicAccountProvider.getMediaAccount$suspendImpl(BasicAccountProvider.this, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getMediaAccounts$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.accounts.BasicAccountProvider", m24904f = "BasicAccountProvider.kt", m24905l = {C13449BR.text, 95}, m24906m = "getMediaAccounts$suspendImpl")
    public static final class C157451 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C157451(Continuation<? super C157451> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BasicAccountProvider.getMediaAccounts$suspendImpl(BasicAccountProvider.this, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getOrInsertLocalAccount$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.accounts.BasicAccountProvider", m24904f = "BasicAccountProvider.kt", m24905l = {37, 45}, m24906m = "getOrInsertLocalAccount")
    public static final class C157461 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C157461(Continuation<? super C157461> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BasicAccountProvider.this.getOrInsertLocalAccount(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProvider$getStoredAccounts$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.accounts.BasicAccountProvider", m24904f = "BasicAccountProvider.kt", m24905l = {29}, m24906m = "getStoredAccounts")
    public static final class C157471 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C157471(Continuation<? super C157471> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BasicAccountProvider.this.getStoredAccounts(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProvider$removeAccount$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.accounts.BasicAccountProvider", m24904f = "BasicAccountProvider.kt", m24905l = {C13449BR.text, 104, C13449BR.drawableResId, C13449BR.duration}, m24906m = "removeAccount$suspendImpl")
    public static final class C157481 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C157481(Continuation<? super C157481> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BasicAccountProvider.removeAccount$suspendImpl(BasicAccountProvider.this, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProvider$saveAccount$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.accounts.BasicAccountProvider", m24904f = "BasicAccountProvider.kt", m24905l = {C13449BR.fullName}, m24906m = "saveAccount$suspendImpl")
    public static final class C157491 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C157491(Continuation<? super C157491> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BasicAccountProvider.saveAccount$suspendImpl(BasicAccountProvider.this, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProvider$updateAccountInternal$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.accounts.BasicAccountProvider", m24904f = "BasicAccountProvider.kt", m24905l = {C13449BR.text, C13449BR.isInitialized, C13449BR.isSeeAllVisible, C13449BR.minHeightCollapsingToolbar, C13449BR.nrPlayShareParticipants, C13449BR.nrPlayShareParticipantsText}, m24906m = "updateAccountInternal")
    public static final class C157501 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C157501(Continuation<? super C157501> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BasicAccountProvider.this.updateAccountInternal(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProvider$updateLocalAccountStorefront$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.accounts.BasicAccountProvider", m24904f = "BasicAccountProvider.kt", m24905l = {C13449BR.hideSchedule, C13449BR.imageUrl}, m24906m = "updateLocalAccountStorefront")
    public static final class C157511 extends AbstractC18775c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C157511(Continuation<? super C157511> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BasicAccountProvider.this.updateLocalAccountStorefront(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.BasicAccountProvider$updateOtherAccountsActiveState$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.accounts.BasicAccountProvider", m24904f = "BasicAccountProvider.kt", m24905l = {C13449BR.invitee_first_name, C13449BR.isDarkBG}, m24906m = "updateOtherAccountsActiveState")
    public static final class C157521 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C157521(Continuation<? super C157521> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BasicAccountProvider.this.updateOtherAccountsActiveState(null, this);
        }
    }

    public BasicAccountProvider(Subject<AccountChangedSubject.AccountChangedEvent> accountChangedSubject, IBasicAccountProviderStorage storage) {
        C19981l.m26525g(accountChangedSubject, "accountChangedSubject");
        C19981l.m26525g(storage, "storage");
        this.accountChangedSubject = accountChangedSubject;
        this.storage = storage;
        this.mutex = C8349d.m10877a();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0082 A[Catch: all -> 0x0033, TryCatch #1 {all -> 0x0033, blocks: (B:13:0x002f, B:27:0x0076, B:28:0x007c, B:30:0x0082, B:32:0x008f, B:36:0x0097, B:38:0x009b, B:41:0x00a5), top: B:51:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:38:0x009b A[Catch: all -> 0x0033, TRY_LEAVE, TryCatch #1 {all -> 0x0033, blocks: (B:13:0x002f, B:27:0x0076, B:28:0x007c, B:30:0x0082, B:32:0x008f, B:36:0x0097, B:38:0x009b, B:41:0x00a5), top: B:51:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a5 A[Catch: all -> 0x0033, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0033, blocks: (B:13:0x002f, B:27:0x0076, B:28:0x007c, B:30:0x0082, B:32:0x008f, B:36:0x0097, B:38:0x009b, B:41:0x00a5), top: B:51:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0096 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object getActiveMediaAccount$suspendImpl(BasicAccountProvider basicAccountProvider, String str, Continuation<? super Expected<MediaAccount>> continuation) throws Throwable {
        C157411 c157411;
        InterfaceC8346a interfaceC8346a;
        Throwable th2;
        InterfaceC8346a interfaceC8346a2;
        Iterator it;
        Object next;
        MediaAccount mediaAccount;
        MediaAccount mediaAccount2;
        if (continuation instanceof C157411) {
            c157411 = (C157411) continuation;
            int i10 = c157411.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c157411.label = i10 - Integer.MIN_VALUE;
            } else {
                c157411 = basicAccountProvider.new C157411(continuation);
            }
        } else {
            c157411 = basicAccountProvider.new C157411(continuation);
        }
        Object obj = c157411.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c157411.label;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj);
                interfaceC8346a = basicAccountProvider.mutex;
                c157411.L$0 = basicAccountProvider;
                c157411.L$1 = str;
                c157411.L$2 = interfaceC8346a;
                c157411.label = 1;
                if (interfaceC8346a.mo10873a(c157411) != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC8346a2 = (InterfaceC8346a) c157411.L$1;
                str = (String) c157411.L$0;
                try {
                    C8541r.m11034b(obj);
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
                        interfaceC8346a2.mo10874b(null);
                        return expectedSuccess;
                    }
                    Expected expectedSuccess2 = Expected.INSTANCE.success(mediaAccount);
                    interfaceC8346a2.mo10874b(null);
                    return expectedSuccess2;
                } catch (Throwable th3) {
                    th2 = th3;
                    interfaceC8346a = interfaceC8346a2;
                    interfaceC8346a.mo10874b(null);
                    throw th2;
                }
            }
            InterfaceC8346a interfaceC8346a3 = (InterfaceC8346a) c157411.L$2;
            str = (String) c157411.L$1;
            BasicAccountProvider basicAccountProvider2 = (BasicAccountProvider) c157411.L$0;
            C8541r.m11034b(obj);
            interfaceC8346a = interfaceC8346a3;
            basicAccountProvider = basicAccountProvider2;
            c157411.L$0 = str;
            c157411.L$1 = interfaceC8346a;
            c157411.L$2 = null;
            c157411.label = 2;
            Object storedAccounts = basicAccountProvider.getStoredAccounts(c157411);
            if (storedAccounts != enumC18475a) {
                InterfaceC8346a interfaceC8346a4 = interfaceC8346a;
                obj = storedAccounts;
                interfaceC8346a2 = interfaceC8346a4;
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
                    interfaceC8346a2.mo10874b(null);
                    return expectedSuccess3;
                }
                Expected expectedSuccess4 = Expected.INSTANCE.success(mediaAccount);
                interfaceC8346a2.mo10874b(null);
                return expectedSuccess4;
            }
            return enumC18475a;
        } catch (Throwable th4) {
            th2 = th4;
            interfaceC8346a.mo10874b(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object getCookieProvider$suspendImpl(BasicAccountProvider basicAccountProvider, MediaAccount mediaAccount, Continuation<? super Expected<ICookieProvider>> continuation) {
        C157421 c157421;
        InterfaceC8346a interfaceC8346a;
        if (continuation instanceof C157421) {
            c157421 = (C157421) continuation;
            int i10 = c157421.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c157421.label = i10 - Integer.MIN_VALUE;
            } else {
                c157421 = basicAccountProvider.new C157421(continuation);
            }
        } else {
            c157421 = basicAccountProvider.new C157421(continuation);
        }
        Object obj = c157421.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c157421.label;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            interfaceC8346a = basicAccountProvider.mutex;
            c157421.L$0 = basicAccountProvider;
            c157421.L$1 = mediaAccount;
            c157421.L$2 = interfaceC8346a;
            c157421.label = 1;
            if (interfaceC8346a.mo10873a(c157421) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            InterfaceC8346a interfaceC8346a2 = (InterfaceC8346a) c157421.L$2;
            mediaAccount = (MediaAccount) c157421.L$1;
            BasicAccountProvider basicAccountProvider2 = (BasicAccountProvider) c157421.L$0;
            C8541r.m11034b(obj);
            interfaceC8346a = interfaceC8346a2;
            basicAccountProvider = basicAccountProvider2;
        }
        try {
            return Expected.INSTANCE.success(new BasicAccountProviderCookieProvider(basicAccountProvider.mutex, mediaAccount.getIdentity().m32503getDsidsVKNKU(), basicAccountProvider.storage, null));
        } finally {
            interfaceC8346a.mo10874b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object getLocalMediaAccount$suspendImpl(BasicAccountProvider basicAccountProvider, String str, Continuation<? super Expected<MediaAccount>> continuation) throws Throwable {
        C157431 c157431;
        InterfaceC8346a interfaceC8346a;
        Throwable th2;
        InterfaceC8346a interfaceC8346a2;
        if (continuation instanceof C157431) {
            c157431 = (C157431) continuation;
            int i10 = c157431.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c157431.label = i10 - Integer.MIN_VALUE;
            } else {
                c157431 = basicAccountProvider.new C157431(continuation);
            }
        } else {
            c157431 = basicAccountProvider.new C157431(continuation);
        }
        Object obj = c157431.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c157431.label;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj);
                interfaceC8346a = basicAccountProvider.mutex;
                c157431.L$0 = basicAccountProvider;
                c157431.L$1 = interfaceC8346a;
                c157431.label = 1;
                if (interfaceC8346a.mo10873a(c157431) != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC8346a2 = (InterfaceC8346a) c157431.L$0;
                try {
                    C8541r.m11034b(obj);
                    Expected expectedSuccess = Expected.INSTANCE.success((MediaAccount) obj);
                    interfaceC8346a2.mo10874b(null);
                    return expectedSuccess;
                } catch (Throwable th3) {
                    th2 = th3;
                    interfaceC8346a = interfaceC8346a2;
                    interfaceC8346a.mo10874b(null);
                    throw th2;
                }
            }
            InterfaceC8346a interfaceC8346a3 = (InterfaceC8346a) c157431.L$1;
            BasicAccountProvider basicAccountProvider2 = (BasicAccountProvider) c157431.L$0;
            C8541r.m11034b(obj);
            interfaceC8346a = interfaceC8346a3;
            basicAccountProvider = basicAccountProvider2;
            c157431.L$0 = interfaceC8346a;
            c157431.L$1 = null;
            c157431.label = 2;
            Object orInsertLocalAccount = basicAccountProvider.getOrInsertLocalAccount(c157431);
            if (orInsertLocalAccount != enumC18475a) {
                InterfaceC8346a interfaceC8346a4 = interfaceC8346a;
                obj = orInsertLocalAccount;
                interfaceC8346a2 = interfaceC8346a4;
                Expected expectedSuccess2 = Expected.INSTANCE.success((MediaAccount) obj);
                interfaceC8346a2.mo10874b(null);
                return expectedSuccess2;
            }
            return enumC18475a;
        } catch (Throwable th4) {
            th2 = th4;
            interfaceC8346a.mo10874b(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0082 A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:13:0x002f, B:27:0x0076, B:28:0x007c, B:30:0x0082, B:34:0x0091, B:36:0x0095, B:37:0x009c), top: B:45:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0095 A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:13:0x002f, B:27:0x0076, B:28:0x007c, B:30:0x0082, B:34:0x0091, B:36:0x0095, B:37:0x009c), top: B:45:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:37:0x009c A[Catch: all -> 0x0033, TRY_LEAVE, TryCatch #0 {all -> 0x0033, blocks: (B:13:0x002f, B:27:0x0076, B:28:0x007c, B:30:0x0082, B:34:0x0091, B:36:0x0095, B:37:0x009c), top: B:45:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object getMediaAccount$suspendImpl(BasicAccountProvider basicAccountProvider, AccountIdentity accountIdentity, Continuation<? super Expected<MediaAccount>> continuation) throws Throwable {
        C157441 c157441;
        InterfaceC8346a interfaceC8346a;
        Throwable th2;
        InterfaceC8346a interfaceC8346a2;
        Iterator it;
        Object next;
        MediaAccount mediaAccount;
        Expected expectedSuccess;
        if (continuation instanceof C157441) {
            c157441 = (C157441) continuation;
            int i10 = c157441.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c157441.label = i10 - Integer.MIN_VALUE;
            } else {
                c157441 = basicAccountProvider.new C157441(continuation);
            }
        } else {
            c157441 = basicAccountProvider.new C157441(continuation);
        }
        Object obj = c157441.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c157441.label;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj);
                interfaceC8346a = basicAccountProvider.mutex;
                c157441.L$0 = basicAccountProvider;
                c157441.L$1 = accountIdentity;
                c157441.L$2 = interfaceC8346a;
                c157441.label = 1;
                if (interfaceC8346a.mo10873a(c157441) != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC8346a2 = (InterfaceC8346a) c157441.L$1;
                accountIdentity = (AccountIdentity) c157441.L$0;
                try {
                    C8541r.m11034b(obj);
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
                    interfaceC8346a2.mo10874b(null);
                    return expectedSuccess;
                } catch (Throwable th3) {
                    th2 = th3;
                    interfaceC8346a = interfaceC8346a2;
                    interfaceC8346a.mo10874b(null);
                    throw th2;
                }
            }
            InterfaceC8346a interfaceC8346a3 = (InterfaceC8346a) c157441.L$2;
            accountIdentity = (AccountIdentity) c157441.L$1;
            BasicAccountProvider basicAccountProvider2 = (BasicAccountProvider) c157441.L$0;
            C8541r.m11034b(obj);
            interfaceC8346a = interfaceC8346a3;
            basicAccountProvider = basicAccountProvider2;
            c157441.L$0 = accountIdentity;
            c157441.L$1 = interfaceC8346a;
            c157441.L$2 = null;
            c157441.label = 2;
            Object storedAccounts = basicAccountProvider.getStoredAccounts(c157441);
            if (storedAccounts != enumC18475a) {
                InterfaceC8346a interfaceC8346a4 = interfaceC8346a;
                obj = storedAccounts;
                interfaceC8346a2 = interfaceC8346a4;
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
                interfaceC8346a2.mo10874b(null);
                return expectedSuccess;
            }
            return enumC18475a;
        } catch (Throwable th4) {
            th2 = th4;
            interfaceC8346a.mo10874b(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007a A[Catch: all -> 0x002f, TryCatch #1 {all -> 0x002f, blocks: (B:13:0x002b, B:27:0x0069, B:28:0x0074, B:30:0x007a, B:32:0x0087, B:33:0x008b), top: B:42:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0087 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0074 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object getMediaAccounts$suspendImpl(BasicAccountProvider basicAccountProvider, Continuation<? super Expected<List<MediaAccount>>> continuation) throws Throwable {
        C157451 c157451;
        InterfaceC8346a interfaceC8346a;
        InterfaceC8346a interfaceC8346a2;
        ArrayList arrayList;
        if (continuation instanceof C157451) {
            c157451 = (C157451) continuation;
            int i10 = c157451.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c157451.label = i10 - Integer.MIN_VALUE;
            } else {
                c157451 = basicAccountProvider.new C157451(continuation);
            }
        } else {
            c157451 = basicAccountProvider.new C157451(continuation);
        }
        Object obj = c157451.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c157451.label;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj);
                interfaceC8346a = basicAccountProvider.mutex;
                c157451.L$0 = basicAccountProvider;
                c157451.L$1 = interfaceC8346a;
                c157451.label = 1;
                if (interfaceC8346a.mo10873a(c157451) != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC8346a2 = (InterfaceC8346a) c157451.L$0;
                try {
                    C8541r.m11034b(obj);
                    arrayList = new ArrayList();
                    for (Object obj2 : (Iterable) obj) {
                        if (!((MediaAccount) obj2).getIsLocal()) {
                            arrayList.add(obj2);
                        }
                    }
                    Expected expectedSuccess = Expected.INSTANCE.success(arrayList);
                    interfaceC8346a2.mo10874b(null);
                    return expectedSuccess;
                } catch (Throwable th2) {
                    interfaceC8346a = interfaceC8346a2;
                    th = th2;
                    interfaceC8346a.mo10874b(null);
                    throw th;
                }
            }
            InterfaceC8346a interfaceC8346a3 = (InterfaceC8346a) c157451.L$1;
            BasicAccountProvider basicAccountProvider2 = (BasicAccountProvider) c157451.L$0;
            C8541r.m11034b(obj);
            interfaceC8346a = interfaceC8346a3;
            basicAccountProvider = basicAccountProvider2;
            c157451.L$0 = interfaceC8346a;
            c157451.L$1 = null;
            c157451.label = 2;
            Object storedAccounts = basicAccountProvider.getStoredAccounts(c157451);
            if (storedAccounts != enumC18475a) {
                InterfaceC8346a interfaceC8346a4 = interfaceC8346a;
                obj = storedAccounts;
                interfaceC8346a2 = interfaceC8346a4;
                arrayList = new ArrayList();
                while (r8.hasNext()) {
                    if (!((MediaAccount) obj2).getIsLocal()) {
                        arrayList.add(obj2);
                    }
                }
                Expected expectedSuccess2 = Expected.INSTANCE.success(arrayList);
                interfaceC8346a2.mo10874b(null);
                return expectedSuccess2;
            }
            return enumC18475a;
        } catch (Throwable th3) {
            th = th3;
            interfaceC8346a.mo10874b(null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getOrInsertLocalAccount(Continuation<? super MediaAccount> continuation) throws Exception {
        C157461 c157461;
        Object next;
        MediaAccount mediaAccount;
        MediaAccount mediaAccount2;
        if (continuation instanceof C157461) {
            c157461 = (C157461) continuation;
            int i10 = c157461.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c157461.label = i10 - Integer.MIN_VALUE;
            } else {
                c157461 = new C157461(continuation);
            }
        } else {
            c157461 = new C157461(continuation);
        }
        Object storedAccounts = c157461.result;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c157461.label;
        if (i11 == 0) {
            C8541r.m11034b(storedAccounts);
            c157461.label = 1;
            storedAccounts = getStoredAccounts(c157461);
            if (storedAccounts != obj) {
            }
            return obj;
        }
        if (i11 == 1) {
            C8541r.m11034b(storedAccounts);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mediaAccount = (MediaAccount) c157461.L$1;
            mediaAccount2 = (MediaAccount) c157461.L$0;
            C8541r.m11034b(storedAccounts);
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
            C19981l.m26522d(str);
            mediaAccount4.setIsLocal(true, str);
        }
        IBasicAccountProviderStorage iBasicAccountProviderStorage = this.storage;
        c157461.L$0 = mediaAccount4;
        c157461.L$1 = mediaAccount4;
        c157461.label = 2;
        if (iBasicAccountProviderStorage.saveNewAccount(mediaAccount4, c157461) != obj) {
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
        C157471 c157471;
        if (continuation instanceof C157471) {
            c157471 = (C157471) continuation;
            int i10 = c157471.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c157471.label = i10 - Integer.MIN_VALUE;
            } else {
                c157471 = new C157471(continuation);
            }
        } else {
            c157471 = new C157471(continuation);
        }
        Object accounts = c157471.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c157471.label;
        if (i11 == 0) {
            C8541r.m11034b(accounts);
            IBasicAccountProviderStorage iBasicAccountProviderStorage = this.storage;
            c157471.label = 1;
            accounts = iBasicAccountProviderStorage.getAccounts(c157471);
            if (accounts == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(accounts);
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
        C157481 c157481;
        ?? r10;
        InterfaceC8346a interfaceC8346a;
        MediaAccount mediaAccount2;
        BasicAccountProvider basicAccountProvider2;
        MediaAccount mediaAccount3;
        InterfaceC8346a interfaceC8346a2;
        Iterator it;
        Object next;
        MediaAccount mediaAccount4;
        IBasicAccountProviderStorage iBasicAccountProviderStorage;
        String identifier;
        BasicAccountProvider basicAccountProvider3;
        IBasicAccountProviderStorage iBasicAccountProviderStorage2;
        long jM32503getDsidsVKNKU;
        BasicAccountProvider basicAccountProvider4;
        BasicAccountProvider basicAccountProvider5 = basicAccountProvider;
        if (continuation instanceof C157481) {
            c157481 = (C157481) continuation;
            int i10 = c157481.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c157481.label = i10 - Integer.MIN_VALUE;
            } else {
                c157481 = basicAccountProvider5.new C157481(continuation);
            }
        } else {
            c157481 = basicAccountProvider5.new C157481(continuation);
        }
        Object obj = c157481.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        ?? r11 = c157481.label;
        try {
            try {
                if (r11 == 0) {
                    C8541r.m11034b(obj);
                    interfaceC8346a = basicAccountProvider5.mutex;
                    c157481.L$0 = basicAccountProvider5;
                    mediaAccount2 = mediaAccount;
                    c157481.L$1 = mediaAccount2;
                    c157481.L$2 = interfaceC8346a;
                    c157481.label = 1;
                    if (interfaceC8346a.mo10873a(c157481) != enumC18475a) {
                    }
                    return enumC18475a;
                }
                if (r11 != 1) {
                    if (r11 != 2) {
                        if (r11 != 3) {
                            if (r11 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            r10 = (InterfaceC8346a) c157481.L$2;
                            mediaAccount3 = (MediaAccount) c157481.L$1;
                            basicAccountProvider4 = (BasicAccountProvider) c157481.L$0;
                            try {
                                C8541r.m11034b(obj);
                                r10 = r10;
                                Unit unit = Unit.f64582a;
                                r10.mo10874b(null);
                                basicAccountProvider4.accountChangedSubject.notify(new AccountChangedSubject.AccountChangedEvent(mediaAccount3.getIdentifier(), new AccountChangedMetadata(AccountChangedMetadata.Type.Removed, mediaAccount3.getIdentity())));
                                return Expected.INSTANCE.success(unit);
                            } catch (Throwable th2) {
                                th = th2;
                                r10.mo10874b(null);
                                throw th;
                            }
                        }
                        interfaceC8346a2 = (InterfaceC8346a) c157481.L$2;
                        mediaAccount3 = (MediaAccount) c157481.L$1;
                        basicAccountProvider3 = (BasicAccountProvider) c157481.L$0;
                        C8541r.m11034b(obj);
                        iBasicAccountProviderStorage2 = basicAccountProvider3.storage;
                        jM32503getDsidsVKNKU = mediaAccount3.getIdentity().m32503getDsidsVKNKU();
                        c157481.L$0 = basicAccountProvider3;
                        c157481.L$1 = mediaAccount3;
                        c157481.L$2 = interfaceC8346a2;
                        c157481.label = 4;
                        if (iBasicAccountProviderStorage2.mo32506removeAllCookieForAccount4PLdz1A(jM32503getDsidsVKNKU, c157481) != enumC18475a) {
                            r10 = interfaceC8346a2;
                            basicAccountProvider4 = basicAccountProvider3;
                            Unit unit2 = Unit.f64582a;
                            r10.mo10874b(null);
                            basicAccountProvider4.accountChangedSubject.notify(new AccountChangedSubject.AccountChangedEvent(mediaAccount3.getIdentifier(), new AccountChangedMetadata(AccountChangedMetadata.Type.Removed, mediaAccount3.getIdentity())));
                            return Expected.INSTANCE.success(unit2);
                        }
                        return enumC18475a;
                    }
                    interfaceC8346a2 = (InterfaceC8346a) c157481.L$2;
                    mediaAccount3 = (MediaAccount) c157481.L$1;
                    basicAccountProvider2 = (BasicAccountProvider) c157481.L$0;
                    C8541r.m11034b(obj);
                    it = ((List) obj).iterator();
                    do {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!C19981l.m26521c((MediaAccount) next, mediaAccount3));
                    mediaAccount4 = (MediaAccount) next;
                    if (mediaAccount4 == null) {
                        Expected expectedFailure = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.notFound, AMSException.Category.Generic, "Attempting to delete a non-existent account. account = " + mediaAccount3, "", (Throwable) null, (AMSAnyMap) null, 48, (C19976g) null));
                        interfaceC8346a2.mo10874b(null);
                        return expectedFailure;
                    }
                    iBasicAccountProviderStorage = basicAccountProvider2.storage;
                    identifier = mediaAccount4.getIdentifier();
                    c157481.L$0 = basicAccountProvider2;
                    c157481.L$1 = mediaAccount3;
                    c157481.L$2 = interfaceC8346a2;
                    c157481.label = 3;
                    if (iBasicAccountProviderStorage.removeAccount(identifier, c157481) == enumC18475a) {
                        basicAccountProvider3 = basicAccountProvider2;
                        iBasicAccountProviderStorage2 = basicAccountProvider3.storage;
                        jM32503getDsidsVKNKU = mediaAccount3.getIdentity().m32503getDsidsVKNKU();
                        c157481.L$0 = basicAccountProvider3;
                        c157481.L$1 = mediaAccount3;
                        c157481.L$2 = interfaceC8346a2;
                        c157481.label = 4;
                        if (iBasicAccountProviderStorage2.mo32506removeAllCookieForAccount4PLdz1A(jM32503getDsidsVKNKU, c157481) != enumC18475a) {
                            r10 = interfaceC8346a2;
                            basicAccountProvider4 = basicAccountProvider3;
                            Unit unit3 = Unit.f64582a;
                            r10.mo10874b(null);
                            basicAccountProvider4.accountChangedSubject.notify(new AccountChangedSubject.AccountChangedEvent(mediaAccount3.getIdentifier(), new AccountChangedMetadata(AccountChangedMetadata.Type.Removed, mediaAccount3.getIdentity())));
                            return Expected.INSTANCE.success(unit3);
                        }
                    }
                    return enumC18475a;
                }
                InterfaceC8346a interfaceC8346a3 = (InterfaceC8346a) c157481.L$2;
                mediaAccount2 = (MediaAccount) c157481.L$1;
                BasicAccountProvider basicAccountProvider6 = (BasicAccountProvider) c157481.L$0;
                C8541r.m11034b(obj);
                interfaceC8346a = interfaceC8346a3;
                basicAccountProvider5 = basicAccountProvider6;
                c157481.L$0 = basicAccountProvider5;
                c157481.L$1 = mediaAccount2;
                c157481.L$2 = interfaceC8346a;
                c157481.label = 2;
                Object storedAccounts = basicAccountProvider5.getStoredAccounts(c157481);
                if (storedAccounts != enumC18475a) {
                    basicAccountProvider2 = basicAccountProvider5;
                    mediaAccount3 = mediaAccount2;
                    interfaceC8346a2 = interfaceC8346a;
                    obj = storedAccounts;
                    it = ((List) obj).iterator();
                    do {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!C19981l.m26521c((MediaAccount) next, mediaAccount3));
                    mediaAccount4 = (MediaAccount) next;
                    if (mediaAccount4 == null) {
                        Expected expectedFailure2 = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.notFound, AMSException.Category.Generic, "Attempting to delete a non-existent account. account = " + mediaAccount3, "", (Throwable) null, (AMSAnyMap) null, 48, (C19976g) null));
                        interfaceC8346a2.mo10874b(null);
                        return expectedFailure2;
                    }
                    iBasicAccountProviderStorage = basicAccountProvider2.storage;
                    identifier = mediaAccount4.getIdentifier();
                    c157481.L$0 = basicAccountProvider2;
                    c157481.L$1 = mediaAccount3;
                    c157481.L$2 = interfaceC8346a2;
                    c157481.label = 3;
                    if (iBasicAccountProviderStorage.removeAccount(identifier, c157481) == enumC18475a) {
                        basicAccountProvider3 = basicAccountProvider2;
                        iBasicAccountProviderStorage2 = basicAccountProvider3.storage;
                        jM32503getDsidsVKNKU = mediaAccount3.getIdentity().m32503getDsidsVKNKU();
                        c157481.L$0 = basicAccountProvider3;
                        c157481.L$1 = mediaAccount3;
                        c157481.L$2 = interfaceC8346a2;
                        c157481.label = 4;
                        if (iBasicAccountProviderStorage2.mo32506removeAllCookieForAccount4PLdz1A(jM32503getDsidsVKNKU, c157481) != enumC18475a) {
                            r10 = interfaceC8346a2;
                            basicAccountProvider4 = basicAccountProvider3;
                            Unit unit4 = Unit.f64582a;
                            r10.mo10874b(null);
                            basicAccountProvider4.accountChangedSubject.notify(new AccountChangedSubject.AccountChangedEvent(mediaAccount3.getIdentifier(), new AccountChangedMetadata(AccountChangedMetadata.Type.Removed, mediaAccount3.getIdentity())));
                            return Expected.INSTANCE.success(unit4);
                        }
                    }
                }
                return enumC18475a;
            } catch (Throwable th3) {
                th = th3;
                r10 = interfaceC8346a;
                r10.mo10874b(null);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            r10 = r11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object saveAccount$suspendImpl(BasicAccountProvider basicAccountProvider, MediaAccount mediaAccount, IAccountProvider.AccountSaveOption accountSaveOption, Continuation<? super Expected<Unit>> continuation) throws Throwable {
        C157491 c157491;
        AccountChangedMetadata.Type type;
        if (continuation instanceof C157491) {
            c157491 = (C157491) continuation;
            int i10 = c157491.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c157491.label = i10 - Integer.MIN_VALUE;
            } else {
                c157491 = basicAccountProvider.new C157491(continuation);
            }
        } else {
            c157491 = basicAccountProvider.new C157491(continuation);
        }
        Object objUpdateAccountInternal = c157491.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c157491.label;
        if (i11 == 0) {
            C8541r.m11034b(objUpdateAccountInternal);
            if (mediaAccount.getIsLocal() && !mediaAccount.getActiveClients().isEmpty()) {
                return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.invalidAccountState, AMSException.Category.Accounts, "Account save failed, the account is a local account but it is an active state", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
            }
            c157491.L$0 = basicAccountProvider;
            c157491.L$1 = mediaAccount;
            c157491.label = 1;
            objUpdateAccountInternal = basicAccountProvider.updateAccountInternal(mediaAccount, accountSaveOption, c157491);
            if (objUpdateAccountInternal == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mediaAccount = (MediaAccount) c157491.L$1;
            basicAccountProvider = (BasicAccountProvider) c157491.L$0;
            C8541r.m11034b(objUpdateAccountInternal);
        }
        Expected expected = (Expected) objUpdateAccountInternal;
        if (!(expected instanceof Expected.Success)) {
            if (!(expected instanceof Expected.Failure)) {
                throw new C8537n();
            }
            return Expected.INSTANCE.failure(((Expected.Failure) expected).getException());
        }
        int i12 = WhenMappings.$EnumSwitchMapping$0[((UpdateType) ((Expected.Success) expected).getValue()).ordinal()];
        if (i12 == 1) {
            type = AccountChangedMetadata.Type.Added;
        } else {
            if (i12 != 2) {
                if (i12 == 3) {
                    return Expected.INSTANCE.success(Unit.f64582a);
                }
                throw new C8537n();
            }
            type = AccountChangedMetadata.Type.Modified;
        }
        basicAccountProvider.accountChangedSubject.notify(new AccountChangedSubject.AccountChangedEvent(mediaAccount.getIdentifier(), new AccountChangedMetadata(type, mediaAccount.getIdentity())));
        return Expected.INSTANCE.success(Unit.f64582a);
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
        C157501 c157501;
        ?? r10;
        InterfaceC8346a interfaceC8346a;
        MediaAccount mediaAccount2;
        IAccountProvider.AccountSaveOption accountSaveOption2;
        InterfaceC8346a interfaceC8346a2;
        Object storedAccounts;
        InterfaceC8346a interfaceC8346a3;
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
        if (continuation instanceof C157501) {
            c157501 = (C157501) continuation;
            int i11 = c157501.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c157501.label = i11 - Integer.MIN_VALUE;
            } else {
                c157501 = new C157501(continuation);
            }
        } else {
            c157501 = new C157501(continuation);
        }
        Object obj = c157501.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        ?? r11 = c157501.label;
        try {
            switch (r11) {
                case 0:
                    C8541r.m11034b(obj);
                    interfaceC8346a = this.mutex;
                    mediaAccount2 = mediaAccount;
                    c157501.L$0 = mediaAccount2;
                    accountSaveOption2 = accountSaveOption;
                    c157501.L$1 = accountSaveOption2;
                    c157501.L$2 = interfaceC8346a;
                    c157501.label = 1;
                    if (interfaceC8346a.mo10873a(c157501) != enumC18475a) {
                        try {
                            c157501.L$0 = mediaAccount2;
                            c157501.L$1 = accountSaveOption2;
                            c157501.L$2 = interfaceC8346a;
                            c157501.label = 2;
                            storedAccounts = getStoredAccounts(c157501);
                            if (storedAccounts != enumC18475a) {
                                MediaAccount mediaAccount7 = mediaAccount2;
                                interfaceC8346a3 = interfaceC8346a;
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
                                        if (!C19981l.m26521c(mediaAccount3.getIdentifier(), mediaAccount4.getIdentifier())) {
                                            expectedFailure = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.mismatchAccountIdentifier, AMSException.Category.Accounts, "Account save failed, the account identifier appears to have changed. expected " + mediaAccount4.getIdentifier() + " for identity " + mediaAccount4.getIdentity() + " but found " + mediaAccount3.getIdentifier() + " with identity " + mediaAccount3.getIdentity(), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
                                        } else if (mediaAccount3.getIdentity().m32503getDsidsVKNKU() != mediaAccount4.getIdentity().m32503getDsidsVKNKU()) {
                                            expectedFailure = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.mismatchAccountDSID, AMSException.Category.Accounts, "Account save failed, the account DSID appears to have changed. expected " + mediaAccount4.getIdentity() + " but found identity " + mediaAccount4.getIdentity(), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
                                        } else if (!aMSAnyMapTakeModifiedProperties.isEmpty() && C19981l.m26521c(mediaAccount3.getIdentity().getUsername(), mediaAccount4.getIdentity().getUsername()) && C19981l.m26521c(mediaAccount3.getIdentity().getAltDSID(), mediaAccount4.getIdentity().getAltDSID())) {
                                            updateType = UpdateType.NoChanges;
                                            mediaAccount6 = mediaAccount3;
                                            c157501.L$0 = mediaAccount6;
                                            c157501.L$1 = interfaceC8346a3;
                                            c157501.L$2 = updateType;
                                            c157501.label = 5;
                                            if (updateLocalAccountStorefront(mediaAccount6, c157501) != enumC18475a) {
                                                c157501.L$0 = interfaceC8346a3;
                                                c157501.L$1 = updateType;
                                                c157501.L$2 = null;
                                                c157501.label = 6;
                                                if (updateOtherAccountsActiveState(mediaAccount6, c157501) != enumC18475a) {
                                                    updateType2 = updateType;
                                                    r10 = interfaceC8346a3;
                                                    Expected expectedSuccess = Expected.INSTANCE.success(updateType2);
                                                    r10.mo10874b(null);
                                                    return expectedSuccess;
                                                }
                                            }
                                        } else {
                                            iBasicAccountProviderStorage = this.storage;
                                            identifier = mediaAccount3.getIdentifier();
                                            identity = mediaAccount3.getIdentity();
                                            c157501.L$0 = mediaAccount3;
                                            c157501.L$1 = interfaceC8346a3;
                                            c157501.L$2 = null;
                                            c157501.label = 4;
                                            if (iBasicAccountProviderStorage.updateAccount(identifier, identity, aMSAnyMapTakeModifiedProperties, c157501) == enumC18475a) {
                                                mediaAccount5 = mediaAccount3;
                                                updateType = UpdateType.ExistingAccountUpdated;
                                                mediaAccount6 = mediaAccount5;
                                                c157501.L$0 = mediaAccount6;
                                                c157501.L$1 = interfaceC8346a3;
                                                c157501.L$2 = updateType;
                                                c157501.label = 5;
                                                if (updateLocalAccountStorefront(mediaAccount6, c157501) != enumC18475a) {
                                                    c157501.L$0 = interfaceC8346a3;
                                                    c157501.L$1 = updateType;
                                                    c157501.L$2 = null;
                                                    c157501.label = 6;
                                                    if (updateOtherAccountsActiveState(mediaAccount6, c157501) != enumC18475a) {
                                                        updateType2 = updateType;
                                                        r10 = interfaceC8346a3;
                                                        Expected expectedSuccess2 = Expected.INSTANCE.success(updateType2);
                                                        r10.mo10874b(null);
                                                        return expectedSuccess2;
                                                    }
                                                }
                                            }
                                        }
                                        interfaceC8346a3.mo10874b(null);
                                        return expectedFailure;
                                    }
                                    i10 = WhenMappings.$EnumSwitchMapping$1[accountSaveOption2.ordinal()];
                                    if (i10 != 1) {
                                        Expected expectedFailure2 = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.mismatchAccount, AMSException.Category.Accounts, "Failed to update account because the account doesn't exist", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
                                        interfaceC8346a3.mo10874b(null);
                                        return expectedFailure2;
                                    }
                                    if (i10 == 2) {
                                        throw new C8537n();
                                    }
                                    iBasicAccountProviderStorage2 = this.storage;
                                    c157501.L$0 = mediaAccount3;
                                    c157501.L$1 = interfaceC8346a3;
                                    c157501.L$2 = null;
                                    c157501.label = 3;
                                    if (iBasicAccountProviderStorage2.saveNewAccount(mediaAccount3, c157501) == enumC18475a) {
                                        mediaAccount5 = mediaAccount3;
                                        updateType = UpdateType.NewAccountSaved;
                                        mediaAccount6 = mediaAccount5;
                                        c157501.L$0 = mediaAccount6;
                                        c157501.L$1 = interfaceC8346a3;
                                        c157501.L$2 = updateType;
                                        c157501.label = 5;
                                        if (updateLocalAccountStorefront(mediaAccount6, c157501) != enumC18475a) {
                                            try {
                                                c157501.L$0 = interfaceC8346a3;
                                                c157501.L$1 = updateType;
                                                c157501.L$2 = null;
                                                c157501.label = 6;
                                                if (updateOtherAccountsActiveState(mediaAccount6, c157501) != enumC18475a) {
                                                    updateType2 = updateType;
                                                    r10 = interfaceC8346a3;
                                                    Expected expectedSuccess3 = Expected.INSTANCE.success(updateType2);
                                                    r10.mo10874b(null);
                                                    return expectedSuccess3;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                interfaceC8346a2 = interfaceC8346a3;
                                                r10 = interfaceC8346a2;
                                                r10.mo10874b(null);
                                                throw th;
                                            }
                                        }
                                    }
                                } while (!C19981l.m26521c((MediaAccount) next, mediaAccount3));
                                mediaAccount4 = (MediaAccount) next;
                                aMSAnyMapTakeModifiedProperties = mediaAccount3.takeModifiedProperties();
                                if (mediaAccount4 == null) {
                                    if (!C19981l.m26521c(mediaAccount3.getIdentifier(), mediaAccount4.getIdentifier())) {
                                        expectedFailure = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.mismatchAccountIdentifier, AMSException.Category.Accounts, "Account save failed, the account identifier appears to have changed. expected " + mediaAccount4.getIdentifier() + " for identity " + mediaAccount4.getIdentity() + " but found " + mediaAccount3.getIdentifier() + " with identity " + mediaAccount3.getIdentity(), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
                                    } else if (mediaAccount3.getIdentity().m32503getDsidsVKNKU() != mediaAccount4.getIdentity().m32503getDsidsVKNKU()) {
                                        expectedFailure = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.mismatchAccountDSID, AMSException.Category.Accounts, "Account save failed, the account DSID appears to have changed. expected " + mediaAccount4.getIdentity() + " but found identity " + mediaAccount4.getIdentity(), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
                                    } else {
                                        if (!aMSAnyMapTakeModifiedProperties.isEmpty()) {
                                        }
                                        iBasicAccountProviderStorage = this.storage;
                                        identifier = mediaAccount3.getIdentifier();
                                        identity = mediaAccount3.getIdentity();
                                        c157501.L$0 = mediaAccount3;
                                        c157501.L$1 = interfaceC8346a3;
                                        c157501.L$2 = null;
                                        c157501.label = 4;
                                        if (iBasicAccountProviderStorage.updateAccount(identifier, identity, aMSAnyMapTakeModifiedProperties, c157501) == enumC18475a) {
                                            mediaAccount5 = mediaAccount3;
                                            updateType = UpdateType.ExistingAccountUpdated;
                                            mediaAccount6 = mediaAccount5;
                                            c157501.L$0 = mediaAccount6;
                                            c157501.L$1 = interfaceC8346a3;
                                            c157501.L$2 = updateType;
                                            c157501.label = 5;
                                            if (updateLocalAccountStorefront(mediaAccount6, c157501) != enumC18475a) {
                                                c157501.L$0 = interfaceC8346a3;
                                                c157501.L$1 = updateType;
                                                c157501.L$2 = null;
                                                c157501.label = 6;
                                                if (updateOtherAccountsActiveState(mediaAccount6, c157501) != enumC18475a) {
                                                    updateType2 = updateType;
                                                    r10 = interfaceC8346a3;
                                                    Expected expectedSuccess4 = Expected.INSTANCE.success(updateType2);
                                                    r10.mo10874b(null);
                                                    return expectedSuccess4;
                                                }
                                            }
                                        }
                                    }
                                    interfaceC8346a3.mo10874b(null);
                                    return expectedFailure;
                                }
                                i10 = WhenMappings.$EnumSwitchMapping$1[accountSaveOption2.ordinal()];
                                if (i10 != 1) {
                                    Expected expectedFailure3 = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.mismatchAccount, AMSException.Category.Accounts, "Failed to update account because the account doesn't exist", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
                                    interfaceC8346a3.mo10874b(null);
                                    return expectedFailure3;
                                }
                                if (i10 == 2) {
                                    throw new C8537n();
                                }
                                iBasicAccountProviderStorage2 = this.storage;
                                c157501.L$0 = mediaAccount3;
                                c157501.L$1 = interfaceC8346a3;
                                c157501.L$2 = null;
                                c157501.label = 3;
                                if (iBasicAccountProviderStorage2.saveNewAccount(mediaAccount3, c157501) == enumC18475a) {
                                    mediaAccount5 = mediaAccount3;
                                    updateType = UpdateType.NewAccountSaved;
                                    mediaAccount6 = mediaAccount5;
                                    c157501.L$0 = mediaAccount6;
                                    c157501.L$1 = interfaceC8346a3;
                                    c157501.L$2 = updateType;
                                    c157501.label = 5;
                                    if (updateLocalAccountStorefront(mediaAccount6, c157501) != enumC18475a) {
                                        c157501.L$0 = interfaceC8346a3;
                                        c157501.L$1 = updateType;
                                        c157501.L$2 = null;
                                        c157501.label = 6;
                                        if (updateOtherAccountsActiveState(mediaAccount6, c157501) != enumC18475a) {
                                            updateType2 = updateType;
                                            r10 = interfaceC8346a3;
                                            Expected expectedSuccess5 = Expected.INSTANCE.success(updateType2);
                                            r10.mo10874b(null);
                                            return expectedSuccess5;
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            interfaceC8346a2 = interfaceC8346a;
                            r10 = interfaceC8346a2;
                            r10.mo10874b(null);
                            throw th;
                        }
                    }
                    return enumC18475a;
                case 1:
                    InterfaceC8346a interfaceC8346a4 = (InterfaceC8346a) c157501.L$2;
                    accountSaveOption2 = (IAccountProvider.AccountSaveOption) c157501.L$1;
                    MediaAccount mediaAccount8 = (MediaAccount) c157501.L$0;
                    C8541r.m11034b(obj);
                    interfaceC8346a = interfaceC8346a4;
                    mediaAccount2 = mediaAccount8;
                    c157501.L$0 = mediaAccount2;
                    c157501.L$1 = accountSaveOption2;
                    c157501.L$2 = interfaceC8346a;
                    c157501.label = 2;
                    storedAccounts = getStoredAccounts(c157501);
                    if (storedAccounts != enumC18475a) {
                        MediaAccount mediaAccount9 = mediaAccount2;
                        interfaceC8346a3 = interfaceC8346a;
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
                                if (!C19981l.m26521c(mediaAccount3.getIdentifier(), mediaAccount4.getIdentifier())) {
                                    if (mediaAccount3.getIdentity().m32503getDsidsVKNKU() != mediaAccount4.getIdentity().m32503getDsidsVKNKU()) {
                                        expectedFailure = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.mismatchAccountDSID, AMSException.Category.Accounts, "Account save failed, the account DSID appears to have changed. expected " + mediaAccount4.getIdentity() + " but found identity " + mediaAccount4.getIdentity(), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
                                    } else {
                                        if (!aMSAnyMapTakeModifiedProperties.isEmpty()) {
                                        }
                                        iBasicAccountProviderStorage = this.storage;
                                        identifier = mediaAccount3.getIdentifier();
                                        identity = mediaAccount3.getIdentity();
                                        c157501.L$0 = mediaAccount3;
                                        c157501.L$1 = interfaceC8346a3;
                                        c157501.L$2 = null;
                                        c157501.label = 4;
                                        if (iBasicAccountProviderStorage.updateAccount(identifier, identity, aMSAnyMapTakeModifiedProperties, c157501) == enumC18475a) {
                                            mediaAccount5 = mediaAccount3;
                                            updateType = UpdateType.ExistingAccountUpdated;
                                            mediaAccount6 = mediaAccount5;
                                            c157501.L$0 = mediaAccount6;
                                            c157501.L$1 = interfaceC8346a3;
                                            c157501.L$2 = updateType;
                                            c157501.label = 5;
                                            if (updateLocalAccountStorefront(mediaAccount6, c157501) != enumC18475a) {
                                                c157501.L$0 = interfaceC8346a3;
                                                c157501.L$1 = updateType;
                                                c157501.L$2 = null;
                                                c157501.label = 6;
                                                if (updateOtherAccountsActiveState(mediaAccount6, c157501) != enumC18475a) {
                                                    updateType2 = updateType;
                                                    r10 = interfaceC8346a3;
                                                    Expected expectedSuccess6 = Expected.INSTANCE.success(updateType2);
                                                    r10.mo10874b(null);
                                                    return expectedSuccess6;
                                                }
                                            }
                                        }
                                    }
                                    break;
                                } else {
                                    expectedFailure = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.mismatchAccountIdentifier, AMSException.Category.Accounts, "Account save failed, the account identifier appears to have changed. expected " + mediaAccount4.getIdentifier() + " for identity " + mediaAccount4.getIdentity() + " but found " + mediaAccount3.getIdentifier() + " with identity " + mediaAccount3.getIdentity(), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
                                }
                                interfaceC8346a3.mo10874b(null);
                                return expectedFailure;
                            }
                            i10 = WhenMappings.$EnumSwitchMapping$1[accountSaveOption2.ordinal()];
                            if (i10 != 1) {
                                Expected expectedFailure4 = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.mismatchAccount, AMSException.Category.Accounts, "Failed to update account because the account doesn't exist", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
                                interfaceC8346a3.mo10874b(null);
                                return expectedFailure4;
                            }
                            if (i10 == 2) {
                                throw new C8537n();
                            }
                            iBasicAccountProviderStorage2 = this.storage;
                            c157501.L$0 = mediaAccount3;
                            c157501.L$1 = interfaceC8346a3;
                            c157501.L$2 = null;
                            c157501.label = 3;
                            if (iBasicAccountProviderStorage2.saveNewAccount(mediaAccount3, c157501) == enumC18475a) {
                                mediaAccount5 = mediaAccount3;
                                updateType = UpdateType.NewAccountSaved;
                                mediaAccount6 = mediaAccount5;
                                c157501.L$0 = mediaAccount6;
                                c157501.L$1 = interfaceC8346a3;
                                c157501.L$2 = updateType;
                                c157501.label = 5;
                                if (updateLocalAccountStorefront(mediaAccount6, c157501) != enumC18475a) {
                                    c157501.L$0 = interfaceC8346a3;
                                    c157501.L$1 = updateType;
                                    c157501.L$2 = null;
                                    c157501.label = 6;
                                    if (updateOtherAccountsActiveState(mediaAccount6, c157501) != enumC18475a) {
                                        updateType2 = updateType;
                                        r10 = interfaceC8346a3;
                                        Expected expectedSuccess7 = Expected.INSTANCE.success(updateType2);
                                        r10.mo10874b(null);
                                        return expectedSuccess7;
                                    }
                                }
                            }
                        } while (!C19981l.m26521c((MediaAccount) next, mediaAccount3));
                        mediaAccount4 = (MediaAccount) next;
                        aMSAnyMapTakeModifiedProperties = mediaAccount3.takeModifiedProperties();
                        if (mediaAccount4 == null) {
                            if (!C19981l.m26521c(mediaAccount3.getIdentifier(), mediaAccount4.getIdentifier())) {
                                if (mediaAccount3.getIdentity().m32503getDsidsVKNKU() != mediaAccount4.getIdentity().m32503getDsidsVKNKU()) {
                                    expectedFailure = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.mismatchAccountDSID, AMSException.Category.Accounts, "Account save failed, the account DSID appears to have changed. expected " + mediaAccount4.getIdentity() + " but found identity " + mediaAccount4.getIdentity(), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
                                } else {
                                    if (!aMSAnyMapTakeModifiedProperties.isEmpty()) {
                                    }
                                    iBasicAccountProviderStorage = this.storage;
                                    identifier = mediaAccount3.getIdentifier();
                                    identity = mediaAccount3.getIdentity();
                                    c157501.L$0 = mediaAccount3;
                                    c157501.L$1 = interfaceC8346a3;
                                    c157501.L$2 = null;
                                    c157501.label = 4;
                                    if (iBasicAccountProviderStorage.updateAccount(identifier, identity, aMSAnyMapTakeModifiedProperties, c157501) == enumC18475a) {
                                        mediaAccount5 = mediaAccount3;
                                        updateType = UpdateType.ExistingAccountUpdated;
                                        mediaAccount6 = mediaAccount5;
                                        c157501.L$0 = mediaAccount6;
                                        c157501.L$1 = interfaceC8346a3;
                                        c157501.L$2 = updateType;
                                        c157501.label = 5;
                                        if (updateLocalAccountStorefront(mediaAccount6, c157501) != enumC18475a) {
                                            c157501.L$0 = interfaceC8346a3;
                                            c157501.L$1 = updateType;
                                            c157501.L$2 = null;
                                            c157501.label = 6;
                                            if (updateOtherAccountsActiveState(mediaAccount6, c157501) != enumC18475a) {
                                                updateType2 = updateType;
                                                r10 = interfaceC8346a3;
                                                Expected expectedSuccess8 = Expected.INSTANCE.success(updateType2);
                                                r10.mo10874b(null);
                                                return expectedSuccess8;
                                            }
                                        }
                                    }
                                }
                                break;
                            } else {
                                expectedFailure = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.mismatchAccountIdentifier, AMSException.Category.Accounts, "Account save failed, the account identifier appears to have changed. expected " + mediaAccount4.getIdentifier() + " for identity " + mediaAccount4.getIdentity() + " but found " + mediaAccount3.getIdentifier() + " with identity " + mediaAccount3.getIdentity(), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
                            }
                            interfaceC8346a3.mo10874b(null);
                            return expectedFailure;
                        }
                        i10 = WhenMappings.$EnumSwitchMapping$1[accountSaveOption2.ordinal()];
                        if (i10 != 1) {
                            Expected expectedFailure5 = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.mismatchAccount, AMSException.Category.Accounts, "Failed to update account because the account doesn't exist", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
                            interfaceC8346a3.mo10874b(null);
                            return expectedFailure5;
                        }
                        if (i10 == 2) {
                            throw new C8537n();
                        }
                        iBasicAccountProviderStorage2 = this.storage;
                        c157501.L$0 = mediaAccount3;
                        c157501.L$1 = interfaceC8346a3;
                        c157501.L$2 = null;
                        c157501.label = 3;
                        if (iBasicAccountProviderStorage2.saveNewAccount(mediaAccount3, c157501) == enumC18475a) {
                            mediaAccount5 = mediaAccount3;
                            updateType = UpdateType.NewAccountSaved;
                            mediaAccount6 = mediaAccount5;
                            c157501.L$0 = mediaAccount6;
                            c157501.L$1 = interfaceC8346a3;
                            c157501.L$2 = updateType;
                            c157501.label = 5;
                            if (updateLocalAccountStorefront(mediaAccount6, c157501) != enumC18475a) {
                                c157501.L$0 = interfaceC8346a3;
                                c157501.L$1 = updateType;
                                c157501.L$2 = null;
                                c157501.label = 6;
                                if (updateOtherAccountsActiveState(mediaAccount6, c157501) != enumC18475a) {
                                    updateType2 = updateType;
                                    r10 = interfaceC8346a3;
                                    Expected expectedSuccess9 = Expected.INSTANCE.success(updateType2);
                                    r10.mo10874b(null);
                                    return expectedSuccess9;
                                }
                            }
                        }
                    }
                    return enumC18475a;
                case 2:
                    interfaceC8346a3 = (InterfaceC8346a) c157501.L$2;
                    accountSaveOption2 = (IAccountProvider.AccountSaveOption) c157501.L$1;
                    mediaAccount3 = (MediaAccount) c157501.L$0;
                    C8541r.m11034b(obj);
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
                            if (!C19981l.m26521c(mediaAccount3.getIdentifier(), mediaAccount4.getIdentifier())) {
                                if (mediaAccount3.getIdentity().m32503getDsidsVKNKU() != mediaAccount4.getIdentity().m32503getDsidsVKNKU()) {
                                    expectedFailure = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.mismatchAccountDSID, AMSException.Category.Accounts, "Account save failed, the account DSID appears to have changed. expected " + mediaAccount4.getIdentity() + " but found identity " + mediaAccount4.getIdentity(), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
                                } else {
                                    if (!aMSAnyMapTakeModifiedProperties.isEmpty()) {
                                    }
                                    iBasicAccountProviderStorage = this.storage;
                                    identifier = mediaAccount3.getIdentifier();
                                    identity = mediaAccount3.getIdentity();
                                    c157501.L$0 = mediaAccount3;
                                    c157501.L$1 = interfaceC8346a3;
                                    c157501.L$2 = null;
                                    c157501.label = 4;
                                    if (iBasicAccountProviderStorage.updateAccount(identifier, identity, aMSAnyMapTakeModifiedProperties, c157501) == enumC18475a) {
                                        mediaAccount5 = mediaAccount3;
                                        updateType = UpdateType.ExistingAccountUpdated;
                                        mediaAccount6 = mediaAccount5;
                                        c157501.L$0 = mediaAccount6;
                                        c157501.L$1 = interfaceC8346a3;
                                        c157501.L$2 = updateType;
                                        c157501.label = 5;
                                        if (updateLocalAccountStorefront(mediaAccount6, c157501) != enumC18475a) {
                                            c157501.L$0 = interfaceC8346a3;
                                            c157501.L$1 = updateType;
                                            c157501.L$2 = null;
                                            c157501.label = 6;
                                            if (updateOtherAccountsActiveState(mediaAccount6, c157501) != enumC18475a) {
                                                updateType2 = updateType;
                                                r10 = interfaceC8346a3;
                                                Expected expectedSuccess10 = Expected.INSTANCE.success(updateType2);
                                                r10.mo10874b(null);
                                                return expectedSuccess10;
                                            }
                                        }
                                    }
                                }
                                break;
                            } else {
                                expectedFailure = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.mismatchAccountIdentifier, AMSException.Category.Accounts, "Account save failed, the account identifier appears to have changed. expected " + mediaAccount4.getIdentifier() + " for identity " + mediaAccount4.getIdentity() + " but found " + mediaAccount3.getIdentifier() + " with identity " + mediaAccount3.getIdentity(), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
                            }
                            interfaceC8346a3.mo10874b(null);
                            return expectedFailure;
                        }
                        i10 = WhenMappings.$EnumSwitchMapping$1[accountSaveOption2.ordinal()];
                        if (i10 != 1) {
                            Expected expectedFailure6 = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.mismatchAccount, AMSException.Category.Accounts, "Failed to update account because the account doesn't exist", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
                            interfaceC8346a3.mo10874b(null);
                            return expectedFailure6;
                        }
                        if (i10 == 2) {
                            throw new C8537n();
                        }
                        iBasicAccountProviderStorage2 = this.storage;
                        c157501.L$0 = mediaAccount3;
                        c157501.L$1 = interfaceC8346a3;
                        c157501.L$2 = null;
                        c157501.label = 3;
                        if (iBasicAccountProviderStorage2.saveNewAccount(mediaAccount3, c157501) == enumC18475a) {
                            mediaAccount5 = mediaAccount3;
                            updateType = UpdateType.NewAccountSaved;
                            mediaAccount6 = mediaAccount5;
                            c157501.L$0 = mediaAccount6;
                            c157501.L$1 = interfaceC8346a3;
                            c157501.L$2 = updateType;
                            c157501.label = 5;
                            if (updateLocalAccountStorefront(mediaAccount6, c157501) != enumC18475a) {
                                c157501.L$0 = interfaceC8346a3;
                                c157501.L$1 = updateType;
                                c157501.L$2 = null;
                                c157501.label = 6;
                                if (updateOtherAccountsActiveState(mediaAccount6, c157501) != enumC18475a) {
                                    updateType2 = updateType;
                                    r10 = interfaceC8346a3;
                                    Expected expectedSuccess11 = Expected.INSTANCE.success(updateType2);
                                    r10.mo10874b(null);
                                    return expectedSuccess11;
                                }
                            }
                        }
                        return enumC18475a;
                    } while (!C19981l.m26521c((MediaAccount) next, mediaAccount3));
                    mediaAccount4 = (MediaAccount) next;
                    aMSAnyMapTakeModifiedProperties = mediaAccount3.takeModifiedProperties();
                    if (mediaAccount4 == null) {
                        if (!C19981l.m26521c(mediaAccount3.getIdentifier(), mediaAccount4.getIdentifier())) {
                            if (mediaAccount3.getIdentity().m32503getDsidsVKNKU() != mediaAccount4.getIdentity().m32503getDsidsVKNKU()) {
                                expectedFailure = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.mismatchAccountDSID, AMSException.Category.Accounts, "Account save failed, the account DSID appears to have changed. expected " + mediaAccount4.getIdentity() + " but found identity " + mediaAccount4.getIdentity(), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
                            } else {
                                if (!aMSAnyMapTakeModifiedProperties.isEmpty()) {
                                }
                                iBasicAccountProviderStorage = this.storage;
                                identifier = mediaAccount3.getIdentifier();
                                identity = mediaAccount3.getIdentity();
                                c157501.L$0 = mediaAccount3;
                                c157501.L$1 = interfaceC8346a3;
                                c157501.L$2 = null;
                                c157501.label = 4;
                                if (iBasicAccountProviderStorage.updateAccount(identifier, identity, aMSAnyMapTakeModifiedProperties, c157501) == enumC18475a) {
                                    mediaAccount5 = mediaAccount3;
                                    updateType = UpdateType.ExistingAccountUpdated;
                                    mediaAccount6 = mediaAccount5;
                                    c157501.L$0 = mediaAccount6;
                                    c157501.L$1 = interfaceC8346a3;
                                    c157501.L$2 = updateType;
                                    c157501.label = 5;
                                    if (updateLocalAccountStorefront(mediaAccount6, c157501) != enumC18475a) {
                                        c157501.L$0 = interfaceC8346a3;
                                        c157501.L$1 = updateType;
                                        c157501.L$2 = null;
                                        c157501.label = 6;
                                        if (updateOtherAccountsActiveState(mediaAccount6, c157501) != enumC18475a) {
                                            updateType2 = updateType;
                                            r10 = interfaceC8346a3;
                                            Expected expectedSuccess12 = Expected.INSTANCE.success(updateType2);
                                            r10.mo10874b(null);
                                            return expectedSuccess12;
                                        }
                                    }
                                }
                            }
                            break;
                        } else {
                            expectedFailure = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.mismatchAccountIdentifier, AMSException.Category.Accounts, "Account save failed, the account identifier appears to have changed. expected " + mediaAccount4.getIdentifier() + " for identity " + mediaAccount4.getIdentity() + " but found " + mediaAccount3.getIdentifier() + " with identity " + mediaAccount3.getIdentity(), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
                        }
                        interfaceC8346a3.mo10874b(null);
                        return expectedFailure;
                    }
                    i10 = WhenMappings.$EnumSwitchMapping$1[accountSaveOption2.ordinal()];
                    if (i10 != 1) {
                        Expected expectedFailure7 = Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.mismatchAccount, AMSException.Category.Accounts, "Failed to update account because the account doesn't exist", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
                        interfaceC8346a3.mo10874b(null);
                        return expectedFailure7;
                    }
                    if (i10 == 2) {
                        throw new C8537n();
                    }
                    iBasicAccountProviderStorage2 = this.storage;
                    c157501.L$0 = mediaAccount3;
                    c157501.L$1 = interfaceC8346a3;
                    c157501.L$2 = null;
                    c157501.label = 3;
                    if (iBasicAccountProviderStorage2.saveNewAccount(mediaAccount3, c157501) == enumC18475a) {
                        mediaAccount5 = mediaAccount3;
                        updateType = UpdateType.NewAccountSaved;
                        mediaAccount6 = mediaAccount5;
                        c157501.L$0 = mediaAccount6;
                        c157501.L$1 = interfaceC8346a3;
                        c157501.L$2 = updateType;
                        c157501.label = 5;
                        if (updateLocalAccountStorefront(mediaAccount6, c157501) != enumC18475a) {
                            c157501.L$0 = interfaceC8346a3;
                            c157501.L$1 = updateType;
                            c157501.L$2 = null;
                            c157501.label = 6;
                            if (updateOtherAccountsActiveState(mediaAccount6, c157501) != enumC18475a) {
                                updateType2 = updateType;
                                r10 = interfaceC8346a3;
                                Expected expectedSuccess13 = Expected.INSTANCE.success(updateType2);
                                r10.mo10874b(null);
                                return expectedSuccess13;
                            }
                        }
                    }
                    return enumC18475a;
                case 3:
                    interfaceC8346a3 = (InterfaceC8346a) c157501.L$1;
                    mediaAccount5 = (MediaAccount) c157501.L$0;
                    C8541r.m11034b(obj);
                    updateType = UpdateType.NewAccountSaved;
                    mediaAccount6 = mediaAccount5;
                    c157501.L$0 = mediaAccount6;
                    c157501.L$1 = interfaceC8346a3;
                    c157501.L$2 = updateType;
                    c157501.label = 5;
                    if (updateLocalAccountStorefront(mediaAccount6, c157501) != enumC18475a) {
                        c157501.L$0 = interfaceC8346a3;
                        c157501.L$1 = updateType;
                        c157501.L$2 = null;
                        c157501.label = 6;
                        if (updateOtherAccountsActiveState(mediaAccount6, c157501) != enumC18475a) {
                            updateType2 = updateType;
                            r10 = interfaceC8346a3;
                            Expected expectedSuccess14 = Expected.INSTANCE.success(updateType2);
                            r10.mo10874b(null);
                            return expectedSuccess14;
                        }
                    }
                    return enumC18475a;
                case 4:
                    interfaceC8346a3 = (InterfaceC8346a) c157501.L$1;
                    mediaAccount5 = (MediaAccount) c157501.L$0;
                    C8541r.m11034b(obj);
                    updateType = UpdateType.ExistingAccountUpdated;
                    mediaAccount6 = mediaAccount5;
                    c157501.L$0 = mediaAccount6;
                    c157501.L$1 = interfaceC8346a3;
                    c157501.L$2 = updateType;
                    c157501.label = 5;
                    if (updateLocalAccountStorefront(mediaAccount6, c157501) != enumC18475a) {
                        c157501.L$0 = interfaceC8346a3;
                        c157501.L$1 = updateType;
                        c157501.L$2 = null;
                        c157501.label = 6;
                        if (updateOtherAccountsActiveState(mediaAccount6, c157501) != enumC18475a) {
                            updateType2 = updateType;
                            r10 = interfaceC8346a3;
                            Expected expectedSuccess15 = Expected.INSTANCE.success(updateType2);
                            r10.mo10874b(null);
                            return expectedSuccess15;
                        }
                    }
                    return enumC18475a;
                case 5:
                    UpdateType updateType3 = (UpdateType) c157501.L$2;
                    interfaceC8346a2 = (InterfaceC8346a) c157501.L$1;
                    mediaAccount6 = (MediaAccount) c157501.L$0;
                    try {
                        C8541r.m11034b(obj);
                        updateType = updateType3;
                        interfaceC8346a3 = interfaceC8346a2;
                        c157501.L$0 = interfaceC8346a3;
                        c157501.L$1 = updateType;
                        c157501.L$2 = null;
                        c157501.label = 6;
                        if (updateOtherAccountsActiveState(mediaAccount6, c157501) != enumC18475a) {
                            updateType2 = updateType;
                            r10 = interfaceC8346a3;
                            Expected expectedSuccess16 = Expected.INSTANCE.success(updateType2);
                            r10.mo10874b(null);
                            return expectedSuccess16;
                        }
                        return enumC18475a;
                    } catch (Throwable th4) {
                        th = th4;
                        r10 = interfaceC8346a2;
                        r10.mo10874b(null);
                        throw th;
                    }
                case 6:
                    updateType2 = (UpdateType) c157501.L$1;
                    r10 = (InterfaceC8346a) c157501.L$0;
                    try {
                        C8541r.m11034b(obj);
                        r10 = r10;
                        Expected expectedSuccess17 = Expected.INSTANCE.success(updateType2);
                        r10.mo10874b(null);
                        return expectedSuccess17;
                    } catch (Throwable th5) {
                        th = th5;
                        r10.mo10874b(null);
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
    */
    public final Object updateLocalAccountStorefront(MediaAccount mediaAccount, Continuation<? super Unit> continuation) throws Exception {
        C157511 c157511;
        if (continuation instanceof C157511) {
            c157511 = (C157511) continuation;
            int i10 = c157511.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c157511.label = i10 - Integer.MIN_VALUE;
            } else {
                c157511 = new C157511(continuation);
            }
        } else {
            c157511 = new C157511(continuation);
        }
        Object orInsertLocalAccount = c157511.result;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c157511.label;
        if (i11 == 0) {
            C8541r.m11034b(orInsertLocalAccount);
            c157511.L$0 = mediaAccount;
            c157511.label = 1;
            orInsertLocalAccount = getOrInsertLocalAccount(c157511);
            if (orInsertLocalAccount != obj) {
            }
            return obj;
        }
        if (i11 == 1) {
            mediaAccount = (MediaAccount) c157511.L$0;
            C8541r.m11034b(orInsertLocalAccount);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(orInsertLocalAccount);
        }
        return Unit.f64582a;
        MediaAccount mediaAccount2 = (MediaAccount) orInsertLocalAccount;
        List<String> activeClients = mediaAccount.getActiveClients();
        if (activeClients.isEmpty()) {
            return Unit.f64582a;
        }
        for (String str : activeClients) {
            String storefront = mediaAccount.getStorefront(str);
            if (storefront != null) {
                mediaAccount2.setStorefront(storefront, str);
            }
        }
        AMSAnyMap aMSAnyMapTakeModifiedProperties = mediaAccount2.takeModifiedProperties();
        if (aMSAnyMapTakeModifiedProperties.isEmpty()) {
            return Unit.f64582a;
        }
        IBasicAccountProviderStorage iBasicAccountProviderStorage = this.storage;
        String identifier = mediaAccount2.getIdentifier();
        AccountIdentity identity = mediaAccount2.getIdentity();
        c157511.L$0 = null;
        c157511.label = 2;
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
