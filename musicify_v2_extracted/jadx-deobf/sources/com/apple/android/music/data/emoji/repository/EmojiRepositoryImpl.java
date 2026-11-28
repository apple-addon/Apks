package com.apple.android.music.data.emoji.repository;

import ai.C8541r;
import android.content.Context;
import android.util.Log;
import androidx.work.impl.utils.C9564h;
import bi.C10077p;
import bi.C10083v;
import com.apple.android.music.data.emoji.p584db.EmojiDatabase;
import com.apple.android.music.data.emoji.p584db.dao.EmojiDao;
import com.apple.android.music.data.emoji.p584db.dao.EmojiGroupDao;
import com.apple.android.music.data.emoji.p584db.dao.EmojiRecentlyUsedDao;
import com.apple.android.music.data.emoji.p584db.dao.EmojiSubGroupDao;
import com.apple.android.music.data.emoji.p584db.entities.Emoji;
import com.apple.android.music.data.emoji.p584db.entities.EmojiGroup;
import com.apple.android.music.data.emoji.p584db.entities.EmojiRecentlyUsed;
import com.apple.android.music.data.emoji.p584db.entities.EmojiSubGroup;
import com.apple.android.music.data.emoji.providermodel.EmojiResult;
import com.apple.android.music.data.emoji.remote.EmojiCollector;
import com.apple.android.music.data.emoji.remote.model.EmojiWebData;
import com.apple.android.music.data.emoji.remote.model.EmojiWebResult;
import com.apple.android.music.data.emoji.worker.EmojiWebCollectorWorker;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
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
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1725p;
import p149Gj.EnumC1726q;
import p258M5.C3614B;
import p258M5.C3626e;
import p258M5.EnumC3630i;
import p258M5.EnumC3640s;
import p279N5.C3870Z;
import p292Nj.C4054H;
import p292Nj.C4060K;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p355Qj.C4877m0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p436Uj.C6877d;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p712ja.C19422c;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010JI\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJO\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00112\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJG\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00112\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u0017\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\bH\u0096@¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\n2\u0006\u0010#\u001a\u00020\rH\u0016¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0016¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\bH\u0096@¢\u0006\u0004\b(\u0010\"J\u0018\u0010)\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b)\u0010\fJ\u000f\u0010*\u001a\u00020\nH\u0016¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010-R\u001c\u0010/\u001a\n .*\u0004\u0018\u00010\r0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00104\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00066"}, m26487d2 = {"Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;", "Lcom/apple/android/music/data/emoji/repository/EmojiRepository;", "Landroid/content/Context;", "context", "Lcom/apple/android/music/data/emoji/remote/EmojiCollector;", "emojiCollector", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/data/emoji/remote/EmojiCollector;)V", "", "fromLocalAsset", "", "fetchEmoji", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "query", "sanitizeQuery", "(Ljava/lang/String;)Ljava/lang/String;", "", "names", "", "groupIds", "withSubGroups", "withEmojis", "combination", "LQj/g;", "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;", "getEmojiGroups", "([Ljava/lang/String;[Ljava/lang/Integer;ZZLjava/lang/String;)LQj/g;", "subGroupIds", "getEmojiSubGroups", "([Ljava/lang/String;[Ljava/lang/Integer;[Ljava/lang/Integer;ZLjava/lang/String;)LQj/g;", "getEmojis", "([Ljava/lang/String;[Ljava/lang/Integer;[Ljava/lang/Integer;Ljava/lang/String;)LQj/g;", "isLastEmojiFetchComplete", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "codePoint", "insertRecentlyUsed", "(Ljava/lang/String;)V", "getRecentlyUsed", "()LQj/g;", "isEmojiAvailableLocally", "importEmojis", "ensureEmojiWorkerIsRunning", "()V", "Landroid/content/Context;", "Lcom/apple/android/music/data/emoji/remote/EmojiCollector;", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isFetchingRemoteEmoji", "Ljava/util/concurrent/atomic/AtomicBoolean;", "retryFetchEmojiCount", "I", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class EmojiRepositoryImpl implements EmojiRepository {
    public static final int $stable = 8;
    private final String TAG;
    private final Context context;
    private final EmojiCollector emojiCollector;
    private AtomicBoolean isFetchingRemoteEmoji;
    private int retryFetchEmojiCount;

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$fetchEmoji$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl", m24904f = "EmojiRepositoryImpl.kt", m24905l = {C13449BR.moduleFcKind, 368, C13449BR.seekBarHorizontalPadding}, m24906m = "fetchEmoji")
    public static final class C123281 extends AbstractC18775c {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C123281(Continuation<? super C123281> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EmojiRepositoryImpl.this.fetchEmoji(false, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiGroups$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m26487d2 = {"LQj/h;", "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;", "", "<anonymous>", "(LQj/h;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiGroups$1", m24904f = "EmojiRepositoryImpl.kt", m24905l = {41, 43, 46, 48, 51, 54, 61}, m24906m = "invokeSuspend")
    public static final class C123301 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super EmojiResult>, Continuation<? super Unit>, Object> {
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
        public C123301(boolean z10, boolean z11, String str, Continuation<? super C123301> continuation) {
            super(2, continuation);
            this.$withSubGroups = z10;
            this.$withEmojis = z11;
            this.$combination = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C123301 c123301 = EmojiRepositoryImpl.this.new C123301(this.$withSubGroups, this.$withEmojis, this.$combination, continuation);
            c123301.L$0 = obj;
            return c123301;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super EmojiResult> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C123301) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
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
        @Override // gi.AbstractC18773a
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 620
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C123301.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiGroups$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m26487d2 = {"LQj/h;", "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;", "", "<anonymous>", "(LQj/h;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiGroups$2", m24904f = "EmojiRepositoryImpl.kt", m24905l = {71, 73, 76, 78, 81, 84, 90}, m24906m = "invokeSuspend")
    public static final class C123312 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super EmojiResult>, Continuation<? super Unit>, Object> {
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
        public C123312(List<String> list, List<Integer> list2, String str, boolean z10, boolean z11, Continuation<? super C123312> continuation) {
            super(2, continuation);
            this.$filteredGroupNames = list;
            this.$filteredGroupIds = list2;
            this.$combination = str;
            this.$withSubGroups = z10;
            this.$withEmojis = z11;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C123312 c123312 = EmojiRepositoryImpl.this.new C123312(this.$filteredGroupNames, this.$filteredGroupIds, this.$combination, this.$withSubGroups, this.$withEmojis, continuation);
            c123312.L$0 = obj;
            return c123312;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super EmojiResult> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C123312) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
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
        @Override // gi.AbstractC18773a
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 626
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C123312.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiGroups$3 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m26487d2 = {"LQj/h;", "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;", "", "<anonymous>", "(LQj/h;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiGroups$3", m24904f = "EmojiRepositoryImpl.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C123323 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super EmojiResult>, Continuation<? super Unit>, Object> {
        int label;

        public C123323(Continuation<? super C123323> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C123323(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super EmojiResult> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C123323) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiSubGroups$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m26487d2 = {"LQj/h;", "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;", "", "<anonymous>", "(LQj/h;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiSubGroups$1", m24904f = "EmojiRepositoryImpl.kt", m24905l = {120, 122, 125, 128, 135}, m24906m = "invokeSuspend")
    public static final class C123331 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super EmojiResult>, Continuation<? super Unit>, Object> {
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
        public C123331(boolean z10, Continuation<? super C123331> continuation) {
            super(2, continuation);
            this.$withEmojis = z10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C123331 c123331 = EmojiRepositoryImpl.this.new C123331(this.$withEmojis, continuation);
            c123331.L$0 = obj;
            return c123331;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super EmojiResult> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C123331) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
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
        @Override // gi.AbstractC18773a
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instruction units count: 421
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C123331.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiSubGroups$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m26487d2 = {"LQj/h;", "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;", "", "<anonymous>", "(LQj/h;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiSubGroups$2", m24904f = "EmojiRepositoryImpl.kt", m24905l = {143, C13449BR.footerAction, C13449BR.foregroundDrawable, C13449BR.genre, C13449BR.hasProfile}, m24906m = "invokeSuspend")
    public static final class C123342 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super EmojiResult>, Continuation<? super Unit>, Object> {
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
        public C123342(List<String> list, List<Integer> list2, List<Integer> list3, String str, boolean z10, Continuation<? super C123342> continuation) {
            super(2, continuation);
            this.$filteredSubGroupNames = list;
            this.$filteredGroupIds = list2;
            this.$filteredSubGroupIds = list3;
            this.$combination = str;
            this.$withEmojis = z10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C123342 c123342 = EmojiRepositoryImpl.this.new C123342(this.$filteredSubGroupNames, this.$filteredGroupIds, this.$filteredSubGroupIds, this.$combination, this.$withEmojis, continuation);
            c123342.L$0 = obj;
            return c123342;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super EmojiResult> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C123342) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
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
        @Override // gi.AbstractC18773a
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instruction units count: 436
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C123342.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojis$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m26487d2 = {"LQj/h;", "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;", "", "<anonymous>", "(LQj/h;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojis$1", m24904f = "EmojiRepositoryImpl.kt", m24905l = {C13449BR.horizontalMargin, C13449BR.horizontalPadding, C13449BR.icon, C13449BR.imageHeight}, m24906m = "invokeSuspend")
    public static final class C123351 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super EmojiResult>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        public C123351(Continuation<? super C123351> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C123351 c123351 = EmojiRepositoryImpl.this.new C123351(continuation);
            c123351.L$0 = obj;
            return c123351;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super EmojiResult> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C123351) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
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
        @Override // gi.AbstractC18773a
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 256
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C123351.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojis$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m26487d2 = {"LQj/h;", "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;", "", "<anonymous>", "(LQj/h;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojis$2", m24904f = "EmojiRepositoryImpl.kt", m24905l = {C13449BR.impressionIds, C13449BR.includedLayoutMargins, C13449BR.initials, C13449BR.inviter_email_id}, m24906m = "invokeSuspend")
    public static final class C123362 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super EmojiResult>, Continuation<? super Unit>, Object> {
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
        public C123362(List<String> list, List<Integer> list2, List<Integer> list3, String str, Continuation<? super C123362> continuation) {
            super(2, continuation);
            this.$filteredEmojiNames = list;
            this.$filteredGroupIds = list2;
            this.$filteredSubGroupIds = list3;
            this.$combination = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C123362 c123362 = EmojiRepositoryImpl.this.new C123362(this.$filteredEmojiNames, this.$filteredGroupIds, this.$filteredSubGroupIds, this.$combination, continuation);
            c123362.L$0 = obj;
            return c123362;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super EmojiResult> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C123362) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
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
        @Override // gi.AbstractC18773a
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instruction units count: 270
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C123362.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getRecentlyUsed$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m26487d2 = {"LQj/h;", "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;", "", "<anonymous>", "(LQj/h;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getRecentlyUsed$1", m24904f = "EmojiRepositoryImpl.kt", m24905l = {C13449BR.isProfileEditMode, C13449BR.isSeeAllInvisible, C13449BR.isShowOffYourPlaylistMode, 256, C13449BR.isTabletPortrait}, m24906m = "invokeSuspend")
    public static final class C123371 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super EmojiResult>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        public C123371(Continuation<? super C123371> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C123371 c123371 = EmojiRepositoryImpl.this.new C123371(continuation);
            c123371.L$0 = obj;
            return c123371;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super EmojiResult> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C123371) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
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
        @Override // gi.AbstractC18773a
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 314
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C123371.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$importEmojis$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl", m24904f = "EmojiRepositoryImpl.kt", m24905l = {C13449BR.maskCornerRadiusBottom, C13449BR.maskCornerRadiusTop}, m24906m = "importEmojis")
    public static final class C123381 extends AbstractC18775c {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C123381(Continuation<? super C123381> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EmojiRepositoryImpl.this.importEmojis(false, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$insertRecentlyUsed$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$insertRecentlyUsed$1", m24904f = "EmojiRepositoryImpl.kt", m24905l = {C13449BR.isFirst, C13449BR.isGreyedOut, C13449BR.isInitialized, C13449BR.isLyricRtl, 240}, m24906m = "invokeSuspend")
    public static final class C123391 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $codePoint;
        long J$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C123391(String str, Continuation<? super C123391> continuation) {
            super(2, continuation);
            this.$codePoint = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EmojiRepositoryImpl.this.new C123391(this.$codePoint, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C123391) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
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
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Object size;
            Object objUpdate;
            long jLongValue;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                String unused = EmojiRepositoryImpl.this.TAG;
                EmojiRecentlyUsedDao emojiRecentlyUsedDao = EmojiDatabase.INSTANCE.get(EmojiRepositoryImpl.this.context).emojiRecentlyUsedDao();
                String str = this.$codePoint;
                this.label = 1;
                obj2 = emojiRecentlyUsedDao.get(str, this);
                if (obj2 != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
                obj2 = obj;
            } else {
                if (i10 == 2) {
                    C8541r.m11034b(obj);
                    size = obj;
                    jLongValue = ((Number) size).longValue() - ((long) 30);
                    if (jLongValue >= 0) {
                        String unused2 = EmojiRepositoryImpl.this.TAG;
                        if (jLongValue >= 0) {
                            EmojiRecentlyUsedDao emojiRecentlyUsedDao2 = EmojiDatabase.INSTANCE.get(EmojiRepositoryImpl.this.context).emojiRecentlyUsedDao();
                            this.J$0 = jLongValue;
                            this.label = 3;
                        } else {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            String unused3 = EmojiRepositoryImpl.this.TAG;
                            EmojiRecentlyUsedDao emojiRecentlyUsedDao3 = EmojiDatabase.INSTANCE.get(EmojiRepositoryImpl.this.context).emojiRecentlyUsedDao();
                            EmojiRecentlyUsed emojiRecentlyUsed = new EmojiRecentlyUsed(this.$codePoint, jCurrentTimeMillis, jCurrentTimeMillis);
                            this.label = 4;
                        }
                    } else {
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        String unused4 = EmojiRepositoryImpl.this.TAG;
                        EmojiRecentlyUsedDao emojiRecentlyUsedDao4 = EmojiDatabase.INSTANCE.get(EmojiRepositoryImpl.this.context).emojiRecentlyUsedDao();
                        EmojiRecentlyUsed emojiRecentlyUsed2 = new EmojiRecentlyUsed(this.$codePoint, jCurrentTimeMillis2, jCurrentTimeMillis2);
                        this.label = 4;
                    }
                    return enumC18475a;
                }
                if (i10 == 3) {
                    jLongValue = this.J$0;
                    C8541r.m11034b(obj);
                    jLongValue--;
                    if (jLongValue >= 0) {
                        EmojiRecentlyUsedDao emojiRecentlyUsedDao5 = EmojiDatabase.INSTANCE.get(EmojiRepositoryImpl.this.context).emojiRecentlyUsedDao();
                        this.J$0 = jLongValue;
                        this.label = 3;
                    } else {
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        String unused5 = EmojiRepositoryImpl.this.TAG;
                        EmojiRecentlyUsedDao emojiRecentlyUsedDao6 = EmojiDatabase.INSTANCE.get(EmojiRepositoryImpl.this.context).emojiRecentlyUsedDao();
                        EmojiRecentlyUsed emojiRecentlyUsed3 = new EmojiRecentlyUsed(this.$codePoint, jCurrentTimeMillis3, jCurrentTimeMillis3);
                        this.label = 4;
                    }
                    return enumC18475a;
                }
                if (i10 == 4) {
                    C8541r.m11034b(obj);
                } else {
                    if (i10 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                    objUpdate = obj;
                    int iIntValue = ((Number) objUpdate).intValue();
                    C4060K.m6151c(Log.d(EmojiRepositoryImpl.this.TAG, "insertRecentlyUsed() update value is " + iIntValue));
                }
            }
            return Unit.f64582a;
            String str2 = (String) obj2;
            String unused6 = EmojiRepositoryImpl.this.TAG;
            if (str2 == null || str2.length() == 0) {
                EmojiRecentlyUsedDao emojiRecentlyUsedDao7 = EmojiDatabase.INSTANCE.get(EmojiRepositoryImpl.this.context).emojiRecentlyUsedDao();
                this.label = 2;
                size = emojiRecentlyUsedDao7.size(this);
            } else {
                EmojiRecentlyUsedDao emojiRecentlyUsedDao8 = EmojiDatabase.INSTANCE.get(EmojiRepositoryImpl.this.context).emojiRecentlyUsedDao();
                String str3 = this.$codePoint;
                long jCurrentTimeMillis4 = System.currentTimeMillis();
                this.label = 5;
                objUpdate = emojiRecentlyUsedDao8.update(str3, jCurrentTimeMillis4, this);
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$isEmojiAvailableLocally$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl", m24904f = "EmojiRepositoryImpl.kt", m24905l = {C13449BR.labelColor}, m24906m = "isEmojiAvailableLocally")
    public static final class C123401 extends AbstractC18775c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C123401(Continuation<? super C123401> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EmojiRepositoryImpl.this.isEmojiAvailableLocally(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$isLastEmojiFetchComplete$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl", m24904f = "EmojiRepositoryImpl.kt", m24905l = {C13449BR.isCloudIdUniversal}, m24906m = "isLastEmojiFetchComplete")
    public static final class C123411 extends AbstractC18775c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C123411(Continuation<? super C123411> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EmojiRepositoryImpl.this.isLastEmojiFetchComplete(this);
        }
    }

    public EmojiRepositoryImpl(Context context, EmojiCollector emojiCollector) {
        C19981l.m26525g(context, "context");
        C19981l.m26525g(emojiCollector, "emojiCollector");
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
    */
    public final Object fetchEmoji(boolean z10, Continuation<? super Unit> continuation) {
        C123281 c123281;
        if (continuation instanceof C123281) {
            c123281 = (C123281) continuation;
            int i10 = c123281.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c123281.label = i10 - Integer.MIN_VALUE;
            } else {
                c123281 = new C123281(continuation);
            }
        } else {
            c123281 = new C123281(continuation);
        }
        Object obj = c123281.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c123281.label;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    z10 = c123281.Z$0;
                    EmojiRepositoryImpl emojiRepositoryImpl = (EmojiRepositoryImpl) c123281.L$0;
                    C8541r.m11034b(obj);
                    this = emojiRepositoryImpl;
                } else {
                    if (i11 != 2 && i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            HashMap map = new HashMap();
            C19960B c19960b = new C19960B();
            InterfaceC4864g<EmojiWebResult> interfaceC4864gFetchData = this.emojiCollector.fetchData(z10);
            C123292 c123292 = new C123292(c19960b, this, map);
            c123281.L$0 = this;
            c123281.Z$0 = z10;
            c123281.label = 1;
            Object objCollect = interfaceC4864gFetchData.collect(c123292, c123281);
            this = objCollect;
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception e11) {
            String str = this.TAG;
            e11.getMessage();
            int i12 = this.retryFetchEmojiCount;
            if (i12 < 2) {
                this.retryFetchEmojiCount = i12 + 1;
                c123281.L$0 = null;
                c123281.label = 2;
            } else {
                String str2 = this.TAG;
                if (z10) {
                    C4060K.m6151c(Log.d(str2, "fetching emojis() crashed while loading from local asset."));
                } else {
                    EmojiDatabase.INSTANCE.recreateDatabase(this.context);
                    this.isFetchingRemoteEmoji.compareAndSet(true, false);
                    c123281.L$0 = null;
                    c123281.label = 3;
                }
            }
        }
        return Unit.f64582a;
    }

    private final String sanitizeQuery(String query) {
        if (query == null) {
            return "";
        }
        EnumC1726q option = EnumC1726q.LITERAL;
        C19981l.m26525g(option, "option");
        int iM2951a = option.m2951a();
        if ((iM2951a & 2) != 0) {
            iM2951a |= 64;
        }
        Pattern patternCompile = Pattern.compile("\"", iM2951a);
        C19981l.m26524f(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(query).replaceAll("\"\"");
        C19981l.m26524f(strReplaceAll, "replaceAll(...)");
        String lowerCase = ("\"*" + strReplaceAll + "*\"").toLowerCase(Locale.ROOT);
        C19981l.m26524f(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @Override // com.apple.android.music.data.emoji.repository.EmojiRepository
    public void ensureEmojiWorkerIsRunning() {
        EnumC3640s enumC3640s = EnumC3640s.NOT_REQUIRED;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        EnumC3640s networkType = EnumC3640s.CONNECTED;
        C19981l.m26525g(networkType, "networkType");
        C3626e c3626e = new C3626e(new C9564h(null), networkType, false, false, false, false, -1L, -1L, C10083v.m14433R0(linkedHashSet));
        EmojiWebCollectorWorker.Companion companion = EmojiWebCollectorWorker.Companion;
        C3614B.a aVar = new C3614B.a(EmojiWebCollectorWorker.class, companion.getREPEAT_DOWNLOAD_DAYS(), TimeUnit.DAYS);
        aVar.f12396b.f22461j = c3626e;
        C3614B c3614bM5630a = aVar.m5630a();
        Context context = this.context;
        C19981l.m26525g(context, "context");
        C3870Z c3870zM5949f = C3870Z.m5949f(context);
        C19981l.m26524f(c3870zM5949f, "getInstance(...)");
        c3870zM5949f.m5952d(companion.getTAG(), EnumC3630i.KEEP, c3614bM5630a);
    }

    @Override // com.apple.android.music.data.emoji.repository.EmojiRepository
    public InterfaceC4864g<EmojiResult> getEmojiGroups(String[] names, Integer[] groupIds, boolean withSubGroups, boolean withEmojis, String combination) {
        C19981l.m26525g(names, "names");
        C19981l.m26525g(groupIds, "groupIds");
        C19981l.m26525g(combination, "combination");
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
        ArrayList arrayList3 = new ArrayList(C10077p.m14397A(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(sanitizeQuery((String) it.next()));
        }
        C19981l.m26524f(Arrays.toString(arrayList3.toArray(new String[0])), "toString(...)");
        C19981l.m26524f(Arrays.toString(arrayList.toArray(new Integer[0])), "toString(...)");
        if (arrayList3.isEmpty() && arrayList.isEmpty()) {
            return new C4877m0(new C123301(withSubGroups, withEmojis, combination, null));
        }
        return (arrayList3.isEmpty() && arrayList.isEmpty()) ? new C4877m0(new C123323(null)) : new C4877m0(new C123312(arrayList3, arrayList, combination, withSubGroups, withEmojis, null));
    }

    @Override // com.apple.android.music.data.emoji.repository.EmojiRepository
    public InterfaceC4864g<EmojiResult> getEmojiSubGroups(String[] names, Integer[] groupIds, Integer[] subGroupIds, boolean withEmojis, String combination) {
        C19981l.m26525g(names, "names");
        C19981l.m26525g(groupIds, "groupIds");
        C19981l.m26525g(subGroupIds, "subGroupIds");
        C19981l.m26525g(combination, "combination");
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
        ArrayList arrayList4 = new ArrayList(C10077p.m14397A(arrayList3, 10));
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            arrayList4.add(sanitizeQuery((String) it.next()));
        }
        C19981l.m26524f(Arrays.toString(arrayList4.toArray(new String[0])), "toString(...)");
        C19981l.m26524f(Arrays.toString(arrayList.toArray(new Integer[0])), "toString(...)");
        C19981l.m26524f(Arrays.toString(arrayList2.toArray(new Integer[0])), "toString(...)");
        return (arrayList4.isEmpty() && arrayList.isEmpty() && arrayList2.isEmpty()) ? new C4877m0(new C123331(withEmojis, null)) : new C4877m0(new C123342(arrayList4, arrayList, arrayList2, combination, withEmojis, null));
    }

    @Override // com.apple.android.music.data.emoji.repository.EmojiRepository
    public InterfaceC4864g<EmojiResult> getEmojis(String[] names, Integer[] groupIds, Integer[] subGroupIds, String combination) {
        C19981l.m26525g(names, "names");
        C19981l.m26525g(groupIds, "groupIds");
        C19981l.m26525g(subGroupIds, "subGroupIds");
        C19981l.m26525g(combination, "combination");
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
        ArrayList arrayList4 = new ArrayList(C10077p.m14397A(arrayList3, 10));
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            arrayList4.add(sanitizeQuery((String) it.next()));
        }
        return (arrayList4.isEmpty() && arrayList.isEmpty() && arrayList2.isEmpty()) ? new C4877m0(new C123351(null)) : new C4877m0(new C123362(arrayList4, arrayList, arrayList2, combination, null));
    }

    @Override // com.apple.android.music.data.emoji.repository.EmojiRepository
    public InterfaceC4864g<EmojiResult> getRecentlyUsed() {
        return new C4877m0(new C123371(null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007a, code lost:
    
        if (r7.fetchEmoji(r8, r0) == r1) goto L35;
     */
    @Override // com.apple.android.music.data.emoji.repository.EmojiRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object importEmojis(boolean z10, Continuation<? super Unit> continuation) {
        C123381 c123381;
        if (continuation instanceof C123381) {
            c123381 = (C123381) continuation;
            int i10 = c123381.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c123381.label = i10 - Integer.MIN_VALUE;
            } else {
                c123381 = new C123381(continuation);
            }
        } else {
            c123381 = new C123381(continuation);
        }
        Object obj = c123381.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c123381.label;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    z10 = c123381.Z$0;
                    this = (EmojiRepositoryImpl) c123381.L$0;
                    C8541r.m11034b(obj);
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    this = (EmojiRepositoryImpl) c123381.L$0;
                    C8541r.m11034b(obj);
                }
                this.isFetchingRemoteEmoji.compareAndSet(true, false);
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            if (this.isFetchingRemoteEmoji.getAndSet(true)) {
                return Unit.f64582a;
            }
            this.retryFetchEmojiCount = 0;
            C19422c c19422c = C19422c.f62311a;
            c123381.L$0 = this;
            c123381.Z$0 = z10;
            c123381.label = 1;
            c19422c.getClass();
            Object objM25682g = C19422c.m25780f().m25682g(C19422c.f62302R, Boolean.FALSE, c123381);
            if (objM25682g != enumC18475a) {
                objM25682g = Unit.f64582a;
            }
            if (objM25682g == enumC18475a) {
            }
            return enumC18475a;
            c123381.L$0 = this;
            c123381.label = 2;
        } catch (Throwable th2) {
            this.isFetchingRemoteEmoji.compareAndSet(true, false);
            throw th2;
        }
    }

    @Override // com.apple.android.music.data.emoji.repository.EmojiRepository
    public void insertRecentlyUsed(String codePoint) {
        C19981l.m26525g(codePoint, "codePoint");
        C6877d c6877dM6142a = C4054H.m6142a(C1725p.m2943c());
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c6877dM6142a, ExecutorC7857b.f26834b, null, new C123391(codePoint, null), 2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.android.music.data.emoji.repository.EmojiRepository
    public Object isEmojiAvailableLocally(Continuation<? super Boolean> continuation) {
        C123401 c123401;
        if (continuation instanceof C123401) {
            c123401 = (C123401) continuation;
            int i10 = c123401.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c123401.label = i10 - Integer.MIN_VALUE;
            } else {
                c123401 = new C123401(continuation);
            }
        } else {
            c123401 = new C123401(continuation);
        }
        Object size = c123401.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c123401.label;
        if (i11 == 0) {
            C8541r.m11034b(size);
            EmojiDao emojiDao = EmojiDatabase.INSTANCE.get(this.context).emojiDao();
            c123401.L$0 = this;
            c123401.label = 1;
            size = emojiDao.size(c123401);
            if (size == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (EmojiRepositoryImpl) c123401.L$0;
            C8541r.m11034b(size);
        }
        boolean z10 = ((Number) size).longValue() > 0;
        String str = this.TAG;
        return Boolean.valueOf(z10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.android.music.data.emoji.repository.EmojiRepository
    public Object isLastEmojiFetchComplete(Continuation<? super Boolean> continuation) {
        C123411 c123411;
        if (continuation instanceof C123411) {
            c123411 = (C123411) continuation;
            int i10 = c123411.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c123411.label = i10 - Integer.MIN_VALUE;
            } else {
                c123411 = new C123411(continuation);
            }
        } else {
            c123411 = new C123411(continuation);
        }
        Object objM25681f = c123411.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c123411.label;
        boolean zBooleanValue = false;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM25681f);
                C19422c c19422c = C19422c.f62311a;
                c123411.L$0 = this;
                c123411.label = 1;
                c19422c.getClass();
                objM25681f = C19422c.m25780f().m25681f(C19422c.f62302R, c123411);
                if (objM25681f == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = (EmojiRepositoryImpl) c123411.L$0;
                C8541r.m11034b(objM25681f);
            }
            Boolean bool = (Boolean) objM25681f;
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

    public /* synthetic */ EmojiRepositoryImpl(Context context, EmojiCollector emojiCollector, int i10, C19976g c19976g) {
        this(context, (i10 & 2) != 0 ? new EmojiCollector(context) : emojiCollector);
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$fetchEmoji$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class C123292<T> implements InterfaceC4866h {
        final /* synthetic */ C19960B $hasTableBeenCleared;
        final /* synthetic */ HashMap<String, Integer> $insertedGroups;
        final /* synthetic */ EmojiRepositoryImpl this$0;

        public C123292(C19960B c19960b, EmojiRepositoryImpl emojiRepositoryImpl, HashMap<String, Integer> map) {
            this.$hasTableBeenCleared = c19960b;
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
        */
        public final Object emit(EmojiWebResult emojiWebResult, Continuation<? super Unit> continuation) {
            EmojiRepositoryImpl$fetchEmoji$2$emit$1 emojiRepositoryImpl$fetchEmoji$2$emit$1;
            EmojiWebResult emojiWebResult2;
            EmojiWebResult emojiWebResult3;
            EmojiSubGroupDao emojiSubGroupDao;
            C123292<T> c123292;
            EmojiWebResult emojiWebResult4;
            C123292<T> c123293;
            EmojiWebResult emojiWebResult5;
            Integer num;
            int iIntValue;
            C123292<T> c123294;
            int i10;
            Iterator<EmojiWebData> it;
            EmojiWebResult emojiWebResult6;
            C123292<T> c123295;
            int i11;
            int i12;
            EmojiWebData next;
            Iterator<EmojiWebData> it2;
            EmojiWebResult emojiWebResult7;
            long j10;
            Object objM25682g;
            Emoji emoji;
            long j11;
            EmojiDao emojiDao;
            C123292<T> c123296 = this;
            if (continuation instanceof EmojiRepositoryImpl$fetchEmoji$2$emit$1) {
                emojiRepositoryImpl$fetchEmoji$2$emit$1 = (EmojiRepositoryImpl$fetchEmoji$2$emit$1) continuation;
                int i13 = emojiRepositoryImpl$fetchEmoji$2$emit$1.label;
                if ((i13 & Integer.MIN_VALUE) != 0) {
                    emojiRepositoryImpl$fetchEmoji$2$emit$1.label = i13 - Integer.MIN_VALUE;
                } else {
                    emojiRepositoryImpl$fetchEmoji$2$emit$1 = new EmojiRepositoryImpl$fetchEmoji$2$emit$1(c123296, continuation);
                }
            } else {
                emojiRepositoryImpl$fetchEmoji$2$emit$1 = new EmojiRepositoryImpl$fetchEmoji$2$emit$1(c123296, continuation);
            }
            Object objInsert = emojiRepositoryImpl$fetchEmoji$2$emit$1.result;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            switch (emojiRepositoryImpl$fetchEmoji$2$emit$1.label) {
                case 0:
                    C8541r.m11034b(objInsert);
                    if (c123296.$hasTableBeenCleared.f64583a) {
                        emojiWebResult2 = emojiWebResult;
                        String unused = c123296.this$0.TAG;
                        emojiWebResult2.getEmojiWebGroupName();
                        emojiWebResult2.getEmojiWebSubGroupName();
                        emojiWebResult2.getEmojiWebEmojiList().size();
                        if (!c123296.$insertedGroups.containsKey(emojiWebResult2.getEmojiWebGroupName())) {
                            EmojiGroup emojiGroup = new EmojiGroup(0, emojiWebResult2.getEmojiWebGroupName(), null, 4, null);
                            EmojiGroupDao emojiGroupDao = EmojiDatabase.INSTANCE.get(c123296.this$0.context).emojiGroupDao();
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.L$0 = c123296;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.L$1 = emojiWebResult2;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.label = 4;
                            objInsert = emojiGroupDao.insert(emojiGroup, emojiRepositoryImpl$fetchEmoji$2$emit$1);
                            if (objInsert != enumC18475a) {
                                EmojiWebResult emojiWebResult8 = emojiWebResult2;
                                c123293 = c123296;
                                emojiWebResult5 = emojiWebResult8;
                                iIntValue = (int) ((Number) objInsert).longValue();
                                c123293.$insertedGroups.put(emojiWebResult5.getEmojiWebGroupName(), new Integer(iIntValue));
                                c123294 = c123293;
                                emojiWebResult2 = emojiWebResult5;
                                i10 = iIntValue;
                                EmojiSubGroup emojiSubGroup = new EmojiSubGroup(0, i10, emojiWebResult2.getEmojiWebSubGroupName(), null, 8, null);
                                EmojiSubGroupDao emojiSubGroupDao2 = EmojiDatabase.INSTANCE.get(c123294.this$0.context).emojiSubGroupDao();
                                emojiRepositoryImpl$fetchEmoji$2$emit$1.L$0 = c123294;
                                emojiRepositoryImpl$fetchEmoji$2$emit$1.L$1 = emojiWebResult2;
                                emojiRepositoryImpl$fetchEmoji$2$emit$1.I$0 = i10;
                                emojiRepositoryImpl$fetchEmoji$2$emit$1.label = 5;
                                objInsert = emojiSubGroupDao2.insert(emojiSubGroup, emojiRepositoryImpl$fetchEmoji$2$emit$1);
                            }
                        } else {
                            num = c123296.$insertedGroups.get(emojiWebResult2.getEmojiWebGroupName());
                            if (num == null) {
                                num = new Integer(0);
                            }
                            iIntValue = num.intValue();
                            c123294 = c123296;
                            i10 = iIntValue;
                            EmojiSubGroup emojiSubGroup2 = new EmojiSubGroup(0, i10, emojiWebResult2.getEmojiWebSubGroupName(), null, 8, null);
                            EmojiSubGroupDao emojiSubGroupDao3 = EmojiDatabase.INSTANCE.get(c123294.this$0.context).emojiSubGroupDao();
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.L$0 = c123294;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.L$1 = emojiWebResult2;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.I$0 = i10;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.label = 5;
                            objInsert = emojiSubGroupDao3.insert(emojiSubGroup2, emojiRepositoryImpl$fetchEmoji$2$emit$1);
                        }
                        break;
                    } else {
                        EmojiGroupDao emojiGroupDao2 = EmojiDatabase.INSTANCE.get(c123296.this$0.context).emojiGroupDao();
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.L$0 = c123296;
                        emojiWebResult3 = emojiWebResult;
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.L$1 = emojiWebResult3;
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.label = 1;
                        if (emojiGroupDao2.deleteAll(emojiRepositoryImpl$fetchEmoji$2$emit$1) != enumC18475a) {
                            emojiSubGroupDao = EmojiDatabase.INSTANCE.get(c123296.this$0.context).emojiSubGroupDao();
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.L$0 = c123296;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.L$1 = emojiWebResult3;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.label = 2;
                            if (emojiSubGroupDao.deleteAll(emojiRepositoryImpl$fetchEmoji$2$emit$1) != enumC18475a) {
                                EmojiWebResult emojiWebResult9 = emojiWebResult3;
                                c123292 = c123296;
                                emojiWebResult4 = emojiWebResult9;
                                EmojiDao emojiDao2 = EmojiDatabase.INSTANCE.get(c123292.this$0.context).emojiDao();
                                emojiRepositoryImpl$fetchEmoji$2$emit$1.L$0 = c123292;
                                emojiRepositoryImpl$fetchEmoji$2$emit$1.L$1 = emojiWebResult4;
                                emojiRepositoryImpl$fetchEmoji$2$emit$1.label = 3;
                            }
                        }
                        break;
                    }
                    return enumC18475a;
                case 1:
                    EmojiWebResult emojiWebResult10 = (EmojiWebResult) emojiRepositoryImpl$fetchEmoji$2$emit$1.L$1;
                    C123292<T> c123297 = (C123292) emojiRepositoryImpl$fetchEmoji$2$emit$1.L$0;
                    C8541r.m11034b(objInsert);
                    emojiWebResult3 = emojiWebResult10;
                    c123296 = c123297;
                    emojiSubGroupDao = EmojiDatabase.INSTANCE.get(c123296.this$0.context).emojiSubGroupDao();
                    emojiRepositoryImpl$fetchEmoji$2$emit$1.L$0 = c123296;
                    emojiRepositoryImpl$fetchEmoji$2$emit$1.L$1 = emojiWebResult3;
                    emojiRepositoryImpl$fetchEmoji$2$emit$1.label = 2;
                    if (emojiSubGroupDao.deleteAll(emojiRepositoryImpl$fetchEmoji$2$emit$1) != enumC18475a) {
                        EmojiWebResult emojiWebResult11 = emojiWebResult3;
                        c123292 = c123296;
                        emojiWebResult4 = emojiWebResult11;
                        EmojiDao emojiDao3 = EmojiDatabase.INSTANCE.get(c123292.this$0.context).emojiDao();
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.L$0 = c123292;
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.L$1 = emojiWebResult4;
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.label = 3;
                        break;
                    }
                    return enumC18475a;
                case 2:
                    emojiWebResult4 = (EmojiWebResult) emojiRepositoryImpl$fetchEmoji$2$emit$1.L$1;
                    c123292 = (C123292) emojiRepositoryImpl$fetchEmoji$2$emit$1.L$0;
                    C8541r.m11034b(objInsert);
                    EmojiDao emojiDao4 = EmojiDatabase.INSTANCE.get(c123292.this$0.context).emojiDao();
                    emojiRepositoryImpl$fetchEmoji$2$emit$1.L$0 = c123292;
                    emojiRepositoryImpl$fetchEmoji$2$emit$1.L$1 = emojiWebResult4;
                    emojiRepositoryImpl$fetchEmoji$2$emit$1.label = 3;
                    break;
                case 3:
                    emojiWebResult4 = (EmojiWebResult) emojiRepositoryImpl$fetchEmoji$2$emit$1.L$1;
                    c123292 = (C123292) emojiRepositoryImpl$fetchEmoji$2$emit$1.L$0;
                    C8541r.m11034b(objInsert);
                    c123292.$hasTableBeenCleared.f64583a = true;
                    C123292<T> c123298 = c123292;
                    emojiWebResult2 = emojiWebResult4;
                    c123296 = c123298;
                    String unused2 = c123296.this$0.TAG;
                    emojiWebResult2.getEmojiWebGroupName();
                    emojiWebResult2.getEmojiWebSubGroupName();
                    emojiWebResult2.getEmojiWebEmojiList().size();
                    if (!c123296.$insertedGroups.containsKey(emojiWebResult2.getEmojiWebGroupName())) {
                        num = c123296.$insertedGroups.get(emojiWebResult2.getEmojiWebGroupName());
                        if (num == null) {
                            num = new Integer(0);
                        }
                        iIntValue = num.intValue();
                        c123294 = c123296;
                        i10 = iIntValue;
                        EmojiSubGroup emojiSubGroup3 = new EmojiSubGroup(0, i10, emojiWebResult2.getEmojiWebSubGroupName(), null, 8, null);
                        EmojiSubGroupDao emojiSubGroupDao4 = EmojiDatabase.INSTANCE.get(c123294.this$0.context).emojiSubGroupDao();
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.L$0 = c123294;
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.L$1 = emojiWebResult2;
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.I$0 = i10;
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.label = 5;
                        objInsert = emojiSubGroupDao4.insert(emojiSubGroup3, emojiRepositoryImpl$fetchEmoji$2$emit$1);
                        break;
                    } else {
                        EmojiGroup emojiGroup2 = new EmojiGroup(0, emojiWebResult2.getEmojiWebGroupName(), null, 4, null);
                        EmojiGroupDao emojiGroupDao3 = EmojiDatabase.INSTANCE.get(c123296.this$0.context).emojiGroupDao();
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.L$0 = c123296;
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.L$1 = emojiWebResult2;
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.label = 4;
                        objInsert = emojiGroupDao3.insert(emojiGroup2, emojiRepositoryImpl$fetchEmoji$2$emit$1);
                        if (objInsert != enumC18475a) {
                            EmojiWebResult emojiWebResult12 = emojiWebResult2;
                            c123293 = c123296;
                            emojiWebResult5 = emojiWebResult12;
                            iIntValue = (int) ((Number) objInsert).longValue();
                            c123293.$insertedGroups.put(emojiWebResult5.getEmojiWebGroupName(), new Integer(iIntValue));
                            c123294 = c123293;
                            emojiWebResult2 = emojiWebResult5;
                            i10 = iIntValue;
                            EmojiSubGroup emojiSubGroup4 = new EmojiSubGroup(0, i10, emojiWebResult2.getEmojiWebSubGroupName(), null, 8, null);
                            EmojiSubGroupDao emojiSubGroupDao5 = EmojiDatabase.INSTANCE.get(c123294.this$0.context).emojiSubGroupDao();
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.L$0 = c123294;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.L$1 = emojiWebResult2;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.I$0 = i10;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.label = 5;
                            objInsert = emojiSubGroupDao5.insert(emojiSubGroup4, emojiRepositoryImpl$fetchEmoji$2$emit$1);
                        }
                        break;
                    }
                    return enumC18475a;
                case 4:
                    emojiWebResult5 = (EmojiWebResult) emojiRepositoryImpl$fetchEmoji$2$emit$1.L$1;
                    c123293 = (C123292) emojiRepositoryImpl$fetchEmoji$2$emit$1.L$0;
                    C8541r.m11034b(objInsert);
                    iIntValue = (int) ((Number) objInsert).longValue();
                    c123293.$insertedGroups.put(emojiWebResult5.getEmojiWebGroupName(), new Integer(iIntValue));
                    c123294 = c123293;
                    emojiWebResult2 = emojiWebResult5;
                    i10 = iIntValue;
                    EmojiSubGroup emojiSubGroup5 = new EmojiSubGroup(0, i10, emojiWebResult2.getEmojiWebSubGroupName(), null, 8, null);
                    EmojiSubGroupDao emojiSubGroupDao6 = EmojiDatabase.INSTANCE.get(c123294.this$0.context).emojiSubGroupDao();
                    emojiRepositoryImpl$fetchEmoji$2$emit$1.L$0 = c123294;
                    emojiRepositoryImpl$fetchEmoji$2$emit$1.L$1 = emojiWebResult2;
                    emojiRepositoryImpl$fetchEmoji$2$emit$1.I$0 = i10;
                    emojiRepositoryImpl$fetchEmoji$2$emit$1.label = 5;
                    objInsert = emojiSubGroupDao6.insert(emojiSubGroup5, emojiRepositoryImpl$fetchEmoji$2$emit$1);
                    break;
                case 5:
                    i10 = emojiRepositoryImpl$fetchEmoji$2$emit$1.I$0;
                    emojiWebResult2 = (EmojiWebResult) emojiRepositoryImpl$fetchEmoji$2$emit$1.L$1;
                    c123294 = (C123292) emojiRepositoryImpl$fetchEmoji$2$emit$1.L$0;
                    C8541r.m11034b(objInsert);
                    int iLongValue = (int) ((Number) objInsert).longValue();
                    it = emojiWebResult2.getEmojiWebEmojiList().iterator();
                    emojiWebResult6 = emojiWebResult2;
                    c123295 = c123294;
                    i11 = i10;
                    i12 = iLongValue;
                    if (it.hasNext()) {
                        String unused3 = c123295.this$0.TAG;
                        emojiWebResult6.isEOF();
                        if (emojiWebResult6.isEOF()) {
                            return Unit.f64582a;
                        }
                        C19422c c19422c = C19422c.f62311a;
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.L$0 = null;
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.L$1 = null;
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.L$2 = null;
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.L$3 = null;
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.label = 8;
                        c19422c.getClass();
                        objM25682g = C19422c.m25780f().m25682g(C19422c.f62302R, Boolean.TRUE, emojiRepositoryImpl$fetchEmoji$2$emit$1);
                        if (objM25682g != EnumC18475a.COROUTINE_SUSPENDED) {
                            objM25682g = Unit.f64582a;
                        }
                        break;
                    } else {
                        next = it.next();
                        Emoji emoji2 = new Emoji(0L, next.getCodePoint(), i11, i12, next.getStatus().name(), next.getName(), !next.getEmojiVariations().isEmpty(), 0L, null, 256, null);
                        EmojiDao emojiDao5 = EmojiDatabase.INSTANCE.get(c123295.this$0.context).emojiDao();
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.L$0 = c123295;
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.L$1 = emojiWebResult6;
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.L$2 = it;
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.L$3 = next;
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.I$0 = i11;
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.I$1 = i12;
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.label = 6;
                        objInsert = emojiDao5.insert(emoji2, emojiRepositoryImpl$fetchEmoji$2$emit$1);
                        break;
                    }
                    return enumC18475a;
                case 6:
                    i12 = emojiRepositoryImpl$fetchEmoji$2$emit$1.I$1;
                    i11 = emojiRepositoryImpl$fetchEmoji$2$emit$1.I$0;
                    next = (EmojiWebData) emojiRepositoryImpl$fetchEmoji$2$emit$1.L$3;
                    it = (Iterator) emojiRepositoryImpl$fetchEmoji$2$emit$1.L$2;
                    emojiWebResult6 = (EmojiWebResult) emojiRepositoryImpl$fetchEmoji$2$emit$1.L$1;
                    c123295 = (C123292) emojiRepositoryImpl$fetchEmoji$2$emit$1.L$0;
                    C8541r.m11034b(objInsert);
                    long jLongValue = ((Number) objInsert).longValue();
                    if (next.getEmojiVariations().isEmpty()) {
                        if (it.hasNext()) {
                            next = it.next();
                            Emoji emoji3 = new Emoji(0L, next.getCodePoint(), i11, i12, next.getStatus().name(), next.getName(), !next.getEmojiVariations().isEmpty(), 0L, null, 256, null);
                            EmojiDao emojiDao6 = EmojiDatabase.INSTANCE.get(c123295.this$0.context).emojiDao();
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.L$0 = c123295;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.L$1 = emojiWebResult6;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.L$2 = it;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.L$3 = next;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.I$0 = i11;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.I$1 = i12;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.label = 6;
                            objInsert = emojiDao6.insert(emoji3, emojiRepositoryImpl$fetchEmoji$2$emit$1);
                        } else {
                            String unused4 = c123295.this$0.TAG;
                            emojiWebResult6.isEOF();
                            if (emojiWebResult6.isEOF()) {
                                return Unit.f64582a;
                            }
                            C19422c c19422c2 = C19422c.f62311a;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.L$0 = null;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.L$1 = null;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.L$2 = null;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.L$3 = null;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.label = 8;
                            c19422c2.getClass();
                            objM25682g = C19422c.m25780f().m25682g(C19422c.f62302R, Boolean.TRUE, emojiRepositoryImpl$fetchEmoji$2$emit$1);
                            if (objM25682g != EnumC18475a.COROUTINE_SUSPENDED) {
                                objM25682g = Unit.f64582a;
                            }
                        }
                        break;
                    } else {
                        EmojiWebResult emojiWebResult13 = emojiWebResult6;
                        it2 = next.getEmojiVariations().iterator();
                        emojiWebResult7 = emojiWebResult13;
                        j10 = jLongValue;
                        while (it2.hasNext()) {
                            EmojiWebData next2 = it2.next();
                            emoji = new Emoji(0L, next2.getCodePoint(), i11, i12, next2.getStatus().name(), next2.getName(), false, j10, null, 256, null);
                            j11 = j10;
                            emojiDao = EmojiDatabase.INSTANCE.get(c123295.this$0.context).emojiDao();
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.L$0 = c123295;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.L$1 = emojiWebResult7;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.L$2 = it;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.L$3 = it2;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.I$0 = i11;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.I$1 = i12;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.J$0 = j11;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.label = 7;
                            if (emojiDao.insert(emoji, emojiRepositoryImpl$fetchEmoji$2$emit$1) != enumC18475a) {
                                j10 = j11;
                            }
                        }
                        emojiWebResult6 = emojiWebResult7;
                        if (it.hasNext()) {
                            next = it.next();
                            Emoji emoji4 = new Emoji(0L, next.getCodePoint(), i11, i12, next.getStatus().name(), next.getName(), !next.getEmojiVariations().isEmpty(), 0L, null, 256, null);
                            EmojiDao emojiDao7 = EmojiDatabase.INSTANCE.get(c123295.this$0.context).emojiDao();
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.L$0 = c123295;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.L$1 = emojiWebResult6;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.L$2 = it;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.L$3 = next;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.I$0 = i11;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.I$1 = i12;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.label = 6;
                            objInsert = emojiDao7.insert(emoji4, emojiRepositoryImpl$fetchEmoji$2$emit$1);
                        } else {
                            String unused5 = c123295.this$0.TAG;
                            emojiWebResult6.isEOF();
                            if (emojiWebResult6.isEOF()) {
                                return Unit.f64582a;
                            }
                            C19422c c19422c3 = C19422c.f62311a;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.L$0 = null;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.L$1 = null;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.L$2 = null;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.L$3 = null;
                            emojiRepositoryImpl$fetchEmoji$2$emit$1.label = 8;
                            c19422c3.getClass();
                            objM25682g = C19422c.m25780f().m25682g(C19422c.f62302R, Boolean.TRUE, emojiRepositoryImpl$fetchEmoji$2$emit$1);
                            if (objM25682g != EnumC18475a.COROUTINE_SUSPENDED) {
                                objM25682g = Unit.f64582a;
                            }
                        }
                        break;
                    }
                    return enumC18475a;
                case 7:
                    long j12 = emojiRepositoryImpl$fetchEmoji$2$emit$1.J$0;
                    i12 = emojiRepositoryImpl$fetchEmoji$2$emit$1.I$1;
                    i11 = emojiRepositoryImpl$fetchEmoji$2$emit$1.I$0;
                    it2 = (Iterator) emojiRepositoryImpl$fetchEmoji$2$emit$1.L$3;
                    Iterator<EmojiWebData> it3 = (Iterator) emojiRepositoryImpl$fetchEmoji$2$emit$1.L$2;
                    EmojiWebResult emojiWebResult14 = (EmojiWebResult) emojiRepositoryImpl$fetchEmoji$2$emit$1.L$1;
                    C123292<T> c123299 = (C123292) emojiRepositoryImpl$fetchEmoji$2$emit$1.L$0;
                    C8541r.m11034b(objInsert);
                    j10 = j12;
                    it = it3;
                    emojiWebResult7 = emojiWebResult14;
                    c123295 = c123299;
                    while (it2.hasNext()) {
                        EmojiWebData next3 = it2.next();
                        emoji = new Emoji(0L, next3.getCodePoint(), i11, i12, next3.getStatus().name(), next3.getName(), false, j10, null, 256, null);
                        j11 = j10;
                        emojiDao = EmojiDatabase.INSTANCE.get(c123295.this$0.context).emojiDao();
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.L$0 = c123295;
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.L$1 = emojiWebResult7;
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.L$2 = it;
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.L$3 = it2;
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.I$0 = i11;
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.I$1 = i12;
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.J$0 = j11;
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.label = 7;
                        if (emojiDao.insert(emoji, emojiRepositoryImpl$fetchEmoji$2$emit$1) != enumC18475a) {
                            return enumC18475a;
                        }
                        j10 = j11;
                    }
                    emojiWebResult6 = emojiWebResult7;
                    if (it.hasNext()) {
                        String unused6 = c123295.this$0.TAG;
                        emojiWebResult6.isEOF();
                        if (emojiWebResult6.isEOF()) {
                            return Unit.f64582a;
                        }
                        C19422c c19422c4 = C19422c.f62311a;
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.L$0 = null;
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.L$1 = null;
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.L$2 = null;
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.L$3 = null;
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.label = 8;
                        c19422c4.getClass();
                        objM25682g = C19422c.m25780f().m25682g(C19422c.f62302R, Boolean.TRUE, emojiRepositoryImpl$fetchEmoji$2$emit$1);
                        if (objM25682g != EnumC18475a.COROUTINE_SUSPENDED) {
                            objM25682g = Unit.f64582a;
                        }
                        break;
                    } else {
                        next = it.next();
                        Emoji emoji5 = new Emoji(0L, next.getCodePoint(), i11, i12, next.getStatus().name(), next.getName(), !next.getEmojiVariations().isEmpty(), 0L, null, 256, null);
                        EmojiDao emojiDao8 = EmojiDatabase.INSTANCE.get(c123295.this$0.context).emojiDao();
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.L$0 = c123295;
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.L$1 = emojiWebResult6;
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.L$2 = it;
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.L$3 = next;
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.I$0 = i11;
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.I$1 = i12;
                        emojiRepositoryImpl$fetchEmoji$2$emit$1.label = 6;
                        objInsert = emojiDao8.insert(emoji5, emojiRepositoryImpl$fetchEmoji$2$emit$1);
                        break;
                    }
                    return enumC18475a;
                case 8:
                    C8541r.m11034b(objInsert);
                    return Unit.f64582a;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // p355Qj.InterfaceC4866h
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return emit((EmojiWebResult) obj, (Continuation<? super Unit>) continuation);
        }
    }
}
