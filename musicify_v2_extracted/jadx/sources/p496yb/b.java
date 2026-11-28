package p496yb;

import Gj.A;
import com.apple.android.music.mediaapi.models.internals.OfferKt;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Map;
import kotlin.jvm.internal.l;
import p457wb.n;
import p457wb.r;
import p457wb.s;
import p457wb.u;
import p476xb.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f85187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f85188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f85189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final EnumC0893b f85190d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX WARN: Code duplicated, block: B:10:0x001b  */
        /* JADX WARN: Code duplicated, block: B:12:0x0025  */
        /* JADX WARN: Code duplicated, block: B:14:0x0029  */
        /* JADX WARN: Code duplicated, block: B:36:0x006d A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:37:0x006f  */
        /* JADX WARN: Code duplicated, block: B:40:0x007a  */
        /* JADX WARN: Code duplicated, block: B:9:0x0019 A[DONT_INVERT] */
        public static b a(String str, Map map) {
            String str2;
            Object obj;
            String str3;
            b bVar = new b();
            bVar.f85187a = str;
            String str4 = null;
            d rVar = null;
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
                        bVar.f85188b = new u(str4);
                        return bVar;
                    }
                } else {
                    if (str2.equalsIgnoreCase("goto")) {
                        if (str3 != null) {
                            rVar = A.F(str3, "DirectAction", true) ? new r(str3) : new n(str3);
                        }
                        bVar.f85188b = rVar;
                        return bVar;
                    }
                    if (!str2.equalsIgnoreCase("familypermissionaction")) {
                        if (str2.equalsIgnoreCase("openurl")) {
                            bVar.f85188b = str3 != null ? new s(str3) : null;
                            return bVar;
                        }
                        if (!str2.equalsIgnoreCase("redeem")) {
                            str2.equalsIgnoreCase("redeem");
                        } else if (map != null) {
                            boolean z12 = map.get("code") instanceof String;
                            return bVar;
                        }
                    }
                }
            }
            return bVar;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: yb.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC0893b {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ EnumC0893b[] $VALUES;
        public static final EnumC0893b Action;
        public static final EnumC0893b Cancel;

        static {
            EnumC0893b enumC0893b = new EnumC0893b("Cancel", 0);
            Cancel = enumC0893b;
            EnumC0893b enumC0893b2 = new EnumC0893b("Action", 1);
            Action = enumC0893b2;
            EnumC0893b[] enumC0893bArr = {enumC0893b, enumC0893b2};
            $VALUES = enumC0893bArr;
            $ENTRIES = C4609h0.e(enumC0893bArr);
        }

        public EnumC0893b() {
            throw null;
        }

        public static EnumC0893b valueOf(String str) {
            return (EnumC0893b) Enum.valueOf(EnumC0893b.class, str);
        }

        public static EnumC0893b[] values() {
            return (EnumC0893b[]) $VALUES.clone();
        }
    }

    public b() {
        this.f85190d = EnumC0893b.Cancel;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!b.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        l.e(obj, "null cannot be cast to non-null type com.apple.android.music.storeapi.protocolactions.presentation.ProtocolButton");
        b bVar = (b) obj;
        return l.c(this.f85187a, bVar.f85187a) && l.c(this.f85188b, bVar.f85188b) && this.f85189c == bVar.f85189c && this.f85190d == bVar.f85190d;
    }

    public final int hashCode() {
        String str = this.f85187a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        d dVar = this.f85188b;
        return this.f85190d.hashCode() + ((((iHashCode + (dVar != null ? dVar.hashCode() : 0)) * 31) + this.f85189c) * 31);
    }

    public b(String str, EnumC0893b kind, int i10) {
        l.g(kind, "kind");
        EnumC0893b enumC0893b = EnumC0893b.Cancel;
        this.f85187a = str;
        this.f85189c = i10;
        this.f85190d = kind;
    }
}
