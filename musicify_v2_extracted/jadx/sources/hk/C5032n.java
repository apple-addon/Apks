package hk;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import p042bi.C3148l;

/* JADX INFO: renamed from: hk.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5032n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f59360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharsetDecoder f59361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ByteBuffer f59362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f59363d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public char f59364e;

    public C5032n(InputStream inputStream, Charset charset) {
        byte[] bArr;
        kotlin.jvm.internal.l.g(charset, "charset");
        this.f59360a = inputStream;
        CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        this.f59361b = charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        C5026h c5026h = C5026h.f59351c;
        synchronized (c5026h) {
            C3148l<byte[]> c3148l = c5026h.f59352a;
            bArr = null;
            byte[] bArrRemoveLast = c3148l.isEmpty() ? null : c3148l.removeLast();
            if (bArrRemoveLast != null) {
                c5026h.f59353b -= bArrRemoveLast.length / 2;
                bArr = bArrRemoveLast;
            }
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr == null ? new byte[8196] : bArr);
        this.f59362c = byteBufferWrap;
        byteBufferWrap.flip();
    }

    public final int a(char[] cArr, int i10, int i11) throws CharacterCodingException {
        int i12;
        CharsetDecoder charsetDecoder;
        char c10;
        if (i11 == 0) {
            return 0;
        }
        if (i10 < 0 || i10 >= cArr.length || i11 < 0 || i10 + i11 > cArr.length) {
            StringBuilder sbD = A.e.d("Unexpected arguments: ", i10, ", ", i11, ", ");
            sbD.append(cArr.length);
            throw new IllegalArgumentException(sbD.toString().toString());
        }
        boolean z10 = true;
        if (this.f59363d) {
            cArr[i10] = this.f59364e;
            i10++;
            i11--;
            this.f59363d = false;
            if (i11 == 0) {
                return 1;
            }
            i12 = 1;
        } else {
            i12 = 0;
        }
        if (i11 == 1) {
            if (this.f59363d) {
                this.f59363d = false;
                c10 = this.f59364e;
            } else {
                char[] cArr2 = new char[2];
                int iA = a(cArr2, 0, 2);
                if (iA == -1) {
                    c10 = 65535;
                } else if (iA == 1) {
                    c10 = cArr2[0];
                } else {
                    if (iA != 2) {
                        throw new IllegalStateException(("Unreachable state: " + iA).toString());
                    }
                    this.f59364e = cArr2[1];
                    this.f59363d = true;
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
            charsetDecoder = this.f59361b;
            ByteBuffer byteBuffer = this.f59362c;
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
                    int iRemaining = this.f59360a.read(byteBuffer.array(), byteBuffer.arrayOffset() + iPosition, iPosition <= iLimit ? iLimit - iPosition : 0);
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
