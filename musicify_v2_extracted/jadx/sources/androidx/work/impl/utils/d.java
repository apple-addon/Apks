package androidx.work.impl.utils;

import M5.E;
import N5.C;
import N5.C1669u;
import N5.Z;
import U5.A;
import U5.C2427a;
import U5.C2444s;
import U5.InterfaceC2428b;
import U5.InterfaceC2445t;
import U5.U;
import U5.z;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    static {
        M5.r.b("EnqueueRunnable");
    }

    public static void a(C c10) {
        boolean z10;
        c10.getClass();
        HashSet hashSet = new HashSet();
        hashSet.addAll(c10.f12981f);
        HashSet hashSetI1 = C.i1(c10);
        Iterator it = hashSet.iterator();
        while (true) {
            if (!it.hasNext()) {
                hashSet.removeAll(c10.f12981f);
                z10 = false;
                break;
            } else if (hashSetI1.contains((String) it.next())) {
                z10 = true;
                break;
            }
        }
        if (z10) {
            throw new IllegalStateException("WorkContinuation has cycles (" + c10 + ")");
        }
        Z z11 = c10.f12977b;
        WorkDatabase workDatabase = z11.f13011c;
        workDatabase.beginTransaction();
        try {
            e.a(workDatabase, z11.f13010b, c10);
            boolean zB = b(c10);
            workDatabase.setTransactionSuccessful();
            workDatabase.endTransaction();
            if (zB) {
                C1669u.b(z11.f13010b, z11.f13011c, z11.f13013e);
            }
        } catch (Throwable th2) {
            workDatabase.endTransaction();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x018a  */
    /* JADX WARN: Code duplicated, block: B:101:0x018c  */
    /* JADX WARN: Code duplicated, block: B:104:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:106:0x01a9 A[LOOP:4: B:105:0x01a7->B:106:0x01a9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:108:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:111:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:128:0x01f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0152  */
    /* JADX WARN: Code duplicated, block: B:89:0x0161  */
    /* JADX WARN: Code duplicated, block: B:91:0x016b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:97:0x0180  */
    public static boolean b(C c10) {
        boolean z10;
        boolean z11;
        boolean z12;
        WorkDatabase workDatabase;
        z zVar;
        boolean z13;
        boolean z14;
        UUID uuid;
        String[] strArr;
        int length;
        int i10;
        boolean z15;
        c10.getClass();
        boolean z16 = false;
        String[] strArr2 = (String[]) C.i1(c10).toArray(new String[0]);
        Z z17 = c10.f12977b;
        z17.f13010b.f34053d.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z18 = strArr2 != null && strArr2.length > 0;
        WorkDatabase workDatabase2 = z17.f13011c;
        if (z18) {
            int length2 = strArr2.length;
            int i11 = 0;
            z10 = false;
            z11 = false;
            z12 = true;
            while (true) {
                if (i11 < length2) {
                    z zVarI = workDatabase2.g().i(strArr2[i11]);
                    if (zVarI == null) {
                        M5.r.a().getClass();
                    } else {
                        M5.C.b bVar = zVarI.f22170b;
                        z12 &= bVar == M5.C.b.SUCCEEDED;
                        if (bVar == M5.C.b.FAILED) {
                            z11 = true;
                        } else if (bVar == M5.C.b.CANCELLED) {
                            z10 = true;
                        }
                        i11++;
                    }
                }
                z15 = true;
                c10.f12983h = z15;
                return z16;
            }
        }
        z10 = false;
        z11 = false;
        z12 = true;
        String str = c10.f12978c;
        boolean zIsEmpty = TextUtils.isEmpty(str);
        if (zIsEmpty || z18) {
            workDatabase = workDatabase2;
            z16 = false;
            for (E e10 : c10.f12980e) {
                zVar = e10.f12241b;
                if (z18 || z12) {
                    zVar.f22181n = jCurrentTimeMillis;
                } else if (z11) {
                    zVar.f22170b = M5.C.b.FAILED;
                } else if (z10) {
                    zVar.f22170b = M5.C.b.CANCELLED;
                } else {
                    zVar.f22170b = M5.C.b.BLOCKED;
                }
                z13 = z16;
                if (zVar.f22170b == M5.C.b.ENQUEUED) {
                    z14 = true;
                } else {
                    z14 = z13;
                }
                boolean z19 = z14;
                workDatabase.g().x(e.b(z17.f13013e, zVar));
                uuid = e10.f12240a;
                if (z18) {
                    length = strArr2.length;
                    strArr = strArr2;
                    i10 = 0;
                    while (i10 < length) {
                        int i12 = i10;
                        String str2 = strArr[i12];
                        long j10 = jCurrentTimeMillis;
                        String string = uuid.toString();
                        kotlin.jvm.internal.l.f(string, "toString(...)");
                        workDatabase.b().c(new C2427a(string, str2));
                        i10 = i12 + 1;
                        z17 = z17;
                        jCurrentTimeMillis = j10;
                    }
                } else {
                    strArr = strArr2;
                }
                Z z20 = z17;
                long j11 = jCurrentTimeMillis;
                U uH = workDatabase.h();
                String string2 = uuid.toString();
                kotlin.jvm.internal.l.f(string2, "toString(...)");
                uH.d(string2, e10.f12242c);
                if (!zIsEmpty) {
                    InterfaceC2445t interfaceC2445tE = workDatabase.e();
                    String string3 = uuid.toString();
                    kotlin.jvm.internal.l.f(string3, "toString(...)");
                    interfaceC2445tE.a(new C2444s(str, string3));
                }
                z16 = z19;
                strArr2 = strArr;
                z17 = z20;
                jCurrentTimeMillis = j11;
            }
            z15 = true;
        } else {
            List<z.b> listQ = workDatabase2.g().q(str);
            if (listQ.isEmpty()) {
                workDatabase = workDatabase2;
            } else {
                M5.j jVar = M5.j.APPEND;
                M5.j jVar2 = c10.f12979d;
                if (jVar2 == jVar || jVar2 == M5.j.APPEND_OR_REPLACE) {
                    InterfaceC2428b interfaceC2428bB = workDatabase2.b();
                    ArrayList arrayList = new ArrayList();
                    for (z.b bVar2 : listQ) {
                        WorkDatabase workDatabase3 = workDatabase2;
                        if (!interfaceC2428bB.d(bVar2.f22192a)) {
                            M5.C.b bVar3 = M5.C.b.SUCCEEDED;
                            M5.C.b bVar4 = bVar2.f22193b;
                            boolean z21 = (bVar4 == bVar3) & z12;
                            if (bVar4 == M5.C.b.FAILED) {
                                z11 = true;
                            } else if (bVar4 == M5.C.b.CANCELLED) {
                                z10 = true;
                            }
                            arrayList.add(bVar2.f22192a);
                            z12 = z21;
                        }
                        workDatabase2 = workDatabase3;
                        interfaceC2428bB = interfaceC2428bB;
                    }
                    workDatabase = workDatabase2;
                    List list = arrayList;
                    list = arrayList;
                    if (jVar2 == M5.j.APPEND_OR_REPLACE && (z10 || z11)) {
                        A aG = workDatabase.g();
                        Iterator<z.b> it = aG.q(str).iterator();
                        while (it.hasNext()) {
                            aG.a(it.next().f22192a);
                        }
                        z10 = false;
                        z11 = false;
                        list = Collections.EMPTY_LIST;
                    }
                    strArr2 = (String[]) list.toArray(strArr2);
                    z18 = strArr2.length > 0;
                } else {
                    if (jVar2 == M5.j.KEEP) {
                        Iterator<z.b> it2 = listQ.iterator();
                        while (it2.hasNext()) {
                            M5.C.b bVar5 = it2.next().f22193b;
                            if (bVar5 == M5.C.b.ENQUEUED || bVar5 == M5.C.b.RUNNING) {
                                z15 = true;
                                z16 = false;
                            }
                        }
                    }
                    workDatabase2.runInTransaction(new a(workDatabase2, str, z17, 0));
                    A aG2 = workDatabase2.g();
                    Iterator<z.b> it3 = listQ.iterator();
                    while (it3.hasNext()) {
                        aG2.a(it3.next().f22192a);
                    }
                    workDatabase = workDatabase2;
                    z16 = true;
                    while (r6.hasNext()) {
                        zVar = e10.f12241b;
                        if (z18) {
                            zVar.f22181n = jCurrentTimeMillis;
                        } else {
                            zVar.f22181n = jCurrentTimeMillis;
                        }
                        z13 = z16;
                        if (zVar.f22170b == M5.C.b.ENQUEUED) {
                            z14 = true;
                        } else {
                            z14 = z13;
                        }
                        boolean z110 = z14;
                        workDatabase.g().x(e.b(z17.f13013e, zVar));
                        uuid = e10.f12240a;
                        if (z18) {
                            length = strArr2.length;
                            strArr = strArr2;
                            i10 = 0;
                            while (i10 < length) {
                                int i13 = i10;
                                String str3 = strArr[i13];
                                long j12 = jCurrentTimeMillis;
                                String string4 = uuid.toString();
                                kotlin.jvm.internal.l.f(string4, "toString(...)");
                                workDatabase.b().c(new C2427a(string4, str3));
                                i10 = i13 + 1;
                                z17 = z17;
                                jCurrentTimeMillis = j12;
                            }
                        } else {
                            strArr = strArr2;
                        }
                        Z z22 = z17;
                        long j13 = jCurrentTimeMillis;
                        U uH2 = workDatabase.h();
                        String string5 = uuid.toString();
                        kotlin.jvm.internal.l.f(string5, "toString(...)");
                        uH2.d(string5, e10.f12242c);
                        if (!zIsEmpty) {
                            InterfaceC2445t interfaceC2445tE2 = workDatabase.e();
                            String string6 = uuid.toString();
                            kotlin.jvm.internal.l.f(string6, "toString(...)");
                            interfaceC2445tE2.a(new C2444s(str, string6));
                        }
                        z16 = z110;
                        strArr2 = strArr;
                        z17 = z22;
                        jCurrentTimeMillis = j13;
                    }
                    z15 = true;
                }
            }
            z16 = false;
            while (r6.hasNext()) {
                zVar = e10.f12241b;
                if (z18) {
                    zVar.f22181n = jCurrentTimeMillis;
                } else {
                    zVar.f22181n = jCurrentTimeMillis;
                }
                z13 = z16;
                if (zVar.f22170b == M5.C.b.ENQUEUED) {
                    z14 = true;
                } else {
                    z14 = z13;
                }
                boolean z111 = z14;
                workDatabase.g().x(e.b(z17.f13013e, zVar));
                uuid = e10.f12240a;
                if (z18) {
                    length = strArr2.length;
                    strArr = strArr2;
                    i10 = 0;
                    while (i10 < length) {
                        int i14 = i10;
                        String str4 = strArr[i14];
                        long j14 = jCurrentTimeMillis;
                        String string7 = uuid.toString();
                        kotlin.jvm.internal.l.f(string7, "toString(...)");
                        workDatabase.b().c(new C2427a(string7, str4));
                        i10 = i14 + 1;
                        z17 = z17;
                        jCurrentTimeMillis = j14;
                    }
                } else {
                    strArr = strArr2;
                }
                Z z23 = z17;
                long j15 = jCurrentTimeMillis;
                U uH3 = workDatabase.h();
                String string8 = uuid.toString();
                kotlin.jvm.internal.l.f(string8, "toString(...)");
                uH3.d(string8, e10.f12242c);
                if (!zIsEmpty) {
                    InterfaceC2445t interfaceC2445tE3 = workDatabase.e();
                    String string9 = uuid.toString();
                    kotlin.jvm.internal.l.f(string9, "toString(...)");
                    interfaceC2445tE3.a(new C2444s(str, string9));
                }
                z16 = z111;
                strArr2 = strArr;
                z17 = z23;
                jCurrentTimeMillis = j15;
            }
            z15 = true;
        }
        c10.f12983h = z15;
        return z16;
    }
}
