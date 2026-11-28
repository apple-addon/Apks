package p974yb;

import bi.C10086y;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p679hi.InterfaceC18961a;

/* JADX INFO: renamed from: yb.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class C25371c {

    /* JADX INFO: renamed from: a */
    public b f87084a;

    /* JADX INFO: renamed from: d */
    public boolean f87087d;

    /* JADX INFO: renamed from: e */
    public String f87088e;

    /* JADX INFO: renamed from: f */
    public String f87089f;

    /* JADX INFO: renamed from: b */
    public final ArrayList f87085b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final ArrayList f87086c = new ArrayList();

    /* JADX INFO: renamed from: g */
    public a f87090g = a.Unset;

    /* JADX INFO: renamed from: h */
    public Map<String, ? extends Object> f87091h = C10086y.f36820a;

    /* JADX INFO: renamed from: i */
    public c f87092i = c.Horizontal;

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
    /* JADX INFO: renamed from: yb.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        Unset("Unset"),
        AccountMissing("AccountMissing"),
        XTokenMissing("XTokenMissing"),
        WeakTokenMissing("WeakTokenMissing"),
        WeakTokenExpired("WeakTokenExpired"),
        BagSyncDataMissing("BagSyncDataMissing"),
        UnknownErrorHasOccurred("UnknownErrorHasOccurred");

        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        public static final C26291a Companion = new C26291a();
        private final long value;

        /* JADX INFO: renamed from: yb.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26291a {
        }

        static {
            $ENTRIES = C17167h0.m21477e(new a[]{r0, r1, r2, r3, r4, r5, r6});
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

        /* JADX INFO: renamed from: a */
        public final long m31391a() {
            return this.value;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: yb.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b Authentication;
        public static final a Companion;
        public static final b Default;
        public static final b DuplicatesInPlaylist;
        public static final b HSA2Code;
        public static final b MissingAccount;
        public static final b Unknown;

        /* JADX INFO: renamed from: yb.c$b$a */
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
            $ENTRIES = C17167h0.m21477e(bVarArr);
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
    /* JADX INFO: renamed from: yb.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;
        public static final c Horizontal;
        public static final c Vertical;

        static {
            c cVar = new c("Horizontal", 0);
            Horizontal = cVar;
            c cVar2 = new c("Vertical", 1);
            Vertical = cVar2;
            c[] cVarArr = {cVar, cVar2};
            $VALUES = cVarArr;
            $ENTRIES = C17167h0.m21477e(cVarArr);
        }

        public c() {
            throw null;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!getClass().equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        C19981l.m26523e(obj, "null cannot be cast to non-null type com.apple.android.music.storeapi.protocolactions.presentation.ProtocolDialog");
        C25371c c25371c = (C25371c) obj;
        return this.f87084a == c25371c.f87084a && C19981l.m26521c(this.f87085b, c25371c.f87085b) && C19981l.m26521c(this.f87086c, c25371c.f87086c) && this.f87087d == c25371c.f87087d && C19981l.m26521c(this.f87088e, c25371c.f87088e) && C19981l.m26521c(this.f87089f, c25371c.f87089f) && this.f87090g == c25371c.f87090g && C19981l.m26521c(this.f87091h, c25371c.f87091h) && this.f87092i == c25371c.f87092i;
    }

    public final int hashCode() {
        b bVar = this.f87084a;
        int iM2296b = C1364j.m2296b((this.f87086c.hashCode() + ((this.f87085b.hashCode() + ((bVar != null ? bVar.hashCode() : 0) * 31)) * 31)) * 31, 31, this.f87087d);
        String str = this.f87088e;
        int iHashCode = (iM2296b + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f87089f;
        return this.f87092i.hashCode() + ((this.f87091h.hashCode() + ((this.f87090g.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31)) * 31);
    }
}
