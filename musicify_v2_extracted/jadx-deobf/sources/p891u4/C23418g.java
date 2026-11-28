package p891u4;

import com.apple.android.music.playback.player.AudioVariantThreshold;
import com.apple.mediaservices.amskit.bindings.IMescalProvider;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import p047C3.C0497K;
import p292Nj.C4060K;
import p434Uf.AbstractC6765E;
import p521Z3.C8186P;
import p987z3.C25700A;
import p987z3.C25701B;
import p987z3.C25739r;
import p987z3.C25747z;

/* JADX INFO: renamed from: u4.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23418g extends AbstractC23419h {

    /* JADX INFO: renamed from: o */
    public static final byte[] f78197o = {79, 112, 117, 115, 72, 101, 97, IMescalProvider.accountCreate};

    /* JADX INFO: renamed from: p */
    public static final byte[] f78198p = {79, 112, 117, 115, 84, 97, 103, 115};

    /* JADX INFO: renamed from: n */
    public boolean f78199n;

    /* JADX INFO: renamed from: e */
    public static boolean m29711e(C0497K c0497k, byte[] bArr) {
        if (c0497k.m885a() < bArr.length) {
            return false;
        }
        int i10 = c0497k.f1632b;
        byte[] bArr2 = new byte[bArr.length];
        c0497k.m892k(bArr2, 0, bArr.length);
        c0497k.m883N(i10);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // p891u4.AbstractC23419h
    /* JADX INFO: renamed from: b */
    public final long mo29703b(C0497K c0497k) {
        byte[] bArr = c0497k.f1631a;
        return (((long) this.f78208i) * C4060K.m6154f(bArr[0], bArr.length > 1 ? bArr[1] : (byte) 0)) / 1000000;
    }

    @Override // p891u4.AbstractC23419h
    /* JADX INFO: renamed from: c */
    public final boolean mo29704c(C0497K c0497k, long j10, AbstractC23419h.a aVar) throws C25701B {
        if (m29711e(c0497k, f78197o)) {
            byte[] bArrCopyOf = Arrays.copyOf(c0497k.f1631a, c0497k.f1633c);
            int i10 = bArrCopyOf[9] & 255;
            ArrayList arrayListM6152d = C4060K.m6152d(bArrCopyOf);
            if (aVar.f78213a == null) {
                C25739r.a aVar2 = new C25739r.a();
                aVar2.f88892m = C25700A.m32069n("audio/ogg");
                aVar2.f88893n = C25700A.m32069n(MimeTypes.AUDIO_OPUS);
                aVar2.f88864F = i10;
                aVar2.f88865G = AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS;
                aVar2.f88896q = arrayListM6152d;
                aVar.f78213a = new C25739r(aVar2);
                return true;
            }
        } else {
            if (!m29711e(c0497k, f78198p)) {
                aVar.f78213a.getClass();
                return false;
            }
            aVar.f78213a.getClass();
            if (!this.f78199n) {
                this.f78199n = true;
                c0497k.m884O(8);
                C25747z c25747zM10705b = C8186P.m10705b(AbstractC6765E.m9117A(C8186P.m10706c(c0497k, false, false).f28406a));
                if (c25747zM10705b != null) {
                    C25739r.a aVarM32155a = aVar.f78213a.m32155a();
                    aVarM32155a.f88890k = c25747zM10705b.m32177b(aVar.f78213a.f88844l);
                    aVar.f78213a = new C25739r(aVarM32155a);
                    return true;
                }
            }
        }
        return true;
    }

    @Override // p891u4.AbstractC23419h
    /* JADX INFO: renamed from: d */
    public final void mo29705d(boolean z10) {
        super.mo29705d(z10);
        if (z10) {
            this.f78199n = false;
        }
    }
}
