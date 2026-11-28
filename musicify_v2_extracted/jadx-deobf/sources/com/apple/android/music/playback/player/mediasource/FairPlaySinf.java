package com.apple.android.music.playback.player.mediasource;

import android.util.Base64;
import com.apple.mediaservices.amskit.device.AMSStableIdentifier;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1731v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\t\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\r\u001a\u0004\u0018\u00010\bJ\u0006\u0010\u000e\u001a\u00020\nJ\b\u0010\u000f\u001a\u0004\u0018\u00010\bJ\b\u0010\u0010\u001a\u0004\u0018\u00010\bJ\u0014\u0010\u0011\u001a\u0004\u0018\u00010\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0002J\u0012\u0010\u0013\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0002R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/android/music/playback/player/mediasource/FairPlaySinf;", "", "dictionary", "", "", "<init>", "(Ljava/util/Map;)V", "_dpInfoData", "", "_identifier", "", "_sinfData", "_sinf2Data", "dpInfoData", AMSStableIdentifier.COLUMN_IDENTIFIER, "sinfData", "sinf2Data", "dataWithValue", "value", "longValueForAny", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class FairPlaySinf {
    private final byte[] _dpInfoData;
    private final long _identifier;
    private final byte[] _sinf2Data;
    private final byte[] _sinfData;

    public FairPlaySinf(Map<String, ? extends Object> dictionary) {
        C19981l.m26525g(dictionary, "dictionary");
        this._dpInfoData = dataWithValue(dictionary.get("dpInfo"));
        this._identifier = longValueForAny(dictionary.get("id"));
        this._sinfData = dataWithValue(dictionary.get("sinf"));
        this._sinf2Data = dataWithValue(dictionary.get("sinf2"));
    }

    private final byte[] dataWithValue(Object value) {
        if (value instanceof byte[]) {
            return (byte[]) value;
        }
        if (!(value instanceof String)) {
            return null;
        }
        try {
            return Base64.decode((String) value, 0);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    private final long longValueForAny(Object value) {
        if (value instanceof Long) {
            return ((Number) value).longValue();
        }
        if (value instanceof Integer) {
            return ((Number) value).intValue();
        }
        if (!(value instanceof String)) {
            if (value instanceof Number) {
                return ((Number) value).longValue();
            }
            return 0L;
        }
        Long lM2968r = C1731v.m2968r((String) value);
        if (lM2968r != null) {
            return lM2968r.longValue();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: dpInfoData, reason: from getter */
    public final byte[] get_dpInfoData() {
        return this._dpInfoData;
    }

    /* JADX INFO: renamed from: identifier, reason: from getter */
    public final long get_identifier() {
        return this._identifier;
    }

    /* JADX INFO: renamed from: sinf2Data, reason: from getter */
    public final byte[] get_sinf2Data() {
        return this._sinf2Data;
    }

    /* JADX INFO: renamed from: sinfData, reason: from getter */
    public final byte[] get_sinfData() {
        return this._sinfData;
    }
}
