package p371Re;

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
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import je.C19516f;
import ne.AbstractC20846h;
import ne.C20856m;
import p799oe.AbstractC21206a;
import p799oe.C21207b;
import re.C22956a;
import se.C23187a;

/* JADX INFO: renamed from: Re.K2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5166K2 extends AbstractC5297j0 {

    /* JADX INFO: renamed from: c */
    public final ServiceConnectionC5324n3 f17670c;

    /* JADX INFO: renamed from: d */
    public InterfaceC5212U f17671d;

    /* JADX INFO: renamed from: e */
    public volatile Boolean f17672e;

    /* JADX INFO: renamed from: f */
    public final C5196Q2 f17673f;

    /* JADX INFO: renamed from: g */
    public final C5172L3 f17674g;

    /* JADX INFO: renamed from: h */
    public final ArrayList f17675h;

    /* JADX INFO: renamed from: j */
    public final C5258c3 f17676j;

    public C5166K2(C5198R0 c5198r0) {
        super(c5198r0);
        this.f17675h = new ArrayList();
        this.f17674g = new C5172L3(c5198r0.f17800H);
        this.f17670c = new ServiceConnectionC5324n3(this);
        this.f17673f = new C5196Q2(this, c5198r0);
        this.f17676j = new C5258c3(this, c5198r0);
    }

    /* JADX INFO: renamed from: A */
    public final void m7488A() {
        mo7517g();
        C5172L3 c5172l3 = this.f17674g;
        c5172l3.f17699a.getClass();
        c5172l3.f17700b = SystemClock.elapsedRealtime();
        this.f17673f.m7968b(C5153I.f17563X.m7600a(null).longValue());
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:43)
        */
    /* JADX INFO: renamed from: B */
    public final p371Re.C5307k4 m7489B(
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

    @Override // p371Re.AbstractC5297j0
    /* JADX INFO: renamed from: m */
    public final boolean mo7418m() {
        return false;
    }

    /* JADX INFO: renamed from: p */
    public final void m7490p(C5290i c5290i) {
        boolean zM7725q;
        mo7517g();
        m7749n();
        C5267e0 c5267e0M7595p = this.f18376a.m7595p();
        c5267e0M7595p.m7965e();
        byte[] bArrM7878Y = C5331o4.m7878Y(c5290i);
        if (bArrM7878Y.length > 131072) {
            c5267e0M7595p.mo7589j().f18225g.m7868b("Conditional user property too long for local database. Sending directly to service");
            zM7725q = false;
        } else {
            zM7725q = c5267e0M7595p.m7725q(2, bArrM7878Y);
        }
        boolean z10 = zM7725q;
        m7494t(new RunnableC5300j3(this, m7489B(true), z10, new C5290i(c5290i), c5290i));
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
    /* JADX INFO: renamed from: q */
    public final void m7491q(InterfaceC5212U interfaceC5212U, AbstractC21206a abstractC21206a, C5307k4 c5307k4) throws Throwable {
        ArrayList arrayList;
        int i10;
        int i11;
        Cursor cursor;
        SQLiteDatabase sQLiteDatabase;
        Cursor cursor2;
        String str;
        String[] strArr;
        C5138F c5138fCreateFromParcel;
        C5290i c5290iCreateFromParcel;
        C5295i4 c5295i4CreateFromParcel;
        int size;
        long j10;
        long jElapsedRealtime;
        long j11;
        mo7517g();
        m7749n();
        int i12 = 100;
        int i13 = 0;
        int i14 = 100;
        int i15 = 0;
        while (i15 < 1001 && i14 == i12) {
            ArrayList arrayList2 = new ArrayList();
            C5198R0 c5198r0 = this.f18376a;
            C5267e0 c5267e0M7595p = c5198r0.m7595p();
            c5267e0M7595p.mo7517g();
            if (c5267e0M7595p.f18041d) {
                i10 = i12;
                i11 = i15;
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                if (c5267e0M7595p.f18376a.f17811a.getDatabasePath("google_app_measurement_local.db").exists()) {
                    int i16 = 5;
                    int i17 = i13;
                    int i18 = 5;
                    while (true) {
                        if (i17 < i16) {
                            try {
                                SQLiteDatabase sQLiteDatabaseM7728t = c5267e0M7595p.m7728t();
                                if (sQLiteDatabaseM7728t == null) {
                                    try {
                                        try {
                                            c5267e0M7595p.f18041d = true;
                                            if (sQLiteDatabaseM7728t != null) {
                                                sQLiteDatabaseM7728t.close();
                                            }
                                            i10 = i12;
                                            i11 = i15;
                                            arrayList = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            sQLiteDatabase = sQLiteDatabaseM7728t;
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
                                        sQLiteDatabase = sQLiteDatabaseM7728t;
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
                                        sQLiteDatabase = sQLiteDatabaseM7728t;
                                        cursor2 = null;
                                        c5267e0M7595p.mo7589j().f18224f.m7867a(e, "Error reading entries from local database");
                                        c5267e0M7595p.f18041d = true;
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
                                        sQLiteDatabase = sQLiteDatabaseM7728t;
                                        cursor2 = null;
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.endTransaction();
                                        }
                                        c5267e0M7595p.mo7589j().f18224f.m7867a(e, "Error reading entries from local database");
                                        c5267e0M7595p.f18041d = true;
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
                                    sQLiteDatabaseM7728t.beginTransaction();
                                    long jM7724p = C5267e0.m7724p(sQLiteDatabaseM7728t);
                                    long j12 = -1;
                                    if (jM7724p != -1) {
                                        i10 = i12;
                                        try {
                                            String[] strArr2 = new String[1];
                                            strArr2[i13] = String.valueOf(jM7724p);
                                            str = "rowid<?";
                                            strArr = strArr2;
                                        } catch (SQLiteDatabaseLockedException unused2) {
                                            sQLiteDatabase = sQLiteDatabaseM7728t;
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
                                            sQLiteDatabase = sQLiteDatabaseM7728t;
                                            cursor2 = null;
                                            c5267e0M7595p.mo7589j().f18224f.m7867a(e, "Error reading entries from local database");
                                            c5267e0M7595p.f18041d = true;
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
                                            sQLiteDatabase = sQLiteDatabaseM7728t;
                                            cursor2 = null;
                                            if (sQLiteDatabase != null) {
                                                sQLiteDatabase.endTransaction();
                                            }
                                            c5267e0M7595p.mo7589j().f18224f.m7867a(e, "Error reading entries from local database");
                                            c5267e0M7595p.f18041d = true;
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
                                    Cursor cursorQuery = sQLiteDatabaseM7728t.query("messages", new String[]{"rowid", "type", "entry"}, str, strArr, null, null, "rowid asc", Integer.toString(i10));
                                    sQLiteDatabase = sQLiteDatabaseM7728t;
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
                                                                                C5143G c5143gCreateFromParcel = C5143G.CREATOR.createFromParcel(parcelObtain);
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            parcelObtain.recycle();
                                                                                            if (c5143gCreateFromParcel != null) {
                                                                                                arrayList.add(new C5279g0(c5143gCreateFromParcel));
                                                                                            }
                                                                                        } catch (SQLiteFullException e14) {
                                                                                            e = e14;
                                                                                            c5267e0M7595p.mo7589j().f18224f.m7867a(e, "Error reading entries from local database");
                                                                                            c5267e0M7595p.f18041d = true;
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
                                                                                    c5267e0M7595p.mo7589j().f18224f.m7867a(e, "Error reading entries from local database");
                                                                                    c5267e0M7595p.f18041d = true;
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
                                                                            } catch (C21207b.a unused4) {
                                                                                c5267e0M7595p.mo7589j().f18224f.m7868b("Failed to load event from local database");
                                                                                parcelObtain.recycle();
                                                                            }
                                                                        } catch (Throwable th4) {
                                                                            th = th4;
                                                                            parcelObtain.recycle();
                                                                            throw th;
                                                                        }
                                                                    } catch (C21207b.a unused5) {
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
                                                                            c5295i4CreateFromParcel = C5295i4.CREATOR.createFromParcel(parcelObtain2);
                                                                            parcelObtain2.recycle();
                                                                        } catch (Throwable th6) {
                                                                            parcelObtain2.recycle();
                                                                            throw th6;
                                                                        }
                                                                    } catch (C21207b.a unused6) {
                                                                        c5267e0M7595p.mo7589j().f18224f.m7868b("Failed to load user property from local database");
                                                                        parcelObtain2.recycle();
                                                                        c5295i4CreateFromParcel = null;
                                                                    }
                                                                    if (c5295i4CreateFromParcel != null) {
                                                                        arrayList.add(new C5279g0(c5295i4CreateFromParcel));
                                                                    }
                                                                } else {
                                                                    if (i19 == 2) {
                                                                        Parcel parcelObtain3 = Parcel.obtain();
                                                                        try {
                                                                            try {
                                                                                parcelObtain3.unmarshall(blob, 0, blob.length);
                                                                                parcelObtain3.setDataPosition(0);
                                                                                c5290iCreateFromParcel = C5290i.CREATOR.createFromParcel(parcelObtain3);
                                                                                parcelObtain3.recycle();
                                                                            } catch (C21207b.a unused7) {
                                                                                c5267e0M7595p.mo7589j().f18224f.m7868b("Failed to load conditional user property from local database");
                                                                                parcelObtain3.recycle();
                                                                                c5290iCreateFromParcel = null;
                                                                            }
                                                                            if (c5290iCreateFromParcel != null) {
                                                                                arrayList.add(new C5279g0(c5290iCreateFromParcel));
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
                                                                                        c5138fCreateFromParcel = C5138F.CREATOR.createFromParcel(parcelObtain4);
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
                                                                                            c5267e0M7595p.mo7589j().f18224f.m7867a(e, "Error reading entries from local database");
                                                                                            c5267e0M7595p.f18041d = true;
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
                                                                                    } catch (C21207b.a unused9) {
                                                                                        c5267e0M7595p.mo7589j().f18224f.m7868b("Failed to load default event parameters from local database");
                                                                                        parcelObtain4.recycle();
                                                                                        c5138fCreateFromParcel = null;
                                                                                    }
                                                                                } catch (Throwable th8) {
                                                                                    th = th8;
                                                                                    parcelObtain4.recycle();
                                                                                    throw th;
                                                                                }
                                                                            } catch (C21207b.a unused10) {
                                                                                i13 = 0;
                                                                            } catch (Throwable th9) {
                                                                                th = th9;
                                                                            }
                                                                            if (c5138fCreateFromParcel != null) {
                                                                                arrayList.add(new C5279g0(c5138fCreateFromParcel));
                                                                            }
                                                                        } catch (SQLiteFullException e18) {
                                                                            e = e18;
                                                                            c5267e0M7595p.mo7589j().f18224f.m7867a(e, "Error reading entries from local database");
                                                                            c5267e0M7595p.f18041d = true;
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
                                                                            c5267e0M7595p.mo7589j().f18227j.m7868b("Skipping app launch break");
                                                                        } else {
                                                                            c5267e0M7595p.mo7589j().f18224f.m7868b("Unknown record type in local database");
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
                                        c5267e0M7595p.mo7589j().f18224f.m7868b("Fewer entries removed from local database than expected");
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
                            c5267e0M7595p.mo7589j().f18227j.m7868b("Failed to read events from database in reasonable time");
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
            if (abstractC21206a != null && size < i20) {
                arrayList2.add(new C5279g0(abstractC21206a));
            }
            C5202S<Boolean> c5202s = C5153I.f17556T0;
            C5296j c5296j = c5198r0.f17823g;
            boolean zM7745r = c5296j.m7745r(null, c5202s);
            int size2 = arrayList2.size();
            int i21 = 0;
            while (i21 < size2) {
                int i22 = i21 + 1;
                AbstractC21206a abstractC21206a2 = ((C5279g0) arrayList2.get(i21)).f18071a;
                if (abstractC21206a2 instanceof C5143G) {
                    C23187a c23187a = c5198r0.f17800H;
                    if (zM7745r) {
                        try {
                            c23187a.getClass();
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            try {
                                c23187a.getClass();
                                jElapsedRealtime = SystemClock.elapsedRealtime();
                                j10 = jCurrentTimeMillis;
                            } catch (RemoteException e27) {
                                e = e27;
                                j10 = jCurrentTimeMillis;
                                jElapsedRealtime = 0;
                                j11 = 0;
                                mo7589j().f18224f.m7867a(e, "Failed to send event to the service");
                                if (zM7745r) {
                                    C5303k0 c5303k0M7787a = C5303k0.m7787a(c5198r0);
                                    c23187a.getClass();
                                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                                    c23187a.getClass();
                                    c5303k0M7787a.m7788b(j10, 13, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime), jCurrentTimeMillis2);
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
                        interfaceC5212U.mo7610C2((C5143G) abstractC21206a2, c5307k4);
                        if (zM7745r) {
                            mo7589j().f18220H.m7868b("Logging telemetry for logEvent from database");
                            C5303k0 c5303k0M7787a2 = C5303k0.m7787a(c5198r0);
                            c23187a.getClass();
                            long jCurrentTimeMillis3 = System.currentTimeMillis();
                            c23187a.getClass();
                            j11 = 0;
                            try {
                                c5303k0M7787a2.m7788b(j10, 0, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime), jCurrentTimeMillis3);
                            } catch (RemoteException e29) {
                                e = e29;
                                mo7589j().f18224f.m7867a(e, "Failed to send event to the service");
                                if (zM7745r && j10 != j11) {
                                    C5303k0 c5303k0M7787a3 = C5303k0.m7787a(c5198r0);
                                    c23187a.getClass();
                                    long jCurrentTimeMillis4 = System.currentTimeMillis();
                                    c23187a.getClass();
                                    c5303k0M7787a3.m7788b(j10, 13, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime), jCurrentTimeMillis4);
                                }
                            }
                        }
                    } catch (RemoteException e30) {
                        e = e30;
                        j11 = 0;
                        mo7589j().f18224f.m7867a(e, "Failed to send event to the service");
                        if (zM7745r) {
                            C5303k0 c5303k0M7787a4 = C5303k0.m7787a(c5198r0);
                            c23187a.getClass();
                            long jCurrentTimeMillis5 = System.currentTimeMillis();
                            c23187a.getClass();
                            c5303k0M7787a4.m7788b(j10, 13, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime), jCurrentTimeMillis5);
                        }
                        i21 = i22;
                    }
                } else if (abstractC21206a2 instanceof C5295i4) {
                    try {
                        interfaceC5212U.mo7619M0((C5295i4) abstractC21206a2, c5307k4);
                    } catch (RemoteException e31) {
                        mo7589j().f18224f.m7867a(e31, "Failed to send user property to the service");
                    }
                } else {
                    if (abstractC21206a2 instanceof C5290i) {
                        try {
                            interfaceC5212U.mo7626o2((C5290i) abstractC21206a2, c5307k4);
                        } catch (RemoteException e32) {
                            mo7589j().f18224f.m7867a(e32, "Failed to send conditional user property to the service");
                        }
                    } else if (c5296j.m7745r(null, C5153I.f17607m1) && (abstractC21206a2 instanceof C5138F)) {
                        try {
                            interfaceC5212U.mo7609C(c5307k4, ((C5138F) abstractC21206a2).m7426b0());
                        } catch (RemoteException e33) {
                            mo7589j().f18224f.m7867a(e33, "Failed to send default event parameters to the service");
                        }
                    } else {
                        mo7589j().f18224f.m7868b("Discarding data. Unrecognized parcel type.");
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
    /* JADX INFO: renamed from: r */
    public final void m7492r(Bundle bundle) {
        boolean z10;
        boolean zM7725q;
        mo7517g();
        m7749n();
        C5138F c5138f = new C5138F(bundle);
        C5198R0 c5198r0 = this.f18376a;
        if (c5198r0.f17823g.m7745r(null, C5153I.f17607m1)) {
            C5267e0 c5267e0M7595p = c5198r0.m7595p();
            c5267e0M7595p.m7965e();
            byte[] bArrM7878Y = C5331o4.m7878Y(c5138f);
            if (bArrM7878Y == null) {
                c5267e0M7595p.mo7589j().f18225g.m7868b("Null default event parameters; not writing to database");
            } else {
                if (bArrM7878Y.length > 131072) {
                    c5267e0M7595p.mo7589j().f18225g.m7868b("Default event parameters too long for local database. Sending directly to service");
                } else {
                    zM7725q = c5267e0M7595p.m7725q(4, bArrM7878Y);
                }
                if (zM7725q) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            zM7725q = false;
            if (zM7725q) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        m7494t(new RunnableC5264d3(this, m7489B(false), z10, c5138f, bundle));
    }

    /* JADX INFO: renamed from: s */
    public final void m7493s(AtomicReference<String> atomicReference) {
        mo7517g();
        m7749n();
        m7494t(new RunnableC5235Y2(this, atomicReference, m7489B(false)));
    }

    /* JADX INFO: renamed from: t */
    public final void m7494t(Runnable runnable) throws IllegalStateException {
        mo7517g();
        if (m7497w()) {
            runnable.run();
            return;
        }
        ArrayList arrayList = this.f17675h;
        if (arrayList.size() >= 1000) {
            mo7589j().f18224f.m7868b("Discarding data. Max runnable queue size reached");
            return;
        }
        arrayList.add(runnable);
        this.f17676j.m7968b(DefaultLoadErrorHandlingPolicy.DEFAULT_TRACK_BLACKLIST_MS);
        m7495u();
    }

    /* JADX INFO: renamed from: u */
    public final void m7495u() {
        mo7517g();
        m7749n();
        if (m7497w()) {
            return;
        }
        if (m7499y()) {
            ServiceConnectionC5324n3 serviceConnectionC5324n3 = this.f17670c;
            serviceConnectionC5324n3.f18250c.mo7517g();
            Context context = serviceConnectionC5324n3.f18250c.f18376a.f17811a;
            synchronized (serviceConnectionC5324n3) {
                try {
                    if (serviceConnectionC5324n3.f18248a) {
                        serviceConnectionC5324n3.f18250c.mo7589j().f18220H.m7868b("Connection attempt already in progress");
                        return;
                    }
                    if (serviceConnectionC5324n3.f18249b != null && (serviceConnectionC5324n3.f18249b.m27397b() || serviceConnectionC5324n3.f18249b.m27402k())) {
                        serviceConnectionC5324n3.f18250c.mo7589j().f18220H.m7868b("Already awaiting connection attempt");
                        return;
                    }
                    serviceConnectionC5324n3.f18249b = new C5285h0(context, Looper.getMainLooper(), AbstractC20846h.m27416a(context), C19516f.f62744b, 93, serviceConnectionC5324n3, serviceConnectionC5324n3, null);
                    serviceConnectionC5324n3.f18250c.mo7589j().f18220H.m7868b("Connecting to remote service");
                    serviceConnectionC5324n3.f18248a = true;
                    C20856m.m27427h(serviceConnectionC5324n3.f18249b);
                    serviceConnectionC5324n3.f18249b.m27406q();
                    return;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        if (this.f18376a.f17823g.m7748u()) {
            return;
        }
        List<ResolveInfo> listQueryIntentServices = this.f18376a.f17811a.getPackageManager().queryIntentServices(new Intent().setClassName(this.f18376a.f17811a, "com.google.android.gms.measurement.AppMeasurementService"), C16311C.DEFAULT_BUFFER_SEGMENT_SIZE);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            mo7589j().f18224f.m7868b("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            return;
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        intent.setComponent(new ComponentName(this.f18376a.f17811a, "com.google.android.gms.measurement.AppMeasurementService"));
        ServiceConnectionC5324n3 serviceConnectionC5324n4 = this.f17670c;
        serviceConnectionC5324n4.f18250c.mo7517g();
        Context context2 = serviceConnectionC5324n4.f18250c.f18376a.f17811a;
        C22956a c22956aM29271b = C22956a.m29271b();
        synchronized (serviceConnectionC5324n4) {
            try {
                if (serviceConnectionC5324n4.f18248a) {
                    serviceConnectionC5324n4.f18250c.mo7589j().f18220H.m7868b("Connection attempt already in progress");
                    return;
                }
                serviceConnectionC5324n4.f18250c.mo7589j().f18220H.m7868b("Using local app measurement service");
                serviceConnectionC5324n4.f18248a = true;
                c22956aM29271b.m29272a(context2, intent, serviceConnectionC5324n4.f18250c.f17670c, 129);
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m7496v() {
        mo7517g();
        m7749n();
        ServiceConnectionC5324n3 serviceConnectionC5324n3 = this.f17670c;
        if (serviceConnectionC5324n3.f18249b != null && (serviceConnectionC5324n3.f18249b.m27402k() || serviceConnectionC5324n3.f18249b.m27397b())) {
            serviceConnectionC5324n3.f18249b.mo5455j();
        }
        serviceConnectionC5324n3.f18249b = null;
        try {
            C22956a.m29271b().m29273c(this.f18376a.f17811a, this.f17670c);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.f17671d = null;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m7497w() {
        mo7517g();
        m7749n();
        return this.f17671d != null;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m7498x() {
        mo7517g();
        m7749n();
        return !m7499y() || m7965e().m7920n0() >= C5153I.f17532H0.m7600a(null).intValue();
    }

    /* JADX INFO: renamed from: y */
    public final boolean m7499y() {
        boolean z10;
        mo7517g();
        m7749n();
        if (this.f17672e == null) {
            mo7517g();
            m7749n();
            C5381x0 c5381x0M7964d = m7964d();
            c5381x0M7964d.mo7517g();
            boolean z11 = false;
            Boolean boolValueOf = !c5381x0M7964d.m7989q().contains("use_service") ? null : Boolean.valueOf(c5381x0M7964d.m7989q().getBoolean("use_service", false));
            boolean z12 = true;
            if (boolValueOf == null || !boolValueOf.booleanValue()) {
                C5249b0 c5249b0M7594o = this.f18376a.m7594o();
                c5249b0M7594o.m7749n();
                if (c5249b0M7594o.f17953x == 1) {
                    z10 = true;
                } else {
                    mo7589j().f18220H.m7868b("Checking service availability");
                    int iM25890b = C19516f.f62744b.m25890b(m7965e().f18376a.f17811a, 12451000);
                    if (iM25890b != 0) {
                        if (iM25890b == 1) {
                            mo7589j().f18220H.m7868b("Service missing");
                        } else if (iM25890b != 2) {
                            if (iM25890b == 3) {
                                mo7589j().f18227j.m7868b("Service disabled");
                            } else if (iM25890b == 9) {
                                mo7589j().f18227j.m7868b("Service invalid");
                            } else if (iM25890b != 18) {
                                mo7589j().f18227j.m7867a(Integer.valueOf(iM25890b), "Unexpected service status");
                            } else {
                                mo7589j().f18227j.m7868b("Service updating");
                            }
                            z10 = false;
                            z12 = false;
                        } else {
                            mo7589j().f18231y.m7868b("Service container out of date");
                            if (m7965e().m7920n0() >= 17443) {
                                z12 = boolValueOf == null;
                                z10 = false;
                            }
                        }
                        z10 = true;
                        z12 = false;
                    } else {
                        mo7589j().f18220H.m7868b("Service available");
                    }
                    z10 = true;
                }
                if (z12 || !this.f18376a.f17823g.m7748u()) {
                    z11 = z10;
                } else {
                    mo7589j().f18224f.m7868b("No way to upload. Consider using the full version of Analytics");
                }
                if (z11) {
                    C5381x0 c5381x0M7964d2 = m7964d();
                    c5381x0M7964d2.mo7517g();
                    SharedPreferences.Editor editorEdit = c5381x0M7964d2.m7989q().edit();
                    editorEdit.putBoolean("use_service", z12);
                    editorEdit.apply();
                }
            }
            this.f17672e = Boolean.valueOf(z12);
        }
        return this.f17672e.booleanValue();
    }

    /* JADX INFO: renamed from: z */
    public final void m7500z() {
        mo7517g();
        C5315m0 c5315m0Mo7589j = mo7589j();
        ArrayList arrayList = this.f17675h;
        c5315m0Mo7589j.f18220H.m7867a(Integer.valueOf(arrayList.size()), "Processing queued up service tasks");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                ((Runnable) it.next()).run();
            } catch (RuntimeException e10) {
                mo7589j().f18224f.m7867a(e10, "Task exception while flushing queue");
            }
        }
        arrayList.clear();
        this.f17676j.m7967a();
    }
}
