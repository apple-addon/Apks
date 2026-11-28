package M3;

import C3.C1005x;
import C3.V;
import C3.d0;
import J3.C1334e;
import J3.F;
import L3.n;
import Re.M;
import Uf.E;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.apple.android.music.common.viewmodel.FamilyViewModel;
import com.apple.android.music.library3.librarypin.q;
import com.apple.android.music.playback.player.AudioCodec;
import com.google.android.exoplayer2.C;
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
import p509z3.A;
import p509z3.B;
import p509z3.C7048k;
import p509z3.C7049l;
import p509z3.C7051n;
import p509z3.C7053p;
import p509z3.r;
import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h implements V3.k.a<g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f12213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f12214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f12167c = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f12169d = Pattern.compile("VIDEO=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pattern f12171e = Pattern.compile("AUDIO=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Pattern f12173f = Pattern.compile("SUBTITLES=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Pattern f12175g = Pattern.compile("CLOSED-CAPTIONS=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Pattern f12177h = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Pattern f12179i = Pattern.compile("CHANNELS=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Pattern f12181j = Pattern.compile("VIDEO-RANGE=(SDR|PQ|HLG)");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Pattern f12183k = Pattern.compile("CODECS=\"([^\"]*+)\"");
    public static final Pattern l = Pattern.compile("SUPPLEMENTAL-CODECS=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Pattern f12186m = Pattern.compile("RESOLUTION=(\\d+x\\d+)");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Pattern f12188n = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Pattern f12190o = Pattern.compile("PATHWAY-ID=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Pattern f12192p = Pattern.compile("STABLE-VARIANT-ID=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Pattern f12194q = Pattern.compile("STABLE-RENDITION-ID=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Pattern f12196r = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Pattern f12198s = Pattern.compile("DURATION=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final Pattern f12200t = Pattern.compile("[:,]DURATION=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Pattern f12202u = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final Pattern f12204v = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");
    public static final Pattern w = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Pattern f12207x = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final Pattern f12209y = b("CAN-SKIP-DATERANGES");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final Pattern f12211z = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final Pattern f12131A = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final Pattern f12133B = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final Pattern f12135C = b("CAN-BLOCK-RELOAD");

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final Pattern f12137D = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final Pattern f12139E = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final Pattern f12141F = Pattern.compile("#EXT-X-BITRATE:([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final Pattern f12143G = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final Pattern f12145H = Pattern.compile("LAST-MSN=(\\d+)\\b");

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final Pattern f12147I = Pattern.compile("LAST-PART=(\\d+)\\b");

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final Pattern f12148J = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final Pattern f12149K = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final Pattern f12150L = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final Pattern f12151M = Pattern.compile("BYTERANGE-START=(\\d+)\\b");

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final Pattern f12152N = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final Pattern f12153O = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final Pattern f12154P = Pattern.compile("KEYFORMAT=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final Pattern f12155Q = Pattern.compile("KEYFORMATVERSIONS=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final Pattern f12156R = Pattern.compile("URI=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static final Pattern f12157S = Pattern.compile("IV=([^,.*]+)");

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final Pattern f12158T = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final Pattern f12159U = Pattern.compile("TYPE=(PART|MAP)");

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final Pattern f12160V = Pattern.compile("LANGUAGE=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final Pattern f12161W = Pattern.compile("NAME=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final Pattern f12162X = Pattern.compile("QUERYPARAM=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final Pattern f12163Y = Pattern.compile("GROUP-ID=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final Pattern f12164Z = Pattern.compile("CHARACTERISTICS=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final Pattern f12165a0 = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final Pattern f12166b0 = b("AUTOSELECT");

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final Pattern f12168c0 = b("DEFAULT");

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final Pattern f12170d0 = b("FORCED");

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final Pattern f12172e0 = b("INDEPENDENT");

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final Pattern f12174f0 = b("GAP");

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final Pattern f12176g0 = b("PRECISE");

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final Pattern f12178h0 = Pattern.compile("HDCP-LEVEL=(TYPE-0|TYPE-1|NONE)");

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final Pattern f12180i0 = Pattern.compile("SCORE=(\\d+)\\b");

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final Pattern f12182j0 = Pattern.compile("ALLOWED-CPC=\"(.+?)\"");

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final Pattern f12184k0 = Pattern.compile("VALUE=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final Pattern f12185l0 = Pattern.compile("IMPORT=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final Pattern f12187m0 = Pattern.compile("DATA-ID=\"(.+?)\"");

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final Pattern f12189n0 = Pattern.compile("[:,]ID=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final Pattern f12191o0 = Pattern.compile("CLASS=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final Pattern f12193p0 = Pattern.compile("START-DATE=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final Pattern f12195q0 = Pattern.compile("CUE=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final Pattern f12197r0 = Pattern.compile("END-DATE=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final Pattern f12199s0 = Pattern.compile("PLANNED-DURATION=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final Pattern f12201t0 = b("END-ON-NEXT");

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final Pattern f12203u0 = Pattern.compile("X-ASSET-URI=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final Pattern f12205v0 = Pattern.compile("X-ASSET-LIST=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final Pattern f12206w0 = Pattern.compile("X-RESUME-OFFSET=(-?[\\d\\.]+)\\b");

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final Pattern f12208x0 = Pattern.compile("X-PLAYOUT-LIMIT=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static final Pattern f12210y0 = Pattern.compile("X-SNAP=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static final Pattern f12212z0 = Pattern.compile("X-RESTRICT=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public static final Pattern f12132A0 = Pattern.compile("X-CONTENT-MAY-VARY=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public static final Pattern f12134B0 = Pattern.compile("X-TIMELINE-OCCUPIES=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public static final Pattern f12136C0 = Pattern.compile("X-TIMELINE-STYLE=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public static final Pattern f12138D0 = Pattern.compile("X-SKIP-CONTROL-OFFSET=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public static final Pattern f12140E0 = Pattern.compile("X-SKIP-CONTROL-DURATION=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public static final Pattern f12142F0 = Pattern.compile("X-SKIP-CONTROL-LABEL-ID=\"([^\"]*+)\"");

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public static final Pattern f12144G0 = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public static final Pattern f12146H0 = Pattern.compile("\\b(X-[A-Z0-9-]+)=");

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends IOException {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final BufferedReader f12215a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayDeque f12216b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f12217c;

        public b(ArrayDeque arrayDeque, BufferedReader bufferedReader) {
            this.f12216b = arrayDeque;
            this.f12215a = bufferedReader;
        }

        public final boolean a() throws IOException {
            String strTrim;
            if (this.f12217c == null) {
                ArrayDeque arrayDeque = this.f12216b;
                if (!arrayDeque.isEmpty()) {
                    String str = (String) arrayDeque.poll();
                    str.getClass();
                    this.f12217c = str;
                    return true;
                }
                do {
                    String line = this.f12215a.readLine();
                    this.f12217c = line;
                    if (line == null) {
                        return false;
                    }
                    strTrim = line.trim();
                    this.f12217c = strTrim;
                } while (strTrim.isEmpty());
            }
            return true;
        }

        public final String b() throws IOException {
            if (!a()) {
                throw new NoSuchElementException();
            }
            String str = this.f12217c;
            this.f12217c = null;
            return str;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends LinkedHashMap<Pattern, Matcher> {
        public static Matcher a(c cVar, String str, Pattern pattern) {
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

    public h(f fVar, d dVar) {
        this.f12213a = fVar;
        this.f12214b = dVar;
    }

    public static Pattern b(String str) {
        return Pattern.compile(str.concat("=(NO|YES)"));
    }

    public static C7053p c(String str, C7053p.b[] bVarArr) {
        C7053p.b[] bVarArr2 = new C7053p.b[bVarArr.length];
        for (int i10 = 0; i10 < bVarArr.length; i10++) {
            C7053p.b bVar = bVarArr[i10];
            byte[] bArr = bVar.f86830g;
            bVarArr2[i10] = new C7053p.b(bVar.f86825b, bVar.f86826c, bVar.f86827d, null, bVar.f86829f, bArr, bVar.f86831h);
        }
        return new C7053p(str, true, bVarArr2);
    }

    public static C7053p.b d(String str, String str2, HashMap map, c cVar) throws B {
        byte[] bArr;
        String strK = k(str, f12155Q, "1", map, cVar);
        String strK2 = k(str, f12157S, null, map, cVar);
        if (strK2 != null) {
            byte[] bArrJ = q.j(strK2);
            C1005x.b("iv: " + d0.c0(bArrJ));
            bArr = bArrJ;
        } else {
            bArr = null;
        }
        boolean zEquals = "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2);
        Pattern pattern = f12156R;
        if (zEquals) {
            String strL = l(str, pattern, map, cVar);
            String str3 = "";
            for (String str4 : strL.split(";")) {
                if (str4.startsWith("base64")) {
                    str3 = str4;
                }
            }
            byte[] bArrDecode = Base64.decode(str3.substring(str3.indexOf(44)), 0);
            return new C7053p.b(C7048k.f86768e, null, MimeTypes.VIDEO_MP4, bArrDecode, strL, bArr, p394t4.i.b(bArrDecode));
        }
        if ("com.widevine".equals(str2)) {
            UUID uuid = C7048k.f86768e;
            int i10 = d0.f1720a;
            return new C7053p.b(uuid, DownloadRequest.TYPE_HLS, str.getBytes(StandardCharsets.UTF_8));
        }
        if ("com.microsoft.playready".equals(str2) && "1".equals(strK)) {
            String strL2 = l(str, pattern, map, cVar);
            byte[] bArrDecode2 = Base64.decode(strL2.substring(strL2.indexOf(44)), 0);
            UUID uuid2 = C7048k.f86769f;
            return new C7053p.b(uuid2, null, MimeTypes.VIDEO_MP4, p394t4.i.a(uuid2, bArrDecode2), null, null, null);
        }
        if (!"com.apple.streamingkeydelivery".equals(str2)) {
            return null;
        }
        return new C7053p.b(C7048k.f86770g, null, MimeTypes.VIDEO_MP4, null, l(str, pattern, map, cVar), bArr, null);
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
    public static d e(f fVar, d dVar, b bVar, Uri uri, c cVar) throws IOException {
        String str;
        String str2;
        LinkedHashMap linkedHashMap;
        ArrayList arrayList;
        C7053p c7053p;
        long j10;
        String str3;
        double d10;
        long j11;
        C7051n.a aVar;
        String str4;
        String str5;
        String str6;
        byte b10;
        long j12;
        String str7;
        String str8;
        d.a aVar2;
        String str9;
        String str10;
        String str11;
        String str12;
        byte b11;
        long j13;
        C7053p c7053p2;
        C7053p c7053pC;
        C7053p c7053p3;
        C7053p c7053pC2;
        int i10;
        E e10;
        fVar = fVar;
        dVar = dVar;
        String str13 = "POST";
        String str14 = "ONCE";
        String str15 = "PRE";
        String string = uri.toString();
        boolean z10 = fVar.f12130c;
        d.e eVar = dVar != null ? dVar.f12034y : null;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i11 = 0;
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        d.g gVar = new d.g(C.TIME_UNSET, false, C.TIME_UNSET, C.TIME_UNSET, false);
        TreeMap treeMap = new TreeMap();
        d.e eVar2 = eVar;
        String str16 = "";
        String strK = "";
        ArrayList arrayList6 = arrayList3;
        boolean zG = false;
        int i12 = 0;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = z10;
        long j14 = -9223372036854775807L;
        long j15 = -9223372036854775807L;
        long j16 = -9223372036854775807L;
        d.e eVar3 = eVar2;
        long j17 = -1;
        long j18 = 0;
        long j19 = 0;
        long jN = 0;
        long j20 = 0;
        long j21 = 0;
        long j22 = 0;
        long j23 = 0;
        long jLongValue = 0;
        d.c cVar2 = null;
        int i13 = 1;
        C7053p c7053pC3 = null;
        C7053p c7053p4 = null;
        String strL = null;
        String strK2 = null;
        HashMap map3 = map2;
        int i14 = 0;
        boolean z14 = false;
        int i15 = 0;
        boolean z15 = false;
        String str17 = null;
        while (bVar.a()) {
            linkedHashMap3 = linkedHashMap3;
            String strB = bVar.b();
            linkedHashMap2 = linkedHashMap2;
            if (strB.startsWith("#EXT")) {
                arrayList5.add(strB);
            }
            if (strB.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String strL2 = l(strB, w, map, cVar);
                if ("VOD".equals(strL2)) {
                    i14 = 1;
                } else if ("EVENT".equals(strL2)) {
                    i14 = 2;
                }
                linkedHashMap3 = linkedHashMap3;
            } else if (strB.equals("#EXT-X-I-FRAMES-ONLY")) {
                linkedHashMap3 = linkedHashMap3;
                linkedHashMap2 = linkedHashMap2;
                z11 = true;
            } else {
                if (strB.startsWith("#EXT-X-START")) {
                    arrayList5 = arrayList5;
                    double d11 = Double.parseDouble(l(strB, f12148J, Collections.EMPTY_MAP, cVar));
                    zG = g(cVar, strB, f12176g0);
                    str14 = str14;
                    str15 = str15;
                    j15 = (long) (d11 * 1000000.0d);
                } else {
                    String str18 = str14;
                    arrayList5 = arrayList5;
                    String str19 = str15;
                    if (strB.startsWith("#EXT-X-SERVER-CONTROL")) {
                        ArrayList arrayList7 = arrayList4;
                        double dH = h(strB, f12207x, -9.223372036854776E18d, cVar);
                        long j24 = dH == -9.223372036854776E18d ? -9223372036854775807L : (long) (dH * 1000000.0d);
                        boolean zG2 = g(cVar, strB, f12209y);
                        double dH2 = h(strB, f12131A, -9.223372036854776E18d, cVar);
                        long j25 = dH2 == -9.223372036854776E18d ? -9223372036854775807L : (long) (dH2 * 1000000.0d);
                        double dH3 = h(strB, f12133B, -9.223372036854776E18d, cVar);
                        d.g gVar2 = new d.g(j24, zG2, j25, dH3 == -9.223372036854776E18d ? -9223372036854775807L : (long) (dH3 * 1000000.0d), g(cVar, strB, f12135C));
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
                        if (strB.startsWith("#EXT-X-PART-INF")) {
                            j14 = (long) (Double.parseDouble(l(strB, f12202u, Collections.EMPTY_MAP, cVar)) * 1000000.0d);
                            str14 = str14;
                            arrayList4 = arrayList8;
                            str15 = str19;
                        } else {
                            boolean zStartsWith = strB.startsWith("#EXT-X-MAP");
                            Pattern pattern = f12150L;
                            Pattern pattern2 = f12156R;
                            if (zStartsWith) {
                                String strL3 = l(strB, pattern2, map, cVar);
                                String strK3 = k(strB, pattern, null, map, cVar);
                                if (strK3 != null) {
                                    int i16 = d0.f1720a;
                                    String[] strArrSplit = strK3.split("@", -1);
                                    j17 = Long.parseLong(strArrSplit[i11]);
                                    if (strArrSplit.length > 1) {
                                        j21 = Long.parseLong(strArrSplit[1]);
                                    }
                                }
                                long j26 = j17;
                                if (j26 == -1) {
                                    j21 = 0;
                                }
                                if (strL != null && strK2 == null) {
                                    throw B.b("The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.");
                                }
                                String str20 = strL;
                                d.e eVar4 = new d.e(strL3, j21, j26, str20, strK2);
                                strL = str20;
                                String str21 = strK2;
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
                                strK2 = str21;
                            } else {
                                arrayList4 = arrayList8;
                                strK2 = strK2;
                                str15 = str19;
                                string = string;
                                if (strB.startsWith("#EXT-X-TARGETDURATION")) {
                                    j16 = ((long) Integer.parseInt(l(strB, f12196r, Collections.EMPTY_MAP, cVar))) * 1000000;
                                } else if (strB.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                                    j20 = Long.parseLong(l(strB, f12137D, Collections.EMPTY_MAP, cVar));
                                    j18 = j20;
                                    strK2 = strK2;
                                    string = string;
                                } else if (strB.startsWith("#EXT-X-VERSION")) {
                                    i13 = Integer.parseInt(l(strB, f12204v, Collections.EMPTY_MAP, cVar));
                                } else {
                                    if (strB.startsWith("#EXT-X-DEFINE")) {
                                        String strK4 = k(strB, f12161W, null, map, cVar);
                                        String strK5 = k(strB, f12162X, null, map, cVar);
                                        if (strK4 != null) {
                                            n(strK4, map);
                                            map.put(strK4, l(strB, f12184k0, map, cVar));
                                        } else if (strK5 != null) {
                                            n(strK5, map);
                                            String queryParameter = uri.getQueryParameter(strK5);
                                            if (queryParameter == null) {
                                                throw B.b("QUERYPARAM \"" + strK5 + "\" not found in playlist URI");
                                            }
                                            map.put(strK5, queryParameter);
                                        } else {
                                            String strL4 = l(strB, f12185l0, map, cVar);
                                            n(strL4, map);
                                            String str22 = fVar.l.get(strL4);
                                            if (str22 != null) {
                                                map.put(strL4, str22);
                                            }
                                        }
                                    } else if (strB.startsWith("#EXTINF")) {
                                        jLongValue = new BigDecimal(l(strB, f12139E, Collections.EMPTY_MAP, cVar)).multiply(new BigDecimal(1000000L)).longValue();
                                        strK = k(strB, f12143G, str16, map, cVar);
                                    } else if (strB.startsWith("#EXT-X-BITRATE")) {
                                        Long.parseLong(l(strB, f12141F, Collections.EMPTY_MAP, cVar));
                                    } else {
                                        if (strB.startsWith("#EXT-X-SKIP")) {
                                            int i17 = Integer.parseInt(l(strB, f12211z, Collections.EMPTY_MAP, cVar));
                                            F3.m.y((dVar == null || !arrayList2.isEmpty()) ? i11 : 1);
                                            int i18 = d0.f1720a;
                                            int i19 = (int) (j18 - dVar.f12022k);
                                            int i20 = i17 + i19;
                                            if (i19 >= 0) {
                                                E e11 = dVar.f12028r;
                                                if (i20 <= e11.size()) {
                                                    long j27 = j22;
                                                    strK2 = strK2;
                                                    while (i19 < i20) {
                                                        d.e eVar5 = (d.e) e11.get(i19);
                                                        int i21 = i20;
                                                        if (j18 != dVar.f12022k) {
                                                            int i22 = (dVar.f12021j - i15) + eVar5.f12087d;
                                                            ArrayList arrayList9 = new ArrayList();
                                                            int i23 = i11;
                                                            long j28 = j27;
                                                            while (true) {
                                                                E e12 = eVar5.f12083y;
                                                                if (i23 < e12.size()) {
                                                                    d.c cVar3 = (d.c) e12.get(i23);
                                                                    arrayList9.add(new d.c(cVar3.f12084a, cVar3.f12085b, cVar3.f12086c, i22, j28, cVar3.f12089f, cVar3.f12090g, cVar3.f12091h, cVar3.f12092j, cVar3.f12093k, cVar3.l, cVar3.f12077x, cVar3.f12078y));
                                                                    j28 += cVar3.f12086c;
                                                                    i23++;
                                                                    e11 = e11;
                                                                    i19 = i19;
                                                                } else {
                                                                    i10 = i19;
                                                                    e10 = e11;
                                                                    eVar5 = new d.e(eVar5.f12084a, eVar5.f12085b, eVar5.f12082x, eVar5.f12086c, i22, j27, eVar5.f12089f, eVar5.f12090g, eVar5.f12091h, eVar5.f12092j, eVar5.f12093k, eVar5.l, arrayList9);
                                                                }
                                                            }
                                                        } else {
                                                            i10 = i19;
                                                            e10 = e11;
                                                        }
                                                        arrayList2.add(eVar5);
                                                        j27 += eVar5.f12086c;
                                                        long j29 = eVar5.f12093k;
                                                        if (j29 != -1) {
                                                            j21 = eVar5.f12092j + j29;
                                                        }
                                                        String str23 = eVar5.f12091h;
                                                        if (str23 == null || !str23.equals(Long.toHexString(j20))) {
                                                            strK2 = str23;
                                                        }
                                                        j20++;
                                                        i19 = i10 + 1;
                                                        i12 = eVar5.f12087d;
                                                        eVar3 = eVar5.f12085b;
                                                        c7053p4 = eVar5.f12089f;
                                                        strL = eVar5.f12090g;
                                                        i20 = i21;
                                                        e11 = e10;
                                                        j19 = j27;
                                                    }
                                                    fVar = fVar;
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
                                        if (strB.startsWith("#EXT-X-KEY")) {
                                            String strL5 = l(strB, f12153O, map, cVar);
                                            String strK6 = k(strB, f12154P, "identity", map, cVar);
                                            if ("NONE".equals(strL5)) {
                                                treeMap.clear();
                                                c7053p4 = null;
                                                strL = null;
                                                strK2 = null;
                                            } else {
                                                strK2 = k(strB, f12157S, null, map, cVar);
                                                if (!"identity".equals(strK6)) {
                                                    if (str17 == null) {
                                                        str17 = ("SAMPLE-AES-CENC".equals(strL5) || "SAMPLE-AES-CTR".equals(strL5)) ? C.CENC_TYPE_cenc : C.CENC_TYPE_cbcs;
                                                    }
                                                    C7053p.b bVarD = d(strB, strK6, map, cVar);
                                                    if (bVarD != null) {
                                                        treeMap.put(strK6, bVarD);
                                                        c7053p4 = null;
                                                    }
                                                    strL = null;
                                                } else if ("AES-128".equals(strL5)) {
                                                    strL = l(strB, pattern2, map, cVar);
                                                    strK2 = strK2;
                                                }
                                                strL = null;
                                            }
                                            fVar = fVar;
                                            arrayList4 = arrayList4;
                                            string = string;
                                        } else {
                                            if (strB.startsWith("#EXT-X-BYTERANGE")) {
                                                String strL6 = l(strB, f12149K, map, cVar);
                                                int i24 = d0.f1720a;
                                                String[] strArrSplit2 = strL6.split("@", -1);
                                                j17 = Long.parseLong(strArrSplit2[i11]);
                                                if (strArrSplit2.length > 1) {
                                                    j21 = Long.parseLong(strArrSplit2[1]);
                                                }
                                            } else if (strB.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                                                i15 = Integer.parseInt(strB.substring(strB.indexOf(58) + 1));
                                                fVar = fVar;
                                                z14 = true;
                                            } else if (strB.equals("#EXT-X-DISCONTINUITY")) {
                                                i12++;
                                            } else if (strB.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                                                if (jN == 0) {
                                                    jN = d0.N(d0.Q(strB.substring(strB.indexOf(58) + 1))) - j22;
                                                }
                                            } else if (strB.equals("#EXT-X-GAP")) {
                                                fVar = fVar;
                                                arrayList4 = arrayList4;
                                                str14 = str14;
                                                str15 = str15;
                                                linkedHashMap3 = linkedHashMap3;
                                                linkedHashMap2 = linkedHashMap2;
                                                arrayList5 = arrayList5;
                                                strK2 = strK2;
                                                string = string;
                                                z12 = true;
                                            } else if (strB.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                                                fVar = fVar;
                                                arrayList4 = arrayList4;
                                                str14 = str14;
                                                str15 = str15;
                                                linkedHashMap3 = linkedHashMap3;
                                                linkedHashMap2 = linkedHashMap2;
                                                arrayList5 = arrayList5;
                                                strK2 = strK2;
                                                string = string;
                                                z13 = true;
                                            } else if (strB.equals("#EXT-X-ENDLIST")) {
                                                fVar = fVar;
                                                arrayList4 = arrayList4;
                                                str14 = str14;
                                                str15 = str15;
                                                linkedHashMap3 = linkedHashMap3;
                                                linkedHashMap2 = linkedHashMap2;
                                                arrayList5 = arrayList5;
                                                strK2 = strK2;
                                                string = string;
                                                z15 = true;
                                            } else {
                                                if (strB.startsWith("#EXT-X-RENDITION-REPORT")) {
                                                    arrayList4.add(new d.C0113d(Uri.parse(V.c(string, l(strB, pattern2, map, cVar))), j(cVar, strB, f12145H), i(strB, f12147I, -1, cVar)));
                                                    arrayList4 = arrayList4;
                                                } else {
                                                    arrayList4 = arrayList4;
                                                    if (!strB.startsWith("#EXT-X-PRELOAD-HINT")) {
                                                        C7053p c7053p5 = c7053p4;
                                                        if (strB.startsWith("#EXT-X-PART")) {
                                                            String hexString = strL == null ? null : strK2 != null ? strK2 : Long.toHexString(j20);
                                                            String strL7 = l(strB, pattern2, map, cVar);
                                                            long j30 = (long) (Double.parseDouble(l(strB, f12198s, Collections.EMPTY_MAP, cVar)) * 1000000.0d);
                                                            boolean zG3 = g(cVar, strB, f12172e0) | (z13 && arrayList6.isEmpty());
                                                            boolean zG4 = g(cVar, strB, f12174f0);
                                                            String strK7 = k(strB, pattern, null, map, cVar);
                                                            if (strK7 != null) {
                                                                int i25 = d0.f1720a;
                                                                String[] strArrSplit3 = strK7.split("@", -1);
                                                                long j31 = Long.parseLong(strArrSplit3[0]);
                                                                if (strArrSplit3.length > 1) {
                                                                    j23 = Long.parseLong(strArrSplit3[1]);
                                                                }
                                                                j13 = j31;
                                                            } else {
                                                                j13 = -1;
                                                            }
                                                            long j32 = j13 == -1 ? 0L : j23;
                                                            if (c7053p5 != null || treeMap.isEmpty()) {
                                                                c7053p2 = c7053p5;
                                                                c7053pC = c7053pC3;
                                                            } else {
                                                                C7053p.b[] bVarArr = (C7053p.b[]) treeMap.values().toArray(new C7053p.b[0]);
                                                                c7053p5 = new C7053p(str17, true, bVarArr);
                                                                if (c7053pC3 == null) {
                                                                    c7053pC = c(str17, bVarArr);
                                                                    c7053p2 = c7053p5;
                                                                } else {
                                                                    c7053p2 = c7053p5;
                                                                    c7053pC = c7053pC3;
                                                                }
                                                            }
                                                            long j33 = j19;
                                                            d.c cVar4 = new d.c(strL7, eVar3, j30, i12, j33, c7053p2, strL, hexString, j32, j13, zG4, zG3, false);
                                                            ArrayList arrayList10 = arrayList6;
                                                            arrayList10.add(cVar4);
                                                            j19 = j33 + j30;
                                                            if (j13 != -1) {
                                                                j32 += j13;
                                                            }
                                                            j23 = j32;
                                                            arrayList6 = arrayList10;
                                                            c7053pC3 = c7053pC;
                                                            c7053p4 = c7053p2;
                                                            string = string;
                                                            i11 = 0;
                                                        } else {
                                                            string = string;
                                                            boolean zStartsWith2 = strB.startsWith("#EXT-X-DATERANGE");
                                                            Pattern pattern3 = f12201t0;
                                                            Pattern pattern4 = f12199s0;
                                                            Pattern pattern5 = f12200t;
                                                            Pattern pattern6 = f12195q0;
                                                            c7053p = c7053p5;
                                                            Pattern pattern7 = f12197r0;
                                                            treeMap = treeMap;
                                                            Pattern pattern8 = f12193p0;
                                                            Pattern pattern9 = f12189n0;
                                                            arrayList4 = arrayList4;
                                                            Pattern pattern10 = f12191o0;
                                                            ArrayList arrayList11 = arrayList2;
                                                            if (zStartsWith2 && k(strB, pattern10, str16, map, cVar).equals("com.apple.hls.interstitial")) {
                                                                String strL8 = l(strB, pattern9, map, cVar);
                                                                String strK8 = k(strB, f12203u0, null, map, cVar);
                                                                Uri uri2 = strK8 != null ? Uri.parse(strK8) : null;
                                                                String strK9 = k(strB, f12205v0, null, map, cVar);
                                                                Uri uri3 = strK9 != null ? Uri.parse(strK9) : null;
                                                                String strK10 = k(strB, pattern8, null, map, cVar);
                                                                long jN2 = strK10 != null ? d0.N(d0.Q(strK10)) : -9223372036854775807L;
                                                                String strK11 = k(strB, pattern7, null, map, cVar);
                                                                long jN3 = strK11 != null ? d0.N(d0.Q(strK11)) : -9223372036854775807L;
                                                                ArrayList arrayList12 = new ArrayList();
                                                                String strK12 = k(strB, pattern6, null, map, cVar);
                                                                if (strK12 != null) {
                                                                    int i26 = d0.f1720a;
                                                                    String[] strArrSplit4 = strK12.split(",", -1);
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
                                                                double dH4 = h(strB, pattern5, -1.0d, cVar);
                                                                if (dH4 >= 0.0d) {
                                                                    j12 = (long) (dH4 * 1000000.0d);
                                                                    d12 = -1.0d;
                                                                } else {
                                                                    j12 = -9223372036854775807L;
                                                                }
                                                                double dH5 = h(strB, pattern4, d12, cVar);
                                                                long j34 = dH5 >= 0.0d ? (long) (dH5 * 1000000.0d) : -9223372036854775807L;
                                                                boolean zG5 = g(cVar, strB, pattern3);
                                                                double dH6 = h(strB, f12206w0, Double.MIN_VALUE, cVar);
                                                                long j35 = dH6 != Double.MIN_VALUE ? (long) (dH6 * 1000000.0d) : -9223372036854775807L;
                                                                double dH7 = h(strB, f12208x0, -1.0d, cVar);
                                                                long j36 = dH7 >= 0.0d ? (long) (dH7 * 1000000.0d) : -9223372036854775807L;
                                                                ArrayList arrayList13 = new ArrayList();
                                                                String strK13 = k(strB, f12210y0, null, map, cVar);
                                                                if (strK13 != null) {
                                                                    int i29 = d0.f1720a;
                                                                    String[] strArrSplit5 = strK13.split(",", -1);
                                                                    int length2 = strArrSplit5.length;
                                                                    int i30 = 0;
                                                                    while (i30 < length2) {
                                                                        String strTrim2 = strArrSplit5[i30].trim();
                                                                        strTrim2.getClass();
                                                                        boolean z16 = zG5;
                                                                        if (strTrim2.equals("IN") || strTrim2.equals("OUT")) {
                                                                            arrayList13.add(strTrim2);
                                                                        }
                                                                        i30++;
                                                                        zG5 = z16;
                                                                    }
                                                                }
                                                                boolean z17 = zG5;
                                                                ArrayList arrayList14 = new ArrayList();
                                                                String strK14 = k(strB, f12212z0, null, map, cVar);
                                                                if (strK14 != null) {
                                                                    int i31 = d0.f1720a;
                                                                    for (String str27 : strK14.split(",", -1)) {
                                                                        String strTrim3 = str27.trim();
                                                                        strTrim3.getClass();
                                                                        if (strTrim3.equals("JUMP") || strTrim3.equals(FamilyViewModel.ICLOUD_VERIFICATIONTYPE_SKIP)) {
                                                                            arrayList14.add(strTrim3);
                                                                        }
                                                                    }
                                                                }
                                                                String strK15 = k(strB, f12132A0, null, map, cVar);
                                                                Boolean boolValueOf = strK15 != null ? Boolean.valueOf(!strK15.equals("NO")) : null;
                                                                String strK16 = k(strB, f12134B0, null, map, cVar);
                                                                if (strK16 != null) {
                                                                    str7 = "RANGE";
                                                                    if (!strK16.equals("RANGE")) {
                                                                        str7 = "POINT";
                                                                        if (!strK16.equals("POINT")) {
                                                                            str7 = null;
                                                                        }
                                                                    }
                                                                } else {
                                                                    str7 = null;
                                                                }
                                                                String strK17 = k(strB, f12136C0, null, map, cVar);
                                                                if (strK17 != null) {
                                                                    str8 = "PRIMARY";
                                                                    if (!strK17.equals("PRIMARY")) {
                                                                        str8 = "HIGHLIGHT";
                                                                        if (!strK17.equals("HIGHLIGHT")) {
                                                                            str8 = null;
                                                                        }
                                                                    }
                                                                } else {
                                                                    str8 = null;
                                                                }
                                                                String str28 = str8;
                                                                double dH8 = h(strB, f12138D0, -1.0d, cVar);
                                                                long j37 = dH8 >= 0.0d ? (long) (dH8 * 1000000.0d) : -9223372036854775807L;
                                                                double dH9 = h(strB, f12140E0, -1.0d, cVar);
                                                                long j38 = dH9 >= 0.0d ? (long) (dH9 * 1000000.0d) : -9223372036854775807L;
                                                                String strK18 = k(strB, f12142F0, null, map, cVar);
                                                                ArrayList arrayList15 = new ArrayList();
                                                                String strSubstring = strB.substring(17);
                                                                Matcher matcherA = c.a(cVar, strSubstring, f12146H0);
                                                                while (matcherA.find()) {
                                                                    Matcher matcher = matcherA;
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
                                                                            strK18 = strK18;
                                                                            str7 = str7;
                                                                            break;
                                                                        default:
                                                                            String strC = F.c(1, 0, strGroup);
                                                                            String strD = A.c.d(strC, "=");
                                                                            int length3 = strD.length() + strSubstring.indexOf(strD);
                                                                            String strSubstring2 = strSubstring.substring(length3, (strSubstring.length() == length3 + 1 ? 1 : 2) + length3);
                                                                            if (strSubstring2.startsWith("\"")) {
                                                                                aVar2 = new d.a(strC, l(strSubstring, Pattern.compile(strC + "=\"([^\"]*+)\""), map, cVar), 0);
                                                                            } else if (strSubstring2.equals("0x") || strSubstring2.equals("0X")) {
                                                                                aVar2 = new d.a(strC, l(strSubstring, Pattern.compile(strC + "=(0[xX][A-F0-9]+)"), map, cVar), 1);
                                                                            } else {
                                                                                aVar2 = new d.a(strC, Double.parseDouble(l(strSubstring, Pattern.compile(strC + "=([\\d\\.]+)\\b"), Collections.EMPTY_MAP, cVar)));
                                                                            }
                                                                            arrayList15.add(aVar2);
                                                                            break;
                                                                    }
                                                                    str7 = str7;
                                                                    matcherA = matcher;
                                                                    strK18 = strK18;
                                                                    str26 = str29;
                                                                    str25 = str25;
                                                                    str13 = str13;
                                                                }
                                                                String str30 = str13;
                                                                String str31 = strK18;
                                                                String str32 = str25;
                                                                String str33 = str26;
                                                                String str34 = str7;
                                                                d.b.a aVar3 = linkedHashMap2.containsKey(strL8) ? (d.b.a) linkedHashMap2.get(strL8) : new d.b.a(strL8);
                                                                if (uri2 == null) {
                                                                    aVar3.getClass();
                                                                } else {
                                                                    Uri uri5 = aVar3.f12060c;
                                                                    if (uri5 != null) {
                                                                        F3.m.r(uri5.equals(uri2), "Can't change assetUri from %s to %s", aVar3.f12060c, uri2);
                                                                    }
                                                                    aVar3.f12060c = uri2;
                                                                }
                                                                if (uri4 != null) {
                                                                    Uri uri6 = aVar3.f12061d;
                                                                    if (uri6 != null) {
                                                                        F3.m.r(uri6.equals(uri4), "Can't change assetListUri from %s to %s", aVar3.f12061d, uri4);
                                                                    }
                                                                    aVar3.f12061d = uri4;
                                                                }
                                                                if (jN2 != C.TIME_UNSET) {
                                                                    long j39 = aVar3.f12062e;
                                                                    if (j39 != C.TIME_UNSET) {
                                                                        F3.m.p(j39 == jN2, "Can't change startDateUnixUs from %s to %s", j39, jN2);
                                                                    }
                                                                    aVar3.f12062e = jN2;
                                                                }
                                                                if (jN3 != C.TIME_UNSET) {
                                                                    long j40 = aVar3.f12063f;
                                                                    if (j40 != C.TIME_UNSET) {
                                                                        F3.m.p(j40 == jN3, "Can't change endDateUnixUs from %s to %s", j40, jN3);
                                                                    }
                                                                    aVar3.f12063f = jN3;
                                                                }
                                                                if (j12 != C.TIME_UNSET) {
                                                                    long j41 = aVar3.f12064g;
                                                                    if (j41 != C.TIME_UNSET) {
                                                                        F3.m.p(j41 == j12, "Can't change durationUs from %s to %s", j41, j12);
                                                                    }
                                                                    aVar3.f12064g = j12;
                                                                }
                                                                if (j34 != C.TIME_UNSET) {
                                                                    long j42 = aVar3.f12065h;
                                                                    if (j42 != C.TIME_UNSET) {
                                                                        F3.m.p(j42 == j34, "Can't change plannedDurationUs from %s to %s", j42, j34);
                                                                    }
                                                                    aVar3.f12065h = j34;
                                                                }
                                                                if (!arrayList12.isEmpty()) {
                                                                    if (!aVar3.f12066i.isEmpty()) {
                                                                        F3.m.m("Can't change cue from " + String.join(", ", aVar3.f12066i) + " to " + String.join(", ", arrayList12), aVar3.f12066i.equals(arrayList12));
                                                                    }
                                                                    aVar3.f12066i = arrayList12;
                                                                }
                                                                if (z17) {
                                                                    aVar3.f12067j = true;
                                                                }
                                                                if (j35 == C.TIME_UNSET) {
                                                                    aVar3.getClass();
                                                                } else {
                                                                    long j43 = aVar3.f12068k;
                                                                    if (j43 != C.TIME_UNSET) {
                                                                        F3.m.p(j43 == j35, "Can't change resumeOffsetUs from %s to %s", j43, j35);
                                                                    }
                                                                    aVar3.f12068k = j35;
                                                                }
                                                                if (j36 != C.TIME_UNSET) {
                                                                    long j44 = aVar3.l;
                                                                    if (j44 != C.TIME_UNSET) {
                                                                        F3.m.p(j44 == j36, "Can't change playoutLimitUs from %s to %s", j44, j36);
                                                                    }
                                                                    aVar3.l = j36;
                                                                }
                                                                if (!arrayList13.isEmpty()) {
                                                                    if (!aVar3.f12069m.isEmpty()) {
                                                                        F3.m.m("Can't change snapTypes from " + String.join(", ", aVar3.f12069m) + " to " + String.join(", ", arrayList13), aVar3.f12069m.equals(arrayList13));
                                                                    }
                                                                    aVar3.f12069m = arrayList13;
                                                                }
                                                                if (!arrayList14.isEmpty()) {
                                                                    if (!aVar3.f12070n.isEmpty()) {
                                                                        F3.m.m("Can't change restrictions from " + String.join(", ", aVar3.f12070n) + " to " + String.join(", ", arrayList14), aVar3.f12070n.equals(arrayList14));
                                                                    }
                                                                    aVar3.f12070n = arrayList14;
                                                                }
                                                                if (!arrayList15.isEmpty()) {
                                                                    int i32 = 0;
                                                                    while (i32 < arrayList15.size()) {
                                                                        d.a aVar4 = (d.a) arrayList15.get(i32);
                                                                        String str35 = aVar4.f12035a;
                                                                        HashMap map4 = aVar3.f12059b;
                                                                        d.a aVar5 = (d.a) map4.get(str35);
                                                                        if (aVar5 != null) {
                                                                            boolean zEquals = aVar5.equals(aVar4);
                                                                            Object[] objArr = {str35, aVar5.f12038d, Double.valueOf(aVar5.f12037c), aVar4.f12038d, Double.valueOf(aVar4.f12037c)};
                                                                            if (!zEquals) {
                                                                                throw new IllegalArgumentException(Bd.c.k("Can't change %s from %s %s to %s %s", objArr));
                                                                            }
                                                                        }
                                                                        map4.put(str35, aVar4);
                                                                        i32++;
                                                                        arrayList15 = arrayList15;
                                                                    }
                                                                }
                                                                if (boolValueOf != null) {
                                                                    Boolean bool = aVar3.f12071o;
                                                                    if (bool != null) {
                                                                        F3.m.r(bool.equals(boolValueOf), "Can't change contentMayVary from %s to %s", aVar3.f12071o, boolValueOf);
                                                                    }
                                                                    aVar3.f12071o = boolValueOf;
                                                                }
                                                                if (str34 != null) {
                                                                    String str36 = aVar3.f12072p;
                                                                    if (str36 != null) {
                                                                        F3.m.r(str36.equals(str34), "Can't change timelineOccupies from %s to %s", aVar3.f12072p, str34);
                                                                    }
                                                                    aVar3.f12072p = str34;
                                                                }
                                                                if (str28 != null) {
                                                                    String str37 = aVar3.f12073q;
                                                                    if (str37 != null) {
                                                                        F3.m.r(str37.equals(str28), "Can't change timelineStyle from %s to %s", aVar3.f12073q, str28);
                                                                    }
                                                                    aVar3.f12073q = str28;
                                                                }
                                                                if (j37 != C.TIME_UNSET) {
                                                                    long j45 = aVar3.f12074r;
                                                                    if (j45 != C.TIME_UNSET) {
                                                                        F3.m.p(j45 == j37, "Can't change skipControlOffsetUs from %s to %s", j45, j37);
                                                                    }
                                                                    aVar3.f12074r = j37;
                                                                }
                                                                if (j38 != C.TIME_UNSET) {
                                                                    long j46 = aVar3.f12075s;
                                                                    if (j46 != C.TIME_UNSET) {
                                                                        F3.m.p(j46 == j38, "Can't change skipControlDurationUs from %s to %s", j46, j38);
                                                                    }
                                                                    aVar3.f12075s = j38;
                                                                }
                                                                if (str31 != null) {
                                                                    String str38 = aVar3.f12076t;
                                                                    if (str38 != null) {
                                                                        F3.m.r(str38.equals(str31), "Can't change skipControlLabelId from %s to %s", aVar3.f12076t, str31);
                                                                    }
                                                                    aVar3.f12076t = str31;
                                                                }
                                                                linkedHashMap2.put(strL8, aVar3);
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
                                                                if (strB.startsWith("#EXT-X-DATERANGE")) {
                                                                    String strL9 = l(strB, pattern9, map, cVar);
                                                                    String strK19 = k(strB, pattern10, null, map, cVar);
                                                                    String strK20 = k(strB, pattern8, null, map, cVar);
                                                                    long jN4 = strK20 != null ? d0.N(d0.Q(strK20)) : -9223372036854775807L;
                                                                    String strK21 = k(strB, pattern7, null, map, cVar);
                                                                    long jN5 = strK21 != null ? d0.N(d0.Q(strK21)) : -9223372036854775807L;
                                                                    double dH10 = h(strB, pattern5, -1.0d, cVar);
                                                                    if (dH10 >= 0.0d) {
                                                                        j11 = (long) (dH10 * 1000000.0d);
                                                                        d10 = -1.0d;
                                                                    } else {
                                                                        d10 = -1.0d;
                                                                        j11 = -9223372036854775807L;
                                                                    }
                                                                    double dH11 = h(strB, pattern4, d10, cVar);
                                                                    long j47 = dH11 >= 0.0d ? (long) (dH11 * 1000000.0d) : -9223372036854775807L;
                                                                    boolean zG6 = g(cVar, strB, pattern3);
                                                                    ArrayList arrayList16 = new ArrayList();
                                                                    String strK22 = k(strB, pattern6, null, map, cVar);
                                                                    if (strK22 != null) {
                                                                        String[] strArrY = d0.Y(strK22);
                                                                        int length4 = strArrY.length;
                                                                        int i33 = 0;
                                                                        while (i33 < length4) {
                                                                            String strTrim4 = strArrY[i33].trim();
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
                                                                    if (linkedHashMap.containsKey(strL9)) {
                                                                        aVar = (C7051n.a) linkedHashMap.get(strL9);
                                                                        aVar.getClass();
                                                                    } else {
                                                                        aVar = new C7051n.a(strL9);
                                                                    }
                                                                    if (strK19 != null) {
                                                                        aVar.f86800b = strK19;
                                                                    }
                                                                    long j48 = jN4;
                                                                    if (j48 != C.TIME_UNSET) {
                                                                        aVar.f86801c = j48;
                                                                    }
                                                                    if (jN5 != C.TIME_UNSET) {
                                                                        aVar.f86802d = jN5;
                                                                    }
                                                                    if (j11 != C.TIME_UNSET) {
                                                                        aVar.f86803e = j11;
                                                                    }
                                                                    if (j47 != C.TIME_UNSET) {
                                                                        aVar.f86804f = j47;
                                                                    }
                                                                    if (!arrayList16.isEmpty()) {
                                                                        aVar.f86805g = arrayList16;
                                                                    }
                                                                    if (zG6) {
                                                                        aVar.f86806h = true;
                                                                    }
                                                                    linkedHashMap.put(strL9, aVar);
                                                                    str15 = str43;
                                                                } else {
                                                                    linkedHashMap2 = linkedHashMap2;
                                                                    linkedHashMap = linkedHashMap3;
                                                                    str15 = str42;
                                                                    str14 = str41;
                                                                    str13 = str39;
                                                                    if (!strB.startsWith("#")) {
                                                                        String hexString2 = strL == null ? null : strK2 != null ? strK2 : Long.toHexString(j20);
                                                                        j20++;
                                                                        String strM = m(strB, map, cVar);
                                                                        map3 = map3;
                                                                        d.e eVar6 = (d.e) map3.get(strM);
                                                                        if (j17 == -1) {
                                                                            j10 = 0;
                                                                        } else {
                                                                            if (z11 && eVar3 == null && eVar6 == null) {
                                                                                eVar6 = new d.e(strM, 0L, j21, null, null);
                                                                                map3.put(strM, eVar6);
                                                                            }
                                                                            j10 = j21;
                                                                        }
                                                                        if (c7053p != null || treeMap.isEmpty()) {
                                                                            str3 = str40;
                                                                            c7053p4 = c7053p;
                                                                        } else {
                                                                            C7053p.b[] bVarArr2 = (C7053p.b[]) treeMap.values().toArray(new C7053p.b[0]);
                                                                            str3 = str40;
                                                                            C7053p c7053p6 = new C7053p(str3, true, bVarArr2);
                                                                            if (c7053pC3 == null) {
                                                                                c7053pC3 = c(str3, bVarArr2);
                                                                            }
                                                                            c7053p4 = c7053p6;
                                                                        }
                                                                        if (jLongValue == C.TIME_UNSET) {
                                                                            j21 = j10;
                                                                            arrayList2 = arrayList11;
                                                                            str16 = str;
                                                                            i11 = 0;
                                                                        } else {
                                                                            String str44 = strL;
                                                                            int i34 = i12;
                                                                            long j49 = j17;
                                                                            long j50 = j22;
                                                                            long j51 = jLongValue;
                                                                            d.e eVar7 = new d.e(strM, eVar3 != null ? eVar3 : eVar6, strK, j51, i34, j50, c7053p4, str44, hexString2, j10, j49, z12, arrayList6);
                                                                            i12 = i34;
                                                                            strL = str44;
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
                                                                            strK = str16;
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
                                                            strK = strK;
                                                            c7053p4 = c7053p;
                                                            j22 = j22;
                                                            z12 = z12;
                                                            arrayList5 = arrayList5;
                                                            strK2 = strK2;
                                                            string = string;
                                                            treeMap = treeMap;
                                                            arrayList4 = arrayList4;
                                                            str16 = str;
                                                            i11 = 0;
                                                            str17 = str2;
                                                            j17 = j17;
                                                            linkedHashMap3 = linkedHashMap;
                                                        }
                                                    } else if (cVar2 == null && "PART".equals(l(strB, f12159U, map, cVar))) {
                                                        C7053p c7053p7 = c7053p4;
                                                        String strL10 = l(strB, pattern2, map, cVar);
                                                        long j52 = j(cVar, strB, f12151M);
                                                        long j53 = j(cVar, strB, f12152N);
                                                        String hexString3 = strL == null ? null : strK2 != null ? strK2 : Long.toHexString(j20);
                                                        if (c7053p7 != null || treeMap.isEmpty()) {
                                                            c7053p3 = c7053p7;
                                                            c7053pC2 = c7053pC3;
                                                        } else {
                                                            C7053p.b[] bVarArr3 = (C7053p.b[]) treeMap.values().toArray(new C7053p.b[i11]);
                                                            c7053p7 = new C7053p(str17, true, bVarArr3);
                                                            if (c7053pC3 == null) {
                                                                c7053pC2 = c(str17, bVarArr3);
                                                                c7053p3 = c7053p7;
                                                            } else {
                                                                c7053p3 = c7053p7;
                                                                c7053pC2 = c7053pC3;
                                                            }
                                                        }
                                                        if (j52 == -1 || j53 != -1) {
                                                            long j54 = j19;
                                                            j19 = j54;
                                                            cVar2 = new d.c(strL10, eVar3, 0L, i12, j54, c7053p3, strL, hexString3, j52 != -1 ? j52 : 0L, j53, false, false, true);
                                                        }
                                                        c7053pC3 = c7053pC2;
                                                        string = string;
                                                        c7053p4 = c7053p3;
                                                        i11 = 0;
                                                    } else {
                                                        arrayList4 = arrayList4;
                                                        string = string;
                                                    }
                                                    fVar = fVar;
                                                }
                                                treeMap = treeMap;
                                                str = str16;
                                                str2 = str17;
                                                c7053p = c7053p4;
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
                                                strK = strK;
                                                c7053p4 = c7053p;
                                                j22 = j22;
                                                z12 = z12;
                                                arrayList5 = arrayList5;
                                                strK2 = strK2;
                                                string = string;
                                                treeMap = treeMap;
                                                arrayList4 = arrayList4;
                                                str16 = str;
                                                i11 = 0;
                                                str17 = str2;
                                                j17 = j17;
                                                linkedHashMap3 = linkedHashMap;
                                            }
                                            fVar = fVar;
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
                                    c7053p = c7053p4;
                                    arrayList6 = arrayList6;
                                    arrayList2 = arrayList;
                                    map3 = map3;
                                    str15 = str15;
                                    str13 = str13;
                                    str14 = str14;
                                    strK = strK;
                                    c7053p4 = c7053p;
                                    j22 = j22;
                                    z12 = z12;
                                    arrayList5 = arrayList5;
                                    strK2 = strK2;
                                    string = string;
                                    treeMap = treeMap;
                                    arrayList4 = arrayList4;
                                    str16 = str;
                                    i11 = 0;
                                    str17 = str2;
                                    j17 = j17;
                                    linkedHashMap3 = linkedHashMap;
                                }
                                strK2 = strK2;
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
            d.C0113d c0113d = (d.C0113d) arrayList21.get(i35);
            long size = c0113d.f12080b;
            if (size == -1) {
                size = (j18 + ((long) arrayList17.size())) - (arrayList20.isEmpty() ? 1L : 0L);
            }
            int size2 = c0113d.f12081c;
            if (size2 == -1 && j14 != C.TIME_UNSET) {
                size2 = (arrayList20.isEmpty() ? ((d.e) M.d(arrayList17)).f12083y : arrayList20).size() - 1;
            }
            Uri uri7 = c0113d.f12079a;
            map5.put(uri7, new d.C0113d(uri7, size, size2));
            i35++;
            arrayList18 = arrayList21;
        }
        if (cVar2 != null) {
            arrayList20.add(cVar2);
        }
        ArrayList arrayList22 = new ArrayList();
        Iterator it = linkedHashMap4.values().iterator();
        while (it.hasNext()) {
            d.b bVarA = ((d.b.a) it.next()).a();
            if (bVarA != null) {
                arrayList22.add(bVarA);
            }
        }
        ArrayList arrayList23 = new ArrayList();
        for (C7051n.a aVar6 : linkedHashMap5.values()) {
            C7051n c7051n = aVar6.f86801c == C.TIME_UNSET ? null : new C7051n(aVar6);
            if (c7051n != null) {
                arrayList23.add(c7051n);
            }
        }
        if (jN == 0 && dVar != null && dVar.f12026p) {
            jN = dVar.f12019h;
        }
        return new d(i14, uri.toString(), arrayList19, j15, zG, jN, z14, i15, j18, i13, j16, j14, z13, z15, jN != 0, c7053pC3, arrayList17, arrayList20, gVar, map5, arrayList22, arrayList23, eVar3);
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
    public static f f(b bVar, Uri uri, c cVar) throws IOException {
        String str;
        int i10;
        int i11;
        ArrayList arrayList;
        Pattern pattern;
        String str2;
        f.c cVar2;
        String strD;
        int i12;
        String str3;
        f.c cVar3;
        String strD2;
        HashSet hashSet;
        f.c cVar4;
        ArrayList arrayList2;
        int i13;
        String str4;
        String str5;
        String strU;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        C7049l c7049l;
        String[] strArrZ;
        StringBuilder sb2;
        int length;
        int i19;
        String string;
        String str6;
        C7049l c7049l2;
        String strK;
        int i20;
        int i21;
        String strK2;
        float f10;
        String strK3;
        Uri uriD;
        String queryParameter;
        boolean z10;
        HashMap map;
        ArrayList arrayList3;
        c cVar5 = cVar;
        C1005x.b("parseMultivariantPlaylist() IN");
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
        long j10 = C.TIME_UNSET;
        boolean z11 = zEqualsIgnoreCase;
        boolean z12 = false;
        boolean zContains = false;
        int i22 = 3;
        while (true) {
            boolean zA = bVar.a();
            String str7 = "cdn";
            ArrayList arrayList13 = arrayList7;
            String str8 = "/";
            ArrayList arrayList14 = arrayList8;
            Pattern pattern2 = f12160V;
            ArrayList arrayList15 = arrayList6;
            Pattern pattern3 = f12161W;
            ArrayList arrayList16 = arrayList5;
            Pattern pattern4 = f12156R;
            HashMap map4 = map2;
            String str9 = ",";
            if (!zA) {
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
                    f.c cVar6 = (f.c) arrayList4.get(i23);
                    if (hashSet4.add(cVar6.f12119a)) {
                        r rVar = cVar6.f12120b;
                        F3.m.y(rVar.l == null);
                        ArrayList arrayList22 = (ArrayList) map5.get(cVar6.f12119a);
                        arrayList22.getClass();
                        z zVar = new z(new n(null, null, arrayList22));
                        r.a aVarA = rVar.a();
                        aVarA.f86957k = zVar;
                        arrayList21.add(new f.c(cVar6.f12119a, new r(aVarA), cVar6.f12121c, cVar6.f12122d, cVar6.f12123e, cVar6.f12124f, cVar6.f12125g, cVar6.f12126h, cVar6.f12127i));
                    }
                    i23++;
                    hashSet4 = hashSet4;
                    map5 = map5;
                }
                ArrayList arrayList23 = null;
                int i24 = 0;
                r rVar2 = null;
                while (i24 < arrayList18.size()) {
                    ArrayList arrayList24 = arrayList18;
                    String str10 = (String) arrayList24.get(i24);
                    ArrayList arrayList25 = arrayList21;
                    String strL = l(str10, f12163Y, map3, cVar5);
                    ArrayList arrayList26 = arrayList23;
                    String strL2 = l(str10, pattern3, map3, cVar5);
                    Pattern pattern5 = pattern3;
                    r rVar3 = rVar2;
                    String strK4 = k(str10, f12194q, null, map3, cVar5);
                    r.a aVar = new r.a();
                    String str11 = str8;
                    aVar.f86947a = C1334e.a(strL, ":", strL2);
                    aVar.f86948b = strL2;
                    aVar.f86958m = A.n(MimeTypes.APPLICATION_M3U8);
                    boolean zG = g(cVar5, str10, f12168c0);
                    ?? r36 = zG;
                    if (g(cVar5, str10, f12170d0)) {
                        r36 = (zG ? 1 : 0) | 2;
                    }
                    aVar.f86951e = g(cVar5, str10, f12166b0) ? r36 | 4 : r36;
                    String strK5 = k(str10, f12164Z, null, map3, cVar5);
                    if (TextUtils.isEmpty(strK5)) {
                        str = str9;
                        i10 = 0;
                    } else {
                        int i25 = d0.f1720a;
                        String[] strArrSplit = strK5.split(str9, -1);
                        int i26 = d0.m(strArrSplit, "public.accessibility.describes-video") ? 512 : 0;
                        str = str9;
                        if (d0.m(strArrSplit, "public.accessibility.transcribes-spoken-dialog")) {
                            i26 |= 4096;
                        }
                        if (d0.m(strArrSplit, "public.accessibility.describes-music-and-sound")) {
                            i26 |= 1024;
                        }
                        if (d0.m(strArrSplit, "public.easy-to-read")) {
                            i26 |= C.ROLE_FLAG_EASY_TO_READ;
                        }
                        if (d0.m(strArrSplit, "public.original-content")) {
                            i26 |= C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i10 = d0.m(strArrSplit, "com.apple.amp.appletv.home-team-radio") ? 131072 | i26 : i26;
                        if (d0.m(strArrSplit, "com.apple.amp.appletv.away-team-radio")) {
                            i10 |= 262144;
                        }
                    }
                    aVar.f86952f = i10;
                    aVar.f86950d = k(str10, pattern2, null, map3, cVar5);
                    String strK6 = k(str10, pattern4, null, map3, cVar5);
                    Uri uriD2 = strK6 == null ? null : V.d(string2, strK6);
                    aVar.f86945T = uriD2 != null ? uriD2.getQueryParameter(str7) : null;
                    String str12 = str7;
                    String str13 = string2;
                    z zVar2 = new z(new n(strL, strL2, Collections.EMPTY_LIST));
                    String strL3 = l(str10, f12158T, map3, cVar5);
                    switch (strL3.hashCode()) {
                        case -959297733:
                            if (!strL3.equals("SUBTITLES")) {
                                i11 = -1;
                            } else {
                                i11 = 0;
                            }
                            break;
                        case -333210994:
                            if (!strL3.equals("CLOSED-CAPTIONS")) {
                                i11 = -1;
                            } else {
                                i11 = 1;
                            }
                            break;
                        case 62628790:
                            if (!strL3.equals("AUDIO")) {
                                i11 = -1;
                            } else {
                                i11 = 2;
                            }
                            break;
                        case 81665115:
                            if (!strL3.equals("VIDEO")) {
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
                                    cVar2 = (f.c) arrayList4.get(i27);
                                    int i28 = i27;
                                    if (!strL.equals(cVar2.f12124f)) {
                                        i27 = i28 + 1;
                                    }
                                } else {
                                    cVar2 = null;
                                }
                            }
                            if (cVar2 != null) {
                                i22 = i22;
                                String strU2 = d0.u(cVar2.f12120b.f86912k, i22);
                                aVar.f86956j = strU2;
                                strD = A.d(strU2);
                            } else {
                                i22 = i22;
                                strD = null;
                            }
                            if (strD == null) {
                                strD = MimeTypes.TEXT_VTT;
                            }
                            aVar.f86959n = A.n(strD);
                            aVar.f86957k = zVar2;
                            if (uriD2 != null) {
                                f.a aVar2 = new f.a(uriD2, new r(aVar), strL2, strK4);
                                arrayList13 = arrayList13;
                                arrayList13.add(aVar2);
                            } else {
                                arrayList13 = arrayList13;
                                C1005x.g("EXT-X-MEDIA tag with missing mandatory URI attribute: skipping");
                            }
                            rVar2 = rVar3;
                            break;
                        case 1:
                            arrayList = arrayList15;
                            HashSet hashSet5 = hashSet3;
                            pattern = pattern4;
                            str2 = str11;
                            String strL4 = l(str10, f12165a0, map3, cVar5);
                            if (strL4.startsWith("CC")) {
                                i12 = Integer.parseInt(strL4.substring(2));
                                str3 = MimeTypes.APPLICATION_CEA608;
                            } else {
                                i12 = Integer.parseInt(strL4.substring(7));
                                str3 = MimeTypes.APPLICATION_CEA708;
                            }
                            ArrayList arrayList27 = arrayList26 == null ? new ArrayList() : arrayList26;
                            aVar.f86952f = 64;
                            aVar.f86959n = A.n(str3);
                            aVar.f86936K = i12;
                            arrayList27.add(new r(aVar));
                            arrayList14 = arrayList14;
                            arrayList14.add(new f.a(null, new r(aVar), strL2, strK4));
                            hashSet3 = hashSet5;
                            arrayList26 = arrayList27;
                            rVar2 = rVar3;
                            break;
                        case 2:
                            int i29 = 0;
                            while (true) {
                                if (i29 < arrayList4.size()) {
                                    f.c cVar7 = (f.c) arrayList4.get(i29);
                                    pattern = pattern4;
                                    if (strL.equals(cVar7.f12123e)) {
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
                                r rVar4 = cVar3.f12120b;
                                String strU3 = d0.u(rVar4.f86912k, 1);
                                aVar.f86956j = strU3;
                                strD2 = A.d(strU3);
                                aVar.f86954h = rVar4.f86909h;
                            } else {
                                strD2 = null;
                            }
                            String strK7 = k(str10, f12179i, null, map3, cVar5);
                            if (strK7 != null) {
                                int i30 = d0.f1720a;
                                str2 = str11;
                                aVar.f86931F = Integer.parseInt(strK7.split(str2, 2)[0]);
                                if (MimeTypes.AUDIO_E_AC3.equals(strD2) && strK7.endsWith("/JOC")) {
                                    aVar.f86956j = AudioCodec.AUDIO_CODEC_EAC3_JOC;
                                    strD2 = MimeTypes.AUDIO_E_AC3_JOC;
                                }
                            } else {
                                str2 = str11;
                            }
                            aVar.f86959n = A.n(strD2);
                            if (uriD2 == null) {
                                arrayList = arrayList15;
                                hashSet = hashSet3;
                                if (cVar3 != null) {
                                    rVar2 = new r(aVar);
                                    hashSet3 = hashSet;
                                    arrayList14 = arrayList14;
                                }
                            } else {
                                hashSet = hashSet3;
                                if (hashSet.contains(strL)) {
                                    aVar.f86957k = zVar2;
                                    arrayList = arrayList15;
                                    arrayList.add(new f.a(uriD2, new r(aVar), strL2, strK4));
                                } else {
                                    hashSet3 = hashSet;
                                    arrayList = arrayList15;
                                }
                                rVar2 = rVar3;
                            }
                            hashSet3 = hashSet;
                            rVar2 = rVar3;
                            break;
                        case 3:
                            int i31 = 0;
                            while (true) {
                                if (i31 < arrayList4.size()) {
                                    cVar4 = (f.c) arrayList4.get(i31);
                                    if (!strL.equals(cVar4.f12122d)) {
                                        i31++;
                                    }
                                } else {
                                    cVar4 = null;
                                }
                            }
                            if (cVar4 != null) {
                                r rVar5 = cVar4.f12120b;
                                String strU4 = d0.u(rVar5.f86912k, 2);
                                aVar.f86956j = strU4;
                                aVar.f86959n = A.n(A.d(strU4));
                                aVar.f86966u = rVar5.f86922v;
                                aVar.f86967v = rVar5.w;
                                aVar.f86969y = rVar5.f86925z;
                            }
                            if (uriD2 != null) {
                                aVar.f86957k = zVar2;
                                arrayList16.add(new f.a(uriD2, new r(aVar), strL2, strK4));
                                break;
                            }
                        default:
                            pattern = pattern4;
                            arrayList = arrayList15;
                            str2 = str11;
                            rVar2 = rVar3;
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
                r rVar6 = rVar2;
                ArrayList arrayList30 = arrayList13;
                ArrayList arrayList31 = arrayList14;
                ArrayList arrayList32 = arrayList15;
                List list = zContains ? Collections.EMPTY_LIST : arrayList29;
                C1005x.b("parseMultivariantPlaylist() OUT");
                return new f(uri.toString(), arrayList20, arrayList28, arrayList16, arrayList32, arrayList30, arrayList31, rVar6, list, z12, map3, arrayList19, arrayList17, j10);
            }
            ArrayList arrayList33 = arrayList4;
            String strB = bVar.b();
            boolean z13 = z11;
            if (strB.startsWith("#EXT")) {
                arrayList11.add(strB);
            }
            boolean zStartsWith = strB.startsWith("#EXT-X-I-FRAME-STREAM-INF");
            boolean zStartsWith2 = strB.startsWith("#EXT-X-DEFINE");
            Pattern pattern6 = f12184k0;
            if (zStartsWith2) {
                arrayList2 = arrayList11;
                String strK8 = k(strB, pattern3, null, map3, cVar5);
                if (strK8 != null) {
                    n(strK8, map3);
                    map3.put(strK8, l(strB, pattern6, map3, cVar5));
                } else {
                    String strL5 = l(strB, f12162X, map3, cVar5);
                    n(strL5, map3);
                    String queryParameter2 = uri.getQueryParameter(strL5);
                    if (queryParameter2 == null) {
                        throw B.b("QUERYPARAM \"" + strL5 + "\" not found in playlist URI");
                    }
                    map3.put(strL5, queryParameter2);
                }
            } else {
                arrayList2 = arrayList11;
                if (strB.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                    arrayList12 = arrayList12;
                    arrayList4 = arrayList33;
                    map = map4;
                    z10 = z13;
                    z12 = true;
                } else if (strB.startsWith("#EXT-X-MEDIA")) {
                    arrayList9.add(strB);
                } else if (strB.startsWith("#EXT-X-START")) {
                    j10 = (long) (Double.parseDouble(l(strB, f12148J, Collections.EMPTY_MAP, cVar5)) * 1000000.0d);
                    arrayList4 = arrayList33;
                    map = map4;
                    z10 = z13;
                } else if (strB.startsWith("#EXT-X-SESSION-KEY")) {
                    C7053p.b bVarD = d(strB, k(strB, f12154P, "identity", map3, cVar5), map3, cVar5);
                    if (bVarD != null) {
                        String strL6 = l(strB, f12153O, map3, cVar5);
                        arrayList10.add(new C7053p(("SAMPLE-AES-CENC".equals(strL6) || "SAMPLE-AES-CTR".equals(strL6)) ? C.CENC_TYPE_cenc : C.CENC_TYPE_cbcs, true, bVarD));
                    }
                } else if (strB.startsWith("#EXT-X-SESSION-DATA")) {
                    arrayList12.add(new f.b(k(strB, f12187m0, null, map3, cVar5), k(strB, pattern6, null, map3, cVar5), k(strB, pattern2, null, map3, cVar5), k(strB, pattern4, null, map3, cVar5)));
                } else if (strB.startsWith("#EXT-X-STREAM-INF") || zStartsWith) {
                    zContains |= strB.contains("CLOSED-CAPTIONS=NONE");
                    int i32 = zStartsWith ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : 0;
                    int i33 = Integer.parseInt(l(strB, f12177h, Collections.EMPTY_MAP, cVar5));
                    arrayList12 = arrayList12;
                    int i34 = i(strB, f12167c, -1, cVar5);
                    String strK9 = k(strB, f12181j, null, map3, cVar5);
                    String strK10 = k(strB, f12183k, null, map3, cVar5);
                    String strK11 = k(strB, l, null, map3, cVar5);
                    if (strK11 != null) {
                        int i35 = d0.f1720a;
                        String[] strArrSplit2 = strK11.split(",", 2)[0].split("/", -1);
                        str4 = strArrSplit2[0];
                        if (strArrSplit2.length > 1) {
                            str5 = strArrSplit2[1];
                            i32 = i32;
                            i13 = 2;
                        } else {
                            i13 = 2;
                        }
                        strU = d0.u(strK10, i13);
                        if (A.j(strU, str4)) {
                            if (str4 == null) {
                                i14 = i33;
                            } else {
                                if (strK9 != null || str5 == null) {
                                    i14 = i33;
                                } else {
                                    i14 = i33;
                                    if ((!strK9.equals("PQ") || str5.equals("db1p")) && ((!strK9.equals("SDR") || str5.equals("db2g")) && (!strK9.equals("HLG") || str5.startsWith("db4")))) {
                                    }
                                }
                                c7049l2 = null;
                            }
                            if (strK10 == null && A.j(strK10, str4)) {
                                if (!strK10.startsWith("dvhe") || strK10.startsWith("dvh1") || strK10.startsWith("dav1")) {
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
                                    c7049l = null;
                                } else {
                                    c7049l = new C7049l(i15, i18, i16, -1, -1, null);
                                }
                            } else {
                                c7049l = null;
                            }
                            if (str4 == null) {
                                str4 = strU;
                            }
                            strArrZ = d0.Z(strK10);
                            if (strArrZ.length == 0) {
                                string = null;
                            } else {
                                sb2 = new StringBuilder();
                                length = strArrZ.length;
                                i19 = 0;
                                while (i19 < length) {
                                    str6 = strArrZ[i19];
                                    String[] strArr = strArrZ;
                                    int i36 = length;
                                    if (2 == A.h(A.d(str6))) {
                                        if (sb2.length() > 0) {
                                            sb2.append(",");
                                        }
                                        sb2.append(str6);
                                    }
                                    i19++;
                                    length = i36;
                                    strArrZ = strArr;
                                }
                                if (sb2.length() > 0) {
                                    string = sb2.toString();
                                } else {
                                    string = null;
                                }
                            }
                            if (string != null) {
                                strK10 = C1334e.a(str4, ",", string);
                            } else {
                                strK10 = str4;
                            }
                            c7049l2 = c7049l;
                        } else {
                            i14 = i33;
                            c7049l2 = null;
                        }
                        strK = k(strB, f12186m, null, map3, cVar5);
                        if (strK != null) {
                            String[] strArrSplit3 = strK.split("x", -1);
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
                        strK2 = k(strB, f12188n, null, map3, cVar5);
                        if (strK2 != null) {
                            f10 = Float.parseFloat(strK2);
                        } else {
                            f10 = -1.0f;
                        }
                        String strK12 = k(strB, f12190o, null, map3, cVar5);
                        String strK13 = k(strB, f12169d, null, map3, cVar5);
                        strK3 = k(strB, f12171e, null, map3, cVar5);
                        if (strK3 != null) {
                            hashSet2.add(strK3);
                        }
                        String strK14 = k(strB, f12173f, null, map3, cVar5);
                        String strK15 = k(strB, f12175g, null, map3, cVar5);
                        String strK16 = k(strB, f12182j0, "", map3, cVar5);
                        String strK17 = k(strB, f12178h0, null, map3, cVar5);
                        int i37 = i(strB, f12180i0, 0, cVar5);
                        String strK18 = k(strB, f12192p, null, map3, cVar5);
                        if (zStartsWith) {
                            uriD = V.d(string2, l(strB, pattern4, map3, cVar5));
                        } else {
                            if (bVar.a()) {
                                throw B.b("#EXT-X-STREAM-INF must be followed by another line");
                            }
                            uriD = V.d(string2, m(bVar.b(), map3, cVar5));
                        }
                        if (uriD != null) {
                            queryParameter = uriD.getQueryParameter("cdn");
                        } else {
                            queryParameter = null;
                        }
                        r.a aVar3 = new r.a();
                        aVar3.f86947a = Integer.toString(arrayList33.size());
                        aVar3.f86958m = A.n(MimeTypes.APPLICATION_M3U8);
                        aVar3.f86956j = strK10;
                        aVar3.f86954h = i34;
                        int i38 = i14;
                        aVar3.f86955i = i38;
                        aVar3.f86966u = i21;
                        aVar3.f86967v = i20;
                        aVar3.f86969y = f10;
                        aVar3.f86952f = i32;
                        aVar3.f86929D = c7049l2;
                        aVar3.f86941P = strK9;
                        aVar3.f86942Q = strK16;
                        aVar3.f86943R = strK17;
                        aVar3.f86944S = i37;
                        aVar3.f86945T = queryParameter;
                        z10 = z13;
                        aVar3.f86946U = z10;
                        f.c cVar8 = new f.c(uriD, new r(aVar3), strB, strK13, strK3, strK14, strK15, strK12, strK18);
                        arrayList4 = arrayList33;
                        arrayList4.add(cVar8);
                        map = map4;
                        arrayList3 = (ArrayList) map.get(uriD);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            map.put(uriD, arrayList3);
                        }
                        arrayList3.add(new n.a(i34, i38, strK13, strK3, strK14, strK15, strK9, strK16, strK17, i37));
                    } else {
                        i13 = 2;
                        str4 = null;
                    }
                    str5 = null;
                    strU = d0.u(strK10, i13);
                    if (A.j(strU, str4)) {
                        if (str4 == null) {
                            i14 = i33;
                        } else {
                            if (strK9 != null) {
                                i14 = i33;
                            } else {
                                i14 = i33;
                            }
                            c7049l2 = null;
                        }
                        if (strK10 == null) {
                            c7049l = null;
                        } else {
                            if (strK10.startsWith("dvhe")) {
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
                                c7049l = null;
                            } else {
                                c7049l = new C7049l(i15, i18, i16, -1, -1, null);
                            }
                        }
                        if (str4 == null) {
                            str4 = strU;
                        }
                        strArrZ = d0.Z(strK10);
                        if (strArrZ.length == 0) {
                            string = null;
                        } else {
                            sb2 = new StringBuilder();
                            length = strArrZ.length;
                            i19 = 0;
                            while (i19 < length) {
                                str6 = strArrZ[i19];
                                String[] strArr2 = strArrZ;
                                int i39 = length;
                                if (2 == A.h(A.d(str6))) {
                                    if (sb2.length() > 0) {
                                        sb2.append(",");
                                    }
                                    sb2.append(str6);
                                }
                                i19++;
                                length = i39;
                                strArrZ = strArr2;
                            }
                            if (sb2.length() > 0) {
                                string = sb2.toString();
                            } else {
                                string = null;
                            }
                        }
                        if (string != null) {
                            strK10 = C1334e.a(str4, ",", string);
                        } else {
                            strK10 = str4;
                        }
                        c7049l2 = c7049l;
                    } else {
                        i14 = i33;
                        c7049l2 = null;
                    }
                    strK = k(strB, f12186m, null, map3, cVar5);
                    if (strK != null) {
                        String[] strArrSplit4 = strK.split("x", -1);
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
                    strK2 = k(strB, f12188n, null, map3, cVar5);
                    if (strK2 != null) {
                        f10 = Float.parseFloat(strK2);
                    } else {
                        f10 = -1.0f;
                    }
                    String strK19 = k(strB, f12190o, null, map3, cVar5);
                    String strK110 = k(strB, f12169d, null, map3, cVar5);
                    strK3 = k(strB, f12171e, null, map3, cVar5);
                    if (strK3 != null) {
                        hashSet2.add(strK3);
                    }
                    String strK111 = k(strB, f12173f, null, map3, cVar5);
                    String strK112 = k(strB, f12175g, null, map3, cVar5);
                    String strK113 = k(strB, f12182j0, "", map3, cVar5);
                    String strK114 = k(strB, f12178h0, null, map3, cVar5);
                    int i310 = i(strB, f12180i0, 0, cVar5);
                    String strK115 = k(strB, f12192p, null, map3, cVar5);
                    if (zStartsWith) {
                        uriD = V.d(string2, l(strB, pattern4, map3, cVar5));
                    } else {
                        if (bVar.a()) {
                            throw B.b("#EXT-X-STREAM-INF must be followed by another line");
                        }
                        uriD = V.d(string2, m(bVar.b(), map3, cVar5));
                    }
                    if (uriD != null) {
                        queryParameter = uriD.getQueryParameter("cdn");
                    } else {
                        queryParameter = null;
                    }
                    r.a aVar4 = new r.a();
                    aVar4.f86947a = Integer.toString(arrayList33.size());
                    aVar4.f86958m = A.n(MimeTypes.APPLICATION_M3U8);
                    aVar4.f86956j = strK10;
                    aVar4.f86954h = i34;
                    int i311 = i14;
                    aVar4.f86955i = i311;
                    aVar4.f86966u = i21;
                    aVar4.f86967v = i20;
                    aVar4.f86969y = f10;
                    aVar4.f86952f = i32;
                    aVar4.f86929D = c7049l2;
                    aVar4.f86941P = strK9;
                    aVar4.f86942Q = strK113;
                    aVar4.f86943R = strK114;
                    aVar4.f86944S = i310;
                    aVar4.f86945T = queryParameter;
                    z10 = z13;
                    aVar4.f86946U = z10;
                    f.c cVar9 = new f.c(uriD, new r(aVar4), strB, strK110, strK3, strK111, strK112, strK19, strK115);
                    arrayList4 = arrayList33;
                    arrayList4.add(cVar9);
                    map = map4;
                    arrayList3 = (ArrayList) map.get(uriD);
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                        map.put(uriD, arrayList3);
                    }
                    arrayList3.add(new n.a(i34, i311, strK110, strK3, strK111, strK112, strK9, strK113, strK114, i310));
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

    public static boolean g(c cVar, String str, Pattern pattern) {
        Matcher matcherA = c.a(cVar, str, pattern);
        if (matcherA.find()) {
            return "YES".equals(matcherA.group(1));
        }
        return false;
    }

    public static double h(String str, Pattern pattern, double d10, c cVar) {
        Matcher matcherA = c.a(cVar, str, pattern);
        if (!matcherA.find()) {
            return d10;
        }
        String strGroup = matcherA.group(1);
        strGroup.getClass();
        return Double.parseDouble(strGroup);
    }

    public static int i(String str, Pattern pattern, int i10, c cVar) {
        Matcher matcherA = c.a(cVar, str, pattern);
        if (!matcherA.find()) {
            return i10;
        }
        String strGroup = matcherA.group(1);
        strGroup.getClass();
        return Integer.parseInt(strGroup);
    }

    public static long j(c cVar, String str, Pattern pattern) {
        Matcher matcherA = c.a(cVar, str, pattern);
        if (!matcherA.find()) {
            return -1L;
        }
        String strGroup = matcherA.group(1);
        strGroup.getClass();
        return Long.parseLong(strGroup);
    }

    public static String k(String str, Pattern pattern, String str2, Map<String, String> map, c cVar) {
        Matcher matcherA = c.a(cVar, str, pattern);
        if (matcherA.find()) {
            str2 = matcherA.group(1);
            str2.getClass();
        }
        return (map.isEmpty() || str2 == null) ? str2 : m(str2, map, cVar);
    }

    public static String l(String str, Pattern pattern, Map<String, String> map, c cVar) throws B {
        String strK = k(str, pattern, null, map, cVar);
        if (strK != null) {
            return strK;
        }
        throw B.b("Couldn't match " + pattern.pattern() + " in " + str);
    }

    public static String m(String str, Map<String, String> map, c cVar) {
        Matcher matcherA = c.a(cVar, str, f12144G0);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcherA.find()) {
            String strGroup = matcherA.group(1);
            if (map.containsKey(strGroup)) {
                matcherA.appendReplacement(stringBuffer, Matcher.quoteReplacement(map.get(strGroup)));
            }
        }
        matcherA.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    public static void n(String str, HashMap map) throws B {
        if (map.containsKey(str)) {
            throw B.b("duplicate variable name \"" + str + "\"");
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0049 A[Catch: all -> 0x009b, TryCatch #0 {all -> 0x009b, blocks: (B:3:0x0019, B:5:0x0022, B:7:0x002a, B:10:0x0033, B:31:0x0072, B:33:0x0078, B:36:0x0083, B:38:0x008b, B:43:0x009d, B:45:0x00a5, B:47:0x00ad, B:49:0x00b5, B:51:0x00bd, B:53:0x00c5, B:55:0x00cd, B:57:0x00d5, B:60:0x00de, B:61:0x00e2, B:66:0x0100, B:67:0x0106, B:13:0x003a, B:15:0x0040, B:19:0x0049, B:22:0x0052, B:24:0x005b, B:26:0x0061, B:28:0x0067, B:29:0x006c), top: B:70:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0052 A[Catch: all -> 0x009b, LOOP:2: B:17:0x0046->B:22:0x0052, LOOP_END, TryCatch #0 {all -> 0x009b, blocks: (B:3:0x0019, B:5:0x0022, B:7:0x002a, B:10:0x0033, B:31:0x0072, B:33:0x0078, B:36:0x0083, B:38:0x008b, B:43:0x009d, B:45:0x00a5, B:47:0x00ad, B:49:0x00b5, B:51:0x00bd, B:53:0x00c5, B:55:0x00cd, B:57:0x00d5, B:60:0x00de, B:61:0x00e2, B:66:0x0100, B:67:0x0106, B:13:0x003a, B:15:0x0040, B:19:0x0049, B:22:0x0052, B:24:0x005b, B:26:0x0061, B:28:0x0067, B:29:0x006c), top: B:70:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x0051 A[SYNTHETIC] */
    @Override // V3.k.a
    public final Object a(Uri uri, F3.l lVar) throws IOException {
        int i10;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(lVar));
        ArrayDeque arrayDeque = new ArrayDeque();
        c cVar = new c(16, 0.75f, true);
        try {
            int i11 = bufferedReader.read();
            boolean zK = false;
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
                            zK = d0.K(i11);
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
                        while (i11 != -1 && Character.isWhitespace(i11) && !d0.K(i11)) {
                            i11 = bufferedReader.read();
                        }
                        zK = d0.K(i11);
                        break;
                    }
                    if (i11 != "#EXTM3U".charAt(i10)) {
                        break;
                    }
                    i11 = bufferedReader.read();
                    i10++;
                }
            }
            if (!zK) {
                throw B.b("Input does not start with the #EXTM3U header.");
            }
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    d0.h(bufferedReader);
                    throw B.b("Failed to parse the playlist, could not identify any tags.");
                }
                String strTrim = line.trim();
                if (!strTrim.isEmpty()) {
                    if (strTrim.startsWith("#EXT-X-STREAM-INF")) {
                        arrayDeque.add(strTrim);
                        f fVarF = f(new b(arrayDeque, bufferedReader), uri, cVar);
                        d0.h(bufferedReader);
                        return fVarF;
                    }
                    if (!strTrim.startsWith("#EXT-X-TARGETDURATION") && !strTrim.startsWith("#EXT-X-MEDIA-SEQUENCE") && !strTrim.startsWith("#EXTINF") && !strTrim.startsWith("#EXT-X-KEY") && !strTrim.startsWith("#EXT-X-BYTERANGE") && !strTrim.equals("#EXT-X-DISCONTINUITY") && !strTrim.equals("#EXT-X-DISCONTINUITY-SEQUENCE") && !strTrim.equals("#EXT-X-ENDLIST")) {
                        arrayDeque.add(strTrim);
                    }
                    arrayDeque.add(strTrim);
                    d dVarE = e(this.f12213a, this.f12214b, new b(arrayDeque, bufferedReader), uri, cVar);
                    d0.h(bufferedReader);
                    return dVarE;
                }
            }
        } catch (Throwable th2) {
            d0.h(bufferedReader);
            throw th2;
        }
    }
}
