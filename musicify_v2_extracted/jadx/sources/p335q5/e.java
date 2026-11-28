package p335q5;

import Fj.m;
import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Pair;
import com.google.android.gms.internal.measurement.C4609h0;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.l;
import p020ai.n;
import p020ai.t;
import p316p5.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f69376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f69377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.a f69378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f69379d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f69380e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t f69381f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f69382g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public d f69383a = null;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends SQLiteOpenHelper {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final /* synthetic */ int f69384h = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f69385a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a f69386b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p5.c.a f69387c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f69388d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f69389e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final p355r5.a f69390f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f69391g;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends RuntimeException {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final EnumC0813b f69392a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final Throwable f69393b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(EnumC0813b callbackName, Throwable th2) {
                super(th2);
                l.g(callbackName, "callbackName");
                this.f69392a = callbackName;
                this.f69393b = th2;
            }

            @Override // java.lang.Throwable
            public final Throwable getCause() {
                return this.f69393b;
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: renamed from: q5.e$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class EnumC0813b {
            private static final /* synthetic */ p169hi.a $ENTRIES;
            private static final /* synthetic */ EnumC0813b[] $VALUES;
            public static final EnumC0813b ON_CONFIGURE;
            public static final EnumC0813b ON_CREATE;
            public static final EnumC0813b ON_DOWNGRADE;
            public static final EnumC0813b ON_OPEN;
            public static final EnumC0813b ON_UPGRADE;

            static {
                EnumC0813b enumC0813b = new EnumC0813b("ON_CONFIGURE", 0);
                ON_CONFIGURE = enumC0813b;
                EnumC0813b enumC0813b2 = new EnumC0813b("ON_CREATE", 1);
                ON_CREATE = enumC0813b2;
                EnumC0813b enumC0813b3 = new EnumC0813b("ON_UPGRADE", 2);
                ON_UPGRADE = enumC0813b3;
                EnumC0813b enumC0813b4 = new EnumC0813b("ON_DOWNGRADE", 3);
                ON_DOWNGRADE = enumC0813b4;
                EnumC0813b enumC0813b5 = new EnumC0813b("ON_OPEN", 4);
                ON_OPEN = enumC0813b5;
                EnumC0813b[] enumC0813bArr = {enumC0813b, enumC0813b2, enumC0813b3, enumC0813b4, enumC0813b5};
                $VALUES = enumC0813bArr;
                $ENTRIES = C4609h0.e(enumC0813bArr);
            }

            public EnumC0813b() {
                throw null;
            }

            public static EnumC0813b valueOf(String str) {
                return (EnumC0813b) Enum.valueOf(EnumC0813b.class, str);
            }

            public static EnumC0813b[] values() {
                return (EnumC0813b[]) $VALUES.clone();
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c {
            public static p335q5.d a(a refHolder, SQLiteDatabase sQLiteDatabase) {
                l.g(refHolder, "refHolder");
                p335q5.d dVar = refHolder.f69383a;
                if (dVar != null && dVar.f69375a.equals(sQLiteDatabase)) {
                    return dVar;
                }
                p335q5.d dVar2 = new p335q5.d(sQLiteDatabase);
                refHolder.f69383a = dVar2;
                return dVar2;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f69394a;

            static {
                int[] iArr = new int[EnumC0813b.values().length];
                try {
                    iArr[EnumC0813b.ON_CONFIGURE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC0813b.ON_CREATE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC0813b.ON_UPGRADE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC0813b.ON_DOWNGRADE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[EnumC0813b.ON_OPEN.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f69394a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, String str, final a aVar, final p5.c.a callback, boolean z10) {
            String string;
            super(context, str, null, callback.f68097a, new DatabaseErrorHandler() { // from class: q5.f
                @Override // android.database.DatabaseErrorHandler
                public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                    int i10 = e.b.f69384h;
                    l.d(sQLiteDatabase);
                    d dVarA = e.b.c.a(aVar, sQLiteDatabase);
                    callback.getClass();
                    SQLiteDatabase sQLiteDatabase2 = dVarA.f69375a;
                    if (!sQLiteDatabase2.isOpen()) {
                        String path = sQLiteDatabase2.getPath();
                        if (path != null) {
                            c.a.a(path);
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
                            dVarA.close();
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
                                l.f(second, "second");
                                c.a.a((String) second);
                            }
                        } else {
                            String path2 = sQLiteDatabase2.getPath();
                            if (path2 != null) {
                                c.a.a(path2);
                            }
                        }
                    }
                }
            });
            l.g(context, "context");
            l.g(callback, "callback");
            this.f69385a = context;
            this.f69386b = aVar;
            this.f69387c = callback;
            this.f69388d = z10;
            if (str == null) {
                string = UUID.randomUUID().toString();
                l.f(string, "toString(...)");
            } else {
                string = str;
            }
            this.f69390f = new p355r5.a(string, context.getCacheDir(), false);
        }

        public final p316p5.b a(boolean z10) {
            p355r5.a aVar = this.f69390f;
            try {
                aVar.a((this.f69391g || getDatabaseName() == null) ? false : true);
                this.f69389e = false;
                SQLiteDatabase sQLiteDatabaseB = b(z10);
                if (!this.f69389e) {
                    return c.a(this.f69386b, sQLiteDatabaseB);
                }
                close();
                return a(z10);
            } finally {
                aVar.b();
            }
        }

        public final SQLiteDatabase b(boolean z10) throws Throwable {
            SQLiteDatabase readableDatabase;
            SQLiteDatabase readableDatabase2;
            File parentFile;
            String databaseName = getDatabaseName();
            boolean z11 = this.f69391g;
            Context context = this.f69385a;
            if (databaseName != null && !z11 && (parentFile = context.getDatabasePath(databaseName).getParentFile()) != null) {
                parentFile.mkdirs();
                if (!parentFile.isDirectory()) {
                    parentFile.toString();
                }
            }
            try {
                if (z10) {
                    SQLiteDatabase writableDatabase = getWritableDatabase();
                    l.d(writableDatabase);
                    return writableDatabase;
                }
                SQLiteDatabase readableDatabase3 = getReadableDatabase();
                l.d(readableDatabase3);
                return readableDatabase3;
            } catch (Throwable unused) {
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException unused2) {
                }
                try {
                    if (z10) {
                        readableDatabase2 = getWritableDatabase();
                        l.d(readableDatabase2);
                    } else {
                        readableDatabase2 = getReadableDatabase();
                        l.d(readableDatabase2);
                    }
                    return readableDatabase2;
                } catch (Throwable th2) {
                    th = th2;
                    if (th instanceof a) {
                        a aVar = (a) th;
                        int i10 = d.f69394a[aVar.f69392a.ordinal()];
                        th = aVar.f69393b;
                        if (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) {
                            throw th;
                        }
                        if (i10 != 5) {
                            throw new n();
                        }
                        if (!(th instanceof SQLiteException)) {
                            throw th;
                        }
                    }
                    if (!(th instanceof SQLiteException) || databaseName == null || !this.f69388d) {
                        throw th;
                    }
                    context.deleteDatabase(databaseName);
                    try {
                        if (z10) {
                            readableDatabase = getWritableDatabase();
                            l.d(readableDatabase);
                        } else {
                            readableDatabase = getReadableDatabase();
                            l.d(readableDatabase);
                        }
                        return readableDatabase;
                    } catch (a e10) {
                        throw e10.f69393b;
                    }
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public final void close() {
            p355r5.a aVar = this.f69390f;
            try {
                aVar.a(aVar.f74822a);
                super.close();
                this.f69386b.f69383a = null;
                this.f69391g = false;
            } finally {
                aVar.b();
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onConfigure(SQLiteDatabase db2) {
            l.g(db2, "db");
            boolean z10 = this.f69389e;
            p5.c.a aVar = this.f69387c;
            if (!z10 && aVar.f68097a != db2.getVersion()) {
                db2.setMaxSqlCacheSize(1);
            }
            try {
                c.a(this.f69386b, db2);
                aVar.getClass();
            } catch (Throwable th2) {
                throw new a(EnumC0813b.ON_CONFIGURE, th2);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onCreate(SQLiteDatabase sqLiteDatabase) {
            l.g(sqLiteDatabase, "sqLiteDatabase");
            try {
                this.f69387c.b(c.a(this.f69386b, sqLiteDatabase));
            } catch (Throwable th2) {
                throw new a(EnumC0813b.ON_CREATE, th2);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onDowngrade(SQLiteDatabase db2, int i10, int i11) {
            l.g(db2, "db");
            this.f69389e = true;
            try {
                this.f69387c.c(c.a(this.f69386b, db2), i10, i11);
            } catch (Throwable th2) {
                throw new a(EnumC0813b.ON_DOWNGRADE, th2);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onOpen(SQLiteDatabase db2) {
            l.g(db2, "db");
            if (!this.f69389e) {
                try {
                    this.f69387c.d(c.a(this.f69386b, db2));
                } catch (Throwable th2) {
                    throw new a(EnumC0813b.ON_OPEN, th2);
                }
            }
            this.f69391g = true;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onUpgrade(SQLiteDatabase sqLiteDatabase, int i10, int i11) {
            l.g(sqLiteDatabase, "sqLiteDatabase");
            this.f69389e = true;
            try {
                this.f69387c.e(c.a(this.f69386b, sqLiteDatabase), i10, i11);
            } catch (Throwable th2) {
                throw new a(EnumC0813b.ON_UPGRADE, th2);
            }
        }
    }

    public e(Context context, String str, c.a callback, boolean z10, boolean z11) {
        l.g(context, "context");
        l.g(callback, "callback");
        this.f69376a = context;
        this.f69377b = str;
        this.f69378c = callback;
        this.f69379d = z10;
        this.f69380e = z11;
        this.f69381f = p020ai.l.b(new m(this, 14));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        t tVar = this.f69381f;
        if (tVar.isInitialized()) {
            ((b) tVar.getValue()).close();
        }
    }

    @Override // p316p5.c
    public final String getDatabaseName() {
        return this.f69377b;
    }

    @Override // p316p5.c
    public final p316p5.b getWritableDatabase() {
        return ((b) this.f69381f.getValue()).a(true);
    }

    @Override // p316p5.c
    public final void setWriteAheadLoggingEnabled(boolean z10) {
        t tVar = this.f69381f;
        if (tVar.isInitialized()) {
            ((b) tVar.getValue()).setWriteAheadLoggingEnabled(z10);
        }
        this.f69382g = z10;
    }
}
