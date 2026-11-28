package p891u4;

import java.util.Arrays;
import p047C3.C0497K;
import p047C3.C0519d0;
import p112F3.C1255m;
import p521Z3.C8196j;
import p521Z3.C8205s;
import p521Z3.C8206t;
import p521Z3.C8207u;
import p521Z3.C8208v;
import p521Z3.InterfaceC8176F;
import p987z3.C25700A;
import p987z3.C25739r;

/* JADX INFO: renamed from: u4.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23413b extends AbstractC23419h {

    /* JADX INFO: renamed from: n */
    public C8208v f78176n;

    /* JADX INFO: renamed from: o */
    public a f78177o;

    /* JADX INFO: renamed from: u4.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC23417f {

        /* JADX INFO: renamed from: a */
        public C8208v f78178a;

        /* JADX INFO: renamed from: b */
        public C8208v.a f78179b;

        /* JADX INFO: renamed from: c */
        public long f78180c;

        /* JADX INFO: renamed from: d */
        public long f78181d;

        @Override // p891u4.InterfaceC23417f
        /* JADX INFO: renamed from: a */
        public final long mo29702a(C8196j c8196j) {
            long j10 = this.f78181d;
            if (j10 < 0) {
                return -1L;
            }
            long j11 = -(j10 + 2);
            this.f78181d = -1L;
            return j11;
        }

        @Override // p891u4.InterfaceC23417f
        public final InterfaceC8176F createSeekMap() {
            C1255m.m2211y(this.f78180c != -1);
            return new C8207u(this.f78178a, this.f78180c);
        }

        @Override // p891u4.InterfaceC23417f
        public final void startSeek(long j10) {
            long[] jArr = this.f78179b.f28533a;
            this.f78181d = jArr[C0519d0.m992f(jArr, j10, true)];
        }
    }

    @Override // p891u4.AbstractC23419h
    /* JADX INFO: renamed from: b */
    public final long mo29703b(C0497K c0497k) {
        byte[] bArr = c0497k.f1631a;
        if (bArr[0] != -1) {
            return -1L;
        }
        int i10 = (bArr[2] & 255) >> 4;
        if (i10 == 6 || i10 == 7) {
            c0497k.m884O(4);
            c0497k.m878I();
        }
        int iM10744b = C8205s.m10744b(i10, c0497k);
        c0497k.m883N(0);
        return iM10744b;
    }

    @Override // p891u4.AbstractC23419h
    /* JADX INFO: renamed from: c */
    public final boolean mo29704c(C0497K c0497k, long j10, AbstractC23419h.a aVar) {
        byte[] bArr = c0497k.f1631a;
        C8208v c8208v = this.f78176n;
        if (c8208v == null) {
            C8208v c8208v2 = new C8208v(bArr, 17);
            this.f78176n = c8208v2;
            C25739r.a aVarM32155a = c8208v2.m10749c(Arrays.copyOfRange(bArr, 9, c0497k.f1633c), null).m32155a();
            aVarM32155a.f88892m = C25700A.m32069n("audio/ogg");
            aVar.f78213a = new C25739r(aVarM32155a);
            return true;
        }
        byte b10 = bArr[0];
        if ((b10 & 127) != 3) {
            if (b10 != -1) {
                return true;
            }
            a aVar2 = this.f78177o;
            if (aVar2 != null) {
                aVar2.f78180c = j10;
                aVar.f78214b = aVar2;
            }
            aVar.f78213a.getClass();
            return false;
        }
        C8208v.a aVarM10745a = C8206t.m10745a(c0497k);
        C8208v c8208v3 = new C8208v(c8208v.f28521a, c8208v.f28522b, c8208v.f28523c, c8208v.f28524d, c8208v.f28525e, c8208v.f28527g, c8208v.f28528h, c8208v.f28530j, aVarM10745a, c8208v.f28532l);
        this.f78176n = c8208v3;
        a aVar3 = new a();
        aVar3.f78178a = c8208v3;
        aVar3.f78179b = aVarM10745a;
        aVar3.f78180c = -1L;
        aVar3.f78181d = -1L;
        this.f78177o = aVar3;
        return true;
    }

    @Override // p891u4.AbstractC23419h
    /* JADX INFO: renamed from: d */
    public final void mo29705d(boolean z10) {
        super.mo29705d(z10);
        if (z10) {
            this.f78176n = null;
            this.f78177o = null;
        }
    }
}
