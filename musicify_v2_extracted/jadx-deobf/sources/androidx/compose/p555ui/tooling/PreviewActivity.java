package androidx.compose.p555ui.tooling;

import android.content.Intent;
import android.os.Bundle;
import androidx.compose.p555ui.tooling.PreviewActivity;
import bi.C10077p;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import ni.C20885c;
import p035Bd.C0354c;
import p128Fj.C1471t;
import p128Fj.InterfaceC1460i;
import p149Gj.C1708A;
import p151H0.C1852h;
import p151H0.C1853i;
import p228Kf.C3300f;
import p254M1.InterfaceC3594a;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5550O0;
import p377S.C5605l;
import p377S.InterfaceC5555R0;
import p609e.ActivityC18198i;
import p628f.C18347f;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p822q0.C21840z0;
import p984z0.C25506A0;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25617r0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Landroidx/compose/ui/tooling/PreviewActivity;", "Le/i;", "<init>", "()V", "ui-tooling"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final class PreviewActivity extends ActivityC18198i {

    /* JADX INFO: renamed from: W */
    public static final /* synthetic */ int f30615W = 0;

    @Override // p609e.ActivityC18198i, p725k2.ActivityC19646f, android.app.Activity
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
        final String strM2879j0 = C1708A.m2879j0(stringExtra, '.');
        final String strM2875f0 = C1708A.m2875f0('.', stringExtra, stringExtra);
        String stringExtra2 = getIntent().getStringExtra("parameterProviderClassName");
        if (stringExtra2 == null) {
            C18347f.m24459a(this, new C1852h(-840626948, new InterfaceC21237p() { // from class: L1.d
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
                    InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    int i10 = PreviewActivity.f30615W;
                    if (interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                        C3431a.m5334b(strM2879j0, strM2875f0, interfaceC25604n, new Object[0]);
                    } else {
                        interfaceC25604n.mo31803I();
                    }
                    return Unit.f64582a;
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
                C19981l.m26523e(objNewInstance, "null cannot be cast to non-null type androidx.compose.ui.tooling.preview.PreviewParameterProvider<*>");
                InterfaceC3594a interfaceC3594a = (InterfaceC3594a) objNewInstance;
                if (intExtra < 0) {
                    InterfaceC1460i interfaceC1460iM5578a = interfaceC3594a.m5578a();
                    int count = interfaceC3594a.getCount();
                    Iterator it = interfaceC1460iM5578a.iterator();
                    array = new Object[count];
                    for (int i11 = 0; i11 < count; i11++) {
                        array[i11] = it.next();
                    }
                } else {
                    List listM568l = C0354c.m568l(C1471t.m2510B(interfaceC3594a.m5578a(), intExtra));
                    ArrayList arrayList = new ArrayList(C10077p.m14397A(listM568l, 10));
                    Iterator it2 = listM568l.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(C3300f.m5183j(it2.next()));
                    }
                    array = arrayList.toArray(new Object[0]);
                }
            } catch (C20885c unused2) {
                throw new IllegalStateException("Deploying Compose Previews with PreviewParameterProvider arguments requires adding a dependency to the kotlin-reflect library.\nConsider adding 'debugImplementation \"org.jetbrains.kotlin:kotlin-reflect:$kotlin_version\"' to the module's build.gradle.");
            }
        } else {
            array = new Object[0];
        }
        if (array.length > 1) {
            C18347f.m24459a(this, new C1852h(-861939235, new InterfaceC21237p() { // from class: L1.e
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int i12 = 0;
                    InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    int i13 = PreviewActivity.f30615W;
                    if (interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                        Object objMo31795A = interfaceC25604n.mo31795A();
                        if (objMo31795A == InterfaceC25604n.a.f87992a) {
                            objMo31795A = new C25506A0(0);
                            interfaceC25604n.mo31830t(objMo31795A);
                        }
                        final InterfaceC25617r0 interfaceC25617r0 = (InterfaceC25617r0) objMo31795A;
                        final Object[] objArr = array;
                        C1852h c1852hM3073c = C1853i.m3073c(958604965, true, new C3437g(objArr, i12, interfaceC25617r0), interfaceC25604n);
                        final String str = strM2879j0;
                        final String str2 = strM2875f0;
                        C21840z0.m28502a(null, null, null, null, null, c1852hM3073c, 0, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, C1853i.m3073c(57310875, true, new InterfaceC21238q() { // from class: L1.h
                            @Override // p803oi.InterfaceC21238q
                            public final Object invoke(Object obj3, Object obj4, Object obj5) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
                                InterfaceC5555R0 interfaceC5555R0 = (InterfaceC5555R0) obj3;
                                InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                int i14 = PreviewActivity.f30615W;
                                if ((iIntValue2 & 6) == 0) {
                                    iIntValue2 |= interfaceC25604n2.mo31809O(interfaceC5555R0) ? 4 : 2;
                                }
                                if (interfaceC25604n2.mo31829s(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                    InterfaceC4280i interfaceC4280iM8147e = C5550O0.m8147e(InterfaceC4280i.a.f14547a, interfaceC5555R0);
                                    InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                                    int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                                    InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                                    InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8147e, interfaceC25604n2);
                                    InterfaceC21000g.f68439I.getClass();
                                    C20956E.a aVar = InterfaceC21000g.a.f68441b;
                                    if (interfaceC25604n2.mo31821k() == null) {
                                        C4060K.m6155g();
                                        throw null;
                                    }
                                    interfaceC25604n2.mo31801G();
                                    if (interfaceC25604n2.mo31817g()) {
                                        interfaceC25604n2.mo31802H(aVar);
                                    } else {
                                        interfaceC25604n2.mo31828r();
                                    }
                                    C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                                    C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                                    C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                                    C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                                    C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                                    C3431a.m5334b(str, str2, interfaceC25604n2, objArr[interfaceC25617r0.mo31950p()]);
                                    interfaceC25604n2.mo31831u();
                                } else {
                                    interfaceC25604n2.mo31803I();
                                }
                                return Unit.f64582a;
                            }
                        }, interfaceC25604n), interfaceC25604n, 196608);
                    } else {
                        interfaceC25604n.mo31803I();
                    }
                    return Unit.f64582a;
                }
            }, true));
        } else {
            C18347f.m24459a(this, new C1852h(-1901447514, new InterfaceC21237p() { // from class: L1.f
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
                    InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    int i12 = PreviewActivity.f30615W;
                    if (interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                        Object[] objArr = array;
                        C3431a.m5334b(strM2879j0, strM2875f0, interfaceC25604n, Arrays.copyOf(objArr, objArr.length));
                    } else {
                        interfaceC25604n.mo31803I();
                    }
                    return Unit.f64582a;
                }
            }, true));
        }
    }
}
