package Re;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import p206je.C5159f;
import p283ne.AbstractC5533h;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K2 extends AbstractC1932j0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ServiceConnectionC1955n3 f17446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public U f17447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Boolean f17448e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Q2 f17449f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final L3 f17450g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f17451h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C1900c3 f17452j;

    public K2(R0 r10) {
        super(r10);
        this.f17451h = new ArrayList();
        this.f17450g = new L3(r10.f17572H);
        this.f17446c = new ServiceConnectionC1955n3(this);
        this.f17449f = new Q2(this, r10);
        this.f17452j = new C1900c3(this, r10);
    }

    public final void A() {
        g();
        L3 l10 = this.f17450g;
        l10.f17474a.getClass();
        l10.f17475b = SystemClock.elapsedRealtime();
        this.f17449f.b(I.f17342X.a(null).longValue());
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:43)
        */
    public final Re.k4 B(
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r49v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */
    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        */

    @Override // Re.AbstractC1932j0
    public final boolean m() {
        return false;
    }

    public final void p(C1926i c1926i) {
        boolean zQ;
        g();
        n();
        C1907e0 c1907e0P = this.f18141a.p();
        c1907e0P.e();
        byte[] bArrY = o4.Y(c1926i);
        if (bArrY.length > 131072) {
            c1907e0P.j().f17992g.b("Conditional user property too long for local database. Sending directly to service");
            zQ = false;
        } else {
            zQ = c1907e0P.q(2, bArrY);
        }
        boolean z10 = zQ;
        t(new RunnableC1935j3(this, B(true), z10, new C1926i(c1926i), c1926i));
    }

    /* JADX WARN: Code duplicated, block: B:163:0x0292 A[Catch: all -> 0x0107, TRY_ENTER, TryCatch #27 {all -> 0x0107, blocks: (B:57:0x00f9, B:59:0x00fe, B:163:0x0292, B:165:0x0298, B:166:0x029b, B:173:0x02b9, B:181:0x02d1, B:76:0x0130, B:77:0x0133, B:75:0x012c, B:87:0x0149, B:89:0x015d, B:96:0x0174, B:97:0x017d, B:98:0x0180, B:94:0x016e, B:100:0x0183, B:102:0x0197, B:109:0x01ae, B:110:0x01b8, B:111:0x01bb, B:107:0x01a8, B:114:0x01bf, B:118:0x01d3, B:130:0x01f1, B:131:0x01fa, B:132:0x01fd, B:128:0x01eb, B:137:0x0206, B:138:0x0212, B:152:0x024d, B:154:0x0267, B:155:0x0272), top: B:263:0x00f9 }] */
    /* JADX WARN: Code duplicated, block: B:168:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:170:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:176:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:178:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:183:0x02df  */
    /* JADX WARN: Code duplicated, block: B:185:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:188:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:190:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:229:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:318:0x02e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:320:0x02e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:322:0x02e7 A[SYNTHETIC] */
    public final void q(U u9, p304oe.a aVar, k4 k4Var) throws Throwable {
        ArrayList arrayList;
        int i10;
        int i11;
        Cursor cursor;
        SQLiteDatabase sQLiteDatabase;
        Cursor cursor2;
        String str;
        String[] strArr;
        F fCreateFromParcel;
        C1926i c1926iCreateFromParcel;
        i4 i4VarCreateFromParcel;
        int size;
        long j10;
        long jElapsedRealtime;
        long j11;
        g();
        n();
        int i12 = 100;
        int i13 = 0;
        int i14 = 100;
        int i15 = 0;
        while (i15 < 1001 && i14 == i12) {
            ArrayList arrayList2 = new ArrayList();
            R0 r10 = this.f18141a;
            C1907e0 c1907e0P = r10.p();
            c1907e0P.g();
            if (c1907e0P.f17810d) {
                i10 = i12;
                i11 = i15;
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                if (c1907e0P.f18141a.f17583a.getDatabasePath("google_app_measurement_local.db").exists()) {
                    int i16 = 5;
                    int i17 = i13;
                    int i18 = 5;
                    while (true) {
                        if (i17 < i16) {
                            try {
                                SQLiteDatabase sQLiteDatabaseT = c1907e0P.t();
                                if (sQLiteDatabaseT == null) {
                                    try {
                                        try {
                                            c1907e0P.f17810d = true;
                                            if (sQLiteDatabaseT != null) {
                                                sQLiteDatabaseT.close();
                                            }
                                            i10 = i12;
                                            i11 = i15;
                                            arrayList = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            sQLiteDatabase = sQLiteDatabaseT;
                                            cursor = null;
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            if (sQLiteDatabase != null) {
                                                sQLiteDatabase.close();
                                            }
                                            throw th;
                                        }
                                    } catch (SQLiteDatabaseLockedException unused) {
                                        i10 = i12;
                                        sQLiteDatabase = sQLiteDatabaseT;
                                        cursor2 = null;
                                        SystemClock.sleep(i18);
                                        i18 += 20;
                                        if (cursor2 != null) {
                                            cursor2.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.close();
                                        }
                                        i17++;
                                        i15 = i15;
                                        i12 = i10;
                                        i13 = 0;
                                        i16 = 5;
                                    } catch (SQLiteFullException e10) {
                                        e = e10;
                                        i10 = i12;
                                        sQLiteDatabase = sQLiteDatabaseT;
                                        cursor2 = null;
                                        c1907e0P.j().f17991f.a(e, "Error reading entries from local database");
                                        c1907e0P.f17810d = true;
                                        if (cursor2 != null) {
                                            cursor2.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.close();
                                        }
                                        i17++;
                                        i15 = i15;
                                        i12 = i10;
                                        i13 = 0;
                                        i16 = 5;
                                    } catch (SQLiteException e11) {
                                        e = e11;
                                        i10 = i12;
                                        sQLiteDatabase = sQLiteDatabaseT;
                                        cursor2 = null;
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.endTransaction();
                                        }
                                        c1907e0P.j().f17991f.a(e, "Error reading entries from local database");
                                        c1907e0P.f17810d = true;
                                        if (cursor2 != null) {
                                            cursor2.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.close();
                                        }
                                        i17++;
                                        i15 = i15;
                                        i12 = i10;
                                        i13 = 0;
                                        i16 = 5;
                                    }
                                } else {
                                    sQLiteDatabaseT.beginTransaction();
                                    long jP = C1907e0.p(sQLiteDatabaseT);
                                    long j12 = -1;
                                    if (jP != -1) {
                                        i10 = i12;
                                        try {
                                            String[] strArr2 = new String[1];
                                            strArr2[i13] = String.valueOf(jP);
                                            str = "rowid<?";
                                            strArr = strArr2;
                                        } catch (SQLiteDatabaseLockedException unused2) {
                                            sQLiteDatabase = sQLiteDatabaseT;
                                            cursor2 = null;
                                            SystemClock.sleep(i18);
                                            i18 += 20;
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                            if (sQLiteDatabase != null) {
                                                sQLiteDatabase.close();
                                            }
                                            i17++;
                                            i15 = i15;
                                            i12 = i10;
                                            i13 = 0;
                                            i16 = 5;
                                        } catch (SQLiteFullException e12) {
                                            e = e12;
                                            sQLiteDatabase = sQLiteDatabaseT;
                                            cursor2 = null;
                                            c1907e0P.j().f17991f.a(e, "Error reading entries from local database");
                                            c1907e0P.f17810d = true;
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                            if (sQLiteDatabase != null) {
                                                sQLiteDatabase.close();
                                            }
                                            i17++;
                                            i15 = i15;
                                            i12 = i10;
                                            i13 = 0;
                                            i16 = 5;
                                        } catch (SQLiteException e13) {
                                            e = e13;
                                            sQLiteDatabase = sQLiteDatabaseT;
                                            cursor2 = null;
                                            if (sQLiteDatabase != null) {
                                                sQLiteDatabase.endTransaction();
                                            }
                                            c1907e0P.j().f17991f.a(e, "Error reading entries from local database");
                                            c1907e0P.f17810d = true;
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                            if (sQLiteDatabase != null) {
                                                sQLiteDatabase.close();
                                            }
                                            i17++;
                                            i15 = i15;
                                            i12 = i10;
                                            i13 = 0;
                                            i16 = 5;
                                        }
                                    } else {
                                        i10 = i12;
                                        str = null;
                                        strArr = null;
                                    }
                                    Cursor cursorQuery = sQLiteDatabaseT.query("messages", new String[]{"rowid", "type", "entry"}, str, strArr, null, null, "rowid asc", Integer.toString(i10));
                                    sQLiteDatabase = sQLiteDatabaseT;
                                    while (cursorQuery.moveToNext()) {
                                        try {
                                            try {
                                                j12 = cursorQuery.getLong(i13);
                                                try {
                                                    int i19 = cursorQuery.getInt(1);
                                                    i15 = i15;
                                                    try {
                                                        try {
                                                            byte[] blob = cursorQuery.getBlob(2);
                                                            if (i19 == 0) {
                                                                try {
                                                                    Parcel parcelObtain = Parcel.obtain();
                                                                    try {
                                                                        cursor2 = cursorQuery;
                                                                        try {
                                                                            try {
                                                                                parcelObtain.unmarshall(blob, 0, blob.length);
                                                                                parcelObtain.setDataPosition(0);
                                                                                G gCreateFromParcel = G.CREATOR.createFromParcel(parcelObtain);
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            parcelObtain.recycle();
                                                                                            if (gCreateFromParcel != null) {
                                                                                                arrayList.add(new C1917g0(gCreateFromParcel));
                                                                                            }
                                                                                        } catch (SQLiteFullException e14) {
                                                                                            e = e14;
                                                                                            c1907e0P.j().f17991f.a(e, "Error reading entries from local database");
                                                                                            c1907e0P.f17810d = true;
                                                                                            if (cursor2 != null) {
                                                                                                cursor2.close();
                                                                                            }
                                                                                            if (sQLiteDatabase != null) {
                                                                                                sQLiteDatabase.close();
                                                                                            }
                                                                                            i17++;
                                                                                            i15 = i15;
                                                                                            i12 = i10;
                                                                                            i13 = 0;
                                                                                            i16 = 5;
                                                                                        }
                                                                                    } catch (Throwable th3) {
                                                                                        th = th3;
                                                                                        cursor = cursor2;
                                                                                        if (cursor != null) {
                                                                                            cursor.close();
                                                                                        }
                                                                                        if (sQLiteDatabase != null) {
                                                                                            sQLiteDatabase.close();
                                                                                        }
                                                                                        throw th;
                                                                                    }
                                                                                } catch (SQLiteDatabaseLockedException unused3) {
                                                                                    SystemClock.sleep(i18);
                                                                                    i18 += 20;
                                                                                    if (cursor2 != null) {
                                                                                        cursor2.close();
                                                                                    }
                                                                                    if (sQLiteDatabase != null) {
                                                                                        sQLiteDatabase.close();
                                                                                    }
                                                                                    i17++;
                                                                                    i15 = i15;
                                                                                    i12 = i10;
                                                                                    i13 = 0;
                                                                                    i16 = 5;
                                                                                } catch (SQLiteException e15) {
                                                                                    e = e15;
                                                                                    if (sQLiteDatabase != null) {
                                                                                        sQLiteDatabase.endTransaction();
                                                                                    }
                                                                                    c1907e0P.j().f17991f.a(e, "Error reading entries from local database");
                                                                                    c1907e0P.f17810d = true;
                                                                                    if (cursor2 != null) {
                                                                                        cursor2.close();
                                                                                    }
                                                                                    if (sQLiteDatabase != null) {
                                                                                        sQLiteDatabase.close();
                                                                                    }
                                                                                    i17++;
                                                                                    i15 = i15;
                                                                                    i12 = i10;
                                                                                    i13 = 0;
                                                                                    i16 = 5;
                                                                                }
                                                                            } catch (oe.b.a unused4) {
                                                                                c1907e0P.j().f17991f.b("Failed to load event from local database");
                                                                                parcelObtain.recycle();
                                                                            }
                                                                        } catch (Throwable th4) {
                                                                            th = th4;
                                                                            parcelObtain.recycle();
                                                                            throw th;
                                                                        }
                                                                    } catch (oe.b.a unused5) {
                                                                        cursor2 = cursorQuery;
                                                                    } catch (Throwable th5) {
                                                                        th = th5;
                                                                    }
                                                                } catch (SQLiteFullException e16) {
                                                                    e = e16;
                                                                    cursor2 = cursorQuery;
                                                                }
                                                            } else {
                                                                cursor2 = cursorQuery;
                                                                if (i19 == 1) {
                                                                    Parcel parcelObtain2 = Parcel.obtain();
                                                                    try {
                                                                        try {
                                                                            parcelObtain2.unmarshall(blob, 0, blob.length);
                                                                            parcelObtain2.setDataPosition(0);
                                                                            i4VarCreateFromParcel = i4.CREATOR.createFromParcel(parcelObtain2);
                                                                            parcelObtain2.recycle();
                                                                        } catch (Throwable th6) {
                                                                            parcelObtain2.recycle();
                                                                            throw th6;
                                                                        }
                                                                    } catch (oe.b.a unused6) {
                                                                        c1907e0P.j().f17991f.b("Failed to load user property from local database");
                                                                        parcelObtain2.recycle();
                                                                        i4VarCreateFromParcel = null;
                                                                    }
                                                                    if (i4VarCreateFromParcel != null) {
                                                                        arrayList.add(new C1917g0(i4VarCreateFromParcel));
                                                                    }
                                                                } else {
                                                                    if (i19 == 2) {
                                                                        Parcel parcelObtain3 = Parcel.obtain();
                                                                        try {
                                                                            try {
                                                                                parcelObtain3.unmarshall(blob, 0, blob.length);
                                                                                parcelObtain3.setDataPosition(0);
                                                                                c1926iCreateFromParcel = C1926i.CREATOR.createFromParcel(parcelObtain3);
                                                                                parcelObtain3.recycle();
                                                                            } catch (oe.b.a unused7) {
                                                                                c1907e0P.j().f17991f.b("Failed to load conditional user property from local database");
                                                                                parcelObtain3.recycle();
                                                                                c1926iCreateFromParcel = null;
                                                                            }
                                                                            if (c1926iCreateFromParcel != null) {
                                                                                arrayList.add(new C1917g0(c1926iCreateFromParcel));
                                                                            }
                                                                        } catch (Throwable th7) {
                                                                            parcelObtain3.recycle();
                                                                            throw th7;
                                                                        }
                                                                    } else if (i19 == 4) {
                                                                        try {
                                                                            Parcel parcelObtain4 = Parcel.obtain();
                                                                            try {
                                                                                i13 = 0;
                                                                                try {
                                                                                    try {
                                                                                        parcelObtain4.unmarshall(blob, 0, blob.length);
                                                                                        parcelObtain4.setDataPosition(0);
                                                                                        fCreateFromParcel = F.CREATOR.createFromParcel(parcelObtain4);
                                                                                        try {
                                                                                            parcelObtain4.recycle();
                                                                                        } catch (SQLiteDatabaseLockedException unused8) {
                                                                                            SystemClock.sleep(i18);
                                                                                            i18 += 20;
                                                                                            if (cursor2 != null) {
                                                                                                cursor2.close();
                                                                                            }
                                                                                            if (sQLiteDatabase != null) {
                                                                                                sQLiteDatabase.close();
                                                                                            }
                                                                                            i17++;
                                                                                            i15 = i15;
                                                                                            i12 = i10;
                                                                                            i13 = 0;
                                                                                            i16 = 5;
                                                                                        } catch (SQLiteException e17) {
                                                                                            e = e17;
                                                                                            if (sQLiteDatabase != null && sQLiteDatabase.inTransaction()) {
                                                                                                sQLiteDatabase.endTransaction();
                                                                                            }
                                                                                            c1907e0P.j().f17991f.a(e, "Error reading entries from local database");
                                                                                            c1907e0P.f17810d = true;
                                                                                            if (cursor2 != null) {
                                                                                                cursor2.close();
                                                                                            }
                                                                                            if (sQLiteDatabase != null) {
                                                                                                sQLiteDatabase.close();
                                                                                            }
                                                                                            i17++;
                                                                                            i15 = i15;
                                                                                            i12 = i10;
                                                                                            i13 = 0;
                                                                                            i16 = 5;
                                                                                        }
                                                                                    } catch (oe.b.a unused9) {
                                                                                        c1907e0P.j().f17991f.b("Failed to load default event parameters from local database");
                                                                                        parcelObtain4.recycle();
                                                                                        fCreateFromParcel = null;
                                                                                    }
                                                                                } catch (Throwable th8) {
                                                                                    th = th8;
                                                                                    parcelObtain4.recycle();
                                                                                    throw th;
                                                                                }
                                                                            } catch (oe.b.a unused10) {
                                                                                i13 = 0;
                                                                            } catch (Throwable th9) {
                                                                                th = th9;
                                                                            }
                                                                            if (fCreateFromParcel != null) {
                                                                                arrayList.add(new C1917g0(fCreateFromParcel));
                                                                            }
                                                                        } catch (SQLiteFullException e18) {
                                                                            e = e18;
                                                                            c1907e0P.j().f17991f.a(e, "Error reading entries from local database");
                                                                            c1907e0P.f17810d = true;
                                                                            if (cursor2 != null) {
                                                                                cursor2.close();
                                                                            }
                                                                            if (sQLiteDatabase != null) {
                                                                                sQLiteDatabase.close();
                                                                            }
                                                                            i17++;
                                                                            i15 = i15;
                                                                            i12 = i10;
                                                                            i13 = 0;
                                                                            i16 = 5;
                                                                        }
                                                                    } else {
                                                                        i13 = 0;
                                                                        if (i19 == 3) {
                                                                            c1907e0P.j().f17994j.b("Skipping app launch break");
                                                                        } else {
                                                                            c1907e0P.j().f17991f.b("Unknown record type in local database");
                                                                        }
                                                                    }
                                                                    i15 = i15;
                                                                    cursorQuery = cursor2;
                                                                }
                                                            }
                                                            i13 = 0;
                                                            i15 = i15;
                                                            cursorQuery = cursor2;
                                                        } catch (SQLiteFullException e19) {
                                                            e = e19;
                                                            cursor2 = cursorQuery;
                                                        }
                                                    } catch (SQLiteDatabaseLockedException unused11) {
                                                        cursor2 = cursorQuery;
                                                    } catch (SQLiteException e20) {
                                                        e = e20;
                                                        cursor2 = cursorQuery;
                                                    }
                                                } catch (SQLiteDatabaseLockedException unused12) {
                                                    cursor2 = cursorQuery;
                                                    i15 = i15;
                                                } catch (SQLiteFullException e21) {
                                                    e = e21;
                                                    cursor2 = cursorQuery;
                                                    i15 = i15;
                                                } catch (SQLiteException e22) {
                                                    e = e22;
                                                    cursor2 = cursorQuery;
                                                    i15 = i15;
                                                }
                                            } catch (Throwable th10) {
                                                th = th10;
                                                cursor2 = cursorQuery;
                                            }
                                        } catch (SQLiteDatabaseLockedException unused13) {
                                            cursor2 = cursorQuery;
                                            i15 = i15;
                                        } catch (SQLiteFullException e23) {
                                            e = e23;
                                            cursor2 = cursorQuery;
                                            i15 = i15;
                                        } catch (SQLiteException e24) {
                                            e = e24;
                                            cursor2 = cursorQuery;
                                            i15 = i15;
                                        }
                                    }
                                    Cursor cursor3 = cursorQuery;
                                    i11 = i15;
                                    if (sQLiteDatabase.delete("messages", "rowid <= ?", new String[]{Long.toString(j12)}) < arrayList.size()) {
                                        c1907e0P.j().f17991f.b("Fewer entries removed from local database than expected");
                                    }
                                    sQLiteDatabase.setTransactionSuccessful();
                                    sQLiteDatabase.endTransaction();
                                    cursor3.close();
                                    sQLiteDatabase.close();
                                }
                            } catch (SQLiteDatabaseLockedException unused14) {
                                i10 = i12;
                                sQLiteDatabase = null;
                            } catch (SQLiteFullException e25) {
                                e = e25;
                                i10 = i12;
                                sQLiteDatabase = null;
                            } catch (SQLiteException e26) {
                                e = e26;
                                i10 = i12;
                                sQLiteDatabase = null;
                            } catch (Throwable th11) {
                                th = th11;
                                cursor = null;
                                sQLiteDatabase = null;
                            }
                        } else {
                            i10 = i12;
                            i11 = i15;
                            c1907e0P.j().f17994j.b("Failed to read events from database in reasonable time");
                            arrayList = null;
                        }
                        i17++;
                        i15 = i15;
                        i12 = i10;
                        i13 = 0;
                        i16 = 5;
                    }
                } else {
                    i10 = i12;
                    i11 = i15;
                }
            }
            if (arrayList != null) {
                arrayList2.addAll(arrayList);
                size = arrayList.size();
            } else {
                size = 0;
            }
            int i20 = i10;
            if (aVar != null && size < i20) {
                arrayList2.add(new C1917g0(aVar));
            }
            S<Boolean> s10 = I.f17335T0;
            C1931j c1931j = r10.f17595g;
            boolean zR = c1931j.r(null, s10);
            int size2 = arrayList2.size();
            int i21 = 0;
            while (i21 < size2) {
                int i22 = i21 + 1;
                p304oe.a aVar2 = ((C1917g0) arrayList2.get(i21)).f17840a;
                if (aVar2 instanceof G) {
                    p384se.a aVar3 = r10.f17572H;
                    if (zR) {
                        try {
                            aVar3.getClass();
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            try {
                                aVar3.getClass();
                                jElapsedRealtime = SystemClock.elapsedRealtime();
                                j10 = jCurrentTimeMillis;
                            } catch (RemoteException e27) {
                                e = e27;
                                j10 = jCurrentTimeMillis;
                                jElapsedRealtime = 0;
                                j11 = 0;
                                j().f17991f.a(e, "Failed to send event to the service");
                                if (zR) {
                                    C1937k0 c1937k0A = C1937k0.a(r10);
                                    aVar3.getClass();
                                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                                    aVar3.getClass();
                                    c1937k0A.b(j10, 13, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime), jCurrentTimeMillis2);
                                }
                                i21 = i22;
                            }
                        } catch (RemoteException e28) {
                            e = e28;
                            j10 = 0;
                        }
                    } else {
                        j10 = 0;
                        jElapsedRealtime = 0;
                    }
                    try {
                        u9.C2((G) aVar2, k4Var);
                        if (zR) {
                            j().f17987H.b("Logging telemetry for logEvent from database");
                            C1937k0 c1937k0A2 = C1937k0.a(r10);
                            aVar3.getClass();
                            long jCurrentTimeMillis3 = System.currentTimeMillis();
                            aVar3.getClass();
                            j11 = 0;
                            try {
                                c1937k0A2.b(j10, 0, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime), jCurrentTimeMillis3);
                            } catch (RemoteException e29) {
                                e = e29;
                                j().f17991f.a(e, "Failed to send event to the service");
                                if (zR && j10 != j11) {
                                    C1937k0 c1937k0A3 = C1937k0.a(r10);
                                    aVar3.getClass();
                                    long jCurrentTimeMillis4 = System.currentTimeMillis();
                                    aVar3.getClass();
                                    c1937k0A3.b(j10, 13, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime), jCurrentTimeMillis4);
                                }
                            }
                        }
                    } catch (RemoteException e30) {
                        e = e30;
                        j11 = 0;
                        j().f17991f.a(e, "Failed to send event to the service");
                        if (zR) {
                            C1937k0 c1937k0A4 = C1937k0.a(r10);
                            aVar3.getClass();
                            long jCurrentTimeMillis5 = System.currentTimeMillis();
                            aVar3.getClass();
                            c1937k0A4.b(j10, 13, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime), jCurrentTimeMillis5);
                        }
                        i21 = i22;
                    }
                } else if (aVar2 instanceof i4) {
                    try {
                        u9.M0((i4) aVar2, k4Var);
                    } catch (RemoteException e31) {
                        j().f17991f.a(e31, "Failed to send user property to the service");
                    }
                } else {
                    if (aVar2 instanceof C1926i) {
                        try {
                            u9.o2((C1926i) aVar2, k4Var);
                        } catch (RemoteException e32) {
                            j().f17991f.a(e32, "Failed to send conditional user property to the service");
                        }
                    } else if (c1931j.r(null, I.f17385m1) && (aVar2 instanceof F)) {
                        try {
                            u9.mo6C(k4Var, ((F) aVar2).b0());
                        } catch (RemoteException e33) {
                            j().f17991f.a(e33, "Failed to send default event parameters to the service");
                        }
                    } else {
                        j().f17991f.b("Discarding data. Unrecognized parcel type.");
                    }
                    i21 = i22;
                }
                i21 = i22;
            }
            i15 = i11 + 1;
            i14 = size;
            i12 = 100;
            i13 = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004b  */
    /* JADX WARN: Code duplicated, block: B:14:0x004e  */
    public final void r(Bundle bundle) {
        boolean z10;
        boolean zQ;
        g();
        n();
        F f10 = new F(bundle);
        R0 r10 = this.f18141a;
        if (r10.f17595g.r(null, I.f17385m1)) {
            C1907e0 c1907e0P = r10.p();
            c1907e0P.e();
            byte[] bArrY = o4.Y(f10);
            if (bArrY == null) {
                c1907e0P.j().f17992g.b("Null default event parameters; not writing to database");
            } else {
                if (bArrY.length > 131072) {
                    c1907e0P.j().f17992g.b("Default event parameters too long for local database. Sending directly to service");
                } else {
                    zQ = c1907e0P.q(4, bArrY);
                }
                if (zQ) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            zQ = false;
            if (zQ) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        t(new RunnableC1905d3(this, B(false), z10, f10, bundle));
    }

    public final void s(AtomicReference<String> atomicReference) {
        g();
        n();
        t(new Y2(this, atomicReference, B(false)));
    }

    public final void t(Runnable runnable) throws IllegalStateException {
        g();
        if (w()) {
            runnable.run();
            return;
        }
        ArrayList arrayList = this.f17451h;
        if (arrayList.size() >= 1000) {
            j().f17991f.b("Discarding data. Max runnable queue size reached");
            return;
        }
        arrayList.add(runnable);
        this.f17452j.b(DefaultLoadErrorHandlingPolicy.DEFAULT_TRACK_BLACKLIST_MS);
        u();
    }

    public final void u() {
        g();
        n();
        if (w()) {
            return;
        }
        if (y()) {
            ServiceConnectionC1955n3 serviceConnectionC1955n3 = this.f17446c;
            serviceConnectionC1955n3.f18016c.g();
            Context context = serviceConnectionC1955n3.f18016c.f18141a.f17583a;
            synchronized (serviceConnectionC1955n3) {
                try {
                    if (serviceConnectionC1955n3.f18014a) {
                        serviceConnectionC1955n3.f18016c.j().f17987H.b("Connection attempt already in progress");
                        return;
                    }
                    if (serviceConnectionC1955n3.f18015b != null && (serviceConnectionC1955n3.f18015b.b() || serviceConnectionC1955n3.f18015b.k())) {
                        serviceConnectionC1955n3.f18016c.j().f17987H.b("Already awaiting connection attempt");
                        return;
                    }
                    serviceConnectionC1955n3.f18015b = new C1922h0(context, Looper.getMainLooper(), AbstractC5533h.a(context), C5159f.f61155b, 93, serviceConnectionC1955n3, serviceConnectionC1955n3, null);
                    serviceConnectionC1955n3.f18016c.j().f17987H.b("Connecting to remote service");
                    serviceConnectionC1955n3.f18014a = true;
                    C5538m.h(serviceConnectionC1955n3.f18015b);
                    serviceConnectionC1955n3.f18015b.q();
                    return;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        if (this.f18141a.f17595g.u()) {
            return;
        }
        List<ResolveInfo> listQueryIntentServices = this.f18141a.f17583a.getPackageManager().queryIntentServices(new Intent().setClassName(this.f18141a.f17583a, "com.google.android.gms.measurement.AppMeasurementService"), com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            j().f17991f.b("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            return;
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        intent.setComponent(new ComponentName(this.f18141a.f17583a, "com.google.android.gms.measurement.AppMeasurementService"));
        ServiceConnectionC1955n3 serviceConnectionC1955n4 = this.f17446c;
        serviceConnectionC1955n4.f18016c.g();
        Context context2 = serviceConnectionC1955n4.f18016c.f18141a.f17583a;
        p364re.a aVarB = p364re.a.b();
        synchronized (serviceConnectionC1955n4) {
            try {
                if (serviceConnectionC1955n4.f18014a) {
                    serviceConnectionC1955n4.f18016c.j().f17987H.b("Connection attempt already in progress");
                    return;
                }
                serviceConnectionC1955n4.f18016c.j().f17987H.b("Using local app measurement service");
                serviceConnectionC1955n4.f18014a = true;
                aVarB.a(context2, intent, serviceConnectionC1955n4.f18016c.f17446c, 129);
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void v() {
        g();
        n();
        ServiceConnectionC1955n3 serviceConnectionC1955n3 = this.f17446c;
        if (serviceConnectionC1955n3.f18015b != null && (serviceConnectionC1955n3.f18015b.k() || serviceConnectionC1955n3.f18015b.b())) {
            serviceConnectionC1955n3.f18015b.j();
        }
        serviceConnectionC1955n3.f18015b = null;
        try {
            p364re.a.b().c(this.f18141a.f17583a, this.f17446c);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.f17447d = null;
    }

    public final boolean w() {
        g();
        n();
        return this.f17447d != null;
    }

    public final boolean x() {
        g();
        n();
        return !y() || e().n0() >= I.f17311H0.a(null).intValue();
    }

    public final boolean y() {
        boolean z10;
        g();
        n();
        if (this.f17448e == null) {
            g();
            n();
            C2001x0 c2001x0D = d();
            c2001x0D.g();
            boolean z11 = false;
            Boolean boolValueOf = !c2001x0D.q().contains("use_service") ? null : Boolean.valueOf(c2001x0D.q().getBoolean("use_service", false));
            boolean z12 = true;
            if (boolValueOf == null || !boolValueOf.booleanValue()) {
                C1892b0 c1892b0O = this.f18141a.o();
                c1892b0O.n();
                if (c1892b0O.f17723x == 1) {
                    z10 = true;
                } else {
                    j().f17987H.b("Checking service availability");
                    int iB = C5159f.f61155b.b(e().f18141a.f17583a, 12451000);
                    if (iB != 0) {
                        if (iB == 1) {
                            j().f17987H.b("Service missing");
                        } else if (iB != 2) {
                            if (iB == 3) {
                                j().f17994j.b("Service disabled");
                            } else if (iB == 9) {
                                j().f17994j.b("Service invalid");
                            } else if (iB != 18) {
                                j().f17994j.a(Integer.valueOf(iB), "Unexpected service status");
                            } else {
                                j().f17994j.b("Service updating");
                            }
                            z10 = false;
                            z12 = false;
                        } else {
                            j().f17997y.b("Service container out of date");
                            if (e().n0() >= 17443) {
                                z12 = boolValueOf == null;
                                z10 = false;
                            }
                        }
                        z10 = true;
                        z12 = false;
                    } else {
                        j().f17987H.b("Service available");
                    }
                    z10 = true;
                }
                if (z12 || !this.f18141a.f17595g.u()) {
                    z11 = z10;
                } else {
                    j().f17991f.b("No way to upload. Consider using the full version of Analytics");
                }
                if (z11) {
                    C2001x0 c2001x0D2 = d();
                    c2001x0D2.g();
                    SharedPreferences.Editor editorEdit = c2001x0D2.q().edit();
                    editorEdit.putBoolean("use_service", z12);
                    editorEdit.apply();
                }
            }
            this.f17448e = Boolean.valueOf(z12);
        }
        return this.f17448e.booleanValue();
    }

    public final void z() {
        g();
        C1947m0 c1947m0J = j();
        ArrayList arrayList = this.f17451h;
        c1947m0J.f17987H.a(Integer.valueOf(arrayList.size()), "Processing queued up service tasks");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                ((Runnable) it.next()).run();
            } catch (RuntimeException e10) {
                j().f17991f.a(e10, "Task exception while flushing queue");
            }
        }
        arrayList.clear();
        this.f17452j.a();
    }
}
