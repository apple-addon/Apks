package androidx.work.impl.utils;

import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.C19981l;
import p258M5.AbstractC3617E;
import p258M5.AbstractC3639r;
import p258M5.C3615C;
import p258M5.EnumC3631j;
import p279N5.C3848C;
import p279N5.C3870Z;
import p279N5.C3907u;
import p424U5.C6640a;
import p424U5.C6658s;
import p424U5.C6665z;
import p424U5.InterfaceC6617A;
import p424U5.InterfaceC6636U;
import p424U5.InterfaceC6641b;
import p424U5.InterfaceC6659t;

/* JADX INFO: renamed from: androidx.work.impl.utils.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9560d {
    static {
        AbstractC3639r.m5644b("EnqueueRunnable");
    }

    /* JADX INFO: renamed from: a */
    public static void m13949a(C3848C c3848c) {
        boolean z10;
        c3848c.getClass();
        HashSet hashSet = new HashSet();
        hashSet.addAll(c3848c.f13144f);
        HashSet hashSetM5942i1 = C3848C.m5942i1(c3848c);
        Iterator it = hashSet.iterator();
        while (true) {
            if (!it.hasNext()) {
                hashSet.removeAll(c3848c.f13144f);
                z10 = false;
                break;
            } else if (hashSetM5942i1.contains((String) it.next())) {
                z10 = true;
                break;
            }
        }
        if (z10) {
            throw new IllegalStateException("WorkContinuation has cycles (" + c3848c + ")");
        }
        C3870Z c3870z = c3848c.f13140b;
        WorkDatabase workDatabase = c3870z.f13175c;
        workDatabase.beginTransaction();
        try {
            C9561e.m13951a(workDatabase, c3870z.f13174b, c3848c);
            boolean zM13950b = m13950b(c3848c);
            workDatabase.setTransactionSuccessful();
            workDatabase.endTransaction();
            if (zM13950b) {
                C3907u.m5984b(c3870z.f13174b, c3870z.f13175c, c3870z.f13177e);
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
    /* JADX INFO: renamed from: b */
    public static boolean m13950b(C3848C c3848c) {
        boolean z10;
        boolean z11;
        boolean z12;
        WorkDatabase workDatabase;
        C6665z c6665z;
        boolean z13;
        boolean z14;
        UUID uuid;
        String[] strArr;
        int length;
        int i10;
        boolean z15;
        c3848c.getClass();
        boolean z16 = false;
        String[] strArr2 = (String[]) C3848C.m5942i1(c3848c).toArray(new String[0]);
        C3870Z c3870z = c3848c.f13140b;
        c3870z.f13174b.f34573d.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z17 = strArr2 != null && strArr2.length > 0;
        WorkDatabase workDatabase2 = c3870z.f13175c;
        if (z17) {
            int length2 = strArr2.length;
            int i11 = 0;
            z10 = false;
            z11 = false;
            z12 = true;
            while (true) {
                if (i11 < length2) {
                    C6665z c6665zMo8972i = workDatabase2.mo13940g().mo8972i(strArr2[i11]);
                    if (c6665zMo8972i == null) {
                        AbstractC3639r.m5643a().getClass();
                    } else {
                        C3615C.b bVar = c6665zMo8972i.f22453b;
                        z12 &= bVar == C3615C.b.SUCCEEDED;
                        if (bVar == C3615C.b.FAILED) {
                            z11 = true;
                        } else if (bVar == C3615C.b.CANCELLED) {
                            z10 = true;
                        }
                        i11++;
                    }
                }
                z15 = true;
                c3848c.f13146h = z15;
                return z16;
            }
        }
        z10 = false;
        z11 = false;
        z12 = true;
        String str = c3848c.f13141c;
        boolean zIsEmpty = TextUtils.isEmpty(str);
        if (zIsEmpty || z17) {
            workDatabase = workDatabase2;
            z16 = false;
            for (AbstractC3617E abstractC3617E : c3848c.f13143e) {
                c6665z = abstractC3617E.f12393b;
                if (z17 || z12) {
                    c6665z.f22465n = jCurrentTimeMillis;
                } else if (z11) {
                    c6665z.f22453b = C3615C.b.FAILED;
                } else if (z10) {
                    c6665z.f22453b = C3615C.b.CANCELLED;
                } else {
                    c6665z.f22453b = C3615C.b.BLOCKED;
                }
                z13 = z16;
                if (c6665z.f22453b == C3615C.b.ENQUEUED) {
                    z14 = true;
                } else {
                    z14 = z13;
                }
                boolean z18 = z14;
                workDatabase.mo13940g().mo8987x(C9561e.m13952b(c3870z.f13177e, c6665z));
                uuid = abstractC3617E.f12392a;
                if (z17) {
                    length = strArr2.length;
                    strArr = strArr2;
                    i10 = 0;
                    while (i10 < length) {
                        int i12 = i10;
                        String str2 = strArr[i12];
                        long j10 = jCurrentTimeMillis;
                        String string = uuid.toString();
                        C19981l.m26524f(string, "toString(...)");
                        workDatabase.mo13935b().mo9008c(new C6640a(string, str2));
                        i10 = i12 + 1;
                        c3870z = c3870z;
                        jCurrentTimeMillis = j10;
                    }
                } else {
                    strArr = strArr2;
                }
                C3870Z c3870z2 = c3870z;
                long j11 = jCurrentTimeMillis;
                InterfaceC6636U interfaceC6636UMo13941h = workDatabase.mo13941h();
                String string2 = uuid.toString();
                C19981l.m26524f(string2, "toString(...)");
                interfaceC6636UMo13941h.m8995d(string2, abstractC3617E.f12394c);
                if (!zIsEmpty) {
                    InterfaceC6659t interfaceC6659tMo13938e = workDatabase.mo13938e();
                    String string3 = uuid.toString();
                    C19981l.m26524f(string3, "toString(...)");
                    interfaceC6659tMo13938e.mo9017a(new C6658s(str, string3));
                }
                z16 = z18;
                strArr2 = strArr;
                c3870z = c3870z2;
                jCurrentTimeMillis = j11;
            }
            z15 = true;
        } else {
            List<C6665z.b> listMo8980q = workDatabase2.mo13940g().mo8980q(str);
            if (listMo8980q.isEmpty()) {
                workDatabase = workDatabase2;
            } else {
                EnumC3631j enumC3631j = EnumC3631j.APPEND;
                EnumC3631j enumC3631j2 = c3848c.f13142d;
                if (enumC3631j2 == enumC3631j || enumC3631j2 == EnumC3631j.APPEND_OR_REPLACE) {
                    InterfaceC6641b interfaceC6641bMo13935b = workDatabase2.mo13935b();
                    ArrayList arrayList = new ArrayList();
                    for (C6665z.b bVar2 : listMo8980q) {
                        WorkDatabase workDatabase3 = workDatabase2;
                        if (!interfaceC6641bMo13935b.mo9009d(bVar2.f22477a)) {
                            C3615C.b bVar3 = C3615C.b.SUCCEEDED;
                            C3615C.b bVar4 = bVar2.f22478b;
                            boolean z19 = (bVar4 == bVar3) & z12;
                            if (bVar4 == C3615C.b.FAILED) {
                                z11 = true;
                            } else if (bVar4 == C3615C.b.CANCELLED) {
                                z10 = true;
                            }
                            arrayList.add(bVar2.f22477a);
                            z12 = z19;
                        }
                        workDatabase2 = workDatabase3;
                        interfaceC6641bMo13935b = interfaceC6641bMo13935b;
                    }
                    workDatabase = workDatabase2;
                    List list = arrayList;
                    list = arrayList;
                    if (enumC3631j2 == EnumC3631j.APPEND_OR_REPLACE && (z10 || z11)) {
                        InterfaceC6617A interfaceC6617AMo13940g = workDatabase.mo13940g();
                        Iterator<C6665z.b> it = interfaceC6617AMo13940g.mo8980q(str).iterator();
                        while (it.hasNext()) {
                            interfaceC6617AMo13940g.mo8964a(it.next().f22477a);
                        }
                        z10 = false;
                        z11 = false;
                        list = Collections.EMPTY_LIST;
                    }
                    strArr2 = (String[]) list.toArray(strArr2);
                    z17 = strArr2.length > 0;
                } else {
                    if (enumC3631j2 == EnumC3631j.KEEP) {
                        Iterator<C6665z.b> it2 = listMo8980q.iterator();
                        while (it2.hasNext()) {
                            C3615C.b bVar5 = it2.next().f22478b;
                            if (bVar5 == C3615C.b.ENQUEUED || bVar5 == C3615C.b.RUNNING) {
                                z15 = true;
                                z16 = false;
                            }
                        }
                    }
                    workDatabase2.runInTransaction(new RunnableC9557a(workDatabase2, str, c3870z, 0));
                    InterfaceC6617A interfaceC6617AMo13940g2 = workDatabase2.mo13940g();
                    Iterator<C6665z.b> it3 = listMo8980q.iterator();
                    while (it3.hasNext()) {
                        interfaceC6617AMo13940g2.mo8964a(it3.next().f22477a);
                    }
                    workDatabase = workDatabase2;
                    z16 = true;
                    while (r6.hasNext()) {
                        c6665z = abstractC3617E.f12393b;
                        if (z17) {
                            c6665z.f22465n = jCurrentTimeMillis;
                        } else {
                            c6665z.f22465n = jCurrentTimeMillis;
                        }
                        z13 = z16;
                        if (c6665z.f22453b == C3615C.b.ENQUEUED) {
                            z14 = true;
                        } else {
                            z14 = z13;
                        }
                        boolean z110 = z14;
                        workDatabase.mo13940g().mo8987x(C9561e.m13952b(c3870z.f13177e, c6665z));
                        uuid = abstractC3617E.f12392a;
                        if (z17) {
                            length = strArr2.length;
                            strArr = strArr2;
                            i10 = 0;
                            while (i10 < length) {
                                int i13 = i10;
                                String str3 = strArr[i13];
                                long j12 = jCurrentTimeMillis;
                                String string4 = uuid.toString();
                                C19981l.m26524f(string4, "toString(...)");
                                workDatabase.mo13935b().mo9008c(new C6640a(string4, str3));
                                i10 = i13 + 1;
                                c3870z = c3870z;
                                jCurrentTimeMillis = j12;
                            }
                        } else {
                            strArr = strArr2;
                        }
                        C3870Z c3870z3 = c3870z;
                        long j13 = jCurrentTimeMillis;
                        InterfaceC6636U interfaceC6636UMo13941h2 = workDatabase.mo13941h();
                        String string5 = uuid.toString();
                        C19981l.m26524f(string5, "toString(...)");
                        interfaceC6636UMo13941h2.m8995d(string5, abstractC3617E.f12394c);
                        if (!zIsEmpty) {
                            InterfaceC6659t interfaceC6659tMo13938e2 = workDatabase.mo13938e();
                            String string6 = uuid.toString();
                            C19981l.m26524f(string6, "toString(...)");
                            interfaceC6659tMo13938e2.mo9017a(new C6658s(str, string6));
                        }
                        z16 = z110;
                        strArr2 = strArr;
                        c3870z = c3870z3;
                        jCurrentTimeMillis = j13;
                    }
                    z15 = true;
                }
            }
            z16 = false;
            while (r6.hasNext()) {
                c6665z = abstractC3617E.f12393b;
                if (z17) {
                    c6665z.f22465n = jCurrentTimeMillis;
                } else {
                    c6665z.f22465n = jCurrentTimeMillis;
                }
                z13 = z16;
                if (c6665z.f22453b == C3615C.b.ENQUEUED) {
                    z14 = true;
                } else {
                    z14 = z13;
                }
                boolean z111 = z14;
                workDatabase.mo13940g().mo8987x(C9561e.m13952b(c3870z.f13177e, c6665z));
                uuid = abstractC3617E.f12392a;
                if (z17) {
                    length = strArr2.length;
                    strArr = strArr2;
                    i10 = 0;
                    while (i10 < length) {
                        int i14 = i10;
                        String str4 = strArr[i14];
                        long j14 = jCurrentTimeMillis;
                        String string7 = uuid.toString();
                        C19981l.m26524f(string7, "toString(...)");
                        workDatabase.mo13935b().mo9008c(new C6640a(string7, str4));
                        i10 = i14 + 1;
                        c3870z = c3870z;
                        jCurrentTimeMillis = j14;
                    }
                } else {
                    strArr = strArr2;
                }
                C3870Z c3870z4 = c3870z;
                long j15 = jCurrentTimeMillis;
                InterfaceC6636U interfaceC6636UMo13941h3 = workDatabase.mo13941h();
                String string8 = uuid.toString();
                C19981l.m26524f(string8, "toString(...)");
                interfaceC6636UMo13941h3.m8995d(string8, abstractC3617E.f12394c);
                if (!zIsEmpty) {
                    InterfaceC6659t interfaceC6659tMo13938e3 = workDatabase.mo13938e();
                    String string9 = uuid.toString();
                    C19981l.m26524f(string9, "toString(...)");
                    interfaceC6659tMo13938e3.mo9017a(new C6658s(str, string9));
                }
                z16 = z111;
                strArr2 = strArr;
                c3870z = c3870z4;
                jCurrentTimeMillis = j15;
            }
            z15 = true;
        }
        c3848c.f13146h = z15;
        return z16;
    }
}
