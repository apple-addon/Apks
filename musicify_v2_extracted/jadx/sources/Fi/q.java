package Fi;

import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import p042bi.AbstractC3139c;
import p042bi.H;
import p042bi.v;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v5 Fi.q[], still in use, count: 1, list:
  (r0v5 Fi.q[]) from 0x02b7: INVOKE (r0v6 hi.b) = (r0v5 Fi.q[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m)] (LINE:696)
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
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q {
    CLASS(0, true),
    ANNOTATION_CLASS(1, true),
    TYPE_PARAMETER(2, false),
    PROPERTY(3, true),
    FIELD(4, true),
    LOCAL_VARIABLE(5, true),
    VALUE_PARAMETER(6, true),
    CONSTRUCTOR(7, true),
    FUNCTION(8, true),
    PROPERTY_GETTER(9, true),
    PROPERTY_SETTER(10, true),
    TYPE(11, false),
    EXPRESSION(12, false),
    FILE(13, false),
    TYPEALIAS(14, false),
    TYPE_PROJECTION(15, false),
    STAR_PROJECTION(16, false),
    PROPERTY_PARAMETER(17, false),
    CLASS_ONLY(18, false),
    OBJECT(19, false),
    STANDALONE_OBJECT(20, false),
    COMPANION_OBJECT(21, false),
    INTERFACE(22, false),
    ENUM_CLASS(23, false),
    ENUM_ENTRY(24, false),
    LOCAL_CLASS(25, false),
    LOCAL_FUNCTION(26, false),
    MEMBER_FUNCTION(27, false),
    TOP_LEVEL_FUNCTION(28, false),
    MEMBER_PROPERTY(29, false),
    MEMBER_PROPERTY_WITH_BACKING_FIELD(30, false),
    MEMBER_PROPERTY_WITH_DELEGATE(31, false),
    MEMBER_PROPERTY_WITHOUT_FIELD_OR_DELEGATE(32, false),
    TOP_LEVEL_PROPERTY(33, false),
    TOP_LEVEL_PROPERTY_WITH_BACKING_FIELD(34, false),
    TOP_LEVEL_PROPERTY_WITH_DELEGATE(35, false),
    TOP_LEVEL_PROPERTY_WITHOUT_FIELD_OR_DELEGATE(36, false),
    BACKING_FIELD(37, true),
    INITIALIZER(38, false),
    DESTRUCTURING_DECLARATION(39, false),
    LAMBDA_EXPRESSION(40, false),
    ANONYMOUS_FUNCTION(41, false),
    OBJECT_LITERAL(42, false);

    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final Set<q> ALL_TARGET_SET;
    private static final List<q> ANNOTATION_CLASS_LIST;
    private static final List<q> CLASS_LIST;
    private static final List<q> COMPANION_OBJECT_LIST;
    public static final a Companion;
    private static final Set<q> DEFAULT_TARGET_SET;
    private static final List<q> ENUM_ENTRY_LIST;
    private static final List<q> ENUM_LIST;
    private static final List<q> FILE_LIST;
    private static final List<q> FUNCTION_LIST;
    private static final List<q> INTERFACE_LIST;
    private static final List<q> LOCAL_CLASS_LIST;
    private static final List<q> OBJECT_LIST;
    private static final List<q> PROPERTY_GETTER_LIST;
    private static final List<q> PROPERTY_SETTER_LIST;
    private static final Map<d, q> USE_SITE_MAPPING;
    private static final HashMap<String, q> map;
    private final String description;
    private final boolean isDefault;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
        p169hi.b bVarE = C4609h0.e(qVarArr);
        $ENTRIES = bVarE;
        Companion = new a();
        map = new HashMap<>();
        AbstractC3139c.b bVar = new AbstractC3139c.b();
        while (bVar.hasNext()) {
            q qVar = (q) bVar.next();
            map.put(qVar.name(), qVar);
        }
        p169hi.a aVar = $ENTRIES;
        ArrayList arrayList = new ArrayList();
        for (Object obj : aVar) {
            if (((q) obj).isDefault) {
                arrayList.add(obj);
            }
        }
        DEFAULT_TARGET_SET = v.R0(arrayList);
        ALL_TARGET_SET = v.R0($ENTRIES);
        q qVar2 = ANNOTATION_CLASS;
        q qVar3 = CLASS;
        ANNOTATION_CLASS_LIST = p042bi.o.t(qVar2, qVar3);
        LOCAL_CLASS_LIST = p042bi.o.t(LOCAL_CLASS, qVar3);
        CLASS_LIST = p042bi.o.t(CLASS_ONLY, qVar3);
        q qVar4 = COMPANION_OBJECT;
        q qVar5 = OBJECT;
        COMPANION_OBJECT_LIST = p042bi.o.t(qVar4, qVar5, qVar3);
        OBJECT_LIST = p042bi.o.t(STANDALONE_OBJECT, qVar5, qVar3);
        INTERFACE_LIST = p042bi.o.t(INTERFACE, qVar3);
        ENUM_LIST = p042bi.o.t(ENUM_CLASS, qVar3);
        q qVar6 = ENUM_ENTRY;
        q qVar7 = PROPERTY;
        q qVar8 = FIELD;
        ENUM_ENTRY_LIST = p042bi.o.t(qVar6, qVar7, qVar8);
        q qVar9 = PROPERTY_SETTER;
        PROPERTY_SETTER_LIST = Bd.c.l(qVar9);
        q qVar10 = PROPERTY_GETTER;
        PROPERTY_GETTER_LIST = Bd.c.l(qVar10);
        FUNCTION_LIST = Bd.c.l(FUNCTION);
        q qVar11 = FILE;
        FILE_LIST = Bd.c.l(qVar11);
        d dVar = d.CONSTRUCTOR_PARAMETER;
        q qVar12 = VALUE_PARAMETER;
        USE_SITE_MAPPING = H.s(new Pair(dVar, qVar12), new Pair(d.FIELD, qVar8), new Pair(d.PROPERTY, qVar7), new Pair(d.FILE, qVar11), new Pair(d.PROPERTY_GETTER, qVar10), new Pair(d.PROPERTY_SETTER, qVar9), new Pair(d.RECEIVER, qVar12), new Pair(d.SETTER_PARAMETER, qVar12), new Pair(d.PROPERTY_DELEGATE_FIELD, qVar8));
    }

    public q(int i10, boolean z10) {
        super(str, i10);
        this.description = str;
        this.isDefault = z10;
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) $VALUES.clone();
    }
}
