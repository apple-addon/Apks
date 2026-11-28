package p287ni;

import Re.Q;
import X2.r;
import Z2.C2758i;
import Z2.C2781u;
import android.content.Context;
import com.google.android.gms.internal.measurement.C4697t5;
import com.google.android.gms.internal.measurement.InterfaceC4718w5;
import java.lang.annotation.Annotation;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.InterfaceC5260d;
import kotlin.jvm.internal.l;
import p150gi.c;
import p216k3.f;
import p216k3.h;
import p308oi.p;
import p445vi.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Q {
    public static void b(long j10, String str) {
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

    public static void c(boolean z10) {
        if (!z10) {
            throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
        }
    }

    public static final int d(int i10, CharSequence charSequence) {
        int length = charSequence.length();
        while (i10 < length) {
            if (charSequence.charAt(i10) == '\n') {
                return i10;
            }
            i10++;
        }
        return charSequence.length();
    }

    public static final int e(int i10, CharSequence charSequence) {
        while (i10 > 0) {
            if (charSequence.charAt(i10 - 1) == '\n') {
                return i10;
            }
            i10--;
        }
        return 0;
    }

    public static final d f(Annotation annotation) {
        l.g(annotation, "<this>");
        Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
        l.f(clsAnnotationType, "annotationType(...)");
        return k(clsAnnotationType);
    }

    public static final Object g(Context context, r rVar, c cVar) {
        h hVar = h.f61863a;
        if (rVar instanceof C2758i) {
            return f.f61860a.a(context, hVar, C2781u.a(((C2758i) rVar).f27770a), cVar);
        }
        throw new IllegalArgumentException("The glance ID is not the one of an App Widget");
    }

    public static final Class h(d dVar) {
        l.g(dVar, "<this>");
        Class<?> clsG = ((InterfaceC5260d) dVar).g();
        l.e(clsG, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return clsG;
    }

    public static final Class i(d dVar) {
        l.g(dVar, "<this>");
        Class<?> clsG = ((InterfaceC5260d) dVar).g();
        if (!clsG.isPrimitive()) {
            return clsG;
        }
        String name = clsG.getName();
        switch (name.hashCode()) {
            case -1325958191:
                return !name.equals("double") ? clsG : Double.class;
            case 104431:
                return !name.equals("int") ? clsG : Integer.class;
            case 3039496:
                return !name.equals("byte") ? clsG : Byte.class;
            case 3052374:
                return !name.equals("char") ? clsG : Character.class;
            case 3327612:
                return !name.equals("long") ? clsG : Long.class;
            case 3625364:
                return !name.equals("void") ? clsG : Void.class;
            case 64711720:
                return !name.equals("boolean") ? clsG : Boolean.class;
            case 97526364:
                return !name.equals("float") ? clsG : Float.class;
            case 109413500:
                return !name.equals("short") ? clsG : Short.class;
            default:
                return clsG;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class j(d dVar) {
        l.g(dVar, "<this>");
        Class<?> clsG = ((InterfaceC5260d) dVar).g();
        if (clsG.isPrimitive()) {
            return clsG;
        }
        String name = clsG.getName();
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

    public static final d k(Class cls) {
        l.g(cls, "<this>");
        return G.f62970a.b(cls);
    }

    public static final Object l(Context context, r rVar, p pVar, c cVar) {
        h hVar = h.f61863a;
        p071d3.a aVar = new p071d3.a(pVar, null);
        if (!(rVar instanceof C2758i)) {
            throw new IllegalArgumentException("The glance ID is not the one of an App Widget");
        }
        Object objD = f.f61860a.d(context, hVar, C2781u.a(((C2758i) rVar).f27770a), aVar, cVar);
        return objD == p129fi.a.COROUTINE_SUSPENDED ? objD : Unit.f62964a;
    }

    @Override // Re.Q
    public Object a() {
        return Boolean.valueOf(((InterfaceC4718w5) C4697t5.f53887b.get()).j());
    }
}
