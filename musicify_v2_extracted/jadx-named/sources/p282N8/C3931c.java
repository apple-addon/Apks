package p282N8;

import ai.InterfaceC8527d;
import android.annotation.SuppressLint;
import ck.C10375a;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.TypesKt;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.playback.util.PlayerConstants;
import com.apple.mediaservices.amskit.AMSException;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.MimeTypes;
import dk.InterfaceC18177e;
import fk.C18521J;
import fk.C18523L;
import fk.C18529S;
import fk.C18540b0;
import fk.C18545e;
import fk.C18551h;
import fk.C18566o0;
import fk.InterfaceC18513C;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p210Ji.C2933e;
import p569bk.C10099k;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: N8.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC10096h
public final class C3931c {
    public static final c Companion = new c();

    /* JADX INFO: renamed from: v */
    public static final InterfaceC10091c<Object>[] f13378v;

    /* JADX INFO: renamed from: a */
    public String f13379a;

    /* JADX INFO: renamed from: b */
    public int f13380b;

    /* JADX INFO: renamed from: c */
    @SuppressLint({"SupportAnnotationUsage"})
    public String f13381c;

    /* JADX INFO: renamed from: d */
    public String f13382d;

    /* JADX INFO: renamed from: e */
    public int f13383e;

    /* JADX INFO: renamed from: f */
    public List<Long> f13384f;

    /* JADX INFO: renamed from: g */
    public Integer f13385g;

    /* JADX INFO: renamed from: h */
    public String f13386h;

    /* JADX INFO: renamed from: i */
    public Map<String, String> f13387i;

    /* JADX INFO: renamed from: j */
    public Map<String, Boolean> f13388j;

    /* JADX INFO: renamed from: k */
    public List<Map<String, Long>> f13389k;

    /* JADX INFO: renamed from: l */
    public d f13390l;

    /* JADX INFO: renamed from: m */
    public String f13391m;

    /* JADX INFO: renamed from: n */
    public String f13392n;

    /* JADX INFO: renamed from: o */
    public String f13393o;

    /* JADX INFO: renamed from: p */
    public String f13394p;

    /* JADX INFO: renamed from: q */
    public String f13395q;

    /* JADX INFO: renamed from: r */
    public boolean f13396r;

    /* JADX INFO: renamed from: s */
    public boolean f13397s;

    /* JADX INFO: renamed from: t */
    public String f13398t;

    /* JADX INFO: renamed from: u */
    public boolean f13399u;

