package L0;

import Ei.InterfaceC1071d;
import Ei.InterfaceC1072e;
import Ei.n0;
import I.C1231c;
import I.InterfaceC1249l;
import Nj.C1699g;
import Nj.G;
import Nj.J0;
import Re.Q;
import Ri.C2035n;
import Ta.AbstractC2377b;
import Ta.H;
import Ta.I;
import Ta.J;
import Ta.K;
import Ta.L;
import Ta.M;
import Ta.N;
import Ta.O;
import Ta.P;
import android.app.AppOpsManager;
import android.content.Context;
import android.os.Binder;
import android.os.Process;
import androidx.lifecycle.C;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import fk.C4980x;
import fk.C4981y;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.annotation.Annotation;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import p089e.B;
import p089e.y;
import p426uj.AbstractC6327t;
import p426uj.AbstractC6333z;
import p426uj.o0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Q {
    public static /* synthetic */ void b(int i10) {
        String str = i10 != 18 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 18 ? 3 : 2];
        switch (i10) {
            case 1:
            case 7:
            case 13:
                objArr[0] = "membersFromSupertypes";
                break;
            case 2:
            case 8:
            case 14:
                objArr[0] = "membersFromCurrent";
                break;
            case 3:
            case 9:
            case 15:
                objArr[0] = "classDescriptor";
                break;
            case 4:
            case 10:
            case 16:
                objArr[0] = "errorReporter";
                break;
            case 5:
            case 11:
            case 17:
                objArr[0] = "overridingUtil";
                break;
            case 6:
            case 12:
            case 19:
            default:
                objArr[0] = "name";
                break;
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
                break;
            case 20:
                objArr[0] = "annotationClass";
                break;
        }
        if (i10 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
        } else {
            objArr[1] = "resolveOverrides";
        }
        switch (i10) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "resolveOverridesForStaticMembers";
                break;
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "resolveOverrides";
                break;
            case 18:
                break;
            case 19:
            case 20:
                objArr[2] = "getAnnotationParameterByName";
                break;
            default:
                objArr[2] = "resolveOverridesForNonStaticMembers";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 == 18) {
            throw new IllegalStateException(str2);
        }
    }

    public static final CancellationException c(String str, Throwable th2) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th2);
        return cancellationException;
    }

    public static final U0.d d(long j10, long j11) {
        return new U0.d(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)), Float.intBitsToFloat((int) (j11 >> 32)), Float.intBitsToFloat((int) (j11 & 4294967295L)));
    }

    public static final U0.d e(long j10, long j11) {
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        return new U0.d(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j11 >> 32)) + Float.intBitsToFloat(i10), Float.intBitsToFloat((int) (j11 & 4294967295L)) + Float.intBitsToFloat(i11));
    }

    public static void f(y yVar, C c10, p308oi.l lVar) {
        kotlin.jvm.internal.l.g(yVar, "<this>");
        B b10 = new B(lVar);
        if (c10 != null) {
            yVar.a(c10, b10);
        } else {
            yVar.b(b10);
        }
    }

    public static void g(Throwable th2, Throwable exception) {
        kotlin.jvm.internal.l.g(th2, "<this>");
        kotlin.jvm.internal.l.g(exception, "exception");
        if (th2 != exception) {
            p189ii.b.f59901a.a(th2, exception);
        }
    }

    public static final ArrayList h(AbstractC2377b abstractC2377b, Float f10, Float f11, InterfaceC1249l interfaceC1249l, InterfaceC1249l interfaceC1249l2, G scope) {
        kotlin.jvm.internal.l.g(abstractC2377b, "<this>");
        kotlin.jvm.internal.l.g(scope, "scope");
        ArrayList arrayList = new ArrayList();
        if ((abstractC2377b instanceof AbstractC2377b.C0220b) || (abstractC2377b instanceof AbstractC2377b.a)) {
            return arrayList;
        }
        if (abstractC2377b instanceof AbstractC2377b.c) {
            arrayList.add(C1699g.c(scope, null, null, new H(f10, interfaceC1249l, abstractC2377b, null), 3));
            arrayList.add(C1699g.c(scope, null, null, new I(f11, interfaceC1249l2, abstractC2377b, null), 3));
            return arrayList;
        }
        if (!(abstractC2377b instanceof AbstractC2377b.d)) {
            throw new p020ai.n();
        }
        arrayList.add(C1699g.c(scope, null, null, new J(f10, interfaceC1249l, abstractC2377b, null), 3));
        return arrayList;
    }

    public static int i(Context context, String str) {
        int iNoteProxyOpNoThrow;
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, iMyPid, iMyUid) != -1) {
            String strPermissionToOp = AppOpsManager.permissionToOp(str);
            if (strPermissionToOp != null) {
                if (packageName == null) {
                    String[] packagesForUid = context.getPackageManager().getPackagesForUid(iMyUid);
                    if (packagesForUid != null && packagesForUid.length > 0) {
                        packageName = packagesForUid[0];
                    }
                }
                int iMyUid2 = Process.myUid();
                String packageName2 = context.getPackageName();
                if (iMyUid2 == iMyUid && Objects.equals(packageName2, packageName)) {
                    AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService(AppOpsManager.class);
                    iNoteProxyOpNoThrow = appOpsManager == null ? 1 : appOpsManager.checkOpNoThrow(strPermissionToOp, Binder.getCallingUid(), packageName);
                    if (iNoteProxyOpNoThrow == 0) {
                        iNoteProxyOpNoThrow = appOpsManager != null ? appOpsManager.checkOpNoThrow(strPermissionToOp, iMyUid, context.getOpPackageName()) : 1;
                    }
                } else {
                    iNoteProxyOpNoThrow = ((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteProxyOpNoThrow(strPermissionToOp, packageName);
                }
                if (iNoteProxyOpNoThrow != 0) {
                    return -2;
                }
            }
            return 0;
        }
        return -1;
    }

    public static final C4981y j(String str, Enum[] values, String[] strArr, Annotation[][] annotationArr) {
        kotlin.jvm.internal.l.g(values, "values");
        C4980x c4980x = new C4980x(str, values.length);
        int length = values.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            Enum r10 = values[i10];
            int i12 = i11 + 1;
            String strName = (String) p042bi.n.W(i11, strArr);
            if (strName == null) {
                strName = r10.name();
            }
            c4980x.j(strName, false);
            Annotation[] annotationArr2 = (Annotation[]) p042bi.n.W(i11, annotationArr);
            if (annotationArr2 != null) {
                for (Annotation annotation : annotationArr2) {
                    c4980x.k(annotation);
                }
            }
            i10++;
            i11 = i12;
        }
        C4981y c4981y = new C4981y(str, values);
        c4981y.f58376b = c4980x;
        return c4981y;
    }

    public static final C4981y k(String str, Enum[] values) {
        kotlin.jvm.internal.l.g(values, "values");
        return new C4981y(str, values);
    }

    public static n0 l(p087dj.f fVar, InterfaceC1072e interfaceC1072e) {
        if (fVar == null) {
            b(19);
            throw null;
        }
        if (interfaceC1072e == null) {
            b(20);
            throw null;
        }
        Collection<InterfaceC1071d> collectionF = interfaceC1072e.f();
        if (collectionF.size() != 1) {
            return null;
        }
        for (n0 n0Var : collectionF.iterator().next().g()) {
            if (n0Var.getName().equals(fVar)) {
                return n0Var;
            }
        }
        return null;
    }

    public static final float m(float f10, List keyframes, float f11) {
        kotlin.jvm.internal.l.g(keyframes, "keyframes");
        if (keyframes.isEmpty()) {
            return f11;
        }
        if (keyframes.size() == 1) {
            return ((Number) keyframes.get(0)).floatValue();
        }
        if (f10 <= 0.0f) {
            return ((Number) p042bi.v.b0(keyframes)).floatValue();
        }
        if (f10 >= 1.0f) {
            return ((Number) p042bi.v.l0(keyframes)).floatValue();
        }
        int size = keyframes.size();
        float f12 = f10 * (size - 1);
        int iH = p425ui.j.h((int) f12, 0, size - 2);
        float f13 = f12 - iH;
        float fFloatValue = ((Number) keyframes.get(iH)).floatValue();
        return ((((Number) keyframes.get(iH + 1)).floatValue() - fFloatValue) * f13) + fFloatValue;
    }

    public static final boolean n(AbstractC6333z abstractC6333z) {
        kotlin.jvm.internal.l.g(abstractC6333z, "<this>");
        return abstractC6333z.K0() instanceof AbstractC6327t;
    }

    public static final J0 o(C1231c c1231c, float f10, InterfaceC1249l animationSpec, G scope) {
        kotlin.jvm.internal.l.g(c1231c, "<this>");
        kotlin.jvm.internal.l.g(animationSpec, "animationSpec");
        kotlin.jvm.internal.l.g(scope, "scope");
        return C1699g.c(scope, null, null, new K(c1231c, f10, animationSpec, null), 3);
    }

    public static final void p(C1231c c1231c, float f10, G scope) {
        kotlin.jvm.internal.l.g(c1231c, "<this>");
        kotlin.jvm.internal.l.g(scope, "scope");
        C1699g.c(scope, null, null, new L(c1231c, f10, null), 3);
    }

    public static final u q(p308oi.l lVar, p308oi.p pVar) {
        F7.w wVar = new F7.w(pVar, 1);
        kotlin.jvm.internal.l.e(lVar, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, Original of androidx.compose.runtime.saveable.ListSaverKt.listSaver?>");
        kotlin.jvm.internal.J.d(1, lVar);
        return new u(wVar, lVar);
    }

    public static final p426uj.H r(AbstractC6333z abstractC6333z) {
        kotlin.jvm.internal.l.g(abstractC6333z, "<this>");
        o0 o0VarK0 = abstractC6333z.K0();
        if (o0VarK0 instanceof AbstractC6327t) {
            return ((AbstractC6327t) o0VarK0).f77077b;
        }
        if (o0VarK0 instanceof p426uj.H) {
            return (p426uj.H) o0VarK0;
        }
        throw new p020ai.n();
    }

    public static LinkedHashSet s(p087dj.f fVar, Collection collection, Collection collection2, InterfaceC1072e interfaceC1072e, p348qj.r rVar, p151gj.l lVar, boolean z10) {
        if (fVar == null) {
            b(12);
            throw null;
        }
        if (collection == null) {
            b(13);
            throw null;
        }
        if (interfaceC1072e == null) {
            b(15);
            throw null;
        }
        if (rVar == null) {
            b(16);
            throw null;
        }
        if (lVar == null) {
            b(17);
            throw null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        lVar.h(fVar, collection, collection2, interfaceC1072e, new Oi.a(rVar, linkedHashSet, z10));
        return linkedHashSet;
    }

    public static LinkedHashSet t(p087dj.f fVar, AbstractCollection abstractCollection, Collection collection, InterfaceC1072e interfaceC1072e, p348qj.r rVar, p151gj.l lVar) {
        if (fVar == null) {
            b(0);
            throw null;
        }
        if (interfaceC1072e == null) {
            b(3);
            throw null;
        }
        if (rVar == null) {
            b(4);
            throw null;
        }
        if (lVar != null) {
            return s(fVar, abstractCollection, collection, interfaceC1072e, rVar, lVar, false);
        }
        b(5);
        throw null;
    }

    public static LinkedHashSet u(p087dj.f fVar, Collection collection, AbstractCollection abstractCollection, C2035n c2035n, Ji.i iVar, p151gj.l lVar) {
        if (fVar == null) {
            b(6);
            throw null;
        }
        if (collection == null) {
            b(7);
            throw null;
        }
        if (c2035n == null) {
            b(9);
            throw null;
        }
        if (iVar == null) {
            b(10);
            throw null;
        }
        if (lVar != null) {
            return s(fVar, collection, abstractCollection, c2035n, iVar, lVar, true);
        }
        b(11);
        throw null;
    }

    public static void v(AbstractC2377b abstractC2377b, Float f10, G scope) {
        M m10 = M.f21218a;
        kotlin.jvm.internal.l.g(abstractC2377b, "<this>");
        kotlin.jvm.internal.l.g(scope, "scope");
        ArrayList arrayList = new ArrayList();
        if ((abstractC2377b instanceof AbstractC2377b.C0220b) || (abstractC2377b instanceof AbstractC2377b.a)) {
            return;
        }
        if (abstractC2377b instanceof AbstractC2377b.c) {
            C1699g.c(scope, null, null, new N(arrayList, C1699g.c(scope, null, null, new P(f10, abstractC2377b, m10, null), 3), C1699g.c(scope, null, null, new Ta.Q(f10, abstractC2377b, m10, null), 3), m10, null), 3);
        } else {
            if (!(abstractC2377b instanceof AbstractC2377b.d)) {
                throw new p020ai.n();
            }
            arrayList.add(C1699g.c(scope, null, null, new O(f10, abstractC2377b, m10, null), 3));
        }
    }

    public static String w(Throwable th2) {
        kotlin.jvm.internal.l.g(th2, "<this>");
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th2.printStackTrace(printWriter);
        printWriter.flush();
        String string = stringWriter.toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        return string;
    }

    public static final p426uj.H x(AbstractC6333z abstractC6333z) {
        kotlin.jvm.internal.l.g(abstractC6333z, "<this>");
        o0 o0VarK0 = abstractC6333z.K0();
        if (o0VarK0 instanceof AbstractC6327t) {
            return ((AbstractC6327t) o0VarK0).f77078c;
        }
        if (o0VarK0 instanceof p426uj.H) {
            return (p426uj.H) o0VarK0;
        }
        throw new p020ai.n();
    }

    @Override // Re.Q
    public Object a() {
        return Long.valueOf(((L4) I4.f53457b.get()).i0());
    }
}
