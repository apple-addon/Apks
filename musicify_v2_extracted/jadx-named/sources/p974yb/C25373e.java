package p974yb;

import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.jvm.internal.C19981l;
import p195J3.C2448C;
import p679hi.InterfaceC18961a;

/* JADX INFO: renamed from: yb.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C25373e {

    /* JADX INFO: renamed from: a */
    public final a f87096a;

    /* JADX INFO: renamed from: b */
    public final String f87097b;

    /* JADX INFO: renamed from: c */
    public final String f87098c;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: yb.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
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

    public C25373e() {
        this(null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C25373e.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        C19981l.m26523e(obj, "null cannot be cast to non-null type com.apple.android.music.storeapi.protocolactions.presentation.ProtocolTextField");
        C25373e c25373e = (C25373e) obj;
        return this.f87096a == c25373e.f87096a && C19981l.m26521c(this.f87097b, c25373e.f87097b) && C19981l.m26521c(this.f87098c, c25373e.f87098c);
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + C2448C.m3853a(C2448C.m3853a(this.f87096a.hashCode() * 31, 31, this.f87097b), 31, this.f87098c);
    }

    public C25373e(a keyboardType, int i10) {
        keyboardType = (i10 & 1) != 0 ? a.Default : keyboardType;
        C19981l.m26525g(keyboardType, "keyboardType");
        this.f87096a = keyboardType;
        this.f87097b = "";
        this.f87098c = "";
    }
}
