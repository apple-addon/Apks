package com.apple.android.music.data.emoji;

import E.a;
import Nj.C1699g;
import Nj.D;
import Nj.G;
import Nj.H;
import Nj.Y;
import Qj.InterfaceC1832g;
import Xj.b;
import Xj.c;
import android.content.Context;
import androidx.lifecycle.C;
import androidx.lifecycle.InterfaceC2910h;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.data.emoji.providermodel.EmojiResult;
import com.apple.android.music.data.emoji.repository.EmojiRepository;
import com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJQ\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015JW\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0018JM\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t2\b\b\u0002\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!¨\u0006#"}, d2 = {"Lcom/apple/android/music/data/emoji/EmojiProvider;", "", "Lcom/apple/android/music/data/emoji/repository/EmojiRepository;", "emojiRepository", "<init>", "(Lcom/apple/android/music/data/emoji/repository/EmojiRepository;)V", "Landroid/content/Context;", "context", "(Landroid/content/Context;)V", "", "", "names", "", "groupIds", "", "withSubGroups", "withEmojis", "combination", "LQj/g;", "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;", "getGroups", "([Ljava/lang/String;[Ljava/lang/Integer;ZZLjava/lang/String;)LQj/g;", "subGroupIds", "getSubGroups", "([Ljava/lang/String;[Ljava/lang/Integer;[Ljava/lang/Integer;ZLjava/lang/String;)LQj/g;", "getEmojis", "([Ljava/lang/String;[Ljava/lang/Integer;[Ljava/lang/Integer;Ljava/lang/String;)LQj/g;", "codePoint", "", "saveEmojiAsRecentlyUsed", "(Ljava/lang/String;)V", "getRecentlyUsed", "()LQj/g;", "Lcom/apple/android/music/data/emoji/repository/EmojiRepository;", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiProvider {
    public static final int PROVIDER_FAILED = 4;
    public static final int PROVIDER_IN_PROGRESS = 1;
    public static final int PROVIDER_NOT_READY = 0;
    private static final int PROVIDER_ON_FAILURE_RETRY = 3;
    public static final int PROVIDER_READY = 2;
    public static final String QUERY_AND = "AND";
    public static final String QUERY_OR = "OR";
    private static C providerLifecycleOwner;
    private static int retryInitializationCount;
    private static G scope;
    private final EmojiRepository emojiRepository;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final String TAG = Companion.class.getSimpleName();
    private static MutableLiveData<Integer> providerStatus = new MutableLiveData<>(0);
    private static EmojiProvider$Companion$emojiLifeCycleObserver$1 emojiLifeCycleObserver = new InterfaceC2910h() { // from class: com.apple.android.music.data.emoji.EmojiProvider$Companion$emojiLifeCycleObserver$1
        @Override // androidx.lifecycle.InterfaceC2910h
        public /* bridge */ /* synthetic */ void onCreate(C c10) {
            super.onCreate(c10);
        }

        @Override // androidx.lifecycle.InterfaceC2910h
        public void onDestroy(C owner) {
            l.g(owner, "owner");
            G g10 = EmojiProvider.scope;
            if (g10 != null) {
                H.d(g10, null);
            }
        }

        @Override // androidx.lifecycle.InterfaceC2910h
        public /* bridge */ /* synthetic */ void onPause(C c10) {
            super.onPause(c10);
        }

        @Override // androidx.lifecycle.InterfaceC2910h
        public /* bridge */ /* synthetic */ void onResume(C c10) {
            super.onResume(c10);
        }

        @Override // androidx.lifecycle.InterfaceC2910h
        public /* bridge */ /* synthetic */ void onStart(C c10) {
            super.onStart(c10);
        }

        @Override // androidx.lifecycle.InterfaceC2910h
        public /* bridge */ /* synthetic */ void onStop(C c10) {
            super.onStop(c10);
        }
    };
    private static D handler = new EmojiProvider$special$$inlined$CoroutineExceptionHandler$1(D.a.f13561a);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000[\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001(\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ)\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0015\u001a\n \u0014*\u0004\u0018\u00010\u00130\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u00138\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0016R\u0014\u0010\u001e\u001a\u00020\u00138\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0016R\u0016\u0010\u001f\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u0018R\u0016\u0010 \u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u001c\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00100\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010)\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006."}, d2 = {"Lcom/apple/android/music/data/emoji/EmojiProvider$Companion;", "", "<init>", "()V", "Landroidx/lifecycle/C;", "lifecycleOwner", "Lcom/apple/android/music/data/emoji/repository/EmojiRepository;", "emojiRepository", "", "initialize", "(Landroidx/lifecycle/C;Lcom/apple/android/music/data/emoji/repository/EmojiRepository;)V", "Landroid/content/Context;", "context", "init", "(Landroid/content/Context;Landroidx/lifecycle/C;Lcom/apple/android/music/data/emoji/repository/EmojiRepository;)V", "Landroidx/lifecycle/H;", "", "getProviderStatus", "()Landroidx/lifecycle/H;", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "PROVIDER_NOT_READY", "I", "PROVIDER_IN_PROGRESS", "PROVIDER_READY", "PROVIDER_ON_FAILURE_RETRY", "PROVIDER_FAILED", "QUERY_AND", "QUERY_OR", "retryInitializationCount", "providerLifecycleOwner", "Landroidx/lifecycle/C;", "Landroidx/lifecycle/MutableLiveData;", "providerStatus", "Landroidx/lifecycle/MutableLiveData;", "LNj/G;", "scope", "LNj/G;", "com/apple/android/music/data/emoji/EmojiProvider$Companion$emojiLifeCycleObserver$1", "emojiLifeCycleObserver", "Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$emojiLifeCycleObserver$1;", "LNj/D;", "handler", "LNj/D;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void init$default(Companion companion, Context context, C c10, EmojiRepository emojiRepository, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                emojiRepository = new EmojiRepositoryImpl(context, null, 2, 0 == true ? 1 : 0);
            }
            companion.init(context, c10, emojiRepository);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void init$lambda$0(EmojiRepository emojiRepository, Integer num) {
            if (EmojiProvider.retryInitializationCount >= 3 && (num == null || num.intValue() != 4)) {
                String unused = EmojiProvider.TAG;
                EmojiProvider.providerStatus.postValue(4);
                return;
            }
            if ((num != null && num.intValue() == 0) || (num != null && num.intValue() == 3)) {
                EmojiProvider.retryInitializationCount++;
                Companion companion = EmojiProvider.INSTANCE;
                C c10 = EmojiProvider.providerLifecycleOwner;
                if (c10 != null) {
                    companion.initialize(c10, emojiRepository);
                } else {
                    l.m("providerLifecycleOwner");
                    throw null;
                }
            }
        }

        private final void initialize(C lifecycleOwner, EmojiRepository emojiRepository) {
            EmojiProvider.providerStatus.postValue(1);
            lifecycleOwner.getLifecycle().a(EmojiProvider.emojiLifeCycleObserver);
            EmojiProvider.scope = a.g(lifecycleOwner);
            G g10 = EmojiProvider.scope;
            if (g10 != null) {
                c cVar = Y.f13596a;
                C1699g.c(g10, b.f26480b.plus(EmojiProvider.handler), null, new EmojiProvider$Companion$initialize$1(emojiRepository, null), 2);
            }
        }

        public final androidx.lifecycle.H<Integer> getProviderStatus() {
            return EmojiProvider.providerStatus;
        }

        public final void init(Context context, C lifecycleOwner) {
            l.g(context, "context");
            l.g(lifecycleOwner, "lifecycleOwner");
            init$default(this, context, lifecycleOwner, null, 4, null);
        }

        private Companion() {
        }

        public final void init(Context context, C lifecycleOwner, EmojiRepository emojiRepository) {
            l.g(context, "context");
            l.g(lifecycleOwner, "lifecycleOwner");
            l.g(emojiRepository, "emojiRepository");
            EmojiProvider.providerLifecycleOwner = lifecycleOwner;
            androidx.lifecycle.H<Integer> providerStatus = getProviderStatus();
            C c10 = EmojiProvider.providerLifecycleOwner;
            if (c10 != null) {
                providerStatus.observe(c10, new com.apple.android.music.commerce.activities.l(emojiRepository, 1));
            } else {
                l.m("providerLifecycleOwner");
                throw null;
            }
        }
    }

    public EmojiProvider(EmojiRepository emojiRepository) {
        l.g(emojiRepository, "emojiRepository");
        this.emojiRepository = emojiRepository;
    }

    public static /* synthetic */ InterfaceC1832g getEmojis$default(EmojiProvider emojiProvider, String[] strArr, Integer[] numArr, Integer[] numArr2, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            strArr = new String[0];
        }
        if ((i10 & 2) != 0) {
            numArr = new Integer[0];
        }
        if ((i10 & 4) != 0) {
            numArr2 = new Integer[0];
        }
        if ((i10 & 8) != 0) {
            str = QUERY_OR;
        }
        return emojiProvider.getEmojis(strArr, numArr, numArr2, str);
    }

    public static /* synthetic */ InterfaceC1832g getGroups$default(EmojiProvider emojiProvider, String[] strArr, Integer[] numArr, boolean z10, boolean z11, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            strArr = new String[0];
        }
        if ((i10 & 2) != 0) {
            numArr = new Integer[0];
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        if ((i10 & 8) != 0) {
            z11 = false;
        }
        if ((i10 & 16) != 0) {
            str = QUERY_OR;
        }
        String str2 = str;
        return emojiProvider.getGroups(strArr, numArr, z10, z11, str2);
    }

    public static final androidx.lifecycle.H<Integer> getProviderStatus() {
        return INSTANCE.getProviderStatus();
    }

    public static /* synthetic */ InterfaceC1832g getSubGroups$default(EmojiProvider emojiProvider, String[] strArr, Integer[] numArr, Integer[] numArr2, boolean z10, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            strArr = new String[0];
        }
        if ((i10 & 2) != 0) {
            numArr = new Integer[0];
        }
        if ((i10 & 4) != 0) {
            numArr2 = new Integer[0];
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        if ((i10 & 16) != 0) {
            str = QUERY_OR;
        }
        String str2 = str;
        return emojiProvider.getSubGroups(strArr, numArr, numArr2, z10, str2);
    }

    public static final void init(Context context, C c10) {
        INSTANCE.init(context, c10);
    }

    public final InterfaceC1832g<EmojiResult> getEmojis(String[] names, Integer[] subGroupIds, Integer[] groupIds, String combination) {
        l.g(names, "names");
        l.g(subGroupIds, "subGroupIds");
        l.g(groupIds, "groupIds");
        l.g(combination, "combination");
        return this.emojiRepository.getEmojis(names, groupIds, subGroupIds, combination);
    }

    public final InterfaceC1832g<EmojiResult> getGroups(String[] names, Integer[] groupIds, boolean withSubGroups, boolean withEmojis, String combination) {
        l.g(names, "names");
        l.g(groupIds, "groupIds");
        l.g(combination, "combination");
        return this.emojiRepository.getEmojiGroups(names, groupIds, withSubGroups, withEmojis, combination);
    }

    public final InterfaceC1832g<EmojiResult> getRecentlyUsed() {
        return this.emojiRepository.getRecentlyUsed();
    }

    public final InterfaceC1832g<EmojiResult> getSubGroups(String[] names, Integer[] subGroupIds, Integer[] groupIds, boolean withEmojis, String combination) {
        l.g(names, "names");
        l.g(subGroupIds, "subGroupIds");
        l.g(groupIds, "groupIds");
        l.g(combination, "combination");
        return this.emojiRepository.getEmojiSubGroups(names, groupIds, subGroupIds, withEmojis, combination);
    }

    public final void saveEmojiAsRecentlyUsed(String codePoint) {
        l.g(codePoint, "codePoint");
        this.emojiRepository.insertRecentlyUsed(codePoint);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EmojiProvider(Context context) {
        this(new EmojiRepositoryImpl(context, null, 2, 0 == true ? 1 : 0));
        l.g(context, "context");
    }

    public static final void init(Context context, C c10, EmojiRepository emojiRepository) {
        INSTANCE.init(context, c10, emojiRepository);
    }
}
