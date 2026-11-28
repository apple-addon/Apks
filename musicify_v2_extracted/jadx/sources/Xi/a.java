package Xi;

import com.google.android.gms.internal.measurement.C4609h0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.l;
import p042bi.G;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumC0281a f26433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p065cj.e f26434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f26435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String[] f26436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f26437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f26438f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f26439g;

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
    /* JADX INFO: renamed from: Xi.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC0281a {
        UNKNOWN(0),
        CLASS(1),
        FILE_FACADE(2),
        SYNTHETIC_CLASS(3),
        MULTIFILE_CLASS(4),
        MULTIFILE_CLASS_PART(5);

        private static final /* synthetic */ p169hi.a $ENTRIES;
        public static final C0282a Companion = new C0282a();
        private static final Map<Integer, EnumC0281a> entryById;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private final int f26440id;

        /* JADX INFO: renamed from: Xi.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0282a {
        }

        static {
            $ENTRIES = C4609h0.e(new EnumC0281a[]{r0, r1, r2, r3, r4, r5});
            EnumC0281a[] enumC0281aArrValues = values();
            int iN = G.n(enumC0281aArrValues.length);
            LinkedHashMap linkedHashMap = new LinkedHashMap(iN < 16 ? 16 : iN);
            for (EnumC0281a enumC0281a : enumC0281aArrValues) {
                linkedHashMap.put(Integer.valueOf(enumC0281a.f26440id), enumC0281a);
            }
            entryById = linkedHashMap;
        }

        public EnumC0281a(int i10) {
            super(str, i);
            this.f26440id = i10;
        }

        public static EnumC0281a valueOf(String str) {
            return (EnumC0281a) Enum.valueOf(EnumC0281a.class, str);
        }

        public static EnumC0281a[] values() {
            return (EnumC0281a[]) $VALUES.clone();
        }
    }

    public a(EnumC0281a kind, p065cj.e eVar, String[] strArr, String[] strArr2, String[] strArr3, String str, int i10) {
        l.g(kind, "kind");
        this.f26433a = kind;
        this.f26434b = eVar;
        this.f26435c = strArr;
        this.f26436d = strArr2;
        this.f26437e = strArr3;
        this.f26438f = str;
        this.f26439g = i10;
    }

    public final String toString() {
        return this.f26433a + " version=" + this.f26434b;
    }
}
