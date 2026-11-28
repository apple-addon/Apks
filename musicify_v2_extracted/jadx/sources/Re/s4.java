package Re;

import F.AbstractC1097e;
import F.C1093a;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.google.android.gms.internal.measurement.C4624j1;
import com.google.android.gms.internal.measurement.C4645m1;
import com.google.android.gms.internal.measurement.InterfaceC4737z3;
import com.google.android.gms.internal.measurement.Z4;
import java.io.IOException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s4 extends Y3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f18108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public HashSet f18109e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C1093a f18110f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Long f18111g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Long f18112h;

    @Override // Re.Y3
    public final boolean o() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final u4 p(Integer num) {
        if (this.f18110f.containsKey(num)) {
            return (u4) this.f18110f.get(num);
        }
        u4 u4Var = new u4(this, this.f18108d);
        this.f18110f.put(num, u4Var);
        return u4Var;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0259 A[Catch: all -> 0x025f, SQLiteException -> 0x0263, TRY_LEAVE, TryCatch #9 {SQLiteException -> 0x0263, blocks: (B:98:0x0253, B:100:0x0259, B:107:0x0266, B:109:0x0276, B:110:0x0282), top: B:381:0x0253 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x0265 A[LOOP:10: B:106:0x0265->B:433:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:109:0x0276 A[Catch: all -> 0x025f, SQLiteException -> 0x0263, TryCatch #9 {SQLiteException -> 0x0263, blocks: (B:98:0x0253, B:100:0x0259, B:107:0x0266, B:109:0x0276, B:110:0x0282), top: B:381:0x0253 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:127:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:155:0x040d  */
    /* JADX WARN: Code duplicated, block: B:159:0x041c  */
    /* JADX WARN: Code duplicated, block: B:167:0x0451  */
    /* JADX WARN: Code duplicated, block: B:169:0x045d  */
    /* JADX WARN: Code duplicated, block: B:171:0x046d  */
    /* JADX WARN: Code duplicated, block: B:172:0x0476  */
    /* JADX WARN: Code duplicated, block: B:174:0x047b  */
    /* JADX WARN: Code duplicated, block: B:184:0x049e  */
    /* JADX WARN: Code duplicated, block: B:189:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:193:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:196:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:198:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:200:0x0512  */
    /* JADX WARN: Code duplicated, block: B:201:0x0516  */
    /* JADX WARN: Code duplicated, block: B:230:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:233:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:237:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:238:0x0630  */
    /* JADX WARN: Code duplicated, block: B:241:0x0672  */
    /* JADX WARN: Code duplicated, block: B:243:0x067e  */
    /* JADX WARN: Code duplicated, block: B:247:0x0699  */
    /* JADX WARN: Code duplicated, block: B:253:0x06c6  */
    /* JADX WARN: Code duplicated, block: B:255:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:257:0x06ee  */
    /* JADX WARN: Code duplicated, block: B:260:0x0709 A[LOOP:13: B:251:0x06c0->B:260:0x0709, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:264:0x0725  */
    /* JADX WARN: Code duplicated, block: B:268:0x073b  */
    /* JADX WARN: Code duplicated, block: B:270:0x0741  */
    /* JADX WARN: Code duplicated, block: B:272:0x0747  */
    /* JADX WARN: Code duplicated, block: B:275:0x0756  */
    /* JADX WARN: Code duplicated, block: B:277:0x0768  */
    /* JADX WARN: Code duplicated, block: B:281:0x0783  */
    /* JADX WARN: Code duplicated, block: B:284:0x079f  */
    /* JADX WARN: Code duplicated, block: B:287:0x07b0  */
    /* JADX WARN: Code duplicated, block: B:289:0x07c1  */
    /* JADX WARN: Code duplicated, block: B:291:0x07cb  */
    /* JADX WARN: Code duplicated, block: B:293:0x07d6  */
    /* JADX WARN: Code duplicated, block: B:296:0x07ff  */
    /* JADX WARN: Code duplicated, block: B:297:0x0812  */
    /* JADX WARN: Code duplicated, block: B:300:0x083e  */
    /* JADX WARN: Code duplicated, block: B:301:0x0845  */
    /* JADX WARN: Code duplicated, block: B:303:0x085f  */
    /* JADX WARN: Code duplicated, block: B:319:0x08c6  */
    /* JADX WARN: Code duplicated, block: B:320:0x08cf  */
    /* JADX WARN: Code duplicated, block: B:324:0x08e9  */
    /* JADX WARN: Code duplicated, block: B:329:0x0914  */
    /* JADX WARN: Code duplicated, block: B:331:0x0947  */
    /* JADX WARN: Code duplicated, block: B:334:0x0979  */
    /* JADX WARN: Code duplicated, block: B:335:0x097b  */
    /* JADX WARN: Code duplicated, block: B:338:0x0992  */
    /* JADX WARN: Code duplicated, block: B:342:0x09cc  */
    /* JADX WARN: Code duplicated, block: B:345:0x09da  */
    /* JADX WARN: Code duplicated, block: B:346:0x09dd  */
    /* JADX WARN: Code duplicated, block: B:349:0x09f7  */
    /* JADX WARN: Code duplicated, block: B:351:0x0a17  */
    /* JADX WARN: Code duplicated, block: B:435:0x05df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:437:0x05cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:440:0x06b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:441:0x06ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:445:0x0717 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:446:0x071d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:448:0x0795 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:453:0x08ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:454:0x08dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:459:0x0a94 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:461:0x090e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:464:0x0a30 A[EDGE_INSN: B:464:0x0a30->B:353:0x0a30 BREAK  A[LOOP:18: B:347:0x09ee->B:352:0x0a26], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:466:0x0a26 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:468:0x09a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:470:0x098c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:472:0x01ed A[EDGE_INSN: B:472:0x01ed->B:76:0x01ed BREAK  A[LOOP:20: B:65:0x01a9->B:77:0x01f2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x015d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0190 A[Catch: all -> 0x019a, SQLiteException -> 0x019e, TRY_LEAVE, TryCatch #7 {SQLiteException -> 0x019e, blocks: (B:55:0x018a, B:57:0x0190, B:64:0x01a4, B:65:0x01a9, B:66:0x01b3, B:67:0x01c3, B:69:0x01d0), top: B:378:0x018a }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01a4 A[Catch: all -> 0x019a, SQLiteException -> 0x019e, TRY_ENTER, TryCatch #7 {SQLiteException -> 0x019e, blocks: (B:55:0x018a, B:57:0x0190, B:64:0x01a4, B:65:0x01a9, B:66:0x01b3, B:67:0x01c3, B:69:0x01d0), top: B:378:0x018a }] */
    /* JADX WARN: Code duplicated, block: B:77:0x01f2 A[LOOP:20: B:65:0x01a9->B:77:0x01f2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:92:0x0222  */
    /* JADX WARN: Code duplicated, block: B:94:0x022d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v67 */
    /* JADX WARN: Type inference failed for: r3v68, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v69 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final ArrayList q(String str, List list, List list2, Long l, Long l10, boolean z10) throws Throwable {
        int i10;
        int i11;
        boolean z11;
        C1956o c1956oI;
        Cursor cursor;
        Cursor cursorQuery;
        Map map;
        String str2;
        ArrayList arrayList;
        com.google.android.gms.internal.measurement.H1.a aVarX;
        com.google.android.gms.internal.measurement.Q1 q2;
        com.google.android.gms.internal.measurement.Q1.a aVarF;
        C1093a c1093a;
        ArrayList arrayList2;
        int iIntValue;
        Long l11;
        C1093a c1093a2;
        ArrayList arrayList3;
        Iterator it;
        AbstractC1097e abstractC1097e;
        List list3;
        com.google.android.gms.internal.measurement.R1.a aVarY;
        List list4;
        C1956o c1956oI2;
        String str3;
        ContentValues contentValues;
        C1093a c1093a3;
        Iterator it2;
        String strH;
        Map<Integer, List<C4645m1>> mapM0;
        Iterator<Integer> it3;
        Integer next;
        Iterator<C4645m1> it4;
        boolean zH;
        C4645m1 next2;
        boolean z12;
        Integer numValueOf;
        C1896c c1896c;
        Integer numValueOf2;
        StringBuilder sbC;
        int i12;
        String strA;
        C1891b c1891b;
        C1093a c1093a4;
        Iterator it5;
        com.google.android.gms.internal.measurement.J1 j10;
        com.google.android.gms.internal.measurement.J1 j1A;
        C1956o c1956oI3;
        String str4;
        String strI;
        C cG0;
        C c10;
        String strI2;
        Map<Integer, List<C4624j1>> mapK0;
        Iterator<Integer> it6;
        Integer next3;
        int iIntValue2;
        Iterator<C4624j1> it7;
        boolean zH2;
        C c11;
        C1093a c1093a5;
        Iterator<Integer> it8;
        w4 w4Var;
        int iX;
        u4 u4Var;
        boolean z13;
        boolean z14;
        Map map2;
        com.google.android.gms.internal.measurement.Q1 q10;
        BitSet bitSet;
        BitSet bitSet2;
        C1093a c1093a6;
        com.google.android.gms.internal.measurement.Q1 q11;
        boolean z15;
        List<C4624j1> list5;
        int i13;
        boolean z16;
        Iterator it9;
        com.google.android.gms.internal.measurement.R1 r10;
        Long lValueOf;
        C1956o c1956oI4;
        String str5;
        C1093a c1093a7;
        ?? r11;
        Cursor cursorRawQuery;
        Map map3;
        C1093a c1093a8;
        Iterator it10;
        Integer num;
        com.google.android.gms.internal.measurement.Q1 q12;
        List list6;
        Map map4;
        boolean z17;
        int i14;
        List arrayList4;
        C1093a c1093a9;
        int i15;
        Cursor cursor2;
        Cursor cursorQuery2;
        C5538m.e(str);
        C5538m.h(list);
        C5538m.h(list2);
        this.f18108d = str;
        this.f18109e = new HashSet();
        this.f18110f = new C1093a();
        this.f18111g = l;
        this.f18112h = l10;
        Iterator it11 = list.iterator();
        while (true) {
            i10 = 1;
            i11 = 0;
            if (!it11.hasNext()) {
                z11 = false;
                break;
            }
            if ("_s".equals(((com.google.android.gms.internal.measurement.J1) it11.next()).I())) {
                z11 = true;
                break;
            }
        }
        Z4.a();
        R0 r12 = this.f18141a;
        boolean zR = r12.f17595g.r(this.f18108d, I.f17303D0);
        Z4.a();
        boolean zR2 = r12.f17595g.r(this.f18108d, I.f17301C0);
        if (z11) {
            C1956o c1956oI5 = i();
            String str6 = this.f18108d;
            c1956oI5.m();
            c1956oI5.g();
            C5538m.e(str6);
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("current_session_count", (Integer) 0);
            try {
                c1956oI5.p().update(RadioStation.Relationship.EVENTS, contentValues2, "app_id = ?", new String[]{str6});
            } catch (SQLiteException e10) {
                c1956oI5.j().f17991f.c("Error resetting session-scoped event counts. appId", C1947m0.m(str6), e10);
            }
        }
        Map map5 = Collections.EMPTY_MAP;
        if (zR2 && zR) {
            C1956o c1956oI6 = i();
            String str7 = this.f18108d;
            C5538m.e(str7);
            C1093a c1093a10 = new C1093a();
            try {
                cursorQuery2 = c1956oI6.p().query("event_filters", new String[]{"audience_id", "data"}, "app_id=?", new String[]{str7}, null, null, null);
                try {
                    try {
                        if (cursorQuery2.moveToFirst()) {
                            while (true) {
                                try {
                                    C4624j1 c4624j1 = (C4624j1) ((C4624j1.a) j4.y(C4624j1.y(), cursorQuery2.getBlob(i10))).i();
                                    if (c4624j1.G()) {
                                        int i16 = cursorQuery2.getInt(i11);
                                        List arrayList5 = (List) c1093a10.get(Integer.valueOf(i16));
                                        if (arrayList5 == null) {
                                            arrayList5 = new ArrayList();
                                            c1093a10.put(Integer.valueOf(i16), arrayList5);
                                        }
                                        arrayList5.add(c4624j1);
                                    }
                                } catch (IOException e11) {
                                    c1956oI6.j().f17991f.c("Failed to merge filter. appId", C1947m0.m(str7), e11);
                                }
                                if (!cursorQuery2.moveToNext()) {
                                    break;
                                }
                                i10 = 1;
                                i11 = 0;
                            }
                            cursorQuery2.close();
                            map5 = c1093a10;
                        } else {
                            cursorQuery2.close();
                        }
                    } catch (SQLiteException e12) {
                        e = e12;
                        c1956oI6.j().f17991f.c("Database error querying filters. appId", C1947m0.m(str7), e);
                        map5 = Collections.EMPTY_MAP;
                        if (cursorQuery2 != null) {
                            cursorQuery2.close();
                        }
                        Map map6 = map5;
                        c1956oI = i();
                        String str8 = this.f18108d;
                        c1956oI.m();
                        c1956oI.g();
                        C5538m.e(str8);
                        cursorQuery = c1956oI.p().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str8}, null, null, null);
                        try {
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    c1093a9 = new C1093a();
                                    while (true) {
                                        i15 = cursorQuery.getInt(0);
                                        try {
                                            c1093a9.put(Integer.valueOf(i15), (com.google.android.gms.internal.measurement.Q1) ((com.google.android.gms.internal.measurement.Q1.a) j4.y(com.google.android.gms.internal.measurement.Q1.F(), cursorQuery.getBlob(1))).i());
                                        } catch (IOException e13) {
                                            c1956oI.j().f17991f.d("Failed to merge filter results. appId, audienceId, error", C1947m0.m(str8), Integer.valueOf(i15), e13);
                                        }
                                        try {
                                            if (!cursorQuery.moveToNext()) {
                                                break;
                                            }
                                            z11 = z11;
                                            c1956oI = c1956oI;
                                        } catch (SQLiteException e14) {
                                            e = e14;
                                            c1956oI.j().f17991f.c("Database error querying filter results. appId", C1947m0.m(str8), e);
                                            Map map7 = Collections.EMPTY_MAP;
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            map = map7;
                                        }
                                    }
                                    cursorQuery.close();
                                    map = c1093a9;
                                } else {
                                    Map map8 = Collections.EMPTY_MAP;
                                    cursorQuery.close();
                                    map = map8;
                                    z11 = z11;
                                }
                            } catch (SQLiteException e15) {
                                e = e15;
                                z11 = z11;
                                c1956oI = c1956oI;
                            }
                            if (!map.isEmpty()) {
                                HashSet<Integer> hashSet = new HashSet(map.keySet());
                                if (z11) {
                                    String str9 = this.f18108d;
                                    c1956oI4 = i();
                                    str5 = this.f18108d;
                                    c1956oI4.m();
                                    c1956oI4.g();
                                    C5538m.e(str5);
                                    c1093a7 = new C1093a();
                                    try {
                                        try {
                                            cursorRawQuery = c1956oI4.p().rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str5, str5});
                                            try {
                                                if (cursorRawQuery.moveToFirst()) {
                                                    do {
                                                        i14 = cursorRawQuery.getInt(0);
                                                        arrayList4 = (List) c1093a7.get(Integer.valueOf(i14));
                                                        if (arrayList4 == null) {
                                                            arrayList4 = new ArrayList();
                                                            c1093a7.put(Integer.valueOf(i14), arrayList4);
                                                        }
                                                        arrayList4.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                                    } while (cursorRawQuery.moveToNext());
                                                    cursorRawQuery.close();
                                                    map3 = c1093a7;
                                                } else {
                                                    Map map9 = Collections.EMPTY_MAP;
                                                    cursorRawQuery.close();
                                                    map3 = map9;
                                                }
                                            } catch (SQLiteException e16) {
                                                e = e16;
                                                c1956oI4.j().f17991f.c("Database error querying scoped filters. appId", C1947m0.m(str5), e);
                                                Map map10 = Collections.EMPTY_MAP;
                                                map3 = map10;
                                                if (cursorRawQuery != null) {
                                                    cursorRawQuery.close();
                                                    map3 = map10;
                                                }
                                            }
                                        } catch (SQLiteException e17) {
                                            e = e17;
                                            cursorRawQuery = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            r11 = 0;
                                            if (r11 != 0) {
                                                r11.close();
                                            }
                                            throw th;
                                        }
                                        C5538m.e(str9);
                                        c1093a8 = new C1093a();
                                        if (!map.isEmpty()) {
                                            it10 = map.keySet().iterator();
                                            while (it10.hasNext()) {
                                                num = (Integer) it10.next();
                                                num.getClass();
                                                q12 = (com.google.android.gms.internal.measurement.Q1) map.get(num);
                                                list6 = (List) map3.get(num);
                                                if (list6 != null) {
                                                }
                                                map4 = map3;
                                                z17 = zR;
                                                c1093a8.put(num, q12);
                                                map3 = map4;
                                                it10 = it10;
                                                zR = z17;
                                            }
                                        }
                                        z14 = zR;
                                        map2 = c1093a8;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        r11 = hashSet;
                                    }
                                } else {
                                    z14 = zR;
                                    map2 = map;
                                }
                                for (Integer num2 : hashSet) {
                                    num2.getClass();
                                    q10 = (com.google.android.gms.internal.measurement.Q1) map2.get(num2);
                                    bitSet = new BitSet();
                                    bitSet2 = new BitSet();
                                    c1093a6 = new C1093a();
                                    if (q10 != null) {
                                        for (com.google.android.gms.internal.measurement.I1 i17 : q10.I()) {
                                            if (i17.A()) {
                                                Integer numValueOf3 = Integer.valueOf(i17.t());
                                                if (i17.z()) {
                                                    lValueOf = Long.valueOf(i17.w());
                                                } else {
                                                    lValueOf = null;
                                                }
                                                c1093a6.put(numValueOf3, lValueOf);
                                            }
                                            q10 = q10;
                                        }
                                    }
                                    q11 = q10;
                                    C1093a c1093a11 = new C1093a();
                                    if (q11 != null) {
                                        it9 = q11.K().iterator();
                                        while (it9.hasNext()) {
                                            r10 = (com.google.android.gms.internal.measurement.R1) it9.next();
                                            if (!r10.B()) {
                                            }
                                            it9 = it9;
                                            map2 = map2;
                                        }
                                    }
                                    Map map11 = map2;
                                    if (q11 != null) {
                                        i13 = 0;
                                        while (i13 < (q11.C() << 6)) {
                                            if (j4.Q((InterfaceC4737z3) q11.L(), i13)) {
                                                z16 = zR2;
                                                j().f17987H.c("Filter already evaluated. audience ID, filter ID", num2, Integer.valueOf(i13));
                                                bitSet2.set(i13);
                                                if (j4.Q((InterfaceC4737z3) q11.J(), i13)) {
                                                    bitSet.set(i13);
                                                }
                                                i13++;
                                                zR2 = z16;
                                            } else {
                                                z16 = zR2;
                                            }
                                            c1093a6.remove(Integer.valueOf(i13));
                                            i13++;
                                            zR2 = z16;
                                        }
                                    }
                                    z15 = zR2;
                                    com.google.android.gms.internal.measurement.Q1 q13 = (com.google.android.gms.internal.measurement.Q1) map.get(num2);
                                    if (!z15) {
                                    }
                                    this.f18110f.put(num2, new u4(this, this.f18108d, q13, bitSet, bitSet2, c1093a6, c1093a11));
                                    zR2 = z15;
                                    map2 = map11;
                                }
                            }
                            str2 = "Skipping failed audience ID";
                            if (!list.isEmpty()) {
                                c1891b = new C1891b(this);
                                c1093a4 = new C1093a();
                                it5 = list.iterator();
                                while (it5.hasNext()) {
                                    j10 = (com.google.android.gms.internal.measurement.J1) it5.next();
                                    j1A = c1891b.a(j10, this.f18108d);
                                    if (j1A != null) {
                                        c1956oI3 = i();
                                        str4 = this.f18108d;
                                        strI = j1A.I();
                                        cG0 = c1956oI3.g0(RadioStation.Relationship.EVENTS, str4, j10.I());
                                        if (cG0 == null) {
                                            c1956oI3.j().f17994j.c("Event aggregate wasn't created during raw event logging. appId, event", C1947m0.m(str4), c1956oI3.f18141a.f17603y.c(strI));
                                            c10 = new C(str4, j10.I(), 1L, 1L, 1L, j10.F(), 0L, null, null, null, null);
                                        } else {
                                            c10 = new C(cG0.f17195a, cG0.f17196b, cG0.f17197c + 1, cG0.f17198d + 1, cG0.f17199e + 1, cG0.f17200f, cG0.f17201g, cG0.f17202h, cG0.f17203i, cG0.f17204j, cG0.f17205k);
                                        }
                                        i().I(RadioStation.Relationship.EVENTS, c10);
                                        if (!z10) {
                                            strI2 = j1A.I();
                                            mapK0 = (Map) c1093a4.get(strI2);
                                            if (mapK0 == null) {
                                                mapK0 = i().k0(this.f18108d, strI2);
                                                c1093a4.put(strI2, mapK0);
                                            }
                                            it6 = mapK0.keySet().iterator();
                                            while (it6.hasNext()) {
                                                next3 = it6.next();
                                                iIntValue2 = next3.intValue();
                                                if (this.f18109e.contains(next3)) {
                                                    j().f17987H.a(next3, "Skipping failed audience ID");
                                                } else {
                                                    it7 = mapK0.get(next3).iterator();
                                                    zH2 = true;
                                                    while (true) {
                                                        if (it7.hasNext()) {
                                                            c11 = c10;
                                                            c1093a5 = c1093a4;
                                                            it8 = it6;
                                                            break;
                                                        }
                                                        C4624j1 next4 = it7.next();
                                                        w4Var = new w4(this, this.f18108d, iIntValue2, next4);
                                                        Long l12 = this.f18111g;
                                                        c1093a5 = c1093a4;
                                                        Long l13 = this.f18112h;
                                                        iX = next4.x();
                                                        u4Var = (u4) this.f18110f.get(next3);
                                                        if (u4Var == null) {
                                                            z13 = false;
                                                        } else {
                                                            z13 = u4Var.f18147d.get(iX);
                                                        }
                                                        it8 = it6;
                                                        c11 = c10;
                                                        zH2 = w4Var.h(l12, l13, j1A, c10.f17197c, c11, z13);
                                                        if (zH2) {
                                                            this.f18109e.add(next3);
                                                            break;
                                                        }
                                                        p(next3).a(w4Var);
                                                        c10 = c11;
                                                        c1093a4 = c1093a5;
                                                        it6 = it8;
                                                    }
                                                    if (!zH2) {
                                                        this.f18109e.add(next3);
                                                    }
                                                    c10 = c11;
                                                    c1093a4 = c1093a5;
                                                    it6 = it8;
                                                }
                                            }
                                        }
                                        it5 = it5;
                                        c1891b = c1891b;
                                    }
                                }
                            }
                            if (z10) {
                                return new ArrayList();
                            }
                            if (!list2.isEmpty()) {
                                c1093a3 = new C1093a();
                                it2 = list2.iterator();
                                while (it2.hasNext()) {
                                    com.google.android.gms.internal.measurement.T1 t9 = (com.google.android.gms.internal.measurement.T1) it2.next();
                                    strH = t9.H();
                                    mapM0 = (Map) c1093a3.get(strH);
                                    if (mapM0 == null) {
                                        mapM0 = i().m0(this.f18108d, strH);
                                        c1093a3.put(strH, mapM0);
                                    }
                                    it3 = mapM0.keySet().iterator();
                                    while (it3.hasNext()) {
                                        next = it3.next();
                                        int iIntValue3 = next.intValue();
                                        if (this.f18109e.contains(next)) {
                                            j().f17987H.a(next, str2);
                                            break;
                                        }
                                        it4 = mapM0.get(next).iterator();
                                        zH = true;
                                        while (true) {
                                            if (it4.hasNext()) {
                                                c1093a3 = c1093a3;
                                                str2 = str2;
                                                it2 = it2;
                                                it3 = it3;
                                                break;
                                            }
                                            next2 = it4.next();
                                            if (j().q(2)) {
                                                C1947m0 c1947m0J = j();
                                                if (next2.C()) {
                                                    numValueOf2 = Integer.valueOf(next2.t());
                                                } else {
                                                    numValueOf2 = null;
                                                }
                                                c1947m0J.f17987H.d("Evaluating filter. audience, filter, property", next, numValueOf2, r12.f17603y.g(next2.y()));
                                                C1947m0 c1947m0J2 = j();
                                                j4 j4VarH = h();
                                                sbC = G3.f.c("\nproperty_filter {\n");
                                                if (next2.C()) {
                                                    i12 = 0;
                                                    j4.E(0, Integer.valueOf(next2.t()), "filter_id", sbC);
                                                } else {
                                                    i12 = 0;
                                                }
                                                j4.E(i12, j4VarH.f18141a.f17603y.g(next2.y()), "property_name", sbC);
                                                strA = j4.A(next2.z(), next2.A(), next2.B());
                                                if (strA.isEmpty()) {
                                                    z12 = false;
                                                } else {
                                                    z12 = false;
                                                    j4.E(0, strA, "filter_type", sbC);
                                                }
                                                j4VarH.L(sbC, 1, next2.v());
                                                sbC.append("}\n");
                                                c1947m0J2.f17987H.a(sbC.toString(), "Filter definition");
                                            } else {
                                                it2 = it2;
                                                it3 = it3;
                                                z12 = false;
                                            }
                                            if (next2.C()) {
                                            }
                                            C1947m0 c1947m0J3 = j();
                                            C1952n0 c1952n0M = C1947m0.m(this.f18108d);
                                            if (next2.C()) {
                                                numValueOf = Integer.valueOf(next2.t());
                                            } else {
                                                numValueOf = null;
                                            }
                                            c1947m0J3.f17994j.c("Invalid property filter ID. appId, id", c1952n0M, String.valueOf(numValueOf));
                                            zH = z12;
                                            break;
                                            if (!zH) {
                                                this.f18109e.add(next);
                                            }
                                            c1093a3 = c1093a3;
                                            it2 = it2;
                                            it3 = it3;
                                            str2 = str2;
                                            p(next).a(c1896c);
                                            c1093a3 = c1093a3;
                                            it2 = it2;
                                            it3 = it3;
                                            str2 = str2;
                                        }
                                    }
                                }
                            }
                            arrayList = new ArrayList();
                            C1093a.c<Integer> cVar = (C1093a.c) this.f18110f.keySet();
                            cVar.removeAll(this.f18109e);
                            for (Integer num3 : cVar) {
                                int iIntValue4 = num3.intValue();
                                u4 u4Var2 = (u4) this.f18110f.get(num3);
                                C5538m.h(u4Var2);
                                aVarX = com.google.android.gms.internal.measurement.H1.x();
                                aVarX.k();
                                com.google.android.gms.internal.measurement.H1.u((com.google.android.gms.internal.measurement.H1) aVarX.f53885b, iIntValue4);
                                aVarX.k();
                                com.google.android.gms.internal.measurement.H1.w((com.google.android.gms.internal.measurement.H1) aVarX.f53885b, u4Var2.f18145b);
                                q2 = u4Var2.f18146c;
                                if (q2 != null) {
                                    aVarX.k();
                                    com.google.android.gms.internal.measurement.H1.y((com.google.android.gms.internal.measurement.H1) aVarX.f53885b, q2);
                                }
                                aVarF = com.google.android.gms.internal.measurement.Q1.F();
                                ArrayList arrayListB = j4.B(u4Var2.f18147d);
                                aVarF.k();
                                com.google.android.gms.internal.measurement.Q1.y((com.google.android.gms.internal.measurement.Q1) aVarF.f53885b, arrayListB);
                                ArrayList arrayListB2 = j4.B(u4Var2.f18148e);
                                aVarF.k();
                                com.google.android.gms.internal.measurement.Q1.E((com.google.android.gms.internal.measurement.Q1) aVarF.f53885b, arrayListB2);
                                c1093a = u4Var2.f18149f;
                                if (c1093a == null) {
                                    arrayList2 = null;
                                } else {
                                    arrayList2 = new ArrayList(c1093a.f3590c);
                                    for (Integer num4 : (C1093a.c) c1093a.keySet()) {
                                        iIntValue = num4.intValue();
                                        l11 = (Long) c1093a.get(num4);
                                        if (l11 != null) {
                                            com.google.android.gms.internal.measurement.I1.a aVarX2 = com.google.android.gms.internal.measurement.I1.x();
                                            aVarX2.k();
                                            com.google.android.gms.internal.measurement.I1.u((com.google.android.gms.internal.measurement.I1) aVarX2.f53885b, iIntValue);
                                            long jLongValue = l11.longValue();
                                            aVarX2.k();
                                            com.google.android.gms.internal.measurement.I1.v((com.google.android.gms.internal.measurement.I1) aVarX2.f53885b, jLongValue);
                                            arrayList2.add((com.google.android.gms.internal.measurement.I1) aVarX2.i());
                                        }
                                    }
                                }
                                if (arrayList2 != null) {
                                    aVarF.k();
                                    com.google.android.gms.internal.measurement.Q1.v((com.google.android.gms.internal.measurement.Q1) aVarF.f53885b, arrayList2);
                                }
                                c1093a2 = u4Var2.f18150g;
                                if (c1093a2 == null) {
                                    list3 = Collections.EMPTY_LIST;
                                } else {
                                    arrayList3 = new ArrayList(c1093a2.f3590c);
                                    it = ((C1093a.c) c1093a2.keySet()).iterator();
                                    while (true) {
                                        abstractC1097e = (AbstractC1097e) it;
                                        if (abstractC1097e.hasNext()) {
                                            break;
                                        }
                                        Integer num5 = (Integer) abstractC1097e.next();
                                        aVarY = com.google.android.gms.internal.measurement.R1.y();
                                        int iIntValue5 = num5.intValue();
                                        aVarY.k();
                                        com.google.android.gms.internal.measurement.R1.v((com.google.android.gms.internal.measurement.R1) aVarY.f53885b, iIntValue5);
                                        list4 = (List) c1093a2.get(num5);
                                        if (list4 != null) {
                                            Collections.sort(list4);
                                            aVarY.k();
                                            com.google.android.gms.internal.measurement.R1.w((com.google.android.gms.internal.measurement.R1) aVarY.f53885b, list4);
                                        }
                                        arrayList3.add((com.google.android.gms.internal.measurement.R1) aVarY.i());
                                    }
                                    list3 = arrayList3;
                                }
                                aVarF.k();
                                com.google.android.gms.internal.measurement.Q1.B((com.google.android.gms.internal.measurement.Q1) aVarF.f53885b, list3);
                                aVarX.k();
                                com.google.android.gms.internal.measurement.H1.v((com.google.android.gms.internal.measurement.H1) aVarX.f53885b, (com.google.android.gms.internal.measurement.Q1) aVarF.i());
                                com.google.android.gms.internal.measurement.H1 h3 = (com.google.android.gms.internal.measurement.H1) aVarX.i();
                                arrayList.add(h3);
                                c1956oI2 = i();
                                str3 = this.f18108d;
                                com.google.android.gms.internal.measurement.Q1 q1A = h3.A();
                                c1956oI2.m();
                                c1956oI2.g();
                                C5538m.e(str3);
                                C5538m.h(q1A);
                                byte[] bArrJ = q1A.j();
                                contentValues = new ContentValues();
                                contentValues.put("app_id", str3);
                                contentValues.put("audience_id", num3);
                                contentValues.put("current_results", bArrJ);
                                try {
                                    try {
                                        if (c1956oI2.p().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                            c1956oI2.j().f17991f.a(C1947m0.m(str3), "Failed to insert filter results (got -1). appId");
                                        }
                                    } catch (SQLiteException e18) {
                                        e = e18;
                                        c1956oI2.j().f17991f.c("Error storing filter results. appId", C1947m0.m(str3), e);
                                    }
                                } catch (SQLiteException e19) {
                                    e = e19;
                                }
                            }
                            return arrayList;
                        } catch (Throwable th4) {
                            th = th4;
                            cursor = cursorQuery;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    cursor2 = cursorQuery2;
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e20) {
                e = e20;
                cursorQuery2 = null;
            } catch (Throwable th6) {
                th = th6;
                cursor2 = null;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        }
        Map map12 = map5;
        c1956oI = i();
        String str10 = this.f18108d;
        c1956oI.m();
        c1956oI.g();
        C5538m.e(str10);
        try {
            cursorQuery = c1956oI.p().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str10}, null, null, null);
            if (cursorQuery.moveToFirst()) {
                Map map13 = Collections.EMPTY_MAP;
                cursorQuery.close();
                map = map13;
                z11 = z11;
            } else {
                c1093a9 = new C1093a();
                while (true) {
                    i15 = cursorQuery.getInt(0);
                    c1093a9.put(Integer.valueOf(i15), (com.google.android.gms.internal.measurement.Q1) ((com.google.android.gms.internal.measurement.Q1.a) j4.y(com.google.android.gms.internal.measurement.Q1.F(), cursorQuery.getBlob(1))).i());
                    if (!cursorQuery.moveToNext()) {
                        break;
                        break;
                    }
                    z11 = z11;
                    c1956oI = c1956oI;
                }
                cursorQuery.close();
                map = c1093a9;
            }
        } catch (SQLiteException e21) {
            e = e21;
            z11 = z11;
            c1956oI = c1956oI;
            cursorQuery = null;
        } catch (Throwable th7) {
            th = th7;
            cursor = null;
        }
        if (!map.isEmpty()) {
            HashSet<Integer> hashSet2 = new HashSet(map.keySet());
            if (z11) {
                String str11 = this.f18108d;
                c1956oI4 = i();
                str5 = this.f18108d;
                c1956oI4.m();
                c1956oI4.g();
                C5538m.e(str5);
                c1093a7 = new C1093a();
                cursorRawQuery = c1956oI4.p().rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str5, str5});
                if (cursorRawQuery.moveToFirst()) {
                    Map map14 = Collections.EMPTY_MAP;
                    cursorRawQuery.close();
                    map3 = map14;
                } else {
                    do {
                        i14 = cursorRawQuery.getInt(0);
                        arrayList4 = (List) c1093a7.get(Integer.valueOf(i14));
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                            c1093a7.put(Integer.valueOf(i14), arrayList4);
                        }
                        arrayList4.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                    } while (cursorRawQuery.moveToNext());
                    cursorRawQuery.close();
                    map3 = c1093a7;
                }
                C5538m.e(str11);
                c1093a8 = new C1093a();
                if (!map.isEmpty()) {
                    it10 = map.keySet().iterator();
                    while (it10.hasNext()) {
                        num = (Integer) it10.next();
                        num.getClass();
                        q12 = (com.google.android.gms.internal.measurement.Q1) map.get(num);
                        list6 = (List) map3.get(num);
                        if (list6 != null || list6.isEmpty()) {
                            map4 = map3;
                            z17 = zR;
                            c1093a8.put(num, q12);
                            map3 = map4;
                            it10 = it10;
                            zR = z17;
                        } else {
                            Map map15 = map3;
                            List listD = h().D((InterfaceC4737z3) q12.J(), list6);
                            if (listD.isEmpty()) {
                                map3 = map15;
                            } else {
                                com.google.android.gms.internal.measurement.Q1.a aVarP = q12.p();
                                aVarP.k();
                                com.google.android.gms.internal.measurement.Q1.x((com.google.android.gms.internal.measurement.Q1) aVarP.f53885b);
                                aVarP.k();
                                com.google.android.gms.internal.measurement.Q1.y((com.google.android.gms.internal.measurement.Q1) aVarP.f53885b, listD);
                                List listD2 = h().D((InterfaceC4737z3) q12.L(), list6);
                                aVarP.k();
                                com.google.android.gms.internal.measurement.Q1.D((com.google.android.gms.internal.measurement.Q1) aVarP.f53885b);
                                aVarP.k();
                                com.google.android.gms.internal.measurement.Q1.E((com.google.android.gms.internal.measurement.Q1) aVarP.f53885b, listD2);
                                ArrayList arrayList6 = new ArrayList();
                                Iterator it12 = q12.I().iterator();
                                while (it12.hasNext()) {
                                    Iterator it13 = it12;
                                    com.google.android.gms.internal.measurement.I1 i18 = (com.google.android.gms.internal.measurement.I1) it12.next();
                                    boolean z18 = zR;
                                    if (!list6.contains(Integer.valueOf(i18.t()))) {
                                        arrayList6.add(i18);
                                    }
                                    it12 = it13;
                                    zR = z18;
                                }
                                z17 = zR;
                                aVarP.k();
                                com.google.android.gms.internal.measurement.Q1.u((com.google.android.gms.internal.measurement.Q1) aVarP.f53885b);
                                aVarP.k();
                                com.google.android.gms.internal.measurement.Q1.v((com.google.android.gms.internal.measurement.Q1) aVarP.f53885b, arrayList6);
                                ArrayList arrayList7 = new ArrayList();
                                for (com.google.android.gms.internal.measurement.R1 r13 : q12.K()) {
                                    if (!list6.contains(Integer.valueOf(r13.x()))) {
                                        arrayList7.add(r13);
                                    }
                                }
                                aVarP.k();
                                com.google.android.gms.internal.measurement.Q1.A((com.google.android.gms.internal.measurement.Q1) aVarP.f53885b);
                                aVarP.k();
                                com.google.android.gms.internal.measurement.Q1.B((com.google.android.gms.internal.measurement.Q1) aVarP.f53885b, arrayList7);
                                c1093a8.put(num, (com.google.android.gms.internal.measurement.Q1) aVarP.i());
                                map4 = map15;
                                map3 = map4;
                                it10 = it10;
                                zR = z17;
                            }
                        }
                    }
                }
                z14 = zR;
                map2 = c1093a8;
            } else {
                z14 = zR;
                map2 = map;
            }
            while (r16.hasNext()) {
                num2.getClass();
                q10 = (com.google.android.gms.internal.measurement.Q1) map2.get(num2);
                bitSet = new BitSet();
                bitSet2 = new BitSet();
                c1093a6 = new C1093a();
                if (q10 != null && q10.t() != 0) {
                    while (r3.hasNext()) {
                        if (i17.A()) {
                            Integer numValueOf4 = Integer.valueOf(i17.t());
                            if (i17.z()) {
                                lValueOf = Long.valueOf(i17.w());
                            } else {
                                lValueOf = null;
                            }
                            c1093a6.put(numValueOf4, lValueOf);
                        }
                        q10 = q10;
                    }
                }
                q11 = q10;
                C1093a c1093a12 = new C1093a();
                if (q11 != null && q11.z() != 0) {
                    it9 = q11.K().iterator();
                    while (it9.hasNext()) {
                        r10 = (com.google.android.gms.internal.measurement.R1) it9.next();
                        if (!r10.B() && r10.t() > 0) {
                            c1093a12.put(Integer.valueOf(r10.x()), Long.valueOf(r10.u(r10.t() - 1)));
                        }
                        it9 = it9;
                        map2 = map2;
                    }
                }
                Map map16 = map2;
                if (q11 != null) {
                    i13 = 0;
                    while (i13 < (q11.C() << 6)) {
                        if (j4.Q((InterfaceC4737z3) q11.L(), i13)) {
                            z16 = zR2;
                            j().f17987H.c("Filter already evaluated. audience ID, filter ID", num2, Integer.valueOf(i13));
                            bitSet2.set(i13);
                            if (j4.Q((InterfaceC4737z3) q11.J(), i13)) {
                                bitSet.set(i13);
                            }
                            i13++;
                            zR2 = z16;
                        } else {
                            z16 = zR2;
                        }
                        c1093a6.remove(Integer.valueOf(i13));
                        i13++;
                        zR2 = z16;
                    }
                }
                z15 = zR2;
                com.google.android.gms.internal.measurement.Q1 q14 = (com.google.android.gms.internal.measurement.Q1) map.get(num2);
                if (!z15 && z14 && (list5 = (List) map12.get(num2)) != null && this.f18112h != null && this.f18111g != null) {
                    for (C4624j1 c4624j2 : list5) {
                        int iX2 = c4624j2.x();
                        Integer num6 = num2;
                        long jLongValue2 = this.f18112h.longValue() / 1000;
                        if (c4624j2.E()) {
                            jLongValue2 = this.f18111g.longValue() / 1000;
                        }
                        if (c1093a6.containsKey(Integer.valueOf(iX2))) {
                            c1093a6.put(Integer.valueOf(iX2), Long.valueOf(jLongValue2));
                        }
                        if (c1093a12.containsKey(Integer.valueOf(iX2))) {
                            c1093a12.put(Integer.valueOf(iX2), Long.valueOf(jLongValue2));
                        }
                        num2 = num6;
                    }
                }
                this.f18110f.put(num2, new u4(this, this.f18108d, q14, bitSet, bitSet2, c1093a6, c1093a12));
                zR2 = z15;
                map2 = map16;
            }
        }
        str2 = "Skipping failed audience ID";
        if (!list.isEmpty()) {
            c1891b = new C1891b(this);
            c1093a4 = new C1093a();
            it5 = list.iterator();
            while (it5.hasNext()) {
                j10 = (com.google.android.gms.internal.measurement.J1) it5.next();
                j1A = c1891b.a(j10, this.f18108d);
                if (j1A != null) {
                    c1956oI3 = i();
                    str4 = this.f18108d;
                    strI = j1A.I();
                    cG0 = c1956oI3.g0(RadioStation.Relationship.EVENTS, str4, j10.I());
                    if (cG0 == null) {
                        c1956oI3.j().f17994j.c("Event aggregate wasn't created during raw event logging. appId, event", C1947m0.m(str4), c1956oI3.f18141a.f17603y.c(strI));
                        c10 = new C(str4, j10.I(), 1L, 1L, 1L, j10.F(), 0L, null, null, null, null);
                    } else {
                        c10 = new C(cG0.f17195a, cG0.f17196b, cG0.f17197c + 1, cG0.f17198d + 1, cG0.f17199e + 1, cG0.f17200f, cG0.f17201g, cG0.f17202h, cG0.f17203i, cG0.f17204j, cG0.f17205k);
                    }
                    i().I(RadioStation.Relationship.EVENTS, c10);
                    if (!z10) {
                        strI2 = j1A.I();
                        mapK0 = (Map) c1093a4.get(strI2);
                        if (mapK0 == null) {
                            mapK0 = i().k0(this.f18108d, strI2);
                            c1093a4.put(strI2, mapK0);
                        }
                        it6 = mapK0.keySet().iterator();
                        while (it6.hasNext()) {
                            next3 = it6.next();
                            iIntValue2 = next3.intValue();
                            if (this.f18109e.contains(next3)) {
                                j().f17987H.a(next3, "Skipping failed audience ID");
                            } else {
                                it7 = mapK0.get(next3).iterator();
                                zH2 = true;
                                while (true) {
                                    if (it7.hasNext()) {
                                        c11 = c10;
                                        c1093a5 = c1093a4;
                                        it8 = it6;
                                        break;
                                    }
                                    C4624j1 next5 = it7.next();
                                    w4Var = new w4(this, this.f18108d, iIntValue2, next5);
                                    Long l14 = this.f18111g;
                                    c1093a5 = c1093a4;
                                    Long l15 = this.f18112h;
                                    iX = next5.x();
                                    u4Var = (u4) this.f18110f.get(next3);
                                    if (u4Var == null) {
                                        z13 = false;
                                    } else {
                                        z13 = u4Var.f18147d.get(iX);
                                    }
                                    it8 = it6;
                                    c11 = c10;
                                    zH2 = w4Var.h(l14, l15, j1A, c10.f17197c, c11, z13);
                                    if (zH2) {
                                        this.f18109e.add(next3);
                                        break;
                                    }
                                    p(next3).a(w4Var);
                                    c10 = c11;
                                    c1093a4 = c1093a5;
                                    it6 = it8;
                                }
                                if (!zH2) {
                                    this.f18109e.add(next3);
                                }
                                c10 = c11;
                                c1093a4 = c1093a5;
                                it6 = it8;
                            }
                        }
                    }
                    it5 = it5;
                    c1891b = c1891b;
                }
            }
        }
        if (z10) {
            return new ArrayList();
        }
        if (!list2.isEmpty()) {
            c1093a3 = new C1093a();
            it2 = list2.iterator();
            while (it2.hasNext()) {
                com.google.android.gms.internal.measurement.T1 t10 = (com.google.android.gms.internal.measurement.T1) it2.next();
                strH = t10.H();
                mapM0 = (Map) c1093a3.get(strH);
                if (mapM0 == null) {
                    mapM0 = i().m0(this.f18108d, strH);
                    c1093a3.put(strH, mapM0);
                }
                it3 = mapM0.keySet().iterator();
                while (it3.hasNext()) {
                    next = it3.next();
                    int iIntValue6 = next.intValue();
                    if (this.f18109e.contains(next)) {
                        j().f17987H.a(next, str2);
                        break;
                        break;
                    }
                    it4 = mapM0.get(next).iterator();
                    zH = true;
                    while (true) {
                        if (it4.hasNext()) {
                            c1093a3 = c1093a3;
                            str2 = str2;
                            it2 = it2;
                            it3 = it3;
                            break;
                        }
                        next2 = it4.next();
                        if (j().q(2)) {
                            C1947m0 c1947m0J4 = j();
                            if (next2.C()) {
                                numValueOf2 = Integer.valueOf(next2.t());
                            } else {
                                numValueOf2 = null;
                            }
                            c1947m0J4.f17987H.d("Evaluating filter. audience, filter, property", next, numValueOf2, r12.f17603y.g(next2.y()));
                            C1947m0 c1947m0J5 = j();
                            j4 j4VarH2 = h();
                            sbC = G3.f.c("\nproperty_filter {\n");
                            if (next2.C()) {
                                i12 = 0;
                                j4.E(0, Integer.valueOf(next2.t()), "filter_id", sbC);
                            } else {
                                i12 = 0;
                            }
                            j4.E(i12, j4VarH2.f18141a.f17603y.g(next2.y()), "property_name", sbC);
                            strA = j4.A(next2.z(), next2.A(), next2.B());
                            if (strA.isEmpty()) {
                                z12 = false;
                                j4.E(0, strA, "filter_type", sbC);
                            } else {
                                z12 = false;
                            }
                            j4VarH2.L(sbC, 1, next2.v());
                            sbC.append("}\n");
                            c1947m0J5.f17987H.a(sbC.toString(), "Filter definition");
                        } else {
                            it2 = it2;
                            it3 = it3;
                            z12 = false;
                        }
                        if (next2.C() || next2.t() > 256) {
                            C1947m0 c1947m0J6 = j();
                            C1952n0 c1952n0M2 = C1947m0.m(this.f18108d);
                            if (next2.C()) {
                                numValueOf = Integer.valueOf(next2.t());
                            } else {
                                numValueOf = null;
                            }
                            c1947m0J6.f17994j.c("Invalid property filter ID. appId, id", c1952n0M2, String.valueOf(numValueOf));
                            zH = z12;
                            break;
                        }
                        c1896c = new C1896c(this, this.f18108d, iIntValue6, next2);
                        Long l16 = this.f18111g;
                        Long l17 = this.f18112h;
                        int iT = next2.t();
                        u4 u4Var3 = (u4) this.f18110f.get(next);
                        zH = c1896c.h(l16, l17, t10, u4Var3 == null ? z12 : u4Var3.f18147d.get(iT));
                        if (!zH) {
                            this.f18109e.add(next);
                            break;
                        }
                        p(next).a(c1896c);
                        c1093a3 = c1093a3;
                        it2 = it2;
                        it3 = it3;
                        str2 = str2;
                    }
                    if (!zH) {
                        this.f18109e.add(next);
                    }
                    c1093a3 = c1093a3;
                    it2 = it2;
                    it3 = it3;
                    str2 = str2;
                }
            }
        }
        arrayList = new ArrayList();
        C1093a.c<Integer> cVar2 = (C1093a.c) this.f18110f.keySet();
        cVar2.removeAll(this.f18109e);
        while (r3.hasNext()) {
            int iIntValue7 = num3.intValue();
            u4 u4Var4 = (u4) this.f18110f.get(num3);
            C5538m.h(u4Var4);
            aVarX = com.google.android.gms.internal.measurement.H1.x();
            aVarX.k();
            com.google.android.gms.internal.measurement.H1.u((com.google.android.gms.internal.measurement.H1) aVarX.f53885b, iIntValue7);
            aVarX.k();
            com.google.android.gms.internal.measurement.H1.w((com.google.android.gms.internal.measurement.H1) aVarX.f53885b, u4Var4.f18145b);
            q2 = u4Var4.f18146c;
            if (q2 != null) {
                aVarX.k();
                com.google.android.gms.internal.measurement.H1.y((com.google.android.gms.internal.measurement.H1) aVarX.f53885b, q2);
            }
            aVarF = com.google.android.gms.internal.measurement.Q1.F();
            ArrayList arrayListB3 = j4.B(u4Var4.f18147d);
            aVarF.k();
            com.google.android.gms.internal.measurement.Q1.y((com.google.android.gms.internal.measurement.Q1) aVarF.f53885b, arrayListB3);
            ArrayList arrayListB4 = j4.B(u4Var4.f18148e);
            aVarF.k();
            com.google.android.gms.internal.measurement.Q1.E((com.google.android.gms.internal.measurement.Q1) aVarF.f53885b, arrayListB4);
            c1093a = u4Var4.f18149f;
            if (c1093a == null) {
                arrayList2 = null;
            } else {
                arrayList2 = new ArrayList(c1093a.f3590c);
                while (r10.hasNext()) {
                    iIntValue = num4.intValue();
                    l11 = (Long) c1093a.get(num4);
                    if (l11 != null) {
                        com.google.android.gms.internal.measurement.I1.a aVarX3 = com.google.android.gms.internal.measurement.I1.x();
                        aVarX3.k();
                        com.google.android.gms.internal.measurement.I1.u((com.google.android.gms.internal.measurement.I1) aVarX3.f53885b, iIntValue);
                        long jLongValue3 = l11.longValue();
                        aVarX3.k();
                        com.google.android.gms.internal.measurement.I1.v((com.google.android.gms.internal.measurement.I1) aVarX3.f53885b, jLongValue3);
                        arrayList2.add((com.google.android.gms.internal.measurement.I1) aVarX3.i());
                    }
                }
            }
            if (arrayList2 != null) {
                aVarF.k();
                com.google.android.gms.internal.measurement.Q1.v((com.google.android.gms.internal.measurement.Q1) aVarF.f53885b, arrayList2);
            }
            c1093a2 = u4Var4.f18150g;
            if (c1093a2 == null) {
                list3 = Collections.EMPTY_LIST;
            } else {
                arrayList3 = new ArrayList(c1093a2.f3590c);
                it = ((C1093a.c) c1093a2.keySet()).iterator();
                while (true) {
                    abstractC1097e = (AbstractC1097e) it;
                    if (abstractC1097e.hasNext()) {
                        break;
                        break;
                    }
                    Integer num7 = (Integer) abstractC1097e.next();
                    aVarY = com.google.android.gms.internal.measurement.R1.y();
                    int iIntValue8 = num7.intValue();
                    aVarY.k();
                    com.google.android.gms.internal.measurement.R1.v((com.google.android.gms.internal.measurement.R1) aVarY.f53885b, iIntValue8);
                    list4 = (List) c1093a2.get(num7);
                    if (list4 != null) {
                        Collections.sort(list4);
                        aVarY.k();
                        com.google.android.gms.internal.measurement.R1.w((com.google.android.gms.internal.measurement.R1) aVarY.f53885b, list4);
                    }
                    arrayList3.add((com.google.android.gms.internal.measurement.R1) aVarY.i());
                }
                list3 = arrayList3;
            }
            aVarF.k();
            com.google.android.gms.internal.measurement.Q1.B((com.google.android.gms.internal.measurement.Q1) aVarF.f53885b, list3);
            aVarX.k();
            com.google.android.gms.internal.measurement.H1.v((com.google.android.gms.internal.measurement.H1) aVarX.f53885b, (com.google.android.gms.internal.measurement.Q1) aVarF.i());
            com.google.android.gms.internal.measurement.H1 h10 = (com.google.android.gms.internal.measurement.H1) aVarX.i();
            arrayList.add(h10);
            c1956oI2 = i();
            str3 = this.f18108d;
            com.google.android.gms.internal.measurement.Q1 q1A2 = h10.A();
            c1956oI2.m();
            c1956oI2.g();
            C5538m.e(str3);
            C5538m.h(q1A2);
            byte[] bArrJ2 = q1A2.j();
            contentValues = new ContentValues();
            contentValues.put("app_id", str3);
            contentValues.put("audience_id", num3);
            contentValues.put("current_results", bArrJ2);
            if (c1956oI2.p().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                c1956oI2.j().f17991f.a(C1947m0.m(str3), "Failed to insert filter results (got -1). appId");
            }
        }
        return arrayList;
    }
}
