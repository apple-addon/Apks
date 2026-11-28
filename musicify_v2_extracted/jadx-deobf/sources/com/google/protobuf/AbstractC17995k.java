package com.google.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.protobuf.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC17995k extends AbstractC17987g {

    /* JADX INFO: renamed from: b */
    public static final Logger f57373b = Logger.getLogger(AbstractC17995k.class.getName());

    /* JADX INFO: renamed from: c */
    public static final boolean f57374c = C17963R0.f57288e;

    /* JADX INFO: renamed from: a */
    public C17997l f57375a;

    /* JADX INFO: renamed from: com.google.protobuf.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends AbstractC17995k {

        /* JADX INFO: renamed from: d */
        public final byte[] f57376d;

        /* JADX INFO: renamed from: e */
        public final int f57377e;

        /* JADX INFO: renamed from: f */
        public int f57378f;

        public a(int i10) {
            if (i10 < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i10, 20)];
            this.f57376d = bArr;
            this.f57377e = bArr.length;
        }

        /* JADX INFO: renamed from: V */
        public final void m23605V(int i10) {
            int i11 = this.f57378f;
            int i12 = i11 + 1;
            this.f57378f = i12;
            byte[] bArr = this.f57376d;
            bArr[i11] = (byte) (i10 & 255);
            int i13 = i11 + 2;
            this.f57378f = i13;
            bArr[i12] = (byte) ((i10 >> 8) & 255);
            int i14 = i11 + 3;
            this.f57378f = i14;
            bArr[i13] = (byte) ((i10 >> 16) & 255);
            this.f57378f = i11 + 4;
            bArr[i14] = (byte) ((i10 >> 24) & 255);
        }

        /* JADX INFO: renamed from: W */
        public final void m23606W(long j10) {
            int i10 = this.f57378f;
            int i11 = i10 + 1;
            this.f57378f = i11;
            byte[] bArr = this.f57376d;
            bArr[i10] = (byte) (j10 & 255);
            int i12 = i10 + 2;
            this.f57378f = i12;
            bArr[i11] = (byte) ((j10 >> 8) & 255);
            int i13 = i10 + 3;
            this.f57378f = i13;
            bArr[i12] = (byte) ((j10 >> 16) & 255);
            int i14 = i10 + 4;
            this.f57378f = i14;
            bArr[i13] = (byte) (255 & (j10 >> 24));
            int i15 = i10 + 5;
            this.f57378f = i15;
            bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
            int i16 = i10 + 6;
            this.f57378f = i16;
            bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
            int i17 = i10 + 7;
            this.f57378f = i17;
            bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
            this.f57378f = i10 + 8;
            bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
        }

        /* JADX INFO: renamed from: X */
        public final void m23607X(int i10, int i11) {
            m23608Y((i10 << 3) | i11);
        }

        /* JADX INFO: renamed from: Y */
        public final void m23608Y(int i10) {
            boolean z10 = AbstractC17995k.f57374c;
            byte[] bArr = this.f57376d;
            if (z10) {
                while ((i10 & (-128)) != 0) {
                    int i11 = this.f57378f;
                    this.f57378f = i11 + 1;
                    C17963R0.m23350k(bArr, i11, (byte) ((i10 & 127) | 128));
                    i10 >>>= 7;
                }
                int i12 = this.f57378f;
                this.f57378f = i12 + 1;
                C17963R0.m23350k(bArr, i12, (byte) i10);
                return;
            }
            while ((i10 & (-128)) != 0) {
                int i13 = this.f57378f;
                this.f57378f = i13 + 1;
                bArr[i13] = (byte) ((i10 & 127) | 128);
                i10 >>>= 7;
            }
            int i14 = this.f57378f;
            this.f57378f = i14 + 1;
            bArr[i14] = (byte) i10;
        }

        /* JADX INFO: renamed from: Z */
        public final void m23609Z(long j10) {
            boolean z10 = AbstractC17995k.f57374c;
            byte[] bArr = this.f57376d;
            if (z10) {
                while ((j10 & (-128)) != 0) {
                    int i10 = this.f57378f;
                    this.f57378f = i10 + 1;
                    C17963R0.m23350k(bArr, i10, (byte) ((((int) j10) & 127) | 128));
                    j10 >>>= 7;
                }
                int i11 = this.f57378f;
                this.f57378f = i11 + 1;
                C17963R0.m23350k(bArr, i11, (byte) j10);
                return;
            }
            while ((j10 & (-128)) != 0) {
                int i12 = this.f57378f;
                this.f57378f = i12 + 1;
                bArr[i12] = (byte) ((((int) j10) & 127) | 128);
                j10 >>>= 7;
            }
            int i13 = this.f57378f;
            this.f57378f = i13 + 1;
            bArr[i13] = (byte) j10;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.k$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends AbstractC17995k {

        /* JADX INFO: renamed from: d */
        public final byte[] f57379d;

        /* JADX INFO: renamed from: e */
        public final int f57380e;

        /* JADX INFO: renamed from: f */
        public int f57381f;

        public b(byte[] bArr, int i10) {
            if (((bArr.length - i10) | i10) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i10)));
            }
            this.f57379d = bArr;
            this.f57381f = 0;
            this.f57380e = i10;
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: A */
        public final void mo23579A(AbstractC17989h abstractC17989h) throws IOException {
            mo23597S(abstractC17989h.size());
            abstractC17989h.mo23440E(this);
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: C */
        public final void mo23581C(int i10, int i11) throws IOException {
            mo23595Q(i10, 5);
            mo23582D(i11);
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: D */
        public final void mo23582D(int i10) throws IOException {
            try {
                byte[] bArr = this.f57379d;
                int i11 = this.f57381f;
                int i12 = i11 + 1;
                this.f57381f = i12;
                bArr[i11] = (byte) (i10 & 255);
                int i13 = i11 + 2;
                this.f57381f = i13;
                bArr[i12] = (byte) ((i10 >> 8) & 255);
                int i14 = i11 + 3;
                this.f57381f = i14;
                bArr[i13] = (byte) ((i10 >> 16) & 255);
                this.f57381f = i11 + 4;
                bArr[i14] = (byte) ((i10 >> 24) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f57381f), Integer.valueOf(this.f57380e), 1), e10);
            }
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: E */
        public final void mo23583E(int i10, long j10) throws IOException {
            mo23595Q(i10, 1);
            mo23584F(j10);
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: F */
        public final void mo23584F(long j10) throws IOException {
            try {
                byte[] bArr = this.f57379d;
                int i10 = this.f57381f;
                int i11 = i10 + 1;
                this.f57381f = i11;
                bArr[i10] = (byte) (((int) j10) & 255);
                int i12 = i10 + 2;
                this.f57381f = i12;
                bArr[i11] = (byte) (((int) (j10 >> 8)) & 255);
                int i13 = i10 + 3;
                this.f57381f = i13;
                bArr[i12] = (byte) (((int) (j10 >> 16)) & 255);
                int i14 = i10 + 4;
                this.f57381f = i14;
                bArr[i13] = (byte) (((int) (j10 >> 24)) & 255);
                int i15 = i10 + 5;
                this.f57381f = i15;
                bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
                int i16 = i10 + 6;
                this.f57381f = i16;
                bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
                int i17 = i10 + 7;
                this.f57381f = i17;
                bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
                this.f57381f = i10 + 8;
                bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f57381f), Integer.valueOf(this.f57380e), 1), e10);
            }
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: H */
        public final void mo23586H(int i10, int i11) throws IOException {
            mo23595Q(i10, 0);
            mo23587I(i11);
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: I */
        public final void mo23587I(int i10) throws IOException {
            if (i10 >= 0) {
                mo23597S(i10);
            } else {
                mo23599U(i10);
            }
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: J */
        public final void mo23588J(int i10, InterfaceC17988g0 interfaceC17988g0) throws IOException {
            mo23595Q(i10, 2);
            mo23590L(interfaceC17988g0);
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: K */
        public final void mo23589K(int i10, InterfaceC17988g0 interfaceC17988g0, InterfaceC17930A0 interfaceC17930A0) throws IOException {
            mo23595Q(i10, 2);
            mo23597S(((AbstractC17977b) interfaceC17988g0).getSerializedSize(interfaceC17930A0));
            interfaceC17930A0.mo23089e(interfaceC17988g0, this.f57375a);
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: L */
        public final void mo23590L(InterfaceC17988g0 interfaceC17988g0) throws IOException {
            mo23597S(interfaceC17988g0.getSerializedSize());
            interfaceC17988g0.writeTo(this);
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: M */
        public final void mo23591M(int i10, InterfaceC17988g0 interfaceC17988g0) throws IOException {
            mo23595Q(1, 3);
            mo23596R(2, i10);
            mo23588J(3, interfaceC17988g0);
            mo23595Q(1, 4);
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: N */
        public final void mo23592N(int i10, AbstractC17989h abstractC17989h) throws IOException {
            mo23595Q(1, 3);
            mo23596R(2, i10);
            mo23604z(3, abstractC17989h);
            mo23595Q(1, 4);
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: O */
        public final void mo23593O(int i10, String str) throws IOException {
            mo23595Q(i10, 2);
            mo23594P(str);
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: P */
        public final void mo23594P(String str) throws IOException {
            int i10 = this.f57381f;
            try {
                int iM23576s = AbstractC17995k.m23576s(str.length() * 3);
                int iM23576s2 = AbstractC17995k.m23576s(str.length());
                byte[] bArr = this.f57379d;
                if (iM23576s2 != iM23576s) {
                    mo23597S(C17965S0.m23385c(str));
                    this.f57381f = C17965S0.f57296a.mo23395d(str, bArr, this.f57381f, m23610V());
                    return;
                }
                int i11 = i10 + iM23576s2;
                this.f57381f = i11;
                int iMo23395d = C17965S0.f57296a.mo23395d(str, bArr, i11, m23610V());
                this.f57381f = i10;
                mo23597S((iMo23395d - i10) - iM23576s2);
                this.f57381f = iMo23395d;
            } catch (C17965S0.d e10) {
                this.f57381f = i10;
                m23600v(str, e10);
            } catch (IndexOutOfBoundsException e11) {
                throw new c(e11);
            }
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: Q */
        public final void mo23595Q(int i10, int i11) throws IOException {
            mo23597S((i10 << 3) | i11);
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: R */
        public final void mo23596R(int i10, int i11) throws IOException {
            mo23595Q(i10, 0);
            mo23597S(i11);
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: S */
        public final void mo23597S(int i10) throws IOException {
            while (true) {
                int i11 = i10 & (-128);
                byte[] bArr = this.f57379d;
                if (i11 == 0) {
                    int i12 = this.f57381f;
                    this.f57381f = i12 + 1;
                    bArr[i12] = (byte) i10;
                    return;
                } else {
                    try {
                        int i13 = this.f57381f;
                        this.f57381f = i13 + 1;
                        bArr[i13] = (byte) ((i10 & 127) | 128);
                        i10 >>>= 7;
                    } catch (IndexOutOfBoundsException e10) {
                        throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f57381f), Integer.valueOf(this.f57380e), 1), e10);
                    }
                }
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f57381f), Integer.valueOf(this.f57380e), 1), e10);
            }
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: T */
        public final void mo23598T(int i10, long j10) throws IOException {
            mo23595Q(i10, 0);
            mo23599U(j10);
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: U */
        public final void mo23599U(long j10) throws IOException {
            boolean z10 = AbstractC17995k.f57374c;
            byte[] bArr = this.f57379d;
            if (z10 && m23610V() >= 10) {
                while ((j10 & (-128)) != 0) {
                    int i10 = this.f57381f;
                    this.f57381f = i10 + 1;
                    C17963R0.m23350k(bArr, i10, (byte) ((((int) j10) & 127) | 128));
                    j10 >>>= 7;
                }
                int i11 = this.f57381f;
                this.f57381f = i11 + 1;
                C17963R0.m23350k(bArr, i11, (byte) j10);
                return;
            }
            while ((j10 & (-128)) != 0) {
                try {
                    int i12 = this.f57381f;
                    this.f57381f = i12 + 1;
                    bArr[i12] = (byte) ((((int) j10) & 127) | 128);
                    j10 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f57381f), Integer.valueOf(this.f57380e), 1), e10);
                }
            }
            int i13 = this.f57381f;
            this.f57381f = i13 + 1;
            bArr[i13] = (byte) j10;
        }

        /* JADX INFO: renamed from: V */
        public final int m23610V() {
            return this.f57380e - this.f57381f;
        }

        /* JADX INFO: renamed from: W */
        public final void m23611W(byte[] bArr, int i10, int i11) throws IOException {
            try {
                System.arraycopy(bArr, i10, this.f57379d, this.f57381f, i11);
                this.f57381f += i11;
            } catch (IndexOutOfBoundsException e10) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f57381f), Integer.valueOf(this.f57380e), Integer.valueOf(i11)), e10);
            }
        }

        @Override // com.google.protobuf.AbstractC17987g
        /* JADX INFO: renamed from: a */
        public final void mo23433a(byte[] bArr, int i10, int i11) throws IOException {
            m23611W(bArr, i10, i11);
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: w */
        public final void mo23601w(byte b10) throws IOException {
            try {
                byte[] bArr = this.f57379d;
                int i10 = this.f57381f;
                this.f57381f = i10 + 1;
                bArr[i10] = b10;
            } catch (IndexOutOfBoundsException e10) {
                throw new c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f57381f), Integer.valueOf(this.f57380e), 1), e10);
            }
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: x */
        public final void mo23602x(int i10, boolean z10) throws IOException {
            mo23595Q(i10, 0);
            mo23601w(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: y */
        public final void mo23603y(int i10, byte[] bArr) throws IOException {
            mo23597S(i10);
            m23611W(bArr, 0, i10);
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: z */
        public final void mo23604z(int i10, AbstractC17989h abstractC17989h) throws IOException {
            mo23595Q(i10, 2);
            mo23579A(abstractC17989h);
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

        /* JADX INFO: renamed from: g */
        public final OutputStream f57382g;

        public d(OutputStream outputStream, int i10) {
            super(i10);
            if (outputStream == null) {
                throw new NullPointerException("out");
            }
            this.f57382g = outputStream;
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: A */
        public final void mo23579A(AbstractC17989h abstractC17989h) throws IOException {
            mo23597S(abstractC17989h.size());
            abstractC17989h.mo23440E(this);
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: C */
        public final void mo23581C(int i10, int i11) throws IOException {
            m23613b0(14);
            m23607X(i10, 5);
            m23605V(i11);
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: D */
        public final void mo23582D(int i10) throws IOException {
            m23613b0(4);
            m23605V(i10);
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: E */
        public final void mo23583E(int i10, long j10) throws IOException {
            m23613b0(18);
            m23607X(i10, 1);
            m23606W(j10);
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: F */
        public final void mo23584F(long j10) throws IOException {
            m23613b0(8);
            m23606W(j10);
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: H */
        public final void mo23586H(int i10, int i11) throws IOException {
            m23613b0(20);
            m23607X(i10, 0);
            if (i11 >= 0) {
                m23608Y(i11);
            } else {
                m23609Z(i11);
            }
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: I */
        public final void mo23587I(int i10) throws IOException {
            if (i10 >= 0) {
                mo23597S(i10);
            } else {
                mo23599U(i10);
            }
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: J */
        public final void mo23588J(int i10, InterfaceC17988g0 interfaceC17988g0) throws IOException {
            mo23595Q(i10, 2);
            mo23590L(interfaceC17988g0);
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: K */
        public final void mo23589K(int i10, InterfaceC17988g0 interfaceC17988g0, InterfaceC17930A0 interfaceC17930A0) throws IOException {
            mo23595Q(i10, 2);
            mo23597S(((AbstractC17977b) interfaceC17988g0).getSerializedSize(interfaceC17930A0));
            interfaceC17930A0.mo23089e(interfaceC17988g0, this.f57375a);
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: L */
        public final void mo23590L(InterfaceC17988g0 interfaceC17988g0) throws IOException {
            mo23597S(interfaceC17988g0.getSerializedSize());
            interfaceC17988g0.writeTo(this);
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: M */
        public final void mo23591M(int i10, InterfaceC17988g0 interfaceC17988g0) throws IOException {
            mo23595Q(1, 3);
            mo23596R(2, i10);
            mo23588J(3, interfaceC17988g0);
            mo23595Q(1, 4);
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: N */
        public final void mo23592N(int i10, AbstractC17989h abstractC17989h) throws IOException {
            mo23595Q(1, 3);
            mo23596R(2, i10);
            mo23604z(3, abstractC17989h);
            mo23595Q(1, 4);
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: O */
        public final void mo23593O(int i10, String str) throws IOException {
            mo23595Q(i10, 2);
            mo23594P(str);
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: P */
        public final void mo23594P(String str) throws IOException {
            try {
                int length = str.length() * 3;
                int iM23576s = AbstractC17995k.m23576s(length);
                int i10 = iM23576s + length;
                int i11 = this.f57377e;
                if (i10 > i11) {
                    byte[] bArr = new byte[length];
                    int iMo23395d = C17965S0.f57296a.mo23395d(str, bArr, 0, length);
                    mo23597S(iMo23395d);
                    m23614c0(bArr, 0, iMo23395d);
                    return;
                }
                if (i10 > i11 - this.f57378f) {
                    m23612a0();
                }
                int iM23576s2 = AbstractC17995k.m23576s(str.length());
                int i12 = this.f57378f;
                byte[] bArr2 = this.f57376d;
                try {
                    try {
                        if (iM23576s2 == iM23576s) {
                            int i13 = i12 + iM23576s2;
                            this.f57378f = i13;
                            int iMo23395d2 = C17965S0.f57296a.mo23395d(str, bArr2, i13, i11 - i13);
                            this.f57378f = i12;
                            m23608Y((iMo23395d2 - i12) - iM23576s2);
                            this.f57378f = iMo23395d2;
                        } else {
                            int iM23385c = C17965S0.m23385c(str);
                            m23608Y(iM23385c);
                            this.f57378f = C17965S0.f57296a.mo23395d(str, bArr2, this.f57378f, iM23385c);
                        }
                    } catch (C17965S0.d e10) {
                        this.f57378f = i12;
                        throw e10;
                    }
                } catch (ArrayIndexOutOfBoundsException e11) {
                    throw new c(e11);
                }
            } catch (C17965S0.d e12) {
                m23600v(str, e12);
            }
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: Q */
        public final void mo23595Q(int i10, int i11) throws IOException {
            mo23597S((i10 << 3) | i11);
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: R */
        public final void mo23596R(int i10, int i11) throws IOException {
            m23613b0(20);
            m23607X(i10, 0);
            m23608Y(i11);
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: S */
        public final void mo23597S(int i10) throws IOException {
            m23613b0(5);
            m23608Y(i10);
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: T */
        public final void mo23598T(int i10, long j10) throws IOException {
            m23613b0(20);
            m23607X(i10, 0);
            m23609Z(j10);
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: U */
        public final void mo23599U(long j10) throws IOException {
            m23613b0(10);
            m23609Z(j10);
        }

        @Override // com.google.protobuf.AbstractC17987g
        /* JADX INFO: renamed from: a */
        public final void mo23433a(byte[] bArr, int i10, int i11) throws IOException {
            m23614c0(bArr, i10, i11);
        }

        /* JADX INFO: renamed from: a0 */
        public final void m23612a0() throws IOException {
            this.f57382g.write(this.f57376d, 0, this.f57378f);
            this.f57378f = 0;
        }

        /* JADX INFO: renamed from: b0 */
        public final void m23613b0(int i10) throws IOException {
            if (this.f57377e - this.f57378f < i10) {
                m23612a0();
            }
        }

        /* JADX INFO: renamed from: c0 */
        public final void m23614c0(byte[] bArr, int i10, int i11) throws IOException {
            int i12 = this.f57378f;
            int i13 = this.f57377e;
            int i14 = i13 - i12;
            byte[] bArr2 = this.f57376d;
            if (i14 >= i11) {
                System.arraycopy(bArr, i10, bArr2, i12, i11);
                this.f57378f += i11;
                return;
            }
            System.arraycopy(bArr, i10, bArr2, i12, i14);
            int i15 = i10 + i14;
            int i16 = i11 - i14;
            this.f57378f = i13;
            m23612a0();
            if (i16 > i13) {
                this.f57382g.write(bArr, i15, i16);
            } else {
                System.arraycopy(bArr, i15, bArr2, 0, i16);
                this.f57378f = i16;
            }
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: w */
        public final void mo23601w(byte b10) throws IOException {
            if (this.f57378f == this.f57377e) {
                m23612a0();
            }
            int i10 = this.f57378f;
            this.f57378f = i10 + 1;
            this.f57376d[i10] = b10;
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: x */
        public final void mo23602x(int i10, boolean z10) throws IOException {
            m23613b0(11);
            m23607X(i10, 0);
            byte b10 = z10 ? (byte) 1 : (byte) 0;
            int i11 = this.f57378f;
            this.f57378f = i11 + 1;
            this.f57376d[i11] = b10;
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: y */
        public final void mo23603y(int i10, byte[] bArr) throws IOException {
            mo23597S(i10);
            m23614c0(bArr, 0, i10);
        }

        @Override // com.google.protobuf.AbstractC17995k
        /* JADX INFO: renamed from: z */
        public final void mo23604z(int i10, AbstractC17989h abstractC17989h) throws IOException {
            mo23595Q(i10, 2);
            mo23579A(abstractC17989h);
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m23559b(int i10) {
        return m23574q(i10) + 1;
    }

    /* JADX INFO: renamed from: c */
    public static int m23560c(int i10, AbstractC17989h abstractC17989h) {
        return m23561d(abstractC17989h) + m23574q(i10);
    }

    /* JADX INFO: renamed from: d */
    public static int m23561d(AbstractC17989h abstractC17989h) {
        int size = abstractC17989h.size();
        return m23576s(size) + size;
    }

    /* JADX INFO: renamed from: e */
    public static int m23562e(int i10) {
        return m23574q(i10) + 8;
    }

    /* JADX INFO: renamed from: f */
    public static int m23563f(int i10, int i11) {
        return m23569l(i11) + m23574q(i10);
    }

    /* JADX INFO: renamed from: g */
    public static int m23564g(int i10) {
        return m23574q(i10) + 4;
    }

    /* JADX INFO: renamed from: h */
    public static int m23565h(int i10) {
        return m23574q(i10) + 8;
    }

    /* JADX INFO: renamed from: i */
    public static int m23566i(int i10) {
        return m23574q(i10) + 4;
    }

    @Deprecated
    /* JADX INFO: renamed from: j */
    public static int m23567j(int i10, InterfaceC17988g0 interfaceC17988g0, InterfaceC17930A0 interfaceC17930A0) {
        return ((AbstractC17977b) interfaceC17988g0).getSerializedSize(interfaceC17930A0) + (m23574q(i10) * 2);
    }

    /* JADX INFO: renamed from: k */
    public static int m23568k(int i10, int i11) {
        return m23569l(i11) + m23574q(i10);
    }

    /* JADX INFO: renamed from: l */
    public static int m23569l(int i10) {
        if (i10 >= 0) {
            return m23576s(i10);
        }
        return 10;
    }

    /* JADX INFO: renamed from: m */
    public static int m23570m(int i10, long j10) {
        return m23578u(j10) + m23574q(i10);
    }

    /* JADX INFO: renamed from: n */
    public static int m23571n(C17957O c17957o) {
        int serializedSize;
        if (c17957o.f57278d != null) {
            serializedSize = c17957o.f57278d.size();
        } else {
            AbstractC17989h abstractC17989h = c17957o.f57275a;
            if (abstractC17989h != null) {
                serializedSize = abstractC17989h.size();
            } else {
                serializedSize = c17957o.f57277c != null ? c17957o.f57277c.getSerializedSize() : 0;
            }
        }
        return m23576s(serializedSize) + serializedSize;
    }

    /* JADX INFO: renamed from: o */
    public static int m23572o(int i10, InterfaceC17988g0 interfaceC17988g0) {
        int iM23574q = m23574q(i10);
        int serializedSize = interfaceC17988g0.getSerializedSize();
        return m23576s(serializedSize) + serializedSize + iM23574q;
    }

    /* JADX INFO: renamed from: p */
    public static int m23573p(String str) {
        int length;
        try {
            length = C17965S0.m23385c(str);
        } catch (C17965S0.d unused) {
            length = str.getBytes(C17949K.f57250a).length;
        }
        return m23576s(length) + length;
    }

    /* JADX INFO: renamed from: q */
    public static int m23574q(int i10) {
        return m23576s(i10 << 3);
    }

    /* JADX INFO: renamed from: r */
    public static int m23575r(int i10, int i11) {
        return m23576s(i11) + m23574q(i10);
    }

    /* JADX INFO: renamed from: s */
    public static int m23576s(int i10) {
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

    /* JADX INFO: renamed from: t */
    public static int m23577t(int i10, long j10) {
        return m23578u(j10) + m23574q(i10);
    }

    /* JADX INFO: renamed from: u */
    public static int m23578u(long j10) {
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

    /* JADX INFO: renamed from: A */
    public abstract void mo23579A(AbstractC17989h abstractC17989h) throws IOException;

    /* JADX INFO: renamed from: B */
    public final void m23580B(int i10, double d10) throws IOException {
        mo23583E(i10, Double.doubleToRawLongBits(d10));
    }

    /* JADX INFO: renamed from: C */
    public abstract void mo23581C(int i10, int i11) throws IOException;

    /* JADX INFO: renamed from: D */
    public abstract void mo23582D(int i10) throws IOException;

    /* JADX INFO: renamed from: E */
    public abstract void mo23583E(int i10, long j10) throws IOException;

    /* JADX INFO: renamed from: F */
    public abstract void mo23584F(long j10) throws IOException;

    /* JADX INFO: renamed from: G */
    public final void m23585G(float f10, int i10) throws IOException {
        mo23581C(i10, Float.floatToRawIntBits(f10));
    }

    /* JADX INFO: renamed from: H */
    public abstract void mo23586H(int i10, int i11) throws IOException;

    /* JADX INFO: renamed from: I */
    public abstract void mo23587I(int i10) throws IOException;

    /* JADX INFO: renamed from: J */
    public abstract void mo23588J(int i10, InterfaceC17988g0 interfaceC17988g0) throws IOException;

    /* JADX INFO: renamed from: K */
    public abstract void mo23589K(int i10, InterfaceC17988g0 interfaceC17988g0, InterfaceC17930A0 interfaceC17930A0) throws IOException;

    /* JADX INFO: renamed from: L */
    public abstract void mo23590L(InterfaceC17988g0 interfaceC17988g0) throws IOException;

    /* JADX INFO: renamed from: M */
    public abstract void mo23591M(int i10, InterfaceC17988g0 interfaceC17988g0) throws IOException;

    /* JADX INFO: renamed from: N */
    public abstract void mo23592N(int i10, AbstractC17989h abstractC17989h) throws IOException;

    /* JADX INFO: renamed from: O */
    public abstract void mo23593O(int i10, String str) throws IOException;

    /* JADX INFO: renamed from: P */
    public abstract void mo23594P(String str) throws IOException;

    /* JADX INFO: renamed from: Q */
    public abstract void mo23595Q(int i10, int i11) throws IOException;

    /* JADX INFO: renamed from: R */
    public abstract void mo23596R(int i10, int i11) throws IOException;

    /* JADX INFO: renamed from: S */
    public abstract void mo23597S(int i10) throws IOException;

    /* JADX INFO: renamed from: T */
    public abstract void mo23598T(int i10, long j10) throws IOException;

    /* JADX INFO: renamed from: U */
    public abstract void mo23599U(long j10) throws IOException;

    /* JADX INFO: renamed from: v */
    public final void m23600v(String str, C17965S0.d dVar) throws IOException {
        f57373b.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) dVar);
        byte[] bytes = str.getBytes(C17949K.f57250a);
        try {
            mo23597S(bytes.length);
            mo23433a(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e10) {
            throw new c(e10);
        }
    }

    /* JADX INFO: renamed from: w */
    public abstract void mo23601w(byte b10) throws IOException;

    /* JADX INFO: renamed from: x */
    public abstract void mo23602x(int i10, boolean z10) throws IOException;

    /* JADX INFO: renamed from: y */
    public abstract void mo23603y(int i10, byte[] bArr) throws IOException;

    /* JADX INFO: renamed from: z */
    public abstract void mo23604z(int i10, AbstractC17989h abstractC17989h) throws IOException;
}
