package p157h5;

import kotlin.jvm.internal.l;
import p020ai.o;
import p316p5.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f59055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f59056b;

    public a(int i10, int i11) {
        this.f59055a = i10;
        this.f59056b = i11;
    }

    public void a(p295o5.a connection) {
        l.g(connection, "connection");
        if (!(connection instanceof p137g5.a)) {
            throw new o("Migration functionality with a provided SQLiteDriver requires overriding the migrate(SQLiteConnection) function.");
        }
        b(((p137g5.a) connection).f58609a);
    }

    public void b(b db2) {
        l.g(db2, "db");
        throw new o("Migration functionality with a SupportSQLiteDatabase (without a provided SQLiteDriver) requires overriding the migrate(SupportSQLiteDatabase) function.");
    }
}
