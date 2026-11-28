package p826q5;

import ai.C8535l;
import ai.C8537n;
import ai.C8543t;
import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Pair;
import com.google.android.gms.internal.measurement.C17167h0;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.C19981l;
import p128Fj.C1464m;
import p679hi.InterfaceC18961a;
import p812p5.InterfaceC21518b;
import p812p5.InterfaceC21519c;
import p846r5.C22916a;

/* JADX INFO: renamed from: q5.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21851e implements InterfaceC21519c {

    /* JADX INFO: renamed from: a */
    public final Context f71081a;

    /* JADX INFO: renamed from: b */
    public final String f71082b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC21519c.a f71083c;

    /* JADX INFO: renamed from: d */
    public final boolean f71084d;

    /* JADX INFO: renamed from: e */
    public final boolean f71085e;

    /* JADX INFO: renamed from: f */
    public final C8543t f71086f;

    /* JADX INFO: renamed from: g */
    public boolean f71087g;

    /* JADX INFO: renamed from: q5.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public C21850d f71088a = null;
    }

    /* JADX INFO: renamed from: q5.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends SQLiteOpenHelper {

        /* JADX INFO: renamed from: h */
        public static final /* synthetic */ int f71089h = 0;

        /* JADX INFO: renamed from: a */
        public final Context f71090a;

        /* JADX INFO: renamed from: b */
        public final a f71091b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC21519c.a f71092c;

        /* JADX INFO: renamed from: d */
        public final boolean f71093d;

        /* JADX INFO: renamed from: e */
        public boolean f71094e;

        /* JADX INFO: renamed from: f */
        public final C22916a f71095f;

        /* JADX INFO: renamed from: g */
        public boolean f71096g;

        /* JADX INFO: renamed from: q5.e$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends RuntimeException {

            /* JADX INFO: renamed from: a */
            public final EnumC26267b f71097a;

            /* JADX INFO: renamed from: b */
            public final Throwable f71098b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(EnumC26267b callbackName, Throwable th2) {
                super(th2);
                C19981l.m26525g(callbackName, "callbackName");
                this.f71097a = callbackName;
                this.f71098b = th2;
            }

            @Override // java.lang.Throwable
            public final Throwable getCause() {
                return this.f71098b;
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: renamed from: q5.e$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class EnumC26267b {
            private static final /* synthetic */ InterfaceC18961a $ENTRIES;
            private static final /* synthetic */ EnumC26267b[] $VALUES;
            public static final EnumC26267b ON_CONFIGURE;
            public static final EnumC26267b ON_CREATE;
            public static final EnumC26267b ON_DOWNGRADE;
            public static final EnumC26267b ON_OPEN;
            public static final EnumC26267b ON_UPGRADE;

            static {
                EnumC26267b enumC26267b = new EnumC26267b("ON_CONFIGURE", 0);
                ON_CONFIGURE = enumC26267b;
                EnumC26267b enumC26267b2 = new EnumC26267b("ON_CREATE", 1);
                ON_CREATE = enumC26267b2;
                EnumC26267b enumC26267b3 = new EnumC26267b("ON_UPGRADE", 2);
                ON_UPGRADE = enumC26267b3;
                EnumC26267b enumC26267b4 = new EnumC26267b("ON_DOWNGRADE", 3);
                ON_DOWNGRADE = enumC26267b4;
                EnumC26267b enumC26267b5 = new EnumC26267b("ON_OPEN", 4);
                ON_OPEN = enumC26267b5;
                EnumC26267b[] enumC26267bArr = {enumC26267b, enumC26267b2, enumC26267b3, enumC26267b4, enumC26267b5};
                $VALUES = enumC26267bArr;
                $ENTRIES = C17167h0.m21477e(enumC26267bArr);
            }

            public EnumC26267b() {
                throw null;
            }

            public static EnumC26267b valueOf(String str) {
                return (EnumC26267b) Enum.valueOf(EnumC26267b.class, str);
            }

            public static EnumC26267b[] values() {
                return (EnumC26267b[]) $VALUES.clone();
            }
        }

        /* JADX INFO: renamed from: q5.e$b$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c {
            /* JADX INFO: renamed from: a */
            public static C21850d m28513a(a refHolder, SQLiteDatabase sQLiteDatabase) {
                C19981l.m26525g(refHolder, "refHolder");
                C21850d c21850d = refHolder.f71088a;
                if (c21850d != null && c21850d.f71080a.equals(sQLiteDatabase)) {
                    return c21850d;
                }
                C21850d c21850d2 = new C21850d(sQLiteDatabase);
                refHolder.f71088a = c21850d2;
                return c21850d2;
            }
        }

        /* JADX INFO: renamed from: q5.e$b$d */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class d {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f71099a;

            static {
                int[] iArr = new int[EnumC26267b.values().length];
                try {
                    iArr[EnumC26267b.ON_CONFIGURE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC26267b.ON_CREATE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC26267b.ON_UPGRADE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC26267b.ON_DOWNGRADE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[EnumC26267b.ON_OPEN.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f71099a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, String str, final a aVar, final InterfaceC21519c.a callback, boolean z10) {
            String string;
            super(context, str, null, callback.f69784a, new DatabaseErrorHandler() { // from class: q5.f
                @Override // android.database.DatabaseErrorHandler
                public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                    int i10 = C21851e.b.f71089h;
                    C19981l.m26522d(sQLiteDatabase);
                    C21850d c21850dM28513a = C21851e.b.c.m28513a(aVar, sQLiteDatabase);
                    callback.getClass();
                    SQLiteDatabase sQLiteDatabase2 = c21850dM28513a.f71080a;
                    if (!sQLiteDatabase2.isOpen()) {
                        String path = sQLiteDatabase2.getPath();
                        if (path != null) {
                            InterfaceC21519c.a.m28221a(path);
                            return;
                        }
                        return;
                    }
                    List<Pair<String, String>> attachedDbs = null;
                    try {
                        try {
                            attachedDbs = sQLiteDatabase2.getAttachedDbs();
                        } catch (SQLiteException unused) {
                        }
                        try {
                            c21850dM28513a.close();
                        } catch (IOException unused2) {
                        }
                        if (attachedDbs != null) {
                            return;
                        }
                    } finally {
                        if (attachedDbs != null) {
                            Iterator<T> it = attachedDbs.iterator();
                            while (it.hasNext()) {
                                Object second = ((Pair) it.next()).second;
                                C19981l.m26524f(second, "second");
                                InterfaceC21519c.a.m28221a((String) second);
                            }
                        } else {
                            String path2 = sQLiteDatabase2.getPath();
                            if (path2 != null) {
                                InterfaceC21519c.a.m28221a(path2);
                            }
                        }
                    }
                }
            });
            C19981l.m26525g(context, "context");
            C19981l.m26525g(callback, "callback");
            this.f71090a = context;
            this.f71091b = aVar;
            this.f71092c = callback;
            this.f71093d = z10;
            if (str == null) {
                string = UUID.randomUUID().toString();
                C19981l.m26524f(string, "toString(...)");
            } else {
                string = str;
            }
            this.f71095f = new C22916a(string, context.getCacheDir(), false);
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC21518b m28511a(boolean z10) {
            C22916a c22916a = this.f71095f;
            try {
                c22916a.m29257a((this.f71096g || getDatabaseName() == null) ? false : true);
                this.f71094e = false;
                SQLiteDatabase sQLiteDatabaseM28512b = m28512b(z10);
                if (!this.f71094e) {
                    return c.m28513a(this.f71091b, sQLiteDatabaseM28512b);
                }
                close();
                return m28511a(z10);
            } finally {
                c22916a.m29258b();
            }
        }

        /* JADX INFO: renamed from: b */
        public final SQLiteDatabase m28512b(boolean z10) throws Throwable {
            SQLiteDatabase readableDatabase;
            SQLiteDatabase readableDatabase2;
            File parentFile;
            String databaseName = getDatabaseName();
            boolean z11 = this.f71096g;
            Context context = this.f71090a;
            if (databaseName != null && !z11 && (parentFile = context.getDatabasePath(databaseName).getParentFile()) != null) {
                parentFile.mkdirs();
                if (!parentFile.isDirectory()) {
                    parentFile.toString();
                }
            }
            try {
                if (z10) {
                    SQLiteDatabase writableDatabase = getWritableDatabase();
                    C19981l.m26522d(writableDatabase);
                    return writableDatabase;
                }
                SQLiteDatabase readableDatabase3 = getReadableDatabase();
                C19981l.m26522d(readableDatabase3);
                return readableDatabase3;
            } catch (Throwable unused) {
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException unused2) {
                }
                try {
                    if (z10) {
                        readableDatabase2 = getWritableDatabase();
                        C19981l.m26522d(readableDatabase2);
                    } else {
                        readableDatabase2 = getReadableDatabase();
                        C19981l.m26522d(readableDatabase2);
                    }
                    return readableDatabase2;
                } catch (Throwable th2) {
                    th = th2;
                    if (th instanceof a) {
                        a aVar = (a) th;
                        int i10 = d.f71099a[aVar.f71097a.ordinal()];
                        th = aVar.f71098b;
                        if (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) {
                            throw th;
                        }
                        if (i10 != 5) {
                            throw new C8537n();
                        }
                        if (!(th instanceof SQLiteException)) {
                            throw th;
                        }
                    }
                    if (!(th instanceof SQLiteException) || databaseName == null || !this.f71093d) {
                        throw th;
                    }
                    context.deleteDatabase(databaseName);
                    try {
                        if (z10) {
                            readableDatabase = getWritableDatabase();
                            C19981l.m26522d(readableDatabase);
                        } else {
                            readableDatabase = getReadableDatabase();
                            C19981l.m26522d(readableDatabase);
                        }
                        return readableDatabase;
                    } catch (a e10) {
                        throw e10.f71098b;
                    }
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public final void close() {
            C22916a c22916a = this.f71095f;
            try {
                c22916a.m29257a(c22916a.f76544a);
                super.close();
                this.f71091b.f71088a = null;
                this.f71096g = false;
            } finally {
                c22916a.m29258b();
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onConfigure(SQLiteDatabase db2) {
            C19981l.m26525g(db2, "db");
            boolean z10 = this.f71094e;
            InterfaceC21519c.a aVar = this.f71092c;
            if (!z10 && aVar.f69784a != db2.getVersion()) {
                db2.setMaxSqlCacheSize(1);
            }
            try {
                c.m28513a(this.f71091b, db2);
                aVar.getClass();
            } catch (Throwable th2) {
                throw new a(EnumC26267b.ON_CONFIGURE, th2);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onCreate(SQLiteDatabase sqLiteDatabase) {
            C19981l.m26525g(sqLiteDatabase, "sqLiteDatabase");
            try {
                this.f71092c.mo13859b(c.m28513a(this.f71091b, sqLiteDatabase));
            } catch (Throwable th2) {
                throw new a(EnumC26267b.ON_CREATE, th2);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onDowngrade(SQLiteDatabase db2, int i10, int i11) {
            C19981l.m26525g(db2, "db");
            this.f71094e = true;
            try {
                this.f71092c.mo13860c(c.m28513a(this.f71091b, db2), i10, i11);
            } catch (Throwable th2) {
                throw new a(EnumC26267b.ON_DOWNGRADE, th2);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onOpen(SQLiteDatabase db2) {
            C19981l.m26525g(db2, "db");
            if (!this.f71094e) {
                try {
                    this.f71092c.mo13861d(c.m28513a(this.f71091b, db2));
                } catch (Throwable th2) {
                    throw new a(EnumC26267b.ON_OPEN, th2);
                }
            }
            this.f71096g = true;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onUpgrade(SQLiteDatabase sqLiteDatabase, int i10, int i11) {
            C19981l.m26525g(sqLiteDatabase, "sqLiteDatabase");
            this.f71094e = true;
            try {
                this.f71092c.mo13862e(c.m28513a(this.f71091b, sqLiteDatabase), i10, i11);
            } catch (Throwable th2) {
                throw new a(EnumC26267b.ON_UPGRADE, th2);
            }
        }
    }

    public C21851e(Context context, String str, InterfaceC21519c.a callback, boolean z10, boolean z11) {
        C19981l.m26525g(context, "context");
        C19981l.m26525g(callback, "callback");
        this.f71081a = context;
        this.f71082b = str;
        this.f71083c = callback;
        this.f71084d = z10;
        this.f71085e = z11;
        this.f71086f = C8535l.m11031b(new C1464m(this, 14));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        C8543t c8543t = this.f71086f;
        if (c8543t.isInitialized()) {
            ((b) c8543t.getValue()).close();
        }
    }

    @Override // p812p5.InterfaceC21519c
    public final String getDatabaseName() {
        return this.f71082b;
    }

    @Override // p812p5.InterfaceC21519c
    public final InterfaceC21518b getWritableDatabase() {
        return ((b) this.f71086f.getValue()).m28511a(true);
    }

    @Override // p812p5.InterfaceC21519c
    public final void setWriteAheadLoggingEnabled(boolean z10) {
        C8543t c8543t = this.f71086f;
        if (c8543t.isInitialized()) {
            ((b) c8543t.getValue()).setWriteAheadLoggingEnabled(z10);
        }
        this.f71087g = z10;
    }
}
