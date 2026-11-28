package p127Fi;

import bi.AbstractC10064c;
import bi.C10056H;
import bi.C10076o;
import bi.C10083v;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import p035Bd.C0354c;
import p679hi.C18962b;
import p679hi.InterfaceC18961a;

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
/* JADX INFO: renamed from: Fi.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC1451q {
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

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final Set<EnumC1451q> ALL_TARGET_SET;
    private static final List<EnumC1451q> ANNOTATION_CLASS_LIST;
    private static final List<EnumC1451q> CLASS_LIST;
    private static final List<EnumC1451q> COMPANION_OBJECT_LIST;
    public static final a Companion;
    private static final Set<EnumC1451q> DEFAULT_TARGET_SET;
    private static final List<EnumC1451q> ENUM_ENTRY_LIST;
    private static final List<EnumC1451q> ENUM_LIST;
    private static final List<EnumC1451q> FILE_LIST;
    private static final List<EnumC1451q> FUNCTION_LIST;
    private static final List<EnumC1451q> INTERFACE_LIST;
    private static final List<EnumC1451q> LOCAL_CLASS_LIST;
    private static final List<EnumC1451q> OBJECT_LIST;
    private static final List<EnumC1451q> PROPERTY_GETTER_LIST;
    private static final List<EnumC1451q> PROPERTY_SETTER_LIST;
    private static final Map<EnumC1438d, EnumC1451q> USE_SITE_MAPPING;
    private static final HashMap<String, EnumC1451q> map;
    private final String description;
    private final boolean isDefault;

    /* JADX INFO: renamed from: Fi.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
        C18962b c18962bM21477e = C17167h0.m21477e(enumC1451qArr);
        $ENTRIES = c18962bM21477e;
        Companion = new a();
        map = new HashMap<>();
        AbstractC10064c.b bVar = new AbstractC10064c.b();
        while (bVar.hasNext()) {
            EnumC1451q enumC1451q = (EnumC1451q) bVar.next();
            map.put(enumC1451q.name(), enumC1451q);
        }
        InterfaceC18961a interfaceC18961a = $ENTRIES;
        ArrayList arrayList = new ArrayList();
        for (Object obj : interfaceC18961a) {
            if (((EnumC1451q) obj).isDefault) {
                arrayList.add(obj);
            }
        }
        DEFAULT_TARGET_SET = C10083v.m14433R0(arrayList);
        ALL_TARGET_SET = C10083v.m14433R0($ENTRIES);
        EnumC1451q enumC1451q2 = ANNOTATION_CLASS;
        EnumC1451q enumC1451q3 = CLASS;
        ANNOTATION_CLASS_LIST = C10076o.m14390t(enumC1451q2, enumC1451q3);
        LOCAL_CLASS_LIST = C10076o.m14390t(LOCAL_CLASS, enumC1451q3);
        CLASS_LIST = C10076o.m14390t(CLASS_ONLY, enumC1451q3);
        EnumC1451q enumC1451q4 = COMPANION_OBJECT;
        EnumC1451q enumC1451q5 = OBJECT;
        COMPANION_OBJECT_LIST = C10076o.m14390t(enumC1451q4, enumC1451q5, enumC1451q3);
        OBJECT_LIST = C10076o.m14390t(STANDALONE_OBJECT, enumC1451q5, enumC1451q3);
        INTERFACE_LIST = C10076o.m14390t(INTERFACE, enumC1451q3);
        ENUM_LIST = C10076o.m14390t(ENUM_CLASS, enumC1451q3);
        EnumC1451q enumC1451q6 = ENUM_ENTRY;
        EnumC1451q enumC1451q7 = PROPERTY;
        EnumC1451q enumC1451q8 = FIELD;
        ENUM_ENTRY_LIST = C10076o.m14390t(enumC1451q6, enumC1451q7, enumC1451q8);
        EnumC1451q enumC1451q9 = PROPERTY_SETTER;
        PROPERTY_SETTER_LIST = C0354c.m568l(enumC1451q9);
        EnumC1451q enumC1451q10 = PROPERTY_GETTER;
        PROPERTY_GETTER_LIST = C0354c.m568l(enumC1451q10);
        FUNCTION_LIST = C0354c.m568l(FUNCTION);
        EnumC1451q enumC1451q11 = FILE;
        FILE_LIST = C0354c.m568l(enumC1451q11);
        EnumC1438d enumC1438d = EnumC1438d.CONSTRUCTOR_PARAMETER;
        EnumC1451q enumC1451q12 = VALUE_PARAMETER;
        USE_SITE_MAPPING = C10056H.m14324s(new Pair(enumC1438d, enumC1451q12), new Pair(EnumC1438d.FIELD, enumC1451q8), new Pair(EnumC1438d.PROPERTY, enumC1451q7), new Pair(EnumC1438d.FILE, enumC1451q11), new Pair(EnumC1438d.PROPERTY_GETTER, enumC1451q10), new Pair(EnumC1438d.PROPERTY_SETTER, enumC1451q9), new Pair(EnumC1438d.RECEIVER, enumC1451q12), new Pair(EnumC1438d.SETTER_PARAMETER, enumC1451q12), new Pair(EnumC1438d.PROPERTY_DELEGATE_FIELD, enumC1451q8));
    }

    public EnumC1451q(int i10, boolean z10) {
        super(str, i10);
        this.description = str;
        this.isDefault = z10;
    }

    public static EnumC1451q valueOf(String str) {
        return (EnumC1451q) Enum.valueOf(EnumC1451q.class, str);
    }

    public static EnumC1451q[] values() {
        return (EnumC1451q[]) $VALUES.clone();
    }
}
