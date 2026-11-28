package com.google.protobuf;

import com.google.android.exoplayer2.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import p195J3.C2519q;

/* JADX INFO: renamed from: com.google.protobuf.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC17991i {

    /* JADX INFO: renamed from: a */
    public int f57341a;

    /* JADX INFO: renamed from: b */
    public final int f57342b = 100;

    /* JADX INFO: renamed from: c */
    public final int f57343c = Log.LOG_LEVEL_OFF;

    /* JADX INFO: renamed from: d */
    public C17993j f57344d;

    /* JADX INFO: renamed from: com.google.protobuf.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC17991i {

        /* JADX INFO: renamed from: e */
        public final byte[] f57345e;

        /* JADX INFO: renamed from: f */
        public int f57346f;

        /* JADX INFO: renamed from: g */
        public int f57347g;

        /* JADX INFO: renamed from: h */
        public int f57348h;

        /* JADX INFO: renamed from: i */
        public final int f57349i;

        /* JADX INFO: renamed from: j */
        public int f57350j;

        /* JADX INFO: renamed from: k */
        public int f57351k = Log.LOG_LEVEL_OFF;

        public a(byte[] bArr, int i10, int i11, boolean z10) {
            this.f57345e = bArr;
            this.f57346f = i11 + i10;
            this.f57348h = i10;
            this.f57349i = i10;
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: A */
        public final long mo23456A() throws IOException {
            return m23487K();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: B */
        public final int mo23457B() throws IOException {
            return AbstractC17991i.m23451c(mo23484x());
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: C */
        public final long mo23458C() throws IOException {
            return AbstractC17991i.m23452d(m23488L());
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: D */
        public final String mo23459D() throws IOException {
            int iMo23484x = mo23484x();
            if (iMo23484x > 0) {
                int i10 = this.f57346f;
                int i11 = this.f57348h;
                if (iMo23484x <= i10 - i11) {
                    String str = new String(this.f57345e, i11, iMo23484x, C17949K.f57250a);
                    this.f57348h += iMo23484x;
                    return str;
                }
            }
            if (iMo23484x == 0) {
                return "";
            }
            if (iMo23484x < 0) {
                throw C17951L.m23288f();
            }
            throw C17951L.m23290h();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: E */
        public final String mo23460E() throws IOException {
            int iMo23484x = mo23484x();
            if (iMo23484x > 0) {
                int i10 = this.f57346f;
                int i11 = this.f57348h;
                if (iMo23484x <= i10 - i11) {
                    String strMo23393a = C17965S0.f57296a.mo23393a(this.f57345e, i11, iMo23484x);
                    this.f57348h += iMo23484x;
                    return strMo23393a;
                }
            }
            if (iMo23484x == 0) {
                return "";
            }
            if (iMo23484x <= 0) {
                throw C17951L.m23288f();
            }
            throw C17951L.m23290h();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: F */
        public final int mo23461F() throws IOException {
            if (mo23469g()) {
                this.f57350j = 0;
                return 0;
            }
            int iMo23484x = mo23484x();
            this.f57350j = iMo23484x;
            if ((iMo23484x >>> 3) != 0) {
                return iMo23484x;
            }
            throw C17951L.m23284b();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: G */
        public final int mo23462G() throws IOException {
            return mo23484x();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: H */
        public final long mo23463H() throws IOException {
            return m23488L();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: I */
        public final boolean mo23464I(int i10) throws IOException {
            int iMo23461F;
            int i11 = i10 & 7;
            int i12 = 0;
            if (i11 == 0) {
                int i13 = this.f57346f - this.f57348h;
                byte[] bArr = this.f57345e;
                if (i13 >= 10) {
                    while (i12 < 10) {
                        int i14 = this.f57348h;
                        this.f57348h = i14 + 1;
                        if (bArr[i14] < 0) {
                            i12++;
                        }
                    }
                    throw C17951L.m23287e();
                }
                while (i12 < 10) {
                    int i15 = this.f57348h;
                    if (i15 == this.f57346f) {
                        throw C17951L.m23290h();
                    }
                    this.f57348h = i15 + 1;
                    if (bArr[i15] < 0) {
                        i12++;
                    }
                }
                throw C17951L.m23287e();
                return true;
            }
            if (i11 == 1) {
                m23491O(8);
                return true;
            }
            if (i11 == 2) {
                m23491O(mo23484x());
                return true;
            }
            if (i11 != 3) {
                if (i11 == 4) {
                    return false;
                }
                if (i11 != 5) {
                    throw C17951L.m23286d();
                }
                m23491O(4);
                return true;
            }
            do {
                iMo23461F = mo23461F();
                if (iMo23461F == 0) {
                    break;
                }
            } while (mo23464I(iMo23461F));
            mo23465a(((i10 >>> 3) << 3) | 4);
            return true;
        }

        /* JADX INFO: renamed from: J */
        public final int m23486J() throws IOException {
            int i10 = this.f57348h;
            if (this.f57346f - i10 < 4) {
                throw C17951L.m23290h();
            }
            this.f57348h = i10 + 4;
            byte[] bArr = this.f57345e;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        /* JADX INFO: renamed from: K */
        public final long m23487K() throws IOException {
            int i10 = this.f57348h;
            if (this.f57346f - i10 < 8) {
                throw C17951L.m23290h();
            }
            this.f57348h = i10 + 8;
            byte[] bArr = this.f57345e;
            return ((((long) bArr[i10 + 1]) & 255) << 8) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48) | ((((long) bArr[i10 + 7]) & 255) << 56);
        }

        /* JADX INFO: renamed from: L */
        public final long m23488L() throws IOException {
            long j10;
            long j11;
            long j12;
            long j13;
            int i10 = this.f57348h;
            int i11 = this.f57346f;
            if (i11 != i10) {
                int i12 = i10 + 1;
                byte[] bArr = this.f57345e;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.f57348h = i12;
                    return b10;
                }
                if (i11 - i12 >= 9) {
                    int i13 = i10 + 2;
                    int i14 = (bArr[i12] << 7) ^ b10;
                    if (i14 < 0) {
                        j10 = i14 ^ (-128);
                    } else {
                        int i15 = i10 + 3;
                        int i16 = (bArr[i13] << 14) ^ i14;
                        if (i16 >= 0) {
                            j10 = i16 ^ 16256;
                            i13 = i15;
                        } else {
                            int i17 = i10 + 4;
                            int i18 = i16 ^ (bArr[i15] << 21);
                            if (i18 < 0) {
                                j13 = (-2080896) ^ i18;
                            } else {
                                long j14 = i18;
                                i13 = i10 + 5;
                                long j15 = j14 ^ (((long) bArr[i17]) << 28);
                                if (j15 >= 0) {
                                    j12 = 266354560;
                                } else {
                                    i17 = i10 + 6;
                                    long j16 = j15 ^ (((long) bArr[i13]) << 35);
                                    if (j16 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        i13 = i10 + 7;
                                        j15 = j16 ^ (((long) bArr[i17]) << 42);
                                        if (j15 >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            i17 = i10 + 8;
                                            j16 = j15 ^ (((long) bArr[i13]) << 49);
                                            if (j16 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                i13 = i10 + 9;
                                                long j17 = (j16 ^ (((long) bArr[i17]) << 56)) ^ 71499008037633920L;
                                                if (j17 < 0) {
                                                    int i19 = i10 + 10;
                                                    if (bArr[i13] >= 0) {
                                                        i13 = i19;
                                                    }
                                                }
                                                j10 = j17;
                                            }
                                        }
                                    }
                                    j13 = j11 ^ j16;
                                }
                                j10 = j12 ^ j15;
                            }
                            i13 = i17;
                            j10 = j13;
                        }
                    }
                    this.f57348h = i13;
                    return j10;
                }
            }
            return m23489M();
        }

        /* JADX INFO: renamed from: M */
        public final long m23489M() throws IOException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                int i11 = this.f57348h;
                if (i11 == this.f57346f) {
                    throw C17951L.m23290h();
                }
                this.f57348h = i11 + 1;
                byte b10 = this.f57345e[i11];
                j10 |= ((long) (b10 & 127)) << i10;
                if ((b10 & 128) == 0) {
                    return j10;
                }
            }
            throw C17951L.m23287e();
        }

        /* JADX INFO: renamed from: N */
        public final void m23490N() {
            int i10 = this.f57346f + this.f57347g;
            this.f57346f = i10;
            int i11 = i10 - this.f57349i;
            int i12 = this.f57351k;
            if (i11 <= i12) {
                this.f57347g = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f57347g = i13;
            this.f57346f = i10 - i13;
        }

        /* JADX INFO: renamed from: O */
        public final void m23491O(int i10) throws IOException {
            if (i10 >= 0) {
                int i11 = this.f57346f;
                int i12 = this.f57348h;
                if (i10 <= i11 - i12) {
                    this.f57348h = i12 + i10;
                    return;
                }
            }
            if (i10 >= 0) {
                throw C17951L.m23290h();
            }
            throw C17951L.m23288f();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: a */
        public final void mo23465a(int i10) throws C17951L {
            if (this.f57350j != i10) {
                throw C17951L.m23283a();
            }
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: e */
        public final int mo23467e() {
            int i10 = this.f57351k;
            if (i10 == Integer.MAX_VALUE) {
                return -1;
            }
            return i10 - mo23468f();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: f */
        public final int mo23468f() {
            return this.f57348h - this.f57349i;
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: g */
        public final boolean mo23469g() throws IOException {
            return this.f57348h == this.f57346f;
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: j */
        public final void mo23470j(int i10) {
            this.f57351k = i10;
            m23490N();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: k */
        public final int mo23471k(int i10) throws C17951L {
            if (i10 < 0) {
                throw C17951L.m23288f();
            }
            int iMo23468f = mo23468f() + i10;
            if (iMo23468f < 0) {
                throw C17951L.m23289g();
            }
            int i11 = this.f57351k;
            if (iMo23468f > i11) {
                throw C17951L.m23290h();
            }
            this.f57351k = iMo23468f;
            m23490N();
            return i11;
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: l */
        public final boolean mo23472l() throws IOException {
            return m23488L() != 0;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x002f A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:16:0x0031 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:17:0x0033  */
        /* JADX WARN: Code duplicated, block: B:20:0x003d  */
        /* JADX WARN: Code duplicated, block: B:22:0x0042  */
        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: m */
        public final AbstractC17989h.h mo23473m() throws IOException {
            byte[] bArrCopyOfRange;
            int iMo23484x = mo23484x();
            byte[] bArr = this.f57345e;
            if (iMo23484x > 0) {
                int i10 = this.f57346f;
                int i11 = this.f57348h;
                if (iMo23484x <= i10 - i11) {
                    AbstractC17989h.h hVarM23435f = AbstractC17989h.m23435f(bArr, i11, iMo23484x);
                    this.f57348h += iMo23484x;
                    return hVarM23435f;
                }
            }
            if (iMo23484x == 0) {
                return AbstractC17989h.f57332b;
            }
            if (iMo23484x > 0) {
                int i12 = this.f57346f;
                int i13 = this.f57348h;
                if (iMo23484x <= i12 - i13) {
                    int i14 = iMo23484x + i13;
                    this.f57348h = i14;
                    bArrCopyOfRange = Arrays.copyOfRange(bArr, i13, i14);
                } else {
                    if (iMo23484x <= 0) {
                        throw C17951L.m23290h();
                    }
                    if (iMo23484x == 0) {
                        throw C17951L.m23288f();
                    }
                    bArrCopyOfRange = C17949K.f57252c;
                }
            } else {
                if (iMo23484x <= 0) {
                    throw C17951L.m23290h();
                }
                if (iMo23484x == 0) {
                    throw C17951L.m23288f();
                }
                bArrCopyOfRange = C17949K.f57252c;
            }
            AbstractC17989h.h hVar = AbstractC17989h.f57332b;
            return new AbstractC17989h.h(bArrCopyOfRange);
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: n */
        public final double mo23474n() throws IOException {
            return Double.longBitsToDouble(m23487K());
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: o */
        public final int mo23475o() throws IOException {
            return mo23484x();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: p */
        public final int mo23476p() throws IOException {
            return m23486J();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: q */
        public final long mo23477q() throws IOException {
            return m23487K();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: r */
        public final float mo23478r() throws IOException {
            return Float.intBitsToFloat(m23486J());
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: s */
        public final void mo23479s(int i10, InterfaceC17988g0.a aVar, C18021x c18021x) throws IOException {
            m23466b();
            this.f57341a++;
            aVar.mergeFrom(this, c18021x);
            mo23465a((i10 << 3) | 4);
            this.f57341a--;
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: t */
        public final int mo23480t() throws IOException {
            return mo23484x();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: u */
        public final long mo23481u() throws IOException {
            return m23488L();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: v */
        public final <T extends InterfaceC17988g0> T mo23482v(InterfaceC18012s0<T> interfaceC18012s0, C18021x c18021x) throws IOException {
            int iMo23484x = mo23484x();
            m23466b();
            int iMo23471k = mo23471k(iMo23484x);
            this.f57341a++;
            T partialFrom = interfaceC18012s0.parsePartialFrom(this, c18021x);
            mo23465a(0);
            this.f57341a--;
            if (mo23467e() != 0) {
                throw C17951L.m23290h();
            }
            mo23470j(iMo23471k);
            return partialFrom;
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: w */
        public final void mo23483w(InterfaceC17988g0.a aVar, C18021x c18021x) throws IOException {
            int iMo23484x = mo23484x();
            m23466b();
            int iMo23471k = mo23471k(iMo23484x);
            this.f57341a++;
            aVar.mergeFrom(this, c18021x);
            mo23465a(0);
            this.f57341a--;
            if (mo23467e() != 0) {
                throw C17951L.m23290h();
            }
            mo23470j(iMo23471k);
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: x */
        public final int mo23484x() throws IOException {
            int i10;
            int i11 = this.f57348h;
            int i12 = this.f57346f;
            if (i12 != i11) {
                int i13 = i11 + 1;
                byte[] bArr = this.f57345e;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f57348h = i13;
                    return b10;
                }
                if (i12 - i13 >= 9) {
                    int i14 = i11 + 2;
                    int i15 = (bArr[i13] << 7) ^ b10;
                    if (i15 < 0) {
                        i10 = i15 ^ (-128);
                    } else {
                        int i16 = i11 + 3;
                        int i17 = (bArr[i14] << 14) ^ i15;
                        if (i17 >= 0) {
                            i10 = i17 ^ 16256;
                        } else {
                            int i18 = i11 + 4;
                            int i19 = i17 ^ (bArr[i16] << 21);
                            if (i19 < 0) {
                                i10 = (-2080896) ^ i19;
                            } else {
                                i16 = i11 + 5;
                                byte b11 = bArr[i18];
                                int i20 = (i19 ^ (b11 << 28)) ^ 266354560;
                                if (b11 < 0) {
                                    i18 = i11 + 6;
                                    if (bArr[i16] < 0) {
                                        i16 = i11 + 7;
                                        if (bArr[i18] < 0) {
                                            i18 = i11 + 8;
                                            if (bArr[i16] < 0) {
                                                i16 = i11 + 9;
                                                if (bArr[i18] < 0) {
                                                    int i21 = i11 + 10;
                                                    if (bArr[i16] >= 0) {
                                                        i14 = i21;
                                                        i10 = i20;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i10 = i20;
                                }
                                i10 = i20;
                            }
                            i14 = i18;
                        }
                        i14 = i16;
                    }
                    this.f57348h = i14;
                    return i10;
                }
            }
            return (int) m23489M();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: z */
        public final int mo23485z() throws IOException {
            return m23486J();
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.i$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC17991i {

        /* JADX INFO: renamed from: e */
        public final InputStream f57352e;

        /* JADX INFO: renamed from: f */
        public final byte[] f57353f;

        /* JADX INFO: renamed from: g */
        public int f57354g;

        /* JADX INFO: renamed from: h */
        public int f57355h;

        /* JADX INFO: renamed from: i */
        public int f57356i;

        /* JADX INFO: renamed from: j */
        public int f57357j;

        /* JADX INFO: renamed from: k */
        public int f57358k;

        /* JADX INFO: renamed from: l */
        public int f57359l = Log.LOG_LEVEL_OFF;

        public b(InputStream inputStream) {
            C17949K.m23276a(inputStream, "input");
            this.f57352e = inputStream;
            this.f57353f = new byte[4096];
            this.f57354g = 0;
            this.f57356i = 0;
            this.f57358k = 0;
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: A */
        public final long mo23456A() throws IOException {
            return m23496N();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: B */
        public final int mo23457B() throws IOException {
            return AbstractC17991i.m23451c(mo23484x());
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: C */
        public final long mo23458C() throws IOException {
            return AbstractC17991i.m23452d(m23497O());
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: D */
        public final String mo23459D() throws IOException {
            int iMo23484x = mo23484x();
            byte[] bArr = this.f57353f;
            if (iMo23484x > 0) {
                int i10 = this.f57354g;
                int i11 = this.f57356i;
                if (iMo23484x <= i10 - i11) {
                    String str = new String(bArr, i11, iMo23484x, C17949K.f57250a);
                    this.f57356i += iMo23484x;
                    return str;
                }
            }
            if (iMo23484x == 0) {
                return "";
            }
            if (iMo23484x > this.f57354g) {
                return new String(m23492J(iMo23484x), C17949K.f57250a);
            }
            m23500R(iMo23484x);
            String str2 = new String(bArr, this.f57356i, iMo23484x, C17949K.f57250a);
            this.f57356i += iMo23484x;
            return str2;
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: E */
        public final String mo23460E() throws IOException {
            int iMo23484x = mo23484x();
            int i10 = this.f57356i;
            int i11 = this.f57354g;
            int i12 = i11 - i10;
            byte[] bArrM23492J = this.f57353f;
            if (iMo23484x <= i12 && iMo23484x > 0) {
                this.f57356i = i10 + iMo23484x;
            } else {
                if (iMo23484x == 0) {
                    return "";
                }
                i10 = 0;
                if (iMo23484x <= i11) {
                    m23500R(iMo23484x);
                    this.f57356i = iMo23484x;
                } else {
                    bArrM23492J = m23492J(iMo23484x);
                }
            }
            return C17965S0.f57296a.mo23393a(bArrM23492J, i10, iMo23484x);
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: F */
        public final int mo23461F() throws IOException {
            if (mo23469g()) {
                this.f57357j = 0;
                return 0;
            }
            int iMo23484x = mo23484x();
            this.f57357j = iMo23484x;
            if ((iMo23484x >>> 3) != 0) {
                return iMo23484x;
            }
            throw C17951L.m23284b();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: G */
        public final int mo23462G() throws IOException {
            return mo23484x();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: H */
        public final long mo23463H() throws IOException {
            return m23497O();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: I */
        public final boolean mo23464I(int i10) throws IOException {
            int iMo23461F;
            int i11 = i10 & 7;
            int i12 = 0;
            if (i11 == 0) {
                int i13 = this.f57354g - this.f57356i;
                byte[] bArr = this.f57353f;
                if (i13 >= 10) {
                    while (i12 < 10) {
                        int i14 = this.f57356i;
                        this.f57356i = i14 + 1;
                        if (bArr[i14] < 0) {
                            i12++;
                        }
                    }
                    throw C17951L.m23287e();
                }
                while (i12 < 10) {
                    if (this.f57356i == this.f57354g) {
                        m23500R(1);
                    }
                    int i15 = this.f57356i;
                    this.f57356i = i15 + 1;
                    if (bArr[i15] < 0) {
                        i12++;
                    }
                }
                throw C17951L.m23287e();
                return true;
            }
            if (i11 == 1) {
                m23501S(8);
                return true;
            }
            if (i11 == 2) {
                m23501S(mo23484x());
                return true;
            }
            if (i11 != 3) {
                if (i11 == 4) {
                    return false;
                }
                if (i11 != 5) {
                    throw C17951L.m23286d();
                }
                m23501S(4);
                return true;
            }
            do {
                iMo23461F = mo23461F();
                if (iMo23461F == 0) {
                    break;
                }
            } while (mo23464I(iMo23461F));
            mo23465a(((i10 >>> 3) << 3) | 4);
            return true;
        }

        /* JADX INFO: renamed from: J */
        public final byte[] m23492J(int i10) throws IOException {
            byte[] bArrM23493K = m23493K(i10);
            if (bArrM23493K != null) {
                return bArrM23493K;
            }
            int i11 = this.f57356i;
            int i12 = this.f57354g;
            int length = i12 - i11;
            this.f57358k += i12;
            this.f57356i = 0;
            this.f57354g = 0;
            ArrayList<byte[]> arrayListM23494L = m23494L(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f57353f, i11, bArr, 0, length);
            for (byte[] bArr2 : arrayListM23494L) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        /* JADX INFO: renamed from: K */
        public final byte[] m23493K(int i10) throws IOException {
            if (i10 == 0) {
                return C17949K.f57252c;
            }
            if (i10 < 0) {
                throw C17951L.m23288f();
            }
            int i11 = this.f57358k;
            int i12 = this.f57356i;
            int i13 = i11 + i12 + i10;
            if (i13 - this.f57343c > 0) {
                throw new C17951L("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
            }
            int i14 = this.f57359l;
            if (i13 > i14) {
                m23501S((i14 - i11) - i12);
                throw C17951L.m23290h();
            }
            int i15 = this.f57354g - i12;
            int i16 = i10 - i15;
            InputStream inputStream = this.f57352e;
            if (i16 >= 4096 && i16 > inputStream.available()) {
                return null;
            }
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f57353f, this.f57356i, bArr, 0, i15);
            this.f57358k += this.f57354g;
            this.f57356i = 0;
            this.f57354g = 0;
            while (i15 < i10) {
                int i17 = inputStream.read(bArr, i15, i10 - i15);
                if (i17 == -1) {
                    throw C17951L.m23290h();
                }
                this.f57358k += i17;
                i15 += i17;
            }
            return bArr;
        }

        /* JADX INFO: renamed from: L */
        public final ArrayList m23494L(int i10) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i10 > 0) {
                int iMin = Math.min(i10, 4096);
                byte[] bArr = new byte[iMin];
                int i11 = 0;
                while (i11 < iMin) {
                    int i12 = this.f57352e.read(bArr, i11, iMin - i11);
                    if (i12 == -1) {
                        throw C17951L.m23290h();
                    }
                    this.f57358k += i12;
                    i11 += i12;
                }
                i10 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: M */
        public final int m23495M() throws IOException {
            int i10 = this.f57356i;
            if (this.f57354g - i10 < 4) {
                m23500R(4);
                i10 = this.f57356i;
            }
            this.f57356i = i10 + 4;
            byte[] bArr = this.f57353f;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        /* JADX INFO: renamed from: N */
        public final long m23496N() throws IOException {
            int i10 = this.f57356i;
            if (this.f57354g - i10 < 8) {
                m23500R(8);
                i10 = this.f57356i;
            }
            this.f57356i = i10 + 8;
            byte[] bArr = this.f57353f;
            return ((((long) bArr[i10 + 1]) & 255) << 8) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48) | ((((long) bArr[i10 + 7]) & 255) << 56);
        }

        /* JADX INFO: renamed from: O */
        public final long m23497O() throws IOException {
            long j10;
            long j11;
            long j12;
            long j13;
            int i10 = this.f57356i;
            int i11 = this.f57354g;
            if (i11 != i10) {
                int i12 = i10 + 1;
                byte[] bArr = this.f57353f;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.f57356i = i12;
                    return b10;
                }
                if (i11 - i12 >= 9) {
                    int i13 = i10 + 2;
                    int i14 = (bArr[i12] << 7) ^ b10;
                    if (i14 < 0) {
                        j10 = i14 ^ (-128);
                    } else {
                        int i15 = i10 + 3;
                        int i16 = (bArr[i13] << 14) ^ i14;
                        if (i16 >= 0) {
                            j10 = i16 ^ 16256;
                            i13 = i15;
                        } else {
                            int i17 = i10 + 4;
                            int i18 = i16 ^ (bArr[i15] << 21);
                            if (i18 < 0) {
                                j13 = (-2080896) ^ i18;
                            } else {
                                long j14 = i18;
                                i13 = i10 + 5;
                                long j15 = j14 ^ (((long) bArr[i17]) << 28);
                                if (j15 >= 0) {
                                    j12 = 266354560;
                                } else {
                                    i17 = i10 + 6;
                                    long j16 = j15 ^ (((long) bArr[i13]) << 35);
                                    if (j16 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        i13 = i10 + 7;
                                        j15 = j16 ^ (((long) bArr[i17]) << 42);
                                        if (j15 >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            i17 = i10 + 8;
                                            j16 = j15 ^ (((long) bArr[i13]) << 49);
                                            if (j16 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                i13 = i10 + 9;
                                                long j17 = (j16 ^ (((long) bArr[i17]) << 56)) ^ 71499008037633920L;
                                                if (j17 < 0) {
                                                    int i19 = i10 + 10;
                                                    if (bArr[i13] >= 0) {
                                                        i13 = i19;
                                                    }
                                                }
                                                j10 = j17;
                                            }
                                        }
                                    }
                                    j13 = j11 ^ j16;
                                }
                                j10 = j12 ^ j15;
                            }
                            i13 = i17;
                            j10 = j13;
                        }
                    }
                    this.f57356i = i13;
                    return j10;
                }
            }
            return m23498P();
        }

        /* JADX INFO: renamed from: P */
        public final long m23498P() throws IOException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                if (this.f57356i == this.f57354g) {
                    m23500R(1);
                }
                int i11 = this.f57356i;
                this.f57356i = i11 + 1;
                byte b10 = this.f57353f[i11];
                j10 |= ((long) (b10 & 127)) << i10;
                if ((b10 & 128) == 0) {
                    return j10;
                }
            }
            throw C17951L.m23287e();
        }

        /* JADX INFO: renamed from: Q */
        public final void m23499Q() {
            int i10 = this.f57354g + this.f57355h;
            this.f57354g = i10;
            int i11 = this.f57358k + i10;
            int i12 = this.f57359l;
            if (i11 <= i12) {
                this.f57355h = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f57355h = i13;
            this.f57354g = i10 - i13;
        }

        /* JADX INFO: renamed from: R */
        public final void m23500R(int i10) throws IOException {
            if (m23502T(i10)) {
                return;
            }
            if (i10 <= (this.f57343c - this.f57358k) - this.f57356i) {
                throw C17951L.m23290h();
            }
            throw new C17951L("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }

        /* JADX INFO: renamed from: S */
        public final void m23501S(int i10) throws IOException {
            int i11 = this.f57354g;
            int i12 = this.f57356i;
            if (i10 <= i11 - i12 && i10 >= 0) {
                this.f57356i = i12 + i10;
                return;
            }
            InputStream inputStream = this.f57352e;
            if (i10 < 0) {
                throw C17951L.m23288f();
            }
            int i13 = this.f57358k;
            int i14 = i13 + i12;
            int i15 = i14 + i10;
            int i16 = this.f57359l;
            if (i15 > i16) {
                m23501S((i16 - i13) - i12);
                throw C17951L.m23290h();
            }
            this.f57358k = i14;
            int i17 = i11 - i12;
            this.f57354g = 0;
            this.f57356i = 0;
            while (i17 < i10) {
                long j10 = i10 - i17;
                try {
                    long jSkip = inputStream.skip(j10);
                    if (jSkip < 0 || jSkip > j10) {
                        throw new IllegalStateException(inputStream.getClass() + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i17 += (int) jSkip;
                    }
                } catch (Throwable th2) {
                    this.f57358k += i17;
                    m23499Q();
                    throw th2;
                }
            }
            this.f57358k += i17;
            m23499Q();
            if (i17 >= i10) {
                return;
            }
            int i18 = this.f57354g;
            int i19 = i18 - this.f57356i;
            this.f57356i = i18;
            m23500R(1);
            while (true) {
                int i20 = i10 - i19;
                int i21 = this.f57354g;
                if (i20 <= i21) {
                    this.f57356i = i20;
                    return;
                } else {
                    i19 += i21;
                    this.f57356i = i21;
                    m23500R(1);
                }
            }
        }

        /* JADX INFO: renamed from: T */
        public final boolean m23502T(int i10) throws IOException {
            int i11 = this.f57356i;
            int i12 = i11 + i10;
            int i13 = this.f57354g;
            if (i12 <= i13) {
                throw new IllegalStateException(C2519q.m4021d(i10, "refillBuffer() called when ", " bytes were already available in buffer"));
            }
            int i14 = this.f57358k;
            int i15 = this.f57343c;
            if (i10 <= (i15 - i14) - i11 && i14 + i11 + i10 <= this.f57359l) {
                byte[] bArr = this.f57353f;
                if (i11 > 0) {
                    if (i13 > i11) {
                        System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
                    }
                    this.f57358k += i11;
                    this.f57354g -= i11;
                    this.f57356i = 0;
                }
                int i16 = this.f57354g;
                int iMin = Math.min(bArr.length - i16, (i15 - this.f57358k) - i16);
                InputStream inputStream = this.f57352e;
                int i17 = inputStream.read(bArr, i16, iMin);
                if (i17 == 0 || i17 < -1 || i17 > bArr.length) {
                    throw new IllegalStateException(inputStream.getClass() + "#read(byte[]) returned invalid result: " + i17 + "\nThe InputStream implementation is buggy.");
                }
                if (i17 > 0) {
                    this.f57354g += i17;
                    m23499Q();
                    if (this.f57354g >= i10) {
                        return true;
                    }
                    return m23502T(i10);
                }
            }
            return false;
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: a */
        public final void mo23465a(int i10) throws C17951L {
            if (this.f57357j != i10) {
                throw C17951L.m23283a();
            }
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: e */
        public final int mo23467e() {
            int i10 = this.f57359l;
            if (i10 == Integer.MAX_VALUE) {
                return -1;
            }
            return i10 - (this.f57358k + this.f57356i);
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: f */
        public final int mo23468f() {
            return this.f57358k + this.f57356i;
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: g */
        public final boolean mo23469g() throws IOException {
            return this.f57356i == this.f57354g && !m23502T(1);
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: j */
        public final void mo23470j(int i10) {
            this.f57359l = i10;
            m23499Q();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: k */
        public final int mo23471k(int i10) throws C17951L {
            if (i10 < 0) {
                throw C17951L.m23288f();
            }
            int i11 = this.f57358k + this.f57356i + i10;
            int i12 = this.f57359l;
            if (i11 > i12) {
                throw C17951L.m23290h();
            }
            this.f57359l = i11;
            m23499Q();
            return i12;
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: l */
        public final boolean mo23472l() throws IOException {
            return m23497O() != 0;
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: m */
        public final AbstractC17989h.h mo23473m() throws IOException {
            int iMo23484x = mo23484x();
            int i10 = this.f57354g;
            int i11 = this.f57356i;
            int i12 = i10 - i11;
            byte[] bArr = this.f57353f;
            if (iMo23484x <= i12 && iMo23484x > 0) {
                AbstractC17989h.h hVarM23435f = AbstractC17989h.m23435f(bArr, i11, iMo23484x);
                this.f57356i += iMo23484x;
                return hVarM23435f;
            }
            if (iMo23484x == 0) {
                return AbstractC17989h.f57332b;
            }
            byte[] bArrM23493K = m23493K(iMo23484x);
            if (bArrM23493K != null) {
                return AbstractC17989h.m23435f(bArrM23493K, 0, bArrM23493K.length);
            }
            int i13 = this.f57356i;
            int i14 = this.f57354g;
            int length = i14 - i13;
            this.f57358k += i14;
            this.f57356i = 0;
            this.f57354g = 0;
            ArrayList<byte[]> arrayListM23494L = m23494L(iMo23484x - length);
            byte[] bArr2 = new byte[iMo23484x];
            System.arraycopy(bArr, i13, bArr2, 0, length);
            for (byte[] bArr3 : arrayListM23494L) {
                System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
                length += bArr3.length;
            }
            AbstractC17989h.h hVar = AbstractC17989h.f57332b;
            return new AbstractC17989h.h(bArr2);
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: n */
        public final double mo23474n() throws IOException {
            return Double.longBitsToDouble(m23496N());
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: o */
        public final int mo23475o() throws IOException {
            return mo23484x();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: p */
        public final int mo23476p() throws IOException {
            return m23495M();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: q */
        public final long mo23477q() throws IOException {
            return m23496N();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: r */
        public final float mo23478r() throws IOException {
            return Float.intBitsToFloat(m23495M());
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: s */
        public final void mo23479s(int i10, InterfaceC17988g0.a aVar, C18021x c18021x) throws IOException {
            m23466b();
            this.f57341a++;
            aVar.mergeFrom(this, c18021x);
            mo23465a((i10 << 3) | 4);
            this.f57341a--;
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: t */
        public final int mo23480t() throws IOException {
            return mo23484x();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: u */
        public final long mo23481u() throws IOException {
            return m23497O();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: v */
        public final <T extends InterfaceC17988g0> T mo23482v(InterfaceC18012s0<T> interfaceC18012s0, C18021x c18021x) throws IOException {
            int iMo23484x = mo23484x();
            m23466b();
            int iMo23471k = mo23471k(iMo23484x);
            this.f57341a++;
            T partialFrom = interfaceC18012s0.parsePartialFrom(this, c18021x);
            mo23465a(0);
            this.f57341a--;
            if (mo23467e() != 0) {
                throw C17951L.m23290h();
            }
            mo23470j(iMo23471k);
            return partialFrom;
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: w */
        public final void mo23483w(InterfaceC17988g0.a aVar, C18021x c18021x) throws IOException {
            int iMo23484x = mo23484x();
            m23466b();
            int iMo23471k = mo23471k(iMo23484x);
            this.f57341a++;
            aVar.mergeFrom(this, c18021x);
            mo23465a(0);
            this.f57341a--;
            if (mo23467e() != 0) {
                throw C17951L.m23290h();
            }
            mo23470j(iMo23471k);
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: x */
        public final int mo23484x() throws IOException {
            int i10;
            int i11 = this.f57356i;
            int i12 = this.f57354g;
            if (i12 != i11) {
                int i13 = i11 + 1;
                byte[] bArr = this.f57353f;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f57356i = i13;
                    return b10;
                }
                if (i12 - i13 >= 9) {
                    int i14 = i11 + 2;
                    int i15 = (bArr[i13] << 7) ^ b10;
                    if (i15 < 0) {
                        i10 = i15 ^ (-128);
                    } else {
                        int i16 = i11 + 3;
                        int i17 = (bArr[i14] << 14) ^ i15;
                        if (i17 >= 0) {
                            i10 = i17 ^ 16256;
                        } else {
                            int i18 = i11 + 4;
                            int i19 = i17 ^ (bArr[i16] << 21);
                            if (i19 < 0) {
                                i10 = (-2080896) ^ i19;
                            } else {
                                i16 = i11 + 5;
                                byte b11 = bArr[i18];
                                int i20 = (i19 ^ (b11 << 28)) ^ 266354560;
                                if (b11 < 0) {
                                    i18 = i11 + 6;
                                    if (bArr[i16] < 0) {
                                        i16 = i11 + 7;
                                        if (bArr[i18] < 0) {
                                            i18 = i11 + 8;
                                            if (bArr[i16] < 0) {
                                                i16 = i11 + 9;
                                                if (bArr[i18] < 0) {
                                                    int i21 = i11 + 10;
                                                    if (bArr[i16] >= 0) {
                                                        i14 = i21;
                                                        i10 = i20;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i10 = i20;
                                }
                                i10 = i20;
                            }
                            i14 = i18;
                        }
                        i14 = i16;
                    }
                    this.f57356i = i14;
                    return i10;
                }
            }
            return (int) m23498P();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: z */
        public final int mo23485z() throws IOException {
            return m23495M();
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.i$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC17991i {

        /* JADX INFO: renamed from: e */
        public final ByteBuffer f57360e;

        /* JADX INFO: renamed from: f */
        public final long f57361f;

        /* JADX INFO: renamed from: g */
        public long f57362g;

        /* JADX INFO: renamed from: h */
        public long f57363h;

        /* JADX INFO: renamed from: i */
        public final long f57364i;

        /* JADX INFO: renamed from: j */
        public int f57365j;

        /* JADX INFO: renamed from: k */
        public int f57366k;

        /* JADX INFO: renamed from: l */
        public int f57367l = Log.LOG_LEVEL_OFF;

        public c(ByteBuffer byteBuffer, boolean z10) {
            this.f57360e = byteBuffer;
            long jM23373j = C17963R0.f57286c.m23373j(C17963R0.f57290g, byteBuffer);
            this.f57361f = jM23373j;
            this.f57362g = ((long) byteBuffer.limit()) + jM23373j;
            long jPosition = jM23373j + ((long) byteBuffer.position());
            this.f57363h = jPosition;
            this.f57364i = jPosition;
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: A */
        public final long mo23456A() throws IOException {
            return m23504K();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: B */
        public final int mo23457B() throws IOException {
            return AbstractC17991i.m23451c(mo23484x());
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: C */
        public final long mo23458C() throws IOException {
            return AbstractC17991i.m23452d(m23505L());
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: D */
        public final String mo23459D() throws IOException {
            int iMo23484x = mo23484x();
            if (iMo23484x > 0) {
                long j10 = this.f57362g;
                long j11 = this.f57363h;
                if (iMo23484x <= ((int) (j10 - j11))) {
                    byte[] bArr = new byte[iMo23484x];
                    long j12 = iMo23484x;
                    C17963R0.f57286c.mo23357c(j11, bArr, 0L, j12);
                    String str = new String(bArr, C17949K.f57250a);
                    this.f57363h += j12;
                    return str;
                }
            }
            if (iMo23484x == 0) {
                return "";
            }
            if (iMo23484x < 0) {
                throw C17951L.m23288f();
            }
            throw C17951L.m23290h();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: E */
        public final String mo23460E() throws IOException {
            int iMo23484x = mo23484x();
            if (iMo23484x > 0) {
                long j10 = this.f57362g;
                long j11 = this.f57363h;
                if (iMo23484x <= ((int) (j10 - j11))) {
                    String strM23384b = C17965S0.m23384b(this.f57360e, (int) (j11 - this.f57361f), iMo23484x);
                    this.f57363h += (long) iMo23484x;
                    return strM23384b;
                }
            }
            if (iMo23484x == 0) {
                return "";
            }
            if (iMo23484x <= 0) {
                throw C17951L.m23288f();
            }
            throw C17951L.m23290h();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: F */
        public final int mo23461F() throws IOException {
            if (mo23469g()) {
                this.f57366k = 0;
                return 0;
            }
            int iMo23484x = mo23484x();
            this.f57366k = iMo23484x;
            if ((iMo23484x >>> 3) != 0) {
                return iMo23484x;
            }
            throw C17951L.m23284b();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: G */
        public final int mo23462G() throws IOException {
            return mo23484x();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: H */
        public final long mo23463H() throws IOException {
            return m23505L();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: I */
        public final boolean mo23464I(int i10) throws IOException {
            int iMo23461F;
            int i11 = i10 & 7;
            int i12 = 0;
            if (i11 == 0) {
                if (((int) (this.f57362g - this.f57363h)) >= 10) {
                    while (i12 < 10) {
                        long j10 = this.f57363h;
                        this.f57363h = j10 + 1;
                        if (C17963R0.f57286c.mo23359e(j10) < 0) {
                            i12++;
                        }
                    }
                    throw C17951L.m23287e();
                }
                while (i12 < 10) {
                    long j11 = this.f57363h;
                    if (j11 == this.f57362g) {
                        throw C17951L.m23290h();
                    }
                    this.f57363h = j11 + 1;
                    if (C17963R0.f57286c.mo23359e(j11) < 0) {
                        i12++;
                    }
                }
                throw C17951L.m23287e();
                return true;
            }
            if (i11 == 1) {
                m23508O(8);
                return true;
            }
            if (i11 == 2) {
                m23508O(mo23484x());
                return true;
            }
            if (i11 != 3) {
                if (i11 == 4) {
                    return false;
                }
                if (i11 != 5) {
                    throw C17951L.m23286d();
                }
                m23508O(4);
                return true;
            }
            do {
                iMo23461F = mo23461F();
                if (iMo23461F == 0) {
                    break;
                }
            } while (mo23464I(iMo23461F));
            mo23465a(((i10 >>> 3) << 3) | 4);
            return true;
        }

        /* JADX INFO: renamed from: J */
        public final int m23503J() throws IOException {
            long j10 = this.f57363h;
            if (this.f57362g - j10 < 4) {
                throw C17951L.m23290h();
            }
            this.f57363h = 4 + j10;
            C17963R0.e eVar = C17963R0.f57286c;
            return ((eVar.mo23359e(j10 + 3) & 255) << 24) | (eVar.mo23359e(j10) & 255) | ((eVar.mo23359e(1 + j10) & 255) << 8) | ((eVar.mo23359e(2 + j10) & 255) << 16);
        }

        /* JADX INFO: renamed from: K */
        public final long m23504K() throws IOException {
            long j10 = this.f57363h;
            if (this.f57362g - j10 < 8) {
                throw C17951L.m23290h();
            }
            this.f57363h = 8 + j10;
            C17963R0.e eVar = C17963R0.f57286c;
            return ((((long) eVar.mo23359e(j10 + 7)) & 255) << 56) | (((long) eVar.mo23359e(j10)) & 255) | ((((long) eVar.mo23359e(1 + j10)) & 255) << 8) | ((((long) eVar.mo23359e(2 + j10)) & 255) << 16) | ((((long) eVar.mo23359e(3 + j10)) & 255) << 24) | ((((long) eVar.mo23359e(4 + j10)) & 255) << 32) | ((((long) eVar.mo23359e(5 + j10)) & 255) << 40) | ((((long) eVar.mo23359e(6 + j10)) & 255) << 48);
        }

        /* JADX INFO: renamed from: L */
        public final long m23505L() throws IOException {
            long j10;
            long j11;
            long j12;
            int i10;
            long j13 = this.f57363h;
            if (this.f57362g != j13) {
                long j14 = 1 + j13;
                C17963R0.e eVar = C17963R0.f57286c;
                byte bMo23359e = eVar.mo23359e(j13);
                if (bMo23359e >= 0) {
                    this.f57363h = j14;
                    return bMo23359e;
                }
                if (this.f57362g - j14 >= 9) {
                    long j15 = 2 + j13;
                    int iMo23359e = (eVar.mo23359e(j14) << 7) ^ bMo23359e;
                    if (iMo23359e >= 0) {
                        long j16 = 3 + j13;
                        int iMo23359e2 = iMo23359e ^ (eVar.mo23359e(j15) << 14);
                        if (iMo23359e2 < 0) {
                            j15 = j13 + 4;
                            int iMo23359e3 = iMo23359e2 ^ (eVar.mo23359e(j16) << 21);
                            if (iMo23359e3 < 0) {
                                i10 = (-2080896) ^ iMo23359e3;
                            } else {
                                j16 = 5 + j13;
                                long jMo23359e = ((long) iMo23359e3) ^ (((long) eVar.mo23359e(j15)) << 28);
                                if (jMo23359e >= 0) {
                                    j12 = 266354560;
                                } else {
                                    long j17 = 6 + j13;
                                    long jMo23359e2 = jMo23359e ^ (((long) eVar.mo23359e(j16)) << 35);
                                    if (jMo23359e2 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        j16 = 7 + j13;
                                        jMo23359e = jMo23359e2 ^ (((long) eVar.mo23359e(j17)) << 42);
                                        if (jMo23359e >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            j17 = 8 + j13;
                                            jMo23359e2 = jMo23359e ^ (((long) eVar.mo23359e(j16)) << 49);
                                            if (jMo23359e2 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                long j18 = j13 + 9;
                                                long jMo23359e3 = (jMo23359e2 ^ (((long) eVar.mo23359e(j17)) << 56)) ^ 71499008037633920L;
                                                if (jMo23359e3 < 0) {
                                                    long j19 = j13 + 10;
                                                    if (eVar.mo23359e(j18) >= 0) {
                                                        j15 = j19;
                                                        j10 = jMo23359e3;
                                                    }
                                                } else {
                                                    j10 = jMo23359e3;
                                                    j15 = j18;
                                                }
                                            }
                                        }
                                    }
                                    j10 = j11 ^ jMo23359e2;
                                    j15 = j17;
                                }
                                j10 = j12 ^ jMo23359e;
                            }
                            this.f57363h = j15;
                            return j10;
                        }
                        j10 = iMo23359e2 ^ 16256;
                        j15 = j16;
                        this.f57363h = j15;
                        return j10;
                    }
                    i10 = iMo23359e ^ (-128);
                    j10 = i10;
                    this.f57363h = j15;
                    return j10;
                }
            }
            return m23506M();
        }

        /* JADX INFO: renamed from: M */
        public final long m23506M() throws IOException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                long j11 = this.f57363h;
                if (j11 == this.f57362g) {
                    throw C17951L.m23290h();
                }
                this.f57363h = 1 + j11;
                byte bMo23359e = C17963R0.f57286c.mo23359e(j11);
                j10 |= ((long) (bMo23359e & 127)) << i10;
                if ((bMo23359e & 128) == 0) {
                    return j10;
                }
            }
            throw C17951L.m23287e();
        }

        /* JADX INFO: renamed from: N */
        public final void m23507N() {
            long j10 = this.f57362g + ((long) this.f57365j);
            this.f57362g = j10;
            int i10 = (int) (j10 - this.f57364i);
            int i11 = this.f57367l;
            if (i10 <= i11) {
                this.f57365j = 0;
                return;
            }
            int i12 = i10 - i11;
            this.f57365j = i12;
            this.f57362g = j10 - ((long) i12);
        }

        /* JADX INFO: renamed from: O */
        public final void m23508O(int i10) throws IOException {
            if (i10 >= 0) {
                long j10 = this.f57362g;
                long j11 = this.f57363h;
                if (i10 <= ((int) (j10 - j11))) {
                    this.f57363h = j11 + ((long) i10);
                    return;
                }
            }
            if (i10 >= 0) {
                throw C17951L.m23290h();
            }
            throw C17951L.m23288f();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: a */
        public final void mo23465a(int i10) throws C17951L {
            if (this.f57366k != i10) {
                throw C17951L.m23283a();
            }
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: e */
        public final int mo23467e() {
            int i10 = this.f57367l;
            if (i10 == Integer.MAX_VALUE) {
                return -1;
            }
            return i10 - mo23468f();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: f */
        public final int mo23468f() {
            return (int) (this.f57363h - this.f57364i);
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: g */
        public final boolean mo23469g() throws IOException {
            return this.f57363h == this.f57362g;
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: j */
        public final void mo23470j(int i10) {
            this.f57367l = i10;
            m23507N();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: k */
        public final int mo23471k(int i10) throws C17951L {
            if (i10 < 0) {
                throw C17951L.m23288f();
            }
            int iMo23468f = mo23468f() + i10;
            int i11 = this.f57367l;
            if (iMo23468f > i11) {
                throw C17951L.m23290h();
            }
            this.f57367l = iMo23468f;
            m23507N();
            return i11;
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: l */
        public final boolean mo23472l() throws IOException {
            return m23505L() != 0;
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: m */
        public final AbstractC17989h.h mo23473m() throws IOException {
            int iMo23484x = mo23484x();
            if (iMo23484x > 0) {
                long j10 = this.f57362g;
                long j11 = this.f57363h;
                if (iMo23484x <= ((int) (j10 - j11))) {
                    byte[] bArr = new byte[iMo23484x];
                    long j12 = iMo23484x;
                    C17963R0.f57286c.mo23357c(j11, bArr, 0L, j12);
                    this.f57363h += j12;
                    AbstractC17989h.h hVar = AbstractC17989h.f57332b;
                    return new AbstractC17989h.h(bArr);
                }
            }
            if (iMo23484x == 0) {
                return AbstractC17989h.f57332b;
            }
            if (iMo23484x < 0) {
                throw C17951L.m23288f();
            }
            throw C17951L.m23290h();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: n */
        public final double mo23474n() throws IOException {
            return Double.longBitsToDouble(m23504K());
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: o */
        public final int mo23475o() throws IOException {
            return mo23484x();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: p */
        public final int mo23476p() throws IOException {
            return m23503J();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: q */
        public final long mo23477q() throws IOException {
            return m23504K();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: r */
        public final float mo23478r() throws IOException {
            return Float.intBitsToFloat(m23503J());
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: s */
        public final void mo23479s(int i10, InterfaceC17988g0.a aVar, C18021x c18021x) throws IOException {
            m23466b();
            this.f57341a++;
            aVar.mergeFrom(this, c18021x);
            mo23465a((i10 << 3) | 4);
            this.f57341a--;
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: t */
        public final int mo23480t() throws IOException {
            return mo23484x();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: u */
        public final long mo23481u() throws IOException {
            return m23505L();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: v */
        public final <T extends InterfaceC17988g0> T mo23482v(InterfaceC18012s0<T> interfaceC18012s0, C18021x c18021x) throws IOException {
            int iMo23484x = mo23484x();
            m23466b();
            int iMo23471k = mo23471k(iMo23484x);
            this.f57341a++;
            T partialFrom = interfaceC18012s0.parsePartialFrom(this, c18021x);
            mo23465a(0);
            this.f57341a--;
            if (mo23467e() != 0) {
                throw C17951L.m23290h();
            }
            mo23470j(iMo23471k);
            return partialFrom;
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: w */
        public final void mo23483w(InterfaceC17988g0.a aVar, C18021x c18021x) throws IOException {
            int iMo23484x = mo23484x();
            m23466b();
            int iMo23471k = mo23471k(iMo23484x);
            this.f57341a++;
            aVar.mergeFrom(this, c18021x);
            mo23465a(0);
            this.f57341a--;
            if (mo23467e() != 0) {
                throw C17951L.m23290h();
            }
            mo23470j(iMo23471k);
        }

        /* JADX WARN: Code duplicated, block: B:36:0x0099 A[PHI: r6
          0x0099: PHI (r6v7 long) = (r6v6 long), (r6v8 long), (r6v10 long) binds: [B:25:0x006d, B:29:0x0080, B:33:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0091, code lost:
        
            if (r4.mo23359e(r8) < 0) goto L34;
         */
        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: x */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final int mo23484x() throws IOException {
            int i10;
            long j10 = this.f57363h;
            if (this.f57362g != j10) {
                long j11 = 1 + j10;
                C17963R0.e eVar = C17963R0.f57286c;
                byte bMo23359e = eVar.mo23359e(j10);
                if (bMo23359e >= 0) {
                    this.f57363h = j11;
                    return bMo23359e;
                }
                if (this.f57362g - j11 >= 9) {
                    long j12 = 2 + j10;
                    int iMo23359e = (eVar.mo23359e(j11) << 7) ^ bMo23359e;
                    if (iMo23359e < 0) {
                        i10 = iMo23359e ^ (-128);
                    } else {
                        long j13 = 3 + j10;
                        int iMo23359e2 = iMo23359e ^ (eVar.mo23359e(j12) << 14);
                        if (iMo23359e2 >= 0) {
                            i10 = iMo23359e2 ^ 16256;
                        } else {
                            j12 = j10 + 4;
                            int iMo23359e3 = iMo23359e2 ^ (eVar.mo23359e(j13) << 21);
                            if (iMo23359e3 < 0) {
                                i10 = (-2080896) ^ iMo23359e3;
                            } else {
                                j13 = 5 + j10;
                                byte bMo23359e2 = eVar.mo23359e(j12);
                                int i11 = (iMo23359e3 ^ (bMo23359e2 << 28)) ^ 266354560;
                                if (bMo23359e2 < 0) {
                                    j12 = j10 + 6;
                                    if (eVar.mo23359e(j13) < 0) {
                                        j13 = 7 + j10;
                                        if (eVar.mo23359e(j12) < 0) {
                                            j12 = j10 + 8;
                                            if (eVar.mo23359e(j13) < 0) {
                                                long j14 = 9 + j10;
                                                if (eVar.mo23359e(j12) < 0) {
                                                    j12 = j10 + 10;
                                                } else {
                                                    i10 = i11;
                                                    j12 = j14;
                                                }
                                            } else {
                                                i10 = i11;
                                            }
                                        }
                                    } else {
                                        i10 = i11;
                                    }
                                }
                                i10 = i11;
                            }
                        }
                        j12 = j13;
                    }
                    this.f57363h = j12;
                    return i10;
                }
            }
            return (int) m23506M();
        }

        @Override // com.google.protobuf.AbstractC17991i
        /* JADX INFO: renamed from: z */
        public final int mo23485z() throws IOException {
            return m23503J();
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m23451c(int i10) {
        return (-(i10 & 1)) ^ (i10 >>> 1);
    }

    /* JADX INFO: renamed from: d */
    public static long m23452d(long j10) {
        return (-(j10 & 1)) ^ (j10 >>> 1);
    }

    /* JADX INFO: renamed from: h */
    public static a m23453h(byte[] bArr, int i10, int i11, boolean z10) {
        a aVar = new a(bArr, i10, i11, z10);
        try {
            aVar.mo23471k(i11);
            return aVar;
        } catch (C17951L e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    /* JADX INFO: renamed from: i */
    public static AbstractC17991i m23454i(InputStream inputStream) {
        if (inputStream != null) {
            return new b(inputStream);
        }
        byte[] bArr = C17949K.f57252c;
        return m23453h(bArr, 0, bArr.length, false);
    }

    /* JADX INFO: renamed from: y */
    public static int m23455y(int i10, InputStream inputStream) throws IOException {
        if ((i10 & 128) == 0) {
            return i10;
        }
        int i11 = i10 & 127;
        int i12 = 7;
        while (i12 < 32) {
            int i13 = inputStream.read();
            if (i13 == -1) {
                throw C17951L.m23290h();
            }
            i11 |= (i13 & 127) << i12;
            if ((i13 & 128) == 0) {
                return i11;
            }
            i12 += 7;
        }
        while (i12 < 64) {
            int i14 = inputStream.read();
            if (i14 == -1) {
                throw C17951L.m23290h();
            }
            if ((i14 & 128) == 0) {
                return i11;
            }
            i12 += 7;
        }
        throw C17951L.m23287e();
    }

    /* JADX INFO: renamed from: A */
    public abstract long mo23456A() throws IOException;

    /* JADX INFO: renamed from: B */
    public abstract int mo23457B() throws IOException;

    /* JADX INFO: renamed from: C */
    public abstract long mo23458C() throws IOException;

    /* JADX INFO: renamed from: D */
    public abstract String mo23459D() throws IOException;

    /* JADX INFO: renamed from: E */
    public abstract String mo23460E() throws IOException;

    /* JADX INFO: renamed from: F */
    public abstract int mo23461F() throws IOException;

    /* JADX INFO: renamed from: G */
    public abstract int mo23462G() throws IOException;

    /* JADX INFO: renamed from: H */
    public abstract long mo23463H() throws IOException;

    /* JADX INFO: renamed from: I */
    public abstract boolean mo23464I(int i10) throws IOException;

    /* JADX INFO: renamed from: a */
    public abstract void mo23465a(int i10) throws C17951L;

    /* JADX INFO: renamed from: b */
    public final void m23466b() throws C17951L {
        if (this.f57341a >= this.f57342b) {
            throw new C17951L("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
    }

    /* JADX INFO: renamed from: e */
    public abstract int mo23467e();

    /* JADX INFO: renamed from: f */
    public abstract int mo23468f();

    /* JADX INFO: renamed from: g */
    public abstract boolean mo23469g() throws IOException;

    /* JADX INFO: renamed from: j */
    public abstract void mo23470j(int i10);

    /* JADX INFO: renamed from: k */
    public abstract int mo23471k(int i10) throws C17951L;

    /* JADX INFO: renamed from: l */
    public abstract boolean mo23472l() throws IOException;

    /* JADX INFO: renamed from: m */
    public abstract AbstractC17989h.h mo23473m() throws IOException;

    /* JADX INFO: renamed from: n */
    public abstract double mo23474n() throws IOException;

    /* JADX INFO: renamed from: o */
    public abstract int mo23475o() throws IOException;

    /* JADX INFO: renamed from: p */
    public abstract int mo23476p() throws IOException;

    /* JADX INFO: renamed from: q */
    public abstract long mo23477q() throws IOException;

    /* JADX INFO: renamed from: r */
    public abstract float mo23478r() throws IOException;

    /* JADX INFO: renamed from: s */
    public abstract void mo23479s(int i10, InterfaceC17988g0.a aVar, C18021x c18021x) throws IOException;

    /* JADX INFO: renamed from: t */
    public abstract int mo23480t() throws IOException;

    /* JADX INFO: renamed from: u */
    public abstract long mo23481u() throws IOException;

    /* JADX INFO: renamed from: v */
    public abstract <T extends InterfaceC17988g0> T mo23482v(InterfaceC18012s0<T> interfaceC18012s0, C18021x c18021x) throws IOException;

    /* JADX INFO: renamed from: w */
    public abstract void mo23483w(InterfaceC17988g0.a aVar, C18021x c18021x) throws IOException;

    /* JADX INFO: renamed from: x */
    public abstract int mo23484x() throws IOException;

    /* JADX INFO: renamed from: z */
    public abstract int mo23485z() throws IOException;
}
