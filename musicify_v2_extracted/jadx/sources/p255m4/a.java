package p255m4;

import Fi.i;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p082de.AbstractC4927f;
import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends AbstractC4927f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f65084d = Pattern.compile("(.+?)='(.*?)';", 32);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharsetDecoder f65085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CharsetDecoder f65086c;

    public a() {
        super(19);
        this.f65085b = StandardCharsets.UTF_8.newDecoder();
        this.f65086c = StandardCharsets.ISO_8859_1.newDecoder();
    }

    @Override // p082de.AbstractC4927f
    public final z K0(p176i4.a aVar, ByteBuffer byteBuffer) {
        String string;
        CharsetDecoder charsetDecoder = this.f65086c;
        CharsetDecoder charsetDecoder2 = this.f65085b;
        String str = null;
        try {
            string = charsetDecoder2.decode(byteBuffer).toString();
            charsetDecoder2.reset();
            byteBuffer.rewind();
        } catch (CharacterCodingException unused) {
            charsetDecoder2.reset();
            byteBuffer.rewind();
            try {
                String string2 = charsetDecoder.decode(byteBuffer).toString();
                charsetDecoder.reset();
                byteBuffer.rewind();
                string = string2;
            } catch (CharacterCodingException unused2) {
                charsetDecoder.reset();
                byteBuffer.rewind();
                string = null;
            } catch (Throwable th2) {
                charsetDecoder.reset();
                byteBuffer.rewind();
                throw th2;
            }
        } catch (Throwable th3) {
            charsetDecoder2.reset();
            byteBuffer.rewind();
            throw th3;
        }
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        if (string == null) {
            return new z(new c(bArr, null, null));
        }
        Matcher matcher = f65084d.matcher(string);
        String str2 = null;
        for (int iEnd = 0; matcher.find(iEnd); iEnd = matcher.end()) {
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            if (strGroup != null) {
                String strL = i.l(strGroup);
                strL.getClass();
                if (strL.equals("streamurl")) {
                    str2 = strGroup2;
                } else if (strL.equals("streamtitle")) {
                    str = strGroup2;
                }
            }
        }
        return new z(new c(bArr, str, str2));
    }
}
