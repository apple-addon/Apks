package com.google.android.gms.internal.measurement;

import ai.C8541r;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.ComponentCallbacksC9028o;
import bi.C10056H;
import bi.C10077p;
import bi.C10083v;
import com.apple.android.music.mediaapi.models.Concert;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.settings.fragment.C14810q;
import dj.C18167f;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p040Bi.AbstractC0422m;
import p106Ei.EnumC1140f;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1157n0;
import p106Ei.InterfaceC1168v;
import p127Fi.InterfaceC1441g;
import p134G4.C1505A;
import p168Hi.C2011e0;
import p195J3.C2462J;
import p212K.EnumC2970O0;
import p292Nj.C4054H;
import p371Re.C5266e;
import p371Re.InterfaceC5193Q;
import p375Ri.C5455T;
import p569bk.C10097i;
import p659gj.C18789h;
import p679hi.C18962b;
import p738kj.C19955d;
import p782nj.InterfaceC20897l;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p903uj.AbstractC23607z;
import p958xh.C25160a;
import p958xh.C25166f;
import p958xh.C25167g;
import p958xh.C25168h;
import p958xh.C25175o;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17167h0 implements InterfaceC5193Q {

    /* JADX INFO: renamed from: a */
    public static C5266e f55209a;

    /* JADX INFO: renamed from: b */
    public static C17167h0 f55210b;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static final Object m21474b(InterfaceC21222a interfaceC21222a, InterfaceC21237p interfaceC21237p, AbstractC18775c abstractC18775c) {
        C25167g c25167g;
        if (abstractC18775c instanceof C25167g) {
            c25167g = (C25167g) abstractC18775c;
            int i10 = c25167g.f85876b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25167g.f85876b = i10 - Integer.MIN_VALUE;
            } else {
                c25167g = new C25167g(abstractC18775c);
            }
        } else {
            c25167g = new C25167g(abstractC18775c);
        }
        Object obj = c25167g.f85875a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c25167g.f85876b;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj);
                C25168h c25168h = new C25168h(interfaceC21222a, interfaceC21237p, null);
                c25167g.f85876b = 1;
                if (C4054H.m6146e(c25168h, c25167g) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
        } catch (C25160a unused) {
        }
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: c */
    public static final Object m21475c(C25175o c25175o, Object obj, float f10, AbstractC18781i abstractC18781i) {
        Object objM31298b = c25175o.m31298b(obj, EnumC2970O0.Default, new C25166f(c25175o, f10, null), abstractC18781i);
        return objM31298b == EnumC18475a.COROUTINE_SUSPENDED ? objM31298b : Unit.f64582a;
    }

    /* JADX INFO: renamed from: d */
    public static final ArrayList m21476d(List list, Collection oldValueParameters, InterfaceC1168v interfaceC1168v) {
        C19981l.m26525g(oldValueParameters, "oldValueParameters");
        list.size();
        oldValueParameters.size();
        ArrayList<Pair> arrayListM14439U0 = C10083v.m14439U0(list, oldValueParameters);
        ArrayList arrayList = new ArrayList(C10077p.m14397A(arrayListM14439U0, 10));
        for (Pair pair : arrayListM14439U0) {
            AbstractC23607z abstractC23607z = (AbstractC23607z) pair.component1();
            InterfaceC1157n0 interfaceC1157n0 = (InterfaceC1157n0) pair.component2();
            int index = interfaceC1157n0.getIndex();
            InterfaceC1441g annotations = interfaceC1157n0.getAnnotations();
            C18167f name = interfaceC1157n0.getName();
            C19981l.m26524f(name, "getName(...)");
            boolean zMo1908z0 = interfaceC1157n0.mo1908z0();
            boolean zMo1905p0 = interfaceC1157n0.mo1905p0();
            boolean zMo1904m0 = interfaceC1157n0.mo1904m0();
            AbstractC23607z abstractC23607zM774f = interfaceC1157n0.mo1907t0() != null ? C19955d.m26456j(interfaceC1168v).mo1816j().m774f(abstractC23607z) : null;
            InterfaceC1133b0 interfaceC1133b0Mo1225h = interfaceC1157n0.mo1225h();
            C19981l.m26524f(interfaceC1133b0Mo1225h, "getSource(...)");
            arrayList.add(new C2011e0(interfaceC1168v, null, index, annotations, name, abstractC23607z, zMo1908z0, zMo1905p0, zMo1904m0, abstractC23607zM774f, interfaceC1133b0Mo1225h));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public static final C18962b m21477e(Enum[] entries) {
        C19981l.m26525g(entries, "entries");
        return new C18962b(entries);
    }

    /* JADX INFO: renamed from: f */
    public static final String m21478f(Concert concert) {
        String title;
        C19981l.m26525g(concert, "<this>");
        MediaEntity artist = concert.getArtist();
        return (artist == null || (title = artist.getTitle()) == null) ? concert.getTitle() : title;
    }

    /* JADX INFO: renamed from: g */
    public static final C5455T m21479g(InterfaceC1138e interfaceC1138e) {
        InterfaceC1138e interfaceC1138e2;
        C19981l.m26525g(interfaceC1138e, "<this>");
        int i10 = C19955d.f64569a;
        Iterator<AbstractC23607z> it = interfaceC1138e.mo1865m().mo25157n0().mo3337b().iterator();
        while (true) {
            if (!it.hasNext()) {
                interfaceC1138e2 = null;
                break;
            }
            AbstractC23607z next = it.next();
            if (!AbstractC0422m.m769y(next)) {
                InterfaceC1144h interfaceC1144hMo1235d = next.mo25157n0().mo1235d();
                int i11 = C18789h.f60434a;
                if (C18789h.m24938n(interfaceC1144hMo1235d, EnumC1140f.CLASS) || C18789h.m24938n(interfaceC1144hMo1235d, EnumC1140f.ENUM_CLASS)) {
                    C19981l.m26523e(interfaceC1144hMo1235d, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    interfaceC1138e2 = (InterfaceC1138e) interfaceC1144hMo1235d;
                    break;
                }
            }
        }
        if (interfaceC1138e2 == null) {
            return null;
        }
        InterfaceC20897l interfaceC20897lMo1228j0 = interfaceC1138e2.mo1228j0();
        C5455T c5455t = interfaceC20897lMo1228j0 instanceof C5455T ? (C5455T) interfaceC20897lMo1228j0 : null;
        return c5455t == null ? m21479g(interfaceC1138e2) : c5455t;
    }

    /* JADX INFO: renamed from: h */
    public static final void m21480h(ComponentCallbacksC9028o componentCallbacksC9028o, String str, String... strArr) {
        C19981l.m26525g(componentCallbacksC9028o, "<this>");
        if (componentCallbacksC9028o.getChildFragmentManager().m12166Q()) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable("bag_key_array", strArr);
        bundle.putString("MANAGE_SUBSCRIPTION_WEBVIEW_TITLE", str);
        bundle.putInt("fragment_requestcode", 1003);
        HashMap mapM14323r = "purchase-history".equalsIgnoreCase(strArr.length == 0 ? null : strArr[strArr.length + (-1)]) ? C10056H.m14323r(new Pair("android-enabled", "true")) : null;
        if (mapM14323r != null) {
            bundle.putSerializable("request_params", mapM14323r);
        }
        bundle.putBoolean("display_as_sheet", false);
        C14810q c14810q = new C14810q();
        c14810q.setArguments(bundle);
        c14810q.show(componentCallbacksC9028o.getChildFragmentManager(), C14810q.class.getSimpleName());
    }

    /* JADX INFO: renamed from: i */
    public static final void m21481i(String str, InterfaceC23815d baseClass) {
        String string;
        C19981l.m26525g(baseClass, "baseClass");
        String str2 = "in the polymorphic scope of '" + baseClass.mo26515i() + '\'';
        if (str == null) {
            string = C2462J.m3878c('.', "Class discriminator was missing and no default serializers were registered ", str2);
        } else {
            StringBuilder sbM226b = C0087m.m226b("Serializer for subclass '", str, "' is not found ", str2, ".\nCheck if class with serial name '");
            C1505A.m2596c(sbM226b, str, "' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '", str, "' has to be '@Serializable', and the base class '");
            sbM226b.append(baseClass.mo26515i());
            sbM226b.append("' has to be sealed and '@Serializable'.");
            string = sbM226b.toString();
        }
        throw new C10097i(string);
    }

    /* JADX INFO: renamed from: j */
    public static void m21482j(Parcel parcel, int i10, Boolean bool) {
        if (bool == null) {
            return;
        }
        m21495w(parcel, i10, 4);
        parcel.writeInt(bool.booleanValue() ? 1 : 0);
    }

    /* JADX INFO: renamed from: k */
    public static void m21483k(Parcel parcel, int i10, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int iM21496x = m21496x(parcel, i10);
        parcel.writeBundle(bundle);
        m21497y(parcel, iM21496x);
    }

    /* JADX INFO: renamed from: l */
    public static void m21484l(Parcel parcel, int i10, byte[] bArr) {
        if (bArr == null) {
            return;
        }
        int iM21496x = m21496x(parcel, i10);
        parcel.writeByteArray(bArr);
        m21497y(parcel, iM21496x);
    }

    /* JADX INFO: renamed from: m */
    public static void m21485m(Parcel parcel, int i10, IBinder iBinder) {
        if (iBinder == null) {
            return;
        }
        int iM21496x = m21496x(parcel, i10);
        parcel.writeStrongBinder(iBinder);
        m21497y(parcel, iM21496x);
    }

    /* JADX INFO: renamed from: n */
    public static void m21486n(Parcel parcel, int i10, int[] iArr) {
        if (iArr == null) {
            return;
        }
        int iM21496x = m21496x(parcel, i10);
        parcel.writeIntArray(iArr);
        m21497y(parcel, iM21496x);
    }

    /* JADX INFO: renamed from: o */
    public static void m21487o(Parcel parcel, int i10, ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        int iM21496x = m21496x(parcel, i10);
        int size = arrayList.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            parcel.writeInt(((Integer) arrayList.get(i11)).intValue());
        }
        m21497y(parcel, iM21496x);
    }

    /* JADX INFO: renamed from: p */
    public static void m21488p(Parcel parcel, int i10, Integer num) {
        if (num == null) {
            return;
        }
        m21495w(parcel, i10, 4);
        parcel.writeInt(num.intValue());
    }

    /* JADX INFO: renamed from: q */
    public static void m21489q(Parcel parcel, int i10, long[] jArr) {
        if (jArr == null) {
            return;
        }
        int iM21496x = m21496x(parcel, i10);
        parcel.writeLongArray(jArr);
        m21497y(parcel, iM21496x);
    }

    /* JADX INFO: renamed from: r */
    public static void m21490r(Parcel parcel, int i10, Parcelable parcelable, int i11) {
        if (parcelable == null) {
            return;
        }
        int iM21496x = m21496x(parcel, i10);
        parcelable.writeToParcel(parcel, i11);
        m21497y(parcel, iM21496x);
    }

    /* JADX INFO: renamed from: s */
    public static void m21491s(Parcel parcel, int i10, String str) {
        if (str == null) {
            return;
        }
        int iM21496x = m21496x(parcel, i10);
        parcel.writeString(str);
        m21497y(parcel, iM21496x);
    }

    /* JADX INFO: renamed from: t */
    public static void m21492t(Parcel parcel, int i10, List list) {
        if (list == null) {
            return;
        }
        int iM21496x = m21496x(parcel, i10);
        parcel.writeStringList(list);
        m21497y(parcel, iM21496x);
    }

    /* JADX INFO: renamed from: u */
    public static void m21493u(Parcel parcel, int i10, Parcelable[] parcelableArr, int i11) {
        if (parcelableArr == null) {
            return;
        }
        int iM21496x = m21496x(parcel, i10);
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
        m21497y(parcel, iM21496x);
    }

    /* JADX INFO: renamed from: v */
    public static void m21494v(Parcel parcel, int i10, List list) {
        if (list == null) {
            return;
        }
        int iM21496x = m21496x(parcel, i10);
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
        m21497y(parcel, iM21496x);
    }

    /* JADX INFO: renamed from: w */
    public static void m21495w(Parcel parcel, int i10, int i11) {
        parcel.writeInt(i10 | (i11 << 16));
    }

    /* JADX INFO: renamed from: x */
    public static int m21496x(Parcel parcel, int i10) {
        parcel.writeInt(i10 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    /* JADX INFO: renamed from: y */
    public static void m21497y(Parcel parcel, int i10) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i10 - 4);
        parcel.writeInt(iDataPosition - i10);
        parcel.setDataPosition(iDataPosition);
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        return Integer.valueOf((int) ((InterfaceC17012L4) C16991I4.f54898b.get()).mo20946q0());
    }
}
