package com.apple.android.music.player;

import android.os.Bundle;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p509z3.C7038a;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Z0 extends p509z3.M {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List<C7059w> f46317e = p042bi.x.f36258a;

    @Override // p509z3.M
    public final int b(Object uid) {
        kotlin.jvm.internal.l.g(uid, "uid");
        Long l = uid instanceof Long ? (Long) uid : null;
        if (l != null) {
            long jLongValue = l.longValue();
            Iterator<C7059w> it = this.f46317e.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                Bundle bundle = it.next().f86992d.f87167J;
                if (bundle != null && bundle.getLong(MediaSessionConstants.METADATA_KEY_ITEM_QUEUE_ID) == jLongValue) {
                    return i10;
                }
                i10++;
            }
        }
        return -1;
    }

    @Override // p509z3.M
    public final z3.M.b f(int i10, z3.M.b period, boolean z10) {
        kotlin.jvm.internal.l.g(period, "period");
        C7059w c7059w = (C7059w) p042bi.v.e0(i10, this.f46317e);
        if (c7059w != null) {
            p509z3.y yVar = c7059w.f86992d;
            Bundle bundle = yVar.f87167J;
            Long lValueOf = Long.valueOf(bundle != null ? bundle.getLong(MediaSessionConstants.METADATA_KEY_ITEM_QUEUE_ID) : 0L);
            Long l = yVar.f87176h;
            long jLongValue = l != null ? l.longValue() * ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE) : -9223372036854775807L;
            Object obj = period.f86505b;
            long j10 = period.f86507d;
            long j11 = j10 != com.google.android.exoplayer2.C.TIME_UNSET ? j10 : jLongValue;
            long j12 = period.f86508e;
            if (!z10) {
                lValueOf = null;
            }
            if (!z10) {
                obj = null;
            }
            period.i(lValueOf, obj, i10, j11, j12, C7038a.f86695f, false);
        }
        return period;
    }

    @Override // p509z3.M
    public final int h() {
        return this.f46317e.size();
    }

    @Override // p509z3.M
    public final Object l(int i10) {
        p509z3.y yVar;
        Bundle bundle;
        C7059w c7059w = (C7059w) p042bi.v.e0(i10, this.f46317e);
        return Long.valueOf((c7059w == null || (yVar = c7059w.f86992d) == null || (bundle = yVar.f87167J) == null) ? i10 : bundle.getLong(MediaSessionConstants.METADATA_KEY_ITEM_QUEUE_ID));
    }

    @Override // p509z3.M
    public final z3.M.d m(int i10, z3.M.d window, long j10) {
        kotlin.jvm.internal.l.g(window, "window");
        C7059w c7059w = (C7059w) p042bi.v.e0(i10, this.f46317e);
        if (c7059w != null) {
            p509z3.y yVar = c7059w.f86992d;
            Bundle bundle = yVar.f87167J;
            long jValueOf = bundle != null ? Long.valueOf(bundle.getLong(MediaSessionConstants.METADATA_KEY_ITEM_QUEUE_ID)) : 0L;
            Long l = yVar.f87176h;
            long jLongValue = l != null ? l.longValue() * ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE) : -9223372036854775807L;
            Bd.c cVar = window.f86535d;
            long j11 = window.f86544n;
            long j12 = j11 != com.google.android.exoplayer2.C.TIME_UNSET ? j11 : jLongValue;
            boolean z10 = window.f86541j || j12 == com.google.android.exoplayer2.C.TIME_UNSET;
            boolean z11 = window.f86540i;
            long j13 = window.f86543m;
            long j14 = j13 != com.google.android.exoplayer2.C.TIME_UNSET ? j13 : 0L;
            long j15 = window.f86547q;
            Objects.toString(yVar.f87169a);
            window.b(jValueOf, c7059w, cVar, com.google.android.exoplayer2.C.TIME_UNSET, com.google.android.exoplayer2.C.TIME_UNSET, com.google.android.exoplayer2.C.TIME_UNSET, z11, z10, c7059w.f86991c, j14, j12, i10, i10, j15);
        }
        return window;
    }

    @Override // p509z3.M
    public final int o() {
        return this.f46317e.size();
    }
}
