package p492Xf;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import p003A3.C0051f;
import p127Fi.C1443i;
import p163Hd.C1938a;
import p413Tf.AbstractC6461c;
import p413Tf.C6459a;
import p413Tf.C6462d;
import p413Tf.C6464f;
import p413Tf.C6471m;
import p434Uf.AbstractC6765E;
import p434Uf.AbstractC6767G;
import p434Uf.C6766F;
import p434Uf.C6783X;
import p434Uf.C6784Y;
import p434Uf.C6793d0;
import p434Uf.C6822s;
import p434Uf.C6832x;

/* JADX INFO: renamed from: Xf.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7837a {

    /* JADX INFO: renamed from: f */
    public static final C6766F<String, String> f26727f;

    /* JADX INFO: renamed from: g */
    public static final AbstractC6461c.a f26728g;

    /* JADX INFO: renamed from: h */
    public static final HashMap f26729h;

    /* JADX INFO: renamed from: i */
    public static final C7837a f26730i;

    /* JADX INFO: renamed from: j */
    public static final C6464f.a f26731j;

    /* JADX INFO: renamed from: a */
    public final String f26732a;

    /* JADX INFO: renamed from: b */
    public final String f26733b;

    /* JADX INFO: renamed from: c */
    public final C6766F<String, String> f26734c;

    /* JADX INFO: renamed from: d */
    public String f26735d;

    /* JADX INFO: renamed from: e */
    public int f26736e;

    static {
        C6766F<String, String> c6766f;
        String strM2492l = C1443i.m2492l(C6462d.f21752a.name());
        C6822s c6822sM9205a = C6822s.m9205a();
        C1443i.m2483c("charset", strM2492l);
        Collection arrayList = (Collection) c6822sM9205a.get("charset");
        if (arrayList == null) {
            arrayList = new ArrayList();
            c6822sM9205a.put("charset", arrayList);
        }
        arrayList.add(strM2492l);
        Collection collectionEntrySet = c6822sM9205a.entrySet();
        if (((AbstractCollection) collectionEntrySet).isEmpty()) {
            c6766f = C6832x.f23193g;
        } else {
            C6822s.a<Map.Entry> aVar = (C6822s.a) collectionEntrySet;
            AbstractC6767G.a aVar2 = new AbstractC6767G.a(C6822s.this.size());
            int size = 0;
            for (Map.Entry entry : aVar) {
                Object key = entry.getKey();
                AbstractC6765E abstractC6765EM9125y = AbstractC6765E.m9125y((Collection) entry.getValue());
                if (!abstractC6765EM9125y.isEmpty()) {
                    aVar2.mo9098d(key, abstractC6765EM9125y);
                    size = abstractC6765EM9125y.size() + size;
                }
            }
            c6766f = new C6766F<>(aVar2.m9136a(true), size);
        }
        f26727f = c6766f;
        AbstractC6461c.d dVar = AbstractC6461c.d.f21743b;
        AbstractC6461c.i iVar = AbstractC6461c.i.f21748b;
        iVar.getClass();
        AbstractC6461c.l lVar = new AbstractC6461c.l(iVar);
        dVar.getClass();
        f26728g = new AbstractC6461c.a(new AbstractC6461c.a(new AbstractC6461c.a(dVar, lVar), new AbstractC6461c.h(' ')), AbstractC6461c.m8693b("()<>@,;:\\\"/[]?=").mo8695d());
        new AbstractC6461c.a(dVar, AbstractC6461c.m8693b("\"\\\r").mo8695d());
        AbstractC6461c.m8693b(" \t\r\n");
        f26729h = new HashMap();
        m10278a("*", "*");
        m10278a(MimeTypes.BASE_TYPE_TEXT, "*");
        m10278a(TtmlNode.TAG_IMAGE, "*");
        m10278a(MimeTypes.BASE_TYPE_AUDIO, "*");
        m10278a(MimeTypes.BASE_TYPE_VIDEO, "*");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "*");
        m10278a("font", "*");
        m10279b(MimeTypes.BASE_TYPE_TEXT, "cache-manifest");
        m10279b(MimeTypes.BASE_TYPE_TEXT, "css");
        m10279b(MimeTypes.BASE_TYPE_TEXT, "csv");
        m10279b(MimeTypes.BASE_TYPE_TEXT, "html");
        m10279b(MimeTypes.BASE_TYPE_TEXT, "calendar");
        m10279b(MimeTypes.BASE_TYPE_TEXT, "plain");
        m10279b(MimeTypes.BASE_TYPE_TEXT, "javascript");
        m10279b(MimeTypes.BASE_TYPE_TEXT, "tab-separated-values");
        m10279b(MimeTypes.BASE_TYPE_TEXT, "vcard");
        m10279b(MimeTypes.BASE_TYPE_TEXT, "vnd.wap.wml");
        m10279b(MimeTypes.BASE_TYPE_TEXT, "xml");
        m10279b(MimeTypes.BASE_TYPE_TEXT, "vtt");
        m10278a(TtmlNode.TAG_IMAGE, "bmp");
        m10278a(TtmlNode.TAG_IMAGE, "x-canon-crw");
        m10278a(TtmlNode.TAG_IMAGE, "gif");
        m10278a(TtmlNode.TAG_IMAGE, "vnd.microsoft.icon");
        m10278a(TtmlNode.TAG_IMAGE, "jpeg");
        m10278a(TtmlNode.TAG_IMAGE, "png");
        m10278a(TtmlNode.TAG_IMAGE, "vnd.adobe.photoshop");
        m10279b(TtmlNode.TAG_IMAGE, "svg+xml");
        m10278a(TtmlNode.TAG_IMAGE, "tiff");
        m10278a(TtmlNode.TAG_IMAGE, "webp");
        m10278a(TtmlNode.TAG_IMAGE, "heif");
        m10278a(TtmlNode.TAG_IMAGE, "jp2");
        m10278a(MimeTypes.BASE_TYPE_AUDIO, "mp4");
        m10278a(MimeTypes.BASE_TYPE_AUDIO, "mpeg");
        m10278a(MimeTypes.BASE_TYPE_AUDIO, "ogg");
        m10278a(MimeTypes.BASE_TYPE_AUDIO, "webm");
        m10278a(MimeTypes.BASE_TYPE_AUDIO, "l16");
        m10278a(MimeTypes.BASE_TYPE_AUDIO, "l24");
        m10278a(MimeTypes.BASE_TYPE_AUDIO, "basic");
        m10278a(MimeTypes.BASE_TYPE_AUDIO, "aac");
        m10278a(MimeTypes.BASE_TYPE_AUDIO, "vorbis");
        m10278a(MimeTypes.BASE_TYPE_AUDIO, "x-ms-wma");
        m10278a(MimeTypes.BASE_TYPE_AUDIO, "x-ms-wax");
        m10278a(MimeTypes.BASE_TYPE_AUDIO, "vnd.rn-realaudio");
        m10278a(MimeTypes.BASE_TYPE_AUDIO, "vnd.wave");
        m10278a(MimeTypes.BASE_TYPE_VIDEO, "mp4");
        m10278a(MimeTypes.BASE_TYPE_VIDEO, "mpeg");
        m10278a(MimeTypes.BASE_TYPE_VIDEO, "ogg");
        m10278a(MimeTypes.BASE_TYPE_VIDEO, "quicktime");
        m10278a(MimeTypes.BASE_TYPE_VIDEO, "webm");
        m10278a(MimeTypes.BASE_TYPE_VIDEO, "x-ms-wmv");
        m10278a(MimeTypes.BASE_TYPE_VIDEO, "x-flv");
        m10278a(MimeTypes.BASE_TYPE_VIDEO, "3gpp");
        m10278a(MimeTypes.BASE_TYPE_VIDEO, "3gpp2");
        m10279b(MimeTypes.BASE_TYPE_APPLICATION, "xml");
        m10279b(MimeTypes.BASE_TYPE_APPLICATION, "atom+xml");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "x-bzip2");
        m10279b(MimeTypes.BASE_TYPE_APPLICATION, "dart");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.apple.pkpass");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.ms-fontobject");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "epub+zip");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "x-www-form-urlencoded");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "pkcs12");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "binary");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "geo+json");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "x-gzip");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "hal+json");
        m10279b(MimeTypes.BASE_TYPE_APPLICATION, "javascript");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "jose");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "jose+json");
        f26730i = m10279b(MimeTypes.BASE_TYPE_APPLICATION, "json");
        m10279b(MimeTypes.BASE_TYPE_APPLICATION, "manifest+json");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.google-earth.kml+xml");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.google-earth.kmz");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "mbox");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "x-apple-aspen-config");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.ms-excel");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.ms-outlook");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.ms-powerpoint");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "msword");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "dash+xml");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "wasm");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "x-nacl");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "x-pnacl");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "octet-stream");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "ogg");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.openxmlformats-officedocument.wordprocessingml.document");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.openxmlformats-officedocument.presentationml.presentation");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.oasis.opendocument.graphics");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.oasis.opendocument.presentation");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.oasis.opendocument.spreadsheet");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.oasis.opendocument.text");
        m10279b(MimeTypes.BASE_TYPE_APPLICATION, "opensearchdescription+xml");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "pdf");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "postscript");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "protobuf");
        m10279b(MimeTypes.BASE_TYPE_APPLICATION, "rdf+xml");
        m10279b(MimeTypes.BASE_TYPE_APPLICATION, "rtf");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "font-sfnt");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "x-shockwave-flash");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.sketchup.skp");
        m10279b(MimeTypes.BASE_TYPE_APPLICATION, "soap+xml");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "x-tar");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "font-woff");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "font-woff2");
        m10279b(MimeTypes.BASE_TYPE_APPLICATION, "xhtml+xml");
        m10279b(MimeTypes.BASE_TYPE_APPLICATION, "xrd+xml");
        m10278a(MimeTypes.BASE_TYPE_APPLICATION, "zip");
        m10278a("font", "collection");
        m10278a("font", "otf");
        m10278a("font", "sfnt");
        m10278a("font", "ttf");
        m10278a("font", "woff");
        m10278a("font", "woff2");
        f26731j = new C6464f.a(new C6464f("; "));
    }

    public C7837a(String str, String str2, C6766F<String, String> c6766f) {
        this.f26732a = str;
        this.f26733b = str2;
        this.f26734c = c6766f;
    }

    /* JADX INFO: renamed from: a */
    public static void m10278a(String str, String str2) {
        C7837a c7837a = new C7837a(str, str2, C6832x.f23193g);
        f26729h.put(c7837a, c7837a);
        C6459a<Object> c6459a = C6459a.f21735a;
    }

    /* JADX INFO: renamed from: b */
    public static C7837a m10279b(String str, String str2) {
        C7837a c7837a = new C7837a(str, str2, f26727f);
        f26729h.put(c7837a, c7837a);
        Charset charset = C6462d.f21752a;
        charset.getClass();
        new C6471m(charset);
        return c7837a;
    }

    /* JADX INFO: renamed from: c */
    public final C6784Y.e m10280c() {
        return new C6784Y.e(this.f26734c.f22982e, new C6783X(new C1938a(3)));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C7837a)) {
            return false;
        }
        C7837a c7837a = (C7837a) obj;
        return this.f26732a.equals(c7837a.f26732a) && this.f26733b.equals(c7837a.f26733b) && m10280c().equals(c7837a.m10280c());
    }

    public final int hashCode() {
        int i10 = this.f26736e;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = Arrays.hashCode(new Object[]{this.f26732a, this.f26733b, m10280c()});
        this.f26736e = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        String str = this.f26735d;
        if (str != null) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f26732a);
        sb2.append('/');
        sb2.append(this.f26733b);
        C6766F<String, String> c6766f = this.f26734c;
        if (c6766f.f22983f != 0) {
            sb2.append("; ");
            Iterable iterableMo9138a = new C6793d0(c6766f, new C6783X(new C0051f(4))).mo9138a();
            C6464f.a aVar = f26731j;
            aVar.getClass();
            try {
                aVar.m8698a(sb2, iterableMo9138a.iterator());
            } catch (IOException e10) {
                throw new AssertionError(e10);
            }
        }
        String string = sb2.toString();
        this.f26735d = string;
        return string;
    }
}
