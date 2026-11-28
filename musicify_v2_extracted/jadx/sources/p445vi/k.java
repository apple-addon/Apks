package p445vi;

import com.google.android.gms.internal.measurement.C4609h0;
import p503yi.e0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface k extends b {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a EXTENSION_RECEIVER;
        public static final a INSTANCE;
        public static final a VALUE;

        static {
            a aVar = new a("INSTANCE", 0);
            INSTANCE = aVar;
            a aVar2 = new a("EXTENSION_RECEIVER", 1);
            EXTENSION_RECEIVER = aVar2;
            a aVar3 = new a("VALUE", 2);
            VALUE = aVar3;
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

    boolean d();

    int getIndex();

    a getKind();

    String getName();

    e0 getType();

    boolean l();
}
