package com.apple.android.music.data.emoji.worker;

import ai.C8541r;
import android.content.Context;
import androidx.work.AbstractC9554c;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl;
import com.google.android.exoplayer2.util.Log;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/c$a;", "doWork", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "Landroidx/work/WorkerParameters;", "getWorkerParameters", "()Landroidx/work/WorkerParameters;", "setWorkerParameters", "(Landroidx/work/WorkerParameters;)V", "Companion", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class EmojiWebCollectorWorker extends CoroutineWorker {
    private Context context;
    private WorkerParameters workerParameters;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static String TAG = "EmojiWebCollectorWorker";
    private static long REPEAT_DOWNLOAD_DAYS = 30;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker$Companion;", "", "<init>", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "setTAG", "(Ljava/lang/String;)V", "REPEAT_DOWNLOAD_DAYS", "", "getREPEAT_DOWNLOAD_DAYS", "()J", "setREPEAT_DOWNLOAD_DAYS", "(J)V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final long getREPEAT_DOWNLOAD_DAYS() {
            return EmojiWebCollectorWorker.REPEAT_DOWNLOAD_DAYS;
        }

        public final String getTAG() {
            return EmojiWebCollectorWorker.TAG;
        }

        public final void setREPEAT_DOWNLOAD_DAYS(long j10) {
            EmojiWebCollectorWorker.REPEAT_DOWNLOAD_DAYS = j10;
        }

        public final void setTAG(String str) {
            C19981l.m26525g(str, "<set-?>");
            EmojiWebCollectorWorker.TAG = str;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.worker.EmojiWebCollectorWorker$doWork$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.data.emoji.worker.EmojiWebCollectorWorker", m24904f = "EmojiWebCollectorWorker.kt", m24905l = {23}, m24906m = "doWork")
    public static final class C123431 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C123431(Continuation<? super C123431> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EmojiWebCollectorWorker.this.doWork(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiWebCollectorWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        C19981l.m26525g(context, "context");
        C19981l.m26525g(workerParameters, "workerParameters");
        this.context = context;
        this.workerParameters = workerParameters;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    public Object doWork(Continuation<? super AbstractC9554c.a> continuation) {
        C123431 c123431;
        if (continuation instanceof C123431) {
            c123431 = (C123431) continuation;
            int i10 = c123431.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c123431.label = i10 - Integer.MIN_VALUE;
            } else {
                c123431 = new C123431(continuation);
            }
        } else {
            c123431 = new C123431(continuation);
        }
        Object obj = c123431.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c123431.label;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj);
                EmojiRepositoryImpl emojiRepositoryImpl = new EmojiRepositoryImpl(this.context, null, 2, null);
                Log.m20250d(TAG, "EmojiWebCollectorWorker::doWork() Importing emoji from worker");
                c123431.label = 1;
                if (emojiRepositoryImpl.importEmojis(false, c123431) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return new AbstractC9554c.a.c();
        } catch (Exception e10) {
            Log.m20250d(TAG, "EmojiWebCollectorWorker::doWork() error while importing emoji in worker, " + e10.getMessage());
            return new AbstractC9554c.a.b();
        }
    }

    public final Context getContext() {
        return this.context;
    }

    public final WorkerParameters getWorkerParameters() {
        return this.workerParameters;
    }

    public final void setContext(Context context) {
        C19981l.m26525g(context, "<set-?>");
        this.context = context;
    }

    public final void setWorkerParameters(WorkerParameters workerParameters) {
        C19981l.m26525g(workerParameters, "<set-?>");
        this.workerParameters = workerParameters;
    }
}
