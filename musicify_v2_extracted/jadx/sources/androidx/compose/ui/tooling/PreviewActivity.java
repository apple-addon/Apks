package androidx.compose.ui.tooling;

import Bd.c;
import Fj.t;
import Gj.A;
import H0.h;
import M1.a;
import Nj.K;
import S.C2076l;
import S.O0;
import S.R0;
import android.content.Intent;
import android.os.Bundle;
import androidx.compose.ui.tooling.PreviewActivity;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p089e.i;
import p110f.f;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p308oi.q;
import p331q0.C5797z0;
import p506z0.A0;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC6996r0;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/tooling/PreviewActivity;", "Le/i;", "<init>", "()V", "ui-tooling"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PreviewActivity extends i {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ int f30175W = 0;

    @Override // p089e.i, p215k2.f, android.app.Activity
    public final void onCreate(Bundle bundle) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        String stringExtra;
        Class<?> cls;
        final Object[] array;
        super.onCreate(bundle);
        if ((getApplicationInfo().flags & 2) == 0) {
            finish();
            return;
        }
        Intent intent = getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra("composable")) == null) {
            return;
        }
        final String strJ0 = A.j0(stringExtra, '.');
        final String strF0 = A.f0('.', stringExtra, stringExtra);
        String stringExtra2 = getIntent().getStringExtra("parameterProviderClassName");
        if (stringExtra2 == null) {
            f.a(this, new h(-840626948, new p() { // from class: L1.d
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
                    InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    int i10 = PreviewActivity.f30175W;
                    if (interfaceC6988n.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                        a.b(strJ0, strF0, interfaceC6988n, new Object[0]);
                    } else {
                        interfaceC6988n.I();
                    }
                    return Unit.f62964a;
                }
            }, true));
            return;
        }
        Constructor<?> constructor = null;
        try {
            cls = Class.forName(stringExtra2);
        } catch (ClassNotFoundException unused) {
            cls = null;
        }
        int intExtra = getIntent().getIntExtra("parameterProviderIndex", -1);
        if (cls != null) {
            try {
                Constructor<?>[] constructors = cls.getConstructors();
                int length = constructors.length;
                Constructor<?> constructor2 = null;
                int i10 = 0;
                boolean z10 = false;
                while (true) {
                    if (i10 >= length) {
                        if (!z10) {
                            break;
                        }
                        constructor = constructor2;
                        break;
                    } else {
                        Constructor<?> constructor3 = constructors[i10];
                        if (constructor3.getParameterTypes().length == 0) {
                            if (z10) {
                                break;
                            }
                            z10 = true;
                            constructor2 = constructor3;
                        }
                        i10++;
                    }
                }
                if (constructor == null) {
                    throw new IllegalArgumentException("PreviewParameterProvider constructor can not have parameters");
                }
                constructor.setAccessible(true);
                Object objNewInstance = constructor.newInstance(new Object[0]);
                l.e(objNewInstance, "null cannot be cast to non-null type androidx.compose.ui.tooling.preview.PreviewParameterProvider<*>");
                a aVar = (a) objNewInstance;
                if (intExtra < 0) {
                    Fj.i iVarA = aVar.a();
                    int count = aVar.getCount();
                    Iterator it = iVarA.iterator();
                    array = new Object[count];
                    for (int i11 = 0; i11 < count; i11++) {
                        array[i11] = it.next();
                    }
                } else {
                    List listL = c.l(t.B(aVar.a(), intExtra));
                    ArrayList arrayList = new ArrayList(p042bi.p.A(listL, 10));
                    Iterator it2 = listL.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(Kf.f.j(it2.next()));
                    }
                    array = arrayList.toArray(new Object[0]);
                }
            } catch (p287ni.c unused2) {
                throw new IllegalStateException("Deploying Compose Previews with PreviewParameterProvider arguments requires adding a dependency to the kotlin-reflect library.\nConsider adding 'debugImplementation \"org.jetbrains.kotlin:kotlin-reflect:$kotlin_version\"' to the module's build.gradle.");
            }
        } else {
            array = new Object[0];
        }
        if (array.length > 1) {
            f.a(this, new h(-861939235, new p() { // from class: L1.e
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int i12 = 0;
                    InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    int i13 = PreviewActivity.f30175W;
                    if (interfaceC6988n.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                        Object objA = interfaceC6988n.A();
                        if (objA == InterfaceC6988n.a.f86081a) {
                            objA = new A0(0);
                            interfaceC6988n.t(objA);
                        }
                        final InterfaceC6996r0 interfaceC6996r0 = (InterfaceC6996r0) objA;
                        final Object[] objArr = array;
                        H0.h hVarC = H0.i.c(958604965, true, new g(objArr, i12, interfaceC6996r0), interfaceC6988n);
                        final String str = strJ0;
                        final String str2 = strF0;
                        C5797z0.a(null, null, null, null, null, hVarC, 0, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, H0.i.c(57310875, true, new q() { // from class: L1.h
                            @Override // p308oi.q
                            public final Object invoke(Object obj3, Object obj4, Object obj5) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
                                R0 r10 = (R0) obj3;
                                InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                int i14 = PreviewActivity.f30175W;
                                if ((iIntValue2 & 6) == 0) {
                                    iIntValue2 |= interfaceC6988n2.O(r10) ? 4 : 2;
                                }
                                if (interfaceC6988n2.s(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                    O0.i iVarE = O0.e(O0.i.a.f14365a, r10);
                                    InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
                                    int iHashCode = Long.hashCode(interfaceC6988n2.m());
                                    J0 j0Q = interfaceC6988n2.q();
                                    O0.i iVarC = O0.h.c(iVarE, interfaceC6988n2);
                                    InterfaceC5563g.f66765I.getClass();
                                    E.a aVar2 = InterfaceC5563g.a.f66767b;
                                    if (interfaceC6988n2.k() == null) {
                                        K.g();
                                        throw null;
                                    }
                                    interfaceC6988n2.G();
                                    if (interfaceC6988n2.g()) {
                                        interfaceC6988n2.H(aVar2);
                                    } else {
                                        interfaceC6988n2.r();
                                    }
                                    H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                                    H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                                    H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                                    H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
                                    H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                                    a.b(str, str2, interfaceC6988n2, objArr[interfaceC6996r0.p()]);
                                    interfaceC6988n2.u();
                                } else {
                                    interfaceC6988n2.I();
                                }
                                return Unit.f62964a;
                            }
                        }, interfaceC6988n), interfaceC6988n, 196608);
                    } else {
                        interfaceC6988n.I();
                    }
                    return Unit.f62964a;
                }
            }, true));
        } else {
            f.a(this, new h(-1901447514, new p() { // from class: L1.f
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
                    InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    int i12 = PreviewActivity.f30175W;
                    if (interfaceC6988n.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                        Object[] objArr = array;
                        a.b(strJ0, strF0, interfaceC6988n, Arrays.copyOf(objArr, objArr.length));
                    } else {
                        interfaceC6988n.I();
                    }
                    return Unit.f62964a;
                }
            }, true));
        }
    }
}
