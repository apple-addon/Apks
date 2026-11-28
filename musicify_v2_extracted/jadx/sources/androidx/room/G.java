package androidx.room;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface G extends InterfaceC2984s {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a DEFERRED;
        public static final a EXCLUSIVE;
        public static final a IMMEDIATE;

        static {
            a aVar = new a("DEFERRED", 0);
            DEFERRED = aVar;
            a aVar2 = new a("IMMEDIATE", 1);
            IMMEDIATE = aVar2;
            a aVar3 = new a("EXCLUSIVE", 2);
            EXCLUSIVE = aVar3;
            a[] aVarArr = {aVar, aVar2, aVar3};
            $VALUES = aVarArr;
            $ENTRIES = C4609h0.e(aVarArr);
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    Object a(a aVar, p308oi.p pVar, p150gi.i iVar);

    Object b(p150gi.i iVar);
}
