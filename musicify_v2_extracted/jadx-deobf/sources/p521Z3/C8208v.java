package p521Z3;

import com.apple.android.music.playback.player.AudioVariantThreshold;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.nio.ByteOrder;
import java.util.Collections;
import p047C3.C0495I;
import p047C3.C0519d0;
import p987z3.C25700A;
import p987z3.C25739r;
import p987z3.C25747z;

/* JADX INFO: renamed from: Z3.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8208v {

    /* JADX INFO: renamed from: a */
    public final int f28521a;

    /* JADX INFO: renamed from: b */
    public final int f28522b;

    /* JADX INFO: renamed from: c */
    public final int f28523c;

    /* JADX INFO: renamed from: d */
    public final int f28524d;

    /* JADX INFO: renamed from: e */
    public final int f28525e;

    /* JADX INFO: renamed from: f */
    public final int f28526f;

    /* JADX INFO: renamed from: g */
    public final int f28527g;

    /* JADX INFO: renamed from: h */
    public final int f28528h;

    /* JADX INFO: renamed from: i */
    public final int f28529i;

    /* JADX INFO: renamed from: j */
    public final long f28530j;

    /* JADX INFO: renamed from: k */
    public final a f28531k;

    /* JADX INFO: renamed from: l */
    public final C25747z f28532l;

    /* JADX INFO: renamed from: Z3.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final long[] f28533a;

        /* JADX INFO: renamed from: b */
        public final long[] f28534b;

        public a(long[] jArr, long[] jArr2) {
            this.f28533a = jArr;
            this.f28534b = jArr2;
        }
    }

    public C8208v(byte[] bArr, int i10) {
        C0495I c0495i = new C0495I(bArr, bArr.length);
        c0495i.m861m(i10 * 8);
        this.f28521a = c0495i.m855g(16);
        this.f28522b = c0495i.m855g(16);
        this.f28523c = c0495i.m855g(24);
        this.f28524d = c0495i.m855g(24);
        int iM855g = c0495i.m855g(20);
        this.f28525e = iM855g;
        this.f28526f = m10747d(iM855g);
        this.f28527g = c0495i.m855g(3) + 1;
        int iM855g2 = c0495i.m855g(5) + 1;
        this.f28528h = iM855g2;
        this.f28529i = m10746a(iM855g2);
        this.f28530j = c0495i.m857i(36);
        this.f28531k = null;
        this.f28532l = null;
    }

    /* JADX INFO: renamed from: a */
    public static int m10746a(int i10) {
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

    /* JADX INFO: renamed from: d */
    public static int m10747d(int i10) {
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

    /* JADX INFO: renamed from: b */
    public final long m10748b() {
        long j10 = this.f28530j;
        return j10 == 0 ? C16311C.TIME_UNSET : (j10 * 1000000) / ((long) this.f28525e);
    }

    /* JADX INFO: renamed from: c */
    public final C25739r m10749c(byte[] bArr, C25747z c25747z) {
        bArr[4] = -128;
        int i10 = this.f28524d;
        if (i10 <= 0) {
            i10 = -1;
        }
        C25747z c25747z2 = this.f28532l;
        if (c25747z2 != null) {
            c25747z = c25747z2.m32177b(c25747z);
        }
        C25739r.a aVar = new C25739r.a();
        aVar.f88893n = C25700A.m32069n(MimeTypes.AUDIO_FLAC);
        aVar.f88894o = i10;
        aVar.f88864F = this.f28527g;
        aVar.f88865G = this.f28525e;
        int i11 = C0519d0.f1713a;
        aVar.f88866H = C0519d0.m956A(this.f28528h, ByteOrder.LITTLE_ENDIAN);
        aVar.f88896q = Collections.singletonList(bArr);
        aVar.f88890k = c25747z;
        return new C25739r(aVar);
    }

    public C8208v(int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, a aVar, C25747z c25747z) {
        this.f28521a = i10;
        this.f28522b = i11;
        this.f28523c = i12;
        this.f28524d = i13;
        this.f28525e = i14;
        this.f28526f = m10747d(i14);
        this.f28527g = i15;
        this.f28528h = i16;
        this.f28529i = m10746a(i16);
        this.f28530j = j10;
        this.f28531k = aVar;
        this.f28532l = c25747z;
    }
}
