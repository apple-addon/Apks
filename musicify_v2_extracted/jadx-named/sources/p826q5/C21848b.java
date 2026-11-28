package p826q5;

import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteQuery;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21239r;
import p812p5.InterfaceC21521e;

/* JADX INFO: renamed from: q5.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C21848b implements InterfaceC21239r {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21521e f71074a;

    public /* synthetic */ C21848b(InterfaceC21521e interfaceC21521e) {
        this.f71074a = interfaceC21521e;
    }

    @Override // p803oi.InterfaceC21239r
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        SQLiteQuery sQLiteQuery = (SQLiteQuery) obj4;
        C19981l.m26522d(sQLiteQuery);
        this.f71074a.mo13809a(new C21854h(sQLiteQuery));
        return new SQLiteCursor((SQLiteCursorDriver) obj2, (String) obj3, sQLiteQuery);
    }
}
