package p496yb;

import J3.C;
import com.google.android.gms.internal.measurement.C4609h0;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f85203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f85204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f85205c;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a Default;
        public static final a Email;
        public static final a Number;

        static {
            a aVar = new a("Default", 0);
            Default = aVar;
            a aVar2 = new a("Email", 1);
            Email = aVar2;
            a aVar3 = new a("Number", 2);
            Number = aVar3;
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

    public e() {
        this(null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!e.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        l.e(obj, "null cannot be cast to non-null type com.apple.android.music.storeapi.protocolactions.presentation.ProtocolTextField");
        e eVar = (e) obj;
        return this.f85203a == eVar.f85203a && l.c(this.f85204b, eVar.f85204b) && l.c(this.f85205c, eVar.f85205c);
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + C.a(C.a(this.f85203a.hashCode() * 31, 31, this.f85204b), 31, this.f85205c);
    }

    public e(a keyboardType, int i10) {
        keyboardType = (i10 & 1) != 0 ? a.Default : keyboardType;
        l.g(keyboardType, "keyboardType");
        this.f85203a = keyboardType;
        this.f85204b = "";
        this.f85205c = "";
    }
}
