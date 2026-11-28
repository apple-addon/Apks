package L3;

import C3.K;
import C3.U;
import C3.d0;
import J3.C1365w;
import Z3.C2802j;
import Z3.E;
import Z3.F;
import Z3.InterfaceC2806n;
import Z3.InterfaceC2807o;
import Z3.InterfaceC2808p;
import Z3.M;
import android.text.TextUtils;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p509z3.A;
import p509z3.B;
import p509z3.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q implements InterfaceC2806n {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Pattern f11557i = Pattern.compile("LOCAL:([^,]+)");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Pattern f11558j = Pattern.compile("MPEGTS:(-?\\d+)");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U f11560b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p450w4.e f11562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f11563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InterfaceC2808p f11564f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11566h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final K f11561c = new K();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f11565g = new byte[1024];

    public q(String str, U u9, p450w4.e eVar, boolean z10) {
        this.f11559a = str;
        this.f11560b = u9;
        this.f11562d = eVar;
        this.f11563e = z10;
    }

    @Override // Z3.InterfaceC2806n
    public final void a(InterfaceC2808p interfaceC2808p) {
        if (this.f11563e) {
            interfaceC2808p = new p450w4.o(interfaceC2808p, this.f11562d);
        }
        this.f11564f = interfaceC2808p;
        interfaceC2808p.b(new F.b(C.TIME_UNSET));
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(InterfaceC2807o interfaceC2807o) throws IOException {
        C2802j c2802j = (C2802j) interfaceC2807o;
        c2802j.peekFully(this.f11565g, 0, 6, false);
        byte[] bArr = this.f11565g;
        K k10 = this.f11561c;
        k10.L(bArr, 6);
        if (F4.h.a(k10)) {
            return true;
        }
        c2802j.peekFully(this.f11565g, 6, 3, false);
        k10.L(this.f11565g, 9);
        return F4.h.a(k10);
    }

    @Override // Z3.InterfaceC2806n
    public final int c(InterfaceC2807o interfaceC2807o, E e10) throws IOException {
        String strN;
        this.f11564f.getClass();
        int i10 = (int) ((C2802j) interfaceC2807o).f28091c;
        int i11 = this.f11566h;
        byte[] bArr = this.f11565g;
        if (i11 == bArr.length) {
            this.f11565g = Arrays.copyOf(bArr, ((i10 != -1 ? i10 : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.f11565g;
        int i12 = this.f11566h;
        int i13 = ((C2802j) interfaceC2807o).read(bArr2, i12, bArr2.length - i12);
        if (i13 != -1) {
            int i14 = this.f11566h + i13;
            this.f11566h = i14;
            if (i10 == -1 || i14 != i10) {
                return 0;
            }
        }
        K k10 = new K(this.f11565g);
        F4.h.d(k10);
        String strN2 = k10.n(StandardCharsets.UTF_8);
        long jV = 0;
        long jC = 0;
        while (true) {
            Matcher matcher = null;
            if (TextUtils.isEmpty(strN2)) {
                while (true) {
                    String strN3 = k10.n(StandardCharsets.UTF_8);
                    if (strN3 == null) {
                        break;
                    }
                    if (F4.h.f3872a.matcher(strN3).matches()) {
                        do {
                            strN = k10.n(StandardCharsets.UTF_8);
                            if (strN == null) {
                                break;
                            }
                        } while (!strN.isEmpty());
                    } else {
                        Matcher matcher2 = F4.f.f3846a.matcher(strN3);
                        if (matcher2.matches()) {
                            matcher = matcher2;
                            break;
                        }
                    }
                }
                if (matcher == null) {
                    f(0L);
                    return -1;
                }
                String strGroup = matcher.group(1);
                strGroup.getClass();
                long jC2 = F4.h.c(strGroup);
                int i15 = d0.f1720a;
                long jB = this.f11560b.b(d0.V((jV + jC2) - jC, 90000L, 1000000L, RoundingMode.DOWN) % 8589934592L);
                M mF = f(jB - jC2);
                byte[] bArr3 = this.f11565g;
                int i16 = this.f11566h;
                K k11 = this.f11561c;
                k11.L(bArr3, i16);
                mF.b(this.f11566h, k11);
                mF.e(jB, 1, this.f11566h, 0, null);
                return -1;
            }
            if (strN2.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher3 = f11557i.matcher(strN2);
                if (!matcher3.find()) {
                    throw B.a(null, "X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(strN2));
                }
                Matcher matcher4 = f11558j.matcher(strN2);
                if (!matcher4.find()) {
                    throw B.a(null, "X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(strN2));
                }
                String strGroup2 = matcher3.group(1);
                strGroup2.getClass();
                jC = F4.h.c(strGroup2);
                String strGroup3 = matcher4.group(1);
                strGroup3.getClass();
                long j10 = Long.parseLong(strGroup3);
                int i17 = d0.f1720a;
                jV = d0.V(j10, 1000000L, 90000L, RoundingMode.DOWN);
            }
            strN2 = k10.n(StandardCharsets.UTF_8);
        }
    }

    public final M f(long j10) {
        M mTrack = this.f11564f.track(0, 3);
        r.a aVar = new r.a();
        aVar.f86959n = A.n(MimeTypes.TEXT_VTT);
        aVar.f86950d = this.f11559a;
        aVar.f86964s = j10;
        C1365w.a(aVar, mTrack);
        this.f11564f.endTracks();
        return mTrack;
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long j10, long j11) {
        throw new IllegalStateException();
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
    }
}
