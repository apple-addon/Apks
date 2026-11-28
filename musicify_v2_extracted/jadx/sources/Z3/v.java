package Z3;

import C3.d0;
import com.apple.android.music.playback.player.AudioVariantThreshold;
import com.google.android.exoplayer2.util.MimeTypes;
import java.nio.ByteOrder;
import java.util.Collections;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f28127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f28128e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f28129f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f28130g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f28131h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f28132i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f28133j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f28134k;
    public final p509z3.z l;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long[] f28135a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long[] f28136b;

        public a(long[] jArr, long[] jArr2) {
            this.f28135a = jArr;
            this.f28136b = jArr2;
        }
    }

    public v(byte[] bArr, int i10) {
        C3.I i11 = new C3.I(bArr, bArr.length);
        i11.m(i10 * 8);
        this.f28124a = i11.g(16);
        this.f28125b = i11.g(16);
        this.f28126c = i11.g(24);
        this.f28127d = i11.g(24);
        int iG = i11.g(20);
        this.f28128e = iG;
        this.f28129f = d(iG);
        this.f28130g = i11.g(3) + 1;
        int iG2 = i11.g(5) + 1;
        this.f28131h = iG2;
        this.f28132i = a(iG2);
        this.f28133j = i11.i(36);
        this.f28134k = null;
        this.l = null;
    }

    public static int a(int i10) {
        if (i10 == 8) {
            return 1;
        }
        if (i10 == 12) {
            return 2;
        }
        if (i10 == 16) {
            return 4;
        }
        if (i10 == 20) {
            return 5;
        }
        if (i10 != 24) {
            return i10 != 32 ? -1 : 7;
        }
        return 6;
    }

    public static int d(int i10) {
        switch (i10) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_LOSSLESS /* 44100 */:
                return 9;
            case AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS /* 48000 */:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public final long b() {
        long j10 = this.f28133j;
        return j10 == 0 ? com.google.android.exoplayer2.C.TIME_UNSET : (j10 * 1000000) / ((long) this.f28128e);
    }

    public final p509z3.r c(byte[] bArr, p509z3.z zVar) {
        bArr[4] = -128;
        int i10 = this.f28127d;
        if (i10 <= 0) {
            i10 = -1;
        }
        p509z3.z zVar2 = this.l;
        if (zVar2 != null) {
            zVar = zVar2.b(zVar);
        }
        z3.r.a aVar = new z3.r.a();
        aVar.f86959n = p509z3.A.n(MimeTypes.AUDIO_FLAC);
        aVar.f86960o = i10;
        aVar.f86931F = this.f28130g;
        aVar.f86932G = this.f28128e;
        int i11 = d0.f1720a;
        aVar.f86933H = d0.A(this.f28131h, ByteOrder.LITTLE_ENDIAN);
        aVar.f86962q = Collections.singletonList(bArr);
        aVar.f86957k = zVar;
        return new p509z3.r(aVar);
    }

    public v(int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, a aVar, p509z3.z zVar) {
        this.f28124a = i10;
        this.f28125b = i11;
        this.f28126c = i12;
        this.f28127d = i13;
        this.f28128e = i14;
        this.f28129f = d(i14);
        this.f28130g = i15;
        this.f28131h = i16;
        this.f28132i = a(i16);
        this.f28133j = j10;
        this.f28134k = aVar;
        this.l = zVar;
    }
}
