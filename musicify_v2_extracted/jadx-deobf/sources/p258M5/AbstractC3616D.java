package p258M5;

import android.annotation.SuppressLint;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p679hi.InterfaceC18961a;

/* JADX INFO: renamed from: M5.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"AddedAbstractMethod"})
public abstract class AbstractC3616D {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: M5.D$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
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
            $ENTRIES = C17167h0.m21477e(aVarArr);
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

    /* JADX INFO: renamed from: a */
    public final InterfaceC3643v m5628a(String uniqueWorkName, EnumC3631j existingWorkPolicy, C3642u request) {
        C19981l.m26525g(uniqueWorkName, "uniqueWorkName");
        C19981l.m26525g(existingWorkPolicy, "existingWorkPolicy");
        C19981l.m26525g(request, "request");
        return mo5629b(uniqueWorkName, existingWorkPolicy, C0354c.m568l(request));
    }

    /* JADX INFO: renamed from: b */
    public abstract InterfaceC3643v mo5629b(String str, EnumC3631j enumC3631j, List<C3642u> list);
}
