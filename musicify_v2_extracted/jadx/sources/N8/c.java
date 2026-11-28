package N8;

import android.annotation.SuppressLint;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.TypesKt;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.playback.util.PlayerConstants;
import com.apple.mediaservices.amskit.AMSException;
import com.google.android.exoplayer2.util.MimeTypes;
import fk.C;
import fk.C4958b0;
import fk.C4962e;
import fk.C4965h;
import fk.J;
import fk.L;
import fk.S;
import fk.o0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p020ai.InterfaceC2824d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p044bk.h
public final class c {
    public static final C0128c Companion = new C0128c();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final p044bk.c<Object>[] f13211v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f13212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SuppressLint({"SupportAnnotationUsage"})
    public String f13214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f13215d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13216e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List<Long> f13217f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Integer f13218g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f13219h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<String, String> f13220i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Map<String, Boolean> f13221j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List<Map<String, Long>> f13222k;
    public d l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f13223m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f13224n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f13225o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f13226p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f13227q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f13228r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f13229s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f13230t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f13231u;

    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC2824d
    public /* synthetic */ class a implements C<c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f13232a;
        private static final p088dk.e descriptor;

        static {
            a aVar = new a();
            f13232a = aVar;
            C4958b0 c4958b0 = new C4958b0("com.apple.android.music.figarometrics.Impression", aVar, 20);
            c4958b0.j("id", false);
            c4958b0.j("impressionId", false);
            c4958b0.j("impressionType", false);
            c4958b0.j("idType", false);
            c4958b0.j("impressionIndex", false);
            c4958b0.j("impressionTimes", true);
            c4958b0.j("impressionParentId", true);
            c4958b0.j("searchTerm", true);
            c4958b0.j("actionDetails", false);
            c4958b0.j("badges", false);
            c4958b0.j("viewedInfo", true);
            c4958b0.j("marketing", true);
            c4958b0.j("modelSource", true);
            c4958b0.j("name", true);
            c4958b0.j("kind", true);
            c4958b0.j("heading", true);
            c4958b0.j(AMSException.ErrorDescription, true);
            c4958b0.j("motionAvailable", true);
            c4958b0.j("motionActive", true);
            c4958b0.j(Event.PAGE_DATA_SET_ID, true);
            descriptor = c4958b0;
        }

