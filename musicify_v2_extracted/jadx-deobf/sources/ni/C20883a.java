package ni;

import android.content.Context;
import com.google.android.gms.internal.measurement.C17256t5;
import com.google.android.gms.internal.measurement.InterfaceC17277w5;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.lang.annotation.Annotation;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.InterfaceC19973d;
import p371Re.InterfaceC5193Q;
import p480X2.InterfaceC7615r;
import p520Z2.C8124i;
import p520Z2.C8159u;
import p594d3.C18048a;
import p726k3.C19670f;
import p726k3.C19672h;
import p803oi.InterfaceC21237p;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: ni.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20883a implements InterfaceC5193Q {
    /* JADX INFO: renamed from: b */
    public static void m27445b(long j10, String str) {
        if (j10 >= 0) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(str.length() + 36);
        sb2.append(str);
        sb2.append(" (");
        sb2.append(j10);
        sb2.append(") must be >= 0");
        throw new IllegalArgumentException(sb2.toString());
    }

    /* JADX INFO: renamed from: c */
    public static void m27446c(boolean z10) {
        if (!z10) {
            throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
        }
    }

    /* JADX INFO: renamed from: d */
    public static final int m27447d(int i10, CharSequence charSequence) {
        int length = charSequence.length();
        while (i10 < length) {
            if (charSequence.charAt(i10) == '\n') {
                return i10;
            }
            i10++;
        }
        return charSequence.length();
    }

    /* JADX INFO: renamed from: e */
    public static final int m27448e(int i10, CharSequence charSequence) {
        while (i10 > 0) {
            if (charSequence.charAt(i10 - 1) == '\n') {
                return i10;
            }
            i10--;
        }
        return 0;
    }

    /* JADX INFO: renamed from: f */
    public static final InterfaceC23815d m27449f(Annotation annotation) {
        C19981l.m26525g(annotation, "<this>");
        Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
        C19981l.m26524f(clsAnnotationType, "annotationType(...)");
        return m27454k(clsAnnotationType);
    }

    /* JADX INFO: renamed from: g */
    public static final Object m27450g(Context context, InterfaceC7615r interfaceC7615r, AbstractC18775c abstractC18775c) {
        C19672h c19672h = C19672h.f63467a;
        if (interfaceC7615r instanceof C8124i) {
            return C19670f.f63464a.mo26248a(context, c19672h, C8159u.m10677a(((C8124i) interfaceC7615r).f28162a), abstractC18775c);
        }
        throw new IllegalArgumentException("The glance ID is not the one of an App Widget");
    }

    /* JADX INFO: renamed from: h */
    public static final Class m27451h(InterfaceC23815d interfaceC23815d) {
        C19981l.m26525g(interfaceC23815d, "<this>");
        Class<?> clsMo26511g = ((InterfaceC19973d) interfaceC23815d).mo26511g();
        C19981l.m26523e(clsMo26511g, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return clsMo26511g;
    }

    /* JADX INFO: renamed from: i */
    public static final Class m27452i(InterfaceC23815d interfaceC23815d) {
        C19981l.m26525g(interfaceC23815d, "<this>");
        Class<?> clsMo26511g = ((InterfaceC19973d) interfaceC23815d).mo26511g();
        if (!clsMo26511g.isPrimitive()) {
            return clsMo26511g;
        }
        String name = clsMo26511g.getName();
        switch (name.hashCode()) {
            case -1325958191:
                return !name.equals("double") ? clsMo26511g : Double.class;
            case 104431:
                return !name.equals("int") ? clsMo26511g : Integer.class;
            case 3039496:
                return !name.equals("byte") ? clsMo26511g : Byte.class;
            case 3052374:
                return !name.equals("char") ? clsMo26511g : Character.class;
            case 3327612:
                return !name.equals("long") ? clsMo26511g : Long.class;
            case 3625364:
                return !name.equals("void") ? clsMo26511g : Void.class;
            case 64711720:
                return !name.equals("boolean") ? clsMo26511g : Boolean.class;
            case 97526364:
                return !name.equals("float") ? clsMo26511g : Float.class;
            case 109413500:
                return !name.equals("short") ? clsMo26511g : Short.class;
            default:
                return clsMo26511g;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: j */
    public static final Class m27453j(InterfaceC23815d interfaceC23815d) {
        C19981l.m26525g(interfaceC23815d, "<this>");
        Class<?> clsMo26511g = ((InterfaceC19973d) interfaceC23815d).mo26511g();
        if (clsMo26511g.isPrimitive()) {
            return clsMo26511g;
        }
        String name = clsMo26511g.getName();
        switch (name.hashCode()) {
            case -2056817302:
                if (name.equals("java.lang.Integer")) {
                    return Integer.TYPE;
                }
                return null;
            case -527879800:
                if (name.equals("java.lang.Float")) {
                    return Float.TYPE;
                }
                return null;
            case -515992664:
                if (name.equals("java.lang.Short")) {
                    return Short.TYPE;
                }
                return null;
            case 155276373:
                if (name.equals("java.lang.Character")) {
                    return Character.TYPE;
                }
                return null;
            case 344809556:
                if (name.equals("java.lang.Boolean")) {
                    return Boolean.TYPE;
                }
                return null;
            case 398507100:
                if (name.equals("java.lang.Byte")) {
                    return Byte.TYPE;
                }
                return null;
            case 398795216:
                if (name.equals("java.lang.Long")) {
                    return Long.TYPE;
                }
                return null;
            case 399092968:
                if (name.equals("java.lang.Void")) {
                    return Void.TYPE;
                }
                return null;
            case 761287205:
                if (name.equals("java.lang.Double")) {
                    return Double.TYPE;
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public static final InterfaceC23815d m27454k(Class cls) {
        C19981l.m26525g(cls, "<this>");
        return C19965G.f64588a.mo26494b(cls);
    }

    /* JADX INFO: renamed from: l */
    public static final Object m27455l(Context context, InterfaceC7615r interfaceC7615r, InterfaceC21237p interfaceC21237p, AbstractC18775c abstractC18775c) {
        C19672h c19672h = C19672h.f63467a;
        C18048a c18048a = new C18048a(interfaceC21237p, null);
        if (!(interfaceC7615r instanceof C8124i)) {
            throw new IllegalArgumentException("The glance ID is not the one of an App Widget");
        }
        Object objM26251d = C19670f.f63464a.m26251d(context, c19672h, C8159u.m10677a(((C8124i) interfaceC7615r).f28162a), c18048a, abstractC18775c);
        return objM26251d == EnumC18475a.COROUTINE_SUSPENDED ? objM26251d : Unit.f64582a;
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        return Boolean.valueOf(((InterfaceC17277w5) C17256t5.f55332b.get()).mo21741j());
    }
}
