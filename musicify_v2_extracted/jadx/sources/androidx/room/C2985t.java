package androidx.room;

import android.content.Context;

/* JADX INFO: renamed from: androidx.room.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2985t {
    public static final <T extends w> w.a<T> a(Context context, Class<T> cls, String str) {
        kotlin.jvm.internal.l.g(context, "context");
        if (Gj.A.Q(str)) {
            throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        }
        if (str.equals(":memory:")) {
            throw new IllegalArgumentException("Cannot build a database with the special name ':memory:'. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        }
        return new w.a<>(context, cls, str);
    }
}
