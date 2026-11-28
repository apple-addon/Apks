package p495Xi;

import bi.C10055G;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p583cj.C10371e;
import p679hi.InterfaceC18961a;

/* JADX INFO: renamed from: Xi.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7849a {

    /* JADX INFO: renamed from: a */
    public final a f26786a;

    /* JADX INFO: renamed from: b */
    public final C10371e f26787b;

    /* JADX INFO: renamed from: c */
    public final String[] f26788c;

    /* JADX INFO: renamed from: d */
    public final String[] f26789d;

    /* JADX INFO: renamed from: e */
    public final String[] f26790e;

    /* JADX INFO: renamed from: f */
    public final String f26791f;

    /* JADX INFO: renamed from: g */
    public final int f26792g;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 Xi.a$a[], still in use, count: 1, list:
      (r0v1 Xi.a$a[]) from 0x0042: INVOKE (r0v1 Xi.a$a[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:67)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: Xi.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        UNKNOWN(0),
        CLASS(1),
        FILE_FACADE(2),
        SYNTHETIC_CLASS(3),
        MULTIFILE_CLASS(4),
        MULTIFILE_CLASS_PART(5);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        public static final C26065a Companion = new C26065a();
        private static final Map<Integer, a> entryById;

        /* JADX INFO: renamed from: id */
        private final int f26793id;

        /* JADX INFO: renamed from: Xi.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26065a {
        }

        static {
            $ENTRIES = C17167h0.m21477e(new a[]{r0, r1, r2, r3, r4, r5});
            a[] aVarArrValues = values();
            int iM14317n = C10055G.m14317n(aVarArrValues.length);
            LinkedHashMap linkedHashMap = new LinkedHashMap(iM14317n < 16 ? 16 : iM14317n);
            for (a aVar : aVarArrValues) {
                linkedHashMap.put(Integer.valueOf(aVar.f26793id), aVar);
            }
            entryById = linkedHashMap;
        }

        public a(int i10) {
            super(str, i);
            this.f26793id = i10;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    public C7849a(a kind, C10371e c10371e, String[] strArr, String[] strArr2, String[] strArr3, String str, int i10) {
        C19981l.m26525g(kind, "kind");
        this.f26786a = kind;
        this.f26787b = c10371e;
        this.f26788c = strArr;
        this.f26789d = strArr2;
        this.f26790e = strArr3;
        this.f26791f = str;
        this.f26792g = i10;
    }

    public final String toString() {
        return this.f26786a + " version=" + this.f26787b;
    }
}
