package p666h5;

import ai.C8538o;
import kotlin.jvm.internal.C19981l;
import p653g5.C18670a;
import p790o5.InterfaceC21050a;
import p812p5.InterfaceC21518b;

/* JADX INFO: renamed from: h5.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC18874a {

    /* JADX INFO: renamed from: a */
    public final int f60615a;

    /* JADX INFO: renamed from: b */
    public final int f60616b;

    public AbstractC18874a(int i10, int i11) {
        this.f60615a = i10;
        this.f60616b = i11;
    }

    /* JADX INFO: renamed from: a */
    public void mo5945a(InterfaceC21050a connection) {
        C19981l.m26525g(connection, "connection");
        if (!(connection instanceof C18670a)) {
            throw new C8538o("Migration functionality with a provided SQLiteDriver requires overriding the migrate(SQLiteConnection) function.");
        }
        mo5969b(((C18670a) connection).f60164a);
    }

    /* JADX INFO: renamed from: b */
    public void mo5969b(InterfaceC21518b db2) {
        C19981l.m26525g(db2, "db");
        throw new C8538o("Migration functionality with a SupportSQLiteDatabase (without a provided SQLiteDriver) requires overriding the migrate(SupportSQLiteDatabase) function.");
    }
}
