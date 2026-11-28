package U1;

import H.C1151a;
import I.W;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.firebase.messaging.Constants;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Y1.f f21797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21800d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f21801a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f21802b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final D f21803c;

        public a(Object obj, int i10, D d10) {
            this.f21801a = obj;
            this.f21802b = i10;
            this.f21803c = d10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.l.c(this.f21801a, aVar.f21801a) && this.f21802b == aVar.f21802b && this.f21803c.equals(aVar.f21803c);
        }

        public final int hashCode() {
            return this.f21803c.hashCode() + W.a(this.f21802b, this.f21801a.hashCode() * 31, 31);
        }

        public final String toString() {
            return "HorizontalAnchor(id=" + this.f21801a + ", index=" + this.f21802b + ", reference=" + this.f21803c + ')';
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f21804a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f21805b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final D f21806c;

        public b(Object obj, int i10, D d10) {
            this.f21804a = obj;
            this.f21805b = i10;
            this.f21806c = d10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.jvm.internal.l.c(this.f21804a, bVar.f21804a) && this.f21805b == bVar.f21805b && kotlin.jvm.internal.l.c(this.f21806c, bVar.f21806c);
        }

        public final int hashCode() {
            return this.f21806c.hashCode() + W.a(this.f21805b, this.f21804a.hashCode() * 31, 31);
        }

        public final String toString() {
            return "VerticalAnchor(id=" + this.f21804a + ", index=" + this.f21805b + ", reference=" + this.f21806c + ')';
        }
    }

    public j(Y1.f fVar) {
        new ArrayList();
        this.f21797a = fVar != null ? fVar.clone() : new Y1.f(new char[0]);
        this.f21799c = ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
        this.f21800d = ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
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
    public final void a(G g10) throws Y1.g {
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
        Y1.f fVar;
        String strM;
        Y1.f fVar2;
        String strM2;
        String str11;
        Y1.f fVar3;
        Iterator<String> it;
        String str12;
        String strK;
        byte b11;
        String strF;
        int iN;
        Iterator<String> it2;
        float fN;
        float F10;
        float F11;
        float F12;
        String str13;
        byte b12;
        Iterator<String> it3;
        int i11;
        Y1.a aVar;
        float fD;
        float fA;
        float f10;
        float fA2;
        float fA3;
        float fD2;
        String strF2;
        byte b13;
        Iterator<String> it4;
        byte b14;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String strF3;
        String str19;
        String strJ;
        Float fValueOf;
        Float f11;
        byte b15;
        String strF4;
        String strJ2;
        String strJ3;
        float fN2;
        float f12;
        float F13;
        float F14;
        Float fValueOf2;
        Float f13;
        Y1.a aVar2;
        String str20;
        float fD3;
        float fA4;
        float fA5;
        String str21 = "hGuideline";
        String str22 = "hFlow";
        String str23 = "hChain";
        String str24 = "vGuideline";
        String str25 = "type";
        String str26 = TtmlNode.START;
        String str27 = TtmlNode.END;
        String str28 = "bottom";
        byte b16 = -1;
        Z1.b.d dVar = new Z1.b.d();
        dVar.f27577a = new HashMap<>();
        dVar.f27578b = new HashMap<>();
        dVar.f27579c = new HashMap<>();
        Y1.f fVar4 = this.f21797a;
        for (String str29 : fVar4.O()) {
            Y1.c cVarB = fVar4.B(str29);
            str29.getClass();
            Y1.f fVar5 = fVar4;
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
                    if (cVarB instanceof Y1.a) {
                        Y1.a aVar3 = (Y1.a) cVarB;
                        int i12 = 0;
                        while (i12 < aVar3.f26592e.size()) {
                            Y1.c cVarA = aVar3.A(i12);
                            if (cVarA instanceof Y1.a) {
                                Y1.a aVar4 = (Y1.a) cVarA;
                                if (aVar4.f26592e.size() > 1) {
                                    String strJ4 = aVar4.J(0);
                                    strJ4.getClass();
                                    switch (strJ4.hashCode()) {
                                        case -1785507558:
                                            str8 = str2;
                                            str9 = str24;
                                            str10 = str4;
                                            b16 = strJ4.equals(str9) ? (byte) 0 : (byte) -1;
                                            break;
                                        case -1252464839:
                                            str8 = str2;
                                            str10 = str4;
                                            if (strJ4.equals(str10)) {
                                                str9 = str24;
                                                b16 = 1;
                                            } else {
                                                b16 = -1;
                                                str9 = str24;
                                            }
                                            break;
                                        case -851656725:
                                            str8 = str2;
                                            if (strJ4.equals("vChain")) {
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
                                            if (strJ4.equals(str8)) {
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
                                            Y1.c cVarA2 = aVar4.A(1);
                                            if ((cVarA2 instanceof Y1.f) && (strM = (fVar = (Y1.f) cVarA2).M("id")) != null) {
                                                Z1.b.f(1, g10, strM, fVar);
                                            }
                                            break;
                                        case 1:
                                            i10 = 1;
                                            Z1.b.b(0, g10, dVar, aVar4);
                                            break;
                                        case 2:
                                            i10 = 1;
                                            Z1.b.b(1, g10, dVar, aVar4);
                                            break;
                                        case 3:
                                            Y1.c cVarA3 = aVar4.A(1);
                                            if ((cVarA3 instanceof Y1.f) && (strM2 = (fVar2 = (Y1.f) cVarA3).M("id")) != null) {
                                                Z1.b.f(0, g10, strM2, fVar2);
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
                    fVar4 = fVar5;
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
                    if (cVarB instanceof Y1.f) {
                        Y1.f fVar6 = (Y1.f) cVarB;
                        for (String str30 : fVar6.O()) {
                            Y1.c cVarB2 = fVar6.B(str30);
                            HashMap<String, ArrayList<String>> map = dVar.f27579c;
                            ArrayList<String> arrayList = map.containsKey(str30) ? map.get(str30) : null;
                            if (arrayList != null && (cVarB2 instanceof Y1.f)) {
                                Iterator<String> it5 = arrayList.iterator();
                                while (it5.hasNext()) {
                                    Z1.b.g(g10, dVar, it5.next(), (Y1.f) cVarB2);
                                }
                            }
                        }
                    }
                    fVar4 = fVar5;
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
                    if (cVarB instanceof Y1.f) {
                        Y1.f fVar7 = (Y1.f) cVarB;
                        Iterator<String> it6 = fVar7.O().iterator();
                        while (it6.hasNext()) {
                            String next = it6.next();
                            Y1.c cVarB3 = fVar7.B(next);
                            if (cVarB3 instanceof Y1.e) {
                                dVar.f27577a.put(next, Integer.valueOf(cVarB3.n()));
                            } else {
                                if (cVarB3 instanceof Y1.f) {
                                    Y1.f fVar8 = (Y1.f) cVarB3;
                                    if (fVar8.N(Constants.MessagePayloadKeys.FROM) && fVar8.N("to")) {
                                        float fA6 = dVar.a(fVar8.B(Constants.MessagePayloadKeys.FROM));
                                        float fA7 = dVar.a(fVar8.B("to"));
                                        String strM3 = fVar8.M("prefix");
                                        String strM4 = fVar8.M("postfix");
                                        HashMap<String, Z1.b.InterfaceC0309b> map2 = dVar.f27578b;
                                        if (map2.containsKey(next)) {
                                            map2.get(next);
                                        }
                                        fVar3 = fVar7;
                                        Z1.b.a aVar5 = new Z1.b.a();
                                        it = it6;
                                        aVar5.f27570a = false;
                                        aVar5.f27573d = 0.0f;
                                        if (strM3 == null) {
                                            strM3 = "";
                                        }
                                        aVar5.f27571b = strM3;
                                        if (strM4 == null) {
                                            strM4 = "";
                                        }
                                        aVar5.f27572c = strM4;
                                        aVar5.f27574e = fA7;
                                        map2.put(next, aVar5);
                                        HashMap<String, ArrayList<String>> map3 = dVar.f27579c;
                                        ArrayList<String> arrayList2 = new ArrayList<>();
                                        int i13 = (int) fA6;
                                        int i14 = (int) fA7;
                                        int i15 = i13;
                                        while (i13 <= i14) {
                                            arrayList2.add(aVar5.f27571b + i15 + aVar5.f27572c);
                                            i15 += (int) 1.0f;
                                            i13++;
                                            str11 = str11;
                                        }
                                        str12 = str11;
                                        map3.put(next, arrayList2);
                                    } else {
                                        fVar3 = fVar7;
                                        it = it6;
                                        str12 = str11;
                                        if (fVar8.N(Constants.MessagePayloadKeys.FROM) && fVar8.N("step")) {
                                            float fA8 = dVar.a(fVar8.B(Constants.MessagePayloadKeys.FROM));
                                            float fA9 = dVar.a(fVar8.B("step"));
                                            HashMap<String, Z1.b.InterfaceC0309b> map4 = dVar.f27578b;
                                            if (map4.containsKey(next)) {
                                                map4.get(next);
                                            }
                                            Z1.b.c cVar = new Z1.b.c();
                                            cVar.f27575a = fA9;
                                            cVar.f27576b = fA8;
                                            map4.put(next, cVar);
                                        } else if (fVar8.N("ids")) {
                                            Y1.c cVarB4 = fVar8.B("ids");
                                            if (!(cVarB4 instanceof Y1.a)) {
                                                throw new Y1.g("no array found for key <ids>, found [" + cVarB4.q() + "] : " + cVarB4, fVar8);
                                            }
                                            Y1.a aVar6 = (Y1.a) cVarB4;
                                            ArrayList<String> arrayList3 = new ArrayList<>();
                                            for (int i16 = 0; i16 < aVar6.f26592e.size(); i16++) {
                                                arrayList3.add(aVar6.J(i16));
                                            }
                                            dVar.f27579c.put(next, arrayList3);
                                        } else if (fVar8.N("tag")) {
                                            String strK2 = fVar8.K("tag");
                                            HashMap<String, ArrayList<String>> map5 = g10.f27599e;
                                            dVar.f27579c.put(next, map5.containsKey(strK2) ? map5.get(strK2) : null);
                                        }
                                    }
                                }
                                fVar7 = fVar3;
                                it6 = it;
                                str11 = str12;
                            }
                            fVar3 = fVar7;
                            it = it6;
                            str12 = str11;
                            fVar7 = fVar3;
                            it6 = it;
                            str11 = str12;
                        }
                    }
                    str7 = str11;
                    fVar4 = fVar5;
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
                    if (cVarB instanceof Y1.f) {
                        Y1.f fVar9 = (Y1.f) cVarB;
                        Iterator<String> it7 = fVar9.O().iterator();
                        while (true) {
                            if (it7.hasNext()) {
                                Iterator<String> it8 = it7;
                                if (it7.next().equals(str25)) {
                                    strK = fVar9.K(str25);
                                } else {
                                    it7 = it8;
                                }
                            } else {
                                strK = null;
                            }
                        }
                        if (strK != null) {
                            String str31 = str27;
                            str5 = str28;
                            switch (strK.hashCode()) {
                                case -1785507558:
                                    str2 = str21;
                                    if (strK.equals(str24)) {
                                        b11 = 0;
                                    } else {
                                        b11 = -1;
                                    }
                                    break;
                                case -1354837162:
                                    str2 = str21;
                                    if (strK.equals("column")) {
                                        b11 = 1;
                                    } else {
                                        b11 = -1;
                                    }
                                    break;
                                case -1252464839:
                                    str2 = str21;
                                    if (strK.equals(str23)) {
                                        b11 = 2;
                                    } else {
                                        b11 = -1;
                                    }
                                    break;
                                case -851656725:
                                    str2 = str21;
                                    if (strK.equals("vChain")) {
                                        b11 = 3;
                                    } else {
                                        b11 = -1;
                                    }
                                    break;
                                case -333143113:
                                    str2 = str21;
                                    if (strK.equals("barrier")) {
                                        b11 = 4;
                                    } else {
                                        b11 = -1;
                                    }
                                    break;
                                case 113114:
                                    str2 = str21;
                                    if (strK.equals("row")) {
                                        b11 = 5;
                                    } else {
                                        b11 = -1;
                                    }
                                    break;
                                case 3181382:
                                    str2 = str21;
                                    if (strK.equals("grid")) {
                                        b11 = 6;
                                    } else {
                                        b11 = -1;
                                    }
                                    break;
                                case 98238902:
                                    str2 = str21;
                                    if (strK.equals(str22)) {
                                        b11 = 7;
                                    } else {
                                        b11 = -1;
                                    }
                                    break;
                                case 111168196:
                                    str2 = str21;
                                    if (strK.equals("vFlow")) {
                                        b11 = 8;
                                    } else {
                                        b11 = -1;
                                    }
                                    break;
                                case 965681512:
                                    if (strK.equals(str21)) {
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
                                    Z1.b.f(1, g10, str29, fVar9);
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
                                    Z1.a aVarB = g10.b(str29);
                                    Object obj = aVarB.f27539c;
                                    if (obj == null || !(obj instanceof a2.g)) {
                                        Z1.f.d dVar2 = Z1.f.d.GRID;
                                        if (strK.charAt(0) == 'r') {
                                            dVar2 = Z1.f.d.ROW;
                                        } else if (strK.charAt(0) == 'c') {
                                            dVar2 = Z1.f.d.COLUMN;
                                        }
                                        a2.g gVar = new a2.g(g10, dVar2);
                                        aVarB.f27539c = gVar;
                                        aVarB.a(gVar.b());
                                    }
                                    a2.g gVar2 = (a2.g) aVarB.f27539c;
                                    Iterator<String> it9 = fVar9.O().iterator();
                                    while (it9.hasNext()) {
                                        String next2 = it9.next();
                                        next2.getClass();
                                        switch (next2) {
                                            case "orientation":
                                                it2 = it9;
                                                gVar2.f28725s0 = fVar9.B(next2).n();
                                                break;
                                            case "padding":
                                                Y1.c cVarB5 = fVar9.B(next2);
                                                if (cVarB5 instanceof Y1.a) {
                                                    Y1.a aVar7 = (Y1.a) cVarB5;
                                                    if (aVar7.f26592e.size() > 1) {
                                                        fN = aVar7.F(0);
                                                        F11 = aVar7.F(1);
                                                        it2 = it9;
                                                        if (aVar7.f26592e.size() > 2) {
                                                            F10 = aVar7.F(2);
                                                            try {
                                                                try {
                                                                    F12 = ((Y1.a) cVarB5).F(3);
                                                                } catch (ArrayIndexOutOfBoundsException unused) {
                                                                    F12 = 0.0f;
                                                                }
                                                            } catch (ArrayIndexOutOfBoundsException unused2) {
                                                            }
                                                        } else {
                                                            F10 = fN;
                                                        }
                                                    } else {
                                                        it2 = it9;
                                                        fN = cVarB5.n();
                                                        F10 = fN;
                                                        F11 = F10;
                                                    }
                                                    F12 = F11;
                                                } else {
                                                    it2 = it9;
                                                    fN = cVarB5.n();
                                                    F10 = fN;
                                                    F11 = F10;
                                                    F12 = F11;
                                                }
                                                gVar2.f28721o0 = Math.round(g10.f27595a.a(fN));
                                                gVar2.f28723q0 = Math.round(g10.f27595a.a(F11));
                                                gVar2.f28722p0 = Math.round(g10.f27595a.a(F10));
                                                gVar2.f28724r0 = Math.round(g10.f27595a.a(F12));
                                                break;
                                            case "contains":
                                                Y1.c cVarI = fVar9.I(next2);
                                                Y1.a aVar8 = cVarI instanceof Y1.a ? (Y1.a) cVarI : null;
                                                if (aVar8 != null) {
                                                    for (int i17 = 0; i17 < aVar8.f26592e.size(); i17++) {
                                                        gVar2.q(g10.b(aVar8.A(i17).f()));
                                                    }
                                                }
                                                it2 = it9;
                                                break;
                                            case "hGap":
                                                gVar2.f28728v0 = g10.f27595a.a(fVar9.B(next2).g());
                                                it2 = it9;
                                                break;
                                            case "rows":
                                                int iN2 = fVar9.B(next2).n();
                                                if (iN2 > 0) {
                                                    if (gVar2.f27593l0 != Z1.f.d.COLUMN) {
                                                        gVar2.f28726t0 = iN2;
                                                    }
                                                }
                                                it2 = it9;
                                                break;
                                            case "vGap":
                                                gVar2.f28729w0 = g10.f27595a.a(fVar9.B(next2).g());
                                                it2 = it9;
                                                break;
                                            case "flags":
                                                try {
                                                    Y1.c cVarB6 = fVar9.B(next2);
                                                    if (cVarB6 instanceof Y1.e) {
                                                        iN = cVarB6.n();
                                                        strF = "";
                                                    } else {
                                                        strF = cVarB6.f();
                                                        iN = 0;
                                                    }
                                                } catch (Exception e10) {
                                                    System.err.println("Error parsing grid flags " + e10);
                                                    strF = "";
                                                }
                                                if (strF == null || strF.isEmpty()) {
                                                    gVar2.f28719B0 = iN;
                                                } else {
                                                    gVar2.getClass();
                                                    if (!strF.isEmpty()) {
                                                        String[] strArrSplit = strF.split("\\|");
                                                        gVar2.f28719B0 = 0;
                                                        int length = strArrSplit.length;
                                                        int i18 = 0;
                                                        while (i18 < length) {
                                                            String lowerCase = strArrSplit[i18].toLowerCase();
                                                            lowerCase.getClass();
                                                            String[] strArr = strArrSplit;
                                                            if (lowerCase.equals("subgridbycolrow")) {
                                                                gVar2.f28719B0 |= 1;
                                                            } else if (lowerCase.equals("spansrespectwidgetorder")) {
                                                                gVar2.f28719B0 |= 2;
                                                            }
                                                            i18++;
                                                            strArrSplit = strArr;
                                                        }
                                                    }
                                                }
                                                it2 = it9;
                                                break;
                                            case "skips":
                                                String strF5 = fVar9.B(next2).f();
                                                if (strF5 != null && strF5.contains(":")) {
                                                    gVar2.f28718A0 = strF5;
                                                }
                                                it2 = it9;
                                                break;
                                            case "spans":
                                                String strF6 = fVar9.B(next2).f();
                                                if (strF6 != null && strF6.contains(":")) {
                                                    gVar2.f28732z0 = strF6;
                                                }
                                                it2 = it9;
                                                break;
                                            case "rowWeights":
                                                String strF7 = fVar9.B(next2).f();
                                                if (strF7 != null && strF7.contains(",")) {
                                                    gVar2.f28730x0 = strF7;
                                                }
                                                it2 = it9;
                                                break;
                                            case "columns":
                                                int iN3 = fVar9.B(next2).n();
                                                if (iN3 > 0) {
                                                    if (gVar2.f27593l0 != Z1.f.d.ROW) {
                                                        gVar2.f28727u0 = iN3;
                                                    }
                                                }
                                                it2 = it9;
                                                break;
                                            case "columnWeights":
                                                String strF8 = fVar9.B(next2).f();
                                                if (strF8 != null && strF8.contains(",")) {
                                                    gVar2.f28731y0 = strF8;
                                                }
                                                it2 = it9;
                                                break;
                                            default:
                                                Z1.b.a(g10, fVar9, g10.b(str29), dVar, next2);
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
                                    a2.d dVar3 = strK.charAt(0) == 'h' ? (a2.i) g10.e(Z1.f.d.HORIZONTAL_CHAIN) : (a2.j) g10.e(Z1.f.d.VERTICAL_CHAIN);
                                    dVar3.f27535a = str29;
                                    Iterator<String> it10 = fVar9.O().iterator();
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
                                                    Z1.b.c(g10, fVar9, dVar3, dVar, next3);
                                                    it10 = it3;
                                                    str13 = str5;
                                                    break;
                                                case 1:
                                                    it3 = it10;
                                                    str5 = str13;
                                                    Y1.c cVarB7 = fVar9.B(next3);
                                                    if (cVarB7 instanceof Y1.a) {
                                                        Y1.a aVar9 = (Y1.a) cVarB7;
                                                        if (aVar9.f26592e.size() >= 1) {
                                                            int i19 = 0;
                                                            while (i19 < aVar9.f26592e.size()) {
                                                                Y1.c cVarA4 = aVar9.A(i19);
                                                                if (cVarA4 instanceof Y1.a) {
                                                                    Y1.a aVar10 = (Y1.a) cVarA4;
                                                                    if (aVar10.f26592e.size() > 0) {
                                                                        String strF9 = aVar10.A(0).f();
                                                                        i11 = i19;
                                                                        int size = aVar10.f26592e.size();
                                                                        aVar = aVar9;
                                                                        if (size != 2) {
                                                                            if (size == 3) {
                                                                                fD2 = aVar10.D(1);
                                                                                fA = g10.f27595a.a(aVar10.D(2));
                                                                                fA3 = fA;
                                                                            } else if (size == 4) {
                                                                                fD2 = aVar10.D(1);
                                                                                float fA10 = g10.f27595a.a(aVar10.D(2));
                                                                                fA = g10.f27595a.a(aVar10.D(3));
                                                                                fA3 = fA10;
                                                                            } else if (size != 6) {
                                                                                fA = Float.NaN;
                                                                                f10 = Float.NaN;
                                                                                fA2 = Float.NaN;
                                                                                fD = Float.NaN;
                                                                                fA3 = Float.NaN;
                                                                            } else {
                                                                                float fD4 = aVar10.D(1);
                                                                                fA3 = g10.f27595a.a(aVar10.D(2));
                                                                                float fA11 = g10.f27595a.a(aVar10.D(3));
                                                                                float fA12 = g10.f27595a.a(aVar10.D(4));
                                                                                fA2 = g10.f27595a.a(aVar10.D(5));
                                                                                fA = fA11;
                                                                                fD = fD4;
                                                                                f10 = fA12;
                                                                            }
                                                                            fD = fD2;
                                                                            f10 = Float.NaN;
                                                                            fA2 = Float.NaN;
                                                                        } else {
                                                                            fD = aVar10.D(1);
                                                                            fA = Float.NaN;
                                                                            f10 = Float.NaN;
                                                                            fA2 = Float.NaN;
                                                                            fA3 = Float.NaN;
                                                                        }
                                                                        dVar3.q(strF9);
                                                                        String string = strF9.toString();
                                                                        if (!Float.isNaN(fD)) {
                                                                            dVar3.f28687o0.put(string, Float.valueOf(fD));
                                                                        }
                                                                        if (!Float.isNaN(fA3)) {
                                                                            dVar3.f28688p0.put(string, Float.valueOf(fA3));
                                                                        }
                                                                        if (!Float.isNaN(fA)) {
                                                                            dVar3.f28689q0.put(string, Float.valueOf(fA));
                                                                        }
                                                                        if (!Float.isNaN(f10)) {
                                                                            if (dVar3.f28690r0 == null) {
                                                                                dVar3.f28690r0 = new HashMap<>();
                                                                            }
                                                                            dVar3.f28690r0.put(string, Float.valueOf(f10));
                                                                        }
                                                                        if (!Float.isNaN(fA2)) {
                                                                            if (dVar3.f28691s0 == null) {
                                                                                dVar3.f28691s0 = new HashMap<>();
                                                                            }
                                                                            dVar3.f28691s0.put(string, Float.valueOf(fA2));
                                                                        }
                                                                    } else {
                                                                        i11 = i19;
                                                                        aVar = aVar9;
                                                                    }
                                                                } else {
                                                                    i11 = i19;
                                                                    aVar = aVar9;
                                                                    dVar3.q(cVarA4.f());
                                                                }
                                                                i19 = i11 + 1;
                                                                aVar9 = aVar;
                                                            }
                                                            it10 = it3;
                                                            str13 = str5;
                                                            break;
                                                        }
                                                    }
                                                    PrintStream printStream = System.err;
                                                    StringBuilder sbE = A.e.e(str29, " contains should be an array \"");
                                                    sbE.append(cVarB7.f());
                                                    sbE.append("\"");
                                                    printStream.println(sbE.toString());
                                                    break;
                                                case 7:
                                                    Y1.c cVarB8 = fVar9.B(next3);
                                                    if (cVarB8 instanceof Y1.a) {
                                                        Y1.a aVar11 = (Y1.a) cVarB8;
                                                        it3 = it10;
                                                        str5 = str13;
                                                        if (aVar11.f26592e.size() > 1) {
                                                            strF2 = aVar11.J(0);
                                                            dVar3.f28686n0 = aVar11.D(1);
                                                        }
                                                        strF2.getClass();
                                                        if (!strF2.equals("packed")) {
                                                            dVar3.f28692t0 = Z1.f.a.PACKED;
                                                        } else if (strF2.equals("spread_inside")) {
                                                            dVar3.f28692t0 = Z1.f.a.SPREAD_INSIDE;
                                                        } else {
                                                            dVar3.f28692t0 = Z1.f.a.SPREAD;
                                                        }
                                                        it10 = it3;
                                                        str13 = str5;
                                                    } else {
                                                        it3 = it10;
                                                        str5 = str13;
                                                    }
                                                    strF2 = cVarB8.f();
                                                    strF2.getClass();
                                                    if (!strF2.equals("packed")) {
                                                        dVar3.f28692t0 = Z1.f.a.PACKED;
                                                    } else if (strF2.equals("spread_inside")) {
                                                        dVar3.f28692t0 = Z1.f.a.SPREAD;
                                                    } else {
                                                        dVar3.f28692t0 = Z1.f.a.SPREAD_INSIDE;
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
                                    boolean z10 = g10.f27596b;
                                    Z1.f.c cVar2 = Z1.f.c.END;
                                    Z1.a aVarB2 = g10.b(str29);
                                    Object obj2 = aVarB2.f27539c;
                                    if (obj2 == null || !(obj2 instanceof a2.c)) {
                                        a2.c cVar3 = new a2.c(g10);
                                        cVar3.f28682n0 = cVar2;
                                        aVarB2.f27539c = cVar3;
                                        aVarB2.a(cVar3.b());
                                    }
                                    a2.c cVar4 = (a2.c) aVarB2.f27539c;
                                    for (String str32 : fVar9.O()) {
                                        str32.getClass();
                                        switch (str32) {
                                            case "margin":
                                                Y1.c cVarI2 = fVar9.I(str32);
                                                float fG = cVarI2 instanceof Y1.e ? cVarI2.g() : Float.NaN;
                                                if (!Float.isNaN(fG)) {
                                                    cVar4.l(Float.valueOf(g10.f27595a.a(fG)));
                                                    break;
                                                } else {
                                                    break;
                                                }
                                                break;
                                            case "direction":
                                                String strK3 = fVar9.K(str32);
                                                strK3.getClass();
                                                switch (strK3.hashCode()) {
                                                    case -1383228885:
                                                        b13 = strK3.equals(str13) ? (byte) 0 : (byte) -1;
                                                        break;
                                                    case 100571:
                                                        b13 = strK3.equals(str11) ? (byte) 1 : (byte) -1;
                                                        break;
                                                    case 115029:
                                                        b13 = strK3.equals("top") ? (byte) 2 : (byte) -1;
                                                        break;
                                                    case 3317767:
                                                        b13 = strK3.equals(TtmlNode.LEFT) ? (byte) 3 : (byte) -1;
                                                        break;
                                                    case 108511772:
                                                        b13 = strK3.equals(TtmlNode.RIGHT) ? (byte) 4 : (byte) -1;
                                                        break;
                                                    case 109757538:
                                                        b13 = strK3.equals(str6) ? (byte) 5 : (byte) -1;
                                                        break;
                                                    default:
                                                        b13 = -1;
                                                        break;
                                                }
                                                switch (b13) {
                                                    case 0:
                                                        cVar4.f28682n0 = Z1.f.c.BOTTOM;
                                                        break;
                                                    case 1:
                                                        if (z10) {
                                                            cVar4.f28682n0 = Z1.f.c.RIGHT;
                                                        } else {
                                                            cVar4.f28682n0 = Z1.f.c.LEFT;
                                                        }
                                                        break;
                                                    case 2:
                                                        cVar4.f28682n0 = Z1.f.c.TOP;
                                                        break;
                                                    case 3:
                                                        cVar4.f28682n0 = Z1.f.c.LEFT;
                                                        break;
                                                    case 4:
                                                        cVar4.f28682n0 = Z1.f.c.RIGHT;
                                                        break;
                                                    case 5:
                                                        if (z10) {
                                                            cVar4.f28682n0 = Z1.f.c.LEFT;
                                                        } else {
                                                            cVar4.f28682n0 = Z1.f.c.RIGHT;
                                                        }
                                                        break;
                                                }
                                                break;
                                            case "contains":
                                                Y1.c cVarI3 = fVar9.I(str32);
                                                Y1.a aVar12 = cVarI3 instanceof Y1.a ? (Y1.a) cVarI3 : null;
                                                if (aVar12 == null) {
                                                    break;
                                                } else {
                                                    for (int i20 = 0; i20 < aVar12.f26592e.size(); i20++) {
                                                        cVar4.q(g10.b(aVar12.A(i20).f()));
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
                                    boolean z11 = strK.charAt(0) == 'v';
                                    Z1.a aVarB3 = g10.b(str29);
                                    boolean z12 = z11;
                                    Object obj3 = aVarB3.f27539c;
                                    if (obj3 == null || !(obj3 instanceof a2.f)) {
                                        a2.f fVar10 = z12 ? new a2.f(g10, Z1.f.d.VERTICAL_FLOW) : new a2.f(g10, Z1.f.d.HORIZONTAL_FLOW);
                                        aVarB3.f27539c = fVar10;
                                        aVarB3.a(fVar10.b());
                                    } else {
                                        str24 = str24;
                                    }
                                    a2.f fVar11 = (a2.f) aVarB3.f27539c;
                                    Iterator<String> it11 = fVar9.O().iterator();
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
                                                    String strF10 = fVar9.B(next4).f();
                                                    strF10.getClass();
                                                    str17 = str31;
                                                    if (strF10.equals(str17)) {
                                                        str18 = str;
                                                        fVar11.f28717z0 = 1;
                                                    } else {
                                                        str18 = str;
                                                        if (strF10.equals(str18)) {
                                                            fVar11.f28717z0 = 0;
                                                        } else {
                                                            fVar11.f28717z0 = 2;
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
                                                    Y1.c cVarB9 = fVar9.B(next4);
                                                    if (cVarB9 instanceof Y1.a) {
                                                        Y1.a aVar13 = (Y1.a) cVarB9;
                                                        if (aVar13.f26592e.size() > 1) {
                                                            String strJ5 = aVar13.J(0);
                                                            strF3 = aVar13.J(1);
                                                            strJ = aVar13.f26592e.size() > 2 ? aVar13.J(2) : "";
                                                            str19 = strJ5;
                                                        } else {
                                                            strF3 = cVarB9.f();
                                                            str19 = "";
                                                            strJ = str19;
                                                        }
                                                    } else {
                                                        strF3 = cVarB9.f();
                                                        str19 = "";
                                                        strJ = str19;
                                                    }
                                                    if (!strF3.equals("")) {
                                                        fVar11.f28713v0 = Z1.f.a.a(strF3);
                                                    }
                                                    if (!str19.equals("")) {
                                                        fVar11.f28714w0 = Z1.f.a.a(str19);
                                                    }
                                                    if (!strJ.equals("")) {
                                                        fVar11.f28715x0 = Z1.f.a.a(strJ);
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
                                                    Y1.c cVarB10 = fVar9.B(next4);
                                                    Float fValueOf3 = Float.valueOf(0.5f);
                                                    Float fValueOf4 = Float.valueOf(0.5f);
                                                    try {
                                                        if (cVarB10 instanceof Y1.a) {
                                                            Y1.a aVar14 = (Y1.a) cVarB10;
                                                            if (aVar14.f26592e.size() > 1) {
                                                                Float fValueOf5 = Float.valueOf(aVar14.D(0));
                                                                Float fValueOf6 = Float.valueOf(aVar14.D(1));
                                                                f11 = fValueOf5;
                                                                if (aVar14.f26592e.size() > 2) {
                                                                    fValueOf4 = Float.valueOf(aVar14.D(2));
                                                                }
                                                                fValueOf = fValueOf6;
                                                            }
                                                            fVar11.f27549h = fValueOf.floatValue();
                                                            if (f11.floatValue() != 0.5f) {
                                                                fVar11.f28703K0 = f11.floatValue();
                                                            }
                                                            if (fValueOf4.floatValue() != 0.5f) {
                                                                fVar11.f28704L0 = fValueOf4.floatValue();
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
                                                        fVar11.f27549h = fValueOf.floatValue();
                                                        if (f11.floatValue() != 0.5f) {
                                                            fVar11.f28703K0 = f11.floatValue();
                                                        }
                                                        if (fValueOf4.floatValue() != 0.5f) {
                                                            fVar11.f28704L0 = fValueOf4.floatValue();
                                                        }
                                                    } catch (NumberFormatException unused3) {
                                                    }
                                                    fValueOf = Float.valueOf(cVarB10.g());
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
                                                    String strF11 = fVar9.B(next4).f();
                                                    strF11.getClass();
                                                    switch (strF11.hashCode()) {
                                                        case -1720785339:
                                                            str16 = str5;
                                                            if (strF11.equals("baseline")) {
                                                                b15 = 0;
                                                            } else {
                                                                b15 = -1;
                                                            }
                                                            break;
                                                        case -1383228885:
                                                            str16 = str5;
                                                            if (strF11.equals(str16)) {
                                                                b15 = 1;
                                                            } else {
                                                                b15 = -1;
                                                            }
                                                            break;
                                                        case 115029:
                                                            if (strF11.equals("top")) {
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
                                                            fVar11.f28716y0 = 3;
                                                            break;
                                                        case 1:
                                                            fVar11.f28716y0 = 1;
                                                            break;
                                                        case 2:
                                                            fVar11.f28716y0 = 0;
                                                            break;
                                                        default:
                                                            fVar11.f28716y0 = 2;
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
                                                    Y1.c cVarB11 = fVar9.B(next4);
                                                    if (cVarB11 instanceof Y1.a) {
                                                        Y1.a aVar15 = (Y1.a) cVarB11;
                                                        if (aVar15.f26592e.size() > 1) {
                                                            strJ2 = aVar15.J(0);
                                                            strF4 = aVar15.J(1);
                                                            strJ3 = aVar15.f26592e.size() > 2 ? aVar15.J(2) : "";
                                                        } else {
                                                            strF4 = cVarB11.f();
                                                            strJ2 = "";
                                                            strJ3 = strJ2;
                                                        }
                                                    } else {
                                                        strF4 = cVarB11.f();
                                                        strJ2 = "";
                                                        strJ3 = strJ2;
                                                    }
                                                    if (!strF4.equals("")) {
                                                        fVar11.f28710s0 = Z1.f.a.a(strF4);
                                                    }
                                                    if (!strJ2.equals("")) {
                                                        fVar11.f28711t0 = Z1.f.a.a(strJ2);
                                                    }
                                                    if (!strJ3.equals("")) {
                                                        fVar11.f28712u0 = Z1.f.a.a(strJ3);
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
                                                    Y1.c cVarB12 = fVar9.B(next4);
                                                    if (cVarB12 instanceof Y1.a) {
                                                        Y1.a aVar16 = (Y1.a) cVarB12;
                                                        if (aVar16.f26592e.size() > 1) {
                                                            float F15 = aVar16.F(0);
                                                            F13 = aVar16.F(1);
                                                            if (aVar16.f26592e.size() > 2) {
                                                                float F16 = aVar16.F(2);
                                                                try {
                                                                    F14 = ((Y1.a) cVarB12).F(3);
                                                                    f12 = F16;
                                                                    fN2 = F15;
                                                                } catch (ArrayIndexOutOfBoundsException unused4) {
                                                                    f12 = F16;
                                                                    fN2 = F15;
                                                                    F14 = 0.0f;
                                                                }
                                                            } else {
                                                                F14 = F13;
                                                                fN2 = F15;
                                                                f12 = fN2;
                                                            }
                                                        } else {
                                                            fN2 = cVarB12.n();
                                                            f12 = fN2;
                                                            F13 = f12;
                                                            F14 = F13;
                                                        }
                                                    } else {
                                                        fN2 = cVarB12.n();
                                                        f12 = fN2;
                                                        F13 = f12;
                                                        F14 = F13;
                                                    }
                                                    str14 = str23;
                                                    fVar11.f28695C0 = Math.round(g10.f27595a.a(fN2));
                                                    fVar11.f28697E0 = Math.round(g10.f27595a.a(F13));
                                                    fVar11.f28696D0 = Math.round(g10.f27595a.a(f12));
                                                    fVar11.f28698F0 = Math.round(g10.f27595a.a(F14));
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
                                                    Y1.c cVarB13 = fVar9.B(next4);
                                                    Float fValueOf7 = Float.valueOf(0.5f);
                                                    Float fValueOf8 = Float.valueOf(0.5f);
                                                    try {
                                                        if (cVarB13 instanceof Y1.a) {
                                                            Y1.a aVar17 = (Y1.a) cVarB13;
                                                            if (aVar17.f26592e.size() > 1) {
                                                                Float fValueOf9 = Float.valueOf(aVar17.D(0));
                                                                Float fValueOf10 = Float.valueOf(aVar17.D(1));
                                                                f13 = fValueOf9;
                                                                if (aVar17.f26592e.size() > 2) {
                                                                    fValueOf8 = Float.valueOf(aVar17.D(2));
                                                                }
                                                                fValueOf2 = fValueOf10;
                                                            }
                                                            fVar11.f27551i = fValueOf2.floatValue();
                                                            if (f13.floatValue() != 0.5f) {
                                                                fVar11.f28701I0 = f13.floatValue();
                                                            }
                                                            if (fValueOf8.floatValue() != 0.5f) {
                                                                fVar11.f28702J0 = fValueOf8.floatValue();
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
                                                        fVar11.f27551i = fValueOf2.floatValue();
                                                        if (f13.floatValue() != 0.5f) {
                                                            fVar11.f28701I0 = f13.floatValue();
                                                        }
                                                        if (fValueOf8.floatValue() != 0.5f) {
                                                            fVar11.f28702J0 = fValueOf8.floatValue();
                                                        }
                                                    } catch (NumberFormatException unused5) {
                                                    }
                                                    fValueOf2 = Float.valueOf(cVarB13.g());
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
                                                    Y1.c cVarB14 = fVar9.B(next4);
                                                    if (cVarB14 instanceof Y1.a) {
                                                        Y1.a aVar18 = (Y1.a) cVarB14;
                                                        str3 = str22;
                                                        if (aVar18.f26592e.size() >= 1) {
                                                            int i21 = 0;
                                                            while (i21 < aVar18.f26592e.size()) {
                                                                Y1.c cVarA5 = aVar18.A(i21);
                                                                int i22 = i21;
                                                                if (cVarA5 instanceof Y1.a) {
                                                                    Y1.a aVar19 = (Y1.a) cVarA5;
                                                                    if (aVar19.f26592e.size() > 0) {
                                                                        String strF12 = aVar19.A(0).f();
                                                                        aVar2 = aVar18;
                                                                        int size2 = aVar19.f26592e.size();
                                                                        str20 = str25;
                                                                        if (size2 != 2) {
                                                                            if (size2 == 3) {
                                                                                fD3 = aVar19.D(1);
                                                                                fA4 = g10.f27595a.a(aVar19.D(2));
                                                                            } else if (size2 != 4) {
                                                                                fA4 = Float.NaN;
                                                                                fD3 = Float.NaN;
                                                                                fA5 = Float.NaN;
                                                                            } else {
                                                                                float fD5 = aVar19.D(1);
                                                                                fA4 = g10.f27595a.a(aVar19.D(2));
                                                                                fD3 = fD5;
                                                                                fA5 = g10.f27595a.a(aVar19.D(3));
                                                                            }
                                                                            fVar11.q(strF12);
                                                                            if (!Float.isNaN(fD3)) {
                                                                                if (fVar11.f28706o0 == null) {
                                                                                    fVar11.f28706o0 = new HashMap<>();
                                                                                }
                                                                                fVar11.f28706o0.put(strF12, Float.valueOf(fD3));
                                                                            }
                                                                            if (!Float.isNaN(fA4)) {
                                                                                if (fVar11.f28707p0 == null) {
                                                                                    fVar11.f28707p0 = new HashMap<>();
                                                                                }
                                                                                fVar11.f28707p0.put(strF12, Float.valueOf(fA4));
                                                                            }
                                                                            if (!Float.isNaN(fA5)) {
                                                                                if (fVar11.f28708q0 == null) {
                                                                                    fVar11.f28708q0 = new HashMap<>();
                                                                                }
                                                                                fVar11.f28708q0.put(strF12, Float.valueOf(fA5));
                                                                            }
                                                                        } else {
                                                                            fD3 = aVar19.D(1);
                                                                            fA4 = Float.NaN;
                                                                        }
                                                                        fA5 = fA4;
                                                                        fVar11.q(strF12);
                                                                        if (!Float.isNaN(fD3)) {
                                                                            if (fVar11.f28706o0 == null) {
                                                                                fVar11.f28706o0 = new HashMap<>();
                                                                            }
                                                                            fVar11.f28706o0.put(strF12, Float.valueOf(fD3));
                                                                        }
                                                                        if (!Float.isNaN(fA4)) {
                                                                            if (fVar11.f28707p0 == null) {
                                                                                fVar11.f28707p0 = new HashMap<>();
                                                                            }
                                                                            fVar11.f28707p0.put(strF12, Float.valueOf(fA4));
                                                                        }
                                                                        if (!Float.isNaN(fA5)) {
                                                                            if (fVar11.f28708q0 == null) {
                                                                                fVar11.f28708q0 = new HashMap<>();
                                                                            }
                                                                            fVar11.f28708q0.put(strF12, Float.valueOf(fA5));
                                                                        }
                                                                    } else {
                                                                        aVar2 = aVar18;
                                                                        str20 = str25;
                                                                    }
                                                                } else {
                                                                    aVar2 = aVar18;
                                                                    str20 = str25;
                                                                    fVar11.q(cVarA5.f());
                                                                }
                                                                i21 = i22 + 1;
                                                                aVar18 = aVar2;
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
                                                    StringBuilder sbE2 = A.e.e(str29, " contains should be an array \"");
                                                    sbE2.append(cVarB14.f());
                                                    sbE2.append("\"");
                                                    printStream2.println(sbE2.toString());
                                                    break;
                                                case 8:
                                                    fVar11.f28699G0 = fVar9.B(next4).n();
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
                                                    fVar11.f28694B0 = fVar9.B(next4).n();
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
                                                    if (fVar9.B(next4).f().equals(str22)) {
                                                        fVar11.f28700H0 = 0;
                                                    } else {
                                                        fVar11.f28700H0 = 1;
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
                                                    fVar11.f28693A0 = fVar9.B(next4).n();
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
                                                    String strF13 = fVar9.B(next4).f();
                                                    fVar11.f28709r0 = Z1.f.e.valueMap.containsKey(strF13) ? Z1.f.e.valueMap.get(strF13).intValue() : -1;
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
                                                    Z1.b.a(g10, fVar9, g10.b(str29), dVar, next4);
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
                                    Z1.b.f(0, g10, str29, fVar9);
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
                            Z1.b.g(g10, dVar, str29, fVar9);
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
                        if (cVarB instanceof Y1.e) {
                            dVar.f27577a.put(str29, Integer.valueOf(cVarB.n()));
                        }
                    }
                    str7 = str11;
                    fVar4 = fVar5;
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

    public final Y1.f b(D d10) throws Y1.g {
        String string = d10.a().toString();
        Y1.f fVar = this.f21797a;
        Y1.c cVarI = fVar.I(string);
        if ((cVarI instanceof Y1.f ? (Y1.f) cVarI : null) == null) {
            fVar.P(string, new Y1.f(new char[0]));
        }
        Y1.c cVarB = fVar.B(string);
        if (cVarB instanceof Y1.f) {
            return (Y1.f) cVarB;
        }
        StringBuilder sbH = C1151a.h("no object found for key <", string, ">, found [");
        sbH.append(cVarB.q());
        sbH.append("] : ");
        sbH.append(cVarB);
        throw new Y1.g(sbH.toString(), fVar);
    }

    public final a c(float f10) throws Y1.g {
        Integer numValueOf = Integer.valueOf(h());
        E e10 = new E(numValueOf);
        Y1.f fVarB = b(e10);
        fVarB.R("type", "hGuideline");
        fVarB.Q(TtmlNode.END, f10);
        j(9);
        j(Float.hashCode(f10));
        return new a(numValueOf, 0, e10);
    }

    public final b d(float f10) throws Y1.g {
        Integer numValueOf = Integer.valueOf(h());
        E e10 = new E(numValueOf);
        Y1.f fVarB = b(e10);
        fVarB.R("type", "vGuideline");
        fVarB.Q(TtmlNode.END, f10);
        j(5);
        j(Float.hashCode(f10));
        return new b(numValueOf, 0, e10);
    }

    public final b e(float f10) throws Y1.g {
        Integer numValueOf = Integer.valueOf(h());
        E e10 = new E(numValueOf);
        Y1.a aVar = new Y1.a(new char[0]);
        aVar.s(Y1.h.s(TtmlNode.START));
        aVar.s(new Y1.e(f10));
        Y1.f fVarB = b(e10);
        fVarB.R("type", "vGuideline");
        fVarB.P("percent", aVar);
        j(3);
        j(Float.hashCode(f10));
        return new b(numValueOf, 0, e10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        return kotlin.jvm.internal.l.c(this.f21797a, ((j) obj).f21797a);
    }

    public final b f(float f10) throws Y1.g {
        Integer numValueOf = Integer.valueOf(h());
        E e10 = new E(numValueOf);
        Y1.f fVarB = b(e10);
        fVarB.R("type", "vGuideline");
        fVarB.Q(TtmlNode.START, f10);
        j(1);
        j(Float.hashCode(f10));
        return new b(numValueOf, 0, e10);
    }

    public final a g(float f10) throws Y1.g {
        Integer numValueOf = Integer.valueOf(h());
        E e10 = new E(numValueOf);
        Y1.f fVarB = b(e10);
        fVarB.R("type", "hGuideline");
        fVarB.Q(TtmlNode.START, f10);
        j(7);
        j(Float.hashCode(f10));
        return new a(numValueOf, 0, e10);
    }

    public final int h() {
        int i10 = this.f21800d;
        this.f21800d = i10 + 1;
        return i10;
    }

    public final int hashCode() {
        return this.f21797a.hashCode();
    }

    public final A i(D[] dArr, C2421d c2421d) throws Y1.g {
        A a10 = new A(Integer.valueOf(h()));
        Y1.a aVar = new Y1.a(new char[0]);
        for (D d10 : dArr) {
            Object obj = d10.f21759b.get(kotlin.jvm.internal.G.f62970a.b(C2420c.class).i());
            if (!(obj instanceof C2420c)) {
                obj = null;
            }
            if (((C2420c) obj) != null) {
                new ArrayList().add(Y1.h.s(d10.a().toString()));
                throw null;
            }
            aVar.s(Y1.h.s(d10.a().toString()));
        }
        Y1.a aVar2 = new Y1.a(new char[0]);
        aVar2.s(Y1.h.s(c2421d.f21779a));
        Float f10 = c2421d.f21780b;
        aVar2.s(new Y1.e(f10 != null ? f10.floatValue() : 0.5f));
        Y1.f fVarB = b(a10);
        fVarB.R("type", "hChain");
        fVarB.P("contains", aVar);
        fVarB.P(TtmlNode.TAG_STYLE, aVar2);
        j(16);
        for (D d11 : dArr) {
            j(d11.hashCode());
        }
        j(c2421d.hashCode());
        return a10;
    }

    public final void j(int i10) {
        this.f21798b = ((this.f21798b * 1009) + i10) % 1000000007;
    }

    public j() {
        this(null);
    }
}
