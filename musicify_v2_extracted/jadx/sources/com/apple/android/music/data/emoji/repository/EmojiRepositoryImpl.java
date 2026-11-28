package com.apple.android.music.data.emoji.repository;

import Gj.q;
import M5.B;
import M5.C1645e;
import M5.EnumC1649i;
import M5.s;
import N5.Z;
import Nj.C1699g;
import Nj.G;
import Nj.H;
import Nj.Y;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.m0;
import Uj.C2505d;
import Xj.b;
import android.content.Context;
import androidx.work.impl.utils.h;
import com.apple.android.music.data.emoji.db.EmojiDatabase;
import com.apple.android.music.data.emoji.db.dao.EmojiDao;
import com.apple.android.music.data.emoji.providermodel.EmojiResult;
import com.apple.android.music.data.emoji.remote.EmojiCollector;
import com.apple.android.music.data.emoji.remote.model.EmojiWebResult;
import com.apple.android.music.data.emoji.worker.EmojiWebCollectorWorker;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.v;
import p129fi.a;
import p150gi.c;
import p150gi.e;
import p150gi.i;
import p202ja.C5107c;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010JI\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJO\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00112\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJG\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00112\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u0017\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\bH\u0096@¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\n2\u0006\u0010#\u001a\u00020\rH\u0016¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0016¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\bH\u0096@¢\u0006\u0004\b(\u0010\"J\u0018\u0010)\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b)\u0010\fJ\u000f\u0010*\u001a\u00020\nH\u0016¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010-R\u001c\u0010/\u001a\n .*\u0004\u0018\u00010\r0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00104\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00066"}, d2 = {"Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;", "Lcom/apple/android/music/data/emoji/repository/EmojiRepository;", "Landroid/content/Context;", "context", "Lcom/apple/android/music/data/emoji/remote/EmojiCollector;", "emojiCollector", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/data/emoji/remote/EmojiCollector;)V", "", "fromLocalAsset", "", "fetchEmoji", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "query", "sanitizeQuery", "(Ljava/lang/String;)Ljava/lang/String;", "", "names", "", "groupIds", "withSubGroups", "withEmojis", "combination", "LQj/g;", "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;", "getEmojiGroups", "([Ljava/lang/String;[Ljava/lang/Integer;ZZLjava/lang/String;)LQj/g;", "subGroupIds", "getEmojiSubGroups", "([Ljava/lang/String;[Ljava/lang/Integer;[Ljava/lang/Integer;ZLjava/lang/String;)LQj/g;", "getEmojis", "([Ljava/lang/String;[Ljava/lang/Integer;[Ljava/lang/Integer;Ljava/lang/String;)LQj/g;", "isLastEmojiFetchComplete", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "codePoint", "insertRecentlyUsed", "(Ljava/lang/String;)V", "getRecentlyUsed", "()LQj/g;", "isEmojiAvailableLocally", "importEmojis", "ensureEmojiWorkerIsRunning", "()V", "Landroid/content/Context;", "Lcom/apple/android/music/data/emoji/remote/EmojiCollector;", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isFetchingRemoteEmoji", "Ljava/util/concurrent/atomic/AtomicBoolean;", "retryFetchEmojiCount", "I", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiRepositoryImpl implements EmojiRepository {
    public static final int $stable = 8;
    private final String TAG;
    private final Context context;
    private final EmojiCollector emojiCollector;
    private AtomicBoolean isFetchingRemoteEmoji;
    private int retryFetchEmojiCount;

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$fetchEmoji$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl", f = "EmojiRepositoryImpl.kt", l = {BR.moduleFcKind, 368, BR.seekBarHorizontalPadding}, m = "fetchEmoji")
    public static final class AnonymousClass1 extends c {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EmojiRepositoryImpl.this.fetchEmoji(false, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiGroups$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LQj/h;", "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;", "", "<anonymous>", "(LQj/h;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiGroups$1", f = "EmojiRepositoryImpl.kt", l = {41, 43, 46, 48, 51, 54, 61}, m = "invokeSuspend")
    public static final class C35741 extends i implements p<InterfaceC1833h<? super EmojiResult>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $combination;
        final /* synthetic */ boolean $withEmojis;
        final /* synthetic */ boolean $withSubGroups;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C35741(boolean z10, boolean z11, String str, Continuation<? super C35741> continuation) {
            super(2, continuation);
            this.$withSubGroups = z10;
            this.$withEmojis = z11;
            this.$combination = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C35741 c35741 = EmojiRepositoryImpl.this.new C35741(this.$withSubGroups, this.$withEmojis, this.$combination, continuation);
            c35741.L$0 = obj;
            return c35741;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super EmojiResult> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((C35741) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:50:0x01dd  */
        /* JADX WARN: Code duplicated, block: B:53:0x0211  */
        /* JADX WARN: Code duplicated, block: B:56:0x0222  */
        /* JADX WARN: Code duplicated, block: B:57:0x0225  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0173 -> B:40:0x0178). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x0248 -> B:41:0x017a). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x0251 -> B:62:0x024e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 620
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C35741.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiGroups$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LQj/h;", "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;", "", "<anonymous>", "(LQj/h;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiGroups$2", f = "EmojiRepositoryImpl.kt", l = {71, 73, 76, 78, 81, 84, 90}, m = "invokeSuspend")
    public static final class C35752 extends i implements p<InterfaceC1833h<? super EmojiResult>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $combination;
        final /* synthetic */ List<Integer> $filteredGroupIds;
        final /* synthetic */ List<String> $filteredGroupNames;
        final /* synthetic */ boolean $withEmojis;
        final /* synthetic */ boolean $withSubGroups;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C35752(List<String> list, List<Integer> list2, String str, boolean z10, boolean z11, Continuation<? super C35752> continuation) {
            super(2, continuation);
            this.$filteredGroupNames = list;
            this.$filteredGroupIds = list2;
            this.$combination = str;
            this.$withSubGroups = z10;
            this.$withEmojis = z11;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C35752 c35752 = EmojiRepositoryImpl.this.new C35752(this.$filteredGroupNames, this.$filteredGroupIds, this.$combination, this.$withSubGroups, this.$withEmojis, continuation);
            c35752.L$0 = obj;
            return c35752;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super EmojiResult> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((C35752) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:50:0x01e3  */
        /* JADX WARN: Code duplicated, block: B:53:0x0217  */
        /* JADX WARN: Code duplicated, block: B:56:0x0228  */
        /* JADX WARN: Code duplicated, block: B:57:0x022b  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0179 -> B:40:0x017e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x024e -> B:41:0x0180). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x0257 -> B:62:0x0254). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 626
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C35752.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiGroups$3, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LQj/h;", "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;", "", "<anonymous>", "(LQj/h;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiGroups$3", f = "EmojiRepositoryImpl.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends i implements p<InterfaceC1833h<? super EmojiResult>, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super EmojiResult> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiSubGroups$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LQj/h;", "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;", "", "<anonymous>", "(LQj/h;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiSubGroups$1", f = "EmojiRepositoryImpl.kt", l = {120, 122, 125, 128, 135}, m = "invokeSuspend")
    public static final class C35761 extends i implements p<InterfaceC1833h<? super EmojiResult>, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $withEmojis;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C35761(boolean z10, Continuation<? super C35761> continuation) {
            super(2, continuation);
            this.$withEmojis = z10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C35761 c35761 = EmojiRepositoryImpl.this.new C35761(this.$withEmojis, continuation);
            c35761.L$0 = obj;
            return c35761;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super EmojiResult> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((C35761) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:36:0x013b  */
        /* JADX WARN: Code duplicated, block: B:39:0x016c  */
        /* JADX WARN: Code duplicated, block: B:42:0x017d  */
        /* JADX WARN: Code duplicated, block: B:43:0x0180  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x019e -> B:10:0x0028). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instruction units count: 421
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C35761.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiSubGroups$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LQj/h;", "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;", "", "<anonymous>", "(LQj/h;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiSubGroups$2", f = "EmojiRepositoryImpl.kt", l = {143, BR.footerAction, BR.foregroundDrawable, BR.genre, BR.hasProfile}, m = "invokeSuspend")
    public static final class C35772 extends i implements p<InterfaceC1833h<? super EmojiResult>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $combination;
        final /* synthetic */ List<Integer> $filteredGroupIds;
        final /* synthetic */ List<Integer> $filteredSubGroupIds;
        final /* synthetic */ List<String> $filteredSubGroupNames;
        final /* synthetic */ boolean $withEmojis;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C35772(List<String> list, List<Integer> list2, List<Integer> list3, String str, boolean z10, Continuation<? super C35772> continuation) {
            super(2, continuation);
            this.$filteredSubGroupNames = list;
            this.$filteredGroupIds = list2;
            this.$filteredSubGroupIds = list3;
            this.$combination = str;
            this.$withEmojis = z10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C35772 c35772 = EmojiRepositoryImpl.this.new C35772(this.$filteredSubGroupNames, this.$filteredGroupIds, this.$filteredSubGroupIds, this.$combination, this.$withEmojis, continuation);
            c35772.L$0 = obj;
            return c35772;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super EmojiResult> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((C35772) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:37:0x014a  */
        /* JADX WARN: Code duplicated, block: B:40:0x017b  */
        /* JADX WARN: Code duplicated, block: B:43:0x018c  */
        /* JADX WARN: Code duplicated, block: B:44:0x018f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x01ad -> B:10:0x0028). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instruction units count: 436
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C35772.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojis$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LQj/h;", "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;", "", "<anonymous>", "(LQj/h;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojis$1", f = "EmojiRepositoryImpl.kt", l = {BR.horizontalMargin, BR.horizontalPadding, BR.icon, BR.imageHeight}, m = "invokeSuspend")
    public static final class C35781 extends i implements p<InterfaceC1833h<? super EmojiResult>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        public C35781(Continuation<? super C35781> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C35781 c35781 = EmojiRepositoryImpl.this.new C35781(continuation);
            c35781.L$0 = obj;
            return c35781;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super EmojiResult> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((C35781) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x00aa  */
        /* JADX WARN: Code duplicated, block: B:28:0x00d5  */
        /* JADX WARN: Code duplicated, block: B:31:0x00e5  */
        /* JADX WARN: Code duplicated, block: B:34:0x00fa  */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 256
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C35781.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojis$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LQj/h;", "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;", "", "<anonymous>", "(LQj/h;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojis$2", f = "EmojiRepositoryImpl.kt", l = {BR.impressionIds, BR.includedLayoutMargins, BR.initials, BR.inviter_email_id}, m = "invokeSuspend")
    public static final class C35792 extends i implements p<InterfaceC1833h<? super EmojiResult>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $combination;
        final /* synthetic */ List<String> $filteredEmojiNames;
        final /* synthetic */ List<Integer> $filteredGroupIds;
        final /* synthetic */ List<Integer> $filteredSubGroupIds;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C35792(List<String> list, List<Integer> list2, List<Integer> list3, String str, Continuation<? super C35792> continuation) {
            super(2, continuation);
            this.$filteredEmojiNames = list;
            this.$filteredGroupIds = list2;
            this.$filteredSubGroupIds = list3;
            this.$combination = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C35792 c35792 = EmojiRepositoryImpl.this.new C35792(this.$filteredEmojiNames, this.$filteredGroupIds, this.$filteredSubGroupIds, this.$combination, continuation);
            c35792.L$0 = obj;
            return c35792;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super EmojiResult> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((C35792) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x00ba A[PHI: r0 r1 r2
          0x00ba: PHI (r0v11 com.apple.android.music.data.emoji.providermodel.EmojiResult) = 
          (r0v9 com.apple.android.music.data.emoji.providermodel.EmojiResult)
          (r0v10 com.apple.android.music.data.emoji.providermodel.EmojiResult)
          (r0v10 com.apple.android.music.data.emoji.providermodel.EmojiResult)
          (r0v24 com.apple.android.music.data.emoji.providermodel.EmojiResult)
         binds: [B:22:0x00b6, B:29:0x00f4, B:31:0x0108, B:8:0x0014] A[DONT_GENERATE, DONT_INLINE]
          0x00ba: PHI (r1v6 java.util.Iterator) = (r1v4 java.util.Iterator), (r1v5 java.util.Iterator), (r1v5 java.util.Iterator), (r1v14 java.util.Iterator) binds: [B:22:0x00b6, B:29:0x00f4, B:31:0x0108, B:8:0x0014] A[DONT_GENERATE, DONT_INLINE]
          0x00ba: PHI (r2v8 Qj.h) = (r2v6 Qj.h), (r2v7 Qj.h), (r2v7 Qj.h), (r2v16 Qj.h) binds: [B:22:0x00b6, B:29:0x00f4, B:31:0x0108, B:8:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:25:0x00c0  */
        /* JADX WARN: Code duplicated, block: B:28:0x00eb A[PHI: r0 r1 r2 r3 r4
          0x00eb: PHI (r0v10 com.apple.android.music.data.emoji.providermodel.EmojiResult) = 
          (r0v11 com.apple.android.music.data.emoji.providermodel.EmojiResult)
          (r0v20 com.apple.android.music.data.emoji.providermodel.EmojiResult)
         binds: [B:26:0x00e8, B:11:0x0032] A[DONT_GENERATE, DONT_INLINE]
          0x00eb: PHI (r1v5 java.util.Iterator) = (r1v6 java.util.Iterator), (r1v10 java.util.Iterator) binds: [B:26:0x00e8, B:11:0x0032] A[DONT_GENERATE, DONT_INLINE]
          0x00eb: PHI (r2v7 Qj.h) = (r2v8 Qj.h), (r2v14 Qj.h) binds: [B:26:0x00e8, B:11:0x0032] A[DONT_GENERATE, DONT_INLINE]
          0x00eb: PHI (r3v2 com.apple.android.music.data.emoji.db.entities.Emoji) = 
          (r3v7 com.apple.android.music.data.emoji.db.entities.Emoji)
          (r3v10 com.apple.android.music.data.emoji.db.entities.Emoji)
         binds: [B:26:0x00e8, B:11:0x0032] A[DONT_GENERATE, DONT_INLINE]
          0x00eb: PHI (r4v2 java.lang.Object) = (r4v7 java.lang.Object), (r4v9 java.lang.Object) binds: [B:26:0x00e8, B:11:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:30:0x00f6  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00f4 -> B:23:0x00ba). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0108 -> B:23:0x00ba). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instruction units count: 270
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C35792.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getRecentlyUsed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LQj/h;", "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;", "", "<anonymous>", "(LQj/h;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getRecentlyUsed$1", f = "EmojiRepositoryImpl.kt", l = {BR.isProfileEditMode, BR.isSeeAllInvisible, BR.isShowOffYourPlaylistMode, 256, BR.isTabletPortrait}, m = "invokeSuspend")
    public static final class C35801 extends i implements p<InterfaceC1833h<? super EmojiResult>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        public C35801(Continuation<? super C35801> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C35801 c35801 = EmojiRepositoryImpl.this.new C35801(continuation);
            c35801.L$0 = obj;
            return c35801;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super EmojiResult> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((C35801) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x00e4  */
        /* JADX WARN: Code duplicated, block: B:35:0x010f  */
        /* JADX WARN: Code duplicated, block: B:38:0x011f  */
        /* JADX WARN: Code duplicated, block: B:41:0x0134  */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 314
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C35801.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$importEmojis$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl", f = "EmojiRepositoryImpl.kt", l = {BR.maskCornerRadiusBottom, BR.maskCornerRadiusTop}, m = "importEmojis")
    public static final class C35811 extends c {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C35811(Continuation<? super C35811> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EmojiRepositoryImpl.this.importEmojis(false, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$insertRecentlyUsed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$insertRecentlyUsed$1", f = "EmojiRepositoryImpl.kt", l = {BR.isFirst, BR.isGreyedOut, BR.isInitialized, BR.isLyricRtl, 240}, m = "invokeSuspend")
    public static final class C35821 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $codePoint;
        long J$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C35821(String str, Continuation<? super C35821> continuation) {
            super(2, continuation);
            this.$codePoint = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EmojiRepositoryImpl.this.new C35821(this.$codePoint, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C35821) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:36:0x00e8  */
        /* JADX WARN: Code duplicated, block: B:40:0x0107  */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0091, code lost:
        
            if (r2 == r1) goto L42;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x00ce, code lost:
        
            if (r2 == r1) goto L42;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0100, code lost:
        
            if (r2.deleteEarliestUsed(r16) == r1) goto L42;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x012e, code lost:
        
            if (r2.insert(r10, r16) == r1) goto L42;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0100 -> B:39:0x0103). Please report as a decompilation issue!!! */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
                Method dump skipped, instruction units count: 308
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C35821.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$isEmojiAvailableLocally$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl", f = "EmojiRepositoryImpl.kt", l = {BR.labelColor}, m = "isEmojiAvailableLocally")
    public static final class C35831 extends c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C35831(Continuation<? super C35831> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EmojiRepositoryImpl.this.isEmojiAvailableLocally(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$isLastEmojiFetchComplete$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl", f = "EmojiRepositoryImpl.kt", l = {BR.isCloudIdUniversal}, m = "isLastEmojiFetchComplete")
    public static final class C35841 extends c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C35841(Continuation<? super C35841> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EmojiRepositoryImpl.this.isLastEmojiFetchComplete(this);
        }
    }

    public EmojiRepositoryImpl(Context context, EmojiCollector emojiCollector) {
        l.g(context, "context");
        l.g(emojiCollector, "emojiCollector");
        this.context = context;
        this.emojiCollector = emojiCollector;
        this.TAG = "EmojiRepositoryImpl";
        this.isFetchingRemoteEmoji = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0064, code lost:
    
        if (r8 == r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007c, code lost:
    
        if (r8.fetchEmoji(r9, r0) == r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0098, code lost:
    
        if (r8.importEmojis(true, r0) == r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x009a, code lost:
    
        return r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetchEmoji(boolean r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r10
            com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$fetchEmoji$1 r0 = (com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$fetchEmoji$1 r0 = new com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$fetchEmoji$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L42
            if (r2 == r5) goto L36
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            goto L32
        L2a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L32:
            p020ai.r.b(r10)
            goto La4
        L36:
            boolean r9 = r0.Z$0
            java.lang.Object r8 = r0.L$0
            com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r8 = (com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl) r8
            p020ai.r.b(r10)     // Catch: java.lang.Exception -> L40 java.util.concurrent.CancellationException -> La7
            goto La4
        L40:
            r10 = move-exception
            goto L67
        L42:
            p020ai.r.b(r10)
            java.util.HashMap r10 = new java.util.HashMap
            r10.<init>()
            kotlin.jvm.internal.B r2 = new kotlin.jvm.internal.B
            r2.<init>()
            com.apple.android.music.data.emoji.remote.EmojiCollector r6 = r8.emojiCollector     // Catch: java.lang.Exception -> L40 java.util.concurrent.CancellationException -> La7
            Qj.g r6 = r6.fetchData(r9)     // Catch: java.lang.Exception -> L40 java.util.concurrent.CancellationException -> La7
            com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$fetchEmoji$2 r7 = new com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$fetchEmoji$2     // Catch: java.lang.Exception -> L40 java.util.concurrent.CancellationException -> La7
            r7.<init>(r2, r8, r10)     // Catch: java.lang.Exception -> L40 java.util.concurrent.CancellationException -> La7
            r0.L$0 = r8     // Catch: java.lang.Exception -> L40 java.util.concurrent.CancellationException -> La7
            r0.Z$0 = r9     // Catch: java.lang.Exception -> L40 java.util.concurrent.CancellationException -> La7
            r0.label = r5     // Catch: java.lang.Exception -> L40 java.util.concurrent.CancellationException -> La7
            java.lang.Object r8 = r6.collect(r7, r0)     // Catch: java.lang.Exception -> L40 java.util.concurrent.CancellationException -> La7
            if (r8 != r1) goto La4
            goto L9a
        L67:
            java.lang.String r2 = r8.TAG
            r10.getMessage()
            int r10 = r8.retryFetchEmojiCount
            r2 = 0
            if (r10 >= r4) goto L7f
            int r10 = r10 + r5
            r8.retryFetchEmojiCount = r10
            r0.L$0 = r2
            r0.label = r4
            java.lang.Object r8 = r8.fetchEmoji(r9, r0)
            if (r8 != r1) goto La4
            goto L9a
        L7f:
            java.lang.String r10 = r8.TAG
            if (r9 != 0) goto L9b
            com.apple.android.music.data.emoji.db.EmojiDatabase$Companion r9 = com.apple.android.music.data.emoji.db.EmojiDatabase.INSTANCE
            android.content.Context r10 = r8.context
            r9.recreateDatabase(r10)
            java.util.concurrent.atomic.AtomicBoolean r9 = r8.isFetchingRemoteEmoji
            r10 = 0
            r9.compareAndSet(r5, r10)
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r8 = r8.importEmojis(r5, r0)
            if (r8 != r1) goto La4
        L9a:
            return r1
        L9b:
            java.lang.String r8 = "fetching emojis() crashed while loading from local asset."
            int r8 = android.util.Log.d(r10, r8)
            Nj.K.c(r8)
        La4:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        La7:
            r8 = move-exception
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.fetchEmoji(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final String sanitizeQuery(String query) {
        if (query == null) {
            return "";
        }
        q option = q.LITERAL;
        l.g(option, "option");
        int iA = option.a();
        if ((iA & 2) != 0) {
            iA |= 64;
        }
        Pattern patternCompile = Pattern.compile("\"", iA);
        l.f(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(query).replaceAll("\"\"");
        l.f(strReplaceAll, "replaceAll(...)");
        String lowerCase = ("\"*" + strReplaceAll + "*\"").toLowerCase(Locale.ROOT);
        l.f(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @Override // com.apple.android.music.data.emoji.repository.EmojiRepository
    public void ensureEmojiWorkerIsRunning() {
        s sVar = s.NOT_REQUIRED;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        s networkType = s.CONNECTED;
        l.g(networkType, "networkType");
        C1645e c1645e = new C1645e(new h(null), networkType, false, false, false, false, -1L, -1L, v.R0(linkedHashSet));
        EmojiWebCollectorWorker.Companion companion = EmojiWebCollectorWorker.Companion;
        B.a aVar = new B.a(EmojiWebCollectorWorker.class, companion.getREPEAT_DOWNLOAD_DAYS(), TimeUnit.DAYS);
        aVar.f12244b.f22178j = c1645e;
        B bA = aVar.a();
        Context context = this.context;
        l.g(context, "context");
        Z zF = Z.f(context);
        l.f(zF, "getInstance(...)");
        zF.d(companion.getTAG(), EnumC1649i.KEEP, bA);
    }

    @Override // com.apple.android.music.data.emoji.repository.EmojiRepository
    public InterfaceC1832g<EmojiResult> getEmojiGroups(String[] names, Integer[] groupIds, boolean withSubGroups, boolean withEmojis, String combination) {
        l.g(names, "names");
        l.g(groupIds, "groupIds");
        l.g(combination, "combination");
        ArrayList arrayList = new ArrayList();
        for (Integer num : groupIds) {
            if (num.intValue() != 0) {
                arrayList.add(num);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (String str : names) {
            if (str.length() > 0) {
                arrayList2.add(str);
            }
        }
        ArrayList arrayList3 = new ArrayList(p042bi.p.A(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(sanitizeQuery((String) it.next()));
        }
        l.f(Arrays.toString(arrayList3.toArray(new String[0])), "toString(...)");
        l.f(Arrays.toString(arrayList.toArray(new Integer[0])), "toString(...)");
        if (arrayList3.isEmpty() && arrayList.isEmpty()) {
            return new m0(new C35741(withSubGroups, withEmojis, combination, null));
        }
        return (arrayList3.isEmpty() && arrayList.isEmpty()) ? new m0(new AnonymousClass3(null)) : new m0(new C35752(arrayList3, arrayList, combination, withSubGroups, withEmojis, null));
    }

    @Override // com.apple.android.music.data.emoji.repository.EmojiRepository
    public InterfaceC1832g<EmojiResult> getEmojiSubGroups(String[] names, Integer[] groupIds, Integer[] subGroupIds, boolean withEmojis, String combination) {
        l.g(names, "names");
        l.g(groupIds, "groupIds");
        l.g(subGroupIds, "subGroupIds");
        l.g(combination, "combination");
        ArrayList arrayList = new ArrayList();
        for (Integer num : groupIds) {
            if (num.intValue() != 0) {
                arrayList.add(num);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Integer num2 : subGroupIds) {
            if (num2.intValue() != 0) {
                arrayList2.add(num2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (String str : names) {
            if (str.length() > 0) {
                arrayList3.add(str);
            }
        }
        ArrayList arrayList4 = new ArrayList(p042bi.p.A(arrayList3, 10));
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            arrayList4.add(sanitizeQuery((String) it.next()));
        }
        l.f(Arrays.toString(arrayList4.toArray(new String[0])), "toString(...)");
        l.f(Arrays.toString(arrayList.toArray(new Integer[0])), "toString(...)");
        l.f(Arrays.toString(arrayList2.toArray(new Integer[0])), "toString(...)");
        return (arrayList4.isEmpty() && arrayList.isEmpty() && arrayList2.isEmpty()) ? new m0(new C35761(withEmojis, null)) : new m0(new C35772(arrayList4, arrayList, arrayList2, combination, withEmojis, null));
    }

    @Override // com.apple.android.music.data.emoji.repository.EmojiRepository
    public InterfaceC1832g<EmojiResult> getEmojis(String[] names, Integer[] groupIds, Integer[] subGroupIds, String combination) {
        l.g(names, "names");
        l.g(groupIds, "groupIds");
        l.g(subGroupIds, "subGroupIds");
        l.g(combination, "combination");
        ArrayList arrayList = new ArrayList();
        for (Integer num : groupIds) {
            if (num.intValue() != 0) {
                arrayList.add(num);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Integer num2 : subGroupIds) {
            if (num2.intValue() != 0) {
                arrayList2.add(num2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (String str : names) {
            if (str.length() > 0) {
                arrayList3.add(str);
            }
        }
        ArrayList arrayList4 = new ArrayList(p042bi.p.A(arrayList3, 10));
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            arrayList4.add(sanitizeQuery((String) it.next()));
        }
        return (arrayList4.isEmpty() && arrayList.isEmpty() && arrayList2.isEmpty()) ? new m0(new C35781(null)) : new m0(new C35792(arrayList4, arrayList, arrayList2, combination, null));
    }

    @Override // com.apple.android.music.data.emoji.repository.EmojiRepository
    public InterfaceC1832g<EmojiResult> getRecentlyUsed() {
        return new m0(new C35801(null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007a, code lost:
    
        if (r7.fetchEmoji(r8, r0) == r1) goto L35;
     */
    @Override // com.apple.android.music.data.emoji.repository.EmojiRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object importEmojis(boolean r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C35811
            if (r0 == 0) goto L13
            r0 = r9
            com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$importEmojis$1 r0 = (com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C35811) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$importEmojis$1 r0 = new com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$importEmojis$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L43
            if (r2 == r5) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r7 = r0.L$0
            com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r7 = (com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl) r7
            p020ai.r.b(r9)     // Catch: java.lang.Throwable -> L2f
            goto L7d
        L2f:
            r8 = move-exception
            goto L85
        L31:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L39:
            boolean r8 = r0.Z$0
            java.lang.Object r7 = r0.L$0
            com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r7 = (com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl) r7
            p020ai.r.b(r9)     // Catch: java.lang.Throwable -> L2f
            goto L72
        L43:
            p020ai.r.b(r9)
            java.util.concurrent.atomic.AtomicBoolean r9 = r7.isFetchingRemoteEmoji
            boolean r9 = r9.getAndSet(r5)
            if (r9 == 0) goto L51
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L51:
            r7.retryFetchEmojiCount = r4
            ja.c r9 = p202ja.C5107c.f60731a     // Catch: java.lang.Throwable -> L2f
            r0.L$0 = r7     // Catch: java.lang.Throwable -> L2f
            r0.Z$0 = r8     // Catch: java.lang.Throwable -> L2f
            r0.label = r5     // Catch: java.lang.Throwable -> L2f
            r9.getClass()     // Catch: java.lang.Throwable -> L2f
            ja.E0 r9 = p202ja.C5107c.f()     // Catch: java.lang.Throwable -> L2f
            java.lang.Boolean r2 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L2f
            O2.e$a<java.lang.Boolean> r6 = p202ja.C5107c.f60722R     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r9 = r9.g(r6, r2, r0)     // Catch: java.lang.Throwable -> L2f
            if (r9 != r1) goto L6d
            goto L6f
        L6d:
            kotlin.Unit r9 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2f
        L6f:
            if (r9 != r1) goto L72
            goto L7c
        L72:
            r0.L$0 = r7     // Catch: java.lang.Throwable -> L2f
            r0.label = r3     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r8 = r7.fetchEmoji(r8, r0)     // Catch: java.lang.Throwable -> L2f
            if (r8 != r1) goto L7d
        L7c:
            return r1
        L7d:
            java.util.concurrent.atomic.AtomicBoolean r7 = r7.isFetchingRemoteEmoji
            r7.compareAndSet(r5, r4)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L85:
            java.util.concurrent.atomic.AtomicBoolean r7 = r7.isFetchingRemoteEmoji
            r7.compareAndSet(r5, r4)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.importEmojis(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.apple.android.music.data.emoji.repository.EmojiRepository
    public void insertRecentlyUsed(String codePoint) {
        l.g(codePoint, "codePoint");
        C2505d c2505dA = H.a(Gj.p.c());
        Xj.c cVar = Y.f13596a;
        C1699g.c(c2505dA, b.f26480b, null, new C35821(codePoint, null), 2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.android.music.data.emoji.repository.EmojiRepository
    public Object isEmojiAvailableLocally(Continuation<? super Boolean> continuation) {
        C35831 c35831;
        if (continuation instanceof C35831) {
            c35831 = (C35831) continuation;
            int i10 = c35831.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c35831.label = i10 - Integer.MIN_VALUE;
            } else {
                c35831 = new C35831(continuation);
            }
        } else {
            c35831 = new C35831(continuation);
        }
        Object size = c35831.result;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = c35831.label;
        if (i11 == 0) {
            r.b(size);
            EmojiDao emojiDao = EmojiDatabase.INSTANCE.get(this.context).emojiDao();
            c35831.L$0 = this;
            c35831.label = 1;
            size = emojiDao.size(c35831);
            if (size == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (EmojiRepositoryImpl) c35831.L$0;
            r.b(size);
        }
        boolean z10 = ((Number) size).longValue() > 0;
        String str = this.TAG;
        return Boolean.valueOf(z10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.android.music.data.emoji.repository.EmojiRepository
    public Object isLastEmojiFetchComplete(Continuation<? super Boolean> continuation) {
        C35841 c35841;
        if (continuation instanceof C35841) {
            c35841 = (C35841) continuation;
            int i10 = c35841.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c35841.label = i10 - Integer.MIN_VALUE;
            } else {
                c35841 = new C35841(continuation);
            }
        } else {
            c35841 = new C35841(continuation);
        }
        Object objF = c35841.result;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = c35841.label;
        boolean zBooleanValue = false;
        try {
            if (i11 == 0) {
                r.b(objF);
                C5107c c5107c = C5107c.f60731a;
                c35841.L$0 = this;
                c35841.label = 1;
                c5107c.getClass();
                objF = C5107c.f().f(C5107c.f60722R, c35841);
                if (objF == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = (EmojiRepositoryImpl) c35841.L$0;
                r.b(objF);
            }
            Boolean bool = (Boolean) objF;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            }
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception unused) {
            String str = this.TAG;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public /* synthetic */ EmojiRepositoryImpl(Context context, EmojiCollector emojiCollector, int i10, C5263g c5263g) {
        this(context, (i10 & 2) != 0 ? new EmojiCollector(context) : emojiCollector);
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$fetchEmoji$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass2<T> implements InterfaceC1833h {
        final /* synthetic */ kotlin.jvm.internal.B $hasTableBeenCleared;
        final /* synthetic */ HashMap<String, Integer> $insertedGroups;
        final /* synthetic */ EmojiRepositoryImpl this$0;

        public AnonymousClass2(kotlin.jvm.internal.B b10, EmojiRepositoryImpl emojiRepositoryImpl, HashMap<String, Integer> map) {
            this.$hasTableBeenCleared = b10;
            this.this$0 = emojiRepositoryImpl;
            this.$insertedGroups = map;
        }

        /* JADX WARN: Code duplicated, block: B:28:0x00fa  */
        /* JADX WARN: Code duplicated, block: B:36:0x0148  */
        /* JADX WARN: Code duplicated, block: B:38:0x0154  */
        /* JADX WARN: Code duplicated, block: B:41:0x0163  */
        /* JADX WARN: Code duplicated, block: B:44:0x018f  */
        /* JADX WARN: Code duplicated, block: B:52:0x01f5  */
        /* JADX WARN: Code duplicated, block: B:58:0x0271 A[LOOP:0: B:59:0x0273->B:58:0x0271, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:61:0x0279  */
        /* JADX WARN: Code duplicated, block: B:65:0x02d0  */
        /* JADX WARN: Code duplicated, block: B:67:0x02de  */
        /* JADX WARN: Code duplicated, block: B:70:0x0301  */
        /* JADX WARN: Code duplicated, block: B:75:0x0309  */
        /* JADX WARN: Code duplicated, block: B:79:0x0305 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0017  */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x011a, code lost:
        
            if (r1.deleteAll(r2) == r3) goto L72;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x01d8, code lost:
        
            if (r1 == r3) goto L72;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x024e, code lost:
        
            if (r1 == r3) goto L72;
         */
        /* JADX WARN: Code restructure failed: missing block: B:71:0x0303, code lost:
        
            if (r0 == r3) goto L72;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x0262 -> B:50:0x01ef). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(com.apple.android.music.data.emoji.remote.model.EmojiWebResult r28, kotlin.coroutines.Continuation<? super kotlin.Unit> r29) {
            /*
                Method dump skipped, instruction units count: 802
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.AnonymousClass2.emit(com.apple.android.music.data.emoji.remote.model.EmojiWebResult, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // Qj.InterfaceC1833h
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return emit((EmojiWebResult) obj, (Continuation<? super Unit>) continuation);
        }
    }
}
