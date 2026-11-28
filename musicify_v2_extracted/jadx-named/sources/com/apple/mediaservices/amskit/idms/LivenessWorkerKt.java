package com.apple.mediaservices.amskit.idms;

import android.content.Context;
import androidx.work.impl.utils.C9564h;
import bi.C10083v;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.mediaservices.amskit.bindings.Chrono;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p258M5.C3626e;
import p258M5.C3642u;
import p258M5.EnumC3631j;
import p258M5.EnumC3640s;
import p279N5.C3870Z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001d\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0086\b\u001a&\u0010\u0006\u001a\u00020\u00012\u000e\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, m26487d2 = {"scheduleIdMSLiveness", "", "W", "Lcom/apple/mediaservices/amskit/idms/LivenessWorker;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/content/Context;", "scheduleNextLiveness", "workerClass", "Ljava/lang/Class;", "nextTimePoint", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class LivenessWorkerKt {
    public static final <W extends LivenessWorker> void scheduleIdMSLiveness(Context application) {
        C19981l.m26525g(application, "application");
        C19981l.m26530l();
        throw null;
    }

    public static final void scheduleNextLiveness(Class<? extends LivenessWorker> workerClass, Context application, Chrono.TimePoint nextTimePoint) {
        C19981l.m26525g(workerClass, "workerClass");
        C19981l.m26525g(application, "application");
        C19981l.m26525g(nextTimePoint, "nextTimePoint");
        long ms = nextTimePoint.toMs() - System.currentTimeMillis();
        if (ms < 0) {
            ms = 0;
        }
        long j10 = ms / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
        EnumC3640s enumC3640s = EnumC3640s.NOT_REQUIRED;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        EnumC3640s networkType = EnumC3640s.CONNECTED;
        C19981l.m26525g(networkType, "networkType");
        C3626e c3626e = new C3626e(new C9564h(null), networkType, false, false, false, false, -1L, -1L, C10083v.m14433R0(linkedHashSet));
        C3642u.a aVar = new C3642u.a(workerClass);
        aVar.f12396b.f22461j = c3626e;
        C3642u c3642uM5630a = aVar.m5631d(ms, TimeUnit.MILLISECONDS).m5630a();
        C3870Z c3870zM5949f = C3870Z.m5949f(application);
        C19981l.m26524f(c3870zM5949f, "getInstance(...)");
        c3870zM5949f.m5628a("heartbeat", EnumC3631j.REPLACE, c3642uM5630a);
    }
}
