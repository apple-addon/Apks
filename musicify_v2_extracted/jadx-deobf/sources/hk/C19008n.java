package hk;

import bi.C10073l;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import kotlin.jvm.internal.C19981l;
import p000A.C0004e;

/* JADX INFO: renamed from: hk.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19008n {

    /* JADX INFO: renamed from: a */
    public final InputStream f60922a;

    /* JADX INFO: renamed from: b */
    public final CharsetDecoder f60923b;

    /* JADX INFO: renamed from: c */
    public final ByteBuffer f60924c;

    /* JADX INFO: renamed from: d */
    public boolean f60925d;

    /* JADX INFO: renamed from: e */
    public char f60926e;

    public C19008n(InputStream inputStream, Charset charset) {
        byte[] bArr;
        C19981l.m26525g(charset, "charset");
        this.f60922a = inputStream;
        CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        this.f60923b = charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        C19002h c19002h = C19002h.f60913c;
        synchronized (c19002h) {
            C10073l<byte[]> c10073l = c19002h.f60914a;
            bArr = null;
            byte[] bArrRemoveLast = c10073l.isEmpty() ? null : c10073l.removeLast();
            if (bArrRemoveLast != null) {
                c19002h.f60915b -= bArrRemoveLast.length / 2;
                bArr = bArrRemoveLast;
            }
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr == null ? new byte[8196] : bArr);
        this.f60924c = byteBufferWrap;
        byteBufferWrap.flip();
    }

    /* JADX INFO: renamed from: a */
    public final int m25234a(char[] cArr, int i10, int i11) throws CharacterCodingException {
        int i12;
        CharsetDecoder charsetDecoder;
        char c10;
        if (i11 == 0) {
            return 0;
        }
        if (i10 < 0 || i10 >= cArr.length || i11 < 0 || i10 + i11 > cArr.length) {
            StringBuilder sbM31d = C0004e.m31d("Unexpected arguments: ", i10, ", ", i11, ", ");
            sbM31d.append(cArr.length);
            throw new IllegalArgumentException(sbM31d.toString().toString());
        }
        boolean z10 = true;
        if (this.f60925d) {
            cArr[i10] = this.f60926e;
            i10++;
            i11--;
            this.f60925d = false;
            if (i11 == 0) {
                return 1;
            }
            i12 = 1;
        } else {
            i12 = 0;
        }
        if (i11 == 1) {
            if (this.f60925d) {
                this.f60925d = false;
                c10 = this.f60926e;
            } else {
                char[] cArr2 = new char[2];
                int iM25234a = m25234a(cArr2, 0, 2);
                if (iM25234a == -1) {
                    c10 = 65535;
                } else if (iM25234a == 1) {
                    c10 = cArr2[0];
                } else {
                    if (iM25234a != 2) {
                        throw new IllegalStateException(("Unreachable state: " + iM25234a).toString());
                    }
                    this.f60926e = cArr2[1];
                    this.f60925d = true;
                    c10 = cArr2[0];
                }
            }
            if (c10 != 65535) {
                cArr[i10] = c10;
                return i12 + 1;
            }
            if (i12 == 0) {
                return -1;
            }
            return i12;
        }
        CharBuffer charBufferWrap = CharBuffer.wrap(cArr, i10, i11);
        if (charBufferWrap.position() != 0) {
            charBufferWrap = charBufferWrap.slice();
        }
        CharBuffer charBuffer = charBufferWrap;
        boolean z11 = false;
        while (true) {
            charsetDecoder = this.f60923b;
            ByteBuffer byteBuffer = this.f60924c;
            CoderResult coderResultDecode = charsetDecoder.decode(byteBuffer, charBuffer, z11);
            if (coderResultDecode.isUnderflow()) {
                if (z11 || !charBuffer.hasRemaining()) {
                    z10 = z11;
                    break;
                }
                byteBuffer.compact();
                try {
                    int iLimit = byteBuffer.limit();
                    int iPosition = byteBuffer.position();
                    int iRemaining = this.f60922a.read(byteBuffer.array(), byteBuffer.arrayOffset() + iPosition, iPosition <= iLimit ? iLimit - iPosition : 0);
                    if (iRemaining < 0) {
                        byteBuffer.flip();
                    } else {
                        byteBuffer.position(iPosition + iRemaining);
                        byteBuffer.flip();
                        iRemaining = byteBuffer.remaining();
                    }
                    if (iRemaining < 0) {
                        if (charBuffer.position() == 0 && !byteBuffer.hasRemaining()) {
                            break;
                        }
                        charsetDecoder.reset();
                        z11 = true;
                    } else {
                        continue;
                    }
                } catch (Throwable th2) {
                    byteBuffer.flip();
                    throw th2;
                }
            } else {
                if (coderResultDecode.isOverflow()) {
                    charBuffer.position();
                    z10 = z11;
                    break;
                }
                coderResultDecode.throwException();
            }
        }
        if (z10) {
            charsetDecoder.reset();
        }
        return (charBuffer.position() != 0 ? charBuffer.position() : -1) + i12;
    }
}