    /* JADX INFO: renamed from: N8.c$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC8527d
    public /* synthetic */ class a implements InterfaceC18513C<C3931c> {

        /* JADX INFO: renamed from: a */
        public static final a f13400a;
        private static final InterfaceC18177e descriptor;

        static {
            a aVar = new a();
            f13400a = aVar;
            C18540b0 c18540b0 = new C18540b0("com.apple.android.music.figarometrics.Impression", aVar, 20);
            c18540b0.m24721j("id", false);
            c18540b0.m24721j("impressionId", false);
            c18540b0.m24721j("impressionType", false);
            c18540b0.m24721j("idType", false);
            c18540b0.m24721j("impressionIndex", false);
            c18540b0.m24721j("impressionTimes", true);
            c18540b0.m24721j("impressionParentId", true);
            c18540b0.m24721j("searchTerm", true);
            c18540b0.m24721j("actionDetails", false);
            c18540b0.m24721j("badges", false);
            c18540b0.m24721j("viewedInfo", true);
            c18540b0.m24721j("marketing", true);
            c18540b0.m24721j("modelSource", true);
            c18540b0.m24721j("name", true);
            c18540b0.m24721j("kind", true);
            c18540b0.m24721j("heading", true);
            c18540b0.m24721j(AMSException.ErrorDescription, true);
            c18540b0.m24721j("motionAvailable", true);
            c18540b0.m24721j("motionActive", true);
            c18540b0.m24721j(Event.PAGE_DATA_SET_ID, true);
            descriptor = c18540b0;
        }

        @Override // fk.InterfaceC18513C
        public final InterfaceC10091c<?>[] childSerializers() {
            InterfaceC10091c<?>[] interfaceC10091cArr = C3931c.f13378v;
            C18566o0 c18566o0 = C18566o0.f59891a;
            InterfaceC10091c<?> interfaceC10091cM14870b = C10375a.m14870b(c18566o0);
            C18521J c18521j = C18521J.f59822a;
            InterfaceC10091c<?> interfaceC10091cM14870b2 = C10375a.m14870b(c18566o0);
            InterfaceC10091c<?> interfaceC10091cM14870b3 = C10375a.m14870b(c18566o0);
            InterfaceC10091c<?> interfaceC10091c = interfaceC10091cArr[5];
            InterfaceC10091c<?> interfaceC10091cM14870b4 = C10375a.m14870b(c18521j);
            InterfaceC10091c<?> interfaceC10091cM14870b5 = C10375a.m14870b(c18566o0);
            InterfaceC10091c<?> interfaceC10091cM14870b6 = C10375a.m14870b(interfaceC10091cArr[8]);
            InterfaceC10091c<?> interfaceC10091cM14870b7 = C10375a.m14870b(interfaceC10091cArr[9]);
            InterfaceC10091c<?> interfaceC10091cM14870b8 = C10375a.m14870b(interfaceC10091cArr[10]);
            InterfaceC10091c<?> interfaceC10091cM14870b9 = C10375a.m14870b(d.a.f13420a);
            InterfaceC10091c<?> interfaceC10091cM14870b10 = C10375a.m14870b(c18566o0);
            InterfaceC10091c<?> interfaceC10091cM14870b11 = C10375a.m14870b(c18566o0);
            InterfaceC10091c<?> interfaceC10091cM14870b12 = C10375a.m14870b(c18566o0);
            InterfaceC10091c<?> interfaceC10091cM14870b13 = C10375a.m14870b(c18566o0);
            InterfaceC10091c<?> interfaceC10091cM14870b14 = C10375a.m14870b(c18566o0);
            InterfaceC10091c<?> interfaceC10091cM14870b15 = C10375a.m14870b(c18566o0);
            C18551h c18551h = C18551h.f59868a;
            return new InterfaceC10091c[]{interfaceC10091cM14870b, c18521j, interfaceC10091cM14870b2, interfaceC10091cM14870b3, c18521j, interfaceC10091c, interfaceC10091cM14870b4, interfaceC10091cM14870b5, interfaceC10091cM14870b6, interfaceC10091cM14870b7, interfaceC10091cM14870b8, interfaceC10091cM14870b9, interfaceC10091cM14870b10, interfaceC10091cM14870b11, interfaceC10091cM14870b12, interfaceC10091cM14870b13, interfaceC10091cM14870b14, c18551h, c18551h, interfaceC10091cM14870b15};
        }

        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v8 */
        /* JADX WARN: Type inference failed for: r1v9, types: [N8.c$d, java.lang.String, java.util.List<java.util.Map<java.lang.String, java.lang.Long>>] */
        @Override // p569bk.InterfaceC10090b
        public final Object deserialize(InterfaceC18340c decoder) {
            ?? r10;
            boolean z10;
            C19981l.m26525g(decoder, "decoder");
            InterfaceC18177e interfaceC18177e = descriptor;
            InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
            InterfaceC10091c<Object>[] interfaceC10091cArr = C3931c.f13378v;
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
            int iMo1927C = 0;
            int iMo1927C2 = 0;
            String str8 = null;
            String str9 = null;
            boolean zMo1930K = false;
            boolean zMo1930K2 = false;
            String str10 = null;
            while (z11) {
                List<Long> list3 = list2;
                int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(interfaceC18177e);
                switch (iMo24451v0) {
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
                        str8 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 0, C18566o0.f59891a, str11);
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
                        iMo1927C2 = interfaceC18338aMo24117e.mo1927C(interfaceC18177e, 1);
                        i10 |= 2;
                        list2 = list3;
                        str3 = str3;
                        str4 = str4;
                        str5 = str5;
                        str10 = str10;
                        str2 = str2;
                        break;
                    case 2:
                        str9 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 2, C18566o0.f59891a, str9);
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
                        str10 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 3, C18566o0.f59891a, str10);
                        i10 |= 8;
                        list2 = list3;
                        num = num;
                        str2 = str2;
                        str4 = str4;
                        str5 = str5;
                        break;
                    case 4:
                        iMo1927C = interfaceC18338aMo24117e.mo1927C(interfaceC18177e, 4);
                        i10 |= 16;
                        list2 = list3;
                        str4 = str4;
                        str5 = str5;
                        break;
                    case 5:
                        list2 = (List) interfaceC18338aMo24117e.mo1946i0(interfaceC18177e, 5, interfaceC10091cArr[5], list3);
                        i10 |= 32;
                        num = num;
                        str4 = str4;
                        str5 = str5;
                        break;
                    case 6:
                        str5 = str5;
                        num = (Integer) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 6, C18521J.f59822a, num);
                        i10 |= 64;
                        list2 = list3;
                        str5 = str5;
                        break;
                    case 7:
                        str7 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 7, C18566o0.f59891a, str7);
                        i10 |= 128;
                        list2 = list3;
                        num = num;
                        break;
                    case 8:
                        map = (Map) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 8, interfaceC10091cArr[8], map);
                        i10 |= 256;
                        list2 = list3;
                        num = num;
                        break;
                    case 9:
                        map2 = (Map) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 9, interfaceC10091cArr[9], map2);
                        i10 |= 512;
                        list2 = list3;
                        num = num;
                        break;
                    case 10:
                        list = (List) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 10, interfaceC10091cArr[10], list);
                        i10 |= 1024;
                        list2 = list3;
                        num = num;
                        break;
                    case 11:
                        dVar = (d) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 11, d.a.f13420a, dVar);
                        i10 |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                        list2 = list3;
                        num = num;
                        break;
                    case 12:
                        str = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 12, C18566o0.f59891a, str);
                        i10 |= 4096;
                        list2 = list3;
                        num = num;
                        break;
                    case 13:
                        str6 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 13, C18566o0.f59891a, str6);
                        i10 |= C16311C.ROLE_FLAG_EASY_TO_READ;
                        list2 = list3;
                        num = num;
                        break;
                    case 14:
                        str3 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 14, C18566o0.f59891a, str3);
                        i10 |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                        list2 = list3;
                        num = num;
                        break;
                    case 15:
                        str2 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 15, C18566o0.f59891a, str2);
                        i10 |= 32768;
                        list2 = list3;
                        num = num;
                        break;
                    case 16:
                        str4 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 16, C18566o0.f59891a, str4);
                        i10 |= C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        list2 = list3;
                        num = num;
                        break;
                    case 17:
                        zMo1930K = interfaceC18338aMo24117e.mo1930K(interfaceC18177e, 17);
                        i10 |= 131072;
                        list2 = list3;
                        break;
                    case 18:
                        zMo1930K2 = interfaceC18338aMo24117e.mo1930K(interfaceC18177e, 18);
                        i10 |= 262144;
                        list2 = list3;
                        break;
                    case 19:
                        str5 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 19, C18566o0.f59891a, str5);
                        i10 |= 524288;
                        list2 = list3;
                        num = num;
                        break;
                    default:
                        throw new C10099k(iMo24451v0);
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
            interfaceC18338aMo24117e.mo3436c(interfaceC18177e);
            if (799 != (i10 & 799)) {
                C2933e.m4762h(i10, 799, descriptor);
                throw null;
            }
            C3931c c3931c = new C3931c();
            c3931c.f13379a = str12;
            c3931c.f13380b = iMo1927C2;
            c3931c.f13381c = str19;
            c3931c.f13382d = str17;
            c3931c.f13383e = iMo1927C;
            if ((i10 & 32) == 0) {
                c3931c.f13384f = new ArrayList();
            } else {
                c3931c.f13384f = list4;
            }
            if ((i10 & 64) == 0) {
                r10 = 0;
                c3931c.f13385g = null;
            } else {
                r10 = 0;
                c3931c.f13385g = num2;
            }
            if ((i10 & 128) == 0) {
                c3931c.f13386h = r10;
            } else {
                c3931c.f13386h = str7;
            }
            c3931c.f13387i = map;
            c3931c.f13388j = map2;
            if ((i10 & 1024) == 0) {
                c3931c.f13389k = r10;
            } else {
                c3931c.f13389k = list;
            }
            if ((i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 0) {
                c3931c.f13390l = r10;
            } else {
                c3931c.f13390l = dVar;
            }
            if ((i10 & 4096) == 0) {
                c3931c.f13391m = r10;
            } else {
                c3931c.f13391m = str;
            }
            if ((i10 & C16311C.ROLE_FLAG_EASY_TO_READ) == 0) {
                c3931c.f13392n = r10;
            } else {
                c3931c.f13392n = str13;
            }
            if ((i10 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) == 0) {
                c3931c.f13393o = r10;
            } else {
                c3931c.f13393o = str18;
            }
            if ((i10 & 32768) == 0) {
                c3931c.f13394p = r10;
            } else {
                c3931c.f13394p = str14;
            }
            if ((i10 & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) == 0) {
                c3931c.f13395q = r10;
            } else {
                c3931c.f13395q = str15;
            }
            if ((i10 & 131072) == 0) {
                z10 = false;
                c3931c.f13396r = false;
            } else {
                z10 = false;
                c3931c.f13396r = zMo1930K;
            }
            if ((i10 & 262144) == 0) {
                c3931c.f13397s = z10;
            } else {
                c3931c.f13397s = zMo1930K2;
            }
            if ((i10 & 524288) == 0) {
                c3931c.f13398t = null;
            } else {
                c3931c.f13398t = str16;
            }
            c3931c.f13399u = z10;
            return c3931c;
        }

        @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
        public final InterfaceC18177e getDescriptor() {
            return descriptor;
        }

        @Override // p569bk.InterfaceC10098j
        public final void serialize(InterfaceC18341d encoder, Object obj) {
            C3931c value = (C3931c) obj;
            C19981l.m26525g(encoder, "encoder");
            C19981l.m26525g(value, "value");
            InterfaceC18177e interfaceC18177e = descriptor;
            InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
            c cVar = C3931c.Companion;
            C18566o0 c18566o0 = C18566o0.f59891a;
            interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 0, c18566o0, value.f13379a);
            interfaceC18339bMo24118e.mo3433Y(1, value.f13380b, interfaceC18177e);
            interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 2, c18566o0, value.f13381c);
            interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 3, c18566o0, value.f13382d);
            interfaceC18339bMo24118e.mo3433Y(4, value.f13383e, interfaceC18177e);
            boolean zMo24452u0 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
            InterfaceC10091c<Object>[] interfaceC10091cArr = C3931c.f13378v;
            List<Long> list = value.f13384f;
            if (zMo24452u0 || !C19981l.m26521c(list, new ArrayList())) {
                interfaceC18339bMo24118e.mo3458v(interfaceC18177e, 5, interfaceC10091cArr[5], list);
            }
            if (interfaceC18339bMo24118e.mo24452u0(interfaceC18177e) || value.f13385g != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 6, C18521J.f59822a, value.f13385g);
            }
            if (interfaceC18339bMo24118e.mo24452u0(interfaceC18177e) || value.f13386h != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 7, c18566o0, value.f13386h);
            }
            interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 8, interfaceC10091cArr[8], value.f13387i);
            interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 9, interfaceC10091cArr[9], value.f13388j);
            if (interfaceC18339bMo24118e.mo24452u0(interfaceC18177e) || value.f13389k != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 10, interfaceC10091cArr[10], value.f13389k);
            }
            if (interfaceC18339bMo24118e.mo24452u0(interfaceC18177e) || value.f13390l != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 11, d.a.f13420a, value.f13390l);
            }
            if (interfaceC18339bMo24118e.mo24452u0(interfaceC18177e) || value.f13391m != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 12, c18566o0, value.f13391m);
            }
            boolean zMo24452u1 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
            String str = value.f13392n;
            if (zMo24452u1 || str != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 13, c18566o0, str);
            }
            boolean zMo24452u2 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
            String str2 = value.f13393o;
            if (zMo24452u2 || str2 != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 14, c18566o0, str2);
            }
            if (interfaceC18339bMo24118e.mo24452u0(interfaceC18177e) || value.f13394p != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 15, c18566o0, value.f13394p);
            }
            if (interfaceC18339bMo24118e.mo24452u0(interfaceC18177e) || value.f13395q != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 16, c18566o0, value.f13395q);
            }
            if (interfaceC18339bMo24118e.mo24452u0(interfaceC18177e) || value.f13396r) {
                interfaceC18339bMo24118e.mo3462y(interfaceC18177e, 17, value.f13396r);
            }
            if (interfaceC18339bMo24118e.mo24452u0(interfaceC18177e) || value.f13397s) {
                interfaceC18339bMo24118e.mo3462y(interfaceC18177e, 18, value.f13397s);
            }
            if (interfaceC18339bMo24118e.mo24452u0(interfaceC18177e) || value.f13398t != null) {
                interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 19, c18566o0, value.f13398t);
            }
            interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
        }
    }

    /* JADX INFO: renamed from: N8.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public String f13401a;

        /* JADX INFO: renamed from: b */
        public String f13402b;

        /* JADX INFO: renamed from: c */
        public String f13403c;

        /* JADX INFO: renamed from: d */
        public int f13404d;

        /* JADX INFO: renamed from: f */
        public d f13406f;

        /* JADX INFO: renamed from: h */
        public String f13408h;

        /* JADX INFO: renamed from: i */
        public String f13409i;

        /* JADX INFO: renamed from: j */
        public String f13410j;

        /* JADX INFO: renamed from: k */
        public String f13411k;

        /* JADX INFO: renamed from: l */
        public boolean f13412l;

        /* JADX INFO: renamed from: m */
        public boolean f13413m;

        /* JADX INFO: renamed from: n */
        public String f13414n;

        /* JADX INFO: renamed from: o */
        public Map<String, Boolean> f13415o;

        /* JADX INFO: renamed from: e */
        public final ArrayList f13405e = new ArrayList();

        /* JADX INFO: renamed from: g */
        public final ArrayList f13407g = new ArrayList(1);

        /* JADX INFO: renamed from: a */
        public final C3931c m6022a() {
            String str = this.f13401a;
            String str2 = this.f13402b;
            String str3 = this.f13403c;
            int i10 = this.f13404d;
            ArrayList impressionTimes = this.f13405e;
            Map<String, Boolean> map = this.f13415o;
            String str4 = this.f13408h;
            String str5 = this.f13409i;
            ArrayList arrayList = this.f13407g;
            C19981l.m26525g(impressionTimes, "impressionTimes");
            C3931c c3931c = new C3931c();
            new ArrayList();
            c3931c.f13379a = str;
            c3931c.f13380b = 0;
            c3931c.f13381c = str2;
            c3931c.f13382d = str3;
            c3931c.f13383e = i10;
            c3931c.f13384f = impressionTimes;
            c3931c.f13385g = null;
            c3931c.f13387i = null;
            c3931c.f13388j = map;
            c3931c.f13392n = str4;
            c3931c.f13393o = str5;
            c3931c.f13389k = arrayList;
            c3931c.f13394p = this.f13410j;
            c3931c.f13395q = this.f13411k;
            c3931c.f13396r = this.f13412l;
            c3931c.f13397s = this.f13413m;
            c3931c.f13390l = this.f13406f;
            c3931c.f13391m = null;
            c3931c.f13386h = null;
            c3931c.f13398t = this.f13414n;
            return c3931c;
        }

        /* JADX INFO: renamed from: b */
        public final void m6023b(long j10) {
            ArrayList arrayList = this.f13407g;
            if (arrayList.isEmpty()) {
                HashMap map = new HashMap();
                map.put("s", Long.valueOf(j10));
                arrayList.add(map);
            }
        }
    }

    /* JADX INFO: renamed from: N8.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        /* JADX INFO: renamed from: a */
        public static String m6024a(int i10) {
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

        /* JADX INFO: renamed from: b */
        public static String m6025b(MediaEntity mediaEntity) {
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
                    C19981l.m26522d(attributes);
                    if (attributes.getArtistName() == null) {
                        return TypesKt.NO_RELATIONSHIP_TYPE;
                    }
                    Attributes attributes2 = mediaEntity.getAttributes();
                    C19981l.m26522d(attributes2);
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
            C19981l.m26522d(attributes3);
            return attributes3.getArtistName();
        }

        /* JADX INFO: renamed from: c */
        public static boolean m6026c(MediaEntity mediaEntity) {
            if (mediaEntity == null) {
                return false;
            }
            int contentType = mediaEntity.getContentType();
            return contentType == 1 || contentType == 2 || contentType == 3 || contentType == 4 || contentType == 9 || contentType == 14 || contentType == 27 || contentType == 42 || contentType == 30 || contentType == 31;
        }

        public final InterfaceC10091c<C3931c> serializer() {
            return a.f13400a;
        }
    }

    /* JADX INFO: renamed from: N8.c$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC10096h
    public static final class d {
        public static final b Companion = new b();

        /* JADX INFO: renamed from: a */
        public String f13416a;

        /* JADX INFO: renamed from: b */
        public String f13417b;

        /* JADX INFO: renamed from: c */
        public String f13418c;

        /* JADX INFO: renamed from: d */
        public String f13419d;

        /* JADX INFO: renamed from: N8.c$d$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC8527d
        public /* synthetic */ class a implements InterfaceC18513C<d> {

            /* JADX INFO: renamed from: a */
            public static final a f13420a;
            private static final InterfaceC18177e descriptor;

            static {
                a aVar = new a();
                f13420a = aVar;
                C18540b0 c18540b0 = new C18540b0("com.apple.android.music.figarometrics.Impression.Marketing", aVar, 4);
                c18540b0.m24721j("marketingItemId", true);
                c18540b0.m24721j("offerDecisionId", true);
                c18540b0.m24721j("notificationId", true);
                c18540b0.m24721j(PlayerConstants.KEY_ITEMID, true);
                descriptor = c18540b0;
            }

            @Override // fk.InterfaceC18513C
            public final InterfaceC10091c<?>[] childSerializers() {
                C18566o0 c18566o0 = C18566o0.f59891a;
                return new InterfaceC10091c[]{C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0)};
            }

            @Override // p569bk.InterfaceC10090b
            public final Object deserialize(InterfaceC18340c decoder) {
                C19981l.m26525g(decoder, "decoder");
                InterfaceC18177e interfaceC18177e = descriptor;
                InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
                boolean z10 = true;
                int i10 = 0;
                String str = null;
                String str2 = null;
                String str3 = null;
                String str4 = null;
                while (z10) {
                    int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(interfaceC18177e);
                    if (iMo24451v0 == -1) {
                        z10 = false;
                    } else if (iMo24451v0 == 0) {
                        str = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 0, C18566o0.f59891a, str);
                        i10 |= 1;
                    } else if (iMo24451v0 == 1) {
                        str2 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 1, C18566o0.f59891a, str2);
                        i10 |= 2;
                    } else if (iMo24451v0 == 2) {
                        str3 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 2, C18566o0.f59891a, str3);
                        i10 |= 4;
                    } else {
                        if (iMo24451v0 != 3) {
                            throw new C10099k(iMo24451v0);
                        }
                        str4 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 3, C18566o0.f59891a, str4);
                        i10 |= 8;
                    }
                }
                interfaceC18338aMo24117e.mo3436c(interfaceC18177e);
                d dVar = new d();
                if ((i10 & 1) == 0) {
                    dVar.f13416a = null;
                } else {
                    dVar.f13416a = str;
                }
                if ((i10 & 2) == 0) {
                    dVar.f13417b = null;
                } else {
                    dVar.f13417b = str2;
                }
                if ((i10 & 4) == 0) {
                    dVar.f13418c = null;
                } else {
                    dVar.f13418c = str3;
                }
                if ((i10 & 8) == 0) {
                    dVar.f13419d = null;
                    return dVar;
                }
                dVar.f13419d = str4;
                return dVar;
            }

            @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
            public final InterfaceC18177e getDescriptor() {
                return descriptor;
            }

            @Override // p569bk.InterfaceC10098j
            public final void serialize(InterfaceC18341d encoder, Object obj) {
                d value = (d) obj;
                C19981l.m26525g(encoder, "encoder");
                C19981l.m26525g(value, "value");
                InterfaceC18177e interfaceC18177e = descriptor;
                InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
                b bVar = d.Companion;
                if (interfaceC18339bMo24118e.mo24452u0(interfaceC18177e) || value.f13416a != null) {
                    interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 0, C18566o0.f59891a, value.f13416a);
                }
                if (interfaceC18339bMo24118e.mo24452u0(interfaceC18177e) || value.f13417b != null) {
                    interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 1, C18566o0.f59891a, value.f13417b);
                }
                boolean zMo24452u0 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
                String str = value.f13418c;
                if (zMo24452u0 || str != null) {
                    interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 2, C18566o0.f59891a, str);
                }
                boolean zMo24452u1 = interfaceC18339bMo24118e.mo24452u0(interfaceC18177e);
                String str2 = value.f13419d;
                if (zMo24452u1 || str2 != null) {
                    interfaceC18339bMo24118e.mo3434Z(interfaceC18177e, 3, C18566o0.f59891a, str2);
                }
                interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
            }
        }

        /* JADX INFO: renamed from: N8.c$d$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b {
            public final InterfaceC10091c<d> serializer() {
                return a.f13420a;
            }
        }
    }

    static {
        C18529S c18529s = C18529S.f59830a;
        C18545e c18545e = new C18545e(c18529s);
        C18566o0 c18566o0 = C18566o0.f59891a;
        f13378v = new InterfaceC10091c[]{null, null, null, null, null, c18545e, null, null, new C18523L(c18566o0, c18566o0), new C18523L(c18566o0, C18551h.f59868a), new C18545e(new C18523L(c18566o0, c18529s)), null, null, null, null, null, null, null, null, null};
    }

    public C3931c() {
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public final void m6021a() {
        if (this.f13389k == null) {
            this.f13389k = new ArrayList();
        }
        HashMap map = new HashMap();
        map.put("s", Long.valueOf(System.currentTimeMillis()));
        List<Map<String, Long>> list = this.f13389k;
        C19981l.m26522d(list);
        list.add(map);
    }
}
