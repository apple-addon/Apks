package p974yb;

import com.apple.android.music.mediaapi.models.internals.OfferKt;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p679hi.InterfaceC18961a;
import p931wb.C24663n;
import p931wb.C24667r;
import p931wb.C24668s;
import p931wb.C24670u;
import p952xb.InterfaceC25084d;

/* JADX INFO: renamed from: yb.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C25370b {

    /* JADX INFO: renamed from: a */
    public String f87080a;

    /* JADX INFO: renamed from: b */
    public InterfaceC25084d f87081b;

    /* JADX INFO: renamed from: c */
    public final int f87082c;

    /* JADX INFO: renamed from: d */
    public final b f87083d;

    /* JADX INFO: renamed from: yb.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX WARN: Code duplicated, block: B:10:0x001b  */
        /* JADX WARN: Code duplicated, block: B:12:0x0025  */
        /* JADX WARN: Code duplicated, block: B:14:0x0029  */
        /* JADX WARN: Code duplicated, block: B:36:0x006d A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:37:0x006f  */
        /* JADX WARN: Code duplicated, block: B:40:0x007a  */
        /* JADX WARN: Code duplicated, block: B:9:0x0019 A[DONT_INVERT] */
        /* JADX INFO: renamed from: a */
        public static C25370b m31390a(String str, Map map) {
            String str2;
            Object obj;
            String str3;
            C25370b c25370b = new C25370b();
            c25370b.f87080a = str;
            String str4 = null;
            InterfaceC25084d c24667r = null;
            if (map != null) {
                Object obj2 = map.get("kind");
                if (!(obj2 instanceof String)) {
                    obj2 = null;
                }
                str2 = (String) obj2;
                if (str2 == null) {
                    if (map != null) {
                        obj = map.get("action");
                        if (!(obj instanceof String)) {
                            obj = null;
                        }
                        str2 = (String) obj;
                    } else {
                        str2 = null;
                    }
                }
            } else if (map != null) {
                obj = map.get("action");
                if (!(obj instanceof String)) {
                    obj = null;
                }
                str2 = (String) obj;
            } else {
                str2 = null;
            }
            if (str2 != null) {
                if (map != null) {
                    boolean z10 = map.get("subtarget") instanceof String;
                }
                if (map != null) {
                    Object obj3 = map.get("url");
                    if (!(obj3 instanceof String)) {
                        obj3 = null;
                    }
                    str3 = (String) obj3;
                } else {
                    str3 = null;
                }
                if (map != null) {
                    boolean z11 = map.get("actionType") instanceof String;
                }
                if (str2.equalsIgnoreCase(OfferKt.BUY_OFFER)) {
                    if (map != null) {
                        Object obj4 = map.get("buyParams");
                        if (!(obj4 instanceof String)) {
                            obj4 = null;
                        }
                        String str5 = (String) obj4;
                        if (str5 != null) {
                            str4 = str5;
                        } else if (map != null) {
                            Object obj5 = map.get("buy-params");
                            str4 = (String) (obj5 instanceof String ? obj5 : null);
                        }
                    } else if (map != null) {
                        Object obj6 = map.get("buy-params");
                        str4 = (String) (obj6 instanceof String ? obj6 : null);
                    }
                    if (str4 != null) {
                        c25370b.f87081b = new C24670u(str4);
                        return c25370b;
                    }
                } else {
                    if (str2.equalsIgnoreCase("goto")) {
                        if (str3 != null) {
                            c24667r = C1708A.m2849F(str3, "DirectAction", true) ? new C24667r(str3) : new C24663n(str3);
                        }
                        c25370b.f87081b = c24667r;
                        return c25370b;
                    }
                    if (!str2.equalsIgnoreCase("familypermissionaction")) {
                        if (str2.equalsIgnoreCase("openurl")) {
                            c25370b.f87081b = str3 != null ? new C24668s(str3) : null;
                            return c25370b;
                        }
                        if (!str2.equalsIgnoreCase("redeem")) {
                            str2.equalsIgnoreCase("redeem");
                        } else if (map != null) {
                            boolean z12 = map.get("code") instanceof String;
                            return c25370b;
                        }
                    }
                }
            }
            return c25370b;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: yb.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b Action;
        public static final b Cancel;

        static {
            b bVar = new b("Cancel", 0);
            Cancel = bVar;
            b bVar2 = new b("Action", 1);
            Action = bVar2;
            b[] bVarArr = {bVar, bVar2};
            $VALUES = bVarArr;
            $ENTRIES = C17167h0.m21477e(bVarArr);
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

    public C25370b() {
        this.f87083d = b.Cancel;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C25370b.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        C19981l.m26523e(obj, "null cannot be cast to non-null type com.apple.android.music.storeapi.protocolactions.presentation.ProtocolButton");
        C25370b c25370b = (C25370b) obj;
        return C19981l.m26521c(this.f87080a, c25370b.f87080a) && C19981l.m26521c(this.f87081b, c25370b.f87081b) && this.f87082c == c25370b.f87082c && this.f87083d == c25370b.f87083d;
    }

    public final int hashCode() {
        String str = this.f87080a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        InterfaceC25084d interfaceC25084d = this.f87081b;
        return this.f87083d.hashCode() + ((((iHashCode + (interfaceC25084d != null ? interfaceC25084d.hashCode() : 0)) * 31) + this.f87082c) * 31);
    }

    public C25370b(String str, b kind, int i10) {
        C19981l.m26525g(kind, "kind");
        b bVar = b.Cancel;
        this.f87080a = str;
        this.f87082c = i10;
        this.f87083d = kind;
    }
}
