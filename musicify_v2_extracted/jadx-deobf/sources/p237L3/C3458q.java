package p237L3;

import android.text.TextUtils;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p047C3.C0497K;
import p047C3.C0506U;
import p047C3.C0519d0;
import p113F4.C1274f;
import p113F4.C1276h;
import p195J3.C2531w;
import p521Z3.C8175E;
import p521Z3.C8196j;
import p521Z3.InterfaceC8176F;
import p521Z3.InterfaceC8183M;
import p521Z3.InterfaceC8200n;
import p521Z3.InterfaceC8201o;
import p521Z3.InterfaceC8202p;
import p924w4.C24299e;
import p924w4.C24309o;
import p987z3.C25700A;
import p987z3.C25701B;
import p987z3.C25739r;

/* JADX INFO: renamed from: L3.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3458q implements InterfaceC8200n {

    /* JADX INFO: renamed from: i */
    public static final Pattern f11689i = Pattern.compile("LOCAL:([^,]+)");

    /* JADX INFO: renamed from: j */
    public static final Pattern f11690j = Pattern.compile("MPEGTS:(-?\\d+)");

    /* JADX INFO: renamed from: a */
    public final String f11691a;

    /* JADX INFO: renamed from: b */
    public final C0506U f11692b;

    /* JADX INFO: renamed from: d */
    public final C24299e f11694d;

    /* JADX INFO: renamed from: e */
    public final boolean f11695e;

    /* JADX INFO: renamed from: f */
    public InterfaceC8202p f11696f;

    /* JADX INFO: renamed from: h */
    public int f11698h;

    /* JADX INFO: renamed from: c */
    public final C0497K f11693c = new C0497K();

    /* JADX INFO: renamed from: g */
    public byte[] f11697g = new byte[1024];

    public C3458q(String str, C0506U c0506u, C24299e c24299e, boolean z10) {
        this.f11691a = str;
        this.f11692b = c0506u;
        this.f11694d = c24299e;
        this.f11695e = z10;
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: a */
    public final void mo2597a(InterfaceC8202p interfaceC8202p) {
        if (this.f11695e) {
            interfaceC8202p = new C24309o(interfaceC8202p, this.f11694d);
        }
        this.f11696f = interfaceC8202p;
        interfaceC8202p.mo5365b(new InterfaceC8176F.b(C16311C.TIME_UNSET));
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: b */
    public final boolean mo2598b(InterfaceC8201o interfaceC8201o) throws IOException {
        C8196j c8196j = (C8196j) interfaceC8201o;
        c8196j.peekFully(this.f11697g, 0, 6, false);
        byte[] bArr = this.f11697g;
        C0497K c0497k = this.f11693c;
        c0497k.m881L(bArr, 6);
        if (C1276h.m2235a(c0497k)) {
            return true;
        }
        c8196j.peekFully(this.f11697g, 6, 3, false);
        c0497k.m881L(this.f11697g, 9);
        return C1276h.m2235a(c0497k);
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: c */
    public final int mo2599c(InterfaceC8201o interfaceC8201o, C8175E c8175e) throws IOException {
        String strM895n;
        this.f11696f.getClass();
        int i10 = (int) ((C8196j) interfaceC8201o).f28488c;
        int i11 = this.f11698h;
        byte[] bArr = this.f11697g;
        if (i11 == bArr.length) {
            this.f11697g = Arrays.copyOf(bArr, ((i10 != -1 ? i10 : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.f11697g;
        int i12 = this.f11698h;
        int i13 = ((C8196j) interfaceC8201o).read(bArr2, i12, bArr2.length - i12);
        if (i13 != -1) {
            int i14 = this.f11698h + i13;
            this.f11698h = i14;
            if (i10 == -1 || i14 != i10) {
                return 0;
            }
        }
        C0497K c0497k = new C0497K(this.f11697g);
        C1276h.m2238d(c0497k);
        String strM895n2 = c0497k.m895n(StandardCharsets.UTF_8);
        long jM977V = 0;
        long jM2237c = 0;
        while (true) {
            Matcher matcher = null;
            if (TextUtils.isEmpty(strM895n2)) {
                while (true) {
                    String strM895n3 = c0497k.m895n(StandardCharsets.UTF_8);
                    if (strM895n3 == null) {
                        break;
                    }
                    if (C1276h.f3885a.matcher(strM895n3).matches()) {
                        do {
                            strM895n = c0497k.m895n(StandardCharsets.UTF_8);
                            if (strM895n == null) {
                                break;
                            }
                        } while (!strM895n.isEmpty());
                    } else {
                        Matcher matcher2 = C1274f.f3859a.matcher(strM895n3);
                        if (matcher2.matches()) {
                            matcher = matcher2;
                            break;
                        }
                    }
                }
                if (matcher == null) {
                    m5389f(0L);
                    return -1;
                }
                String strGroup = matcher.group(1);
                strGroup.getClass();
                long jM2237c2 = C1276h.m2237c(strGroup);
                int i15 = C0519d0.f1713a;
                long jM930b = this.f11692b.m930b(C0519d0.m977V((jM977V + jM2237c2) - jM2237c, 90000L, 1000000L, RoundingMode.DOWN) % 8589934592L);
                InterfaceC8183M interfaceC8183MM5389f = m5389f(jM930b - jM2237c2);
                byte[] bArr3 = this.f11697g;
                int i16 = this.f11698h;
                C0497K c0497k2 = this.f11693c;
                c0497k2.m881L(bArr3, i16);
                interfaceC8183MM5389f.mo7219b(this.f11698h, c0497k2);
                interfaceC8183MM5389f.mo5384e(jM930b, 1, this.f11698h, 0, null);
                return -1;
            }
            if (strM895n2.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher3 = f11689i.matcher(strM895n2);
                if (!matcher3.find()) {
                    throw C25701B.m32071a(null, "X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(strM895n2));
                }
                Matcher matcher4 = f11690j.matcher(strM895n2);
                if (!matcher4.find()) {
                    throw C25701B.m32071a(null, "X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(strM895n2));
                }
                String strGroup2 = matcher3.group(1);
                strGroup2.getClass();
                jM2237c = C1276h.m2237c(strGroup2);
                String strGroup3 = matcher4.group(1);
                strGroup3.getClass();
                long j10 = Long.parseLong(strGroup3);
                int i17 = C0519d0.f1713a;
                jM977V = C0519d0.m977V(j10, 1000000L, 90000L, RoundingMode.DOWN);
            }
            strM895n2 = c0497k.m895n(StandardCharsets.UTF_8);
        }
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceC8183M m5389f(long j10) {
        InterfaceC8183M interfaceC8183MTrack = this.f11696f.track(0, 3);
        C25739r.a aVar = new C25739r.a();
        aVar.f88893n = C25700A.m32069n(MimeTypes.TEXT_VTT);
        aVar.f88883d = this.f11691a;
        aVar.f88898s = j10;
        C2531w.m4039a(aVar, interfaceC8183MTrack);
        this.f11696f.endTracks();
        return interfaceC8183MTrack;
    }

    @Override // p521Z3.InterfaceC8200n
    public final void seek(long j10, long j11) {
        throw new IllegalStateException();
    }

    @Override // p521Z3.InterfaceC8200n
    public final void release() {
    }
}
