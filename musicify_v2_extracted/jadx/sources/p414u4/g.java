package p414u4;

import C3.K;
import Uf.E;
import Z3.P;
import com.apple.android.music.playback.player.AudioVariantThreshold;
import com.apple.mediaservices.amskit.bindings.IMescalProvider;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import p509z3.A;
import p509z3.B;
import p509z3.r;
import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends h {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final byte[] f76450o = {79, 112, 117, 115, 72, 101, 97, IMescalProvider.accountCreate};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final byte[] f76451p = {79, 112, 117, 115, 84, 97, 103, 115};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f76452n;

    public static boolean e(K k10, byte[] bArr) {
        if (k10.a() < bArr.length) {
            return false;
        }
        int i10 = k10.f1639b;
        byte[] bArr2 = new byte[bArr.length];
        k10.k(bArr2, 0, bArr.length);
        k10.N(i10);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // p414u4.h
    public final long b(K k10) {
        byte[] bArr = k10.f1638a;
        return (((long) this.f76461i) * Nj.K.f(bArr[0], bArr.length > 1 ? bArr[1] : (byte) 0)) / 1000000;
    }

    @Override // p414u4.h
    public final boolean c(K k10, long j10, h.a aVar) throws B {
        if (e(k10, f76450o)) {
            byte[] bArrCopyOf = Arrays.copyOf(k10.f1638a, k10.f1640c);
            int i10 = bArrCopyOf[9] & 255;
            ArrayList arrayListD = Nj.K.d(bArrCopyOf);
            if (aVar.f76465a == null) {
                r.a aVar2 = new r.a();
                aVar2.f86958m = A.n("audio/ogg");
                aVar2.f86959n = A.n(MimeTypes.AUDIO_OPUS);
                aVar2.f86931F = i10;
                aVar2.f86932G = AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS;
                aVar2.f86962q = arrayListD;
                aVar.f76465a = new r(aVar2);
                return true;
            }
        } else {
            if (!e(k10, f76451p)) {
                aVar.f76465a.getClass();
                return false;
            }
            aVar.f76465a.getClass();
            if (!this.f76452n) {
                this.f76452n = true;
                k10.O(8);
                z zVarB = P.b(E.A(P.c(k10, false, false).f28010a));
                if (zVarB != null) {
                    r.a aVarA = aVar.f76465a.a();
                    aVarA.f86957k = zVarB.b(aVar.f76465a.l);
                    aVar.f76465a = new r(aVarA);
                    return true;
                }
            }
        }
        return true;
    }

    @Override // p414u4.h
    public final void d(boolean z10) {
        super.d(z10);
        if (z10) {
            this.f76452n = false;
        }
    }
}
