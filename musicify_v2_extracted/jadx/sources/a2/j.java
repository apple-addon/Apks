package a2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j extends d {

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f28741a;

        static {
            int[] iArr = new int[Z1.f.a.values().length];
            f28741a = iArr;
            try {
                iArr[Z1.f.a.SPREAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28741a[Z1.f.a.SPREAD_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f28741a[Z1.f.a.PACKED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // Z1.d, Z1.a, Z1.e
    public final void apply() {
        Z1.f fVar;
        ArrayList<Object> arrayList = this.f27594m0;
        Iterator<Object> it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            fVar = this.f27592k0;
            if (!zHasNext) {
                break;
            } else {
                fVar.b(it.next()).h();
            }
        }
        Z1.a aVar = null;
        Z1.a aVar2 = null;
        for (Object obj : arrayList) {
            Z1.a aVarB = fVar.b(obj);
            if (aVar2 == null) {
                Object obj2 = this.f27526R;
                if (obj2 != null) {
                    aVarB.p(obj2);
                    aVarB.k(this.f27557n).m(this.f27563t);
                } else {
                    Object obj3 = this.f27527S;
                    if (obj3 != null) {
                        aVarB.f27542d0 = Z1.f.b.TOP_TO_BOTTOM;
                        aVarB.f27527S = obj3;
                        aVarB.k(this.f27557n).m(this.f27563t);
                    } else {
                        String string = aVarB.f27535a.toString();
                        aVarB.p(0);
                        aVarB.l(Float.valueOf(w(string))).n(Float.valueOf(v(string)));
                    }
                }
                aVar2 = aVarB;
            }
            if (aVar != null) {
                String string2 = aVar.f27535a.toString();
                String string3 = aVarB.f27535a.toString();
                Object obj4 = aVarB.f27535a;
                aVar.f27542d0 = Z1.f.b.BOTTOM_TO_TOP;
                aVar.f27529U = obj4;
                aVar.l(Float.valueOf(u(string2))).n(Float.valueOf(t(string2)));
                Object obj5 = aVar.f27535a;
                aVarB.f27542d0 = Z1.f.b.TOP_TO_BOTTOM;
                aVarB.f27527S = obj5;
                aVarB.l(Float.valueOf(w(string3))).n(Float.valueOf(v(string3)));
            }
            String string4 = obj.toString();
            HashMap<String, Float> map = this.f28687o0;
            float fFloatValue = map.containsKey(string4) ? map.get(string4).floatValue() : -1.0f;
            if (fFloatValue != -1.0f) {
                aVarB.f27547g = fFloatValue;
            }
            aVar = aVarB;
        }
        if (aVar != null) {
            Object obj6 = this.f27529U;
            if (obj6 != null) {
                aVar.f27542d0 = Z1.f.b.BOTTOM_TO_TOP;
                aVar.f27529U = obj6;
                aVar.k(this.f27558o).m(this.f27564u);
            } else {
                Object obj7 = this.f27530V;
                if (obj7 != null) {
                    aVar.e(obj7);
                    aVar.k(this.f27558o).m(this.f27564u);
                } else {
                    String string5 = aVar.f27535a.toString();
                    aVar.e(0);
                    aVar.l(Float.valueOf(u(string5))).n(Float.valueOf(t(string5)));
                }
            }
        }
        if (aVar2 == null) {
            return;
        }
        float f10 = this.f28686n0;
        if (f10 != 0.5f) {
            aVar2.f27551i = f10;
        }
        int i10 = a.f28741a[this.f28692t0.ordinal()];
        if (i10 == 1) {
            aVar2.f27543e = 0;
        } else if (i10 == 2) {
            aVar2.f27543e = 1;
        } else {
            if (i10 != 3) {
                return;
            }
            aVar2.f27543e = 2;
        }
    }
}
