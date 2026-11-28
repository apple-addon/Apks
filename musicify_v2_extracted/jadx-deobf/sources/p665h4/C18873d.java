package p665h4;

import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p047C3.C0541o0;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p987z3.C25701B;

/* JADX INFO: renamed from: h4.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18873d {

    /* JADX INFO: renamed from: a */
    public static final String[] f60612a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* JADX INFO: renamed from: b */
    public static final String[] f60613b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* JADX INFO: renamed from: c */
    public static final String[] f60614c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* JADX INFO: renamed from: a */
    public static C18872c m25105a(String str) throws XmlPullParserException, IOException {
        long j10;
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!C0541o0.m1044c(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw C25701B.m32071a(null, "Couldn't find xmp metadata");
        }
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        C6809l0 c6809l0M25106b = C6809l0.f23112e;
        long j11 = -9223372036854775807L;
        loop0: do {
            xmlPullParserNewPullParser.next();
            if (C0541o0.m1044c(xmlPullParserNewPullParser, "rdf:Description")) {
                String[] strArr = f60612a;
                int i10 = 0;
                for (int i11 = 0; i11 < 4; i11++) {
                    String strM1042a = C0541o0.m1042a(xmlPullParserNewPullParser, strArr[i11]);
                    if (strM1042a != null) {
                        if (Integer.parseInt(strM1042a) != 1) {
                            break loop0;
                        }
                        String[] strArr2 = f60613b;
                        int i12 = 0;
                        while (true) {
                            if (i12 < 4) {
                                String strM1042a2 = C0541o0.m1042a(xmlPullParserNewPullParser, strArr2[i12]);
                                if (strM1042a2 != null) {
                                    j10 = Long.parseLong(strM1042a2);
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
                        String[] strArr3 = f60614c;
                        while (true) {
                            if (i10 >= 2) {
                                AbstractC6765E.b bVar2 = AbstractC6765E.f22962b;
                                c6809l0M25106b = C6809l0.f23112e;
                                break;
                            }
                            String strM1042a3 = C0541o0.m1042a(xmlPullParserNewPullParser, strArr3[i10]);
                            if (strM1042a3 != null) {
                                c6809l0M25106b = AbstractC6765E.m9120F(new C18872c.a("image/jpeg", 0L, 0L), new C18872c.a(MimeTypes.VIDEO_MP4, Long.parseLong(strM1042a3), 0L));
                                break;
                            }
                            i10++;
                        }
                        j11 = j10;
                    }
                }
                return null;
            }
            if (C0541o0.m1044c(xmlPullParserNewPullParser, "Container:Directory")) {
                c6809l0M25106b = m25106b(xmlPullParserNewPullParser, "Container", "Item");
            } else if (C0541o0.m1044c(xmlPullParserNewPullParser, "GContainer:Directory")) {
                c6809l0M25106b = m25106b(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
        } while (!C0541o0.m1043b(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (c6809l0M25106b.isEmpty()) {
            break loop0;
        }
        return new C18872c(j11, c6809l0M25106b);
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static C6809l0 m25106b(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        AbstractC6765E.a aVar = new AbstractC6765E.a();
        String strConcat = str.concat(":Item");
        String strConcat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (C0541o0.m1044c(xmlPullParser, strConcat)) {
                String strConcat3 = str2.concat(":Mime");
                String strConcat4 = str2.concat(":Semantic");
                String strConcat5 = str2.concat(":Length");
                String strConcat6 = str2.concat(":Padding");
                String strM1042a = C0541o0.m1042a(xmlPullParser, strConcat3);
                String strM1042a2 = C0541o0.m1042a(xmlPullParser, strConcat4);
                String strM1042a3 = C0541o0.m1042a(xmlPullParser, strConcat5);
                String strM1042a4 = C0541o0.m1042a(xmlPullParser, strConcat6);
                if (strM1042a == null || strM1042a2 == null) {
                    return C6809l0.f23112e;
                }
                aVar.m9111c(new C18872c.a(strM1042a, strM1042a3 != null ? Long.parseLong(strM1042a3) : 0L, strM1042a4 != null ? Long.parseLong(strM1042a4) : 0L));
            }
        } while (!C0541o0.m1043b(xmlPullParser, strConcat2));
        return aVar.m9128g();
    }
}
