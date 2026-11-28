package p234L0;

import ai.C8537n;
import android.app.AppOpsManager;
import android.content.Context;
import android.os.Binder;
import android.os.Process;
import androidx.lifecycle.InterfaceC9131C;
import bi.C10075n;
import bi.C10083v;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import dj.C18167f;
import fk.C18583x;
import fk.C18585y;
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
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1136d;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1157n0;
import p116F7.C1340w;
import p170I.C2098c;
import p170I.InterfaceC2125l;
import p210Ji.C2937i;
import p292Nj.C4059J0;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p312Oi.C4520a;
import p371Re.InterfaceC5193Q;
import p375Ri.C5471n;
import p408Ta.AbstractC6399b;
import p408Ta.C6379H;
import p408Ta.C6380I;
import p408Ta.C6381J;
import p408Ta.C6382K;
import p408Ta.C6383L;
import p408Ta.C6384M;
import p408Ta.C6385N;
import p408Ta.C6386O;
import p408Ta.C6387P;
import p408Ta.C6388Q;
import p419U0.C6544d;
import p609e.C18184B;
import p609e.C18214y;
import p659gj.C18793l;
import p698ii.C19217b;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p838qj.InterfaceC22862r;
import p902ui.C23539j;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23594o0;
import p903uj.AbstractC23601t;
import p903uj.AbstractC23607z;

