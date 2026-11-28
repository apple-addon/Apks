package com.google.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.protobuf.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4896k extends AbstractC4888g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Logger f55893b = Logger.getLogger(AbstractC4896k.class.getName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f55894c = R0.f55810e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C4898l f55895a;

    /* JADX INFO: renamed from: com.google.protobuf.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends AbstractC4896k {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f55896d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f55897e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f55898f;

        public a(int i10) {
            if (i10 < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i10, 20)];
            this.f55896d = bArr;
            this.f55897e = bArr.length;
        }

        public final void V(int i10) {
            int i11 = this.f55898f;
            int i12 = i11 + 1;
            this.f55898f = i12;
            byte[] bArr = this.f55896d;
            bArr[i11] = (byte) (i10 & 255);
            int i13 = i11 + 2;
            this.f55898f = i13;
            bArr[i12] = (byte) ((i10 >> 8) & 255);
            int i14 = i11 + 3;
            this.f55898f = i14;
            bArr[i13] = (byte) ((i10 >> 16) & 255);
            this.f55898f = i11 + 4;
            bArr[i14] = (byte) ((i10 >> 24) & 255);
        }

        public final void W(long j10) {
            int i10 = this.f55898f;
            int i11 = i10 + 1;
            this.f55898f = i11;
            byte[] bArr = this.f55896d;
            bArr[i10] = (byte) (j10 & 255);
            int i12 = i10 + 2;
            this.f55898f = i12;
            bArr[i11] = (byte) ((j10 >> 8) & 255);
            int i13 = i10 + 3;
            this.f55898f = i13;
            bArr[i12] = (byte) ((j10 >> 16) & 255);
            int i14 = i10 + 4;
            this.f55898f = i14;
            bArr[i13] = (byte) (255 & (j10 >> 24));
            int i15 = i10 + 5;
            this.f55898f = i15;
            bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
            int i16 = i10 + 6;
            this.f55898f = i16;
            bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
            int i17 = i10 + 7;
            this.f55898f = i17;
            bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
            this.f55898f = i10 + 8;
            bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
        }

        public final void X(int i10, int i11) {
            Y((i10 << 3) | i11);
        }

        public final void Y(int i10) {
            boolean z10 = AbstractC4896k.f55894c;
            byte[] bArr = this.f55896d;
            if (z10) {
                while ((i10 & (-128)) != 0) {
                    int i11 = this.f55898f;
                    this.f55898f = i11 + 1;
                    R0.k(bArr, i11, (byte) ((i10 & 127) | 128));
                    i10 >>>= 7;
                }
                int i12 = this.f55898f;
                this.f55898f = i12 + 1;
                R0.k(bArr, i12, (byte) i10);
                return;
            }
            while ((i10 & (-128)) != 0) {
                int i13 = this.f55898f;
                this.f55898f = i13 + 1;
                bArr[i13] = (byte) ((i10 & 127) | 128);
                i10 >>>= 7;
            }
            int i14 = this.f55898f;
            this.f55898f = i14 + 1;
            bArr[i14] = (byte) i10;
        }

        public final void Z(long j10) {
            boolean z10 = AbstractC4896k.f55894c;
            byte[] bArr = this.f55896d;
            if (z10) {
                while ((j10 & (-128)) != 0) {
                    int i10 = this.f55898f;
                    this.f55898f = i10 + 1;
                    R0.k(bArr, i10, (byte) ((((int) j10) & 127) | 128));
                    j10 >>>= 7;
                }
                int i11 = this.f55898f;
                this.f55898f = i11 + 1;
                R0.k(bArr, i11, (byte) j10);
                return;
            }
            while ((j10 & (-128)) != 0) {
                int i12 = this.f55898f;
                this.f55898f = i12 + 1;
                bArr[i12] = (byte) ((((int) j10) & 127) | 128);
                j10 >>>= 7;
            }
            int i13 = this.f55898f;
            this.f55898f = i13 + 1;
            bArr[i13] = (byte) j10;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.k$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends AbstractC4896k {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f55899d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f55900e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f55901f;

        public b(byte[] bArr, int i10) {
            if (((bArr.length - i10) | i10) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i10)));
            }
            this.f55899d = bArr;
            this.f55901f = 0;
            this.f55900e = i10;
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void A(AbstractC4890h abstractC4890h) throws IOException {
            S(abstractC4890h.size());
            abstractC4890h.E(this);
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void C(int i10, int i11) throws IOException {
            Q(i10, 5);
            D(i11);
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void D(int i10) throws IOException {
            try {
                byte[] bArr = this.f55899d;
                int i11 = this.f55901f;
                int i12 = i11 + 1;
                this.f55901f = i12;
                bArr[i11] = (byte) (i10 & 255);
                int i13 = i11 + 2;
                this.f55901f = i13;
                bArr[i12] = (byte) ((i10 >> 8) & 255);
                int i14 = i11 + 3;
                this.f55901f = i14;
                bArr[i13] = (byte) ((i10 >> 16) & 255);
                this.f55901f = i11 + 4;
                bArr[i14] = (byte) ((i10 >> 24) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f55901f), Integer.valueOf(this.f55900e), 1), e10);
            }
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void E(int i10, long j10) throws IOException {
            Q(i10, 1);
            F(j10);
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void F(long j10) throws IOException {
            try {
                byte[] bArr = this.f55899d;
                int i10 = this.f55901f;
                int i11 = i10 + 1;
                this.f55901f = i11;
                bArr[i10] = (byte) (((int) j10) & 255);
                int i12 = i10 + 2;
                this.f55901f = i12;
                bArr[i11] = (byte) (((int) (j10 >> 8)) & 255);
                int i13 = i10 + 3;
                this.f55901f = i13;
                bArr[i12] = (byte) (((int) (j10 >> 16)) & 255);
                int i14 = i10 + 4;
                this.f55901f = i14;
                bArr[i13] = (byte) (((int) (j10 >> 24)) & 255);
                int i15 = i10 + 5;
                this.f55901f = i15;
                bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
                int i16 = i10 + 6;
                this.f55901f = i16;
                bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
                int i17 = i10 + 7;
                this.f55901f = i17;
                bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
                this.f55901f = i10 + 8;
                bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f55901f), Integer.valueOf(this.f55900e), 1), e10);
            }
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void H(int i10, int i11) throws IOException {
            Q(i10, 0);
            I(i11);
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void I(int i10) throws IOException {
            if (i10 >= 0) {
                S(i10);
            } else {
                U(i10);
            }
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void J(int i10, InterfaceC4889g0 interfaceC4889g0) throws IOException {
            Q(i10, 2);
            L(interfaceC4889g0);
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void K(int i10, InterfaceC4889g0 interfaceC4889g0, A0 a10) throws IOException {
            Q(i10, 2);
            S(((AbstractC4878b) interfaceC4889g0).getSerializedSize(a10));
            a10.e(interfaceC4889g0, this.f55895a);
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void L(InterfaceC4889g0 interfaceC4889g0) throws IOException {
            S(interfaceC4889g0.getSerializedSize());
            interfaceC4889g0.writeTo(this);
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void M(int i10, InterfaceC4889g0 interfaceC4889g0) throws IOException {
            Q(1, 3);
            R(2, i10);
            J(3, interfaceC4889g0);
            Q(1, 4);
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void N(int i10, AbstractC4890h abstractC4890h) throws IOException {
            Q(1, 3);
            R(2, i10);
            z(3, abstractC4890h);
            Q(1, 4);
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void O(int i10, String str) throws IOException {
            Q(i10, 2);
            P(str);
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void P(String str) throws IOException {
            int i10 = this.f55901f;
            try {
                int iS = AbstractC4896k.s(str.length() * 3);
                int iS2 = AbstractC4896k.s(str.length());
                byte[] bArr = this.f55899d;
                if (iS2 != iS) {
                    S(S0.c(str));
                    this.f55901f = S0.f55818a.d(str, bArr, this.f55901f, V());
                    return;
                }
                int i11 = i10 + iS2;
                this.f55901f = i11;
                int iD = S0.f55818a.d(str, bArr, i11, V());
                this.f55901f = i10;
                S((iD - i10) - iS2);
                this.f55901f = iD;
            } catch (S0.d e10) {
                this.f55901f = i10;
                v(str, e10);
            } catch (IndexOutOfBoundsException e11) {
                throw new c(e11);
            }
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void Q(int i10, int i11) throws IOException {
            S((i10 << 3) | i11);
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void R(int i10, int i11) throws IOException {
            Q(i10, 0);
            S(i11);
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void S(int i10) throws IOException {
            while (true) {
                int i11 = i10 & (-128);
                byte[] bArr = this.f55899d;
                if (i11 == 0) {
                    int i12 = this.f55901f;
                    this.f55901f = i12 + 1;
                    bArr[i12] = (byte) i10;
                    return;
                } else {
                    try {
                        int i13 = this.f55901f;
                        this.f55901f = i13 + 1;
                        bArr[i13] = (byte) ((i10 & 127) | 128);
                        i10 >>>= 7;
                    } catch (IndexOutOfBoundsException e10) {
                        throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f55901f), Integer.valueOf(this.f55900e), 1), e10);
                    }
                }
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f55901f), Integer.valueOf(this.f55900e), 1), e10);
            }
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void T(int i10, long j10) throws IOException {
            Q(i10, 0);
            U(j10);
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void U(long j10) throws IOException {
            boolean z10 = AbstractC4896k.f55894c;
            byte[] bArr = this.f55899d;
            if (z10 && V() >= 10) {
                while ((j10 & (-128)) != 0) {
                    int i10 = this.f55901f;
                    this.f55901f = i10 + 1;
                    R0.k(bArr, i10, (byte) ((((int) j10) & 127) | 128));
                    j10 >>>= 7;
                }
                int i11 = this.f55901f;
                this.f55901f = i11 + 1;
                R0.k(bArr, i11, (byte) j10);
                return;
            }
            while ((j10 & (-128)) != 0) {
                try {
                    int i12 = this.f55901f;
                    this.f55901f = i12 + 1;
                    bArr[i12] = (byte) ((((int) j10) & 127) | 128);
                    j10 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f55901f), Integer.valueOf(this.f55900e), 1), e10);
                }
            }
            int i13 = this.f55901f;
            this.f55901f = i13 + 1;
            bArr[i13] = (byte) j10;
        }

        public final int V() {
            return this.f55900e - this.f55901f;
        }

        public final void W(byte[] bArr, int i10, int i11) throws IOException {
            try {
                System.arraycopy(bArr, i10, this.f55899d, this.f55901f, i11);
                this.f55901f += i11;
            } catch (IndexOutOfBoundsException e10) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f55901f), Integer.valueOf(this.f55900e), Integer.valueOf(i11)), e10);
            }
        }

        @Override // com.google.protobuf.AbstractC4888g
        public final void a(byte[] bArr, int i10, int i11) throws IOException {
            W(bArr, i10, i11);
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void w(byte b10) throws IOException {
            try {
                byte[] bArr = this.f55899d;
                int i10 = this.f55901f;
                this.f55901f = i10 + 1;
                bArr[i10] = b10;
            } catch (IndexOutOfBoundsException e10) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f55901f), Integer.valueOf(this.f55900e), 1), e10);
            }
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void x(int i10, boolean z10) throws IOException {
            Q(i10, 0);
            w(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void y(int i10, byte[] bArr) throws IOException {
            S(i10);
            W(bArr, 0, i10);
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void z(int i10, AbstractC4890h abstractC4890h) throws IOException {
            Q(i10, 2);
            A(abstractC4890h);
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.k$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c extends IOException {
        private static final long serialVersionUID = -6947486886997889499L;

        public c(IndexOutOfBoundsException indexOutOfBoundsException) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", indexOutOfBoundsException);
        }

        public c(String str, IndexOutOfBoundsException indexOutOfBoundsException) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(str), indexOutOfBoundsException);
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.k$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final OutputStream f55902g;

        public d(OutputStream outputStream, int i10) {
            super(i10);
            if (outputStream == null) {
                throw new NullPointerException("out");
            }
            this.f55902g = outputStream;
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void A(AbstractC4890h abstractC4890h) throws IOException {
            S(abstractC4890h.size());
            abstractC4890h.E(this);
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void C(int i10, int i11) throws IOException {
            b0(14);
            X(i10, 5);
            V(i11);
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void D(int i10) throws IOException {
            b0(4);
            V(i10);
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void E(int i10, long j10) throws IOException {
            b0(18);
            X(i10, 1);
            W(j10);
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void F(long j10) throws IOException {
            b0(8);
            W(j10);
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void H(int i10, int i11) throws IOException {
            b0(20);
            X(i10, 0);
            if (i11 >= 0) {
                Y(i11);
            } else {
                Z(i11);
            }
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void I(int i10) throws IOException {
            if (i10 >= 0) {
                S(i10);
            } else {
                U(i10);
            }
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void J(int i10, InterfaceC4889g0 interfaceC4889g0) throws IOException {
            Q(i10, 2);
            L(interfaceC4889g0);
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void K(int i10, InterfaceC4889g0 interfaceC4889g0, A0 a10) throws IOException {
            Q(i10, 2);
            S(((AbstractC4878b) interfaceC4889g0).getSerializedSize(a10));
            a10.e(interfaceC4889g0, this.f55895a);
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void L(InterfaceC4889g0 interfaceC4889g0) throws IOException {
            S(interfaceC4889g0.getSerializedSize());
            interfaceC4889g0.writeTo(this);
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void M(int i10, InterfaceC4889g0 interfaceC4889g0) throws IOException {
            Q(1, 3);
            R(2, i10);
            J(3, interfaceC4889g0);
            Q(1, 4);
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void N(int i10, AbstractC4890h abstractC4890h) throws IOException {
            Q(1, 3);
            R(2, i10);
            z(3, abstractC4890h);
            Q(1, 4);
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void O(int i10, String str) throws IOException {
            Q(i10, 2);
            P(str);
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void P(String str) throws IOException {
            try {
                int length = str.length() * 3;
                int iS = AbstractC4896k.s(length);
                int i10 = iS + length;
                int i11 = this.f55897e;
                if (i10 > i11) {
                    byte[] bArr = new byte[length];
                    int iD = S0.f55818a.d(str, bArr, 0, length);
                    S(iD);
                    c0(bArr, 0, iD);
                    return;
                }
                if (i10 > i11 - this.f55898f) {
                    a0();
                }
                int iS2 = AbstractC4896k.s(str.length());
                int i12 = this.f55898f;
                byte[] bArr2 = this.f55896d;
                try {
                    try {
                        if (iS2 == iS) {
                            int i13 = i12 + iS2;
                            this.f55898f = i13;
                            int iD2 = S0.f55818a.d(str, bArr2, i13, i11 - i13);
                            this.f55898f = i12;
                            Y((iD2 - i12) - iS2);
                            this.f55898f = iD2;
                        } else {
                            int iC = S0.c(str);
                            Y(iC);
                            this.f55898f = S0.f55818a.d(str, bArr2, this.f55898f, iC);
                        }
                    } catch (S0.d e10) {
                        this.f55898f = i12;
                        throw e10;
                    }
                } catch (ArrayIndexOutOfBoundsException e11) {
                    throw new c(e11);
                }
            } catch (S0.d e12) {
                v(str, e12);
            }
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void Q(int i10, int i11) throws IOException {
            S((i10 << 3) | i11);
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void R(int i10, int i11) throws IOException {
            b0(20);
            X(i10, 0);
            Y(i11);
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void S(int i10) throws IOException {
            b0(5);
            Y(i10);
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void T(int i10, long j10) throws IOException {
            b0(20);
            X(i10, 0);
            Z(j10);
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void U(long j10) throws IOException {
            b0(10);
            Z(j10);
        }

        @Override // com.google.protobuf.AbstractC4888g
        public final void a(byte[] bArr, int i10, int i11) throws IOException {
            c0(bArr, i10, i11);
        }

        public final void a0() throws IOException {
            this.f55902g.write(this.f55896d, 0, this.f55898f);
            this.f55898f = 0;
        }

        public final void b0(int i10) throws IOException {
            if (this.f55897e - this.f55898f < i10) {
                a0();
            }
        }

        public final void c0(byte[] bArr, int i10, int i11) throws IOException {
            int i12 = this.f55898f;
            int i13 = this.f55897e;
            int i14 = i13 - i12;
            byte[] bArr2 = this.f55896d;
            if (i14 >= i11) {
                System.arraycopy(bArr, i10, bArr2, i12, i11);
                this.f55898f += i11;
                return;
            }
            System.arraycopy(bArr, i10, bArr2, i12, i14);
            int i15 = i10 + i14;
            int i16 = i11 - i14;
            this.f55898f = i13;
            a0();
            if (i16 > i13) {
                this.f55902g.write(bArr, i15, i16);
            } else {
                System.arraycopy(bArr, i15, bArr2, 0, i16);
                this.f55898f = i16;
            }
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void w(byte b10) throws IOException {
            if (this.f55898f == this.f55897e) {
                a0();
            }
            int i10 = this.f55898f;
            this.f55898f = i10 + 1;
            this.f55896d[i10] = b10;
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void x(int i10, boolean z10) throws IOException {
            b0(11);
            X(i10, 0);
            byte b10 = z10 ? (byte) 1 : (byte) 0;
            int i11 = this.f55898f;
            this.f55898f = i11 + 1;
            this.f55896d[i11] = b10;
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void y(int i10, byte[] bArr) throws IOException {
            S(i10);
            c0(bArr, 0, i10);
        }

        @Override // com.google.protobuf.AbstractC4896k
        public final void z(int i10, AbstractC4890h abstractC4890h) throws IOException {
            Q(i10, 2);
            A(abstractC4890h);
        }
    }

    public static int b(int i10) {
        return q(i10) + 1;
    }

    public static int c(int i10, AbstractC4890h abstractC4890h) {
        return d(abstractC4890h) + q(i10);
    }

    public static int d(AbstractC4890h abstractC4890h) {
        int size = abstractC4890h.size();
        return s(size) + size;
    }

    public static int e(int i10) {
        return q(i10) + 8;
    }

    public static int f(int i10, int i11) {
        return l(i11) + q(i10);
    }

    public static int g(int i10) {
        return q(i10) + 4;
    }

    public static int h(int i10) {
        return q(i10) + 8;
    }

    public static int i(int i10) {
        return q(i10) + 4;
    }

    @Deprecated
    public static int j(int i10, InterfaceC4889g0 interfaceC4889g0, A0 a10) {
        return ((AbstractC4878b) interfaceC4889g0).getSerializedSize(a10) + (q(i10) * 2);
    }

    public static int k(int i10, int i11) {
        return l(i11) + q(i10);
    }

    public static int l(int i10) {
        if (i10 >= 0) {
            return s(i10);
        }
        return 10;
    }

    public static int m(int i10, long j10) {
        return u(j10) + q(i10);
    }

    public static int n(O o10) {
        int serializedSize;
        if (o10.f55800d != null) {
            serializedSize = o10.f55800d.size();
        } else {
            AbstractC4890h abstractC4890h = o10.f55797a;
            if (abstractC4890h != null) {
                serializedSize = abstractC4890h.size();
            } else {
                serializedSize = o10.f55799c != null ? o10.f55799c.getSerializedSize() : 0;
            }
        }
        return s(serializedSize) + serializedSize;
    }

    public static int o(int i10, InterfaceC4889g0 interfaceC4889g0) {
        int iQ = q(i10);
        int serializedSize = interfaceC4889g0.getSerializedSize();
        return s(serializedSize) + serializedSize + iQ;
    }

    public static int p(String str) {
        int length;
        try {
            length = S0.c(str);
        } catch (S0.d unused) {
            length = str.getBytes(K.f55772a).length;
        }
        return s(length) + length;
    }

    public static int q(int i10) {
        return s(i10 << 3);
    }

    public static int r(int i10, int i11) {
        return s(i11) + q(i10);
    }

    public static int s(int i10) {
        if ((i10 & (-128)) == 0) {
            return 1;
        }
        if ((i10 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i10) == 0) {
            return 3;
        }
        return (i10 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int t(int i10, long j10) {
        return u(j10) + q(i10);
    }

    public static int u(long j10) {
        int i10;
        if (((-128) & j10) == 0) {
            return 1;
        }
        if (j10 < 0) {
            return 10;
        }
        if (((-34359738368L) & j10) != 0) {
            j10 >>>= 28;
            i10 = 6;
        } else {
            i10 = 2;
        }
        if (((-2097152) & j10) != 0) {
            i10 += 2;
            j10 >>>= 14;
        }
        return (j10 & (-16384)) != 0 ? i10 + 1 : i10;
    }

    public abstract void A(AbstractC4890h abstractC4890h) throws IOException;

    public final void B(int i10, double d10) throws IOException {
        E(i10, Double.doubleToRawLongBits(d10));
    }

    public abstract void C(int i10, int i11) throws IOException;

    public abstract void D(int i10) throws IOException;

    public abstract void E(int i10, long j10) throws IOException;

    public abstract void F(long j10) throws IOException;

    public final void G(float f10, int i10) throws IOException {
        C(i10, Float.floatToRawIntBits(f10));
    }

    public abstract void H(int i10, int i11) throws IOException;

    public abstract void I(int i10) throws IOException;

    public abstract void J(int i10, InterfaceC4889g0 interfaceC4889g0) throws IOException;

    public abstract void K(int i10, InterfaceC4889g0 interfaceC4889g0, A0 a10) throws IOException;

    public abstract void L(InterfaceC4889g0 interfaceC4889g0) throws IOException;

    public abstract void M(int i10, InterfaceC4889g0 interfaceC4889g0) throws IOException;

    public abstract void N(int i10, AbstractC4890h abstractC4890h) throws IOException;

    public abstract void O(int i10, String str) throws IOException;

    public abstract void P(String str) throws IOException;

    public abstract void Q(int i10, int i11) throws IOException;

    public abstract void R(int i10, int i11) throws IOException;

    public abstract void S(int i10) throws IOException;

    public abstract void T(int i10, long j10) throws IOException;

    public abstract void U(long j10) throws IOException;

    public final void v(String str, S0.d dVar) throws IOException {
        f55893b.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) dVar);
        byte[] bytes = str.getBytes(K.f55772a);
        try {
            S(bytes.length);
            a(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e10) {
            throw new c(e10);
        }
    }

    public abstract void w(byte b10) throws IOException;

    public abstract void x(int i10, boolean z10) throws IOException;

    public abstract void y(int i10, byte[] bArr) throws IOException;

    public abstract void z(int i10, AbstractC4890h abstractC4890h) throws IOException;
}
