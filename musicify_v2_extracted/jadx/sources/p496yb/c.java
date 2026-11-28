package p496yb;

import F9.j;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.l;
import p042bi.y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f85191a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f85194d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f85195e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f85196f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f85192b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f85193c = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f85197g = a.Unset;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Map<String, ? extends Object> f85198h = y.f36259a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public EnumC0895c f85199i = EnumC0895c.Horizontal;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 yb.c$a[], still in use, count: 1, list:
      (r0v1 yb.c$a[]) from 0x005a: INVOKE (r0v1 yb.c$a[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:91)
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
    public static final class a {
        Unset("Unset"),
        AccountMissing("AccountMissing"),
        XTokenMissing("XTokenMissing"),
        WeakTokenMissing("WeakTokenMissing"),
        WeakTokenExpired("WeakTokenExpired"),
        BagSyncDataMissing("BagSyncDataMissing"),
        UnknownErrorHasOccurred("UnknownErrorHasOccurred");

        private static final /* synthetic */ p169hi.a $ENTRIES;
        public static final C0894a Companion = new C0894a();
        private final long value;

        /* JADX INFO: renamed from: yb.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0894a {
        }

        static {
            $ENTRIES = C4609h0.e(new a[]{r0, r1, r2, r3, r4, r5, r6});
        }

        public a(String str) {
            super(str, i);
            this.value = j;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        public final long a() {
            return this.value;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b Authentication;
        public static final a Companion;
        public static final b Default;
        public static final b DuplicatesInPlaylist;
        public static final b HSA2Code;
        public static final b MissingAccount;
        public static final b Unknown;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a {
        }

        static {
            b bVar = new b("Unknown", 0);
            Unknown = bVar;
            b bVar2 = new b("Default", 1);
            Default = bVar2;
            b bVar3 = new b("Authentication", 2);
            Authentication = bVar3;
            b bVar4 = new b("MissingAccount", 3);
            MissingAccount = bVar4;
            b bVar5 = new b("DuplicatesInPlaylist", 4);
            DuplicatesInPlaylist = bVar5;
            b bVar6 = new b("HSA2Code", 5);
            HSA2Code = bVar6;
            b[] bVarArr = {bVar, bVar2, bVar3, bVar4, bVar5, bVar6};
            $VALUES = bVarArr;
            $ENTRIES = C4609h0.e(bVarArr);
            Companion = new a();
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: yb.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC0895c {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ EnumC0895c[] $VALUES;
        public static final EnumC0895c Horizontal;
        public static final EnumC0895c Vertical;

        static {
            EnumC0895c enumC0895c = new EnumC0895c("Horizontal", 0);
            Horizontal = enumC0895c;
            EnumC0895c enumC0895c2 = new EnumC0895c("Vertical", 1);
            Vertical = enumC0895c2;
            EnumC0895c[] enumC0895cArr = {enumC0895c, enumC0895c2};
            $VALUES = enumC0895cArr;
            $ENTRIES = C4609h0.e(enumC0895cArr);
        }

        public EnumC0895c() {
            throw null;
        }

        public static EnumC0895c valueOf(String str) {
            return (EnumC0895c) Enum.valueOf(EnumC0895c.class, str);
        }

        public static EnumC0895c[] values() {
            return (EnumC0895c[]) $VALUES.clone();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!getClass().equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        l.e(obj, "null cannot be cast to non-null type com.apple.android.music.storeapi.protocolactions.presentation.ProtocolDialog");
        c cVar = (c) obj;
        return this.f85191a == cVar.f85191a && l.c(this.f85192b, cVar.f85192b) && l.c(this.f85193c, cVar.f85193c) && this.f85194d == cVar.f85194d && l.c(this.f85195e, cVar.f85195e) && l.c(this.f85196f, cVar.f85196f) && this.f85197g == cVar.f85197g && l.c(this.f85198h, cVar.f85198h) && this.f85199i == cVar.f85199i;
    }

    public final int hashCode() {
        b bVar = this.f85191a;
        int iB = j.b((this.f85193c.hashCode() + ((this.f85192b.hashCode() + ((bVar != null ? bVar.hashCode() : 0) * 31)) * 31)) * 31, 31, this.f85194d);
        String str = this.f85195e;
        int iHashCode = (iB + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f85196f;
        return this.f85199i.hashCode() + ((this.f85198h.hashCode() + ((this.f85197g.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31)) * 31);
    }
}
