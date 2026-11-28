package com.apple.android.music.playback.player.mediasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\t\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\r\u001a\u0004\u0018\u00010\bJ\u0006\u0010\u000e\u001a\u00020\nJ\b\u0010\u000f\u001a\u0004\u0018\u00010\bJ\b\u0010\u0010\u001a\u0004\u0018\u00010\bJ\u0014\u0010\u0011\u001a\u0004\u0018\u00010\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0002J\u0012\u0010\u0013\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0002R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/apple/android/music/playback/player/mediasource/FairPlaySinf;", "", "dictionary", "", "", "<init>", "(Ljava/util/Map;)V", "_dpInfoData", "", "_identifier", "", "_sinfData", "_sinf2Data", "dpInfoData", "identifier", "sinfData", "sinf2Data", "dataWithValue", "value", "longValueForAny", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FairPlaySinf {
    private final byte[] _dpInfoData;
    private final long _identifier;
    private final byte[] _sinf2Data;
    private final byte[] _sinfData;

    public FairPlaySinf(java.util.Map<java.lang.String, ? extends java.lang.Object> r3) {
            r2 = this;
            java.lang.String r0 = "dictionary"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            java.lang.String r0 = "dpInfo"
            java.lang.Object r0 = r3.get(r0)
            byte[] r0 = r2.dataWithValue(r0)
            r2._dpInfoData = r0
            java.lang.String r0 = "id"
            java.lang.Object r0 = r3.get(r0)
            long r0 = r2.longValueForAny(r0)
            r2._identifier = r0
            java.lang.String r0 = "sinf"
            java.lang.Object r0 = r3.get(r0)
            byte[] r0 = r2.dataWithValue(r0)
            r2._sinfData = r0
            java.lang.String r0 = "sinf2"
            java.lang.Object r3 = r3.get(r0)
            byte[] r3 = r2.dataWithValue(r3)
            r2._sinf2Data = r3
            return
    }

    private final byte[] dataWithValue(java.lang.Object r2) {
            r1 = this;
            boolean r1 = r2 instanceof byte[]
            if (r1 == 0) goto L7
            byte[] r2 = (byte[]) r2
            return r2
        L7:
            boolean r1 = r2 instanceof java.lang.String
            r0 = 0
            if (r1 == 0) goto L13
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.IllegalArgumentException -> L13
            r1 = 0
            byte[] r0 = android.util.Base64.decode(r2, r1)     // Catch: java.lang.IllegalArgumentException -> L13
        L13:
            return r0
    }

    private final long longValueForAny(java.lang.Object r3) {
            r2 = this;
            boolean r2 = r3 instanceof java.lang.Long
            if (r2 == 0) goto Lb
            java.lang.Number r3 = (java.lang.Number) r3
            long r2 = r3.longValue()
            return r2
        Lb:
            boolean r2 = r3 instanceof java.lang.Integer
            if (r2 == 0) goto L17
            java.lang.Number r3 = (java.lang.Number) r3
            int r2 = r3.intValue()
            long r2 = (long) r2
            return r2
        L17:
            boolean r2 = r3 instanceof java.lang.String
            r0 = 0
            if (r2 == 0) goto L2b
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Long r2 = Gj.v.r(r3)
            if (r2 == 0) goto L2a
            long r2 = r2.longValue()
            return r2
        L2a:
            return r0
        L2b:
            boolean r2 = r3 instanceof java.lang.Number
            if (r2 == 0) goto L36
            java.lang.Number r3 = (java.lang.Number) r3
            long r2 = r3.longValue()
            return r2
        L36:
            return r0
    }

    public final byte[] dpInfoData() {
            r0 = this;
            byte[] r0 = r0._dpInfoData
            return r0
    }

    public final long identifier() {
            r2 = this;
            long r0 = r2._identifier
            return r0
    }

    public final byte[] sinf2Data() {
            r0 = this;
            byte[] r0 = r0._sinf2Data
            return r0
    }

    public final byte[] sinfData() {
            r0 = this;
            byte[] r0 = r0._sinfData
            return r0
    }
}
