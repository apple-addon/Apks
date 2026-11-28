package com.apple.android.music.player;

import android.os.Bundle;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.C16311C;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p987z3.AbstractC25712M;
import p987z3.C25722a;
import p987z3.C25744w;
import p987z3.C25746y;

/* JADX INFO: renamed from: com.apple.android.music.player.Z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13640Z0 extends AbstractC25712M {

    /* JADX INFO: renamed from: e */
    public List<C25744w> f47588e = C10085x.f36819a;

    @Override // p987z3.AbstractC25712M
    /* JADX INFO: renamed from: b */
    public final int mo3564b(Object uid) {
        C19981l.m26525g(uid, "uid");
        Long l = uid instanceof Long ? (Long) uid : null;
        if (l != null) {
            long jLongValue = l.longValue();
            Iterator<C25744w> it = this.f47588e.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                Bundle bundle = it.next().f88928d.f89108J;
                if (bundle != null && bundle.getLong(MediaSessionConstants.METADATA_KEY_ITEM_QUEUE_ID) == jLongValue) {
                    return i10;
                }
                i10++;
            }
        }
        return -1;
    }

    @Override // p987z3.AbstractC25712M
    /* JADX INFO: renamed from: f */
    public final AbstractC25712M.b mo3567f(int i10, AbstractC25712M.b period, boolean z10) {
        C19981l.m26525g(period, "period");
        C25744w c25744w = (C25744w) C10083v.m14449e0(i10, this.f47588e);
        if (c25744w != null) {
            C25746y c25746y = c25744w.f88928d;
            Bundle bundle = c25746y.f89108J;
            Long lValueOf = Long.valueOf(bundle != null ? bundle.getLong(MediaSessionConstants.METADATA_KEY_ITEM_QUEUE_ID) : 0L);
            Long l = c25746y.f89117h;
            long jLongValue = l != null ? l.longValue() * ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE) : -9223372036854775807L;
            Object obj = period.f88425b;
            long j10 = period.f88427d;
            long j11 = j10 != C16311C.TIME_UNSET ? j10 : jLongValue;
            long j12 = period.f88428e;
            if (!z10) {
                lValueOf = null;
            }
            if (!z10) {
                obj = null;
            }
            period.m32100i(lValueOf, obj, i10, j11, j12, C25722a.f88621f, false);
        }
        return period;
    }

    @Override // p987z3.AbstractC25712M
    /* JADX INFO: renamed from: h */
    public final int mo3617h() {
        return this.f47588e.size();
    }

    @Override // p987z3.AbstractC25712M
    /* JADX INFO: renamed from: l */
    public final Object mo3570l(int i10) {
        C25746y c25746y;
        Bundle bundle;
        C25744w c25744w = (C25744w) C10083v.m14449e0(i10, this.f47588e);
        return Long.valueOf((c25744w == null || (c25746y = c25744w.f88928d) == null || (bundle = c25746y.f89108J) == null) ? i10 : bundle.getLong(MediaSessionConstants.METADATA_KEY_ITEM_QUEUE_ID));
    }

    @Override // p987z3.AbstractC25712M
    /* JADX INFO: renamed from: m */
    public final AbstractC25712M.d mo3571m(int i10, AbstractC25712M.d window, long j10) {
        C19981l.m26525g(window, "window");
        C25744w c25744w = (C25744w) C10083v.m14449e0(i10, this.f47588e);
        if (c25744w != null) {
            C25746y c25746y = c25744w.f88928d;
            Bundle bundle = c25746y.f89108J;
            long jValueOf = bundle != null ? Long.valueOf(bundle.getLong(MediaSessionConstants.METADATA_KEY_ITEM_QUEUE_ID)) : 0L;
            Long l = c25746y.f89117h;
            long jLongValue = l != null ? l.longValue() * ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE) : -9223372036854775807L;
            C0354c c0354c = window.f88456d;
            long j11 = window.f88466n;
            long j12 = j11 != C16311C.TIME_UNSET ? j11 : jLongValue;
            boolean z10 = window.f88462j || j12 == C16311C.TIME_UNSET;
            boolean z11 = window.f88461i;
            long j13 = window.f88465m;
            long j14 = j13 != C16311C.TIME_UNSET ? j13 : 0L;
            long j15 = window.f88469q;
            Objects.toString(c25746y.f89110a);
            window.m32102b(jValueOf, c25744w, c0354c, C16311C.TIME_UNSET, C16311C.TIME_UNSET, C16311C.TIME_UNSET, z11, z10, c25744w.f88927c, j14, j12, i10, i10, j15);
        }
        return window;
    }

    @Override // p987z3.AbstractC25712M
    /* JADX INFO: renamed from: o */
    public final int mo3618o() {
        return this.f47588e.size();
    }
}