/* JADX INFO: renamed from: L0.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3408a implements InterfaceC5193Q {
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m5297b(int i10) {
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

    /* JADX INFO: renamed from: c */
    public static final CancellationException m5298c(String str, Throwable th2) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th2);
        return cancellationException;
    }

    /* JADX INFO: renamed from: d */
    public static final C6544d m5299d(long j10, long j11) {
        return new C6544d(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)), Float.intBitsToFloat((int) (j11 >> 32)), Float.intBitsToFloat((int) (j11 & 4294967295L)));
    }

    /* JADX INFO: renamed from: e */
    public static final C6544d m5300e(long j10, long j11) {
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        return new C6544d(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j11 >> 32)) + Float.intBitsToFloat(i10), Float.intBitsToFloat((int) (j11 & 4294967295L)) + Float.intBitsToFloat(i11));
    }

    /* JADX INFO: renamed from: f */
    public static void m5301f(C18214y c18214y, InterfaceC9131C interfaceC9131C, InterfaceC21233l interfaceC21233l) {
        C19981l.m26525g(c18214y, "<this>");
        C18184B c18184b = new C18184B(interfaceC21233l);
        if (interfaceC9131C != null) {
            c18214y.m24231a(interfaceC9131C, c18184b);
        } else {
            c18214y.m24232b(c18184b);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m5302g(Throwable th2, Throwable exception) {
        C19981l.m26525g(th2, "<this>");
        C19981l.m26525g(exception, "exception");
        if (th2 != exception) {
            C19217b.f61469a.mo25597a(th2, exception);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final ArrayList m5303h(AbstractC6399b abstractC6399b, Float f10, Float f11, InterfaceC2125l interfaceC2125l, InterfaceC2125l interfaceC2125l2, InterfaceC4052G scope) {
        C19981l.m26525g(abstractC6399b, "<this>");
        C19981l.m26525g(scope, "scope");
        ArrayList arrayList = new ArrayList();
        if ((abstractC6399b instanceof AbstractC6399b.b) || (abstractC6399b instanceof AbstractC6399b.a)) {
            return arrayList;
        }
        if (abstractC6399b instanceof AbstractC6399b.c) {
            arrayList.add(C4101g.m6221c(scope, null, null, new C6379H(f10, interfaceC2125l, abstractC6399b, null), 3));
            arrayList.add(C4101g.m6221c(scope, null, null, new C6380I(f11, interfaceC2125l2, abstractC6399b, null), 3));
            return arrayList;
        }
        if (!(abstractC6399b instanceof AbstractC6399b.d)) {
            throw new C8537n();
        }
        arrayList.add(C4101g.m6221c(scope, null, null, new C6381J(f10, interfaceC2125l, abstractC6399b, null), 3));
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public static int m5304i(Context context, String str) {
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

    /* JADX INFO: renamed from: j */
    public static final C18585y m5305j(String str, Enum[] values, String[] strArr, Annotation[][] annotationArr) {
        C19981l.m26525g(values, "values");
        C18583x c18583x = new C18583x(str, values.length);
        int length = values.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            Enum r10 = values[i10];
            int i12 = i11 + 1;
            String strName = (String) C10075n.m14363W(i11, strArr);
            if (strName == null) {
                strName = r10.name();
            }
            c18583x.m24721j(strName, false);
            Annotation[] annotationArr2 = (Annotation[]) C10075n.m14363W(i11, annotationArr);
            if (annotationArr2 != null) {
                for (Annotation annotation : annotationArr2) {
                    c18583x.m24722k(annotation);
                }
            }
            i10++;
            i11 = i12;
        }
        C18585y c18585y = new C18585y(str, values);
        c18585y.f59927b = c18583x;
        return c18585y;
    }

    /* JADX INFO: renamed from: k */
    public static final C18585y m5306k(String str, Enum[] values) {
        C19981l.m26525g(values, "values");
        return new C18585y(str, values);
    }

    /* JADX INFO: renamed from: l */
    public static InterfaceC1157n0 m5307l(C18167f c18167f, InterfaceC1138e interfaceC1138e) {
        if (c18167f == null) {
            m5297b(19);
            throw null;
        }
        if (interfaceC1138e == null) {
            m5297b(20);
            throw null;
        }
        Collection<InterfaceC1136d> collectionMo1224f = interfaceC1138e.mo1224f();
        if (collectionMo1224f.size() != 1) {
            return null;
        }
        for (InterfaceC1157n0 interfaceC1157n0 : collectionMo1224f.iterator().next().mo1855g()) {
            if (interfaceC1157n0.getName().equals(c18167f)) {
                return interfaceC1157n0;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public static final float m5308m(float f10, List keyframes, float f11) {
        C19981l.m26525g(keyframes, "keyframes");
        if (keyframes.isEmpty()) {
            return f11;
        }
        if (keyframes.size() == 1) {
            return ((Number) keyframes.get(0)).floatValue();
        }
        if (f10 <= 0.0f) {
            return ((Number) C10083v.m14446b0(keyframes)).floatValue();
        }
        if (f10 >= 1.0f) {
            return ((Number) C10083v.m14456l0(keyframes)).floatValue();
        }
        int size = keyframes.size();
        float f12 = f10 * (size - 1);
        int iM29860h = C23539j.m29860h((int) f12, 0, size - 2);
        float f13 = f12 - iM29860h;
        float fFloatValue = ((Number) keyframes.get(iM29860h)).floatValue();
        return ((((Number) keyframes.get(iM29860h + 1)).floatValue() - fFloatValue) * f13) + fFloatValue;
    }

    /* JADX INFO: renamed from: n */
    public static final boolean m5309n(AbstractC23607z abstractC23607z) {
        C19981l.m26525g(abstractC23607z, "<this>");
        return abstractC23607z.mo29958K0() instanceof AbstractC23601t;
    }

    /* JADX INFO: renamed from: o */
    public static final C4059J0 m5310o(C2098c c2098c, float f10, InterfaceC2125l animationSpec, InterfaceC4052G scope) {
        C19981l.m26525g(c2098c, "<this>");
        C19981l.m26525g(animationSpec, "animationSpec");
        C19981l.m26525g(scope, "scope");
        return C4101g.m6221c(scope, null, null, new C6382K(c2098c, f10, animationSpec, null), 3);
    }

    /* JADX INFO: renamed from: p */
    public static final void m5311p(C2098c c2098c, float f10, InterfaceC4052G scope) {
        C19981l.m26525g(c2098c, "<this>");
        C19981l.m26525g(scope, "scope");
        C4101g.m6221c(scope, null, null, new C6383L(c2098c, f10, null), 3);
    }

    /* JADX INFO: renamed from: q */
    public static final C3428u m5312q(InterfaceC21233l interfaceC21233l, InterfaceC21237p interfaceC21237p) {
        C1340w c1340w = new C1340w(interfaceC21237p, 1);
        C19981l.m26523e(interfaceC21233l, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, Original of androidx.compose.runtime.saveable.ListSaverKt.listSaver?>");
        C19968J.m26506d(1, interfaceC21233l);
        return new C3428u(c1340w, interfaceC21233l);
    }

    /* JADX INFO: renamed from: r */
    public static final AbstractC23547H m5313r(AbstractC23607z abstractC23607z) {
        C19981l.m26525g(abstractC23607z, "<this>");
        AbstractC23594o0 abstractC23594o0Mo29958K0 = abstractC23607z.mo29958K0();
        if (abstractC23594o0Mo29958K0 instanceof AbstractC23601t) {
            return ((AbstractC23601t) abstractC23594o0Mo29958K0).f78833b;
        }
        if (abstractC23594o0Mo29958K0 instanceof AbstractC23547H) {
            return (AbstractC23547H) abstractC23594o0Mo29958K0;
        }
        throw new C8537n();
    }

    /* JADX INFO: renamed from: s */
    public static LinkedHashSet m5314s(C18167f c18167f, Collection collection, Collection collection2, InterfaceC1138e interfaceC1138e, InterfaceC22862r interfaceC22862r, C18793l c18793l, boolean z10) {
        if (c18167f == null) {
            m5297b(12);
            throw null;
        }
        if (collection == null) {
            m5297b(13);
            throw null;
        }
        if (interfaceC1138e == null) {
            m5297b(15);
            throw null;
        }
        if (interfaceC22862r == null) {
            m5297b(16);
            throw null;
        }
        if (c18793l == null) {
            m5297b(17);
            throw null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        c18793l.m24970h(c18167f, collection, collection2, interfaceC1138e, new C4520a(interfaceC22862r, linkedHashSet, z10));
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: t */
    public static LinkedHashSet m5315t(C18167f c18167f, AbstractCollection abstractCollection, Collection collection, InterfaceC1138e interfaceC1138e, InterfaceC22862r interfaceC22862r, C18793l c18793l) {
        if (c18167f == null) {
            m5297b(0);
            throw null;
        }
        if (interfaceC1138e == null) {
            m5297b(3);
            throw null;
        }
        if (interfaceC22862r == null) {
            m5297b(4);
            throw null;
        }
        if (c18793l != null) {
            return m5314s(c18167f, abstractCollection, collection, interfaceC1138e, interfaceC22862r, c18793l, false);
        }
        m5297b(5);
        throw null;
    }

    /* JADX INFO: renamed from: u */
    public static LinkedHashSet m5316u(C18167f c18167f, Collection collection, AbstractCollection abstractCollection, C5471n c5471n, C2937i c2937i, C18793l c18793l) {
        if (c18167f == null) {
            m5297b(6);
            throw null;
        }
        if (collection == null) {
            m5297b(7);
            throw null;
        }
        if (c5471n == null) {
            m5297b(9);
            throw null;
        }
        if (c2937i == null) {
            m5297b(10);
            throw null;
        }
        if (c18793l != null) {
            return m5314s(c18167f, collection, abstractCollection, c5471n, c2937i, c18793l, true);
        }
        m5297b(11);
        throw null;
    }

    /* JADX INFO: renamed from: v */
    public static void m5317v(AbstractC6399b abstractC6399b, Float f10, InterfaceC4052G scope) {
        C6384M c6384m = C6384M.f21483a;
        C19981l.m26525g(abstractC6399b, "<this>");
        C19981l.m26525g(scope, "scope");
        ArrayList arrayList = new ArrayList();
        if ((abstractC6399b instanceof AbstractC6399b.b) || (abstractC6399b instanceof AbstractC6399b.a)) {
            return;
        }
        if (abstractC6399b instanceof AbstractC6399b.c) {
            C4101g.m6221c(scope, null, null, new C6385N(arrayList, C4101g.m6221c(scope, null, null, new C6387P(f10, abstractC6399b, c6384m, null), 3), C4101g.m6221c(scope, null, null, new C6388Q(f10, abstractC6399b, c6384m, null), 3), c6384m, null), 3);
        } else {
            if (!(abstractC6399b instanceof AbstractC6399b.d)) {
                throw new C8537n();
            }
            arrayList.add(C4101g.m6221c(scope, null, null, new C6386O(f10, abstractC6399b, c6384m, null), 3));
        }
    }

    /* JADX INFO: renamed from: w */
    public static String m5318w(Throwable th2) {
        C19981l.m26525g(th2, "<this>");
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th2.printStackTrace(printWriter);
        printWriter.flush();
        String string = stringWriter.toString();
        C19981l.m26524f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: x */
    public static final AbstractC23547H m5319x(AbstractC23607z abstractC23607z) {
        C19981l.m26525g(abstractC23607z, "<this>");
        AbstractC23594o0 abstractC23594o0Mo29958K0 = abstractC23607z.mo29958K0();
        if (abstractC23594o0Mo29958K0 instanceof AbstractC23601t) {
            return ((AbstractC23601t) abstractC23594o0Mo29958K0).f78834c;
        }
        if (abstractC23594o0Mo29958K0 instanceof AbstractC23547H) {
            return (AbstractC23547H) abstractC23594o0Mo29958K0;
        }
        throw new C8537n();
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        return Long.valueOf(((InterfaceC17012L4) C16991I4.f54898b.get()).mo20930i0());
    }
}
