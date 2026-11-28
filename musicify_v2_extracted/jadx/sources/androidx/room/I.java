package androidx.room;

import Ck.v0;
import Nj.C1699g;
import Sa.C2144s;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I {
    public static final String[] l = {"INSERT", "UPDATE", "DELETE"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f33622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f33623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f33624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f33625d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C2978l f33626e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String[] f33628g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C2982p f33629h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Dg.i f33630i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AtomicBoolean f33631j = new AtomicBoolean(false);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p308oi.a<Boolean> f33632k = new v0(5);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f33627f = new LinkedHashMap();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public I(w wVar, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, String[] strArr, boolean z10, C2978l c2978l) {
        String lowerCase;
        this.f33622a = wVar;
        this.f33623b = linkedHashMap;
        this.f33624c = linkedHashMap2;
        this.f33625d = z10;
        this.f33626e = c2978l;
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            String str = strArr[i10];
            Locale locale = Locale.ROOT;
            String lowerCase2 = str.toLowerCase(locale);
            kotlin.jvm.internal.l.f(lowerCase2, "toLowerCase(...)");
            this.f33627f.put(lowerCase2, Integer.valueOf(i10));
            String str2 = (String) this.f33623b.get(strArr[i10]);
            if (str2 != null) {
                lowerCase = str2.toLowerCase(locale);
                kotlin.jvm.internal.l.f(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr2[i10] = lowerCase2;
        }
        this.f33628g = strArr2;
        for (Map.Entry entry : this.f33623b.entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.ROOT;
            String lowerCase3 = str3.toLowerCase(locale2);
            kotlin.jvm.internal.l.f(lowerCase3, "toLowerCase(...)");
            if (this.f33627f.containsKey(lowerCase3)) {
                String lowerCase4 = ((String) entry.getKey()).toLowerCase(locale2);
                kotlin.jvm.internal.l.f(lowerCase4, "toLowerCase(...)");
                LinkedHashMap linkedHashMap3 = this.f33627f;
                linkedHashMap3.put(lowerCase4, p042bi.H.q(lowerCase3, linkedHashMap3));
            }
        }
        this.f33629h = new C2982p(this.f33628g.length);
        this.f33630i = new Dg.i(this.f33628g.length);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(I i10, InterfaceC2984s interfaceC2984s, p150gi.c cVar) {
        J j10;
        i10.getClass();
        if (cVar instanceof J) {
            j10 = (J) cVar;
            int i11 = j10.f33636d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                j10.f33636d = i11 - Integer.MIN_VALUE;
            } else {
                j10 = new J(i10, cVar);
            }
        } else {
            j10 = new J(i10, cVar);
        }
        Object objC = j10.f33634b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i12 = j10.f33636d;
        if (i12 == 0) {
            p020ai.r.b(objC);
            Q9.k kVar = new Q9.k(2);
            j10.f33633a = interfaceC2984s;
            j10.f33636d = 1;
            objC = interfaceC2984s.c("SELECT * FROM room_table_modification_log WHERE invalidated = 1", kVar, j10);
            if (objC != aVar) {
            }
            return aVar;
        }
        if (i12 != 1) {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Set set = (Set) j10.f33633a;
            p020ai.r.b(objC);
            return set;
        }
        interfaceC2984s = (InterfaceC2984s) j10.f33633a;
        p020ai.r.b(objC);
        Set set2 = (Set) objC;
        if (!set2.isEmpty()) {
            j10.f33633a = set2;
            j10.f33636d = 2;
            if (H.a(interfaceC2984s, "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1", j10) == aVar) {
                return aVar;
            }
        }
        return set2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object b(I i10, p150gi.c cVar) throws Throwable {
        L l10;
        p095e5.a closeBarrier;
        Throwable th2;
        p095e5.a aVar;
        i10.getClass();
        if (cVar instanceof L) {
            l10 = (L) cVar;
            int i11 = l10.f33657e;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                l10.f33657e = i11 - Integer.MIN_VALUE;
            } else {
                l10 = new L(i10, cVar);
            }
        } else {
            l10 = new L(i10, cVar);
        }
        Object objUseConnection$room_runtime_release = l10.f33655c;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i12 = l10.f33657e;
        if (i12 == 0) {
            p020ai.r.b(objUseConnection$room_runtime_release);
            w wVar = i10.f33622a;
            closeBarrier = wVar.getCloseBarrier();
            boolean zA = closeBarrier.a();
            p042bi.z zVar = p042bi.z.f36260a;
            if (!zA) {
                return zVar;
            }
            try {
                if (!i10.f33631j.compareAndSet(true, false)) {
                    closeBarrier.b();
                    return zVar;
                }
                if (!i10.f33632k.invoke().booleanValue()) {
                    closeBarrier.b();
                    return zVar;
                }
                M m10 = new M(i10, null);
                l10.f33653a = i10;
                l10.f33654b = closeBarrier;
                l10.f33657e = 1;
                objUseConnection$room_runtime_release = wVar.useConnection$room_runtime_release(false, m10, l10);
                if (objUseConnection$room_runtime_release == aVar2) {
                    return aVar2;
                }
            } catch (Throwable th3) {
                th2 = th3;
                aVar = closeBarrier;
                aVar.b();
                throw th2;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = l10.f33654b;
            I i13 = l10.f33653a;
            try {
                p020ai.r.b(objUseConnection$room_runtime_release);
                closeBarrier = aVar;
                i10 = i13;
            } catch (Throwable th4) {
                th2 = th4;
                aVar.b();
                throw th2;
            }
        }
        Set<? extends Integer> set = (Set) objUseConnection$room_runtime_release;
        if (!set.isEmpty()) {
            i10.f33630i.h(set);
            i10.f33626e.invoke(set);
        }
        closeBarrier.b();
        return set;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0091  */
    /* JADX WARN: Code duplicated, block: B:23:0x0097  */
    /* JADX WARN: Code duplicated, block: B:24:0x009a  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x007f, code lost:
    
        if (androidx.room.H.a(r1, r3, r4) == r5) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00df, code lost:
    
        if (androidx.room.H.a(r10, r3, r4) == r5) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00e1, code lost:
    
        return r5;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00df -> B:28:0x00e2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(androidx.room.I r17, androidx.room.G r18, int r19, p150gi.c r20) {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.I.c(androidx.room.I, androidx.room.G, int, gi.c):java.lang.Object");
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
    public static final java.lang.Object d(androidx.room.I r8, androidx.room.G r9, int r10, p150gi.c r11) {
        /*
            r8.getClass()
            boolean r0 = r11 instanceof androidx.room.P
            if (r0 == 0) goto L16
            r0 = r11
            androidx.room.P r0 = (androidx.room.P) r0
            int r1 = r0.f33690h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f33690h = r1
            goto L1b
        L16:
            androidx.room.P r0 = new androidx.room.P
            r0.<init>(r8, r11)
        L1b:
            java.lang.Object r11 = r0.f33688f
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f33690h
            r3 = 1
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            int r8 = r0.f33687e
            int r9 = r0.f33686d
            java.lang.String[] r10 = r0.f33685c
            java.lang.String r2 = r0.f33684b
            androidx.room.s r4 = r0.f33683a
            p020ai.r.b(r11)
            r11 = r10
            r10 = r4
            goto L85
        L36:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3e:
            p020ai.r.b(r11)
            java.lang.String[] r8 = r8.f33628g
            r8 = r8[r10]
            java.lang.String[] r10 = androidx.room.I.l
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
            java.lang.String r4 = J3.J.c(r6, r5, r4)
            r0.f33683a = r10
            r0.f33684b = r2
            r0.f33685c = r11
            r0.f33686d = r9
            r0.f33687e = r8
            r0.f33690h = r3
            java.lang.Object r4 = androidx.room.H.a(r10, r4, r0)
            if (r4 != r1) goto L85
            return r1
        L85:
            int r9 = r9 + r3
            goto L50
        L87:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.I.d(androidx.room.I, androidx.room.G, int, gi.c):java.lang.Object");
    }

    public final void e(Sa.r onRefreshScheduled, C2144s onRefreshCompleted) {
        kotlin.jvm.internal.l.g(onRefreshScheduled, "onRefreshScheduled");
        kotlin.jvm.internal.l.g(onRefreshCompleted, "onRefreshCompleted");
        if (this.f33631j.compareAndSet(false, true)) {
            onRefreshScheduled.invoke();
            C1699g.c(this.f33622a.getCoroutineScope(), new Nj.F("Room Invalidation Tracker Refresh"), null, new N(this, onRefreshCompleted, null), 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(p150gi.c cVar) throws Throwable {
        Q q2;
        p095e5.a aVar;
        if (cVar instanceof Q) {
            q2 = (Q) cVar;
            int i10 = q2.f33694d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                q2.f33694d = i10 - Integer.MIN_VALUE;
            } else {
                q2 = new Q(this, cVar);
            }
        } else {
            q2 = new Q(this, cVar);
        }
        Object obj = q2.f33692b;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = q2.f33694d;
        if (i11 == 0) {
            p020ai.r.b(obj);
            w wVar = this.f33622a;
            p095e5.a closeBarrier = wVar.getCloseBarrier();
            if (closeBarrier.a()) {
                try {
                    S s10 = new S(this, null);
                    q2.f33691a = closeBarrier;
                    q2.f33694d = 1;
                    if (wVar.useConnection$room_runtime_release(false, s10, q2) == aVar2) {
                        return aVar2;
                    }
                    aVar = closeBarrier;
                    aVar.b();
                } catch (Throwable th2) {
                    th = th2;
                    aVar = closeBarrier;
                    aVar.b();
                    throw th;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = q2.f33691a;
            try {
                p020ai.r.b(obj);
                aVar.b();
            } catch (Throwable th3) {
                th = th3;
                aVar.b();
                throw th;
            }
        }
        return Unit.f62964a;
    }

    public final Pair<String[], int[]> g(String[] names) {
        kotlin.jvm.internal.l.g(names, "names");
        p064ci.i iVar = new p064ci.i();
        for (String str : names) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.l.f(lowerCase, "toLowerCase(...)");
            Set set = (Set) this.f33624c.get(lowerCase);
            if (set != null) {
                iVar.addAll(set);
            } else {
                iVar.add(str);
            }
        }
        String[] strArr = (String[]) G.b.e(iVar).toArray(new String[0]);
        int length = strArr.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            String str2 = strArr[i10];
            LinkedHashMap linkedHashMap = this.f33627f;
            String lowerCase2 = str2.toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.l.f(lowerCase2, "toLowerCase(...)");
            Integer num = (Integer) linkedHashMap.get(lowerCase2);
            if (num == null) {
                throw new IllegalArgumentException("There is no table with name ".concat(str2));
            }
            iArr[i10] = num.intValue();
        }
        return new Pair<>(strArr, iArr);
    }
}
