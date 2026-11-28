package Xf;

import Fi.i;
import Tf.c;
import Tf.d;
import Tf.f;
import Tf.m;
import Uf.C2492s;
import Uf.C2497x;
import Uf.E;
import Uf.F;
import Uf.G;
import Uf.X;
import Uf.Y;
import Uf.d0;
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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final F<String, String> f26374f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c.a f26375g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final HashMap f26376h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f26377i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final f.a f26378j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F<String, String> f26381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f26382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f26383e;

    static {
        F<String, String> f10;
        String strL = i.l(d.f21486a.name());
        C2492s c2492sA = C2492s.a();
        i.c("charset", strL);
        Collection arrayList = (Collection) c2492sA.get("charset");
        if (arrayList == null) {
            arrayList = new ArrayList();
            c2492sA.put("charset", arrayList);
        }
        arrayList.add(strL);
        Collection collectionEntrySet = c2492sA.entrySet();
        if (((AbstractCollection) collectionEntrySet).isEmpty()) {
            f10 = C2497x.f22901g;
        } else {
            C2492s.a<Map.Entry> aVar = (C2492s.a) collectionEntrySet;
            G.a aVar2 = new G.a(C2492s.this.size());
            int size = 0;
            for (Map.Entry entry : aVar) {
                Object key = entry.getKey();
                E eY = E.y((Collection) entry.getValue());
                if (!eY.isEmpty()) {
                    aVar2.d(key, eY);
                    size = eY.size() + size;
                }
            }
            f10 = new F<>(aVar2.a(true), size);
        }
        f26374f = f10;
        c.d dVar = c.d.f21477b;
        c.i iVar = c.i.f21482b;
        iVar.getClass();
        c.l lVar = new c.l(iVar);
        dVar.getClass();
        f26375g = new c.a(new c.a(new c.a(dVar, lVar), new c.h(' ')), c.b("()<>@,;:\\\"/[]?=").d());
        new c.a(dVar, c.b("\"\\\r").d());
        c.b(" \t\r\n");
        f26376h = new HashMap();
        a("*", "*");
        a(MimeTypes.BASE_TYPE_TEXT, "*");
        a(TtmlNode.TAG_IMAGE, "*");
        a(MimeTypes.BASE_TYPE_AUDIO, "*");
        a(MimeTypes.BASE_TYPE_VIDEO, "*");
        a(MimeTypes.BASE_TYPE_APPLICATION, "*");
        a("font", "*");
        b(MimeTypes.BASE_TYPE_TEXT, "cache-manifest");
        b(MimeTypes.BASE_TYPE_TEXT, "css");
        b(MimeTypes.BASE_TYPE_TEXT, "csv");
        b(MimeTypes.BASE_TYPE_TEXT, "html");
        b(MimeTypes.BASE_TYPE_TEXT, "calendar");
        b(MimeTypes.BASE_TYPE_TEXT, "plain");
        b(MimeTypes.BASE_TYPE_TEXT, "javascript");
        b(MimeTypes.BASE_TYPE_TEXT, "tab-separated-values");
        b(MimeTypes.BASE_TYPE_TEXT, "vcard");
        b(MimeTypes.BASE_TYPE_TEXT, "vnd.wap.wml");
        b(MimeTypes.BASE_TYPE_TEXT, "xml");
        b(MimeTypes.BASE_TYPE_TEXT, "vtt");
        a(TtmlNode.TAG_IMAGE, "bmp");
        a(TtmlNode.TAG_IMAGE, "x-canon-crw");
        a(TtmlNode.TAG_IMAGE, "gif");
        a(TtmlNode.TAG_IMAGE, "vnd.microsoft.icon");
        a(TtmlNode.TAG_IMAGE, "jpeg");
        a(TtmlNode.TAG_IMAGE, "png");
        a(TtmlNode.TAG_IMAGE, "vnd.adobe.photoshop");
        b(TtmlNode.TAG_IMAGE, "svg+xml");
        a(TtmlNode.TAG_IMAGE, "tiff");
        a(TtmlNode.TAG_IMAGE, "webp");
        a(TtmlNode.TAG_IMAGE, "heif");
        a(TtmlNode.TAG_IMAGE, "jp2");
        a(MimeTypes.BASE_TYPE_AUDIO, "mp4");
        a(MimeTypes.BASE_TYPE_AUDIO, "mpeg");
        a(MimeTypes.BASE_TYPE_AUDIO, "ogg");
        a(MimeTypes.BASE_TYPE_AUDIO, "webm");
        a(MimeTypes.BASE_TYPE_AUDIO, "l16");
        a(MimeTypes.BASE_TYPE_AUDIO, "l24");
        a(MimeTypes.BASE_TYPE_AUDIO, "basic");
        a(MimeTypes.BASE_TYPE_AUDIO, "aac");
        a(MimeTypes.BASE_TYPE_AUDIO, "vorbis");
        a(MimeTypes.BASE_TYPE_AUDIO, "x-ms-wma");
        a(MimeTypes.BASE_TYPE_AUDIO, "x-ms-wax");
        a(MimeTypes.BASE_TYPE_AUDIO, "vnd.rn-realaudio");
        a(MimeTypes.BASE_TYPE_AUDIO, "vnd.wave");
        a(MimeTypes.BASE_TYPE_VIDEO, "mp4");
        a(MimeTypes.BASE_TYPE_VIDEO, "mpeg");
        a(MimeTypes.BASE_TYPE_VIDEO, "ogg");
        a(MimeTypes.BASE_TYPE_VIDEO, "quicktime");
        a(MimeTypes.BASE_TYPE_VIDEO, "webm");
        a(MimeTypes.BASE_TYPE_VIDEO, "x-ms-wmv");
        a(MimeTypes.BASE_TYPE_VIDEO, "x-flv");
        a(MimeTypes.BASE_TYPE_VIDEO, "3gpp");
        a(MimeTypes.BASE_TYPE_VIDEO, "3gpp2");
        b(MimeTypes.BASE_TYPE_APPLICATION, "xml");
        b(MimeTypes.BASE_TYPE_APPLICATION, "atom+xml");
        a(MimeTypes.BASE_TYPE_APPLICATION, "x-bzip2");
        b(MimeTypes.BASE_TYPE_APPLICATION, "dart");
        a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.apple.pkpass");
        a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.ms-fontobject");
        a(MimeTypes.BASE_TYPE_APPLICATION, "epub+zip");
        a(MimeTypes.BASE_TYPE_APPLICATION, "x-www-form-urlencoded");
        a(MimeTypes.BASE_TYPE_APPLICATION, "pkcs12");
        a(MimeTypes.BASE_TYPE_APPLICATION, "binary");
        a(MimeTypes.BASE_TYPE_APPLICATION, "geo+json");
        a(MimeTypes.BASE_TYPE_APPLICATION, "x-gzip");
        a(MimeTypes.BASE_TYPE_APPLICATION, "hal+json");
        b(MimeTypes.BASE_TYPE_APPLICATION, "javascript");
        a(MimeTypes.BASE_TYPE_APPLICATION, "jose");
        a(MimeTypes.BASE_TYPE_APPLICATION, "jose+json");
        f26377i = b(MimeTypes.BASE_TYPE_APPLICATION, "json");
        b(MimeTypes.BASE_TYPE_APPLICATION, "manifest+json");
        a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.google-earth.kml+xml");
        a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.google-earth.kmz");
        a(MimeTypes.BASE_TYPE_APPLICATION, "mbox");
        a(MimeTypes.BASE_TYPE_APPLICATION, "x-apple-aspen-config");
        a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.ms-excel");
        a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.ms-outlook");
        a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.ms-powerpoint");
        a(MimeTypes.BASE_TYPE_APPLICATION, "msword");
        a(MimeTypes.BASE_TYPE_APPLICATION, "dash+xml");
        a(MimeTypes.BASE_TYPE_APPLICATION, "wasm");
        a(MimeTypes.BASE_TYPE_APPLICATION, "x-nacl");
        a(MimeTypes.BASE_TYPE_APPLICATION, "x-pnacl");
        a(MimeTypes.BASE_TYPE_APPLICATION, "octet-stream");
        a(MimeTypes.BASE_TYPE_APPLICATION, "ogg");
        a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.openxmlformats-officedocument.wordprocessingml.document");
        a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.openxmlformats-officedocument.presentationml.presentation");
        a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.oasis.opendocument.graphics");
        a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.oasis.opendocument.presentation");
        a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.oasis.opendocument.spreadsheet");
        a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.oasis.opendocument.text");
        b(MimeTypes.BASE_TYPE_APPLICATION, "opensearchdescription+xml");
        a(MimeTypes.BASE_TYPE_APPLICATION, "pdf");
        a(MimeTypes.BASE_TYPE_APPLICATION, "postscript");
        a(MimeTypes.BASE_TYPE_APPLICATION, "protobuf");
        b(MimeTypes.BASE_TYPE_APPLICATION, "rdf+xml");
        b(MimeTypes.BASE_TYPE_APPLICATION, "rtf");
        a(MimeTypes.BASE_TYPE_APPLICATION, "font-sfnt");
        a(MimeTypes.BASE_TYPE_APPLICATION, "x-shockwave-flash");
        a(MimeTypes.BASE_TYPE_APPLICATION, "vnd.sketchup.skp");
        b(MimeTypes.BASE_TYPE_APPLICATION, "soap+xml");
        a(MimeTypes.BASE_TYPE_APPLICATION, "x-tar");
        a(MimeTypes.BASE_TYPE_APPLICATION, "font-woff");
        a(MimeTypes.BASE_TYPE_APPLICATION, "font-woff2");
        b(MimeTypes.BASE_TYPE_APPLICATION, "xhtml+xml");
        b(MimeTypes.BASE_TYPE_APPLICATION, "xrd+xml");
        a(MimeTypes.BASE_TYPE_APPLICATION, "zip");
        a("font", "collection");
        a("font", "otf");
        a("font", "sfnt");
        a("font", "ttf");
        a("font", "woff");
        a("font", "woff2");
        f26378j = new f.a(new f("; "));
    }

    public a(String str, String str2, F<String, String> f10) {
        this.f26379a = str;
        this.f26380b = str2;
        this.f26381c = f10;
    }

    public static void a(String str, String str2) {
        a aVar = new a(str, str2, C2497x.f22901g);
        f26376h.put(aVar, aVar);
        Tf.a<Object> aVar2 = Tf.a.f21469a;
    }

    public static a b(String str, String str2) {
        a aVar = new a(str, str2, f26374f);
        f26376h.put(aVar, aVar);
        Charset charset = d.f21486a;
        charset.getClass();
        new m(charset);
        return aVar;
    }

    public final Y.e c() {
        return new Y.e(this.f26381c.f22690e, new X(new Hd.a(3)));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f26379a.equals(aVar.f26379a) && this.f26380b.equals(aVar.f26380b) && c().equals(aVar.c());
    }

    public final int hashCode() {
        int i10 = this.f26383e;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = Arrays.hashCode(new Object[]{this.f26379a, this.f26380b, c()});
        this.f26383e = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        String str = this.f26382d;
        if (str != null) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f26379a);
        sb2.append('/');
        sb2.append(this.f26380b);
        F<String, String> f10 = this.f26381c;
        if (f10.f22691f != 0) {
            sb2.append("; ");
            Iterable iterableA = new d0(f10, new X(new A3.f(4))).a();
            f.a aVar = f26378j;
            aVar.getClass();
            try {
                aVar.a(sb2, iterableA.iterator());
            } catch (IOException e10) {
                throw new AssertionError(e10);
            }
        }
        String string = sb2.toString();
        this.f26382d = string;
        return string;
    }
}
