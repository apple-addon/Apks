package a2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i extends d {

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f28740a;

        static {
            int[] iArr = new int[Z1.f.a.values().length];
            f28740a = iArr;
            try {
                iArr[Z1.f.a.SPREAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28740a[Z1.f.a.SPREAD_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f28740a[Z1.f.a.PACKED.ordinal()] = 3;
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
                fVar.b(it.next()).g();
            }
        }
        Z1.a aVar = null;
        Z1.a aVar2 = null;
        for (Object obj : arrayList) {
            Z1.a aVarB = fVar.b(obj);
            if (aVar2 == null) {
                Object obj2 = this.f27522N;
                if (obj2 != null) {
                    aVarB.o(obj2);
                    aVarB.k(this.l).m(this.f27561r);
                } else {
                    Object obj3 = this.f27523O;
                    if (obj3 != null) {
                        aVarB.f27542d0 = Z1.f.b.START_TO_END;
                        aVarB.f27523O = obj3;
                        aVarB.k(this.l).m(this.f27561r);
                    } else {
                        Object obj4 = this.f27518J;
                        if (obj4 != null) {
                            aVarB.o(obj4);
                            aVarB.k(this.f27553j).m(this.f27559p);
                        } else {
                            Object obj5 = this.f27519K;
                            if (obj5 != null) {
                                aVarB.f27542d0 = Z1.f.b.START_TO_END;
                                aVarB.f27523O = obj5;
                                aVarB.k(this.f27553j).m(this.f27559p);
                            } else {
                                String string = aVarB.f27535a.toString();
                                aVarB.o(0);
                                aVarB.l(Float.valueOf(w(string))).n(Float.valueOf(v(string)));
                            }
                        }
                    }
                }
                aVar2 = aVarB;
            }
            if (aVar != null) {
                String string2 = aVar.f27535a.toString();
                String string3 = aVarB.f27535a.toString();
                Object obj6 = aVarB.f27535a;
                aVar.f27542d0 = Z1.f.b.END_TO_START;
                aVar.f27524P = obj6;
                aVar.l(Float.valueOf(u(string2))).n(Float.valueOf(t(string2)));
                Object obj7 = aVar.f27535a;
                aVarB.f27542d0 = Z1.f.b.START_TO_END;
                aVarB.f27523O = obj7;
                aVarB.l(Float.valueOf(w(string3))).n(Float.valueOf(v(string3)));
            }
            String string4 = obj.toString();
            HashMap<String, Float> map = this.f28687o0;
            float fFloatValue = map.containsKey(string4) ? map.get(string4).floatValue() : -1.0f;
            if (fFloatValue != -1.0f) {
                aVarB.f27545f = fFloatValue;
            }
            aVar = aVarB;
        }
        if (aVar != null) {
            Object obj8 = this.f27524P;
            if (obj8 != null) {
                aVar.f27542d0 = Z1.f.b.END_TO_START;
                aVar.f27524P = obj8;
                aVar.k(this.f27556m).m(this.f27562s);
            } else {
                Object obj9 = this.f27525Q;
                if (obj9 != null) {
                    aVar.i(obj9);
                    aVar.k(this.f27556m).m(this.f27562s);
                } else {
                    Object obj10 = this.f27520L;
                    if (obj10 != null) {
                        aVar.f27542d0 = Z1.f.b.END_TO_START;
                        aVar.f27524P = obj10;
                        aVar.k(this.f27555k).m(this.f27560q);
                    } else {
                        Object obj11 = this.f27521M;
                        if (obj11 != null) {
                            aVar.i(obj11);
                            aVar.k(this.f27555k).m(this.f27560q);
                        } else {
                            String string5 = aVar.f27535a.toString();
                            aVar.i(0);
                            aVar.l(Float.valueOf(u(string5))).n(Float.valueOf(t(string5)));
                        }
                    }
                }
            }
        }
        if (aVar2 == null) {
            return;
        }
        float f10 = this.f28686n0;
        if (f10 != 0.5f) {
            aVar2.f27549h = f10;
        }
        int i10 = a.f28740a[this.f28692t0.ordinal()];
        if (i10 == 1) {
            aVar2.f27541d = 0;
        } else if (i10 == 2) {
            aVar2.f27541d = 1;
        } else {
            if (i10 != 3) {
                return;
            }
            aVar2.f27541d = 2;
        }
    }
}
