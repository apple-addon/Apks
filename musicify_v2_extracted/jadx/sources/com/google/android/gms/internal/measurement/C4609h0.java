package com.google.android.gms.internal.measurement;

import Ei.EnumC1073f;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ei.InterfaceC1088v;
import Re.C1906e;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.mediaapi.models.Concert;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import p426uj.AbstractC6333z;
import p482xh.C6856a;
import p482xh.C6861f;
import p482xh.C6862g;
import p482xh.C6863h;
import p482xh.C6870o;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4609h0 implements Re.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static C1906e f53765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static C4609h0 f53766b;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(p308oi.a aVar, p308oi.p pVar, p150gi.c cVar) {
        C6862g c6862g;
        if (cVar instanceof C6862g) {
            c6862g = (C6862g) cVar;
            int i10 = c6862g.f84018b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c6862g.f84018b = i10 - Integer.MIN_VALUE;
            } else {
                c6862g = new C6862g(cVar);
            }
        } else {
            c6862g = new C6862g(cVar);
        }
        Object obj = c6862g.f84017a;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c6862g.f84018b;
        try {
            if (i11 == 0) {
                p020ai.r.b(obj);
                C6863h c6863h = new C6863h(aVar, pVar, null);
                c6862g.f84018b = 1;
                if (Nj.H.e(c6863h, c6862g) == aVar2) {
                    return aVar2;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
        } catch (C6856a unused) {
        }
        return Unit.f62964a;
    }

    public static final Object c(C6870o c6870o, Object obj, float f10, p150gi.i iVar) {
        Object objB = c6870o.b(obj, K.O0.Default, new C6861f(c6870o, f10, null), iVar);
        return objB == p129fi.a.COROUTINE_SUSPENDED ? objB : Unit.f62964a;
    }

    public static final ArrayList d(List list, Collection oldValueParameters, InterfaceC1088v interfaceC1088v) {
        kotlin.jvm.internal.l.g(oldValueParameters, "oldValueParameters");
        list.size();
        oldValueParameters.size();
        ArrayList<Pair> arrayListU0 = p042bi.v.U0(list, oldValueParameters);
        ArrayList arrayList = new ArrayList(p042bi.p.A(arrayListU0, 10));
        for (Pair pair : arrayListU0) {
            AbstractC6333z abstractC6333z = (AbstractC6333z) pair.component1();
            Ei.n0 n0Var = (Ei.n0) pair.component2();
            int index = n0Var.getIndex();
            Fi.g annotations = n0Var.getAnnotations();
            p087dj.f name = n0Var.getName();
            kotlin.jvm.internal.l.f(name, "getName(...)");
            boolean zZ0 = n0Var.z0();
            boolean zP0 = n0Var.p0();
            boolean zM0 = n0Var.m0();
            AbstractC6333z abstractC6333zF = n0Var.t0() != null ? p232kj.d.j(interfaceC1088v).j().f(abstractC6333z) : null;
            Ei.b0 b0VarH = n0Var.h();
            kotlin.jvm.internal.l.f(b0VarH, "getSource(...)");
            arrayList.add(new Hi.e0(interfaceC1088v, null, index, annotations, name, abstractC6333z, zZ0, zP0, zM0, abstractC6333zF, b0VarH));
        }
        return arrayList;
    }

    public static final p169hi.b e(Enum[] entries) {
        kotlin.jvm.internal.l.g(entries, "entries");
        return new p169hi.b(entries);
    }

    public static final String f(Concert concert) {
        String title;
        kotlin.jvm.internal.l.g(concert, "<this>");
        MediaEntity artist = concert.getArtist();
        return (artist == null || (title = artist.getTitle()) == null) ? concert.getTitle() : title;
    }

    public static final Ri.T g(InterfaceC1072e interfaceC1072e) {
        InterfaceC1072e interfaceC1072e2;
        kotlin.jvm.internal.l.g(interfaceC1072e, "<this>");
        int i10 = p232kj.d.f62951a;
        Iterator<AbstractC6333z> it = interfaceC1072e.m().n0().b().iterator();
        while (true) {
            if (!it.hasNext()) {
                interfaceC1072e2 = null;
                break;
            }
            AbstractC6333z next = it.next();
            if (!Bi.m.y(next)) {
                InterfaceC1075h interfaceC1075hD = next.n0().d();
                int i11 = p151gj.h.f58874a;
                if (p151gj.h.n(interfaceC1075hD, EnumC1073f.CLASS) || p151gj.h.n(interfaceC1075hD, EnumC1073f.ENUM_CLASS)) {
                    kotlin.jvm.internal.l.e(interfaceC1075hD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    interfaceC1072e2 = (InterfaceC1072e) interfaceC1075hD;
                    break;
                }
            }
        }
        if (interfaceC1072e2 == null) {
            return null;
        }
        p288nj.l lVarJ0 = interfaceC1072e2.j0();
        Ri.T t9 = lVarJ0 instanceof Ri.T ? (Ri.T) lVarJ0 : null;
        return t9 == null ? g(interfaceC1072e2) : t9;
    }

    public static final void h(ComponentCallbacksC2867o componentCallbacksC2867o, String str, String... strArr) {
        kotlin.jvm.internal.l.g(componentCallbacksC2867o, "<this>");
        if (componentCallbacksC2867o.getChildFragmentManager().Q()) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable("bag_key_array", strArr);
        bundle.putString("MANAGE_SUBSCRIPTION_WEBVIEW_TITLE", str);
        bundle.putInt("fragment_requestcode", 1003);
        HashMap mapR = "purchase-history".equalsIgnoreCase(strArr.length == 0 ? null : strArr[strArr.length + (-1)]) ? p042bi.H.r(new Pair("android-enabled", "true")) : null;
        if (mapR != null) {
            bundle.putSerializable("request_params", mapR);
        }
        bundle.putBoolean("display_as_sheet", false);
        com.apple.android.music.settings.fragment.q qVar = new com.apple.android.music.settings.fragment.q();
        qVar.setArguments(bundle);
        qVar.show(componentCallbacksC2867o.getChildFragmentManager(), com.apple.android.music.settings.fragment.q.class.getSimpleName());
    }

    public static final void i(String str, p445vi.d baseClass) {
        String string;
        kotlin.jvm.internal.l.g(baseClass, "baseClass");
        String str2 = "in the polymorphic scope of '" + baseClass.i() + '\'';
        if (str == null) {
            string = J3.J.c('.', "Class discriminator was missing and no default serializers were registered ", str2);
        } else {
            StringBuilder sbB = A6.m.b("Serializer for subclass '", str, "' is not found ", str2, ".\nCheck if class with serial name '");
            G4.A.c(sbB, str, "' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '", str, "' has to be '@Serializable', and the base class '");
            sbB.append(baseClass.i());
            sbB.append("' has to be sealed and '@Serializable'.");
            string = sbB.toString();
        }
        throw new p044bk.i(string);
    }

    public static void j(Parcel parcel, int i10, Boolean bool) {
        if (bool == null) {
            return;
        }
        w(parcel, i10, 4);
        parcel.writeInt(bool.booleanValue() ? 1 : 0);
    }

    public static void k(Parcel parcel, int i10, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int iX = x(parcel, i10);
        parcel.writeBundle(bundle);
        y(parcel, iX);
    }

    public static void l(Parcel parcel, int i10, byte[] bArr) {
        if (bArr == null) {
            return;
        }
        int iX = x(parcel, i10);
        parcel.writeByteArray(bArr);
        y(parcel, iX);
    }

    public static void m(Parcel parcel, int i10, IBinder iBinder) {
        if (iBinder == null) {
            return;
        }
        int iX = x(parcel, i10);
        parcel.writeStrongBinder(iBinder);
        y(parcel, iX);
    }

    public static void n(Parcel parcel, int i10, int[] iArr) {
        if (iArr == null) {
            return;
        }
        int iX = x(parcel, i10);
        parcel.writeIntArray(iArr);
        y(parcel, iX);
    }

    public static void o(Parcel parcel, int i10, ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        int iX = x(parcel, i10);
        int size = arrayList.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            parcel.writeInt(((Integer) arrayList.get(i11)).intValue());
        }
        y(parcel, iX);
    }

    public static void p(Parcel parcel, int i10, Integer num) {
        if (num == null) {
            return;
        }
        w(parcel, i10, 4);
        parcel.writeInt(num.intValue());
    }

    public static void q(Parcel parcel, int i10, long[] jArr) {
        if (jArr == null) {
            return;
        }
        int iX = x(parcel, i10);
        parcel.writeLongArray(jArr);
        y(parcel, iX);
    }

    public static void r(Parcel parcel, int i10, Parcelable parcelable, int i11) {
        if (parcelable == null) {
            return;
        }
        int iX = x(parcel, i10);
        parcelable.writeToParcel(parcel, i11);
        y(parcel, iX);
    }

    public static void s(Parcel parcel, int i10, String str) {
        if (str == null) {
            return;
        }
        int iX = x(parcel, i10);
        parcel.writeString(str);
        y(parcel, iX);
    }

    public static void t(Parcel parcel, int i10, List list) {
        if (list == null) {
            return;
        }
        int iX = x(parcel, i10);
        parcel.writeStringList(list);
        y(parcel, iX);
    }

    public static void u(Parcel parcel, int i10, Parcelable[] parcelableArr, int i11) {
        if (parcelableArr == null) {
            return;
        }
        int iX = x(parcel, i10);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, i11);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        y(parcel, iX);
    }

    public static void v(Parcel parcel, int i10, List list) {
        if (list == null) {
            return;
        }
        int iX = x(parcel, i10);
        int size = list.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            Parcelable parcelable = (Parcelable) list.get(i11);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, 0);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        y(parcel, iX);
    }

    public static void w(Parcel parcel, int i10, int i11) {
        parcel.writeInt(i10 | (i11 << 16));
    }

    public static int x(Parcel parcel, int i10) {
        parcel.writeInt(i10 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static void y(Parcel parcel, int i10) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i10 - 4);
        parcel.writeInt(iDataPosition - i10);
        parcel.setDataPosition(iDataPosition);
    }

    @Override // Re.Q
    public Object a() {
        return Integer.valueOf((int) ((L4) I4.f53457b.get()).q0());
    }
}
