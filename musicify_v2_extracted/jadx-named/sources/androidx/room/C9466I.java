package androidx.room;

import ai.C8541r;
import bi.C10056H;
import bi.C10087z;
import ci.C10366i;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p064Ck.C0721v0;
import p082Dg.C0865i;
import p129G.C1477b;
import p134G4.C1505A;
import p138G8.C1592m;
import p292Nj.C4050F;
import p292Nj.C4101g;
import p345Q9.C4767k;
import p388Sa.C5813r;
import p388Sa.C5814s;
import p615e5.C18238a;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: androidx.room.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9466I {

    /* JADX INFO: renamed from: l */
    public static final String[] f34135l = {"INSERT", "UPDATE", "DELETE"};

    /* JADX INFO: renamed from: a */
    public final AbstractC9504w f34136a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f34137b;

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f34138c;

    /* JADX INFO: renamed from: d */
    public final boolean f34139d;

    /* JADX INFO: renamed from: e */
    public final C9493l f34140e;

    /* JADX INFO: renamed from: g */
    public final String[] f34142g;

    /* JADX INFO: renamed from: h */
    public final C9497p f34143h;

    /* JADX INFO: renamed from: i */
    public final C0865i f34144i;

    /* JADX INFO: renamed from: j */
    public final AtomicBoolean f34145j = new AtomicBoolean(false);

    /* JADX INFO: renamed from: k */
    public InterfaceC21222a<Boolean> f34146k = new C0721v0(5);

    /* JADX INFO: renamed from: f */
    public final LinkedHashMap f34141f = new LinkedHashMap();

    /* JADX INFO: renamed from: androidx.room.I$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public C9466I(AbstractC9504w abstractC9504w, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, String[] strArr, boolean z10, C9493l c9493l) {
        String lowerCase;
        this.f34136a = abstractC9504w;
        this.f34137b = linkedHashMap;
        this.f34138c = linkedHashMap2;
        this.f34139d = z10;
        this.f34140e = c9493l;
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            String str = strArr[i10];
            Locale locale = Locale.ROOT;
            String lowerCase2 = str.toLowerCase(locale);
            C19981l.m26524f(lowerCase2, "toLowerCase(...)");
            this.f34141f.put(lowerCase2, Integer.valueOf(i10));
            String str2 = (String) this.f34137b.get(strArr[i10]);
            if (str2 != null) {
                lowerCase = str2.toLowerCase(locale);
                C19981l.m26524f(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr2[i10] = lowerCase2;
        }
        this.f34142g = strArr2;
        for (Map.Entry entry : this.f34137b.entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.ROOT;
            String lowerCase3 = str3.toLowerCase(locale2);
            C19981l.m26524f(lowerCase3, "toLowerCase(...)");
            if (this.f34141f.containsKey(lowerCase3)) {
                String lowerCase4 = ((String) entry.getKey()).toLowerCase(locale2);
                C19981l.m26524f(lowerCase4, "toLowerCase(...)");
                LinkedHashMap linkedHashMap3 = this.f34141f;
                linkedHashMap3.put(lowerCase4, C10056H.m14322q(lowerCase3, linkedHashMap3));
            }
        }
        this.f34143h = new C9497p(this.f34142g.length);
        this.f34144i = new C0865i(this.f34142g.length);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: a */
    public static final Object m13816a(C9466I c9466i, InterfaceC9500s interfaceC9500s, AbstractC18775c abstractC18775c) {
        C9467J c9467j;
        c9466i.getClass();
        if (abstractC18775c instanceof C9467J) {
            c9467j = (C9467J) abstractC18775c;
            int i10 = c9467j.f34150d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9467j.f34150d = i10 - Integer.MIN_VALUE;
            } else {
                c9467j = new C9467J(c9466i, abstractC18775c);
            }
        } else {
            c9467j = new C9467J(c9466i, abstractC18775c);
        }
        Object objMo13856c = c9467j.f34148b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c9467j.f34150d;
        if (i11 == 0) {
            C8541r.m11034b(objMo13856c);
            C4767k c4767k = new C4767k(2);
            c9467j.f34147a = interfaceC9500s;
            c9467j.f34150d = 1;
            objMo13856c = interfaceC9500s.mo13856c("SELECT * FROM room_table_modification_log WHERE invalidated = 1", c4767k, c9467j);
            if (objMo13856c != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Set set = (Set) c9467j.f34147a;
            C8541r.m11034b(objMo13856c);
            return set;
        }
        interfaceC9500s = (InterfaceC9500s) c9467j.f34147a;
        C8541r.m11034b(objMo13856c);
        Set set2 = (Set) objMo13856c;
        if (!set2.isEmpty()) {
            c9467j.f34147a = set2;
            c9467j.f34150d = 2;
            if (C9465H.m13815a(interfaceC9500s, "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1", c9467j) == enumC18475a) {
                return enumC18475a;
            }
        }
        return set2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: b */
    public static final Object m13817b(C9466I c9466i, AbstractC18775c abstractC18775c) throws Throwable {
        C9469L c9469l;
        C18238a closeBarrier;
        Throwable th2;
        C18238a c18238a;
        c9466i.getClass();
        if (abstractC18775c instanceof C9469L) {
            c9469l = (C9469L) abstractC18775c;
            int i10 = c9469l.f34171e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9469l.f34171e = i10 - Integer.MIN_VALUE;
            } else {
                c9469l = new C9469L(c9466i, abstractC18775c);
            }
        } else {
            c9469l = new C9469L(c9466i, abstractC18775c);
        }
        Object objUseConnection$room_runtime_release = c9469l.f34169c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c9469l.f34171e;
        if (i11 == 0) {
            C8541r.m11034b(objUseConnection$room_runtime_release);
            AbstractC9504w abstractC9504w = c9466i.f34136a;
            closeBarrier = abstractC9504w.getCloseBarrier();
            boolean zM24251a = closeBarrier.m24251a();
            C10087z c10087z = C10087z.f36821a;
            if (!zM24251a) {
                return c10087z;
            }
            try {
                if (!c9466i.f34145j.compareAndSet(true, false)) {
                    closeBarrier.m24252b();
                    return c10087z;
                }
                if (!c9466i.f34146k.invoke().booleanValue()) {
                    closeBarrier.m24252b();
                    return c10087z;
                }
                C9470M c9470m = new C9470M(c9466i, null);
                c9469l.f34167a = c9466i;
                c9469l.f34168b = closeBarrier;
                c9469l.f34171e = 1;
                objUseConnection$room_runtime_release = abstractC9504w.useConnection$room_runtime_release(false, c9470m, c9469l);
                if (objUseConnection$room_runtime_release == enumC18475a) {
                    return enumC18475a;
                }
            } catch (Throwable th3) {
                th2 = th3;
                c18238a = closeBarrier;
                c18238a.m24252b();
                throw th2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c18238a = c9469l.f34168b;
            C9466I c9466i2 = c9469l.f34167a;
            try {
                C8541r.m11034b(objUseConnection$room_runtime_release);
                closeBarrier = c18238a;
                c9466i = c9466i2;
            } catch (Throwable th4) {
                th2 = th4;
                c18238a.m24252b();
                throw th2;
            }
        }
        Set<? extends Integer> set = (Set) objUseConnection$room_runtime_release;
        if (!set.isEmpty()) {
            c9466i.f34144i.m1533h(set);
            c9466i.f34140e.invoke(set);
        }
        closeBarrier.m24252b();
        return set;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0091  */
    /* JADX WARN: Code duplicated, block: B:23:0x0097  */
    /* JADX WARN: Code duplicated, block: B:24:0x009a  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x007f, code lost:
    
        if (androidx.room.C9465H.m13815a(r1, r3, r4) == r5) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00df, code lost:
    
        if (androidx.room.C9465H.m13815a(r10, r3, r4) == r5) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00e1, code lost:
    
        return r5;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00df -> B:28:0x00e2). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m13818c(C9466I c9466i, InterfaceC9464G interfaceC9464G, int i10, AbstractC18775c abstractC18775c) {
        C9474O c9474o;
        String[] strArr;
        C9466I c9466i2;
        int i11;
        InterfaceC9500s interfaceC9500s;
        int i12;
        String str;
        String str2;
        boolean z10;
        C9466I c9466i3 = c9466i;
        InterfaceC9500s interfaceC9500s2 = interfaceC9464G;
        int i13 = i10;
        c9466i3.getClass();
        if (abstractC18775c instanceof C9474O) {
            c9474o = (C9474O) abstractC18775c;
            int i14 = c9474o.f34196k;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                c9474o.f34196k = i14 - Integer.MIN_VALUE;
            } else {
                c9474o = new C9474O(c9466i3, abstractC18775c);
            }
        } else {
            c9474o = new C9474O(c9466i3, abstractC18775c);
        }
        Object obj = c9474o.f34194h;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i15 = c9474o.f34196k;
        boolean z11 = true;
        if (i15 != 0) {
            if (i15 == 1) {
                int i16 = c9474o.f34191e;
                interfaceC9500s2 = c9474o.f34188b;
                C9466I c9466i4 = c9474o.f34187a;
                C8541r.m11034b(obj);
                i13 = i16;
                c9466i3 = c9466i4;
            } else {
                if (i15 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i11 = c9474o.f34193g;
                i12 = c9474o.f34192f;
                i13 = c9474o.f34191e;
                strArr = c9474o.f34190d;
                str = c9474o.f34189c;
                interfaceC9500s = c9474o.f34188b;
                c9466i2 = c9474o.f34187a;
                C8541r.m11034b(obj);
                z10 = true;
            }
            i12++;
            z11 = z10;
            if (i12 < i11) {
                return Unit.f64582a;
            }
            String str3 = strArr[i12];
            if (c9466i2.f34139d) {
                str2 = "TEMP";
            } else {
                str2 = "";
            }
            z10 = z11;
            StringBuilder sbM226b = C0087m.m226b("CREATE ", str2, " TRIGGER IF NOT EXISTS `", "room_table_modification_trigger_" + str + '_' + str3, "` AFTER ");
            C1505A.m2596c(sbM226b, str3, " ON `", str, "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = ");
            String strM2677b = C1592m.m2677b(i13, " AND invalidated = 0; END", sbM226b);
            c9474o.f34187a = c9466i2;
            c9474o.f34188b = interfaceC9500s;
            c9474o.f34189c = str;
            c9474o.f34190d = strArr;
            c9474o.f34191e = i13;
            c9474o.f34192f = i12;
            c9474o.f34193g = i11;
            c9474o.f34196k = 2;
        } else {
            C8541r.m11034b(obj);
            String str4 = "INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i13 + ", 0)";
            c9474o.f34187a = c9466i3;
            c9474o.f34188b = interfaceC9500s2;
            c9474o.f34191e = i13;
            c9474o.f34196k = 1;
        }
        String str5 = c9466i3.f34142g[i13];
        strArr = f34135l;
        c9466i2 = c9466i3;
        i11 = 3;
        interfaceC9500s = interfaceC9500s2;
        i12 = 0;
        str = str5;
        if (i12 < i11) {
            return Unit.f64582a;
        }
        String str6 = strArr[i12];
        if (c9466i2.f34139d) {
            str2 = "TEMP";
        } else {
            str2 = "";
        }
        z10 = z11;
        StringBuilder sbM226b2 = C0087m.m226b("CREATE ", str2, " TRIGGER IF NOT EXISTS `", "room_table_modification_trigger_" + str + '_' + str6, "` AFTER ");
        C1505A.m2596c(sbM226b2, str6, " ON `", str, "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = ");
        String strM2677b2 = C1592m.m2677b(i13, " AND invalidated = 0; END", sbM226b2);
        c9474o.f34187a = c9466i2;
        c9474o.f34188b = interfaceC9500s;
        c9474o.f34189c = str;
        c9474o.f34190d = strArr;
        c9474o.f34191e = i13;
        c9474o.f34192f = i12;
        c9474o.f34193g = i11;
        c9474o.f34196k = 2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0052  */
    /* JADX WARN: Code duplicated, block: B:18:0x0084 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0082 -> B:19:0x0085). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: d */
    public static final java.lang.Object m13819d(androidx.room.C9466I r8, androidx.room.InterfaceC9464G r9, int r10, gi.AbstractC18775c r11) {
        /*
            r8.getClass()
            boolean r0 = r11 instanceof androidx.room.C9475P
            if (r0 == 0) goto L16
            r0 = r11
            androidx.room.P r0 = (androidx.room.C9475P) r0
            int r1 = r0.f34204h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f34204h = r1
            goto L1b
        L16:
            androidx.room.P r0 = new androidx.room.P
            r0.<init>(r8, r11)
        L1b:
            java.lang.Object r11 = r0.f34202f
            fi.a r1 = fi.EnumC18475a.COROUTINE_SUSPENDED
            int r2 = r0.f34204h
            r3 = 1
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            int r8 = r0.f34201e
            int r9 = r0.f34200d
            java.lang.String[] r10 = r0.f34199c
            java.lang.String r2 = r0.f34198b
            androidx.room.s r4 = r0.f34197a
            ai.C8541r.m11034b(r11)
            r11 = r10
            r10 = r4
            goto L85
        L36:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3e:
            ai.C8541r.m11034b(r11)
            java.lang.String[] r8 = r8.f34142g
            r8 = r8[r10]
            java.lang.String[] r10 = androidx.room.C9466I.f34135l
            r11 = 0
            r2 = 3
            r7 = r2
            r2 = r8
            r8 = r7
            r7 = r10
            r10 = r9
            r9 = r11
            r11 = r7
        L50:
            if (r9 >= r8) goto L87
            r4 = r11[r9]
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "room_table_modification_trigger_"
            r5.<init>(r6)
            r5.append(r2)
            r6 = 95
            r5.append(r6)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            java.lang.String r5 = "DROP TRIGGER IF EXISTS `"
            r6 = 96
            java.lang.String r4 = p195J3.C2462J.m3878c(r6, r5, r4)
            r0.f34197a = r10
            r0.f34198b = r2
            r0.f34199c = r11
            r0.f34200d = r9
            r0.f34201e = r8
            r0.f34204h = r3
            java.lang.Object r4 = androidx.room.C9465H.m13815a(r10, r4, r0)
            if (r4 != r1) goto L85
            return r1
        L85:
            int r9 = r9 + r3
            goto L50
        L87:
            kotlin.Unit r8 = kotlin.Unit.f64582a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.C9466I.m13819d(androidx.room.I, androidx.room.G, int, gi.c):java.lang.Object");
    }

    /* JADX INFO: renamed from: e */
    public final void m13820e(C5813r onRefreshScheduled, C5814s onRefreshCompleted) {
        C19981l.m26525g(onRefreshScheduled, "onRefreshScheduled");
        C19981l.m26525g(onRefreshCompleted, "onRefreshCompleted");
        if (this.f34145j.compareAndSet(false, true)) {
            onRefreshScheduled.invoke();
            C4101g.m6221c(this.f34136a.getCoroutineScope(), new C4050F("Room Invalidation Tracker Refresh"), null, new C9473N(this, onRefreshCompleted, null), 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public final Object m13821f(AbstractC18775c abstractC18775c) throws Throwable {
        C9476Q c9476q;
        C18238a c18238a;
        if (abstractC18775c instanceof C9476Q) {
            c9476q = (C9476Q) abstractC18775c;
            int i10 = c9476q.f34208d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9476q.f34208d = i10 - Integer.MIN_VALUE;
            } else {
                c9476q = new C9476Q(this, abstractC18775c);
            }
        } else {
            c9476q = new C9476Q(this, abstractC18775c);
        }
        Object obj = c9476q.f34206b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c9476q.f34208d;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            AbstractC9504w abstractC9504w = this.f34136a;
            C18238a closeBarrier = abstractC9504w.getCloseBarrier();
            if (closeBarrier.m24251a()) {
                try {
                    C9480S c9480s = new C9480S(this, null);
                    c9476q.f34205a = closeBarrier;
                    c9476q.f34208d = 1;
                    if (abstractC9504w.useConnection$room_runtime_release(false, c9480s, c9476q) == enumC18475a) {
                        return enumC18475a;
                    }
                    c18238a = closeBarrier;
                    c18238a.m24252b();
                } catch (Throwable th2) {
                    th = th2;
                    c18238a = closeBarrier;
                    c18238a.m24252b();
                    throw th;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c18238a = c9476q.f34205a;
            try {
                C8541r.m11034b(obj);
                c18238a.m24252b();
            } catch (Throwable th3) {
                th = th3;
                c18238a.m24252b();
                throw th;
            }
        }
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: g */
    public final Pair<String[], int[]> m13822g(String[] names) {
        C19981l.m26525g(names, "names");
        C10366i c10366i = new C10366i();
        for (String str : names) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            C19981l.m26524f(lowerCase, "toLowerCase(...)");
            Set set = (Set) this.f34138c.get(lowerCase);
            if (set != null) {
                c10366i.addAll(set);
            } else {
                c10366i.add(str);
            }
        }
        String[] strArr = (String[]) C1477b.m2531e(c10366i).toArray(new String[0]);
        int length = strArr.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            String str2 = strArr[i10];
            LinkedHashMap linkedHashMap = this.f34141f;
            String lowerCase2 = str2.toLowerCase(Locale.ROOT);
            C19981l.m26524f(lowerCase2, "toLowerCase(...)");
            Integer num = (Integer) linkedHashMap.get(lowerCase2);
            if (num == null) {
                throw new IllegalArgumentException("There is no table with name ".concat(str2));
            }
            iArr[i10] = num.intValue();
        }
        return new Pair<>(strArr, iArr);
    }
}
