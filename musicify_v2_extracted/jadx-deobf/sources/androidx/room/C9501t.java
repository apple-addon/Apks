package androidx.room;

import android.content.Context;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;

/* JADX INFO: renamed from: androidx.room.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9501t {
    /* JADX INFO: renamed from: a */
    public static final <T extends AbstractC9504w> AbstractC9504w.a<T> m13857a(Context context, Class<T> cls, String str) {
        C19981l.m26525g(context, "context");
        if (C1708A.m2860Q(str)) {
            throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        }
        if (str.equals(":memory:")) {
            throw new IllegalArgumentException("Cannot build a database with the special name ':memory:'. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        }
        return new AbstractC9504w.a<>(context, cls, str);
    }
}