        @Override // fk.C
        public final p044bk.c<?>[] childSerializers() {
            p044bk.c<?>[] cVarArr = c.f13211v;
            o0 o0Var = o0.f58340a;
            p044bk.c<?> cVarB = p066ck.a.b(o0Var);
            J j10 = J.f58272a;
            p044bk.c<?> cVarB2 = p066ck.a.b(o0Var);
            p044bk.c<?> cVarB3 = p066ck.a.b(o0Var);
            p044bk.c<?> cVar = cVarArr[5];
            p044bk.c<?> cVarB4 = p066ck.a.b(j10);
            p044bk.c<?> cVarB5 = p066ck.a.b(o0Var);
            p044bk.c<?> cVarB6 = p066ck.a.b(cVarArr[8]);
            p044bk.c<?> cVarB7 = p066ck.a.b(cVarArr[9]);
            p044bk.c<?> cVarB8 = p066ck.a.b(cVarArr[10]);
            p044bk.c<?> cVarB9 = p066ck.a.b(d.a.f13251a);
            p044bk.c<?> cVarB10 = p066ck.a.b(o0Var);
            p044bk.c<?> cVarB11 = p066ck.a.b(o0Var);
            p044bk.c<?> cVarB12 = p066ck.a.b(o0Var);
            p044bk.c<?> cVarB13 = p066ck.a.b(o0Var);
            p044bk.c<?> cVarB14 = p066ck.a.b(o0Var);
            p044bk.c<?> cVarB15 = p066ck.a.b(o0Var);
            C4965h c4965h = C4965h.f58317a;
            return new p044bk.c[]{cVarB, j10, cVarB2, cVarB3, j10, cVar, cVarB4, cVarB5, cVarB6, cVarB7, cVarB8, cVarB9, cVarB10, cVarB11, cVarB12, cVarB13, cVarB14, c4965h, c4965h, cVarB15};
        }

        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v8 */
        /* JADX WARN: Type inference failed for: r1v9, types: [N8.c$d, java.lang.String, java.util.List<java.util.Map<java.lang.String, java.lang.Long>>] */
        @Override // p044bk.b
        public final Object deserialize(ek.c decoder) {
            ?? r10;
            boolean z10;
            kotlin.jvm.internal.l.g(decoder, "decoder");
            p088dk.e eVar = descriptor;
            ek.a aVarE = decoder.e(eVar);
            p044bk.c<Object>[] cVarArr = c.f13211v;
            d dVar = null;
            List<Map<String, Long>> list = null;
            Map<String, String> map = null;
            Map<String, Boolean> map2 = null;
            String str = null;
            int i10 = 0;
            String str2 = null;
            String str3 = null;
            String str4 = null;
            String str5 = null;
            String str6 = null;
            List<Long> list2 = null;
            Integer num = null;
            String str7 = null;
            boolean z11 = true;
            int iC = 0;
            int iC2 = 0;
            String str8 = null;
            String str9 = null;
            boolean zK = false;
            boolean zK2 = false;
            String str10 = null;
            while (z11) {
                List<Long> list3 = list2;
                int iV0 = aVarE.v0(eVar);
                switch (iV0) {
                    case -1:
                        str2 = str2;
                        str10 = str10;
                        str8 = str8;
                        str6 = str6;
                        list2 = list3;
                        str3 = str3;
                        str4 = str4;
                        str5 = str5;
                        z11 = false;
                        str10 = str10;
                        str2 = str2;
                        break;
                    case 0:
                        String str11 = str8;
                        i10 |= 1;
                        str8 = (String) aVarE.z0(eVar, 0, o0.f58340a, str11);
                        str6 = str6;
                        list2 = list3;
                        num = num;
                        str3 = str3;
                        str4 = str4;
                        str5 = str5;
                        str10 = str10;
                        str2 = str2;
                        break;
                    case 1:
                        str4 = str4;
                        str5 = str5;
                        str2 = str2;
                        str10 = str10;
                        str3 = str3;
                        iC2 = aVarE.C(eVar, 1);
                        i10 |= 2;
                        list2 = list3;
                        str3 = str3;
                        str4 = str4;
                        str5 = str5;
                        str10 = str10;
                        str2 = str2;
                        break;
                    case 2:
                        str9 = (String) aVarE.z0(eVar, 2, o0.f58340a, str9);
                        i10 |= 4;
                        list2 = list3;
                        num = num;
                        str3 = str3;
                        str4 = str4;
                        str5 = str5;
                        str10 = str10;
                        str2 = str2;
                        break;
                    case 3:
                        str10 = (String) aVarE.z0(eVar, 3, o0.f58340a, str10);
                        i10 |= 8;
                        list2 = list3;
                        num = num;
                        str2 = str2;
                        str4 = str4;
                        str5 = str5;
                        break;
                    case 4:
                        iC = aVarE.C(eVar, 4);
                        i10 |= 16;
                        list2 = list3;
                        str4 = str4;
                        str5 = str5;
                        break;
                    case 5:
                        list2 = (List) aVarE.i0(eVar, 5, cVarArr[5], list3);
                        i10 |= 32;
                        num = num;
                        str4 = str4;
                        str5 = str5;
                        break;
                    case 6:
                        str5 = str5;
                        num = (Integer) aVarE.z0(eVar, 6, J.f58272a, num);
                        i10 |= 64;
                        list2 = list3;
                        str5 = str5;
                        break;
                    case 7:
                        str7 = (String) aVarE.z0(eVar, 7, o0.f58340a, str7);
                        i10 |= 128;
                        list2 = list3;
                        num = num;
                        break;
                    case 8:
                        map = (Map) aVarE.z0(eVar, 8, cVarArr[8], map);
                        i10 |= 256;
                        list2 = list3;
                        num = num;
                        break;
                    case 9:
                        map2 = (Map) aVarE.z0(eVar, 9, cVarArr[9], map2);
                        i10 |= 512;
                        list2 = list3;
                        num = num;
                        break;
                    case 10:
                        list = (List) aVarE.z0(eVar, 10, cVarArr[10], list);
                        i10 |= 1024;
                        list2 = list3;
                        num = num;
                        break;
                    case 11:
                        dVar = (d) aVarE.z0(eVar, 11, d.a.f13251a, dVar);
                        i10 |= com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                        list2 = list3;
                        num = num;
                        break;
                    case 12:
                        str = (String) aVarE.z0(eVar, 12, o0.f58340a, str);
                        i10 |= 4096;
                        list2 = list3;
                        num = num;
                        break;
                    case 13:
                        str6 = (String) aVarE.z0(eVar, 13, o0.f58340a, str6);
                        i10 |= com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                        list2 = list3;
                        num = num;
                        break;
                    case 14:
                        str3 = (String) aVarE.z0(eVar, 14, o0.f58340a, str3);
                        i10 |= com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                        list2 = list3;
                        num = num;
                        break;
                    case 15:
                        str2 = (String) aVarE.z0(eVar, 15, o0.f58340a, str2);
                        i10 |= 32768;
                        list2 = list3;
                        num = num;
                        break;
                    case 16:
                        str4 = (String) aVarE.z0(eVar, 16, o0.f58340a, str4);
                        i10 |= com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        list2 = list3;
                        num = num;
                        break;
                    case 17:
                        zK = aVarE.K(eVar, 17);
                        i10 |= 131072;
                        list2 = list3;
                        break;
                    case 18:
                        zK2 = aVarE.K(eVar, 18);
                        i10 |= 262144;
                        list2 = list3;
                        break;
                    case 19:
                        str5 = (String) aVarE.z0(eVar, 19, o0.f58340a, str5);
                        i10 |= 524288;
                        list2 = list3;
                        num = num;
                        break;
                    default:
                        throw new p044bk.k(iV0);
                }
            }
            String str12 = str8;
            String str13 = str6;
            String str14 = str2;
            String str15 = str4;
            String str16 = str5;
            List<Long> list4 = list2;
            Integer num2 = num;
            String str17 = str10;
            String str18 = str3;
            String str19 = str9;
            aVarE.c(eVar);
            if (799 != (i10 & 799)) {
                Ji.e.h(i10, 799, descriptor);
                throw null;
            }
            c cVar = new c();
            cVar.f13212a = str12;
            cVar.f13213b = iC2;
            cVar.f13214c = str19;
            cVar.f13215d = str17;
            cVar.f13216e = iC;
            if ((i10 & 32) == 0) {
                cVar.f13217f = new ArrayList();
            } else {
                cVar.f13217f = list4;
            }
            if ((i10 & 64) == 0) {
                r10 = 0;
                cVar.f13218g = null;
            } else {
                r10 = 0;
                cVar.f13218g = num2;
            }
            if ((i10 & 128) == 0) {
                cVar.f13219h = r10;
            } else {
                cVar.f13219h = str7;
            }
            cVar.f13220i = map;
            cVar.f13221j = map2;
            if ((i10 & 1024) == 0) {
                cVar.f13222k = r10;
            } else {
                cVar.f13222k = list;
            }
            if ((i10 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 0) {
                cVar.l = r10;
            } else {
                cVar.l = dVar;
            }
            if ((i10 & 4096) == 0) {
                cVar.f13223m = r10;
            } else {
                cVar.f13223m = str;
            }
            if ((i10 & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) == 0) {
                cVar.f13224n = r10;
            } else {
                cVar.f13224n = str13;
            }
            if ((i10 & com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK) == 0) {
                cVar.f13225o = r10;
            } else {
                cVar.f13225o = str18;
            }
            if ((i10 & 32768) == 0) {
                cVar.f13226p = r10;
            } else {
                cVar.f13226p = str14;
            }
            if ((i10 & com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE) == 0) {
                cVar.f13227q = r10;
            } else {
                cVar.f13227q = str15;
            }
            if ((i10 & 131072) == 0) {
                z10 = false;
                cVar.f13228r = false;
            } else {
                z10 = false;
                cVar.f13228r = zK;
            }
            if ((i10 & 262144) == 0) {
                cVar.f13229s = z10;
            } else {
                cVar.f13229s = zK2;
            }
            if ((i10 & 524288) == 0) {
                cVar.f13230t = null;
            } else {
                cVar.f13230t = str16;
            }
            cVar.f13231u = z10;
            return cVar;
        }

        @Override // p044bk.j, p044bk.b
        public final p088dk.e getDescriptor() {
            return descriptor;
        }

        @Override // p044bk.j
        public final void serialize(ek.d encoder, Object obj) {
            c value = (c) obj;
            kotlin.jvm.internal.l.g(encoder, "encoder");
            kotlin.jvm.internal.l.g(value, "value");
            p088dk.e eVar = descriptor;
            ek.b bVarMo562e = encoder.mo562e(eVar);
            C0128c c0128c = c.Companion;
            o0 o0Var = o0.f58340a;
            bVarMo562e.Z(eVar, 0, o0Var, value.f13212a);
            bVarMo562e.Y(1, value.f13213b, eVar);
            bVarMo562e.Z(eVar, 2, o0Var, value.f13214c);
            bVarMo562e.Z(eVar, 3, o0Var, value.f13215d);
            bVarMo562e.Y(4, value.f13216e, eVar);
            boolean zU0 = bVarMo562e.u0(eVar);
            p044bk.c<Object>[] cVarArr = c.f13211v;
            List<Long> list = value.f13217f;
            if (zU0 || !kotlin.jvm.internal.l.c(list, new ArrayList())) {
                bVarMo562e.v(eVar, 5, cVarArr[5], list);
            }
            if (bVarMo562e.u0(eVar) || value.f13218g != null) {
                bVarMo562e.Z(eVar, 6, J.f58272a, value.f13218g);
            }
            if (bVarMo562e.u0(eVar) || value.f13219h != null) {
                bVarMo562e.Z(eVar, 7, o0Var, value.f13219h);
            }
            bVarMo562e.Z(eVar, 8, cVarArr[8], value.f13220i);
            bVarMo562e.Z(eVar, 9, cVarArr[9], value.f13221j);
            if (bVarMo562e.u0(eVar) || value.f13222k != null) {
                bVarMo562e.Z(eVar, 10, cVarArr[10], value.f13222k);
            }
            if (bVarMo562e.u0(eVar) || value.l != null) {
                bVarMo562e.Z(eVar, 11, d.a.f13251a, value.l);
            }
            if (bVarMo562e.u0(eVar) || value.f13223m != null) {
                bVarMo562e.Z(eVar, 12, o0Var, value.f13223m);
            }
            boolean zU1 = bVarMo562e.u0(eVar);
            String str = value.f13224n;
            if (zU1 || str != null) {
                bVarMo562e.Z(eVar, 13, o0Var, str);
            }
            boolean zU2 = bVarMo562e.u0(eVar);
            String str2 = value.f13225o;
            if (zU2 || str2 != null) {
                bVarMo562e.Z(eVar, 14, o0Var, str2);
            }
            if (bVarMo562e.u0(eVar) || value.f13226p != null) {
                bVarMo562e.Z(eVar, 15, o0Var, value.f13226p);
            }
            if (bVarMo562e.u0(eVar) || value.f13227q != null) {
                bVarMo562e.Z(eVar, 16, o0Var, value.f13227q);
            }
            if (bVarMo562e.u0(eVar) || value.f13228r) {
                bVarMo562e.y(eVar, 17, value.f13228r);
            }
            if (bVarMo562e.u0(eVar) || value.f13229s) {
                bVarMo562e.y(eVar, 18, value.f13229s);
            }
            if (bVarMo562e.u0(eVar) || value.f13230t != null) {
                bVarMo562e.Z(eVar, 19, o0Var, value.f13230t);
            }
            bVarMo562e.c(eVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f13233a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f13234b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f13235c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f13236d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public d f13238f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f13240h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public String f13241i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public String f13242j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public String f13243k;
        public boolean l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f13244m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public String f13245n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public Map<String, Boolean> f13246o;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ArrayList f13237e = new ArrayList();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final ArrayList f13239g = new ArrayList(1);

        public final c a() {
            String str = this.f13233a;
            String str2 = this.f13234b;
            String str3 = this.f13235c;
            int i10 = this.f13236d;
            ArrayList impressionTimes = this.f13237e;
            Map<String, Boolean> map = this.f13246o;
            String str4 = this.f13240h;
            String str5 = this.f13241i;
            ArrayList arrayList = this.f13239g;
            kotlin.jvm.internal.l.g(impressionTimes, "impressionTimes");
            c cVar = new c();
            new ArrayList();
            cVar.f13212a = str;
            cVar.f13213b = 0;
            cVar.f13214c = str2;
            cVar.f13215d = str3;
            cVar.f13216e = i10;
            cVar.f13217f = impressionTimes;
            cVar.f13218g = null;
            cVar.f13220i = null;
            cVar.f13221j = map;
            cVar.f13224n = str4;
            cVar.f13225o = str5;
            cVar.f13222k = arrayList;
            cVar.f13226p = this.f13242j;
            cVar.f13227q = this.f13243k;
            cVar.f13228r = this.l;
            cVar.f13229s = this.f13244m;
            cVar.l = this.f13238f;
            cVar.f13223m = null;
            cVar.f13219h = null;
            cVar.f13230t = this.f13245n;
            return cVar;
        }

        public final void b(long j10) {
            ArrayList arrayList = this.f13239g;
            if (arrayList.isEmpty()) {
                HashMap map = new HashMap();
                map.put("s", Long.valueOf(j10));
                arrayList.add(map);
            }
        }
    }

    /* JADX INFO: renamed from: N8.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0128c {
        public static String a(int i10) {
            if (i10 == 30) {
                return "movie";
            }
            if (i10 == 31) {
                return "trailer";
            }
            if (i10 == 33) {
                return "show";
            }
            if (i10 == 37) {
                return "socialPerson";
            }
            if (i10 == 42) {
                return "uploadedAudio";
            }
            if (i10 == 45) {
                return "recordLabel";
            }
            switch (i10) {
                case 1:
                    return Relationship.SONG_RELATIONSHIP_KEY;
                case 2:
                    return MimeTypes.BASE_TYPE_VIDEO;
                case 3:
                    return Relationship.ALBUM_RELATIONSHIP_KEY;
                case 4:
                    return Relationship.PLAYLIST_RELATIONSHIP_KEY;
                case 5:
                    return "compilation";
                case 6:
                    return "artist";
                case 7:
                    return "composer";
                case 8:
                    return "genre";
                case 9:
                    return "radioStation";
                case 10:
                    return "activity";
                case 11:
                    return "brand";
                case 12:
                    return "itunesBrand";
                default:
                    switch (i10) {
                        case 14:
                            return "uploadedVideo";
                        case 15:
                            return "internalLink";
                        case 16:
                            return "externalLink";
                        default:
                            switch (i10) {
                                case 24:
                                    return "connectPost";
                                case 25:
                                    return "connectPostComment";
                                case 26:
                                    return "tvSeason";
                                case 27:
                                    return "episode";
                                default:
                                    return null;
                            }
                    }
            }
        }

        public static String b(MediaEntity mediaEntity) {
            if (mediaEntity == null) {
                return null;
            }
            int contentType = mediaEntity.getContentType();
            if (contentType != 1 && contentType != 2 && contentType != 3) {
                if (contentType == 4) {
                    if (mediaEntity.getAttributes() == null) {
                        return TypesKt.NO_RELATIONSHIP_TYPE;
                    }
                    Attributes attributes = mediaEntity.getAttributes();
                    kotlin.jvm.internal.l.d(attributes);
                    if (attributes.getArtistName() == null) {
                        return TypesKt.NO_RELATIONSHIP_TYPE;
                    }
                    Attributes attributes2 = mediaEntity.getAttributes();
                    kotlin.jvm.internal.l.d(attributes2);
                    return attributes2.getArtistName();
                }
                if (contentType == 6) {
                    return mediaEntity.getTitle();
                }
                if (contentType != 9 && contentType != 14 && contentType != 27 && contentType != 42 && contentType != 30 && contentType != 31) {
                    return null;
                }
            }
            if (mediaEntity.getAttributes() == null) {
                return null;
            }
            Attributes attributes3 = mediaEntity.getAttributes();
            kotlin.jvm.internal.l.d(attributes3);
            return attributes3.getArtistName();
        }

        public static boolean c(MediaEntity mediaEntity) {
            if (mediaEntity == null) {
                return false;
            }
            int contentType = mediaEntity.getContentType();
            return contentType == 1 || contentType == 2 || contentType == 3 || contentType == 4 || contentType == 9 || contentType == 14 || contentType == 27 || contentType == 42 || contentType == 30 || contentType == 31;
        }

        public final p044bk.c<c> serializer() {
            return a.f13232a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p044bk.h
    public static final class d {
        public static final b Companion = new b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f13247a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f13248b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f13249c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f13250d;

        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC2824d
        public /* synthetic */ class a implements C<d> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f13251a;
            private static final p088dk.e descriptor;

            static {
                a aVar = new a();
                f13251a = aVar;
                C4958b0 c4958b0 = new C4958b0("com.apple.android.music.figarometrics.Impression.Marketing", aVar, 4);
                c4958b0.j("marketingItemId", true);
                c4958b0.j("offerDecisionId", true);
                c4958b0.j("notificationId", true);
                c4958b0.j(PlayerConstants.KEY_ITEMID, true);
                descriptor = c4958b0;
            }

            @Override // fk.C
            public final p044bk.c<?>[] childSerializers() {
                o0 o0Var = o0.f58340a;
                return new p044bk.c[]{p066ck.a.b(o0Var), p066ck.a.b(o0Var), p066ck.a.b(o0Var), p066ck.a.b(o0Var)};
            }

            @Override // p044bk.b
            public final Object deserialize(ek.c decoder) {
                kotlin.jvm.internal.l.g(decoder, "decoder");
                p088dk.e eVar = descriptor;
                ek.a aVarE = decoder.e(eVar);
                boolean z10 = true;
                int i10 = 0;
                String str = null;
                String str2 = null;
                String str3 = null;
                String str4 = null;
                while (z10) {
                    int iV0 = aVarE.v0(eVar);
                    if (iV0 == -1) {
                        z10 = false;
                    } else if (iV0 == 0) {
                        str = (String) aVarE.z0(eVar, 0, o0.f58340a, str);
                        i10 |= 1;
                    } else if (iV0 == 1) {
                        str2 = (String) aVarE.z0(eVar, 1, o0.f58340a, str2);
                        i10 |= 2;
                    } else if (iV0 == 2) {
                        str3 = (String) aVarE.z0(eVar, 2, o0.f58340a, str3);
                        i10 |= 4;
                    } else {
                        if (iV0 != 3) {
                            throw new p044bk.k(iV0);
                        }
                        str4 = (String) aVarE.z0(eVar, 3, o0.f58340a, str4);
                        i10 |= 8;
                    }
                }
                aVarE.c(eVar);
                d dVar = new d();
                if ((i10 & 1) == 0) {
                    dVar.f13247a = null;
                } else {
                    dVar.f13247a = str;
                }
                if ((i10 & 2) == 0) {
                    dVar.f13248b = null;
                } else {
                    dVar.f13248b = str2;
                }
                if ((i10 & 4) == 0) {
                    dVar.f13249c = null;
                } else {
                    dVar.f13249c = str3;
                }
                if ((i10 & 8) == 0) {
                    dVar.f13250d = null;
                    return dVar;
                }
                dVar.f13250d = str4;
                return dVar;
            }

            @Override // p044bk.j, p044bk.b
            public final p088dk.e getDescriptor() {
                return descriptor;
            }

            @Override // p044bk.j
            public final void serialize(ek.d encoder, Object obj) {
                d value = (d) obj;
                kotlin.jvm.internal.l.g(encoder, "encoder");
                kotlin.jvm.internal.l.g(value, "value");
                p088dk.e eVar = descriptor;
                ek.b bVarMo562e = encoder.mo562e(eVar);
                b bVar = d.Companion;
                if (bVarMo562e.u0(eVar) || value.f13247a != null) {
                    bVarMo562e.Z(eVar, 0, o0.f58340a, value.f13247a);
                }
                if (bVarMo562e.u0(eVar) || value.f13248b != null) {
                    bVarMo562e.Z(eVar, 1, o0.f58340a, value.f13248b);
                }
                boolean zU0 = bVarMo562e.u0(eVar);
                String str = value.f13249c;
                if (zU0 || str != null) {
                    bVarMo562e.Z(eVar, 2, o0.f58340a, str);
                }
                boolean zU1 = bVarMo562e.u0(eVar);
                String str2 = value.f13250d;
                if (zU1 || str2 != null) {
                    bVarMo562e.Z(eVar, 3, o0.f58340a, str2);
                }
                bVarMo562e.c(eVar);
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b {
            public final p044bk.c<d> serializer() {
                return a.f13251a;
            }
        }
    }

    static {
        S s10 = S.f58280a;
        C4962e c4962e = new C4962e(s10);
        o0 o0Var = o0.f58340a;
        f13211v = new p044bk.c[]{null, null, null, null, null, c4962e, null, null, new L(o0Var, o0Var), new L(o0Var, C4965h.f58317a), new C4962e(new L(o0Var, s10)), null, null, null, null, null, null, null, null, null};
    }

    public c() {
        throw null;
    }

    public final void a() {
        if (this.f13222k == null) {
            this.f13222k = new ArrayList();
        }
        HashMap map = new HashMap();
        map.put("s", Long.valueOf(System.currentTimeMillis()));
        List<Map<String, Long>> list = this.f13222k;
        kotlin.jvm.internal.l.d(list);
        list.add(map);
    }
}
