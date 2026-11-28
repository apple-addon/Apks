package p256M3;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.apple.android.music.common.viewmodel.FamilyViewModel;
import com.apple.android.music.library3.librarypin.C13019q;
import com.apple.android.music.playback.player.AudioCodec;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.offline.DownloadRequest;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.TreeMap;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p000A.C0002c;
import p035Bd.C0354c;
import p047C3.C0507V;
import p047C3.C0519d0;
import p047C3.C0550x;
import p112F3.C1254l;
import p112F3.C1255m;
import p195J3.C2454F;
import p195J3.C2495e;
import p237L3.C3455n;
import p371Re.C5173M;
import p434Uf.AbstractC6765E;
import p441V3.C7037k;
import p877t4.C23274i;
import p987z3.C25700A;
import p987z3.C25701B;
import p987z3.C25732k;
import p987z3.C25733l;
import p987z3.C25735n;
import p987z3.C25737p;
import p987z3.C25739r;
import p987z3.C25747z;

/* JADX INFO: renamed from: M3.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3606h implements C7037k.a<AbstractC3605g> {

    /* JADX INFO: renamed from: a */
    public final C3604f f12364a;

    /* JADX INFO: renamed from: b */
    public final C3602d f12365b;

    /* JADX INFO: renamed from: c */
    public static final Pattern f12316c = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");

    /* JADX INFO: renamed from: d */
    public static final Pattern f12318d = Pattern.compile("VIDEO=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: e */
    public static final Pattern f12320e = Pattern.compile("AUDIO=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: f */
    public static final Pattern f12322f = Pattern.compile("SUBTITLES=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: g */
    public static final Pattern f12324g = Pattern.compile("CLOSED-CAPTIONS=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: h */
    public static final Pattern f12326h = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");

    /* JADX INFO: renamed from: i */
    public static final Pattern f12328i = Pattern.compile("CHANNELS=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: j */
    public static final Pattern f12330j = Pattern.compile("VIDEO-RANGE=(SDR|PQ|HLG)");

    /* JADX INFO: renamed from: k */
    public static final Pattern f12332k = Pattern.compile("CODECS=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: l */
    public static final Pattern f12334l = Pattern.compile("SUPPLEMENTAL-CODECS=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: m */
    public static final Pattern f12336m = Pattern.compile("RESOLUTION=(\\d+x\\d+)");

    /* JADX INFO: renamed from: n */
    public static final Pattern f12338n = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: o */
    public static final Pattern f12340o = Pattern.compile("PATHWAY-ID=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: p */
    public static final Pattern f12342p = Pattern.compile("STABLE-VARIANT-ID=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: q */
    public static final Pattern f12344q = Pattern.compile("STABLE-RENDITION-ID=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: r */
    public static final Pattern f12346r = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");

    /* JADX INFO: renamed from: s */
    public static final Pattern f12348s = Pattern.compile("DURATION=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: t */
    public static final Pattern f12350t = Pattern.compile("[:,]DURATION=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: u */
    public static final Pattern f12352u = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: v */
    public static final Pattern f12354v = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");

    /* JADX INFO: renamed from: w */
    public static final Pattern f12356w = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");

    /* JADX INFO: renamed from: x */
    public static final Pattern f12358x = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: y */
    public static final Pattern f12360y = m5604b("CAN-SKIP-DATERANGES");

    /* JADX INFO: renamed from: z */
    public static final Pattern f12362z = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");

    /* JADX INFO: renamed from: A */
    public static final Pattern f12280A = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: B */
    public static final Pattern f12282B = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: C */
    public static final Pattern f12284C = m5604b("CAN-BLOCK-RELOAD");

    /* JADX INFO: renamed from: D */
    public static final Pattern f12286D = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");

    /* JADX INFO: renamed from: E */
    public static final Pattern f12288E = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: F */
    public static final Pattern f12290F = Pattern.compile("#EXT-X-BITRATE:([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: G */
    public static final Pattern f12292G = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");

    /* JADX INFO: renamed from: H */
    public static final Pattern f12294H = Pattern.compile("LAST-MSN=(\\d+)\\b");

    /* JADX INFO: renamed from: I */
    public static final Pattern f12296I = Pattern.compile("LAST-PART=(\\d+)\\b");

    /* JADX INFO: renamed from: J */
    public static final Pattern f12297J = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");

    /* JADX INFO: renamed from: K */
    public static final Pattern f12298K = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");

    /* JADX INFO: renamed from: L */
    public static final Pattern f12299L = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");

    /* JADX INFO: renamed from: M */
    public static final Pattern f12300M = Pattern.compile("BYTERANGE-START=(\\d+)\\b");

    /* JADX INFO: renamed from: N */
    public static final Pattern f12301N = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");

    /* JADX INFO: renamed from: O */
    public static final Pattern f12302O = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");

    /* JADX INFO: renamed from: P */
    public static final Pattern f12303P = Pattern.compile("KEYFORMAT=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: Q */
    public static final Pattern f12304Q = Pattern.compile("KEYFORMATVERSIONS=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: R */
    public static final Pattern f12305R = Pattern.compile("URI=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: S */
    public static final Pattern f12306S = Pattern.compile("IV=([^,.*]+)");

    /* JADX INFO: renamed from: T */
    public static final Pattern f12307T = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");

    /* JADX INFO: renamed from: U */
    public static final Pattern f12308U = Pattern.compile("TYPE=(PART|MAP)");

    /* JADX INFO: renamed from: V */
    public static final Pattern f12309V = Pattern.compile("LANGUAGE=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: W */
    public static final Pattern f12310W = Pattern.compile("NAME=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: X */
    public static final Pattern f12311X = Pattern.compile("QUERYPARAM=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: Y */
    public static final Pattern f12312Y = Pattern.compile("GROUP-ID=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: Z */
    public static final Pattern f12313Z = Pattern.compile("CHARACTERISTICS=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: a0 */
    public static final Pattern f12314a0 = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");

    /* JADX INFO: renamed from: b0 */
    public static final Pattern f12315b0 = m5604b("AUTOSELECT");

    /* JADX INFO: renamed from: c0 */
    public static final Pattern f12317c0 = m5604b("DEFAULT");

    /* JADX INFO: renamed from: d0 */
    public static final Pattern f12319d0 = m5604b("FORCED");

    /* JADX INFO: renamed from: e0 */
    public static final Pattern f12321e0 = m5604b("INDEPENDENT");

    /* JADX INFO: renamed from: f0 */
    public static final Pattern f12323f0 = m5604b("GAP");

    /* JADX INFO: renamed from: g0 */
    public static final Pattern f12325g0 = m5604b("PRECISE");

    /* JADX INFO: renamed from: h0 */
    public static final Pattern f12327h0 = Pattern.compile("HDCP-LEVEL=(TYPE-0|TYPE-1|NONE)");

    /* JADX INFO: renamed from: i0 */
    public static final Pattern f12329i0 = Pattern.compile("SCORE=(\\d+)\\b");

    /* JADX INFO: renamed from: j0 */
    public static final Pattern f12331j0 = Pattern.compile("ALLOWED-CPC=\"(.+?)\"");

    /* JADX INFO: renamed from: k0 */
    public static final Pattern f12333k0 = Pattern.compile("VALUE=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: l0 */
    public static final Pattern f12335l0 = Pattern.compile("IMPORT=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: m0 */
    public static final Pattern f12337m0 = Pattern.compile("DATA-ID=\"(.+?)\"");

    /* JADX INFO: renamed from: n0 */
    public static final Pattern f12339n0 = Pattern.compile("[:,]ID=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: o0 */
    public static final Pattern f12341o0 = Pattern.compile("CLASS=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: p0 */
    public static final Pattern f12343p0 = Pattern.compile("START-DATE=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: q0 */
    public static final Pattern f12345q0 = Pattern.compile("CUE=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: r0 */
    public static final Pattern f12347r0 = Pattern.compile("END-DATE=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: s0 */
    public static final Pattern f12349s0 = Pattern.compile("PLANNED-DURATION=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: t0 */
    public static final Pattern f12351t0 = m5604b("END-ON-NEXT");

    /* JADX INFO: renamed from: u0 */
    public static final Pattern f12353u0 = Pattern.compile("X-ASSET-URI=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: v0 */
    public static final Pattern f12355v0 = Pattern.compile("X-ASSET-LIST=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: w0 */
    public static final Pattern f12357w0 = Pattern.compile("X-RESUME-OFFSET=(-?[\\d\\.]+)\\b");

    /* JADX INFO: renamed from: x0 */
    public static final Pattern f12359x0 = Pattern.compile("X-PLAYOUT-LIMIT=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: y0 */
    public static final Pattern f12361y0 = Pattern.compile("X-SNAP=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: z0 */
    public static final Pattern f12363z0 = Pattern.compile("X-RESTRICT=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: A0 */
    public static final Pattern f12281A0 = Pattern.compile("X-CONTENT-MAY-VARY=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: B0 */
    public static final Pattern f12283B0 = Pattern.compile("X-TIMELINE-OCCUPIES=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: C0 */
    public static final Pattern f12285C0 = Pattern.compile("X-TIMELINE-STYLE=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: D0 */
    public static final Pattern f12287D0 = Pattern.compile("X-SKIP-CONTROL-OFFSET=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: E0 */
    public static final Pattern f12289E0 = Pattern.compile("X-SKIP-CONTROL-DURATION=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: F0 */
    public static final Pattern f12291F0 = Pattern.compile("X-SKIP-CONTROL-LABEL-ID=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: G0 */
    public static final Pattern f12293G0 = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    /* JADX INFO: renamed from: H0 */
    public static final Pattern f12295H0 = Pattern.compile("\\b(X-[A-Z0-9-]+)=");

    /* JADX INFO: renamed from: M3.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends IOException {
    }

    /* JADX INFO: renamed from: M3.h$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final BufferedReader f12366a;

        /* JADX INFO: renamed from: b */
        public final ArrayDeque f12367b;

        /* JADX INFO: renamed from: c */
        public String f12368c;

        public b(ArrayDeque arrayDeque, BufferedReader bufferedReader) {
            this.f12367b = arrayDeque;
            this.f12366a = bufferedReader;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m5618a() throws IOException {
            String strTrim;
            if (this.f12368c == null) {
                ArrayDeque arrayDeque = this.f12367b;
                if (!arrayDeque.isEmpty()) {
                    String str = (String) arrayDeque.poll();
                    str.getClass();
                    this.f12368c = str;
                    return true;
                }
                do {
                    String line = this.f12366a.readLine();
                    this.f12368c = line;
                    if (line == null) {
                        return false;
                    }
                    strTrim = line.trim();
                    this.f12368c = strTrim;
                } while (strTrim.isEmpty());
            }
            return true;
        }

        /* JADX INFO: renamed from: b */
        public final String m5619b() throws IOException {
            if (!m5618a()) {
                throw new NoSuchElementException();
            }
            String str = this.f12368c;
            this.f12368c = null;
            return str;
        }
    }

    /* JADX INFO: renamed from: M3.h$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends LinkedHashMap<Pattern, Matcher> {
        /* JADX INFO: renamed from: a */
        public static Matcher m5620a(c cVar, String str, Pattern pattern) {
            Matcher matcher = cVar.get(pattern);
            if (matcher != null) {
                matcher.reset(str);
                return matcher;
            }
            Matcher matcher2 = pattern.matcher(str);
            cVar.put(pattern, matcher2);
            return matcher2;
        }

        @Override // java.util.LinkedHashMap
        public final boolean removeEldestEntry(Map.Entry<Pattern, Matcher> entry) {
            return size() > 32;
        }
    }

    public C3606h(C3604f c3604f, C3602d c3602d) {
        this.f12364a = c3604f;
        this.f12365b = c3602d;
    }

    /* JADX INFO: renamed from: b */
    public static Pattern m5604b(String str) {
        return Pattern.compile(str.concat("=(NO|YES)"));
    }

    /* JADX INFO: renamed from: c */
    public static C25737p m5605c(String str, C25737p.b[] bVarArr) {
        C25737p.b[] bVarArr2 = new C25737p.b[bVarArr.length];
        for (int i10 = 0; i10 < bVarArr.length; i10++) {
            C25737p.b bVar = bVarArr[i10];
            byte[] bArr = bVar.f88761g;
            bVarArr2[i10] = new C25737p.b(bVar.f88756b, bVar.f88757c, bVar.f88758d, null, bVar.f88760f, bArr, bVar.f88762h);
        }
        return new C25737p(str, true, bVarArr2);
    }

    /* JADX INFO: renamed from: d */
    public static C25737p.b m5606d(String str, String str2, HashMap map, c cVar) throws C25701B {
        byte[] bArr;
        String strM5613k = m5613k(str, f12304Q, "1", map, cVar);
        String strM5613k2 = m5613k(str, f12306S, null, map, cVar);
        if (strM5613k2 != null) {
            byte[] bArrM16762j = C13019q.m16762j(strM5613k2);
            C0550x.m1057b("iv: " + C0519d0.m987c0(bArrM16762j));
            bArr = bArrM16762j;
        } else {
            bArr = null;
        }
        boolean zEquals = "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2);
        Pattern pattern = f12305R;
        if (zEquals) {
            String strM5614l = m5614l(str, pattern, map, cVar);
            String str3 = "";
            for (String str4 : strM5614l.split(";")) {
                if (str4.startsWith("base64")) {
                    str3 = str4;
                }
            }
            byte[] bArrDecode = Base64.decode(str3.substring(str3.indexOf(44)), 0);
            return new C25737p.b(C25732k.f88697e, null, MimeTypes.VIDEO_MP4, bArrDecode, strM5614l, bArr, C23274i.m29588b(bArrDecode));
        }
        if ("com.widevine".equals(str2)) {
            UUID uuid = C25732k.f88697e;
            int i10 = C0519d0.f1713a;
            return new C25737p.b(uuid, DownloadRequest.TYPE_HLS, str.getBytes(StandardCharsets.UTF_8));
        }
        if ("com.microsoft.playready".equals(str2) && "1".equals(strM5613k)) {
            String strM5614l2 = m5614l(str, pattern, map, cVar);
            byte[] bArrDecode2 = Base64.decode(strM5614l2.substring(strM5614l2.indexOf(44)), 0);
            UUID uuid2 = C25732k.f88698f;
            return new C25737p.b(uuid2, null, MimeTypes.VIDEO_MP4, C23274i.m29587a(uuid2, bArrDecode2), null, null, null);
        }
        if (!"com.apple.streamingkeydelivery".equals(str2)) {
            return null;
        }
        return new C25737p.b(C25732k.f88699g, null, MimeTypes.VIDEO_MP4, null, m5614l(str, pattern, map, cVar), bArr, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:207:0x06ad A[PHI: r9
      0x06ad: PHI (r9v64 z3.p) = (r9v63 z3.p), (r9v63 z3.p), (r9v68 z3.p) binds: [B:201:0x0688, B:203:0x068e, B:205:0x06a4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:250:0x0788 A[PHI: r9
      0x0788: PHI (r9v57 z3.p) = (r9v31 z3.p), (r9v31 z3.p), (r9v61 z3.p) binds: [B:244:0x0764, B:246:0x076a, B:248:0x077f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:282:0x0878 A[PHI: r13 r15 r105 r106
      0x0878: PHI (r13v57 java.lang.String) = (r13v52 java.lang.String), (r13v53 java.lang.String), (r13v58 java.lang.String) binds: [B:292:0x08ab, B:288:0x0899, B:281:0x0870] A[DONT_GENERATE, DONT_INLINE]
      0x0878: PHI (r15v87 java.lang.String) = (r15v82 java.lang.String), (r15v83 java.lang.String), (r15v88 java.lang.String) binds: [B:292:0x08ab, B:288:0x0899, B:281:0x0870] A[DONT_GENERATE, DONT_INLINE]
      0x0878: PHI (r105v9 java.lang.String) = (r105v5 java.lang.String), (r105v6 java.lang.String), (r105v10 java.lang.String) binds: [B:292:0x08ab, B:288:0x0899, B:281:0x0870] A[DONT_GENERATE, DONT_INLINE]
      0x0878: PHI (r106v6 java.lang.String) = (r106v2 java.lang.String), (r106v3 java.lang.String), (r106v7 java.lang.String) binds: [B:292:0x08ab, B:288:0x0899, B:281:0x0870] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:349:0x09d2  */
    /* JADX WARN: Code duplicated, block: B:358:0x09ee  */
    /* JADX WARN: Code duplicated, block: B:372:0x0a49  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public static C3602d m5607e(C3604f c3604f, C3602d c3602d, b bVar, Uri uri, c cVar) throws IOException {
        String str;
        String str2;
        LinkedHashMap linkedHashMap;
        ArrayList arrayList;
        C25737p c25737p;
        long j10;
        String str3;
        double d10;
        long j11;
        C25735n.a aVar;
        String str4;
        String str5;
        String str6;
        byte b10;
        long j12;
        String str7;
        String str8;
        C3602d.a aVar2;
        String str9;
        String str10;
        String str11;
        String str12;
        byte b11;
        long j13;
        C25737p c25737p2;
        C25737p c25737pM5605c;
        C25737p c25737p3;
        C25737p c25737pM5605c2;
        int i10;
        AbstractC6765E abstractC6765E;
        c3604f = c3604f;
        c3602d = c3602d;
        String str13 = "POST";
        String str14 = "ONCE";
        String str15 = "PRE";
        String string = uri.toString();
        boolean z10 = c3604f.f12279c;
        C3602d.e eVar = c3602d != null ? c3602d.f12179y : null;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i11 = 0;
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        C3602d.g gVar = new C3602d.g(C16311C.TIME_UNSET, false, C16311C.TIME_UNSET, C16311C.TIME_UNSET, false);
        TreeMap treeMap = new TreeMap();
        C3602d.e eVar2 = eVar;
        String str16 = "";
        String strM5613k = "";
        ArrayList arrayList6 = arrayList3;
        boolean zM5609g = false;
        int i12 = 0;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = z10;
        long j14 = -9223372036854775807L;
        long j15 = -9223372036854775807L;
        long j16 = -9223372036854775807L;
        C3602d.e eVar3 = eVar2;
        long j17 = -1;
        long j18 = 0;
        long j19 = 0;
        long jM969N = 0;
        long j20 = 0;
        long j21 = 0;
        long j22 = 0;
        long j23 = 0;
        long jLongValue = 0;
        C3602d.c cVar2 = null;
        int i13 = 1;
        C25737p c25737pM5605c3 = null;
        C25737p c25737p4 = null;
        String strM5614l = null;
        String strM5613k2 = null;
        HashMap map3 = map2;
        int i14 = 0;
        boolean z14 = false;
        int i15 = 0;
        boolean z15 = false;
        String str17 = null;
        while (bVar.m5618a()) {
            linkedHashMap3 = linkedHashMap3;
            String strM5619b = bVar.m5619b();
            linkedHashMap2 = linkedHashMap2;
            if (strM5619b.startsWith("#EXT")) {
                arrayList5.add(strM5619b);
            }
            if (strM5619b.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String strM5614l2 = m5614l(strM5619b, f12356w, map, cVar);
                if ("VOD".equals(strM5614l2)) {
                    i14 = 1;
                } else if ("EVENT".equals(strM5614l2)) {
                    i14 = 2;
                }
                linkedHashMap3 = linkedHashMap3;
            } else if (strM5619b.equals("#EXT-X-I-FRAMES-ONLY")) {
                linkedHashMap3 = linkedHashMap3;
                linkedHashMap2 = linkedHashMap2;
                z11 = true;
            } else {
                if (strM5619b.startsWith("#EXT-X-START")) {
                    arrayList5 = arrayList5;
                    double d11 = Double.parseDouble(m5614l(strM5619b, f12297J, Collections.EMPTY_MAP, cVar));
                    zM5609g = m5609g(cVar, strM5619b, f12325g0);
                    str14 = str14;
                    str15 = str15;
                    j15 = (long) (d11 * 1000000.0d);
                } else {
                    String str18 = str14;
                    arrayList5 = arrayList5;
                    String str19 = str15;
                    if (strM5619b.startsWith("#EXT-X-SERVER-CONTROL")) {
                        ArrayList arrayList7 = arrayList4;
                        double dM5610h = m5610h(strM5619b, f12358x, -9.223372036854776E18d, cVar);
                        long j24 = dM5610h == -9.223372036854776E18d ? -9223372036854775807L : (long) (dM5610h * 1000000.0d);
                        boolean zM5609g2 = m5609g(cVar, strM5619b, f12360y);
                        double dM5610h2 = m5610h(strM5619b, f12280A, -9.223372036854776E18d, cVar);
                        long j25 = dM5610h2 == -9.223372036854776E18d ? -9223372036854775807L : (long) (dM5610h2 * 1000000.0d);
                        double dM5610h3 = m5610h(strM5619b, f12282B, -9.223372036854776E18d, cVar);
                        C3602d.g gVar2 = new C3602d.g(j24, zM5609g2, j25, dM5610h3 == -9.223372036854776E18d ? -9223372036854775807L : (long) (dM5610h3 * 1000000.0d), m5609g(cVar, strM5619b, f12284C));
                        arrayList4 = arrayList7;
                        str15 = str19;
                        str14 = str18;
                        linkedHashMap3 = linkedHashMap3;
                        linkedHashMap2 = linkedHashMap2;
                        arrayList5 = arrayList5;
                        gVar = gVar2;
                    } else {
                        str14 = str18;
                        ArrayList arrayList8 = arrayList4;
                        if (strM5619b.startsWith("#EXT-X-PART-INF")) {
                            j14 = (long) (Double.parseDouble(m5614l(strM5619b, f12352u, Collections.EMPTY_MAP, cVar)) * 1000000.0d);
                            str14 = str14;
                            arrayList4 = arrayList8;
                            str15 = str19;
                        } else {
                            boolean zStartsWith = strM5619b.startsWith("#EXT-X-MAP");
                            Pattern pattern = f12299L;
                            Pattern pattern2 = f12305R;
                            if (zStartsWith) {
                                String strM5614l3 = m5614l(strM5619b, pattern2, map, cVar);
                                String strM5613k3 = m5613k(strM5619b, pattern, null, map, cVar);
                                if (strM5613k3 != null) {
                                    int i16 = C0519d0.f1713a;
                                    String[] strArrSplit = strM5613k3.split("@", -1);
                                    j17 = Long.parseLong(strArrSplit[i11]);
                                    if (strArrSplit.length > 1) {
                                        j21 = Long.parseLong(strArrSplit[1]);
                                    }
                                }
                                long j26 = j17;
                                if (j26 == -1) {
                                    j21 = 0;
                                }
                                if (strM5614l != null && strM5613k2 == null) {
                                    throw C25701B.m32072b("The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.");
                                }
                                String str20 = strM5614l;
                                C3602d.e eVar4 = new C3602d.e(strM5614l3, j21, j26, str20, strM5613k2);
                                strM5614l = str20;
                                String str21 = strM5613k2;
                                if (j26 != -1) {
                                    j21 += j26;
                                }
                                arrayList4 = arrayList8;
                                str15 = str19;
                                j17 = -1;
                                eVar3 = eVar4;
                                str14 = str14;
                                linkedHashMap3 = linkedHashMap3;
                                linkedHashMap2 = linkedHashMap2;
                                arrayList5 = arrayList5;
                                strM5613k2 = str21;
                            } else {
                                arrayList4 = arrayList8;
                                strM5613k2 = strM5613k2;
                                str15 = str19;
                                string = string;
                                if (strM5619b.startsWith("#EXT-X-TARGETDURATION")) {
                                    j16 = ((long) Integer.parseInt(m5614l(strM5619b, f12346r, Collections.EMPTY_MAP, cVar))) * 1000000;
                                } else if (strM5619b.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                                    j20 = Long.parseLong(m5614l(strM5619b, f12286D, Collections.EMPTY_MAP, cVar));
                                    j18 = j20;
                                    strM5613k2 = strM5613k2;
                                    string = string;
                                } else if (strM5619b.startsWith("#EXT-X-VERSION")) {
                                    i13 = Integer.parseInt(m5614l(strM5619b, f12354v, Collections.EMPTY_MAP, cVar));
                                } else {
                                    if (strM5619b.startsWith("#EXT-X-DEFINE")) {
                                        String strM5613k4 = m5613k(strM5619b, f12310W, null, map, cVar);
                                        String strM5613k5 = m5613k(strM5619b, f12311X, null, map, cVar);
                                        if (strM5613k4 != null) {
                                            m5616n(strM5613k4, map);
                                            map.put(strM5613k4, m5614l(strM5619b, f12333k0, map, cVar));
                                        } else if (strM5613k5 != null) {
                                            m5616n(strM5613k5, map);
                                            String queryParameter = uri.getQueryParameter(strM5613k5);
                                            if (queryParameter == null) {
                                                throw C25701B.m32072b("QUERYPARAM \"" + strM5613k5 + "\" not found in playlist URI");
                                            }
                                            map.put(strM5613k5, queryParameter);
                                        } else {
                                            String strM5614l4 = m5614l(strM5619b, f12335l0, map, cVar);
                                            m5616n(strM5614l4, map);
                                            String str22 = c3604f.f12256l.get(strM5614l4);
                                            if (str22 != null) {
                                                map.put(strM5614l4, str22);
                                            }
                                        }
                                    } else if (strM5619b.startsWith("#EXTINF")) {
                                        jLongValue = new BigDecimal(m5614l(strM5619b, f12288E, Collections.EMPTY_MAP, cVar)).multiply(new BigDecimal(1000000L)).longValue();
                                        strM5613k = m5613k(strM5619b, f12292G, str16, map, cVar);
                                    } else if (strM5619b.startsWith("#EXT-X-BITRATE")) {
                                        Long.parseLong(m5614l(strM5619b, f12290F, Collections.EMPTY_MAP, cVar));
                                    } else {
                                        if (strM5619b.startsWith("#EXT-X-SKIP")) {
                                            int i17 = Integer.parseInt(m5614l(strM5619b, f12362z, Collections.EMPTY_MAP, cVar));
                                            C1255m.m2211y((c3602d == null || !arrayList2.isEmpty()) ? i11 : 1);
                                            int i18 = C0519d0.f1713a;
                                            int i19 = (int) (j18 - c3602d.f12165k);
                                            int i20 = i17 + i19;
                                            if (i19 >= 0) {
                                                AbstractC6765E abstractC6765E2 = c3602d.f12172r;
                                                if (i20 <= abstractC6765E2.size()) {
                                                    long j27 = j22;
                                                    strM5613k2 = strM5613k2;
                                                    while (i19 < i20) {
                                                        C3602d.e eVar5 = (C3602d.e) abstractC6765E2.get(i19);
                                                        int i21 = i20;
                                                        if (j18 != c3602d.f12165k) {
                                                            int i22 = (c3602d.f12164j - i15) + eVar5.f12234d;
                                                            ArrayList arrayList9 = new ArrayList();
                                                            int i23 = i11;
                                                            long j28 = j27;
                                                            while (true) {
                                                                AbstractC6765E abstractC6765E3 = eVar5.f12230y;
                                                                if (i23 < abstractC6765E3.size()) {
                                                                    C3602d.c cVar3 = (C3602d.c) abstractC6765E3.get(i23);
                                                                    arrayList9.add(new C3602d.c(cVar3.f12231a, cVar3.f12232b, cVar3.f12233c, i22, j28, cVar3.f12236f, cVar3.f12237g, cVar3.f12238h, cVar3.f12239j, cVar3.f12240k, cVar3.f12241l, cVar3.f12224x, cVar3.f12225y));
                                                                    j28 += cVar3.f12233c;
                                                                    i23++;
                                                                    abstractC6765E2 = abstractC6765E2;
                                                                    i19 = i19;
                                                                } else {
                                                                    i10 = i19;
                                                                    abstractC6765E = abstractC6765E2;
                                                                    eVar5 = new C3602d.e(eVar5.f12231a, eVar5.f12232b, eVar5.f12229x, eVar5.f12233c, i22, j27, eVar5.f12236f, eVar5.f12237g, eVar5.f12238h, eVar5.f12239j, eVar5.f12240k, eVar5.f12241l, arrayList9);
                                                                }
                                                            }
                                                        } else {
                                                            i10 = i19;
                                                            abstractC6765E = abstractC6765E2;
                                                        }
                                                        arrayList2.add(eVar5);
                                                        j27 += eVar5.f12233c;
                                                        long j29 = eVar5.f12240k;
                                                        if (j29 != -1) {
                                                            j21 = eVar5.f12239j + j29;
                                                        }
                                                        String str23 = eVar5.f12238h;
                                                        if (str23 == null || !str23.equals(Long.toHexString(j20))) {
                                                            strM5613k2 = str23;
                                                        }
                                                        j20++;
                                                        i19 = i10 + 1;
                                                        i12 = eVar5.f12234d;
                                                        eVar3 = eVar5.f12232b;
                                                        c25737p4 = eVar5.f12236f;
                                                        strM5614l = eVar5.f12237g;
                                                        i20 = i21;
                                                        abstractC6765E2 = abstractC6765E;
                                                        j19 = j27;
                                                    }
                                                    c3604f = c3604f;
                                                    arrayList4 = arrayList4;
                                                    str14 = str14;
                                                    str15 = str15;
                                                    linkedHashMap3 = linkedHashMap3;
                                                    linkedHashMap2 = linkedHashMap2;
                                                    arrayList5 = arrayList5;
                                                    string = string;
                                                    j22 = j27;
                                                }
                                            }
                                            throw new a();
                                        }
                                        if (strM5619b.startsWith("#EXT-X-KEY")) {
                                            String strM5614l5 = m5614l(strM5619b, f12302O, map, cVar);
                                            String strM5613k6 = m5613k(strM5619b, f12303P, "identity", map, cVar);
                                            if ("NONE".equals(strM5614l5)) {
                                                treeMap.clear();
                                                c25737p4 = null;
                                                strM5614l = null;
                                                strM5613k2 = null;
                                            } else {
                                                strM5613k2 = m5613k(strM5619b, f12306S, null, map, cVar);
                                                if (!"identity".equals(strM5613k6)) {
                                                    if (str17 == null) {
                                                        str17 = ("SAMPLE-AES-CENC".equals(strM5614l5) || "SAMPLE-AES-CTR".equals(strM5614l5)) ? C16311C.CENC_TYPE_cenc : C16311C.CENC_TYPE_cbcs;
                                                    }
                                                    C25737p.b bVarM5606d = m5606d(strM5619b, strM5613k6, map, cVar);
                                                    if (bVarM5606d != null) {
                                                        treeMap.put(strM5613k6, bVarM5606d);
                                                        c25737p4 = null;
                                                    }
                                                    strM5614l = null;
                                                } else if ("AES-128".equals(strM5614l5)) {
                                                    strM5614l = m5614l(strM5619b, pattern2, map, cVar);
                                                    strM5613k2 = strM5613k2;
                                                }
                                                strM5614l = null;
                                            }
                                            c3604f = c3604f;
                                            arrayList4 = arrayList4;
                                            string = string;
                                        } else {
                                            if (strM5619b.startsWith("#EXT-X-BYTERANGE")) {
                                                String strM5614l6 = m5614l(strM5619b, f12298K, map, cVar);
                                                int i24 = C0519d0.f1713a;
                                                String[] strArrSplit2 = strM5614l6.split("@", -1);
                                                j17 = Long.parseLong(strArrSplit2[i11]);
                                                if (strArrSplit2.length > 1) {
                                                    j21 = Long.parseLong(strArrSplit2[1]);
                                                }
                                            } else if (strM5619b.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                                                i15 = Integer.parseInt(strM5619b.substring(strM5619b.indexOf(58) + 1));
                                                c3604f = c3604f;
                                                z14 = true;
                                            } else if (strM5619b.equals("#EXT-X-DISCONTINUITY")) {
                                                i12++;
                                            } else if (strM5619b.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                                                if (jM969N == 0) {
                                                    jM969N = C0519d0.m969N(C0519d0.m972Q(strM5619b.substring(strM5619b.indexOf(58) + 1))) - j22;
                                                }
                                            } else if (strM5619b.equals("#EXT-X-GAP")) {
                                                c3604f = c3604f;
                                                arrayList4 = arrayList4;
                                                str14 = str14;
                                                str15 = str15;
                                                linkedHashMap3 = linkedHashMap3;
                                                linkedHashMap2 = linkedHashMap2;
                                                arrayList5 = arrayList5;
                                                strM5613k2 = strM5613k2;
                                                string = string;
                                                z12 = true;
                                            } else if (strM5619b.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                                                c3604f = c3604f;
                                                arrayList4 = arrayList4;
                                                str14 = str14;
                                                str15 = str15;
                                                linkedHashMap3 = linkedHashMap3;
                                                linkedHashMap2 = linkedHashMap2;
                                                arrayList5 = arrayList5;
                                                strM5613k2 = strM5613k2;
                                                string = string;
                                                z13 = true;
                                            } else if (strM5619b.equals("#EXT-X-ENDLIST")) {
                                                c3604f = c3604f;
                                                arrayList4 = arrayList4;
                                                str14 = str14;
                                                str15 = str15;
                                                linkedHashMap3 = linkedHashMap3;
                                                linkedHashMap2 = linkedHashMap2;
                                                arrayList5 = arrayList5;
                                                strM5613k2 = strM5613k2;
                                                string = string;
                                                z15 = true;
                                            } else {
                                                if (strM5619b.startsWith("#EXT-X-RENDITION-REPORT")) {
                                                    arrayList4.add(new C3602d.d(Uri.parse(C0507V.m938c(string, m5614l(strM5619b, pattern2, map, cVar))), m5612j(cVar, strM5619b, f12294H), m5611i(strM5619b, f12296I, -1, cVar)));
                                                    arrayList4 = arrayList4;
                                                } else {
                                                    arrayList4 = arrayList4;
                                                    if (!strM5619b.startsWith("#EXT-X-PRELOAD-HINT")) {
                                                        C25737p c25737p5 = c25737p4;
                                                        if (strM5619b.startsWith("#EXT-X-PART")) {
                                                            String hexString = strM5614l == null ? null : strM5613k2 != null ? strM5613k2 : Long.toHexString(j20);
                                                            String strM5614l7 = m5614l(strM5619b, pattern2, map, cVar);
                                                            long j30 = (long) (Double.parseDouble(m5614l(strM5619b, f12348s, Collections.EMPTY_MAP, cVar)) * 1000000.0d);
                                                            boolean zM5609g3 = m5609g(cVar, strM5619b, f12321e0) | (z13 && arrayList6.isEmpty());
                                                            boolean zM5609g4 = m5609g(cVar, strM5619b, f12323f0);
                                                            String strM5613k7 = m5613k(strM5619b, pattern, null, map, cVar);
                                                            if (strM5613k7 != null) {
                                                                int i25 = C0519d0.f1713a;
                                                                String[] strArrSplit3 = strM5613k7.split("@", -1);
                                                                long j31 = Long.parseLong(strArrSplit3[0]);
                                                                if (strArrSplit3.length > 1) {
                                                                    j23 = Long.parseLong(strArrSplit3[1]);
                                                                }
                                                                j13 = j31;
                                                            } else {
                                                                j13 = -1;
                                                            }
                                                            long j32 = j13 == -1 ? 0L : j23;
                                                            if (c25737p5 != null || treeMap.isEmpty()) {
                                                                c25737p2 = c25737p5;
                                                                c25737pM5605c = c25737pM5605c3;
                                                            } else {
                                                                C25737p.b[] bVarArr = (C25737p.b[]) treeMap.values().toArray(new C25737p.b[0]);
                                                                c25737p5 = new C25737p(str17, true, bVarArr);
                                                                if (c25737pM5605c3 == null) {
                                                                    c25737pM5605c = m5605c(str17, bVarArr);
                                                                    c25737p2 = c25737p5;
                                                                } else {
                                                                    c25737p2 = c25737p5;
                                                                    c25737pM5605c = c25737pM5605c3;
                                                                }
                                                            }
                                                            long j33 = j19;
                                                            C3602d.c cVar4 = new C3602d.c(strM5614l7, eVar3, j30, i12, j33, c25737p2, strM5614l, hexString, j32, j13, zM5609g4, zM5609g3, false);
                                                            ArrayList arrayList10 = arrayList6;
                                                            arrayList10.add(cVar4);
                                                            j19 = j33 + j30;
                                                            if (j13 != -1) {
                                                                j32 += j13;
                                                            }
                                                            j23 = j32;
                                                            arrayList6 = arrayList10;
                                                            c25737pM5605c3 = c25737pM5605c;
                                                            c25737p4 = c25737p2;
                                                            string = string;
                                                            i11 = 0;
                                                        } else {
                                                            string = string;
                                                            boolean zStartsWith2 = strM5619b.startsWith("#EXT-X-DATERANGE");
                                                            Pattern pattern3 = f12351t0;
                                                            Pattern pattern4 = f12349s0;
                                                            Pattern pattern5 = f12350t;
                                                            Pattern pattern6 = f12345q0;
                                                            c25737p = c25737p5;
                                                            Pattern pattern7 = f12347r0;
                                                            treeMap = treeMap;
                                                            Pattern pattern8 = f12343p0;
                                                            Pattern pattern9 = f12339n0;
                                                            arrayList4 = arrayList4;
                                                            Pattern pattern10 = f12341o0;
                                                            ArrayList arrayList11 = arrayList2;
                                                            if (zStartsWith2 && m5613k(strM5619b, pattern10, str16, map, cVar).equals("com.apple.hls.interstitial")) {
                                                                String strM5614l8 = m5614l(strM5619b, pattern9, map, cVar);
                                                                String strM5613k8 = m5613k(strM5619b, f12353u0, null, map, cVar);
                                                                Uri uri2 = strM5613k8 != null ? Uri.parse(strM5613k8) : null;
                                                                String strM5613k9 = m5613k(strM5619b, f12355v0, null, map, cVar);
                                                                Uri uri3 = strM5613k9 != null ? Uri.parse(strM5613k9) : null;
                                                                String strM5613k10 = m5613k(strM5619b, pattern8, null, map, cVar);
                                                                long jM969N2 = strM5613k10 != null ? C0519d0.m969N(C0519d0.m972Q(strM5613k10)) : -9223372036854775807L;
                                                                String strM5613k11 = m5613k(strM5619b, pattern7, null, map, cVar);
                                                                long jM969N3 = strM5613k11 != null ? C0519d0.m969N(C0519d0.m972Q(strM5613k11)) : -9223372036854775807L;
                                                                ArrayList arrayList12 = new ArrayList();
                                                                String strM5613k12 = m5613k(strM5619b, pattern6, null, map, cVar);
                                                                if (strM5613k12 != null) {
                                                                    int i26 = C0519d0.f1713a;
                                                                    String[] strArrSplit4 = strM5613k12.split(",", -1);
                                                                    int length = strArrSplit4.length;
                                                                    int i27 = 0;
                                                                    while (i27 < length) {
                                                                        int i28 = i27;
                                                                        String strTrim = strArrSplit4[i27].trim();
                                                                        strTrim.getClass();
                                                                        switch (strTrim.hashCode()) {
                                                                            case 79491:
                                                                                str9 = str16;
                                                                                str10 = str17;
                                                                                str11 = str14;
                                                                                str12 = str15;
                                                                                if (strTrim.equals(str12)) {
                                                                                    b11 = 0;
                                                                                } else {
                                                                                    b11 = -1;
                                                                                }
                                                                                break;
                                                                            case 2430593:
                                                                                str9 = str16;
                                                                                str11 = str14;
                                                                                str10 = str17;
                                                                                str12 = str15;
                                                                                if (strTrim.equals(str11)) {
                                                                                    b11 = 1;
                                                                                } else {
                                                                                    b11 = -1;
                                                                                }
                                                                                break;
                                                                            case 2461856:
                                                                                if (strTrim.equals(str13)) {
                                                                                    str9 = str16;
                                                                                    str10 = str17;
                                                                                    str11 = str14;
                                                                                    str12 = str15;
                                                                                    b11 = 2;
                                                                                    break;
                                                                                }
                                                                            default:
                                                                                str9 = str16;
                                                                                str10 = str17;
                                                                                str11 = str14;
                                                                                str12 = str15;
                                                                                b11 = -1;
                                                                                break;
                                                                        }
                                                                        switch (b11) {
                                                                            case 0:
                                                                            case 1:
                                                                            case 2:
                                                                                arrayList12.add(strTrim);
                                                                                break;
                                                                        }
                                                                        i27 = i28 + 1;
                                                                        str14 = str11;
                                                                        str15 = str12;
                                                                        str16 = str9;
                                                                        str17 = str10;
                                                                    }
                                                                }
                                                                str = str16;
                                                                String str24 = str17;
                                                                String str25 = str14;
                                                                String str26 = str15;
                                                                Uri uri4 = uri3;
                                                                double d12 = -1.0d;
                                                                double dM5610h4 = m5610h(strM5619b, pattern5, -1.0d, cVar);
                                                                if (dM5610h4 >= 0.0d) {
                                                                    j12 = (long) (dM5610h4 * 1000000.0d);
                                                                    d12 = -1.0d;
                                                                } else {
                                                                    j12 = -9223372036854775807L;
                                                                }
                                                                double dM5610h5 = m5610h(strM5619b, pattern4, d12, cVar);
                                                                long j34 = dM5610h5 >= 0.0d ? (long) (dM5610h5 * 1000000.0d) : -9223372036854775807L;
                                                                boolean zM5609g5 = m5609g(cVar, strM5619b, pattern3);
                                                                double dM5610h6 = m5610h(strM5619b, f12357w0, Double.MIN_VALUE, cVar);
                                                                long j35 = dM5610h6 != Double.MIN_VALUE ? (long) (dM5610h6 * 1000000.0d) : -9223372036854775807L;
                                                                double dM5610h7 = m5610h(strM5619b, f12359x0, -1.0d, cVar);
                                                                long j36 = dM5610h7 >= 0.0d ? (long) (dM5610h7 * 1000000.0d) : -9223372036854775807L;
                                                                ArrayList arrayList13 = new ArrayList();
                                                                String strM5613k13 = m5613k(strM5619b, f12361y0, null, map, cVar);
                                                                if (strM5613k13 != null) {
                                                                    int i29 = C0519d0.f1713a;
                                                                    String[] strArrSplit5 = strM5613k13.split(",", -1);
                                                                    int length2 = strArrSplit5.length;
                                                                    int i30 = 0;
                                                                    while (i30 < length2) {
                                                                        String strTrim2 = strArrSplit5[i30].trim();
                                                                        strTrim2.getClass();
                                                                        boolean z16 = zM5609g5;
                                                                        if (strTrim2.equals("IN") || strTrim2.equals("OUT")) {
                                                                            arrayList13.add(strTrim2);
                                                                        }
                                                                        i30++;
                                                                        zM5609g5 = z16;
                                                                    }
                                                                }
                                                                boolean z17 = zM5609g5;
                                                                ArrayList arrayList14 = new ArrayList();
                                                                String strM5613k14 = m5613k(strM5619b, f12363z0, null, map, cVar);
                                                                if (strM5613k14 != null) {
                                                                    int i31 = C0519d0.f1713a;
                                                                    for (String str27 : strM5613k14.split(",", -1)) {
                                                                        String strTrim3 = str27.trim();
                                                                        strTrim3.getClass();
                                                                        if (strTrim3.equals("JUMP") || strTrim3.equals(FamilyViewModel.ICLOUD_VERIFICATIONTYPE_SKIP)) {
                                                                            arrayList14.add(strTrim3);
                                                                        }
                                                                    }
                                                                }
                                                                String strM5613k15 = m5613k(strM5619b, f12281A0, null, map, cVar);
                                                                Boolean boolValueOf = strM5613k15 != null ? Boolean.valueOf(!strM5613k15.equals("NO")) : null;
                                                                String strM5613k16 = m5613k(strM5619b, f12283B0, null, map, cVar);
                                                                if (strM5613k16 != null) {
                                                                    str7 = "RANGE";
                                                                    if (!strM5613k16.equals("RANGE")) {
                                                                        str7 = "POINT";
                                                                        if (!strM5613k16.equals("POINT")) {
                                                                            str7 = null;
                                                                        }
                                                                    }
                                                                } else {
                                                                    str7 = null;
                                                                }
                                                                String strM5613k17 = m5613k(strM5619b, f12285C0, null, map, cVar);
                                                                if (strM5613k17 != null) {
                                                                    str8 = "PRIMARY";
                                                                    if (!strM5613k17.equals("PRIMARY")) {
                                                                        str8 = "HIGHLIGHT";
                                                                        if (!strM5613k17.equals("HIGHLIGHT")) {
                                                                            str8 = null;
                                                                        }
                                                                    }
                                                                } else {
                                                                    str8 = null;
                                                                }
                                                                String str28 = str8;
                                                                double dM5610h8 = m5610h(strM5619b, f12287D0, -1.0d, cVar);
                                                                long j37 = dM5610h8 >= 0.0d ? (long) (dM5610h8 * 1000000.0d) : -9223372036854775807L;
                                                                double dM5610h9 = m5610h(strM5619b, f12289E0, -1.0d, cVar);
                                                                long j38 = dM5610h9 >= 0.0d ? (long) (dM5610h9 * 1000000.0d) : -9223372036854775807L;
                                                                String strM5613k18 = m5613k(strM5619b, f12291F0, null, map, cVar);
                                                                ArrayList arrayList15 = new ArrayList();
                                                                String strSubstring = strM5619b.substring(17);
                                                                Matcher matcherM5620a = c.m5620a(cVar, strSubstring, f12295H0);
                                                                while (matcherM5620a.find()) {
                                                                    Matcher matcher = matcherM5620a;
                                                                    String strGroup = matcher.group();
                                                                    strGroup.getClass();
                                                                    String str29 = str26;
                                                                    switch (strGroup) {
                                                                        case "X-SNAP=":
                                                                        case "X-CONTENT-MAY-VARY=":
                                                                        case "X-PLAYOUT-LIMIT=":
                                                                        case "X-TIMELINE-STYLE=":
                                                                        case "X-ASSET-LIST=":
                                                                        case "X-TIMELINE-OCCUPIES=":
                                                                        case "X-SKIP-CONTROL-DURATION=":
                                                                        case "X-SKIP-CONTROL-OFFSET=":
                                                                        case "X-RESTRICT=":
                                                                        case "X-RESUME-OFFSET=":
                                                                        case "X-ASSET-URI=":
                                                                        case "X-SKIP-CONTROL-LABEL-ID=":
                                                                            strM5613k18 = strM5613k18;
                                                                            str7 = str7;
                                                                            break;
                                                                        default:
                                                                            String strM3865c = C2454F.m3865c(1, 0, strGroup);
                                                                            String strM10d = C0002c.m10d(strM3865c, "=");
                                                                            int length3 = strM10d.length() + strSubstring.indexOf(strM10d);
                                                                            String strSubstring2 = strSubstring.substring(length3, (strSubstring.length() == length3 + 1 ? 1 : 2) + length3);
                                                                            if (strSubstring2.startsWith("\"")) {
                                                                                aVar2 = new C3602d.a(strM3865c, m5614l(strSubstring, Pattern.compile(strM3865c + "=\"([^\"]*+)\""), map, cVar), 0);
                                                                            } else if (strSubstring2.equals("0x") || strSubstring2.equals("0X")) {
                                                                                aVar2 = new C3602d.a(strM3865c, m5614l(strSubstring, Pattern.compile(strM3865c + "=(0[xX][A-F0-9]+)"), map, cVar), 1);
                                                                            } else {
                                                                                aVar2 = new C3602d.a(strM3865c, Double.parseDouble(m5614l(strSubstring, Pattern.compile(strM3865c + "=([\\d\\.]+)\\b"), Collections.EMPTY_MAP, cVar)));
                                                                            }
                                                                            arrayList15.add(aVar2);
                                                                            break;
                                                                    }
                                                                    str7 = str7;
                                                                    matcherM5620a = matcher;
                                                                    strM5613k18 = strM5613k18;
                                                                    str26 = str29;
                                                                    str25 = str25;
                                                                    str13 = str13;
                                                                }
                                                                String str30 = str13;
                                                                String str31 = strM5613k18;
                                                                String str32 = str25;
                                                                String str33 = str26;
                                                                String str34 = str7;
                                                                C3602d.b.a aVar3 = linkedHashMap2.containsKey(strM5614l8) ? (C3602d.b.a) linkedHashMap2.get(strM5614l8) : new C3602d.b.a(strM5614l8);
                                                                if (uri2 == null) {
                                                                    aVar3.getClass();
                                                                } else {
                                                                    Uri uri5 = aVar3.f12206c;
                                                                    if (uri5 != null) {
                                                                        C1255m.m2204r(uri5.equals(uri2), "Can't change assetUri from %s to %s", aVar3.f12206c, uri2);
                                                                    }
                                                                    aVar3.f12206c = uri2;
                                                                }
                                                                if (uri4 != null) {
                                                                    Uri uri6 = aVar3.f12207d;
                                                                    if (uri6 != null) {
                                                                        C1255m.m2204r(uri6.equals(uri4), "Can't change assetListUri from %s to %s", aVar3.f12207d, uri4);
                                                                    }
                                                                    aVar3.f12207d = uri4;
                                                                }
                                                                if (jM969N2 != C16311C.TIME_UNSET) {
                                                                    long j39 = aVar3.f12208e;
                                                                    if (j39 != C16311C.TIME_UNSET) {
                                                                        C1255m.m2202p(j39 == jM969N2, "Can't change startDateUnixUs from %s to %s", j39, jM969N2);
                                                                    }
                                                                    aVar3.f12208e = jM969N2;
                                                                }
                                                                if (jM969N3 != C16311C.TIME_UNSET) {
                                                                    long j40 = aVar3.f12209f;
                                                                    if (j40 != C16311C.TIME_UNSET) {
                                                                        C1255m.m2202p(j40 == jM969N3, "Can't change endDateUnixUs from %s to %s", j40, jM969N3);
                                                                    }
                                                                    aVar3.f12209f = jM969N3;
                                                                }
                                                                if (j12 != C16311C.TIME_UNSET) {
                                                                    long j41 = aVar3.f12210g;
                                                                    if (j41 != C16311C.TIME_UNSET) {
                                                                        C1255m.m2202p(j41 == j12, "Can't change durationUs from %s to %s", j41, j12);
                                                                    }
                                                                    aVar3.f12210g = j12;
                                                                }
                                                                if (j34 != C16311C.TIME_UNSET) {
                                                                    long j42 = aVar3.f12211h;
                                                                    if (j42 != C16311C.TIME_UNSET) {
                                                                        C1255m.m2202p(j42 == j34, "Can't change plannedDurationUs from %s to %s", j42, j34);
                                                                    }
                                                                    aVar3.f12211h = j34;
                                                                }
                                                                if (!arrayList12.isEmpty()) {
                                                                    if (!aVar3.f12212i.isEmpty()) {
                                                                        C1255m.m2199m("Can't change cue from " + String.join(", ", aVar3.f12212i) + " to " + String.join(", ", arrayList12), aVar3.f12212i.equals(arrayList12));
                                                                    }
                                                                    aVar3.f12212i = arrayList12;
                                                                }
                                                                if (z17) {
                                                                    aVar3.f12213j = true;
                                                                }
                                                                if (j35 == C16311C.TIME_UNSET) {
                                                                    aVar3.getClass();
                                                                } else {
                                                                    long j43 = aVar3.f12214k;
                                                                    if (j43 != C16311C.TIME_UNSET) {
                                                                        C1255m.m2202p(j43 == j35, "Can't change resumeOffsetUs from %s to %s", j43, j35);
                                                                    }
                                                                    aVar3.f12214k = j35;
                                                                }
                                                                if (j36 != C16311C.TIME_UNSET) {
                                                                    long j44 = aVar3.f12215l;
                                                                    if (j44 != C16311C.TIME_UNSET) {
                                                                        C1255m.m2202p(j44 == j36, "Can't change playoutLimitUs from %s to %s", j44, j36);
                                                                    }
                                                                    aVar3.f12215l = j36;
                                                                }
                                                                if (!arrayList13.isEmpty()) {
                                                                    if (!aVar3.f12216m.isEmpty()) {
                                                                        C1255m.m2199m("Can't change snapTypes from " + String.join(", ", aVar3.f12216m) + " to " + String.join(", ", arrayList13), aVar3.f12216m.equals(arrayList13));
                                                                    }
                                                                    aVar3.f12216m = arrayList13;
                                                                }
                                                                if (!arrayList14.isEmpty()) {
                                                                    if (!aVar3.f12217n.isEmpty()) {
                                                                        C1255m.m2199m("Can't change restrictions from " + String.join(", ", aVar3.f12217n) + " to " + String.join(", ", arrayList14), aVar3.f12217n.equals(arrayList14));
                                                                    }
                                                                    aVar3.f12217n = arrayList14;
                                                                }
                                                                if (!arrayList15.isEmpty()) {
                                                                    int i32 = 0;
                                                                    while (i32 < arrayList15.size()) {
                                                                        C3602d.a aVar4 = (C3602d.a) arrayList15.get(i32);
                                                                        String str35 = aVar4.f12180a;
                                                                        HashMap map4 = aVar3.f12205b;
                                                                        C3602d.a aVar5 = (C3602d.a) map4.get(str35);
                                                                        if (aVar5 != null) {
                                                                            boolean zEquals = aVar5.equals(aVar4);
                                                                            Object[] objArr = {str35, aVar5.f12183d, Double.valueOf(aVar5.f12182c), aVar4.f12183d, Double.valueOf(aVar4.f12182c)};
                                                                            if (!zEquals) {
                                                                                throw new IllegalArgumentException(C0354c.m567k("Can't change %s from %s %s to %s %s", objArr));
                                                                            }
                                                                        }
                                                                        map4.put(str35, aVar4);
                                                                        i32++;
                                                                        arrayList15 = arrayList15;
                                                                    }
                                                                }
                                                                if (boolValueOf != null) {
                                                                    Boolean bool = aVar3.f12218o;
                                                                    if (bool != null) {
                                                                        C1255m.m2204r(bool.equals(boolValueOf), "Can't change contentMayVary from %s to %s", aVar3.f12218o, boolValueOf);
                                                                    }
                                                                    aVar3.f12218o = boolValueOf;
                                                                }
                                                                if (str34 != null) {
                                                                    String str36 = aVar3.f12219p;
                                                                    if (str36 != null) {
                                                                        C1255m.m2204r(str36.equals(str34), "Can't change timelineOccupies from %s to %s", aVar3.f12219p, str34);
                                                                    }
                                                                    aVar3.f12219p = str34;
                                                                }
                                                                if (str28 != null) {
                                                                    String str37 = aVar3.f12220q;
                                                                    if (str37 != null) {
                                                                        C1255m.m2204r(str37.equals(str28), "Can't change timelineStyle from %s to %s", aVar3.f12220q, str28);
                                                                    }
                                                                    aVar3.f12220q = str28;
                                                                }
                                                                if (j37 != C16311C.TIME_UNSET) {
                                                                    long j45 = aVar3.f12221r;
                                                                    if (j45 != C16311C.TIME_UNSET) {
                                                                        C1255m.m2202p(j45 == j37, "Can't change skipControlOffsetUs from %s to %s", j45, j37);
                                                                    }
                                                                    aVar3.f12221r = j37;
                                                                }
                                                                if (j38 != C16311C.TIME_UNSET) {
                                                                    long j46 = aVar3.f12222s;
                                                                    if (j46 != C16311C.TIME_UNSET) {
                                                                        C1255m.m2202p(j46 == j38, "Can't change skipControlDurationUs from %s to %s", j46, j38);
                                                                    }
                                                                    aVar3.f12222s = j38;
                                                                }
                                                                if (str31 != null) {
                                                                    String str38 = aVar3.f12223t;
                                                                    if (str38 != null) {
                                                                        C1255m.m2204r(str38.equals(str31), "Can't change skipControlLabelId from %s to %s", aVar3.f12223t, str31);
                                                                    }
                                                                    aVar3.f12223t = str31;
                                                                }
                                                                linkedHashMap2.put(strM5614l8, aVar3);
                                                                linkedHashMap2 = linkedHashMap2;
                                                                linkedHashMap = linkedHashMap3;
                                                                arrayList = arrayList11;
                                                                str2 = str24;
                                                                str15 = str33;
                                                                str14 = str32;
                                                                str13 = str30;
                                                            } else {
                                                                String str39 = str13;
                                                                str = str16;
                                                                String str40 = str17;
                                                                String str41 = str14;
                                                                String str42 = str15;
                                                                linkedHashMap2 = linkedHashMap2;
                                                                if (strM5619b.startsWith("#EXT-X-DATERANGE")) {
                                                                    String strM5614l9 = m5614l(strM5619b, pattern9, map, cVar);
                                                                    String strM5613k19 = m5613k(strM5619b, pattern10, null, map, cVar);
                                                                    String strM5613k20 = m5613k(strM5619b, pattern8, null, map, cVar);
                                                                    long jM969N4 = strM5613k20 != null ? C0519d0.m969N(C0519d0.m972Q(strM5613k20)) : -9223372036854775807L;
                                                                    String strM5613k21 = m5613k(strM5619b, pattern7, null, map, cVar);
                                                                    long jM969N5 = strM5613k21 != null ? C0519d0.m969N(C0519d0.m972Q(strM5613k21)) : -9223372036854775807L;
                                                                    double dM5610h10 = m5610h(strM5619b, pattern5, -1.0d, cVar);
                                                                    if (dM5610h10 >= 0.0d) {
                                                                        j11 = (long) (dM5610h10 * 1000000.0d);
                                                                        d10 = -1.0d;
                                                                    } else {
                                                                        d10 = -1.0d;
                                                                        j11 = -9223372036854775807L;
                                                                    }
                                                                    double dM5610h11 = m5610h(strM5619b, pattern4, d10, cVar);
                                                                    long j47 = dM5610h11 >= 0.0d ? (long) (dM5610h11 * 1000000.0d) : -9223372036854775807L;
                                                                    boolean zM5609g6 = m5609g(cVar, strM5619b, pattern3);
                                                                    ArrayList arrayList16 = new ArrayList();
                                                                    String strM5613k22 = m5613k(strM5619b, pattern6, null, map, cVar);
                                                                    if (strM5613k22 != null) {
                                                                        String[] strArrM980Y = C0519d0.m980Y(strM5613k22);
                                                                        int length4 = strArrM980Y.length;
                                                                        int i33 = 0;
                                                                        while (i33 < length4) {
                                                                            String strTrim4 = strArrM980Y[i33].trim();
                                                                            strTrim4.getClass();
                                                                            switch (strTrim4.hashCode()) {
                                                                                case 79491:
                                                                                    str4 = str42;
                                                                                    str5 = str41;
                                                                                    str6 = str39;
                                                                                    b10 = strTrim4.equals(str4) ? (byte) 0 : (byte) -1;
                                                                                    break;
                                                                                case 2430593:
                                                                                    str5 = str41;
                                                                                    str6 = str39;
                                                                                    if (strTrim4.equals(str5)) {
                                                                                        str4 = str42;
                                                                                        b10 = 1;
                                                                                    } else {
                                                                                        str4 = str42;
                                                                                    }
                                                                                    break;
                                                                                case 2461856:
                                                                                    str6 = str39;
                                                                                    if (strTrim4.equals(str6)) {
                                                                                        str4 = str42;
                                                                                        str5 = str41;
                                                                                        b10 = 2;
                                                                                    } else {
                                                                                        str4 = str42;
                                                                                        str5 = str41;
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    str4 = str42;
                                                                                    str5 = str41;
                                                                                    str6 = str39;
                                                                                    break;
                                                                            }
                                                                            switch (b10) {
                                                                                case 0:
                                                                                case 1:
                                                                                case 2:
                                                                                    arrayList16.add(strTrim4);
                                                                                    break;
                                                                            }
                                                                            i33++;
                                                                            str42 = str4;
                                                                            str39 = str6;
                                                                            str41 = str5;
                                                                        }
                                                                    }
                                                                    String str43 = str42;
                                                                    str14 = str41;
                                                                    str13 = str39;
                                                                    linkedHashMap = linkedHashMap3;
                                                                    if (linkedHashMap.containsKey(strM5614l9)) {
                                                                        aVar = (C25735n.a) linkedHashMap.get(strM5614l9);
                                                                        aVar.getClass();
                                                                    } else {
                                                                        aVar = new C25735n.a(strM5614l9);
                                                                    }
                                                                    if (strM5613k19 != null) {
                                                                        aVar.f88731b = strM5613k19;
                                                                    }
                                                                    long j48 = jM969N4;
                                                                    if (j48 != C16311C.TIME_UNSET) {
                                                                        aVar.f88732c = j48;
                                                                    }
                                                                    if (jM969N5 != C16311C.TIME_UNSET) {
                                                                        aVar.f88733d = jM969N5;
                                                                    }
                                                                    if (j11 != C16311C.TIME_UNSET) {
                                                                        aVar.f88734e = j11;
                                                                    }
                                                                    if (j47 != C16311C.TIME_UNSET) {
                                                                        aVar.f88735f = j47;
                                                                    }
                                                                    if (!arrayList16.isEmpty()) {
                                                                        aVar.f88736g = arrayList16;
                                                                    }
                                                                    if (zM5609g6) {
                                                                        aVar.f88737h = true;
                                                                    }
                                                                    linkedHashMap.put(strM5614l9, aVar);
                                                                    str15 = str43;
                                                                } else {
                                                                    linkedHashMap2 = linkedHashMap2;
                                                                    linkedHashMap = linkedHashMap3;
                                                                    str15 = str42;
                                                                    str14 = str41;
                                                                    str13 = str39;
                                                                    if (!strM5619b.startsWith("#")) {
                                                                        String hexString2 = strM5614l == null ? null : strM5613k2 != null ? strM5613k2 : Long.toHexString(j20);
                                                                        j20++;
                                                                        String strM5615m = m5615m(strM5619b, map, cVar);
                                                                        map3 = map3;
                                                                        C3602d.e eVar6 = (C3602d.e) map3.get(strM5615m);
                                                                        if (j17 == -1) {
                                                                            j10 = 0;
                                                                        } else {
                                                                            if (z11 && eVar3 == null && eVar6 == null) {
                                                                                eVar6 = new C3602d.e(strM5615m, 0L, j21, null, null);
                                                                                map3.put(strM5615m, eVar6);
                                                                            }
                                                                            j10 = j21;
                                                                        }
                                                                        if (c25737p != null || treeMap.isEmpty()) {
                                                                            str3 = str40;
                                                                            c25737p4 = c25737p;
                                                                        } else {
                                                                            C25737p.b[] bVarArr2 = (C25737p.b[]) treeMap.values().toArray(new C25737p.b[0]);
                                                                            str3 = str40;
                                                                            C25737p c25737p6 = new C25737p(str3, true, bVarArr2);
                                                                            if (c25737pM5605c3 == null) {
                                                                                c25737pM5605c3 = m5605c(str3, bVarArr2);
                                                                            }
                                                                            c25737p4 = c25737p6;
                                                                        }
                                                                        if (jLongValue == C16311C.TIME_UNSET) {
                                                                            j21 = j10;
                                                                            arrayList2 = arrayList11;
                                                                            str16 = str;
                                                                            i11 = 0;
                                                                        } else {
                                                                            String str44 = strM5614l;
                                                                            int i34 = i12;
                                                                            long j49 = j17;
                                                                            long j50 = j22;
                                                                            long j51 = jLongValue;
                                                                            C3602d.e eVar7 = new C3602d.e(strM5615m, eVar3 != null ? eVar3 : eVar6, strM5613k, j51, i34, j50, c25737p4, str44, hexString2, j10, j49, z12, arrayList6);
                                                                            i12 = i34;
                                                                            strM5614l = str44;
                                                                            arrayList11.add(eVar7);
                                                                            j19 = j50 + j51;
                                                                            arrayList6 = new ArrayList();
                                                                            if (j17 != -1) {
                                                                                j10 += j49;
                                                                            }
                                                                            j21 = j10;
                                                                            arrayList2 = arrayList11;
                                                                            j17 = -1;
                                                                            j22 = j19;
                                                                            jLongValue = 0;
                                                                            str16 = str;
                                                                            strM5613k = str16;
                                                                            i11 = 0;
                                                                            z12 = false;
                                                                        }
                                                                        str17 = str3;
                                                                    }
                                                                    linkedHashMap3 = linkedHashMap;
                                                                }
                                                                arrayList = arrayList11;
                                                                str2 = str40;
                                                            }
                                                            arrayList6 = arrayList6;
                                                            arrayList2 = arrayList;
                                                            map3 = map3;
                                                            str15 = str15;
                                                            str13 = str13;
                                                            str14 = str14;
                                                            strM5613k = strM5613k;
                                                            c25737p4 = c25737p;
                                                            j22 = j22;
                                                            z12 = z12;
                                                            arrayList5 = arrayList5;
                                                            strM5613k2 = strM5613k2;
                                                            string = string;
                                                            treeMap = treeMap;
                                                            arrayList4 = arrayList4;
                                                            str16 = str;
                                                            i11 = 0;
                                                            str17 = str2;
                                                            j17 = j17;
                                                            linkedHashMap3 = linkedHashMap;
                                                        }
                                                    } else if (cVar2 == null && "PART".equals(m5614l(strM5619b, f12308U, map, cVar))) {
                                                        C25737p c25737p7 = c25737p4;
                                                        String strM5614l10 = m5614l(strM5619b, pattern2, map, cVar);
                                                        long jM5612j = m5612j(cVar, strM5619b, f12300M);
                                                        long jM5612j2 = m5612j(cVar, strM5619b, f12301N);
                                                        String hexString3 = strM5614l == null ? null : strM5613k2 != null ? strM5613k2 : Long.toHexString(j20);
                                                        if (c25737p7 != null || treeMap.isEmpty()) {
                                                            c25737p3 = c25737p7;
                                                            c25737pM5605c2 = c25737pM5605c3;
                                                        } else {
                                                            C25737p.b[] bVarArr3 = (C25737p.b[]) treeMap.values().toArray(new C25737p.b[i11]);
                                                            c25737p7 = new C25737p(str17, true, bVarArr3);
                                                            if (c25737pM5605c3 == null) {
                                                                c25737pM5605c2 = m5605c(str17, bVarArr3);
                                                                c25737p3 = c25737p7;
                                                            } else {
                                                                c25737p3 = c25737p7;
                                                                c25737pM5605c2 = c25737pM5605c3;
                                                            }
                                                        }
                                                        if (jM5612j == -1 || jM5612j2 != -1) {
                                                            long j52 = j19;
                                                            j19 = j52;
                                                            cVar2 = new C3602d.c(strM5614l10, eVar3, 0L, i12, j52, c25737p3, strM5614l, hexString3, jM5612j != -1 ? jM5612j : 0L, jM5612j2, false, false, true);
                                                        }
                                                        c25737pM5605c3 = c25737pM5605c2;
                                                        string = string;
                                                        c25737p4 = c25737p3;
                                                        i11 = 0;
                                                    } else {
                                                        arrayList4 = arrayList4;
                                                        string = string;
                                                    }
                                                    c3604f = c3604f;
                                                }
                                                treeMap = treeMap;
                                                str = str16;
                                                str2 = str17;
                                                c25737p = c25737p4;
                                                str14 = str14;
                                                str15 = str15;
                                                linkedHashMap = linkedHashMap3;
                                                str13 = str13;
                                                arrayList = arrayList2;
                                                arrayList6 = arrayList6;
                                                arrayList2 = arrayList;
                                                map3 = map3;
                                                str15 = str15;
                                                str13 = str13;
                                                str14 = str14;
                                                strM5613k = strM5613k;
                                                c25737p4 = c25737p;
                                                j22 = j22;
                                                z12 = z12;
                                                arrayList5 = arrayList5;
                                                strM5613k2 = strM5613k2;
                                                string = string;
                                                treeMap = treeMap;
                                                arrayList4 = arrayList4;
                                                str16 = str;
                                                i11 = 0;
                                                str17 = str2;
                                                j17 = j17;
                                                linkedHashMap3 = linkedHashMap;
                                            }
                                            c3604f = c3604f;
                                        }
                                    }
                                    treeMap = treeMap;
                                    str = str16;
                                    str2 = str17;
                                    arrayList4 = arrayList4;
                                    str14 = str14;
                                    str15 = str15;
                                    linkedHashMap = linkedHashMap3;
                                    str13 = str13;
                                    arrayList = arrayList2;
                                    c25737p = c25737p4;
                                    arrayList6 = arrayList6;
                                    arrayList2 = arrayList;
                                    map3 = map3;
                                    str15 = str15;
                                    str13 = str13;
                                    str14 = str14;
                                    strM5613k = strM5613k;
                                    c25737p4 = c25737p;
                                    j22 = j22;
                                    z12 = z12;
                                    arrayList5 = arrayList5;
                                    strM5613k2 = strM5613k2;
                                    string = string;
                                    treeMap = treeMap;
                                    arrayList4 = arrayList4;
                                    str16 = str;
                                    i11 = 0;
                                    str17 = str2;
                                    j17 = j17;
                                    linkedHashMap3 = linkedHashMap;
                                }
                                strM5613k2 = strM5613k2;
                                string = string;
                            }
                        }
                    }
                }
                arrayList5 = arrayList5;
            }
            linkedHashMap2 = linkedHashMap2;
        }
        ArrayList arrayList17 = arrayList2;
        LinkedHashMap linkedHashMap4 = linkedHashMap2;
        ArrayList arrayList18 = arrayList4;
        ArrayList arrayList19 = arrayList5;
        LinkedHashMap linkedHashMap5 = linkedHashMap3;
        ArrayList arrayList20 = arrayList6;
        HashMap map5 = new HashMap();
        int i35 = 0;
        while (i35 < arrayList18.size()) {
            ArrayList arrayList21 = arrayList18;
            C3602d.d dVar = (C3602d.d) arrayList21.get(i35);
            long size = dVar.f12227b;
            if (size == -1) {
                size = (j18 + ((long) arrayList17.size())) - (arrayList20.isEmpty() ? 1L : 0L);
            }
            int size2 = dVar.f12228c;
            if (size2 == -1 && j14 != C16311C.TIME_UNSET) {
                size2 = (arrayList20.isEmpty() ? ((C3602d.e) C5173M.m7511d(arrayList17)).f12230y : arrayList20).size() - 1;
            }
            Uri uri7 = dVar.f12226a;
            map5.put(uri7, new C3602d.d(uri7, size, size2));
            i35++;
            arrayList18 = arrayList21;
        }
        if (cVar2 != null) {
            arrayList20.add(cVar2);
        }
        ArrayList arrayList22 = new ArrayList();
        Iterator it = linkedHashMap4.values().iterator();
        while (it.hasNext()) {
            C3602d.b bVarM5601a = ((C3602d.b.a) it.next()).m5601a();
            if (bVarM5601a != null) {
                arrayList22.add(bVarM5601a);
            }
        }
        ArrayList arrayList23 = new ArrayList();
        for (C25735n.a aVar6 : linkedHashMap5.values()) {
            C25735n c25735n = aVar6.f88732c == C16311C.TIME_UNSET ? null : new C25735n(aVar6);
            if (c25735n != null) {
                arrayList23.add(c25735n);
            }
        }
        if (jM969N == 0 && c3602d != null && c3602d.f12170p) {
            jM969N = c3602d.f12162h;
        }
        return new C3602d(i14, uri.toString(), arrayList19, j15, zM5609g, jM969N, z14, i15, j18, i13, j16, j14, z13, z15, jM969N != 0, c25737pM5605c3, arrayList17, arrayList20, gVar, map5, arrayList22, arrayList23, eVar3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:105:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:106:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:109:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:112:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:115:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:116:0x02de  */
    /* JADX WARN: Code duplicated, block: B:118:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:120:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:122:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:127:0x0314  */
    /* JADX WARN: Code duplicated, block: B:129:0x031a  */
    /* JADX WARN: Code duplicated, block: B:130:0x0320  */
    /* JADX WARN: Code duplicated, block: B:135:0x032e  */
    /* JADX WARN: Code duplicated, block: B:138:0x0347  */
    /* JADX WARN: Code duplicated, block: B:141:0x0352  */
    /* JADX WARN: Code duplicated, block: B:142:0x0357  */
    /* JADX WARN: Code duplicated, block: B:145:0x036d  */
    /* JADX WARN: Code duplicated, block: B:148:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:149:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:151:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:153:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:154:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:157:0x0429  */
    /* JADX WARN: Code duplicated, block: B:221:0x061e  */
    /* JADX WARN: Code duplicated, block: B:320:0x045f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:326:0x0305 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x0229  */
    /* JADX WARN: Code duplicated, block: B:67:0x022d  */
    /* JADX WARN: Code duplicated, block: B:69:0x0235  */
    /* JADX WARN: Code duplicated, block: B:70:0x0238  */
    /* JADX WARN: Code duplicated, block: B:87:0x026f  */
    /* JADX WARN: Failed to find 'out' block for switch in B:238:0x064c. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16, types: [int] */
    /* JADX WARN: Type inference failed for: r12v61 */
    /* JADX WARN: Type inference failed for: r36v1 */
    /* JADX WARN: Type inference failed for: r36v13 */
    /* JADX WARN: Type inference failed for: r36v18 */
    /* JADX INFO: renamed from: f */
    public static C3604f m5608f(b bVar, Uri uri, c cVar) throws IOException {
        String str;
        int i10;
        int i11;
        ArrayList arrayList;
        Pattern pattern;
        String str2;
        C3604f.c cVar2;
        String strM32059d;
        int i12;
        String str3;
        C3604f.c cVar3;
        String strM32059d2;
        HashSet hashSet;
        C3604f.c cVar4;
        ArrayList arrayList2;
        int i13;
        String str4;
        String str5;
        String strM1007u;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        C25733l c25733l;
        String[] strArrM981Z;
        StringBuilder sb2;
        int length;
        int i19;
        String string;
        String str6;
        C25733l c25733l2;
        String strM5613k;
        int i20;
        int i21;
        String strM5613k2;
        float f10;
        String strM5613k3;
        Uri uriM939d;
        String queryParameter;
        boolean z10;
        HashMap map;
        ArrayList arrayList3;
        c cVar5 = cVar;
        C0550x.m1057b("parseMultivariantPlaylist() IN");
        String string2 = uri.toString();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList4 = new ArrayList();
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        boolean zEqualsIgnoreCase = "file".equalsIgnoreCase(Uri.parse(string2).getScheme());
        long j10 = C16311C.TIME_UNSET;
        boolean z11 = zEqualsIgnoreCase;
        boolean z12 = false;
        boolean zContains = false;
        int i22 = 3;
        while (true) {
            boolean zM5618a = bVar.m5618a();
            String str7 = "cdn";
            ArrayList arrayList13 = arrayList7;
            String str8 = "/";
            ArrayList arrayList14 = arrayList8;
            Pattern pattern2 = f12309V;
            ArrayList arrayList15 = arrayList6;
            Pattern pattern3 = f12310W;
            ArrayList arrayList16 = arrayList5;
            Pattern pattern4 = f12305R;
            HashMap map4 = map2;
            String str9 = ",";
            if (!zM5618a) {
                ArrayList arrayList17 = arrayList12;
                HashSet hashSet3 = hashSet2;
                ArrayList arrayList18 = arrayList9;
                ArrayList arrayList19 = arrayList10;
                ArrayList arrayList20 = arrayList11;
                HashMap map5 = map4;
                ArrayList arrayList21 = new ArrayList();
                HashSet hashSet4 = new HashSet();
                int i23 = 0;
                while (i23 < arrayList4.size()) {
                    C3604f.c cVar6 = (C3604f.c) arrayList4.get(i23);
                    if (hashSet4.add(cVar6.f12268a)) {
                        C25739r c25739r = cVar6.f12269b;
                        C1255m.m2211y(c25739r.f88844l == null);
                        ArrayList arrayList22 = (ArrayList) map5.get(cVar6.f12268a);
                        arrayList22.getClass();
                        C25747z c25747z = new C25747z(new C3455n(null, null, arrayList22));
                        C25739r.a aVarM32155a = c25739r.m32155a();
                        aVarM32155a.f88890k = c25747z;
                        arrayList21.add(new C3604f.c(cVar6.f12268a, new C25739r(aVarM32155a), cVar6.f12270c, cVar6.f12271d, cVar6.f12272e, cVar6.f12273f, cVar6.f12274g, cVar6.f12275h, cVar6.f12276i));
                    }
                    i23++;
                    hashSet4 = hashSet4;
                    map5 = map5;
                }
                ArrayList arrayList23 = null;
                int i24 = 0;
                C25739r c25739r2 = null;
                while (i24 < arrayList18.size()) {
                    ArrayList arrayList24 = arrayList18;
                    String str10 = (String) arrayList24.get(i24);
                    ArrayList arrayList25 = arrayList21;
                    String strM5614l = m5614l(str10, f12312Y, map3, cVar5);
                    ArrayList arrayList26 = arrayList23;
                    String strM5614l2 = m5614l(str10, pattern3, map3, cVar5);
                    Pattern pattern5 = pattern3;
                    C25739r c25739r3 = c25739r2;
                    String strM5613k4 = m5613k(str10, f12344q, null, map3, cVar5);
                    C25739r.a aVar = new C25739r.a();
                    String str11 = str8;
                    aVar.f88880a = C2495e.m3980a(strM5614l, ":", strM5614l2);
                    aVar.f88881b = strM5614l2;
                    aVar.f88892m = C25700A.m32069n(MimeTypes.APPLICATION_M3U8);
                    boolean zM5609g = m5609g(cVar5, str10, f12317c0);
                    ?? r36 = zM5609g;
                    if (m5609g(cVar5, str10, f12319d0)) {
                        r36 = (zM5609g ? 1 : 0) | 2;
                    }
                    aVar.f88884e = m5609g(cVar5, str10, f12315b0) ? r36 | 4 : r36;
                    String strM5613k5 = m5613k(str10, f12313Z, null, map3, cVar5);
                    if (TextUtils.isEmpty(strM5613k5)) {
                        str = str9;
                        i10 = 0;
                    } else {
                        int i25 = C0519d0.f1713a;
                        String[] strArrSplit = strM5613k5.split(str9, -1);
                        int i26 = C0519d0.m999m(strArrSplit, "public.accessibility.describes-video") ? 512 : 0;
                        str = str9;
                        if (C0519d0.m999m(strArrSplit, "public.accessibility.transcribes-spoken-dialog")) {
                            i26 |= 4096;
                        }
                        if (C0519d0.m999m(strArrSplit, "public.accessibility.describes-music-and-sound")) {
                            i26 |= 1024;
                        }
                        if (C0519d0.m999m(strArrSplit, "public.easy-to-read")) {
                            i26 |= C16311C.ROLE_FLAG_EASY_TO_READ;
                        }
                        if (C0519d0.m999m(strArrSplit, "public.original-content")) {
                            i26 |= C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i10 = C0519d0.m999m(strArrSplit, "com.apple.amp.appletv.home-team-radio") ? 131072 | i26 : i26;
                        if (C0519d0.m999m(strArrSplit, "com.apple.amp.appletv.away-team-radio")) {
                            i10 |= 262144;
                        }
                    }
                    aVar.f88885f = i10;
                    aVar.f88883d = m5613k(str10, pattern2, null, map3, cVar5);
                    String strM5613k6 = m5613k(str10, pattern4, null, map3, cVar5);
                    Uri uriM939d2 = strM5613k6 == null ? null : C0507V.m939d(string2, strM5613k6);
                    aVar.f88878T = uriM939d2 != null ? uriM939d2.getQueryParameter(str7) : null;
                    String str12 = str7;
                    String str13 = string2;
                    C25747z c25747z2 = new C25747z(new C3455n(strM5614l, strM5614l2, Collections.EMPTY_LIST));
                    String strM5614l3 = m5614l(str10, f12307T, map3, cVar5);
                    switch (strM5614l3.hashCode()) {
                        case -959297733:
                            if (!strM5614l3.equals("SUBTITLES")) {
                                i11 = -1;
                            } else {
                                i11 = 0;
                            }
                            break;
                        case -333210994:
                            if (!strM5614l3.equals("CLOSED-CAPTIONS")) {
                                i11 = -1;
                            } else {
                                i11 = 1;
                            }
                            break;
                        case 62628790:
                            if (!strM5614l3.equals("AUDIO")) {
                                i11 = -1;
                            } else {
                                i11 = 2;
                            }
                            break;
                        case 81665115:
                            if (!strM5614l3.equals("VIDEO")) {
                                i11 = -1;
                            } else {
                                i11 = i22;
                            }
                            break;
                        default:
                            i11 = -1;
                            break;
                    }
                    switch (i11) {
                        case 0:
                            arrayList14 = arrayList14;
                            arrayList = arrayList15;
                            pattern = pattern4;
                            str2 = str11;
                            int i27 = 0;
                            while (true) {
                                if (i27 < arrayList4.size()) {
                                    cVar2 = (C3604f.c) arrayList4.get(i27);
                                    int i28 = i27;
                                    if (!strM5614l.equals(cVar2.f12273f)) {
                                        i27 = i28 + 1;
                                    }
                                } else {
                                    cVar2 = null;
                                }
                            }
                            if (cVar2 != null) {
                                i22 = i22;
                                String strM1007u2 = C0519d0.m1007u(cVar2.f12269b.f88843k, i22);
                                aVar.f88889j = strM1007u2;
                                strM32059d = C25700A.m32059d(strM1007u2);
                            } else {
                                i22 = i22;
                                strM32059d = null;
                            }
                            if (strM32059d == null) {
                                strM32059d = MimeTypes.TEXT_VTT;
                            }
                            aVar.f88893n = C25700A.m32069n(strM32059d);
                            aVar.f88890k = c25747z2;
                            if (uriM939d2 != null) {
                                C3604f.a aVar2 = new C3604f.a(uriM939d2, new C25739r(aVar), strM5614l2, strM5613k4);
                                arrayList13 = arrayList13;
                                arrayList13.add(aVar2);
                            } else {
                                arrayList13 = arrayList13;
                                C0550x.m1062g("EXT-X-MEDIA tag with missing mandatory URI attribute: skipping");
                            }
                            c25739r2 = c25739r3;
                            break;
                        case 1:
                            arrayList = arrayList15;
                            HashSet hashSet5 = hashSet3;
                            pattern = pattern4;
                            str2 = str11;
                            String strM5614l4 = m5614l(str10, f12314a0, map3, cVar5);
                            if (strM5614l4.startsWith("CC")) {
                                i12 = Integer.parseInt(strM5614l4.substring(2));
                                str3 = MimeTypes.APPLICATION_CEA608;
                            } else {
                                i12 = Integer.parseInt(strM5614l4.substring(7));
                                str3 = MimeTypes.APPLICATION_CEA708;
                            }
                            ArrayList arrayList27 = arrayList26 == null ? new ArrayList() : arrayList26;
                            aVar.f88885f = 64;
                            aVar.f88893n = C25700A.m32069n(str3);
                            aVar.f88869K = i12;
                            arrayList27.add(new C25739r(aVar));
                            arrayList14 = arrayList14;
                            arrayList14.add(new C3604f.a(null, new C25739r(aVar), strM5614l2, strM5613k4));
                            hashSet3 = hashSet5;
                            arrayList26 = arrayList27;
                            c25739r2 = c25739r3;
                            break;
                        case 2:
                            int i29 = 0;
                            while (true) {
                                if (i29 < arrayList4.size()) {
                                    C3604f.c cVar7 = (C3604f.c) arrayList4.get(i29);
                                    pattern = pattern4;
                                    if (strM5614l.equals(cVar7.f12272e)) {
                                        cVar3 = cVar7;
                                    } else {
                                        i29++;
                                        pattern4 = pattern;
                                    }
                                } else {
                                    pattern = pattern4;
                                    cVar3 = null;
                                }
                            }
                            if (cVar3 != null) {
                                C25739r c25739r4 = cVar3.f12269b;
                                String strM1007u3 = C0519d0.m1007u(c25739r4.f88843k, 1);
                                aVar.f88889j = strM1007u3;
                                strM32059d2 = C25700A.m32059d(strM1007u3);
                                aVar.f88887h = c25739r4.f88840h;
                            } else {
                                strM32059d2 = null;
                            }
                            String strM5613k7 = m5613k(str10, f12328i, null, map3, cVar5);
                            if (strM5613k7 != null) {
                                int i30 = C0519d0.f1713a;
                                str2 = str11;
                                aVar.f88864F = Integer.parseInt(strM5613k7.split(str2, 2)[0]);
                                if (MimeTypes.AUDIO_E_AC3.equals(strM32059d2) && strM5613k7.endsWith("/JOC")) {
                                    aVar.f88889j = AudioCodec.AUDIO_CODEC_EAC3_JOC;
                                    strM32059d2 = MimeTypes.AUDIO_E_AC3_JOC;
                                }
                            } else {
                                str2 = str11;
                            }
                            aVar.f88893n = C25700A.m32069n(strM32059d2);
                            if (uriM939d2 == null) {
                                arrayList = arrayList15;
                                hashSet = hashSet3;
                                if (cVar3 != null) {
                                    c25739r2 = new C25739r(aVar);
                                    hashSet3 = hashSet;
                                    arrayList14 = arrayList14;
                                }
                            } else {
                                hashSet = hashSet3;
                                if (hashSet.contains(strM5614l)) {
                                    aVar.f88890k = c25747z2;
                                    arrayList = arrayList15;
                                    arrayList.add(new C3604f.a(uriM939d2, new C25739r(aVar), strM5614l2, strM5613k4));
                                } else {
                                    hashSet3 = hashSet;
                                    arrayList = arrayList15;
                                }
                                c25739r2 = c25739r3;
                            }
                            hashSet3 = hashSet;
                            c25739r2 = c25739r3;
                            break;
                        case 3:
                            int i31 = 0;
                            while (true) {
                                if (i31 < arrayList4.size()) {
                                    cVar4 = (C3604f.c) arrayList4.get(i31);
                                    if (!strM5614l.equals(cVar4.f12271d)) {
                                        i31++;
                                    }
                                } else {
                                    cVar4 = null;
                                }
                            }
                            if (cVar4 != null) {
                                C25739r c25739r5 = cVar4.f12269b;
                                String strM1007u4 = C0519d0.m1007u(c25739r5.f88843k, 2);
                                aVar.f88889j = strM1007u4;
                                aVar.f88893n = C25700A.m32069n(C25700A.m32059d(strM1007u4));
                                aVar.f88900u = c25739r5.f88854v;
                                aVar.f88901v = c25739r5.f88855w;
                                aVar.f88904y = c25739r5.f88858z;
                            }
                            if (uriM939d2 != null) {
                                aVar.f88890k = c25747z2;
                                arrayList16.add(new C3604f.a(uriM939d2, new C25739r(aVar), strM5614l2, strM5613k4));
                                break;
                            }
                        default:
                            pattern = pattern4;
                            arrayList = arrayList15;
                            str2 = str11;
                            c25739r2 = c25739r3;
                            break;
                    }
                    i24++;
                    cVar5 = cVar;
                    i22 = i22;
                    arrayList13 = arrayList13;
                    arrayList18 = arrayList24;
                    arrayList14 = arrayList14;
                    arrayList15 = arrayList;
                    arrayList23 = arrayList26;
                    pattern3 = pattern5;
                    str9 = str;
                    str7 = str12;
                    string2 = str13;
                    arrayList21 = arrayList25;
                    str8 = str2;
                    pattern4 = pattern;
                }
                ArrayList arrayList28 = arrayList21;
                ArrayList arrayList29 = arrayList23;
                C25739r c25739r6 = c25739r2;
                ArrayList arrayList30 = arrayList13;
                ArrayList arrayList31 = arrayList14;
                ArrayList arrayList32 = arrayList15;
                List list = zContains ? Collections.EMPTY_LIST : arrayList29;
                C0550x.m1057b("parseMultivariantPlaylist() OUT");
                return new C3604f(uri.toString(), arrayList20, arrayList28, arrayList16, arrayList32, arrayList30, arrayList31, c25739r6, list, z12, map3, arrayList19, arrayList17, j10);
            }
            ArrayList arrayList33 = arrayList4;
            String strM5619b = bVar.m5619b();
            boolean z13 = z11;
            if (strM5619b.startsWith("#EXT")) {
                arrayList11.add(strM5619b);
            }
            boolean zStartsWith = strM5619b.startsWith("#EXT-X-I-FRAME-STREAM-INF");
            boolean zStartsWith2 = strM5619b.startsWith("#EXT-X-DEFINE");
            Pattern pattern6 = f12333k0;
            if (zStartsWith2) {
                arrayList2 = arrayList11;
                String strM5613k8 = m5613k(strM5619b, pattern3, null, map3, cVar5);
                if (strM5613k8 != null) {
                    m5616n(strM5613k8, map3);
                    map3.put(strM5613k8, m5614l(strM5619b, pattern6, map3, cVar5));
                } else {
                    String strM5614l5 = m5614l(strM5619b, f12311X, map3, cVar5);
                    m5616n(strM5614l5, map3);
                    String queryParameter2 = uri.getQueryParameter(strM5614l5);
                    if (queryParameter2 == null) {
                        throw C25701B.m32072b("QUERYPARAM \"" + strM5614l5 + "\" not found in playlist URI");
                    }
                    map3.put(strM5614l5, queryParameter2);
                }
            } else {
                arrayList2 = arrayList11;
                if (strM5619b.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                    arrayList12 = arrayList12;
                    arrayList4 = arrayList33;
                    map = map4;
                    z10 = z13;
                    z12 = true;
                } else if (strM5619b.startsWith("#EXT-X-MEDIA")) {
                    arrayList9.add(strM5619b);
                } else if (strM5619b.startsWith("#EXT-X-START")) {
                    j10 = (long) (Double.parseDouble(m5614l(strM5619b, f12297J, Collections.EMPTY_MAP, cVar5)) * 1000000.0d);
                    arrayList4 = arrayList33;
                    map = map4;
                    z10 = z13;
                } else if (strM5619b.startsWith("#EXT-X-SESSION-KEY")) {
                    C25737p.b bVarM5606d = m5606d(strM5619b, m5613k(strM5619b, f12303P, "identity", map3, cVar5), map3, cVar5);
                    if (bVarM5606d != null) {
                        String strM5614l6 = m5614l(strM5619b, f12302O, map3, cVar5);
                        arrayList10.add(new C25737p(("SAMPLE-AES-CENC".equals(strM5614l6) || "SAMPLE-AES-CTR".equals(strM5614l6)) ? C16311C.CENC_TYPE_cenc : C16311C.CENC_TYPE_cbcs, true, bVarM5606d));
                    }
                } else if (strM5619b.startsWith("#EXT-X-SESSION-DATA")) {
                    arrayList12.add(new C3604f.b(m5613k(strM5619b, f12337m0, null, map3, cVar5), m5613k(strM5619b, pattern6, null, map3, cVar5), m5613k(strM5619b, pattern2, null, map3, cVar5), m5613k(strM5619b, pattern4, null, map3, cVar5)));
                } else if (strM5619b.startsWith("#EXT-X-STREAM-INF") || zStartsWith) {
                    zContains |= strM5619b.contains("CLOSED-CAPTIONS=NONE");
                    int i32 = zStartsWith ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : 0;
                    int i33 = Integer.parseInt(m5614l(strM5619b, f12326h, Collections.EMPTY_MAP, cVar5));
                    arrayList12 = arrayList12;
                    int iM5611i = m5611i(strM5619b, f12316c, -1, cVar5);
                    String strM5613k9 = m5613k(strM5619b, f12330j, null, map3, cVar5);
                    String strM5613k10 = m5613k(strM5619b, f12332k, null, map3, cVar5);
                    String strM5613k11 = m5613k(strM5619b, f12334l, null, map3, cVar5);
                    if (strM5613k11 != null) {
                        int i34 = C0519d0.f1713a;
                        String[] strArrSplit2 = strM5613k11.split(",", 2)[0].split("/", -1);
                        str4 = strArrSplit2[0];
                        if (strArrSplit2.length > 1) {
                            str5 = strArrSplit2[1];
                            i32 = i32;
                            i13 = 2;
                        } else {
                            i13 = 2;
                        }
                        strM1007u = C0519d0.m1007u(strM5613k10, i13);
                        if (C25700A.m32065j(strM1007u, str4)) {
                            if (str4 == null) {
                                i14 = i33;
                            } else {
                                if (strM5613k9 != null || str5 == null) {
                                    i14 = i33;
                                } else {
                                    i14 = i33;
                                    if ((!strM5613k9.equals("PQ") || str5.equals("db1p")) && ((!strM5613k9.equals("SDR") || str5.equals("db2g")) && (!strM5613k9.equals("HLG") || str5.startsWith("db4")))) {
                                    }
                                }
                                c25733l2 = null;
                            }
                            if (strM5613k10 == null && C25700A.m32065j(strM5613k10, str4)) {
                                if (!strM5613k10.startsWith("dvhe") || strM5613k10.startsWith("dvh1") || strM5613k10.startsWith("dav1")) {
                                    i15 = 6;
                                    i16 = 6;
                                    i17 = -1;
                                    i18 = 1;
                                } else if (str5 == null) {
                                    i15 = -1;
                                    i17 = -1;
                                    i18 = -1;
                                    i16 = -1;
                                } else if (str5.equals("db1p")) {
                                    i15 = 6;
                                    i16 = 6;
                                    i17 = -1;
                                    i18 = 2;
                                } else if (str5.startsWith("db4")) {
                                    i15 = 6;
                                    i17 = -1;
                                    i18 = 2;
                                    i16 = 7;
                                } else {
                                    i15 = -1;
                                    i17 = -1;
                                    i18 = -1;
                                    i16 = -1;
                                }
                                if (i15 == i17) {
                                    c25733l = null;
                                } else {
                                    c25733l = new C25733l(i15, i18, i16, -1, -1, null);
                                }
                            } else {
                                c25733l = null;
                            }
                            if (str4 == null) {
                                str4 = strM1007u;
                            }
                            strArrM981Z = C0519d0.m981Z(strM5613k10);
                            if (strArrM981Z.length == 0) {
                                string = null;
                            } else {
                                sb2 = new StringBuilder();
                                length = strArrM981Z.length;
                                i19 = 0;
                                while (i19 < length) {
                                    str6 = strArrM981Z[i19];
                                    String[] strArr = strArrM981Z;
                                    int i35 = length;
                                    if (2 == C25700A.m32063h(C25700A.m32059d(str6))) {
                                        if (sb2.length() > 0) {
                                            sb2.append(",");
                                        }
                                        sb2.append(str6);
                                    }
                                    i19++;
                                    length = i35;
                                    strArrM981Z = strArr;
                                }
                                if (sb2.length() > 0) {
                                    string = sb2.toString();
                                } else {
                                    string = null;
                                }
                            }
                            if (string != null) {
                                strM5613k10 = C2495e.m3980a(str4, ",", string);
                            } else {
                                strM5613k10 = str4;
                            }
                            c25733l2 = c25733l;
                        } else {
                            i14 = i33;
                            c25733l2 = null;
                        }
                        strM5613k = m5613k(strM5619b, f12336m, null, map3, cVar5);
                        if (strM5613k != null) {
                            String[] strArrSplit3 = strM5613k.split("x", -1);
                            i21 = Integer.parseInt(strArrSplit3[0]);
                            i20 = Integer.parseInt(strArrSplit3[1]);
                            if (i21 > 0 || i20 <= 0) {
                                i20 = -1;
                                i21 = -1;
                            }
                        } else {
                            i20 = -1;
                            i21 = -1;
                        }
                        strM5613k2 = m5613k(strM5619b, f12338n, null, map3, cVar5);
                        if (strM5613k2 != null) {
                            f10 = Float.parseFloat(strM5613k2);
                        } else {
                            f10 = -1.0f;
                        }
                        String strM5613k12 = m5613k(strM5619b, f12340o, null, map3, cVar5);
                        String strM5613k13 = m5613k(strM5619b, f12318d, null, map3, cVar5);
                        strM5613k3 = m5613k(strM5619b, f12320e, null, map3, cVar5);
                        if (strM5613k3 != null) {
                            hashSet2.add(strM5613k3);
                        }
                        String strM5613k14 = m5613k(strM5619b, f12322f, null, map3, cVar5);
                        String strM5613k15 = m5613k(strM5619b, f12324g, null, map3, cVar5);
                        String strM5613k16 = m5613k(strM5619b, f12331j0, "", map3, cVar5);
                        String strM5613k17 = m5613k(strM5619b, f12327h0, null, map3, cVar5);
                        int iM5611i2 = m5611i(strM5619b, f12329i0, 0, cVar5);
                        String strM5613k18 = m5613k(strM5619b, f12342p, null, map3, cVar5);
                        if (zStartsWith) {
                            uriM939d = C0507V.m939d(string2, m5614l(strM5619b, pattern4, map3, cVar5));
                        } else {
                            if (bVar.m5618a()) {
                                throw C25701B.m32072b("#EXT-X-STREAM-INF must be followed by another line");
                            }
                            uriM939d = C0507V.m939d(string2, m5615m(bVar.m5619b(), map3, cVar5));
                        }
                        if (uriM939d != null) {
                            queryParameter = uriM939d.getQueryParameter("cdn");
                        } else {
                            queryParameter = null;
                        }
                        C25739r.a aVar3 = new C25739r.a();
                        aVar3.f88880a = Integer.toString(arrayList33.size());
                        aVar3.f88892m = C25700A.m32069n(MimeTypes.APPLICATION_M3U8);
                        aVar3.f88889j = strM5613k10;
                        aVar3.f88887h = iM5611i;
                        int i36 = i14;
                        aVar3.f88888i = i36;
                        aVar3.f88900u = i21;
                        aVar3.f88901v = i20;
                        aVar3.f88904y = f10;
                        aVar3.f88885f = i32;
                        aVar3.f88862D = c25733l2;
                        aVar3.f88874P = strM5613k9;
                        aVar3.f88875Q = strM5613k16;
                        aVar3.f88876R = strM5613k17;
                        aVar3.f88877S = iM5611i2;
                        aVar3.f88878T = queryParameter;
                        z10 = z13;
                        aVar3.f88879U = z10;
                        C3604f.c cVar8 = new C3604f.c(uriM939d, new C25739r(aVar3), strM5619b, strM5613k13, strM5613k3, strM5613k14, strM5613k15, strM5613k12, strM5613k18);
                        arrayList4 = arrayList33;
                        arrayList4.add(cVar8);
                        map = map4;
                        arrayList3 = (ArrayList) map.get(uriM939d);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            map.put(uriM939d, arrayList3);
                        }
                        arrayList3.add(new C3455n.a(iM5611i, i36, strM5613k13, strM5613k3, strM5613k14, strM5613k15, strM5613k9, strM5613k16, strM5613k17, iM5611i2));
                    } else {
                        i13 = 2;
                        str4 = null;
                    }
                    str5 = null;
                    strM1007u = C0519d0.m1007u(strM5613k10, i13);
                    if (C25700A.m32065j(strM1007u, str4)) {
                        if (str4 == null) {
                            i14 = i33;
                        } else {
                            if (strM5613k9 != null) {
                                i14 = i33;
                            } else {
                                i14 = i33;
                            }
                            c25733l2 = null;
                        }
                        if (strM5613k10 == null) {
                            c25733l = null;
                        } else {
                            if (strM5613k10.startsWith("dvhe")) {
                                i15 = 6;
                                i16 = 6;
                                i17 = -1;
                                i18 = 1;
                            } else {
                                i15 = 6;
                                i16 = 6;
                                i17 = -1;
                                i18 = 1;
                            }
                            if (i15 == i17) {
                                c25733l = null;
                            } else {
                                c25733l = new C25733l(i15, i18, i16, -1, -1, null);
                            }
                        }
                        if (str4 == null) {
                            str4 = strM1007u;
                        }
                        strArrM981Z = C0519d0.m981Z(strM5613k10);
                        if (strArrM981Z.length == 0) {
                            string = null;
                        } else {
                            sb2 = new StringBuilder();
                            length = strArrM981Z.length;
                            i19 = 0;
                            while (i19 < length) {
                                str6 = strArrM981Z[i19];
                                String[] strArr2 = strArrM981Z;
                                int i37 = length;
                                if (2 == C25700A.m32063h(C25700A.m32059d(str6))) {
                                    if (sb2.length() > 0) {
                                        sb2.append(",");
                                    }
                                    sb2.append(str6);
                                }
                                i19++;
                                length = i37;
                                strArrM981Z = strArr2;
                            }
                            if (sb2.length() > 0) {
                                string = sb2.toString();
                            } else {
                                string = null;
                            }
                        }
                        if (string != null) {
                            strM5613k10 = C2495e.m3980a(str4, ",", string);
                        } else {
                            strM5613k10 = str4;
                        }
                        c25733l2 = c25733l;
                    } else {
                        i14 = i33;
                        c25733l2 = null;
                    }
                    strM5613k = m5613k(strM5619b, f12336m, null, map3, cVar5);
                    if (strM5613k != null) {
                        String[] strArrSplit4 = strM5613k.split("x", -1);
                        i21 = Integer.parseInt(strArrSplit4[0]);
                        i20 = Integer.parseInt(strArrSplit4[1]);
                        if (i21 > 0) {
                            i20 = -1;
                            i21 = -1;
                        } else {
                            i20 = -1;
                            i21 = -1;
                        }
                    } else {
                        i20 = -1;
                        i21 = -1;
                    }
                    strM5613k2 = m5613k(strM5619b, f12338n, null, map3, cVar5);
                    if (strM5613k2 != null) {
                        f10 = Float.parseFloat(strM5613k2);
                    } else {
                        f10 = -1.0f;
                    }
                    String strM5613k19 = m5613k(strM5619b, f12340o, null, map3, cVar5);
                    String strM5613k110 = m5613k(strM5619b, f12318d, null, map3, cVar5);
                    strM5613k3 = m5613k(strM5619b, f12320e, null, map3, cVar5);
                    if (strM5613k3 != null) {
                        hashSet2.add(strM5613k3);
                    }
                    String strM5613k111 = m5613k(strM5619b, f12322f, null, map3, cVar5);
                    String strM5613k112 = m5613k(strM5619b, f12324g, null, map3, cVar5);
                    String strM5613k113 = m5613k(strM5619b, f12331j0, "", map3, cVar5);
                    String strM5613k114 = m5613k(strM5619b, f12327h0, null, map3, cVar5);
                    int iM5611i3 = m5611i(strM5619b, f12329i0, 0, cVar5);
                    String strM5613k115 = m5613k(strM5619b, f12342p, null, map3, cVar5);
                    if (zStartsWith) {
                        uriM939d = C0507V.m939d(string2, m5614l(strM5619b, pattern4, map3, cVar5));
                    } else {
                        if (bVar.m5618a()) {
                            throw C25701B.m32072b("#EXT-X-STREAM-INF must be followed by another line");
                        }
                        uriM939d = C0507V.m939d(string2, m5615m(bVar.m5619b(), map3, cVar5));
                    }
                    if (uriM939d != null) {
                        queryParameter = uriM939d.getQueryParameter("cdn");
                    } else {
                        queryParameter = null;
                    }
                    C25739r.a aVar4 = new C25739r.a();
                    aVar4.f88880a = Integer.toString(arrayList33.size());
                    aVar4.f88892m = C25700A.m32069n(MimeTypes.APPLICATION_M3U8);
                    aVar4.f88889j = strM5613k10;
                    aVar4.f88887h = iM5611i;
                    int i38 = i14;
                    aVar4.f88888i = i38;
                    aVar4.f88900u = i21;
                    aVar4.f88901v = i20;
                    aVar4.f88904y = f10;
                    aVar4.f88885f = i32;
                    aVar4.f88862D = c25733l2;
                    aVar4.f88874P = strM5613k9;
                    aVar4.f88875Q = strM5613k113;
                    aVar4.f88876R = strM5613k114;
                    aVar4.f88877S = iM5611i3;
                    aVar4.f88878T = queryParameter;
                    z10 = z13;
                    aVar4.f88879U = z10;
                    C3604f.c cVar9 = new C3604f.c(uriM939d, new C25739r(aVar4), strM5619b, strM5613k110, strM5613k3, strM5613k111, strM5613k112, strM5613k19, strM5613k115);
                    arrayList4 = arrayList33;
                    arrayList4.add(cVar9);
                    map = map4;
                    arrayList3 = (ArrayList) map.get(uriM939d);
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                        map.put(uriM939d, arrayList3);
                    }
                    arrayList3.add(new C3455n.a(iM5611i, i38, strM5613k110, strM5613k3, strM5613k111, strM5613k112, strM5613k9, strM5613k113, strM5613k114, iM5611i3));
                }
                z11 = z10;
                map2 = map;
                arrayList7 = arrayList13;
                arrayList8 = arrayList14;
                arrayList6 = arrayList15;
                arrayList5 = arrayList16;
                arrayList11 = arrayList2;
                arrayList12 = arrayList12;
                arrayList10 = arrayList10;
                arrayList9 = arrayList9;
                hashSet2 = hashSet2;
            }
            arrayList4 = arrayList33;
            map = map4;
            z10 = z13;
            z11 = z10;
            map2 = map;
            arrayList7 = arrayList13;
            arrayList8 = arrayList14;
            arrayList6 = arrayList15;
            arrayList5 = arrayList16;
            arrayList11 = arrayList2;
            arrayList12 = arrayList12;
            arrayList10 = arrayList10;
            arrayList9 = arrayList9;
            hashSet2 = hashSet2;
        }
    }

    /* JADX INFO: renamed from: g */
    public static boolean m5609g(c cVar, String str, Pattern pattern) {
        Matcher matcherM5620a = c.m5620a(cVar, str, pattern);
        if (matcherM5620a.find()) {
            return "YES".equals(matcherM5620a.group(1));
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public static double m5610h(String str, Pattern pattern, double d10, c cVar) {
        Matcher matcherM5620a = c.m5620a(cVar, str, pattern);
        if (!matcherM5620a.find()) {
            return d10;
        }
        String strGroup = matcherM5620a.group(1);
        strGroup.getClass();
        return Double.parseDouble(strGroup);
    }

    /* JADX INFO: renamed from: i */
    public static int m5611i(String str, Pattern pattern, int i10, c cVar) {
        Matcher matcherM5620a = c.m5620a(cVar, str, pattern);
        if (!matcherM5620a.find()) {
            return i10;
        }
        String strGroup = matcherM5620a.group(1);
        strGroup.getClass();
        return Integer.parseInt(strGroup);
    }

    /* JADX INFO: renamed from: j */
    public static long m5612j(c cVar, String str, Pattern pattern) {
        Matcher matcherM5620a = c.m5620a(cVar, str, pattern);
        if (!matcherM5620a.find()) {
            return -1L;
        }
        String strGroup = matcherM5620a.group(1);
        strGroup.getClass();
        return Long.parseLong(strGroup);
    }

    /* JADX INFO: renamed from: k */
    public static String m5613k(String str, Pattern pattern, String str2, Map<String, String> map, c cVar) {
        Matcher matcherM5620a = c.m5620a(cVar, str, pattern);
        if (matcherM5620a.find()) {
            str2 = matcherM5620a.group(1);
            str2.getClass();
        }
        return (map.isEmpty() || str2 == null) ? str2 : m5615m(str2, map, cVar);
    }

    /* JADX INFO: renamed from: l */
    public static String m5614l(String str, Pattern pattern, Map<String, String> map, c cVar) throws C25701B {
        String strM5613k = m5613k(str, pattern, null, map, cVar);
        if (strM5613k != null) {
            return strM5613k;
        }
        throw C25701B.m32072b("Couldn't match " + pattern.pattern() + " in " + str);
    }

    /* JADX INFO: renamed from: m */
    public static String m5615m(String str, Map<String, String> map, c cVar) {
        Matcher matcherM5620a = c.m5620a(cVar, str, f12293G0);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcherM5620a.find()) {
            String strGroup = matcherM5620a.group(1);
            if (map.containsKey(strGroup)) {
                matcherM5620a.appendReplacement(stringBuffer, Matcher.quoteReplacement(map.get(strGroup)));
            }
        }
        matcherM5620a.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: n */
    public static void m5616n(String str, HashMap map) throws C25701B {
        if (map.containsKey(str)) {
            throw C25701B.m32072b("duplicate variable name \"" + str + "\"");
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0049 A[Catch: all -> 0x009b, TryCatch #0 {all -> 0x009b, blocks: (B:3:0x0019, B:5:0x0022, B:7:0x002a, B:10:0x0033, B:31:0x0072, B:33:0x0078, B:36:0x0083, B:38:0x008b, B:43:0x009d, B:45:0x00a5, B:47:0x00ad, B:49:0x00b5, B:51:0x00bd, B:53:0x00c5, B:55:0x00cd, B:57:0x00d5, B:60:0x00de, B:61:0x00e2, B:66:0x0100, B:67:0x0106, B:13:0x003a, B:15:0x0040, B:19:0x0049, B:22:0x0052, B:24:0x005b, B:26:0x0061, B:28:0x0067, B:29:0x006c), top: B:70:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0052 A[Catch: all -> 0x009b, LOOP:2: B:17:0x0046->B:22:0x0052, LOOP_END, TryCatch #0 {all -> 0x009b, blocks: (B:3:0x0019, B:5:0x0022, B:7:0x002a, B:10:0x0033, B:31:0x0072, B:33:0x0078, B:36:0x0083, B:38:0x008b, B:43:0x009d, B:45:0x00a5, B:47:0x00ad, B:49:0x00b5, B:51:0x00bd, B:53:0x00c5, B:55:0x00cd, B:57:0x00d5, B:60:0x00de, B:61:0x00e2, B:66:0x0100, B:67:0x0106, B:13:0x003a, B:15:0x0040, B:19:0x0049, B:22:0x0052, B:24:0x005b, B:26:0x0061, B:28:0x0067, B:29:0x006c), top: B:70:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x0051 A[SYNTHETIC] */
    @Override // p441V3.C7037k.a
    /* JADX INFO: renamed from: a */
    public final Object mo5617a(Uri uri, C1254l c1254l) throws IOException {
        int i10;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(c1254l));
        ArrayDeque arrayDeque = new ArrayDeque();
        c cVar = new c(16, 0.75f, true);
        try {
            int i11 = bufferedReader.read();
            boolean zM966K = false;
            if (i11 == 239) {
                if (bufferedReader.read() == 187 && bufferedReader.read() == 191) {
                    i11 = bufferedReader.read();
                    while (i11 != -1) {
                        i11 = bufferedReader.read();
                    }
                    i10 = 0;
                    while (true) {
                        if (i10 < 7) {
                            while (i11 != -1) {
                                i11 = bufferedReader.read();
                            }
                            zM966K = C0519d0.m966K(i11);
                            break;
                        }
                        if (i11 != "#EXTM3U".charAt(i10)) {
                            break;
                            break;
                        }
                        i11 = bufferedReader.read();
                        i10++;
                    }
                }
            } else {
                while (i11 != -1 && Character.isWhitespace(i11)) {
                    i11 = bufferedReader.read();
                }
                i10 = 0;
                while (true) {
                    if (i10 < 7) {
                        while (i11 != -1 && Character.isWhitespace(i11) && !C0519d0.m966K(i11)) {
                            i11 = bufferedReader.read();
                        }
                        zM966K = C0519d0.m966K(i11);
                        break;
                    }
                    if (i11 != "#EXTM3U".charAt(i10)) {
                        break;
                    }
                    i11 = bufferedReader.read();
                    i10++;
                }
            }
            if (!zM966K) {
                throw C25701B.m32072b("Input does not start with the #EXTM3U header.");
            }
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    C0519d0.m994h(bufferedReader);
                    throw C25701B.m32072b("Failed to parse the playlist, could not identify any tags.");
                }
                String strTrim = line.trim();
                if (!strTrim.isEmpty()) {
                    if (strTrim.startsWith("#EXT-X-STREAM-INF")) {
                        arrayDeque.add(strTrim);
                        C3604f c3604fM5608f = m5608f(new b(arrayDeque, bufferedReader), uri, cVar);
                        C0519d0.m994h(bufferedReader);
                        return c3604fM5608f;
                    }
                    if (!strTrim.startsWith("#EXT-X-TARGETDURATION") && !strTrim.startsWith("#EXT-X-MEDIA-SEQUENCE") && !strTrim.startsWith("#EXTINF") && !strTrim.startsWith("#EXT-X-KEY") && !strTrim.startsWith("#EXT-X-BYTERANGE") && !strTrim.equals("#EXT-X-DISCONTINUITY") && !strTrim.equals("#EXT-X-DISCONTINUITY-SEQUENCE") && !strTrim.equals("#EXT-X-ENDLIST")) {
                        arrayDeque.add(strTrim);
                    }
                    arrayDeque.add(strTrim);
                    C3602d c3602dM5607e = m5607e(this.f12364a, this.f12365b, new b(arrayDeque, bufferedReader), uri, cVar);
                    C0519d0.m994h(bufferedReader);
                    return c3602dM5607e;
                }
            }
        } catch (Throwable th2) {
            C0519d0.m994h(bufferedReader);
            throw th2;
        }
    }
}
