package p760m4;

import de.AbstractC18125f;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p127Fi.C1443i;
import p686i4.C19090a;
import p987z3.C25747z;

/* JADX INFO: renamed from: m4.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20573a extends AbstractC18125f {

    /* JADX INFO: renamed from: d */
    public static final Pattern f66735d = Pattern.compile("(.+?)='(.*?)';", 32);

    /* JADX INFO: renamed from: b */
    public final CharsetDecoder f66736b;

    /* JADX INFO: renamed from: c */
    public final CharsetDecoder f66737c;

    public C20573a() {
        super(19);
        this.f66736b = StandardCharsets.UTF_8.newDecoder();
        this.f66737c = StandardCharsets.ISO_8859_1.newDecoder();
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: K0 */
    public final C25747z mo24105K0(C19090a c19090a, ByteBuffer byteBuffer) {
        String string;
        CharsetDecoder charsetDecoder = this.f66737c;
        CharsetDecoder charsetDecoder2 = this.f66736b;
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
            return new C25747z(new C20575c(bArr, null, null));
        }
        Matcher matcher = f66735d.matcher(string);
        String str2 = null;
        for (int iEnd = 0; matcher.find(iEnd); iEnd = matcher.end()) {
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            if (strGroup != null) {
                String strM2492l = C1443i.m2492l(strGroup);
                strM2492l.getClass();
                if (strM2492l.equals("streamurl")) {
                    str2 = strGroup2;
                } else if (strM2492l.equals("streamtitle")) {
                    str = strGroup2;
                }
            }
        }
        return new C25747z(new C20575c(bArr, str, str2));
    }
}
