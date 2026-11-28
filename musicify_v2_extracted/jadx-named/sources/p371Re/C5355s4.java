package p371Re;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.google.android.gms.internal.measurement.C16981H1;
import com.google.android.gms.internal.measurement.C16988I1;
import com.google.android.gms.internal.measurement.C16995J1;
import com.google.android.gms.internal.measurement.C17044Q1;
import com.google.android.gms.internal.measurement.C17050R1;
import com.google.android.gms.internal.measurement.C17064T1;
import com.google.android.gms.internal.measurement.C17109Z4;
import com.google.android.gms.internal.measurement.C17182j1;
import com.google.android.gms.internal.measurement.C17203m1;
import com.google.android.gms.internal.measurement.InterfaceC17296z3;
import java.io.IOException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ne.C20856m;
import p108F.AbstractC1207e;
import p108F.C1199a;
import p133G3.C1491f;

/* JADX INFO: renamed from: Re.s4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5355s4 extends AbstractC5236Y3 {

    /* JADX INFO: renamed from: d */
    public String f18343d;

    /* JADX INFO: renamed from: e */
    public HashSet f18344e;

    /* JADX INFO: renamed from: f */
    public C1199a f18345f;

    /* JADX INFO: renamed from: g */
    public Long f18346g;

    /* JADX INFO: renamed from: h */
    public Long f18347h;

    @Override // p371Re.AbstractC5236Y3
    /* JADX INFO: renamed from: o */
    public final boolean mo7415o() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p */
    public final C5367u4 m7956p(Integer num) {
        if (this.f18345f.containsKey(num)) {
            return (C5367u4) this.f18345f.get(num);
        }
        C5367u4 c5367u4 = new C5367u4(this, this.f18343d);
        this.f18345f.put(num, c5367u4);
        return c5367u4;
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
    /* JADX INFO: renamed from: q */
    public final ArrayList m7957q(String str, List list, List list2, Long l, Long l10, boolean z10) throws Throwable {
        int i10;
        int i11;
        boolean z11;
        C5326o c5326oM7605i;
        Cursor cursor;
        Cursor cursorQuery;
        Map map;
        String str2;
        ArrayList arrayList;
        C16981H1.a aVarM20826x;
        C17044Q1 c17044q1;
        C17044Q1.a aVarM21228F;
        C1199a c1199a;
        ArrayList arrayList2;
        int iIntValue;
        Long l11;
        C1199a c1199a2;
        ArrayList arrayList3;
        Iterator it;
        AbstractC1207e abstractC1207e;
        List list3;
        C17050R1.a aVarM21257y;
        List list4;
        C5326o c5326oM7605i2;
        String str3;
        ContentValues contentValues;
        C1199a c1199a3;
        Iterator it2;
        String strM21304H;
        Map<Integer, List<C17203m1>> mapM7842m0;
        Iterator<Integer> it3;
        Integer next;
        Iterator<C17203m1> it4;
        boolean zM7651h;
        C17203m1 next2;
        boolean z12;
        Integer numValueOf;
        C5254c c5254c;
        Integer numValueOf2;
        StringBuilder sbM2562c;
        int i12;
        String strM7751A;
        C5248b c5248b;
        C1199a c1199a4;
        Iterator it5;
        C16995J1 c16995j1;
        C16995J1 c16995j1M7641a;
        C5326o c5326oM7605i3;
        String str4;
        String strM20864I;
        C5123C c5123cM7836g0;
        C5123C c5123c;
        String strM20864I2;
        Map<Integer, List<C17182j1>> mapM7840k0;
        Iterator<Integer> it6;
        Integer next3;
        int iIntValue2;
        Iterator<C17182j1> it7;
        boolean zM7981h;
        C5123C c5123c2;
        C1199a c1199a5;
        Iterator<Integer> it8;
        C5379w4 c5379w4;
        int iM21550x;
        C5367u4 c5367u4;
        boolean z13;
        boolean z14;
        Map map2;
        C17044Q1 c17044q2;
        BitSet bitSet;
        BitSet bitSet2;
        C1199a c1199a6;
        C17044Q1 c17044q3;
        boolean z15;
        List<C17182j1> list5;
        int i13;
        boolean z16;
        Iterator it9;
        C17050R1 c17050r1;
        Long lValueOf;
        C5326o c5326oM7605i4;
        String str5;
        C1199a c1199a7;
        ?? r10;
        Cursor cursorRawQuery;
        Map map3;
        C1199a c1199a8;
        Iterator it10;
        Integer num;
        C17044Q1 c17044q4;
        List list6;
        Map map4;
        boolean z17;
        int i14;
        List arrayList4;
        C1199a c1199a9;
        int i15;
        Cursor cursor2;
        Cursor cursorQuery2;
        C20856m.m27424e(str);
        C20856m.m27427h(list);
        C20856m.m27427h(list2);
        this.f18343d = str;
        this.f18344e = new HashSet();
        this.f18345f = new C1199a();
        this.f18346g = l;
        this.f18347h = l10;
        Iterator it11 = list.iterator();
        while (true) {
            i10 = 1;
            i11 = 0;
            if (!it11.hasNext()) {
                z11 = false;
                break;
            }
            if ("_s".equals(((C16995J1) it11.next()).m20864I())) {
                z11 = true;
                break;
            }
        }
        C17109Z4.m21390a();
        C5198R0 c5198r0 = this.f18376a;
        boolean zM7745r = c5198r0.f17823g.m7745r(this.f18343d, C5153I.f17524D0);
        C17109Z4.m21390a();
        boolean zM7745r2 = c5198r0.f17823g.m7745r(this.f18343d, C5153I.f17522C0);
        if (z11) {
            C5326o c5326oM7605i5 = m7605i();
            String str6 = this.f18343d;
            c5326oM7605i5.m7639m();
            c5326oM7605i5.mo7517g();
            C20856m.m27424e(str6);
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("current_session_count", (Integer) 0);
            try {
                c5326oM7605i5.m7845p().update(RadioStation.Relationship.EVENTS, contentValues2, "app_id = ?", new String[]{str6});
            } catch (SQLiteException e10) {
                c5326oM7605i5.mo7589j().f18224f.m7869c("Error resetting session-scoped event counts. appId", C5315m0.m7789m(str6), e10);
            }
        }
        Map map5 = Collections.EMPTY_MAP;
        if (zM7745r2 && zM7745r) {
            C5326o c5326oM7605i6 = m7605i();
            String str7 = this.f18343d;
            C20856m.m27424e(str7);
            C1199a c1199a10 = new C1199a();
            try {
                cursorQuery2 = c5326oM7605i6.m7845p().query("event_filters", new String[]{"audience_id", "data"}, "app_id=?", new String[]{str7}, null, null, null);
                try {
                    try {
                        if (cursorQuery2.moveToFirst()) {
                            while (true) {
                                try {
                                    C17182j1 c17182j1 = (C17182j1) ((C17182j1.a) C5301j4.m7770y(C17182j1.m21537y(), cursorQuery2.getBlob(i10))).m21725i();
                                    if (c17182j1.m21545G()) {
                                        int i16 = cursorQuery2.getInt(i11);
                                        List arrayList5 = (List) c1199a10.get(Integer.valueOf(i16));
                                        if (arrayList5 == null) {
                                            arrayList5 = new ArrayList();
                                            c1199a10.put(Integer.valueOf(i16), arrayList5);
                                        }
                                        arrayList5.add(c17182j1);
                                    }
                                } catch (IOException e11) {
                                    c5326oM7605i6.mo7589j().f18224f.m7869c("Failed to merge filter. appId", C5315m0.m7789m(str7), e11);
                                }
                                if (!cursorQuery2.moveToNext()) {
                                    break;
                                }
                                i10 = 1;
                                i11 = 0;
                            }
                            cursorQuery2.close();
                            map5 = c1199a10;
                        } else {
                            cursorQuery2.close();
                        }
                    } catch (SQLiteException e12) {
                        e = e12;
                        c5326oM7605i6.mo7589j().f18224f.m7869c("Database error querying filters. appId", C5315m0.m7789m(str7), e);
                        map5 = Collections.EMPTY_MAP;
                        if (cursorQuery2 != null) {
                            cursorQuery2.close();
                        }
                        Map map6 = map5;
                        c5326oM7605i = m7605i();
                        String str8 = this.f18343d;
                        c5326oM7605i.m7639m();
                        c5326oM7605i.mo7517g();
                        C20856m.m27424e(str8);
                        cursorQuery = c5326oM7605i.m7845p().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str8}, null, null, null);
                        try {
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    c1199a9 = new C1199a();
                                    while (true) {
                                        i15 = cursorQuery.getInt(0);
                                        try {
                                            c1199a9.put(Integer.valueOf(i15), (C17044Q1) ((C17044Q1.a) C5301j4.m7770y(C17044Q1.m21228F(), cursorQuery.getBlob(1))).m21725i());
                                        } catch (IOException e13) {
                                            c5326oM7605i.mo7589j().f18224f.m7870d("Failed to merge filter results. appId, audienceId, error", C5315m0.m7789m(str8), Integer.valueOf(i15), e13);
                                        }
                                        try {
                                            if (!cursorQuery.moveToNext()) {
                                                break;
                                            }
                                            z11 = z11;
                                            c5326oM7605i = c5326oM7605i;
                                        } catch (SQLiteException e14) {
                                            e = e14;
                                            c5326oM7605i.mo7589j().f18224f.m7869c("Database error querying filter results. appId", C5315m0.m7789m(str8), e);
                                            Map map7 = Collections.EMPTY_MAP;
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            map = map7;
                                        }
                                    }
                                    cursorQuery.close();
                                    map = c1199a9;
                                } else {
                                    Map map8 = Collections.EMPTY_MAP;
                                    cursorQuery.close();
                                    map = map8;
                                    z11 = z11;
                                }
                            } catch (SQLiteException e15) {
                                e = e15;
                                z11 = z11;
                                c5326oM7605i = c5326oM7605i;
                            }
                            if (!map.isEmpty()) {
                                HashSet<Integer> hashSet = new HashSet(map.keySet());
                                if (z11) {
                                    String str9 = this.f18343d;
                                    c5326oM7605i4 = m7605i();
                                    str5 = this.f18343d;
                                    c5326oM7605i4.m7639m();
                                    c5326oM7605i4.mo7517g();
                                    C20856m.m27424e(str5);
                                    c1199a7 = new C1199a();
                                    try {
                                        try {
                                            cursorRawQuery = c5326oM7605i4.m7845p().rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str5, str5});
                                            try {
                                                if (cursorRawQuery.moveToFirst()) {
                                                    do {
                                                        i14 = cursorRawQuery.getInt(0);
                                                        arrayList4 = (List) c1199a7.get(Integer.valueOf(i14));
                                                        if (arrayList4 == null) {
                                                            arrayList4 = new ArrayList();
                                                            c1199a7.put(Integer.valueOf(i14), arrayList4);
                                                        }
                                                        arrayList4.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                                    } while (cursorRawQuery.moveToNext());
                                                    cursorRawQuery.close();
                                                    map3 = c1199a7;
                                                } else {
                                                    Map map9 = Collections.EMPTY_MAP;
                                                    cursorRawQuery.close();
                                                    map3 = map9;
                                                }
                                            } catch (SQLiteException e16) {
                                                e = e16;
                                                c5326oM7605i4.mo7589j().f18224f.m7869c("Database error querying scoped filters. appId", C5315m0.m7789m(str5), e);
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
                                            r10 = 0;
                                            if (r10 != 0) {
                                                r10.close();
                                            }
                                            throw th;
                                        }
                                        C20856m.m27424e(str9);
                                        c1199a8 = new C1199a();
                                        if (!map.isEmpty()) {
                                            it10 = map.keySet().iterator();
                                            while (it10.hasNext()) {
                                                num = (Integer) it10.next();
                                                num.getClass();
                                                c17044q4 = (C17044Q1) map.get(num);
                                                list6 = (List) map3.get(num);
                                                if (list6 != null) {
                                                }
                                                map4 = map3;
                                                z17 = zM7745r;
                                                c1199a8.put(num, c17044q4);
                                                map3 = map4;
                                                it10 = it10;
                                                zM7745r = z17;
                                            }
                                        }
                                        z14 = zM7745r;
                                        map2 = c1199a8;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        r10 = hashSet;
                                    }
                                } else {
                                    z14 = zM7745r;
                                    map2 = map;
                                }
                                for (Integer num2 : hashSet) {
                                    num2.getClass();
                                    c17044q2 = (C17044Q1) map2.get(num2);
                                    bitSet = new BitSet();
                                    bitSet2 = new BitSet();
                                    c1199a6 = new C1199a();
                                    if (c17044q2 != null) {
                                        for (C16988I1 c16988i1 : c17044q2.m21236I()) {
                                            if (c16988i1.m20844A()) {
                                                Integer numValueOf3 = Integer.valueOf(c16988i1.m20845t());
                                                if (c16988i1.m20847z()) {
                                                    lValueOf = Long.valueOf(c16988i1.m20846w());
                                                } else {
                                                    lValueOf = null;
                                                }
                                                c1199a6.put(numValueOf3, lValueOf);
                                            }
                                            c17044q2 = c17044q2;
                                        }
                                    }
                                    c17044q3 = c17044q2;
                                    C1199a c1199a11 = new C1199a();
                                    if (c17044q3 != null) {
                                        it9 = c17044q3.m21238K().iterator();
                                        while (it9.hasNext()) {
                                            c17050r1 = (C17050R1) it9.next();
                                            if (!c17050r1.m21260B()) {
                                            }
                                            it9 = it9;
                                            map2 = map2;
                                        }
                                    }
                                    Map map11 = map2;
                                    if (c17044q3 != null) {
                                        i13 = 0;
                                        while (i13 < (c17044q3.m21235C() << 6)) {
                                            if (C5301j4.m7761Q((InterfaceC17296z3) c17044q3.m21239L(), i13)) {
                                                z16 = zM7745r2;
                                                mo7589j().f18220H.m7869c("Filter already evaluated. audience ID, filter ID", num2, Integer.valueOf(i13));
                                                bitSet2.set(i13);
                                                if (C5301j4.m7761Q((InterfaceC17296z3) c17044q3.m21237J(), i13)) {
                                                    bitSet.set(i13);
                                                }
                                                i13++;
                                                zM7745r2 = z16;
                                            } else {
                                                z16 = zM7745r2;
                                            }
                                            c1199a6.remove(Integer.valueOf(i13));
                                            i13++;
                                            zM7745r2 = z16;
                                        }
                                    }
                                    z15 = zM7745r2;
                                    C17044Q1 c17044q5 = (C17044Q1) map.get(num2);
                                    if (!z15) {
                                    }
                                    this.f18345f.put(num2, new C5367u4(this, this.f18343d, c17044q5, bitSet, bitSet2, c1199a6, c1199a11));
                                    zM7745r2 = z15;
                                    map2 = map11;
                                }
                            }
                            str2 = "Skipping failed audience ID";
                            if (!list.isEmpty()) {
                                c5248b = new C5248b(this);
                                c1199a4 = new C1199a();
                                it5 = list.iterator();
                                while (it5.hasNext()) {
                                    c16995j1 = (C16995J1) it5.next();
                                    c16995j1M7641a = c5248b.m7641a(c16995j1, this.f18343d);
                                    if (c16995j1M7641a != null) {
                                        c5326oM7605i3 = m7605i();
                                        str4 = this.f18343d;
                                        strM20864I = c16995j1M7641a.m20864I();
                                        c5123cM7836g0 = c5326oM7605i3.m7836g0(RadioStation.Relationship.EVENTS, str4, c16995j1.m20864I());
                                        if (c5123cM7836g0 == null) {
                                            c5326oM7605i3.mo7589j().f18227j.m7869c("Event aggregate wasn't created during raw event logging. appId, event", C5315m0.m7789m(str4), c5326oM7605i3.f18376a.f17832y.m7732c(strM20864I));
                                            c5123c = new C5123C(str4, c16995j1.m20864I(), 1L, 1L, 1L, c16995j1.m20863F(), 0L, null, null, null, null);
                                        } else {
                                            c5123c = new C5123C(c5123cM7836g0.f17414a, c5123cM7836g0.f17415b, c5123cM7836g0.f17416c + 1, c5123cM7836g0.f17417d + 1, c5123cM7836g0.f17418e + 1, c5123cM7836g0.f17419f, c5123cM7836g0.f17420g, c5123cM7836g0.f17421h, c5123cM7836g0.f17422i, c5123cM7836g0.f17423j, c5123cM7836g0.f17424k);
                                        }
                                        m7605i().m7813I(RadioStation.Relationship.EVENTS, c5123c);
                                        if (!z10) {
                                            strM20864I2 = c16995j1M7641a.m20864I();
                                            mapM7840k0 = (Map) c1199a4.get(strM20864I2);
                                            if (mapM7840k0 == null) {
                                                mapM7840k0 = m7605i().m7840k0(this.f18343d, strM20864I2);
                                                c1199a4.put(strM20864I2, mapM7840k0);
                                            }
                                            it6 = mapM7840k0.keySet().iterator();
                                            while (it6.hasNext()) {
                                                next3 = it6.next();
                                                iIntValue2 = next3.intValue();
                                                if (this.f18344e.contains(next3)) {
                                                    mo7589j().f18220H.m7867a(next3, "Skipping failed audience ID");
                                                } else {
                                                    it7 = mapM7840k0.get(next3).iterator();
                                                    zM7981h = true;
                                                    while (true) {
                                                        if (it7.hasNext()) {
                                                            c5123c2 = c5123c;
                                                            c1199a5 = c1199a4;
                                                            it8 = it6;
                                                            break;
                                                        }
                                                        C17182j1 next4 = it7.next();
                                                        c5379w4 = new C5379w4(this, this.f18343d, iIntValue2, next4);
                                                        Long l12 = this.f18346g;
                                                        c1199a5 = c1199a4;
                                                        Long l13 = this.f18347h;
                                                        iM21550x = next4.m21550x();
                                                        c5367u4 = (C5367u4) this.f18345f.get(next3);
                                                        if (c5367u4 == null) {
                                                            z13 = false;
                                                        } else {
                                                            z13 = c5367u4.f18382d.get(iM21550x);
                                                        }
                                                        it8 = it6;
                                                        c5123c2 = c5123c;
                                                        zM7981h = c5379w4.m7981h(l12, l13, c16995j1M7641a, c5123c.f17416c, c5123c2, z13);
                                                        if (zM7981h) {
                                                            this.f18344e.add(next3);
                                                            break;
                                                        }
                                                        m7956p(next3).m7966a(c5379w4);
                                                        c5123c = c5123c2;
                                                        c1199a4 = c1199a5;
                                                        it6 = it8;
                                                    }
                                                    if (!zM7981h) {
                                                        this.f18344e.add(next3);
                                                    }
                                                    c5123c = c5123c2;
                                                    c1199a4 = c1199a5;
                                                    it6 = it8;
                                                }
                                            }
                                        }
                                        it5 = it5;
                                        c5248b = c5248b;
                                    }
                                }
                            }
                            if (z10) {
                                return new ArrayList();
                            }
                            if (!list2.isEmpty()) {
                                c1199a3 = new C1199a();
                                it2 = list2.iterator();
                                while (it2.hasNext()) {
                                    C17064T1 c17064t1 = (C17064T1) it2.next();
                                    strM21304H = c17064t1.m21304H();
                                    mapM7842m0 = (Map) c1199a3.get(strM21304H);
                                    if (mapM7842m0 == null) {
                                        mapM7842m0 = m7605i().m7842m0(this.f18343d, strM21304H);
                                        c1199a3.put(strM21304H, mapM7842m0);
                                    }
                                    it3 = mapM7842m0.keySet().iterator();
                                    while (it3.hasNext()) {
                                        next = it3.next();
                                        int iIntValue3 = next.intValue();
                                        if (this.f18344e.contains(next)) {
                                            mo7589j().f18220H.m7867a(next, str2);
                                            break;
                                        }
                                        it4 = mapM7842m0.get(next).iterator();
                                        zM7651h = true;
                                        while (true) {
                                            if (it4.hasNext()) {
                                                c1199a3 = c1199a3;
                                                str2 = str2;
                                                it2 = it2;
                                                it3 = it3;
                                                break;
                                            }
                                            next2 = it4.next();
                                            if (mo7589j().m7793q(2)) {
                                                C5315m0 c5315m0Mo7589j = mo7589j();
                                                if (next2.m21593C()) {
                                                    numValueOf2 = Integer.valueOf(next2.m21595t());
                                                } else {
                                                    numValueOf2 = null;
                                                }
                                                c5315m0Mo7589j.f18220H.m7870d("Evaluating filter. audience, filter, property", next, numValueOf2, c5198r0.f17832y.m7735g(next2.m21597y()));
                                                C5315m0 c5315m0Mo7589j2 = mo7589j();
                                                C5301j4 c5301j4M7604h = m7604h();
                                                sbM2562c = C1491f.m2562c("\nproperty_filter {\n");
                                                if (next2.m21593C()) {
                                                    i12 = 0;
                                                    C5301j4.m7754E(0, Integer.valueOf(next2.m21595t()), "filter_id", sbM2562c);
                                                } else {
                                                    i12 = 0;
                                                }
                                                C5301j4.m7754E(i12, c5301j4M7604h.f18376a.f17832y.m7735g(next2.m21597y()), "property_name", sbM2562c);
                                                strM7751A = C5301j4.m7751A(next2.m21598z(), next2.m21591A(), next2.m21592B());
                                                if (strM7751A.isEmpty()) {
                                                    z12 = false;
                                                } else {
                                                    z12 = false;
                                                    C5301j4.m7754E(0, strM7751A, "filter_type", sbM2562c);
                                                }
                                                c5301j4M7604h.m7774L(sbM2562c, 1, next2.m21596v());
                                                sbM2562c.append("}\n");
                                                c5315m0Mo7589j2.f18220H.m7867a(sbM2562c.toString(), "Filter definition");
                                            } else {
                                                it2 = it2;
                                                it3 = it3;
                                                z12 = false;
                                            }
                                            if (next2.m21593C()) {
                                            }
                                            C5315m0 c5315m0Mo7589j3 = mo7589j();
                                            C5321n0 c5321n0M7789m = C5315m0.m7789m(this.f18343d);
                                            if (next2.m21593C()) {
                                                numValueOf = Integer.valueOf(next2.m21595t());
                                            } else {
                                                numValueOf = null;
                                            }
                                            c5315m0Mo7589j3.f18227j.m7869c("Invalid property filter ID. appId, id", c5321n0M7789m, String.valueOf(numValueOf));
                                            zM7651h = z12;
                                            break;
                                            if (!zM7651h) {
                                                this.f18344e.add(next);
                                            }
                                            c1199a3 = c1199a3;
                                            it2 = it2;
                                            it3 = it3;
                                            str2 = str2;
                                            m7956p(next).m7966a(c5254c);
                                            c1199a3 = c1199a3;
                                            it2 = it2;
                                            it3 = it3;
                                            str2 = str2;
                                        }
                                    }
                                }
                            }
                            arrayList = new ArrayList();
                            C1199a.c<Integer> cVar = (C1199a.c) this.f18345f.keySet();
                            cVar.removeAll(this.f18344e);
                            for (Integer num3 : cVar) {
                                int iIntValue4 = num3.intValue();
                                C5367u4 c5367u5 = (C5367u4) this.f18345f.get(num3);
                                C20856m.m27427h(c5367u5);
                                aVarM20826x = C16981H1.m20826x();
                                aVarM20826x.m21727k();
                                C16981H1.m20823u((C16981H1) aVarM20826x.f55330b, iIntValue4);
                                aVarM20826x.m21727k();
                                C16981H1.m20825w((C16981H1) aVarM20826x.f55330b, c5367u5.f18380b);
                                c17044q1 = c5367u5.f18381c;
                                if (c17044q1 != null) {
                                    aVarM20826x.m21727k();
                                    C16981H1.m20827y((C16981H1) aVarM20826x.f55330b, c17044q1);
                                }
                                aVarM21228F = C17044Q1.m21228F();
                                ArrayList arrayListM7752B = C5301j4.m7752B(c5367u5.f18382d);
                                aVarM21228F.m21727k();
                                C17044Q1.m21234y((C17044Q1) aVarM21228F.f55330b, arrayListM7752B);
                                ArrayList arrayListM7752B2 = C5301j4.m7752B(c5367u5.f18383e);
                                aVarM21228F.m21727k();
                                C17044Q1.m21227E((C17044Q1) aVarM21228F.f55330b, arrayListM7752B2);
                                c1199a = c5367u5.f18384f;
                                if (c1199a == null) {
                                    arrayList2 = null;
                                } else {
                                    arrayList2 = new ArrayList(c1199a.f3600c);
                                    for (Integer num4 : (C1199a.c) c1199a.keySet()) {
                                        iIntValue = num4.intValue();
                                        l11 = (Long) c1199a.get(num4);
                                        if (l11 != null) {
                                            C16988I1.a aVarM20842x = C16988I1.m20842x();
                                            aVarM20842x.m21727k();
                                            C16988I1.m20840u((C16988I1) aVarM20842x.f55330b, iIntValue);
                                            long jLongValue = l11.longValue();
                                            aVarM20842x.m21727k();
                                            C16988I1.m20841v((C16988I1) aVarM20842x.f55330b, jLongValue);
                                            arrayList2.add((C16988I1) aVarM20842x.m21725i());
                                        }
                                    }
                                }
                                if (arrayList2 != null) {
                                    aVarM21228F.m21727k();
                                    C17044Q1.m21232v((C17044Q1) aVarM21228F.f55330b, arrayList2);
                                }
                                c1199a2 = c5367u5.f18385g;
                                if (c1199a2 == null) {
                                    list3 = Collections.EMPTY_LIST;
                                } else {
                                    arrayList3 = new ArrayList(c1199a2.f3600c);
                                    it = ((C1199a.c) c1199a2.keySet()).iterator();
                                    while (true) {
                                        abstractC1207e = (AbstractC1207e) it;
                                        if (abstractC1207e.hasNext()) {
                                            break;
                                        }
                                        Integer num5 = (Integer) abstractC1207e.next();
                                        aVarM21257y = C17050R1.m21257y();
                                        int iIntValue5 = num5.intValue();
                                        aVarM21257y.m21727k();
                                        C17050R1.m21255v((C17050R1) aVarM21257y.f55330b, iIntValue5);
                                        list4 = (List) c1199a2.get(num5);
                                        if (list4 != null) {
                                            Collections.sort(list4);
                                            aVarM21257y.m21727k();
                                            C17050R1.m21256w((C17050R1) aVarM21257y.f55330b, list4);
                                        }
                                        arrayList3.add((C17050R1) aVarM21257y.m21725i());
                                    }
                                    list3 = arrayList3;
                                }
                                aVarM21228F.m21727k();
                                C17044Q1.m21225B((C17044Q1) aVarM21228F.f55330b, list3);
                                aVarM20826x.m21727k();
                                C16981H1.m20824v((C16981H1) aVarM20826x.f55330b, (C17044Q1) aVarM21228F.m21725i());
                                C16981H1 c16981h1 = (C16981H1) aVarM20826x.m21725i();
                                arrayList.add(c16981h1);
                                c5326oM7605i2 = m7605i();
                                str3 = this.f18343d;
                                C17044Q1 c17044q1M20829A = c16981h1.m20829A();
                                c5326oM7605i2.m7639m();
                                c5326oM7605i2.mo7517g();
                                C20856m.m27424e(str3);
                                C20856m.m27427h(c17044q1M20829A);
                                byte[] bArrM21248j = c17044q1M20829A.m21248j();
                                contentValues = new ContentValues();
                                contentValues.put("app_id", str3);
                                contentValues.put("audience_id", num3);
                                contentValues.put("current_results", bArrM21248j);
                                try {
                                    try {
                                        if (c5326oM7605i2.m7845p().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                            c5326oM7605i2.mo7589j().f18224f.m7867a(C5315m0.m7789m(str3), "Failed to insert filter results (got -1). appId");
                                        }
                                    } catch (SQLiteException e18) {
                                        e = e18;
                                        c5326oM7605i2.mo7589j().f18224f.m7869c("Error storing filter results. appId", C5315m0.m7789m(str3), e);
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
        c5326oM7605i = m7605i();
        String str10 = this.f18343d;
        c5326oM7605i.m7639m();
        c5326oM7605i.mo7517g();
        C20856m.m27424e(str10);
        try {
            cursorQuery = c5326oM7605i.m7845p().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str10}, null, null, null);
            if (cursorQuery.moveToFirst()) {
                Map map13 = Collections.EMPTY_MAP;
                cursorQuery.close();
                map = map13;
                z11 = z11;
            } else {
                c1199a9 = new C1199a();
                while (true) {
                    i15 = cursorQuery.getInt(0);
                    c1199a9.put(Integer.valueOf(i15), (C17044Q1) ((C17044Q1.a) C5301j4.m7770y(C17044Q1.m21228F(), cursorQuery.getBlob(1))).m21725i());
                    if (!cursorQuery.moveToNext()) {
                        break;
                        break;
                    }
                    z11 = z11;
                    c5326oM7605i = c5326oM7605i;
                }
                cursorQuery.close();
                map = c1199a9;
            }
        } catch (SQLiteException e21) {
            e = e21;
            z11 = z11;
            c5326oM7605i = c5326oM7605i;
            cursorQuery = null;
        } catch (Throwable th7) {
            th = th7;
            cursor = null;
        }
        if (!map.isEmpty()) {
            HashSet<Integer> hashSet2 = new HashSet(map.keySet());
            if (z11) {
                String str11 = this.f18343d;
                c5326oM7605i4 = m7605i();
                str5 = this.f18343d;
                c5326oM7605i4.m7639m();
                c5326oM7605i4.mo7517g();
                C20856m.m27424e(str5);
                c1199a7 = new C1199a();
                cursorRawQuery = c5326oM7605i4.m7845p().rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str5, str5});
                if (cursorRawQuery.moveToFirst()) {
                    Map map14 = Collections.EMPTY_MAP;
                    cursorRawQuery.close();
                    map3 = map14;
                } else {
                    do {
                        i14 = cursorRawQuery.getInt(0);
                        arrayList4 = (List) c1199a7.get(Integer.valueOf(i14));
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                            c1199a7.put(Integer.valueOf(i14), arrayList4);
                        }
                        arrayList4.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                    } while (cursorRawQuery.moveToNext());
                    cursorRawQuery.close();
                    map3 = c1199a7;
                }
                C20856m.m27424e(str11);
                c1199a8 = new C1199a();
                if (!map.isEmpty()) {
                    it10 = map.keySet().iterator();
                    while (it10.hasNext()) {
                        num = (Integer) it10.next();
                        num.getClass();
                        c17044q4 = (C17044Q1) map.get(num);
                        list6 = (List) map3.get(num);
                        if (list6 != null || list6.isEmpty()) {
                            map4 = map3;
                            z17 = zM7745r;
                            c1199a8.put(num, c17044q4);
                            map3 = map4;
                            it10 = it10;
                            zM7745r = z17;
                        } else {
                            Map map15 = map3;
                            List listM7771D = m7604h().m7771D((InterfaceC17296z3) c17044q4.m21237J(), list6);
                            if (listM7771D.isEmpty()) {
                                map3 = map15;
                            } else {
                                C17044Q1.a aVarM21720p = c17044q4.m21720p();
                                aVarM21720p.m21727k();
                                C17044Q1.m21233x((C17044Q1) aVarM21720p.f55330b);
                                aVarM21720p.m21727k();
                                C17044Q1.m21234y((C17044Q1) aVarM21720p.f55330b, listM7771D);
                                List listM7771D2 = m7604h().m7771D((InterfaceC17296z3) c17044q4.m21239L(), list6);
                                aVarM21720p.m21727k();
                                C17044Q1.m21226D((C17044Q1) aVarM21720p.f55330b);
                                aVarM21720p.m21727k();
                                C17044Q1.m21227E((C17044Q1) aVarM21720p.f55330b, listM7771D2);
                                ArrayList arrayList6 = new ArrayList();
                                Iterator it12 = c17044q4.m21236I().iterator();
                                while (it12.hasNext()) {
                                    Iterator it13 = it12;
                                    C16988I1 c16988i2 = (C16988I1) it12.next();
                                    boolean z18 = zM7745r;
                                    if (!list6.contains(Integer.valueOf(c16988i2.m20845t()))) {
                                        arrayList6.add(c16988i2);
                                    }
                                    it12 = it13;
                                    zM7745r = z18;
                                }
                                z17 = zM7745r;
                                aVarM21720p.m21727k();
                                C17044Q1.m21231u((C17044Q1) aVarM21720p.f55330b);
                                aVarM21720p.m21727k();
                                C17044Q1.m21232v((C17044Q1) aVarM21720p.f55330b, arrayList6);
                                ArrayList arrayList7 = new ArrayList();
                                for (C17050R1 c17050r2 : c17044q4.m21238K()) {
                                    if (!list6.contains(Integer.valueOf(c17050r2.m21263x()))) {
                                        arrayList7.add(c17050r2);
                                    }
                                }
                                aVarM21720p.m21727k();
                                C17044Q1.m21224A((C17044Q1) aVarM21720p.f55330b);
                                aVarM21720p.m21727k();
                                C17044Q1.m21225B((C17044Q1) aVarM21720p.f55330b, arrayList7);
                                c1199a8.put(num, (C17044Q1) aVarM21720p.m21725i());
                                map4 = map15;
                                map3 = map4;
                                it10 = it10;
                                zM7745r = z17;
                            }
                        }
                    }
                }
                z14 = zM7745r;
                map2 = c1199a8;
            } else {
                z14 = zM7745r;
                map2 = map;
            }
            while (r16.hasNext()) {
                num2.getClass();
                c17044q2 = (C17044Q1) map2.get(num2);
                bitSet = new BitSet();
                bitSet2 = new BitSet();
                c1199a6 = new C1199a();
                if (c17044q2 != null && c17044q2.m21240t() != 0) {
                    while (r3.hasNext()) {
                        if (c16988i1.m20844A()) {
                            Integer numValueOf4 = Integer.valueOf(c16988i1.m20845t());
                            if (c16988i1.m20847z()) {
                                lValueOf = Long.valueOf(c16988i1.m20846w());
                            } else {
                                lValueOf = null;
                            }
                            c1199a6.put(numValueOf4, lValueOf);
                        }
                        c17044q2 = c17044q2;
                    }
                }
                c17044q3 = c17044q2;
                C1199a c1199a12 = new C1199a();
                if (c17044q3 != null && c17044q3.m21242z() != 0) {
                    it9 = c17044q3.m21238K().iterator();
                    while (it9.hasNext()) {
                        c17050r1 = (C17050R1) it9.next();
                        if (!c17050r1.m21260B() && c17050r1.m21261t() > 0) {
                            c1199a12.put(Integer.valueOf(c17050r1.m21263x()), Long.valueOf(c17050r1.m21262u(c17050r1.m21261t() - 1)));
                        }
                        it9 = it9;
                        map2 = map2;
                    }
                }
                Map map16 = map2;
                if (c17044q3 != null) {
                    i13 = 0;
                    while (i13 < (c17044q3.m21235C() << 6)) {
                        if (C5301j4.m7761Q((InterfaceC17296z3) c17044q3.m21239L(), i13)) {
                            z16 = zM7745r2;
                            mo7589j().f18220H.m7869c("Filter already evaluated. audience ID, filter ID", num2, Integer.valueOf(i13));
                            bitSet2.set(i13);
                            if (C5301j4.m7761Q((InterfaceC17296z3) c17044q3.m21237J(), i13)) {
                                bitSet.set(i13);
                            }
                            i13++;
                            zM7745r2 = z16;
                        } else {
                            z16 = zM7745r2;
                        }
                        c1199a6.remove(Integer.valueOf(i13));
                        i13++;
                        zM7745r2 = z16;
                    }
                }
                z15 = zM7745r2;
                C17044Q1 c17044q6 = (C17044Q1) map.get(num2);
                if (!z15 && z14 && (list5 = (List) map12.get(num2)) != null && this.f18347h != null && this.f18346g != null) {
                    for (C17182j1 c17182j2 : list5) {
                        int iM21550x2 = c17182j2.m21550x();
                        Integer num6 = num2;
                        long jLongValue2 = this.f18347h.longValue() / 1000;
                        if (c17182j2.m21543E()) {
                            jLongValue2 = this.f18346g.longValue() / 1000;
                        }
                        if (c1199a6.containsKey(Integer.valueOf(iM21550x2))) {
                            c1199a6.put(Integer.valueOf(iM21550x2), Long.valueOf(jLongValue2));
                        }
                        if (c1199a12.containsKey(Integer.valueOf(iM21550x2))) {
                            c1199a12.put(Integer.valueOf(iM21550x2), Long.valueOf(jLongValue2));
                        }
                        num2 = num6;
                    }
                }
                this.f18345f.put(num2, new C5367u4(this, this.f18343d, c17044q6, bitSet, bitSet2, c1199a6, c1199a12));
                zM7745r2 = z15;
                map2 = map16;
            }
        }
        str2 = "Skipping failed audience ID";
        if (!list.isEmpty()) {
            c5248b = new C5248b(this);
            c1199a4 = new C1199a();
            it5 = list.iterator();
            while (it5.hasNext()) {
                c16995j1 = (C16995J1) it5.next();
                c16995j1M7641a = c5248b.m7641a(c16995j1, this.f18343d);
                if (c16995j1M7641a != null) {
                    c5326oM7605i3 = m7605i();
                    str4 = this.f18343d;
                    strM20864I = c16995j1M7641a.m20864I();
                    c5123cM7836g0 = c5326oM7605i3.m7836g0(RadioStation.Relationship.EVENTS, str4, c16995j1.m20864I());
                    if (c5123cM7836g0 == null) {
                        c5326oM7605i3.mo7589j().f18227j.m7869c("Event aggregate wasn't created during raw event logging. appId, event", C5315m0.m7789m(str4), c5326oM7605i3.f18376a.f17832y.m7732c(strM20864I));
                        c5123c = new C5123C(str4, c16995j1.m20864I(), 1L, 1L, 1L, c16995j1.m20863F(), 0L, null, null, null, null);
                    } else {
                        c5123c = new C5123C(c5123cM7836g0.f17414a, c5123cM7836g0.f17415b, c5123cM7836g0.f17416c + 1, c5123cM7836g0.f17417d + 1, c5123cM7836g0.f17418e + 1, c5123cM7836g0.f17419f, c5123cM7836g0.f17420g, c5123cM7836g0.f17421h, c5123cM7836g0.f17422i, c5123cM7836g0.f17423j, c5123cM7836g0.f17424k);
                    }
                    m7605i().m7813I(RadioStation.Relationship.EVENTS, c5123c);
                    if (!z10) {
                        strM20864I2 = c16995j1M7641a.m20864I();
                        mapM7840k0 = (Map) c1199a4.get(strM20864I2);
                        if (mapM7840k0 == null) {
                            mapM7840k0 = m7605i().m7840k0(this.f18343d, strM20864I2);
                            c1199a4.put(strM20864I2, mapM7840k0);
                        }
                        it6 = mapM7840k0.keySet().iterator();
                        while (it6.hasNext()) {
                            next3 = it6.next();
                            iIntValue2 = next3.intValue();
                            if (this.f18344e.contains(next3)) {
                                mo7589j().f18220H.m7867a(next3, "Skipping failed audience ID");
                            } else {
                                it7 = mapM7840k0.get(next3).iterator();
                                zM7981h = true;
                                while (true) {
                                    if (it7.hasNext()) {
                                        c5123c2 = c5123c;
                                        c1199a5 = c1199a4;
                                        it8 = it6;
                                        break;
                                    }
                                    C17182j1 next5 = it7.next();
                                    c5379w4 = new C5379w4(this, this.f18343d, iIntValue2, next5);
                                    Long l14 = this.f18346g;
                                    c1199a5 = c1199a4;
                                    Long l15 = this.f18347h;
                                    iM21550x = next5.m21550x();
                                    c5367u4 = (C5367u4) this.f18345f.get(next3);
                                    if (c5367u4 == null) {
                                        z13 = false;
                                    } else {
                                        z13 = c5367u4.f18382d.get(iM21550x);
                                    }
                                    it8 = it6;
                                    c5123c2 = c5123c;
                                    zM7981h = c5379w4.m7981h(l14, l15, c16995j1M7641a, c5123c.f17416c, c5123c2, z13);
                                    if (zM7981h) {
                                        this.f18344e.add(next3);
                                        break;
                                    }
                                    m7956p(next3).m7966a(c5379w4);
                                    c5123c = c5123c2;
                                    c1199a4 = c1199a5;
                                    it6 = it8;
                                }
                                if (!zM7981h) {
                                    this.f18344e.add(next3);
                                }
                                c5123c = c5123c2;
                                c1199a4 = c1199a5;
                                it6 = it8;
                            }
                        }
                    }
                    it5 = it5;
                    c5248b = c5248b;
                }
            }
        }
        if (z10) {
            return new ArrayList();
        }
        if (!list2.isEmpty()) {
            c1199a3 = new C1199a();
            it2 = list2.iterator();
            while (it2.hasNext()) {
                C17064T1 c17064t2 = (C17064T1) it2.next();
                strM21304H = c17064t2.m21304H();
                mapM7842m0 = (Map) c1199a3.get(strM21304H);
                if (mapM7842m0 == null) {
                    mapM7842m0 = m7605i().m7842m0(this.f18343d, strM21304H);
                    c1199a3.put(strM21304H, mapM7842m0);
                }
                it3 = mapM7842m0.keySet().iterator();
                while (it3.hasNext()) {
                    next = it3.next();
                    int iIntValue6 = next.intValue();
                    if (this.f18344e.contains(next)) {
                        mo7589j().f18220H.m7867a(next, str2);
                        break;
                        break;
                    }
                    it4 = mapM7842m0.get(next).iterator();
                    zM7651h = true;
                    while (true) {
                        if (it4.hasNext()) {
                            c1199a3 = c1199a3;
                            str2 = str2;
                            it2 = it2;
                            it3 = it3;
                            break;
                        }
                        next2 = it4.next();
                        if (mo7589j().m7793q(2)) {
                            C5315m0 c5315m0Mo7589j4 = mo7589j();
                            if (next2.m21593C()) {
                                numValueOf2 = Integer.valueOf(next2.m21595t());
                            } else {
                                numValueOf2 = null;
                            }
                            c5315m0Mo7589j4.f18220H.m7870d("Evaluating filter. audience, filter, property", next, numValueOf2, c5198r0.f17832y.m7735g(next2.m21597y()));
                            C5315m0 c5315m0Mo7589j5 = mo7589j();
                            C5301j4 c5301j4M7604h2 = m7604h();
                            sbM2562c = C1491f.m2562c("\nproperty_filter {\n");
                            if (next2.m21593C()) {
                                i12 = 0;
                                C5301j4.m7754E(0, Integer.valueOf(next2.m21595t()), "filter_id", sbM2562c);
                            } else {
                                i12 = 0;
                            }
                            C5301j4.m7754E(i12, c5301j4M7604h2.f18376a.f17832y.m7735g(next2.m21597y()), "property_name", sbM2562c);
                            strM7751A = C5301j4.m7751A(next2.m21598z(), next2.m21591A(), next2.m21592B());
                            if (strM7751A.isEmpty()) {
                                z12 = false;
                                C5301j4.m7754E(0, strM7751A, "filter_type", sbM2562c);
                            } else {
                                z12 = false;
                            }
                            c5301j4M7604h2.m7774L(sbM2562c, 1, next2.m21596v());
                            sbM2562c.append("}\n");
                            c5315m0Mo7589j5.f18220H.m7867a(sbM2562c.toString(), "Filter definition");
                        } else {
                            it2 = it2;
                            it3 = it3;
                            z12 = false;
                        }
                        if (next2.m21593C() || next2.m21595t() > 256) {
                            C5315m0 c5315m0Mo7589j6 = mo7589j();
                            C5321n0 c5321n0M7789m2 = C5315m0.m7789m(this.f18343d);
                            if (next2.m21593C()) {
                                numValueOf = Integer.valueOf(next2.m21595t());
                            } else {
                                numValueOf = null;
                            }
                            c5315m0Mo7589j6.f18227j.m7869c("Invalid property filter ID. appId, id", c5321n0M7789m2, String.valueOf(numValueOf));
                            zM7651h = z12;
                            break;
                        }
                        c5254c = new C5254c(this, this.f18343d, iIntValue6, next2);
                        Long l16 = this.f18346g;
                        Long l17 = this.f18347h;
                        int iM21595t = next2.m21595t();
                        C5367u4 c5367u6 = (C5367u4) this.f18345f.get(next);
                        zM7651h = c5254c.m7651h(l16, l17, c17064t2, c5367u6 == null ? z12 : c5367u6.f18382d.get(iM21595t));
                        if (!zM7651h) {
                            this.f18344e.add(next);
                            break;
                        }
                        m7956p(next).m7966a(c5254c);
                        c1199a3 = c1199a3;
                        it2 = it2;
                        it3 = it3;
                        str2 = str2;
                    }
                    if (!zM7651h) {
                        this.f18344e.add(next);
                    }
                    c1199a3 = c1199a3;
                    it2 = it2;
                    it3 = it3;
                    str2 = str2;
                }
            }
        }
        arrayList = new ArrayList();
        C1199a.c<Integer> cVar2 = (C1199a.c) this.f18345f.keySet();
        cVar2.removeAll(this.f18344e);
        while (r3.hasNext()) {
            int iIntValue7 = num3.intValue();
            C5367u4 c5367u7 = (C5367u4) this.f18345f.get(num3);
            C20856m.m27427h(c5367u7);
            aVarM20826x = C16981H1.m20826x();
            aVarM20826x.m21727k();
            C16981H1.m20823u((C16981H1) aVarM20826x.f55330b, iIntValue7);
            aVarM20826x.m21727k();
            C16981H1.m20825w((C16981H1) aVarM20826x.f55330b, c5367u7.f18380b);
            c17044q1 = c5367u7.f18381c;
            if (c17044q1 != null) {
                aVarM20826x.m21727k();
                C16981H1.m20827y((C16981H1) aVarM20826x.f55330b, c17044q1);
            }
            aVarM21228F = C17044Q1.m21228F();
            ArrayList arrayListM7752B3 = C5301j4.m7752B(c5367u7.f18382d);
            aVarM21228F.m21727k();
            C17044Q1.m21234y((C17044Q1) aVarM21228F.f55330b, arrayListM7752B3);
            ArrayList arrayListM7752B4 = C5301j4.m7752B(c5367u7.f18383e);
            aVarM21228F.m21727k();
            C17044Q1.m21227E((C17044Q1) aVarM21228F.f55330b, arrayListM7752B4);
            c1199a = c5367u7.f18384f;
            if (c1199a == null) {
                arrayList2 = null;
            } else {
                arrayList2 = new ArrayList(c1199a.f3600c);
                while (r10.hasNext()) {
                    iIntValue = num4.intValue();
                    l11 = (Long) c1199a.get(num4);
                    if (l11 != null) {
                        C16988I1.a aVarM20842x2 = C16988I1.m20842x();
                        aVarM20842x2.m21727k();
                        C16988I1.m20840u((C16988I1) aVarM20842x2.f55330b, iIntValue);
                        long jLongValue3 = l11.longValue();
                        aVarM20842x2.m21727k();
                        C16988I1.m20841v((C16988I1) aVarM20842x2.f55330b, jLongValue3);
                        arrayList2.add((C16988I1) aVarM20842x2.m21725i());
                    }
                }
            }
            if (arrayList2 != null) {
                aVarM21228F.m21727k();
                C17044Q1.m21232v((C17044Q1) aVarM21228F.f55330b, arrayList2);
            }
            c1199a2 = c5367u7.f18385g;
            if (c1199a2 == null) {
                list3 = Collections.EMPTY_LIST;
            } else {
                arrayList3 = new ArrayList(c1199a2.f3600c);
                it = ((C1199a.c) c1199a2.keySet()).iterator();
                while (true) {
                    abstractC1207e = (AbstractC1207e) it;
                    if (abstractC1207e.hasNext()) {
                        break;
                        break;
                    }
                    Integer num7 = (Integer) abstractC1207e.next();
                    aVarM21257y = C17050R1.m21257y();
                    int iIntValue8 = num7.intValue();
                    aVarM21257y.m21727k();
                    C17050R1.m21255v((C17050R1) aVarM21257y.f55330b, iIntValue8);
                    list4 = (List) c1199a2.get(num7);
                    if (list4 != null) {
                        Collections.sort(list4);
                        aVarM21257y.m21727k();
                        C17050R1.m21256w((C17050R1) aVarM21257y.f55330b, list4);
                    }
                    arrayList3.add((C17050R1) aVarM21257y.m21725i());
                }
                list3 = arrayList3;
            }
            aVarM21228F.m21727k();
            C17044Q1.m21225B((C17044Q1) aVarM21228F.f55330b, list3);
            aVarM20826x.m21727k();
            C16981H1.m20824v((C16981H1) aVarM20826x.f55330b, (C17044Q1) aVarM21228F.m21725i());
            C16981H1 c16981h2 = (C16981H1) aVarM20826x.m21725i();
            arrayList.add(c16981h2);
            c5326oM7605i2 = m7605i();
            str3 = this.f18343d;
            C17044Q1 c17044q1M20829A2 = c16981h2.m20829A();
            c5326oM7605i2.m7639m();
            c5326oM7605i2.mo7517g();
            C20856m.m27424e(str3);
            C20856m.m27427h(c17044q1M20829A2);
            byte[] bArrM21248j2 = c17044q1M20829A2.m21248j();
            contentValues = new ContentValues();
            contentValues.put("app_id", str3);
            contentValues.put("audience_id", num3);
            contentValues.put("current_results", bArrM21248j2);
            if (c5326oM7605i2.m7845p().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                c5326oM7605i2.mo7589j().f18224f.m7867a(C5315m0.m7789m(str3), "Failed to insert filter results (got -1). appId");
            }
        }
        return arrayList;
    }
}
