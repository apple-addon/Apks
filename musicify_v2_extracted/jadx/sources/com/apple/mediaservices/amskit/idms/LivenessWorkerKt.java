package com.apple.mediaservices.amskit.idms;

import M5.C1645e;
import M5.j;
import M5.s;
import M5.u;
import N5.Z;
import android.content.Context;
import androidx.work.impl.utils.h;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.mediaservices.amskit.bindings.Chrono;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001d\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0086\b\u001a&\u0010\u0006\u001a\u00020\u00012\u000e\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"scheduleIdMSLiveness", "", "W", "Lcom/apple/mediaservices/amskit/idms/LivenessWorker;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/content/Context;", "scheduleNextLiveness", "workerClass", "Ljava/lang/Class;", "nextTimePoint", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LivenessWorkerKt {
    public static final <W extends LivenessWorker> void scheduleIdMSLiveness(Context application) {
        l.g(application, "application");
        l.l();
        throw null;
    }

    public static final void scheduleNextLiveness(Class<? extends LivenessWorker> workerClass, Context application, Chrono.TimePoint nextTimePoint) {
        l.g(workerClass, "workerClass");
        l.g(application, "application");
        l.g(nextTimePoint, "nextTimePoint");
        long ms = nextTimePoint.toMs() - System.currentTimeMillis();
        if (ms < 0) {
            ms = 0;
        }
        long j10 = ms / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
        s sVar = s.NOT_REQUIRED;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        s networkType = s.CONNECTED;
        l.g(networkType, "networkType");
        C1645e c1645e = new C1645e(new h(null), networkType, false, false, false, false, -1L, -1L, v.R0(linkedHashSet));
        u.a aVar = new u.a(workerClass);
        aVar.f12244b.f22178j = c1645e;
        u uVarA = aVar.d(ms, TimeUnit.MILLISECONDS).a();
        Z zF = Z.f(application);
        l.f(zF, "getInstance(...)");
        zF.a("heartbeat", j.REPLACE, uVarA);
    }
}
