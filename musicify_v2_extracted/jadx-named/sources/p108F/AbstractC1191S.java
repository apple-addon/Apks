package p108F;

import com.google.android.exoplayer2.util.Log;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p129G.C1476a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: F.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1191S<E> {

    /* JADX INFO: renamed from: a */
    public long[] f3541a = C1195W.f3562a;

    /* JADX INFO: renamed from: b */
    public Object[] f3542b = C1476a.f4547c;

    /* JADX INFO: renamed from: c */
    public long[] f3543c = C1200a0.f3593a;

    /* JADX INFO: renamed from: d */
    public int f3544d = Log.LOG_LEVEL_OFF;

    /* JADX INFO: renamed from: e */
    public int f3545e = Log.LOG_LEVEL_OFF;

    /* JADX INFO: renamed from: f */
    public int f3546f;

    /* JADX INFO: renamed from: g */
    public int f3547g;

    /* JADX INFO: renamed from: F.S$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<E, CharSequence> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC1191S<E> f3548a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC1191S<E> abstractC1191S) {
            super(1);
            this.f3548a = abstractC1191S;
        }

        @Override // p803oi.InterfaceC21233l
        public final CharSequence invoke(Object obj) {
            return obj == this.f3548a ? "(this)" : String.valueOf(obj);
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m2068a(E e10) {
        int iNumberOfTrailingZeros;
        int iHashCode = (e10 != null ? e10.hashCode() : 0) * (-862048943);
        int i10 = iHashCode ^ (iHashCode << 16);
        int i11 = i10 & 127;
        int i12 = this.f3546f;
        int i13 = (i10 >>> 7) & i12;
        int i14 = 0;
        loop0: while (true) {
            long[] jArr = this.f3541a;
            int i15 = i13 >> 3;
            int i16 = (i13 & 7) << 3;
            long j10 = ((jArr[i15 + 1] << (64 - i16)) & ((-i16) >> 63)) | (jArr[i15] >>> i16);
            long j11 = (((long) i11) * 72340172838076673L) ^ j10;
            for (long j12 = (~j11) & (j11 - 72340172838076673L) & (-9187201950435737472L); j12 != 0; j12 &= j12 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j12) >> 3) + i13) & i12;
                if (C19981l.m26521c(this.f3542b[iNumberOfTrailingZeros], e10)) {
                    break loop0;
                }
            }
            if ((j10 & ((~j10) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i14 += 8;
            i13 = (i13 + i14) & i12;
        }
        return iNumberOfTrailingZeros >= 0;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0056 A[LOOP:0: B:14:0x001d->B:26:0x0056, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1191S)) {
            return false;
        }
        AbstractC1191S abstractC1191S = (AbstractC1191S) obj;
        if (abstractC1191S.f3547g != this.f3547g) {
            return false;
        }
        Object[] objArr = this.f3542b;
        long[] jArr = this.f3541a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128 && !abstractC1191S.m2068a(objArr[(i10 << 3) + i12])) {
                            return false;
                        }
                        j10 >>= 8;
                    }
                    if (i11 == 8) {
                        if (i10 != length) {
                            i10++;
                        }
                    }
                } else if (i10 != length) {
                    i10++;
                }
            }
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = (this.f3546f * 31) + this.f3547g;
        Object[] objArr = this.f3542b;
        long[] jArr = this.f3541a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            Object obj = objArr[(i10 << 3) + i12];
                            if (!C19981l.m26521c(obj, this)) {
                                iHashCode += obj != null ? obj.hashCode() : 0;
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        return iHashCode;
                    }
                }
                if (i10 != length) {
                    i10++;
                }
            }
        }
        return iHashCode;
    }

    public final String toString() {
        a aVar = new a(this);
        StringBuilder sb2 = new StringBuilder("[");
        Object[] objArr = this.f3542b;
        long[] jArr = this.f3543c;
        int i10 = this.f3545e;
        int i11 = 0;
        while (i10 != Integer.MAX_VALUE) {
            int i12 = (int) ((jArr[i10] >> 31) & 2147483647L);
            Object obj = objArr[i10];
            if (i11 == -1) {
                sb2.append((CharSequence) "...");
                String string = sb2.toString();
                C19981l.m26524f(string, "toString(...)");
                return string;
            }
            if (i11 != 0) {
                sb2.append((CharSequence) ", ");
            }
            sb2.append((CharSequence) aVar.invoke(obj));
            i11++;
            i10 = i12;
        }
        sb2.append((CharSequence) "]");
        String string2 = sb2.toString();
        C19981l.m26524f(string2, "toString(...)");
        return string2;
    }
}
