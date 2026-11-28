package M5;

import android.annotation.SuppressLint;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"AddedAbstractMethod"})
public abstract class D {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a APPLIED_FOR_NEXT_RUN;
        public static final a APPLIED_IMMEDIATELY;
        public static final a NOT_APPLIED;

        static {
            a aVar = new a("NOT_APPLIED", 0);
            NOT_APPLIED = aVar;
            a aVar2 = new a("APPLIED_IMMEDIATELY", 1);
            APPLIED_IMMEDIATELY = aVar2;
            a aVar3 = new a("APPLIED_FOR_NEXT_RUN", 2);
            APPLIED_FOR_NEXT_RUN = aVar3;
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

    public final v a(String uniqueWorkName, j existingWorkPolicy, u request) {
        kotlin.jvm.internal.l.g(uniqueWorkName, "uniqueWorkName");
        kotlin.jvm.internal.l.g(existingWorkPolicy, "existingWorkPolicy");
        kotlin.jvm.internal.l.g(request, "request");
        return b(uniqueWorkName, existingWorkPolicy, Bd.c.l(request));
    }

    public abstract v b(String str, j jVar, List<u> list);
}
