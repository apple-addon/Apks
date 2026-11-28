package p420U1;

import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.firebase.messaging.Constants;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p000A.C0004e;
import p150H.C1787a;
import p170I.C2084W;
import p499Y1.C7888a;
import p499Y1.C7890c;
import p499Y1.C7892e;
import p499Y1.C7893f;
import p499Y1.C7894g;
import p499Y1.C7895h;
import p519Z1.C8042a;
import p519Z1.C8043b;
import p519Z1.C8047f;
import p541a2.C8380c;
import p541a2.C8381d;
import p541a2.C8383f;
import p541a2.C8384g;
import p541a2.C8386i;
import p541a2.C8387j;

/* JADX INFO: renamed from: U1.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6565j {

    /* JADX INFO: renamed from: a */
    public final C7893f f22074a;

    /* JADX INFO: renamed from: b */
    public int f22075b;

    /* JADX INFO: renamed from: c */
    public final int f22076c;

    /* JADX INFO: renamed from: d */
    public int f22077d;

    /* JADX INFO: renamed from: U1.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Object f22078a;

        /* JADX INFO: renamed from: b */
        public final int f22079b;

        /* JADX INFO: renamed from: c */
        public final AbstractC6550D f22080c;

        public a(Object obj, int i10, AbstractC6550D abstractC6550D) {
            this.f22078a = obj;
            this.f22079b = i10;
            this.f22080c = abstractC6550D;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C19981l.m26521c(this.f22078a, aVar.f22078a) && this.f22079b == aVar.f22079b && this.f22080c.equals(aVar.f22080c);
        }

        public final int hashCode() {
            return this.f22080c.hashCode() + C2084W.m3470a(this.f22079b, this.f22078a.hashCode() * 31, 31);
        }

        public final String toString() {
            return "HorizontalAnchor(id=" + this.f22078a + ", index=" + this.f22079b + ", reference=" + this.f22080c + ')';
        }
    }

    /* JADX INFO: renamed from: U1.j$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final Object f22081a;

        /* JADX INFO: renamed from: b */
        public final int f22082b;

        /* JADX INFO: renamed from: c */
        public final AbstractC6550D f22083c;

        public b(Object obj, int i10, AbstractC6550D abstractC6550D) {
            this.f22081a = obj;
            this.f22082b = i10;
            this.f22083c = abstractC6550D;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return C19981l.m26521c(this.f22081a, bVar.f22081a) && this.f22082b == bVar.f22082b && C19981l.m26521c(this.f22083c, bVar.f22083c);
        }

        public final int hashCode() {
            return this.f22083c.hashCode() + C2084W.m3470a(this.f22082b, this.f22081a.hashCode() * 31, 31);
        }

        public final String toString() {
            return "VerticalAnchor(id=" + this.f22081a + ", index=" + this.f22082b + ", reference=" + this.f22083c + ')';
        }
    }

    public AbstractC6565j(C7893f c7893f) {
        new ArrayList();
        this.f22074a = c7893f != null ? c7893f.mo10357e() : new C7893f(new char[0]);
        this.f22076c = ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
        this.f22077d = ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01cb A[PHI: r30
      0x01cb: PHI (r30v22 java.util.Iterator<java.lang.String>) = 
      (r30v8 java.util.Iterator<java.lang.String>)
      (r30v9 java.util.Iterator<java.lang.String>)
      (r30v10 java.util.Iterator<java.lang.String>)
      (r30v11 java.util.Iterator<java.lang.String>)
      (r30v12 java.util.Iterator<java.lang.String>)
      (r30v13 java.util.Iterator<java.lang.String>)
      (r30v14 java.util.Iterator<java.lang.String>)
      (r30v15 java.util.Iterator<java.lang.String>)
      (r30v16 java.util.Iterator<java.lang.String>)
      (r30v17 java.util.Iterator<java.lang.String>)
      (r30v18 java.util.Iterator<java.lang.String>)
      (r30v19 java.util.Iterator<java.lang.String>)
      (r30v20 java.util.Iterator<java.lang.String>)
      (r30v23 java.util.Iterator<java.lang.String>)
     binds: [B:150:0x0280, B:146:0x0273, B:142:0x0266, B:138:0x0259, B:134:0x024c, B:130:0x023f, B:126:0x0232, B:122:0x0223, B:118:0x0215, B:114:0x0205, B:110:0x01f5, B:106:0x01e7, B:102:0x01d7, B:99:0x01c9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:194:0x039b  */
    /* JADX WARN: Code duplicated, block: B:196:0x039f  */
    /* JADX WARN: Code duplicated, block: B:200:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:202:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:206:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:208:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:231:0x0499 A[Catch: NumberFormatException -> 0x0405, TryCatch #0 {NumberFormatException -> 0x0405, blocks: (B:229:0x048b, B:231:0x0499, B:232:0x049f, B:234:0x04a7), top: B:819:0x048b }] */
    /* JADX WARN: Code duplicated, block: B:234:0x04a7 A[Catch: NumberFormatException -> 0x0405, TRY_LEAVE, TryCatch #0 {NumberFormatException -> 0x0405, blocks: (B:229:0x048b, B:231:0x0499, B:232:0x049f, B:234:0x04a7), top: B:819:0x048b }] */
    /* JADX WARN: Code duplicated, block: B:248:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:258:0x056f  */
    /* JADX WARN: Code duplicated, block: B:281:0x05d8 A[PHI: r3
      0x05d8: PHI (r3v98 java.lang.String) = (r3v97 java.lang.String), (r3v99 java.lang.String) binds: [B:280:0x05d6, B:276:0x05c9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:301:0x0661 A[Catch: NumberFormatException -> 0x05ee, TryCatch #5 {NumberFormatException -> 0x05ee, blocks: (B:299:0x0653, B:301:0x0661, B:302:0x0667, B:304:0x066f), top: B:829:0x0653 }] */
    /* JADX WARN: Code duplicated, block: B:304:0x066f A[Catch: NumberFormatException -> 0x05ee, TRY_LEAVE, TryCatch #5 {NumberFormatException -> 0x05ee, blocks: (B:299:0x0653, B:301:0x0661, B:302:0x0667, B:304:0x066f), top: B:829:0x0653 }] */
    /* JADX WARN: Code duplicated, block: B:315:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d3 A[PHI: r28
      0x00d3: PHI (r28v22 java.lang.String) = 
      (r28v10 java.lang.String)
      (r28v11 java.lang.String)
      (r28v12 java.lang.String)
      (r28v13 java.lang.String)
      (r28v14 java.lang.String)
      (r28v15 java.lang.String)
      (r28v16 java.lang.String)
      (r28v17 java.lang.String)
      (r28v18 java.lang.String)
      (r28v23 java.lang.String)
     binds: [B:74:0x014f, B:70:0x0144, B:66:0x0137, B:62:0x012c, B:58:0x0121, B:54:0x0114, B:50:0x0107, B:46:0x00fa, B:42:0x00ec, B:35:0x00d1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:467:0x0946  */
    /* JADX WARN: Code duplicated, block: B:469:0x094e  */
    /* JADX WARN: Code duplicated, block: B:470:0x0954  */
    /* JADX WARN: Code duplicated, block: B:471:0x095a  */
    /* JADX WARN: Code duplicated, block: B:680:0x0d8c  */
    /* JADX WARN: Code duplicated, block: B:781:0x107d A[PHI: r8
      0x107d: PHI (r8v21 java.lang.String) = (r8v20 java.lang.String), (r8v22 java.lang.String) binds: [B:780:0x107b, B:776:0x106c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x0063 A[PHI: r24
      0x0063: PHI (r24v20 java.lang.String) = (r24v1 java.lang.String), (r24v2 java.lang.String), (r24v3 java.lang.String), (r24v21 java.lang.String) binds: [B:18:0x0088, B:14:0x007b, B:10:0x006e, B:7:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    public final void m8857a(C6553G c6553g) throws C7894g {
        String str;
        byte b10;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        int i10;
        C7893f c7893f;
        String strM10351M;
        C7893f c7893f2;
        String strM10351M2;
        String str11;
        C7893f c7893f3;
        Iterator<String> it;
        String str12;
        String strM10350K;
        byte b11;
        String strM10360f;
        int iMo10362n;
        Iterator<String> it2;
        float fMo10362n;
        float fM10346F;
        float fM10346F2;
        float fM10346F3;
        String str13;
        byte b12;
        Iterator<String> it3;
        int i11;
        C7888a c7888a;
        float fM10344D;
        float fM3560a;
        float f10;
        float fM3560a2;
        float fM3560a3;
        float fM10344D2;
        String strM10360f2;
        byte b13;
        Iterator<String> it4;
        byte b14;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String strM10360f3;
        String str19;
        String strM10349J;
        Float fValueOf;
        Float f11;
        byte b15;
        String strM10360f4;
        String strM10349J2;
        String strM10349J3;
        float fMo10362n2;
        float f12;
        float fM10346F4;
        float fM10346F5;
        Float fValueOf2;
        Float f13;
        C7888a c7888a2;
        String str20;
        float fM10344D3;
        float fM3560a4;
        float fM3560a5;
        String str21 = "hGuideline";
        String str22 = "hFlow";
        String str23 = "hChain";
        String str24 = "vGuideline";
        String str25 = "type";
        String str26 = TtmlNode.START;
        String str27 = TtmlNode.END;
        String str28 = "bottom";
        byte b16 = -1;
        C8043b.d dVar = new C8043b.d();
        dVar.f27967a = new HashMap<>();
        dVar.f27968b = new HashMap<>();
        dVar.f27969c = new HashMap<>();
        C7893f c7893f4 = this.f22074a;
        for (String str29 : c7893f4.m10353O()) {
            C7890c c7890cM10343B = c7893f4.m10343B(str29);
            str29.getClass();
            C7893f c7893f5 = c7893f4;
            switch (str29.hashCode()) {
                case -1824489883:
                    str = str26;
                    if (str29.equals("Helpers")) {
                        b10 = 0;
                    } else {
                        b10 = -1;
                    }
                    break;
                case 1875016085:
                    str = str26;
                    if (str29.equals("Generate")) {
                        b10 = 1;
                    } else {
                        b10 = -1;
                    }
                    break;
                case 1921490263:
                    str = str26;
                    if (str29.equals("Variables")) {
                        b10 = 2;
                    } else {
                        b10 = -1;
                    }
                    break;
                default:
                    str = str26;
                    b10 = -1;
                    break;
            }
            switch (b10) {
                case 0:
                    str2 = str21;
                    str3 = str22;
                    str4 = str23;
                    str24 = str24;
                    str25 = str25;
                    str5 = str28;
                    str6 = str;
                    str7 = str27;
                    if (c7890cM10343B instanceof C7888a) {
                        C7888a c7888a3 = (C7888a) c7890cM10343B;
                        int i12 = 0;
                        while (i12 < c7888a3.f26950e.size()) {
                            C7890c c7890cM10342A = c7888a3.m10342A(i12);
                            if (c7890cM10342A instanceof C7888a) {
                                C7888a c7888a4 = (C7888a) c7890cM10342A;
                                if (c7888a4.f26950e.size() > 1) {
                                    String strM10349J4 = c7888a4.m10349J(0);
                                    strM10349J4.getClass();
                                    switch (strM10349J4.hashCode()) {
                                        case -1785507558:
                                            str8 = str2;
                                            str9 = str24;
                                            str10 = str4;
                                            b16 = strM10349J4.equals(str9) ? (byte) 0 : (byte) -1;
                                            break;
                                        case -1252464839:
                                            str8 = str2;
                                            str10 = str4;
                                            if (strM10349J4.equals(str10)) {
                                                str9 = str24;
                                                b16 = 1;
                                            } else {
                                                b16 = -1;
                                                str9 = str24;
                                            }
                                            break;
                                        case -851656725:
                                            str8 = str2;
                                            if (strM10349J4.equals("vChain")) {
                                                str9 = str24;
                                                str10 = str4;
                                                b16 = 2;
                                            } else {
                                                str9 = str24;
                                                str10 = str4;
                                            }
                                            break;
                                        case 965681512:
                                            str8 = str2;
                                            if (strM10349J4.equals(str8)) {
                                                str9 = str24;
                                                str10 = str4;
                                                b16 = 3;
                                            } else {
                                                str9 = str24;
                                                str10 = str4;
                                            }
                                            break;
                                        default:
                                            str8 = str2;
                                            str9 = str24;
                                            str10 = str4;
                                            break;
                                    }
                                    switch (b16) {
                                        case 0:
                                            i10 = 1;
                                            C7890c c7890cM10342A2 = c7888a4.m10342A(1);
                                            if ((c7890cM10342A2 instanceof C7893f) && (strM10351M = (c7893f = (C7893f) c7890cM10342A2).m10351M("id")) != null) {
                                                C8043b.m10586f(1, c6553g, strM10351M, c7893f);
                                            }
                                            break;
                                        case 1:
                                            i10 = 1;
                                            C8043b.m10582b(0, c6553g, dVar, c7888a4);
                                            break;
                                        case 2:
                                            i10 = 1;
                                            C8043b.m10582b(1, c6553g, dVar, c7888a4);
                                            break;
                                        case 3:
                                            C7890c c7890cM10342A3 = c7888a4.m10342A(1);
                                            if ((c7890cM10342A3 instanceof C7893f) && (strM10351M2 = (c7893f2 = (C7893f) c7890cM10342A3).m10351M("id")) != null) {
                                                C8043b.m10586f(0, c6553g, strM10351M2, c7893f2);
                                            }
                                            i10 = 1;
                                            break;
                                    }
                                } else {
                                    i10 = 1;
                                    str8 = str2;
                                    str9 = str24;
                                    str10 = str4;
                                }
                                i12 += i10;
                                str2 = str8;
                                str4 = str10;
                                str24 = str9;
                            } else {
                                str8 = str2;
                                str9 = str24;
                                str10 = str4;
                            }
                            i10 = 1;
                            i12 += i10;
                            str2 = str8;
                            str4 = str10;
                            str24 = str9;
                        }
                    }
                    c7893f4 = c7893f5;
                    str21 = str2;
                    str23 = str4;
                    str27 = str7;
                    str22 = str3;
                    str25 = str25;
                    str26 = str6;
                    str24 = str24;
                    str28 = str5;
                    break;
                case 1:
                    str2 = str21;
                    str3 = str22;
                    str4 = str23;
                    str24 = str24;
                    str25 = str25;
                    str5 = str28;
                    str6 = str;
                    str7 = str27;
                    if (c7890cM10343B instanceof C7893f) {
                        C7893f c7893f6 = (C7893f) c7890cM10343B;
                        for (String str30 : c7893f6.m10353O()) {
                            C7890c c7890cM10343B2 = c7893f6.m10343B(str30);
                            HashMap<String, ArrayList<String>> map = dVar.f27969c;
                            ArrayList<String> arrayList = map.containsKey(str30) ? map.get(str30) : null;
                            if (arrayList != null && (c7890cM10343B2 instanceof C7893f)) {
                                Iterator<String> it5 = arrayList.iterator();
                                while (it5.hasNext()) {
                                    C8043b.m10587g(c6553g, dVar, it5.next(), (C7893f) c7890cM10343B2);
                                }
                            }
                        }
                    }
                    c7893f4 = c7893f5;
                    str21 = str2;
                    str23 = str4;
                    str27 = str7;
                    str22 = str3;
                    str25 = str25;
                    str26 = str6;
                    str24 = str24;
                    str28 = str5;
                    break;
                case 2:
                    str2 = str21;
                    str3 = str22;
                    str4 = str23;
                    str24 = str24;
                    str25 = str25;
                    str11 = str27;
                    str5 = str28;
                    str6 = str;
                    if (c7890cM10343B instanceof C7893f) {
                        C7893f c7893f7 = (C7893f) c7890cM10343B;
                        Iterator<String> it6 = c7893f7.m10353O().iterator();
                        while (it6.hasNext()) {
                            String next = it6.next();
                            C7890c c7890cM10343B3 = c7893f7.m10343B(next);
                            if (c7890cM10343B3 instanceof C7892e) {
                                dVar.f27967a.put(next, Integer.valueOf(c7890cM10343B3.mo10362n()));
                            } else {
                                if (c7890cM10343B3 instanceof C7893f) {
                                    C7893f c7893f8 = (C7893f) c7890cM10343B3;
                                    if (c7893f8.m10352N(Constants.MessagePayloadKeys.FROM) && c7893f8.m10352N("to")) {
                                        float fM10588a = dVar.m10588a(c7893f8.m10343B(Constants.MessagePayloadKeys.FROM));
                                        float fM10588a2 = dVar.m10588a(c7893f8.m10343B("to"));
                                        String strM10351M3 = c7893f8.m10351M("prefix");
                                        String strM10351M4 = c7893f8.m10351M("postfix");
                                        HashMap<String, C8043b.b> map2 = dVar.f27968b;
                                        if (map2.containsKey(next)) {
                                            map2.get(next);
                                        }
                                        c7893f3 = c7893f7;
                                        C8043b.a aVar = new C8043b.a();
                                        it = it6;
                                        aVar.f27960a = false;
                                        aVar.f27963d = 0.0f;
                                        if (strM10351M3 == null) {
                                            strM10351M3 = "";
                                        }
                                        aVar.f27961b = strM10351M3;
                                        if (strM10351M4 == null) {
                                            strM10351M4 = "";
                                        }
                                        aVar.f27962c = strM10351M4;
                                        aVar.f27964e = fM10588a2;
                                        map2.put(next, aVar);
                                        HashMap<String, ArrayList<String>> map3 = dVar.f27969c;
                                        ArrayList<String> arrayList2 = new ArrayList<>();
                                        int i13 = (int) fM10588a;
                                        int i14 = (int) fM10588a2;
                                        int i15 = i13;
                                        while (i13 <= i14) {
                                            arrayList2.add(aVar.f27961b + i15 + aVar.f27962c);
                                            i15 += (int) 1.0f;
                                            i13++;
                                            str11 = str11;
                                        }
                                        str12 = str11;
                                        map3.put(next, arrayList2);
                                    } else {
                                        c7893f3 = c7893f7;
                                        it = it6;
                                        str12 = str11;
                                        if (c7893f8.m10352N(Constants.MessagePayloadKeys.FROM) && c7893f8.m10352N("step")) {
                                            float fM10588a3 = dVar.m10588a(c7893f8.m10343B(Constants.MessagePayloadKeys.FROM));
                                            float fM10588a4 = dVar.m10588a(c7893f8.m10343B("step"));
                                            HashMap<String, C8043b.b> map4 = dVar.f27968b;
                                            if (map4.containsKey(next)) {
                                                map4.get(next);
                                            }
                                            C8043b.c cVar = new C8043b.c();
                                            cVar.f27965a = fM10588a4;
                                            cVar.f27966b = fM10588a3;
                                            map4.put(next, cVar);
                                        } else if (c7893f8.m10352N("ids")) {
                                            C7890c c7890cM10343B4 = c7893f8.m10343B("ids");
                                            if (!(c7890cM10343B4 instanceof C7888a)) {
                                                throw new C7894g("no array found for key <ids>, found [" + c7890cM10343B4.m10363q() + "] : " + c7890cM10343B4, c7893f8);
                                            }
                                            C7888a c7888a5 = (C7888a) c7890cM10343B4;
                                            ArrayList<String> arrayList3 = new ArrayList<>();
                                            for (int i16 = 0; i16 < c7888a5.f26950e.size(); i16++) {
                                                arrayList3.add(c7888a5.m10349J(i16));
                                            }
                                            dVar.f27969c.put(next, arrayList3);
                                        } else if (c7893f8.m10352N("tag")) {
                                            String strM10350K2 = c7893f8.m10350K("tag");
                                            HashMap<String, ArrayList<String>> map5 = c6553g.f27990e;
                                            dVar.f27969c.put(next, map5.containsKey(strM10350K2) ? map5.get(strM10350K2) : null);
                                        }
                                    }
                                }
                                c7893f7 = c7893f3;
                                it6 = it;
                                str11 = str12;
                            }
                            c7893f3 = c7893f7;
                            it = it6;
                            str12 = str11;
                            c7893f7 = c7893f3;
                            it6 = it;
                            str11 = str12;
                        }
                    }
                    str7 = str11;
                    c7893f4 = c7893f5;
                    str21 = str2;
                    str23 = str4;
                    str27 = str7;
                    str22 = str3;
                    str25 = str25;
                    str26 = str6;
                    str24 = str24;
                    str28 = str5;
                    break;
                default:
                    if (c7890cM10343B instanceof C7893f) {
                        C7893f c7893f9 = (C7893f) c7890cM10343B;
                        Iterator<String> it7 = c7893f9.m10353O().iterator();
                        while (true) {
                            if (it7.hasNext()) {
                                Iterator<String> it8 = it7;
                                if (it7.next().equals(str25)) {
                                    strM10350K = c7893f9.m10350K(str25);
                                } else {
                                    it7 = it8;
                                }
                            } else {
                                strM10350K = null;
                            }
                        }
                        if (strM10350K != null) {
                            String str31 = str27;
                            str5 = str28;
                            switch (strM10350K.hashCode()) {
                                case -1785507558:
                                    str2 = str21;
                                    if (strM10350K.equals(str24)) {
                                        b11 = 0;
                                    } else {
                                        b11 = -1;
                                    }
                                    break;
                                case -1354837162:
                                    str2 = str21;
                                    if (strM10350K.equals("column")) {
                                        b11 = 1;
                                    } else {
                                        b11 = -1;
                                    }
                                    break;
                                case -1252464839:
                                    str2 = str21;
                                    if (strM10350K.equals(str23)) {
                                        b11 = 2;
                                    } else {
                                        b11 = -1;
                                    }
                                    break;
                                case -851656725:
                                    str2 = str21;
                                    if (strM10350K.equals("vChain")) {
                                        b11 = 3;
                                    } else {
                                        b11 = -1;
                                    }
                                    break;
                                case -333143113:
                                    str2 = str21;
                                    if (strM10350K.equals("barrier")) {
                                        b11 = 4;
                                    } else {
                                        b11 = -1;
                                    }
                                    break;
                                case 113114:
                                    str2 = str21;
                                    if (strM10350K.equals("row")) {
                                        b11 = 5;
                                    } else {
                                        b11 = -1;
                                    }
                                    break;
                                case 3181382:
                                    str2 = str21;
                                    if (strM10350K.equals("grid")) {
                                        b11 = 6;
                                    } else {
                                        b11 = -1;
                                    }
                                    break;
                                case 98238902:
                                    str2 = str21;
                                    if (strM10350K.equals(str22)) {
                                        b11 = 7;
                                    } else {
                                        b11 = -1;
                                    }
                                    break;
                                case 111168196:
                                    str2 = str21;
                                    if (strM10350K.equals("vFlow")) {
                                        b11 = 8;
                                    } else {
                                        b11 = -1;
                                    }
                                    break;
                                case 965681512:
                                    if (strM10350K.equals(str21)) {
                                        str2 = str21;
                                        b11 = 9;
                                        break;
                                    }
                                default:
                                    str2 = str21;
                                    b11 = -1;
                                    break;
                            }
                            switch (b11) {
                                case 0:
                                    str3 = str22;
                                    str4 = str23;
                                    str24 = str24;
                                    str25 = str25;
                                    str6 = str;
                                    str11 = str31;
                                    C8043b.m10586f(1, c6553g, str29, c7893f9);
                                    break;
                                case 1:
                                case 5:
                                case 6:
                                    str3 = str22;
                                    str4 = str23;
                                    str24 = str24;
                                    str25 = str25;
                                    str6 = str;
                                    str11 = str31;
                                    C8042a c8042aM10596b = c6553g.m10596b(str29);
                                    Object obj = c8042aM10596b.f27927c;
                                    if (obj == null || !(obj instanceof C8384g)) {
                                        C8047f.d dVar2 = C8047f.d.GRID;
                                        if (strM10350K.charAt(0) == 'r') {
                                            dVar2 = C8047f.d.ROW;
                                        } else if (strM10350K.charAt(0) == 'c') {
                                            dVar2 = C8047f.d.COLUMN;
                                        }
                                        C8384g c8384g = new C8384g(c6553g, dVar2);
                                        c8042aM10596b.f27927c = c8384g;
                                        c8042aM10596b.mo10565a(c8384g.mo10566b());
                                    }
                                    C8384g c8384g2 = (C8384g) c8042aM10596b.f27927c;
                                    Iterator<String> it9 = c7893f9.m10353O().iterator();
                                    while (it9.hasNext()) {
                                        String next2 = it9.next();
                                        next2.getClass();
                                        switch (next2) {
                                            case "orientation":
                                                it2 = it9;
                                                c8384g2.f29133s0 = c7893f9.m10343B(next2).mo10362n();
                                                break;
                                            case "padding":
                                                C7890c c7890cM10343B5 = c7893f9.m10343B(next2);
                                                if (c7890cM10343B5 instanceof C7888a) {
                                                    C7888a c7888a6 = (C7888a) c7890cM10343B5;
                                                    if (c7888a6.f26950e.size() > 1) {
                                                        fMo10362n = c7888a6.m10346F(0);
                                                        fM10346F2 = c7888a6.m10346F(1);
                                                        it2 = it9;
                                                        if (c7888a6.f26950e.size() > 2) {
                                                            fM10346F = c7888a6.m10346F(2);
                                                            try {
                                                                try {
                                                                    fM10346F3 = ((C7888a) c7890cM10343B5).m10346F(3);
                                                                } catch (ArrayIndexOutOfBoundsException unused) {
                                                                    fM10346F3 = 0.0f;
                                                                }
                                                            } catch (ArrayIndexOutOfBoundsException unused2) {
                                                            }
                                                        } else {
                                                            fM10346F = fMo10362n;
                                                        }
                                                    } else {
                                                        it2 = it9;
                                                        fMo10362n = c7890cM10343B5.mo10362n();
                                                        fM10346F = fMo10362n;
                                                        fM10346F2 = fM10346F;
                                                    }
                                                    fM10346F3 = fM10346F2;
                                                } else {
                                                    it2 = it9;
                                                    fMo10362n = c7890cM10343B5.mo10362n();
                                                    fM10346F = fMo10362n;
                                                    fM10346F2 = fM10346F;
                                                    fM10346F3 = fM10346F2;
                                                }
                                                c8384g2.f29129o0 = Math.round(c6553g.f27986a.m3560a(fMo10362n));
                                                c8384g2.f29131q0 = Math.round(c6553g.f27986a.m3560a(fM10346F2));
                                                c8384g2.f29130p0 = Math.round(c6553g.f27986a.m3560a(fM10346F));
                                                c8384g2.f29132r0 = Math.round(c6553g.f27986a.m3560a(fM10346F3));
                                                break;
                                            case "contains":
                                                C7890c c7890cM10348I = c7893f9.m10348I(next2);
                                                C7888a c7888a7 = c7890cM10348I instanceof C7888a ? (C7888a) c7890cM10348I : null;
                                                if (c7888a7 != null) {
                                                    for (int i17 = 0; i17 < c7888a7.f26950e.size(); i17++) {
                                                        c8384g2.m10592q(c6553g.m10596b(c7888a7.m10342A(i17).m10360f()));
                                                    }
                                                }
                                                it2 = it9;
                                                break;
                                            case "hGap":
                                                c8384g2.f29136v0 = c6553g.f27986a.m3560a(c7893f9.m10343B(next2).mo10361g());
                                                it2 = it9;
                                                break;
                                            case "rows":
                                                int iMo10362n2 = c7893f9.m10343B(next2).mo10362n();
                                                if (iMo10362n2 > 0) {
                                                    if (c8384g2.f27984l0 != C8047f.d.COLUMN) {
                                                        c8384g2.f29134t0 = iMo10362n2;
                                                    }
                                                }
                                                it2 = it9;
                                                break;
                                            case "vGap":
                                                c8384g2.f29137w0 = c6553g.f27986a.m3560a(c7893f9.m10343B(next2).mo10361g());
                                                it2 = it9;
                                                break;
                                            case "flags":
                                                try {
                                                    C7890c c7890cM10343B6 = c7893f9.m10343B(next2);
                                                    if (c7890cM10343B6 instanceof C7892e) {
                                                        iMo10362n = c7890cM10343B6.mo10362n();
                                                        strM10360f = "";
                                                    } else {
                                                        strM10360f = c7890cM10343B6.m10360f();
                                                        iMo10362n = 0;
                                                    }
                                                } catch (Exception e10) {
                                                    System.err.println("Error parsing grid flags " + e10);
                                                    strM10360f = "";
                                                }
                                                if (strM10360f == null || strM10360f.isEmpty()) {
                                                    c8384g2.f29127B0 = iMo10362n;
                                                } else {
                                                    c8384g2.getClass();
                                                    if (!strM10360f.isEmpty()) {
                                                        String[] strArrSplit = strM10360f.split("\\|");
                                                        c8384g2.f29127B0 = 0;
                                                        int length = strArrSplit.length;
                                                        int i18 = 0;
                                                        while (i18 < length) {
                                                            String lowerCase = strArrSplit[i18].toLowerCase();
                                                            lowerCase.getClass();
                                                            String[] strArr = strArrSplit;
                                                            if (lowerCase.equals("subgridbycolrow")) {
                                                                c8384g2.f29127B0 |= 1;
                                                            } else if (lowerCase.equals("spansrespectwidgetorder")) {
                                                                c8384g2.f29127B0 |= 2;
                                                            }
                                                            i18++;
                                                            strArrSplit = strArr;
                                                        }
                                                    }
                                                }
                                                it2 = it9;
                                                break;
                                            case "skips":
                                                String strM10360f5 = c7893f9.m10343B(next2).m10360f();
                                                if (strM10360f5 != null && strM10360f5.contains(":")) {
                                                    c8384g2.f29126A0 = strM10360f5;
                                                }
                                                it2 = it9;
                                                break;
                                            case "spans":
                                                String strM10360f6 = c7893f9.m10343B(next2).m10360f();
                                                if (strM10360f6 != null && strM10360f6.contains(":")) {
                                                    c8384g2.f29140z0 = strM10360f6;
                                                }
                                                it2 = it9;
                                                break;
                                            case "rowWeights":
                                                String strM10360f7 = c7893f9.m10343B(next2).m10360f();
                                                if (strM10360f7 != null && strM10360f7.contains(",")) {
                                                    c8384g2.f29138x0 = strM10360f7;
                                                }
                                                it2 = it9;
                                                break;
                                            case "columns":
                                                int iMo10362n3 = c7893f9.m10343B(next2).mo10362n();
                                                if (iMo10362n3 > 0) {
                                                    if (c8384g2.f27984l0 != C8047f.d.ROW) {
                                                        c8384g2.f29135u0 = iMo10362n3;
                                                    }
                                                }
                                                it2 = it9;
                                                break;
                                            case "columnWeights":
                                                String strM10360f8 = c7893f9.m10343B(next2).m10360f();
                                                if (strM10360f8 != null && strM10360f8.contains(",")) {
                                                    c8384g2.f29139y0 = strM10360f8;
                                                }
                                                it2 = it9;
                                                break;
                                            default:
                                                C8043b.m10581a(c6553g, c7893f9, c6553g.m10596b(str29), dVar, next2);
                                                it2 = it9;
                                                break;
                                        }
                                        it9 = it2;
                                    }
                                    break;
                                case 2:
                                case 3:
                                    str3 = str22;
                                    str4 = str23;
                                    str24 = str24;
                                    str25 = str25;
                                    str6 = str;
                                    str11 = str31;
                                    str13 = str5;
                                    C8381d c8381d = strM10350K.charAt(0) == 'h' ? (C8386i) c6553g.m10598e(C8047f.d.HORIZONTAL_CHAIN) : (C8387j) c6553g.m10598e(C8047f.d.VERTICAL_CHAIN);
                                    c8381d.f27923a = str29;
                                    Iterator<String> it10 = c7893f9.m10353O().iterator();
                                    while (true) {
                                        if (!it10.hasNext()) {
                                            str5 = str13;
                                            break;
                                        } else {
                                            String next3 = it10.next();
                                            next3.getClass();
                                            switch (next3.hashCode()) {
                                                case -1383228885:
                                                    b12 = next3.equals(str13) ? (byte) 0 : (byte) -1;
                                                    break;
                                                case -567445985:
                                                    b12 = next3.equals("contains") ? (byte) 1 : (byte) -1;
                                                    break;
                                                case 100571:
                                                    b12 = next3.equals(str11) ? (byte) 2 : (byte) -1;
                                                    break;
                                                case 115029:
                                                    b12 = next3.equals("top") ? (byte) 3 : (byte) -1;
                                                    break;
                                                case 3317767:
                                                    b12 = next3.equals(TtmlNode.LEFT) ? (byte) 4 : (byte) -1;
                                                    break;
                                                case 108511772:
                                                    b12 = next3.equals(TtmlNode.RIGHT) ? (byte) 5 : (byte) -1;
                                                    break;
                                                case 109757538:
                                                    b12 = next3.equals(str6) ? (byte) 6 : (byte) -1;
                                                    break;
                                                case 109780401:
                                                    b12 = next3.equals(TtmlNode.TAG_STYLE) ? (byte) 7 : (byte) -1;
                                                    break;
                                                default:
                                                    b12 = -1;
                                                    break;
                                            }
                                            switch (b12) {
                                                case 0:
                                                case 2:
                                                case 3:
                                                case 4:
                                                case 5:
                                                case 6:
                                                    it3 = it10;
                                                    str5 = str13;
                                                    C8043b.m10583c(c6553g, c7893f9, c8381d, dVar, next3);
                                                    it10 = it3;
                                                    str13 = str5;
                                                    break;
                                                case 1:
                                                    it3 = it10;
                                                    str5 = str13;
                                                    C7890c c7890cM10343B7 = c7893f9.m10343B(next3);
                                                    if (c7890cM10343B7 instanceof C7888a) {
                                                        C7888a c7888a8 = (C7888a) c7890cM10343B7;
                                                        if (c7888a8.f26950e.size() >= 1) {
                                                            int i19 = 0;
                                                            while (i19 < c7888a8.f26950e.size()) {
                                                                C7890c c7890cM10342A4 = c7888a8.m10342A(i19);
                                                                if (c7890cM10342A4 instanceof C7888a) {
                                                                    C7888a c7888a9 = (C7888a) c7890cM10342A4;
                                                                    if (c7888a9.f26950e.size() > 0) {
                                                                        String strM10360f9 = c7888a9.m10342A(0).m10360f();
                                                                        i11 = i19;
                                                                        int size = c7888a9.f26950e.size();
                                                                        c7888a = c7888a8;
                                                                        if (size != 2) {
                                                                            if (size == 3) {
                                                                                fM10344D2 = c7888a9.m10344D(1);
                                                                                fM3560a = c6553g.f27986a.m3560a(c7888a9.m10344D(2));
                                                                                fM3560a3 = fM3560a;
                                                                            } else if (size == 4) {
                                                                                fM10344D2 = c7888a9.m10344D(1);
                                                                                float fM3560a6 = c6553g.f27986a.m3560a(c7888a9.m10344D(2));
                                                                                fM3560a = c6553g.f27986a.m3560a(c7888a9.m10344D(3));
                                                                                fM3560a3 = fM3560a6;
                                                                            } else if (size != 6) {
                                                                                fM3560a = Float.NaN;
                                                                                f10 = Float.NaN;
                                                                                fM3560a2 = Float.NaN;
                                                                                fM10344D = Float.NaN;
                                                                                fM3560a3 = Float.NaN;
                                                                            } else {
                                                                                float fM10344D4 = c7888a9.m10344D(1);
                                                                                fM3560a3 = c6553g.f27986a.m3560a(c7888a9.m10344D(2));
                                                                                float fM3560a7 = c6553g.f27986a.m3560a(c7888a9.m10344D(3));
                                                                                float fM3560a8 = c6553g.f27986a.m3560a(c7888a9.m10344D(4));
                                                                                fM3560a2 = c6553g.f27986a.m3560a(c7888a9.m10344D(5));
                                                                                fM3560a = fM3560a7;
                                                                                fM10344D = fM10344D4;
                                                                                f10 = fM3560a8;
                                                                            }
                                                                            fM10344D = fM10344D2;
                                                                            f10 = Float.NaN;
                                                                            fM3560a2 = Float.NaN;
                                                                        } else {
                                                                            fM10344D = c7888a9.m10344D(1);
                                                                            fM3560a = Float.NaN;
                                                                            f10 = Float.NaN;
                                                                            fM3560a2 = Float.NaN;
                                                                            fM3560a3 = Float.NaN;
                                                                        }
                                                                        c8381d.m10592q(strM10360f9);
                                                                        String string = strM10360f9.toString();
                                                                        if (!Float.isNaN(fM10344D)) {
                                                                            c8381d.f29095o0.put(string, Float.valueOf(fM10344D));
                                                                        }
                                                                        if (!Float.isNaN(fM3560a3)) {
                                                                            c8381d.f29096p0.put(string, Float.valueOf(fM3560a3));
                                                                        }
                                                                        if (!Float.isNaN(fM3560a)) {
                                                                            c8381d.f29097q0.put(string, Float.valueOf(fM3560a));
                                                                        }
                                                                        if (!Float.isNaN(f10)) {
                                                                            if (c8381d.f29098r0 == null) {
                                                                                c8381d.f29098r0 = new HashMap<>();
                                                                            }
                                                                            c8381d.f29098r0.put(string, Float.valueOf(f10));
                                                                        }
                                                                        if (!Float.isNaN(fM3560a2)) {
                                                                            if (c8381d.f29099s0 == null) {
                                                                                c8381d.f29099s0 = new HashMap<>();
                                                                            }
                                                                            c8381d.f29099s0.put(string, Float.valueOf(fM3560a2));
                                                                        }
                                                                    } else {
                                                                        i11 = i19;
                                                                        c7888a = c7888a8;
                                                                    }
                                                                } else {
                                                                    i11 = i19;
                                                                    c7888a = c7888a8;
                                                                    c8381d.m10592q(c7890cM10342A4.m10360f());
                                                                }
                                                                i19 = i11 + 1;
                                                                c7888a8 = c7888a;
                                                            }
                                                            it10 = it3;
                                                            str13 = str5;
                                                            break;
                                                        }
                                                    }
                                                    PrintStream printStream = System.err;
                                                    StringBuilder sbM32e = C0004e.m32e(str29, " contains should be an array \"");
                                                    sbM32e.append(c7890cM10343B7.m10360f());
                                                    sbM32e.append("\"");
                                                    printStream.println(sbM32e.toString());
                                                    break;
                                                case 7:
                                                    C7890c c7890cM10343B8 = c7893f9.m10343B(next3);
                                                    if (c7890cM10343B8 instanceof C7888a) {
                                                        C7888a c7888a10 = (C7888a) c7890cM10343B8;
                                                        it3 = it10;
                                                        str5 = str13;
                                                        if (c7888a10.f26950e.size() > 1) {
                                                            strM10360f2 = c7888a10.m10349J(0);
                                                            c8381d.f29094n0 = c7888a10.m10344D(1);
                                                        }
                                                        strM10360f2.getClass();
                                                        if (!strM10360f2.equals("packed")) {
                                                            c8381d.f29100t0 = C8047f.a.PACKED;
                                                        } else if (strM10360f2.equals("spread_inside")) {
                                                            c8381d.f29100t0 = C8047f.a.SPREAD_INSIDE;
                                                        } else {
                                                            c8381d.f29100t0 = C8047f.a.SPREAD;
                                                        }
                                                        it10 = it3;
                                                        str13 = str5;
                                                    } else {
                                                        it3 = it10;
                                                        str5 = str13;
                                                    }
                                                    strM10360f2 = c7890cM10343B8.m10360f();
                                                    strM10360f2.getClass();
                                                    if (!strM10360f2.equals("packed")) {
                                                        c8381d.f29100t0 = C8047f.a.PACKED;
                                                    } else if (strM10360f2.equals("spread_inside")) {
                                                        c8381d.f29100t0 = C8047f.a.SPREAD;
                                                    } else {
                                                        c8381d.f29100t0 = C8047f.a.SPREAD_INSIDE;
                                                    }
                                                    it10 = it3;
                                                    str13 = str5;
                                                    break;
                                                default:
                                                    it3 = it10;
                                                    str5 = str13;
                                                    it10 = it3;
                                                    str13 = str5;
                                                    break;
                                            }
                                        }
                                    }
                                    break;
                                case 4:
                                    str3 = str22;
                                    str4 = str23;
                                    str24 = str24;
                                    str25 = str25;
                                    str6 = str;
                                    str11 = str31;
                                    str13 = str5;
                                    boolean z10 = c6553g.f27987b;
                                    C8047f.c cVar2 = C8047f.c.END;
                                    C8042a c8042aM10596b2 = c6553g.m10596b(str29);
                                    Object obj2 = c8042aM10596b2.f27927c;
                                    if (obj2 == null || !(obj2 instanceof C8380c)) {
                                        C8380c c8380c = new C8380c(c6553g);
                                        c8380c.f29090n0 = cVar2;
                                        c8042aM10596b2.f27927c = c8380c;
                                        c8042aM10596b2.mo10565a(c8380c.mo10566b());
                                    }
                                    C8380c c8380c2 = (C8380c) c8042aM10596b2.f27927c;
                                    for (String str32 : c7893f9.m10353O()) {
                                        str32.getClass();
                                        switch (str32) {
                                            case "margin":
                                                C7890c c7890cM10348I2 = c7893f9.m10348I(str32);
                                                float fMo10361g = c7890cM10348I2 instanceof C7892e ? c7890cM10348I2.mo10361g() : Float.NaN;
                                                if (!Float.isNaN(fMo10361g)) {
                                                    c8380c2.mo10576l(Float.valueOf(c6553g.f27986a.m3560a(fMo10361g)));
                                                    break;
                                                } else {
                                                    break;
                                                }
                                                break;
                                            case "direction":
                                                String strM10350K3 = c7893f9.m10350K(str32);
                                                strM10350K3.getClass();
                                                switch (strM10350K3.hashCode()) {
                                                    case -1383228885:
                                                        b13 = strM10350K3.equals(str13) ? (byte) 0 : (byte) -1;
                                                        break;
                                                    case 100571:
                                                        b13 = strM10350K3.equals(str11) ? (byte) 1 : (byte) -1;
                                                        break;
                                                    case 115029:
                                                        b13 = strM10350K3.equals("top") ? (byte) 2 : (byte) -1;
                                                        break;
                                                    case 3317767:
                                                        b13 = strM10350K3.equals(TtmlNode.LEFT) ? (byte) 3 : (byte) -1;
                                                        break;
                                                    case 108511772:
                                                        b13 = strM10350K3.equals(TtmlNode.RIGHT) ? (byte) 4 : (byte) -1;
                                                        break;
                                                    case 109757538:
                                                        b13 = strM10350K3.equals(str6) ? (byte) 5 : (byte) -1;
                                                        break;
                                                    default:
                                                        b13 = -1;
                                                        break;
                                                }
                                                switch (b13) {
                                                    case 0:
                                                        c8380c2.f29090n0 = C8047f.c.BOTTOM;
                                                        break;
                                                    case 1:
                                                        if (z10) {
                                                            c8380c2.f29090n0 = C8047f.c.RIGHT;
                                                        } else {
                                                            c8380c2.f29090n0 = C8047f.c.LEFT;
                                                        }
                                                        break;
                                                    case 2:
                                                        c8380c2.f29090n0 = C8047f.c.TOP;
                                                        break;
                                                    case 3:
                                                        c8380c2.f29090n0 = C8047f.c.LEFT;
                                                        break;
                                                    case 4:
                                                        c8380c2.f29090n0 = C8047f.c.RIGHT;
                                                        break;
                                                    case 5:
                                                        if (z10) {
                                                            c8380c2.f29090n0 = C8047f.c.LEFT;
                                                        } else {
                                                            c8380c2.f29090n0 = C8047f.c.RIGHT;
                                                        }
                                                        break;
                                                }
                                                break;
                                            case "contains":
                                                C7890c c7890cM10348I3 = c7893f9.m10348I(str32);
                                                C7888a c7888a11 = c7890cM10348I3 instanceof C7888a ? (C7888a) c7890cM10348I3 : null;
                                                if (c7888a11 == null) {
                                                    break;
                                                } else {
                                                    for (int i20 = 0; i20 < c7888a11.f26950e.size(); i20++) {
                                                        c8380c2.m10592q(c6553g.m10596b(c7888a11.m10342A(i20).m10360f()));
                                                    }
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                    str5 = str13;
                                    break;
                                case 7:
                                case 8:
                                    boolean z11 = strM10350K.charAt(0) == 'v';
                                    C8042a c8042aM10596b3 = c6553g.m10596b(str29);
                                    boolean z12 = z11;
                                    Object obj3 = c8042aM10596b3.f27927c;
                                    if (obj3 == null || !(obj3 instanceof C8383f)) {
                                        C8383f c8383f = z12 ? new C8383f(c6553g, C8047f.d.VERTICAL_FLOW) : new C8383f(c6553g, C8047f.d.HORIZONTAL_FLOW);
                                        c8042aM10596b3.f27927c = c8383f;
                                        c8042aM10596b3.mo10565a(c8383f.mo10566b());
                                    } else {
                                        str24 = str24;
                                    }
                                    C8383f c8383f2 = (C8383f) c8042aM10596b3.f27927c;
                                    Iterator<String> it11 = c7893f9.m10353O().iterator();
                                    while (true) {
                                        if (it11.hasNext()) {
                                            String next4 = it11.next();
                                            next4.getClass();
                                            switch (next4.hashCode()) {
                                                case -1254185091:
                                                    it4 = it11;
                                                    if (next4.equals("hAlign")) {
                                                        b14 = 0;
                                                    } else {
                                                        b14 = -1;
                                                    }
                                                    break;
                                                case -1237307863:
                                                    it4 = it11;
                                                    if (next4.equals("hStyle")) {
                                                        b14 = 1;
                                                    } else {
                                                        b14 = -1;
                                                    }
                                                    break;
                                                case -1198076529:
                                                    it4 = it11;
                                                    if (next4.equals("hFlowBias")) {
                                                        b14 = 2;
                                                    } else {
                                                        b14 = -1;
                                                    }
                                                    break;
                                                case -853376977:
                                                    it4 = it11;
                                                    if (next4.equals("vAlign")) {
                                                        b14 = 3;
                                                    } else {
                                                        b14 = -1;
                                                    }
                                                    break;
                                                case -836499749:
                                                    it4 = it11;
                                                    if (next4.equals("vStyle")) {
                                                        b14 = 4;
                                                    } else {
                                                        b14 = -1;
                                                    }
                                                    break;
                                                case -806339567:
                                                    it4 = it11;
                                                    if (next4.equals("padding")) {
                                                        b14 = 5;
                                                    } else {
                                                        b14 = -1;
                                                    }
                                                    break;
                                                case -732635235:
                                                    it4 = it11;
                                                    if (next4.equals("vFlowBias")) {
                                                        b14 = 6;
                                                    } else {
                                                        b14 = -1;
                                                    }
                                                    break;
                                                case -567445985:
                                                    it4 = it11;
                                                    if (next4.equals("contains")) {
                                                        b14 = 7;
                                                    } else {
                                                        b14 = -1;
                                                    }
                                                    break;
                                                case -488900360:
                                                    it4 = it11;
                                                    if (next4.equals("maxElement")) {
                                                        b14 = 8;
                                                    } else {
                                                        b14 = -1;
                                                    }
                                                    break;
                                                case 3169614:
                                                    it4 = it11;
                                                    if (next4.equals("hGap")) {
                                                        b14 = 9;
                                                    } else {
                                                        b14 = -1;
                                                    }
                                                    break;
                                                case 3575610:
                                                    it4 = it11;
                                                    if (next4.equals(str25)) {
                                                        b14 = 10;
                                                    } else {
                                                        b14 = -1;
                                                    }
                                                    break;
                                                case 3586688:
                                                    it4 = it11;
                                                    if (next4.equals("vGap")) {
                                                        b14 = 11;
                                                    } else {
                                                        b14 = -1;
                                                    }
                                                    break;
                                                case 3657802:
                                                    it4 = it11;
                                                    if (next4.equals("wrap")) {
                                                        b14 = 12;
                                                    } else {
                                                        b14 = -1;
                                                    }
                                                    break;
                                                default:
                                                    it4 = it11;
                                                    b14 = -1;
                                                    break;
                                            }
                                            switch (b14) {
                                                case 0:
                                                    str3 = str22;
                                                    str14 = str23;
                                                    str15 = str25;
                                                    str16 = str5;
                                                    String strM10360f10 = c7893f9.m10343B(next4).m10360f();
                                                    strM10360f10.getClass();
                                                    str17 = str31;
                                                    if (strM10360f10.equals(str17)) {
                                                        str18 = str;
                                                        c8383f2.f29125z0 = 1;
                                                    } else {
                                                        str18 = str;
                                                        if (strM10360f10.equals(str18)) {
                                                            c8383f2.f29125z0 = 0;
                                                        } else {
                                                            c8383f2.f29125z0 = 2;
                                                        }
                                                    }
                                                    str5 = str16;
                                                    str31 = str17;
                                                    str = str18;
                                                    it11 = it4;
                                                    str22 = str3;
                                                    str23 = str14;
                                                    str25 = str15;
                                                    break;
                                                case 1:
                                                    str3 = str22;
                                                    str14 = str23;
                                                    str15 = str25;
                                                    str16 = str5;
                                                    C7890c c7890cM10343B9 = c7893f9.m10343B(next4);
                                                    if (c7890cM10343B9 instanceof C7888a) {
                                                        C7888a c7888a12 = (C7888a) c7890cM10343B9;
                                                        if (c7888a12.f26950e.size() > 1) {
                                                            String strM10349J5 = c7888a12.m10349J(0);
                                                            strM10360f3 = c7888a12.m10349J(1);
                                                            strM10349J = c7888a12.f26950e.size() > 2 ? c7888a12.m10349J(2) : "";
                                                            str19 = strM10349J5;
                                                        } else {
                                                            strM10360f3 = c7890cM10343B9.m10360f();
                                                            str19 = "";
                                                            strM10349J = str19;
                                                        }
                                                    } else {
                                                        strM10360f3 = c7890cM10343B9.m10360f();
                                                        str19 = "";
                                                        strM10349J = str19;
                                                    }
                                                    if (!strM10360f3.equals("")) {
                                                        c8383f2.f29121v0 = C8047f.a.m10599a(strM10360f3);
                                                    }
                                                    if (!str19.equals("")) {
                                                        c8383f2.f29122w0 = C8047f.a.m10599a(str19);
                                                    }
                                                    if (!strM10349J.equals("")) {
                                                        c8383f2.f29123x0 = C8047f.a.m10599a(strM10349J);
                                                    }
                                                    str18 = str;
                                                    str17 = str31;
                                                    str5 = str16;
                                                    str31 = str17;
                                                    str = str18;
                                                    it11 = it4;
                                                    str22 = str3;
                                                    str23 = str14;
                                                    str25 = str15;
                                                    break;
                                                case 2:
                                                    str3 = str22;
                                                    str14 = str23;
                                                    str15 = str25;
                                                    str16 = str5;
                                                    C7890c c7890cM10343B10 = c7893f9.m10343B(next4);
                                                    Float fValueOf3 = Float.valueOf(0.5f);
                                                    Float fValueOf4 = Float.valueOf(0.5f);
                                                    try {
                                                        if (c7890cM10343B10 instanceof C7888a) {
                                                            C7888a c7888a13 = (C7888a) c7890cM10343B10;
                                                            if (c7888a13.f26950e.size() > 1) {
                                                                Float fValueOf5 = Float.valueOf(c7888a13.m10344D(0));
                                                                Float fValueOf6 = Float.valueOf(c7888a13.m10344D(1));
                                                                f11 = fValueOf5;
                                                                if (c7888a13.f26950e.size() > 2) {
                                                                    fValueOf4 = Float.valueOf(c7888a13.m10344D(2));
                                                                }
                                                                fValueOf = fValueOf6;
                                                            }
                                                            c8383f2.f27937h = fValueOf.floatValue();
                                                            if (f11.floatValue() != 0.5f) {
                                                                c8383f2.f29111K0 = f11.floatValue();
                                                            }
                                                            if (fValueOf4.floatValue() != 0.5f) {
                                                                c8383f2.f29112L0 = fValueOf4.floatValue();
                                                            }
                                                            str18 = str;
                                                            str17 = str31;
                                                            str5 = str16;
                                                            str31 = str17;
                                                            str = str18;
                                                            it11 = it4;
                                                            str22 = str3;
                                                            str23 = str14;
                                                            str25 = str15;
                                                            break;
                                                        }
                                                        c8383f2.f27937h = fValueOf.floatValue();
                                                        if (f11.floatValue() != 0.5f) {
                                                            c8383f2.f29111K0 = f11.floatValue();
                                                        }
                                                        if (fValueOf4.floatValue() != 0.5f) {
                                                            c8383f2.f29112L0 = fValueOf4.floatValue();
                                                        }
                                                    } catch (NumberFormatException unused3) {
                                                    }
                                                    fValueOf = Float.valueOf(c7890cM10343B10.mo10361g());
                                                    f11 = fValueOf3;
                                                    str18 = str;
                                                    str17 = str31;
                                                    str5 = str16;
                                                    str31 = str17;
                                                    str = str18;
                                                    it11 = it4;
                                                    str22 = str3;
                                                    str23 = str14;
                                                    str25 = str15;
                                                    break;
                                                case 3:
                                                    str3 = str22;
                                                    str14 = str23;
                                                    str15 = str25;
                                                    String strM10360f11 = c7893f9.m10343B(next4).m10360f();
                                                    strM10360f11.getClass();
                                                    switch (strM10360f11.hashCode()) {
                                                        case -1720785339:
                                                            str16 = str5;
                                                            if (strM10360f11.equals("baseline")) {
                                                                b15 = 0;
                                                            } else {
                                                                b15 = -1;
                                                            }
                                                            break;
                                                        case -1383228885:
                                                            str16 = str5;
                                                            if (strM10360f11.equals(str16)) {
                                                                b15 = 1;
                                                            } else {
                                                                b15 = -1;
                                                            }
                                                            break;
                                                        case 115029:
                                                            if (strM10360f11.equals("top")) {
                                                                str16 = str5;
                                                                b15 = 2;
                                                                break;
                                                            }
                                                        default:
                                                            b15 = -1;
                                                            str16 = str5;
                                                            break;
                                                    }
                                                    switch (b15) {
                                                        case 0:
                                                            c8383f2.f29124y0 = 3;
                                                            break;
                                                        case 1:
                                                            c8383f2.f29124y0 = 1;
                                                            break;
                                                        case 2:
                                                            c8383f2.f29124y0 = 0;
                                                            break;
                                                        default:
                                                            c8383f2.f29124y0 = 2;
                                                            break;
                                                    }
                                                    str18 = str;
                                                    str17 = str31;
                                                    str5 = str16;
                                                    str31 = str17;
                                                    str = str18;
                                                    it11 = it4;
                                                    str22 = str3;
                                                    str23 = str14;
                                                    str25 = str15;
                                                    break;
                                                case 4:
                                                    str3 = str22;
                                                    str14 = str23;
                                                    str15 = str25;
                                                    C7890c c7890cM10343B11 = c7893f9.m10343B(next4);
                                                    if (c7890cM10343B11 instanceof C7888a) {
                                                        C7888a c7888a14 = (C7888a) c7890cM10343B11;
                                                        if (c7888a14.f26950e.size() > 1) {
                                                            strM10349J2 = c7888a14.m10349J(0);
                                                            strM10360f4 = c7888a14.m10349J(1);
                                                            strM10349J3 = c7888a14.f26950e.size() > 2 ? c7888a14.m10349J(2) : "";
                                                        } else {
                                                            strM10360f4 = c7890cM10343B11.m10360f();
                                                            strM10349J2 = "";
                                                            strM10349J3 = strM10349J2;
                                                        }
                                                    } else {
                                                        strM10360f4 = c7890cM10343B11.m10360f();
                                                        strM10349J2 = "";
                                                        strM10349J3 = strM10349J2;
                                                    }
                                                    if (!strM10360f4.equals("")) {
                                                        c8383f2.f29118s0 = C8047f.a.m10599a(strM10360f4);
                                                    }
                                                    if (!strM10349J2.equals("")) {
                                                        c8383f2.f29119t0 = C8047f.a.m10599a(strM10349J2);
                                                    }
                                                    if (!strM10349J3.equals("")) {
                                                        c8383f2.f29120u0 = C8047f.a.m10599a(strM10349J3);
                                                    }
                                                    str18 = str;
                                                    str17 = str31;
                                                    str16 = str5;
                                                    str5 = str16;
                                                    str31 = str17;
                                                    str = str18;
                                                    it11 = it4;
                                                    str22 = str3;
                                                    str23 = str14;
                                                    str25 = str15;
                                                    break;
                                                case 5:
                                                    str3 = str22;
                                                    str15 = str25;
                                                    C7890c c7890cM10343B12 = c7893f9.m10343B(next4);
                                                    if (c7890cM10343B12 instanceof C7888a) {
                                                        C7888a c7888a15 = (C7888a) c7890cM10343B12;
                                                        if (c7888a15.f26950e.size() > 1) {
                                                            float fM10346F6 = c7888a15.m10346F(0);
                                                            fM10346F4 = c7888a15.m10346F(1);
                                                            if (c7888a15.f26950e.size() > 2) {
                                                                float fM10346F7 = c7888a15.m10346F(2);
                                                                try {
                                                                    fM10346F5 = ((C7888a) c7890cM10343B12).m10346F(3);
                                                                    f12 = fM10346F7;
                                                                    fMo10362n2 = fM10346F6;
                                                                } catch (ArrayIndexOutOfBoundsException unused4) {
                                                                    f12 = fM10346F7;
                                                                    fMo10362n2 = fM10346F6;
                                                                    fM10346F5 = 0.0f;
                                                                }
                                                            } else {
                                                                fM10346F5 = fM10346F4;
                                                                fMo10362n2 = fM10346F6;
                                                                f12 = fMo10362n2;
                                                            }
                                                        } else {
                                                            fMo10362n2 = c7890cM10343B12.mo10362n();
                                                            f12 = fMo10362n2;
                                                            fM10346F4 = f12;
                                                            fM10346F5 = fM10346F4;
                                                        }
                                                    } else {
                                                        fMo10362n2 = c7890cM10343B12.mo10362n();
                                                        f12 = fMo10362n2;
                                                        fM10346F4 = f12;
                                                        fM10346F5 = fM10346F4;
                                                    }
                                                    str14 = str23;
                                                    c8383f2.f29103C0 = Math.round(c6553g.f27986a.m3560a(fMo10362n2));
                                                    c8383f2.f29105E0 = Math.round(c6553g.f27986a.m3560a(fM10346F4));
                                                    c8383f2.f29104D0 = Math.round(c6553g.f27986a.m3560a(f12));
                                                    c8383f2.f29106F0 = Math.round(c6553g.f27986a.m3560a(fM10346F5));
                                                    str18 = str;
                                                    str17 = str31;
                                                    str16 = str5;
                                                    str5 = str16;
                                                    str31 = str17;
                                                    str = str18;
                                                    it11 = it4;
                                                    str22 = str3;
                                                    str23 = str14;
                                                    str25 = str15;
                                                    break;
                                                case 6:
                                                    str3 = str22;
                                                    str15 = str25;
                                                    C7890c c7890cM10343B13 = c7893f9.m10343B(next4);
                                                    Float fValueOf7 = Float.valueOf(0.5f);
                                                    Float fValueOf8 = Float.valueOf(0.5f);
                                                    try {
                                                        if (c7890cM10343B13 instanceof C7888a) {
                                                            C7888a c7888a16 = (C7888a) c7890cM10343B13;
                                                            if (c7888a16.f26950e.size() > 1) {
                                                                Float fValueOf9 = Float.valueOf(c7888a16.m10344D(0));
                                                                Float fValueOf10 = Float.valueOf(c7888a16.m10344D(1));
                                                                f13 = fValueOf9;
                                                                if (c7888a16.f26950e.size() > 2) {
                                                                    fValueOf8 = Float.valueOf(c7888a16.m10344D(2));
                                                                }
                                                                fValueOf2 = fValueOf10;
                                                            }
                                                            c8383f2.f27939i = fValueOf2.floatValue();
                                                            if (f13.floatValue() != 0.5f) {
                                                                c8383f2.f29109I0 = f13.floatValue();
                                                            }
                                                            if (fValueOf8.floatValue() != 0.5f) {
                                                                c8383f2.f29110J0 = fValueOf8.floatValue();
                                                            }
                                                            str14 = str23;
                                                            str18 = str;
                                                            str17 = str31;
                                                            str16 = str5;
                                                            str5 = str16;
                                                            str31 = str17;
                                                            str = str18;
                                                            it11 = it4;
                                                            str22 = str3;
                                                            str23 = str14;
                                                            str25 = str15;
                                                            break;
                                                        }
                                                        c8383f2.f27939i = fValueOf2.floatValue();
                                                        if (f13.floatValue() != 0.5f) {
                                                            c8383f2.f29109I0 = f13.floatValue();
                                                        }
                                                        if (fValueOf8.floatValue() != 0.5f) {
                                                            c8383f2.f29110J0 = fValueOf8.floatValue();
                                                        }
                                                    } catch (NumberFormatException unused5) {
                                                    }
                                                    fValueOf2 = Float.valueOf(c7890cM10343B13.mo10361g());
                                                    f13 = fValueOf7;
                                                    str14 = str23;
                                                    str18 = str;
                                                    str17 = str31;
                                                    str16 = str5;
                                                    str5 = str16;
                                                    str31 = str17;
                                                    str = str18;
                                                    it11 = it4;
                                                    str22 = str3;
                                                    str23 = str14;
                                                    str25 = str15;
                                                    break;
                                                case 7:
                                                    C7890c c7890cM10343B14 = c7893f9.m10343B(next4);
                                                    if (c7890cM10343B14 instanceof C7888a) {
                                                        C7888a c7888a17 = (C7888a) c7890cM10343B14;
                                                        str3 = str22;
                                                        if (c7888a17.f26950e.size() >= 1) {
                                                            int i21 = 0;
                                                            while (i21 < c7888a17.f26950e.size()) {
                                                                C7890c c7890cM10342A5 = c7888a17.m10342A(i21);
                                                                int i22 = i21;
                                                                if (c7890cM10342A5 instanceof C7888a) {
                                                                    C7888a c7888a18 = (C7888a) c7890cM10342A5;
                                                                    if (c7888a18.f26950e.size() > 0) {
                                                                        String strM10360f12 = c7888a18.m10342A(0).m10360f();
                                                                        c7888a2 = c7888a17;
                                                                        int size2 = c7888a18.f26950e.size();
                                                                        str20 = str25;
                                                                        if (size2 != 2) {
                                                                            if (size2 == 3) {
                                                                                fM10344D3 = c7888a18.m10344D(1);
                                                                                fM3560a4 = c6553g.f27986a.m3560a(c7888a18.m10344D(2));
                                                                            } else if (size2 != 4) {
                                                                                fM3560a4 = Float.NaN;
                                                                                fM10344D3 = Float.NaN;
                                                                                fM3560a5 = Float.NaN;
                                                                            } else {
                                                                                float fM10344D5 = c7888a18.m10344D(1);
                                                                                fM3560a4 = c6553g.f27986a.m3560a(c7888a18.m10344D(2));
                                                                                fM10344D3 = fM10344D5;
                                                                                fM3560a5 = c6553g.f27986a.m3560a(c7888a18.m10344D(3));
                                                                            }
                                                                            c8383f2.m10592q(strM10360f12);
                                                                            if (!Float.isNaN(fM10344D3)) {
                                                                                if (c8383f2.f29114o0 == null) {
                                                                                    c8383f2.f29114o0 = new HashMap<>();
                                                                                }
                                                                                c8383f2.f29114o0.put(strM10360f12, Float.valueOf(fM10344D3));
                                                                            }
                                                                            if (!Float.isNaN(fM3560a4)) {
                                                                                if (c8383f2.f29115p0 == null) {
                                                                                    c8383f2.f29115p0 = new HashMap<>();
                                                                                }
                                                                                c8383f2.f29115p0.put(strM10360f12, Float.valueOf(fM3560a4));
                                                                            }
                                                                            if (!Float.isNaN(fM3560a5)) {
                                                                                if (c8383f2.f29116q0 == null) {
                                                                                    c8383f2.f29116q0 = new HashMap<>();
                                                                                }
                                                                                c8383f2.f29116q0.put(strM10360f12, Float.valueOf(fM3560a5));
                                                                            }
                                                                        } else {
                                                                            fM10344D3 = c7888a18.m10344D(1);
                                                                            fM3560a4 = Float.NaN;
                                                                        }
                                                                        fM3560a5 = fM3560a4;
                                                                        c8383f2.m10592q(strM10360f12);
                                                                        if (!Float.isNaN(fM10344D3)) {
                                                                            if (c8383f2.f29114o0 == null) {
                                                                                c8383f2.f29114o0 = new HashMap<>();
                                                                            }
                                                                            c8383f2.f29114o0.put(strM10360f12, Float.valueOf(fM10344D3));
                                                                        }
                                                                        if (!Float.isNaN(fM3560a4)) {
                                                                            if (c8383f2.f29115p0 == null) {
                                                                                c8383f2.f29115p0 = new HashMap<>();
                                                                            }
                                                                            c8383f2.f29115p0.put(strM10360f12, Float.valueOf(fM3560a4));
                                                                        }
                                                                        if (!Float.isNaN(fM3560a5)) {
                                                                            if (c8383f2.f29116q0 == null) {
                                                                                c8383f2.f29116q0 = new HashMap<>();
                                                                            }
                                                                            c8383f2.f29116q0.put(strM10360f12, Float.valueOf(fM3560a5));
                                                                        }
                                                                    } else {
                                                                        c7888a2 = c7888a17;
                                                                        str20 = str25;
                                                                    }
                                                                } else {
                                                                    c7888a2 = c7888a17;
                                                                    str20 = str25;
                                                                    c8383f2.m10592q(c7890cM10342A5.m10360f());
                                                                }
                                                                i21 = i22 + 1;
                                                                c7888a17 = c7888a2;
                                                                str25 = str20;
                                                            }
                                                            str15 = str25;
                                                            str14 = str23;
                                                            str18 = str;
                                                            str17 = str31;
                                                            str16 = str5;
                                                            str5 = str16;
                                                            str31 = str17;
                                                            str = str18;
                                                            it11 = it4;
                                                            str22 = str3;
                                                            str23 = str14;
                                                            str25 = str15;
                                                            break;
                                                        }
                                                    } else {
                                                        str3 = str22;
                                                    }
                                                    PrintStream printStream2 = System.err;
                                                    StringBuilder sbM32e2 = C0004e.m32e(str29, " contains should be an array \"");
                                                    sbM32e2.append(c7890cM10343B14.m10360f());
                                                    sbM32e2.append("\"");
                                                    printStream2.println(sbM32e2.toString());
                                                    break;
                                                case 8:
                                                    c8383f2.f29107G0 = c7893f9.m10343B(next4).mo10362n();
                                                    str3 = str22;
                                                    str14 = str23;
                                                    str15 = str25;
                                                    str18 = str;
                                                    str17 = str31;
                                                    str16 = str5;
                                                    str5 = str16;
                                                    str31 = str17;
                                                    str = str18;
                                                    it11 = it4;
                                                    str22 = str3;
                                                    str23 = str14;
                                                    str25 = str15;
                                                    break;
                                                case 9:
                                                    c8383f2.f29102B0 = c7893f9.m10343B(next4).mo10362n();
                                                    str3 = str22;
                                                    str14 = str23;
                                                    str15 = str25;
                                                    str18 = str;
                                                    str17 = str31;
                                                    str16 = str5;
                                                    str5 = str16;
                                                    str31 = str17;
                                                    str = str18;
                                                    it11 = it4;
                                                    str22 = str3;
                                                    str23 = str14;
                                                    str25 = str15;
                                                    break;
                                                case 10:
                                                    if (c7893f9.m10343B(next4).m10360f().equals(str22)) {
                                                        c8383f2.f29108H0 = 0;
                                                    } else {
                                                        c8383f2.f29108H0 = 1;
                                                    }
                                                    str3 = str22;
                                                    str14 = str23;
                                                    str15 = str25;
                                                    str18 = str;
                                                    str17 = str31;
                                                    str16 = str5;
                                                    str5 = str16;
                                                    str31 = str17;
                                                    str = str18;
                                                    it11 = it4;
                                                    str22 = str3;
                                                    str23 = str14;
                                                    str25 = str15;
                                                    break;
                                                case 11:
                                                    c8383f2.f29101A0 = c7893f9.m10343B(next4).mo10362n();
                                                    str3 = str22;
                                                    str14 = str23;
                                                    str15 = str25;
                                                    str18 = str;
                                                    str17 = str31;
                                                    str16 = str5;
                                                    str5 = str16;
                                                    str31 = str17;
                                                    str = str18;
                                                    it11 = it4;
                                                    str22 = str3;
                                                    str23 = str14;
                                                    str25 = str15;
                                                    break;
                                                case 12:
                                                    String strM10360f13 = c7893f9.m10343B(next4).m10360f();
                                                    c8383f2.f29117r0 = C8047f.e.valueMap.containsKey(strM10360f13) ? C8047f.e.valueMap.get(strM10360f13).intValue() : -1;
                                                    str3 = str22;
                                                    str14 = str23;
                                                    str15 = str25;
                                                    str18 = str;
                                                    str17 = str31;
                                                    str16 = str5;
                                                    str5 = str16;
                                                    str31 = str17;
                                                    str = str18;
                                                    it11 = it4;
                                                    str22 = str3;
                                                    str23 = str14;
                                                    str25 = str15;
                                                    break;
                                                default:
                                                    C8043b.m10581a(c6553g, c7893f9, c6553g.m10596b(str29), dVar, next4);
                                                    str3 = str22;
                                                    str14 = str23;
                                                    str15 = str25;
                                                    str18 = str;
                                                    str17 = str31;
                                                    str16 = str5;
                                                    str5 = str16;
                                                    str31 = str17;
                                                    str = str18;
                                                    it11 = it4;
                                                    str22 = str3;
                                                    str23 = str14;
                                                    str25 = str15;
                                                    break;
                                            }
                                        } else {
                                            str3 = str22;
                                        }
                                        str4 = str23;
                                        str6 = str;
                                        str11 = str31;
                                        str13 = str5;
                                        str5 = str13;
                                        break;
                                    }
                                    break;
                                case 9:
                                    C8043b.m10586f(0, c6553g, str29, c7893f9);
                                default:
                                    str3 = str22;
                                    str4 = str23;
                                    str24 = str24;
                                    str25 = str25;
                                    str6 = str;
                                    str11 = str31;
                                    break;
                            }
                        } else {
                            str2 = str21;
                            str3 = str22;
                            str4 = str23;
                            str24 = str24;
                            str25 = str25;
                            str11 = str27;
                            str5 = str28;
                            str6 = str;
                            C8043b.m10587g(c6553g, dVar, str29, c7893f9);
                        }
                    } else {
                        str2 = str21;
                        str3 = str22;
                        str4 = str23;
                        str24 = str24;
                        str25 = str25;
                        str11 = str27;
                        str5 = str28;
                        str6 = str;
                        if (c7890cM10343B instanceof C7892e) {
                            dVar.f27967a.put(str29, Integer.valueOf(c7890cM10343B.mo10362n()));
                        }
                    }
                    str7 = str11;
                    c7893f4 = c7893f5;
                    str21 = str2;
                    str23 = str4;
                    str27 = str7;
                    str22 = str3;
                    str25 = str25;
                    str26 = str6;
                    str24 = str24;
                    str28 = str5;
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final C7893f m8858b(AbstractC6550D abstractC6550D) throws C7894g {
        String string = abstractC6550D.mo8840a().toString();
        C7893f c7893f = this.f22074a;
        C7890c c7890cM10348I = c7893f.m10348I(string);
        if ((c7890cM10348I instanceof C7893f ? (C7893f) c7890cM10348I : null) == null) {
            c7893f.m10354P(string, new C7893f(new char[0]));
        }
        C7890c c7890cM10343B = c7893f.m10343B(string);
        if (c7890cM10343B instanceof C7893f) {
            return (C7893f) c7890cM10343B;
        }
        StringBuilder sbM3022h = C1787a.m3022h("no object found for key <", string, ">, found [");
        sbM3022h.append(c7890cM10343B.m10363q());
        sbM3022h.append("] : ");
        sbM3022h.append(c7890cM10343B);
        throw new C7894g(sbM3022h.toString(), c7893f);
    }

    /* JADX INFO: renamed from: c */
    public final a m8859c(float f10) throws C7894g {
        Integer numValueOf = Integer.valueOf(m8864h());
        C6551E c6551e = new C6551E(numValueOf);
        C7893f c7893fM8858b = m8858b(c6551e);
        c7893fM8858b.m10356R("type", "hGuideline");
        c7893fM8858b.m10355Q(TtmlNode.END, f10);
        m8866j(9);
        m8866j(Float.hashCode(f10));
        return new a(numValueOf, 0, c6551e);
    }

    /* JADX INFO: renamed from: d */
    public final b m8860d(float f10) throws C7894g {
        Integer numValueOf = Integer.valueOf(m8864h());
        C6551E c6551e = new C6551E(numValueOf);
        C7893f c7893fM8858b = m8858b(c6551e);
        c7893fM8858b.m10356R("type", "vGuideline");
        c7893fM8858b.m10355Q(TtmlNode.END, f10);
        m8866j(5);
        m8866j(Float.hashCode(f10));
        return new b(numValueOf, 0, c6551e);
    }

    /* JADX INFO: renamed from: e */
    public final b m8861e(float f10) throws C7894g {
        Integer numValueOf = Integer.valueOf(m8864h());
        C6551E c6551e = new C6551E(numValueOf);
        C7888a c7888a = new C7888a(new char[0]);
        c7888a.m10358s(C7895h.m10366s(TtmlNode.START));
        c7888a.m10358s(new C7892e(f10));
        C7893f c7893fM8858b = m8858b(c6551e);
        c7893fM8858b.m10356R("type", "vGuideline");
        c7893fM8858b.m10354P("percent", c7888a);
        m8866j(3);
        m8866j(Float.hashCode(f10));
        return new b(numValueOf, 0, c6551e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC6565j)) {
            return false;
        }
        return C19981l.m26521c(this.f22074a, ((AbstractC6565j) obj).f22074a);
    }

    /* JADX INFO: renamed from: f */
    public final b m8862f(float f10) throws C7894g {
        Integer numValueOf = Integer.valueOf(m8864h());
        C6551E c6551e = new C6551E(numValueOf);
        C7893f c7893fM8858b = m8858b(c6551e);
        c7893fM8858b.m10356R("type", "vGuideline");
        c7893fM8858b.m10355Q(TtmlNode.START, f10);
        m8866j(1);
        m8866j(Float.hashCode(f10));
        return new b(numValueOf, 0, c6551e);
    }

    /* JADX INFO: renamed from: g */
    public final a m8863g(float f10) throws C7894g {
        Integer numValueOf = Integer.valueOf(m8864h());
        C6551E c6551e = new C6551E(numValueOf);
        C7893f c7893fM8858b = m8858b(c6551e);
        c7893fM8858b.m10356R("type", "hGuideline");
        c7893fM8858b.m10355Q(TtmlNode.START, f10);
        m8866j(7);
        m8866j(Float.hashCode(f10));
        return new a(numValueOf, 0, c6551e);
    }

    /* JADX INFO: renamed from: h */
    public final int m8864h() {
        int i10 = this.f22077d;
        this.f22077d = i10 + 1;
        return i10;
    }

    public final int hashCode() {
        return this.f22074a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public final C6547A m8865i(AbstractC6550D[] abstractC6550DArr, C6559d c6559d) throws C7894g {
        C6547A c6547a = new C6547A(Integer.valueOf(m8864h()));
        C7888a c7888a = new C7888a(new char[0]);
        for (AbstractC6550D abstractC6550D : abstractC6550DArr) {
            Object obj = abstractC6550D.f22035b.get(C19965G.f64588a.mo26494b(C6558c.class).mo26515i());
            if (!(obj instanceof C6558c)) {
                obj = null;
            }
            if (((C6558c) obj) != null) {
                new ArrayList().add(C7895h.m10366s(abstractC6550D.mo8840a().toString()));
                throw null;
            }
            c7888a.m10358s(C7895h.m10366s(abstractC6550D.mo8840a().toString()));
        }
        C7888a c7888a2 = new C7888a(new char[0]);
        c7888a2.m10358s(C7895h.m10366s(c6559d.f22056a));
        Float f10 = c6559d.f22057b;
        c7888a2.m10358s(new C7892e(f10 != null ? f10.floatValue() : 0.5f));
        C7893f c7893fM8858b = m8858b(c6547a);
        c7893fM8858b.m10356R("type", "hChain");
        c7893fM8858b.m10354P("contains", c7888a);
        c7893fM8858b.m10354P(TtmlNode.TAG_STYLE, c7888a2);
        m8866j(16);
        for (AbstractC6550D abstractC6550D2 : abstractC6550DArr) {
            m8866j(abstractC6550D2.hashCode());
        }
        m8866j(c6559d.hashCode());
        return c6547a;
    }

    /* JADX INFO: renamed from: j */
    public final void m8866j(int i10) {
        this.f22075b = ((this.f22075b * 1009) + i10) % 1000000007;
    }

    public AbstractC6565j() {
        this(null);
    }
}
