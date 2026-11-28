package com.apple.android.music.download.p585v3.lyrics;

import android.content.Context;
import androidx.work.AbstractC9554c;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1710a;
import p169Hj.C2035a;
import p169Hj.EnumC2037c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/download/v3/lyrics/OfflineLyricsBackFillWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class OfflineLyricsBackFillWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f44270a = 0;

    static {
        int i10 = C2035a.f6615d;
        C2035a.m3379t(C1710a.m2907u(24, EnumC2037c.HOURS), EnumC2037c.MINUTES);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfflineLyricsBackFillWorker(Context appContext, WorkerParameters params) {
        super(appContext, params);
        C19981l.m26525g(appContext, "appContext");
        C19981l.m26525g(params, "params");
    }

    @Override // androidx.work.CoroutineWorker
    public final Object doWork(Continuation<? super AbstractC9554c.a> continuation) {
        return new AbstractC9554c.a.c();
    }
}
