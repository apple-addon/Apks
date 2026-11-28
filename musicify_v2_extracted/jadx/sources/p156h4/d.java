package p156h4;

import C3.o0;
import Uf.E;
import Uf.l0;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p509z3.B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f59052a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f59053b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f59054c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    public static c a(String str) throws XmlPullParserException, IOException {
        long j10;
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!o0.c(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw B.a(null, "Couldn't find xmp metadata");
        }
        E.b bVar = E.f22670b;
        l0 l0VarB = l0.f22820e;
        long j11 = -9223372036854775807L;
        loop0: do {
            xmlPullParserNewPullParser.next();
            if (o0.c(xmlPullParserNewPullParser, "rdf:Description")) {
                String[] strArr = f59052a;
                int i10 = 0;
                for (int i11 = 0; i11 < 4; i11++) {
                    String strA = o0.a(xmlPullParserNewPullParser, strArr[i11]);
                    if (strA != null) {
                        if (Integer.parseInt(strA) != 1) {
                            break loop0;
                        }
                        String[] strArr2 = f59053b;
                        int i12 = 0;
                        while (true) {
                            if (i12 < 4) {
                                String strA2 = o0.a(xmlPullParserNewPullParser, strArr2[i12]);
                                if (strA2 != null) {
                                    j10 = Long.parseLong(strA2);
                                    if (j10 != -1) {
                                        break;
                                    }
                                    break;
                                }
                                i12++;
                            }
                            j10 = -9223372036854775807L;
                            break;
                        }
                        String[] strArr3 = f59054c;
                        while (true) {
                            if (i10 >= 2) {
                                E.b bVar2 = E.f22670b;
                                l0VarB = l0.f22820e;
                                break;
                            }
                            String strA3 = o0.a(xmlPullParserNewPullParser, strArr3[i10]);
                            if (strA3 != null) {
                                l0VarB = E.F(new c.a("image/jpeg", 0L, 0L), new c.a(MimeTypes.VIDEO_MP4, Long.parseLong(strA3), 0L));
                                break;
                            }
                            i10++;
                        }
                        j11 = j10;
                    }
                }
                return null;
            }
            if (o0.c(xmlPullParserNewPullParser, "Container:Directory")) {
                l0VarB = b(xmlPullParserNewPullParser, "Container", "Item");
            } else if (o0.c(xmlPullParserNewPullParser, "GContainer:Directory")) {
                l0VarB = b(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
        } while (!o0.b(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (l0VarB.isEmpty()) {
            break loop0;
        }
        return new c(j11, l0VarB);
        return null;
    }

    public static l0 b(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        E.b bVar = E.f22670b;
        E.a aVar = new E.a();
        String strConcat = str.concat(":Item");
        String strConcat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (o0.c(xmlPullParser, strConcat)) {
                String strConcat3 = str2.concat(":Mime");
                String strConcat4 = str2.concat(":Semantic");
                String strConcat5 = str2.concat(":Length");
                String strConcat6 = str2.concat(":Padding");
                String strA = o0.a(xmlPullParser, strConcat3);
                String strA2 = o0.a(xmlPullParser, strConcat4);
                String strA3 = o0.a(xmlPullParser, strConcat5);
                String strA4 = o0.a(xmlPullParser, strConcat6);
                if (strA == null || strA2 == null) {
                    return l0.f22820e;
                }
                aVar.c(new c.a(strA, strA3 != null ? Long.parseLong(strA3) : 0L, strA4 != null ? Long.parseLong(strA4) : 0L));
            }
        } while (!o0.b(xmlPullParser, strConcat2));
        return aVar.g();
    }
}
