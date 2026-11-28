package p541a2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import p519Z1.C8042a;
import p519Z1.C8047f;

/* JADX INFO: renamed from: a2.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8386i extends C8381d {

    /* JADX INFO: renamed from: a2.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f29148a;

        static {
            int[] iArr = new int[C8047f.a.values().length];
            f29148a = iArr;
            try {
                iArr[C8047f.a.SPREAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f29148a[C8047f.a.SPREAD_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f29148a[C8047f.a.PACKED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // p519Z1.C8045d, p519Z1.C8042a, p519Z1.InterfaceC8046e
    public final void apply() {
        C8047f c8047f;
        ArrayList<Object> arrayList = this.f27985m0;
        Iterator<Object> it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            c8047f = this.f27983k0;
            if (!zHasNext) {
                break;
            } else {
                c8047f.m10596b(it.next()).m10571g();
            }
        }
        C8042a c8042a = null;
        C8042a c8042a2 = null;
        for (Object obj : arrayList) {
            C8042a c8042aM10596b = c8047f.m10596b(obj);
            if (c8042a2 == null) {
                Object obj2 = this.f27910N;
                if (obj2 != null) {
                    c8042aM10596b.m10579o(obj2);
                    c8042aM10596b.mo10575k(this.f27944l).m10577m(this.f27950r);
                } else {
                    Object obj3 = this.f27911O;
                    if (obj3 != null) {
                        c8042aM10596b.f27930d0 = C8047f.b.START_TO_END;
                        c8042aM10596b.f27911O = obj3;
                        c8042aM10596b.mo10575k(this.f27944l).m10577m(this.f27950r);
                    } else {
                        Object obj4 = this.f27906J;
                        if (obj4 != null) {
                            c8042aM10596b.m10579o(obj4);
                            c8042aM10596b.mo10575k(this.f27941j).m10577m(this.f27948p);
                        } else {
                            Object obj5 = this.f27907K;
                            if (obj5 != null) {
                                c8042aM10596b.f27930d0 = C8047f.b.START_TO_END;
                                c8042aM10596b.f27911O = obj5;
                                c8042aM10596b.mo10575k(this.f27941j).m10577m(this.f27948p);
                            } else {
                                String string = c8042aM10596b.f27923a.toString();
                                c8042aM10596b.m10579o(0);
                                c8042aM10596b.mo10576l(Float.valueOf(m10899w(string))).m10578n(Float.valueOf(m10898v(string)));
                            }
                        }
                    }
                }
                c8042a2 = c8042aM10596b;
            }
            if (c8042a != null) {
                String string2 = c8042a.f27923a.toString();
                String string3 = c8042aM10596b.f27923a.toString();
                Object obj6 = c8042aM10596b.f27923a;
                c8042a.f27930d0 = C8047f.b.END_TO_START;
                c8042a.f27912P = obj6;
                c8042a.mo10576l(Float.valueOf(m10897u(string2))).m10578n(Float.valueOf(m10896t(string2)));
                Object obj7 = c8042a.f27923a;
                c8042aM10596b.f27930d0 = C8047f.b.START_TO_END;
                c8042aM10596b.f27911O = obj7;
                c8042aM10596b.mo10576l(Float.valueOf(m10899w(string3))).m10578n(Float.valueOf(m10898v(string3)));
            }
            String string4 = obj.toString();
            HashMap<String, Float> map = this.f29095o0;
            float fFloatValue = map.containsKey(string4) ? map.get(string4).floatValue() : -1.0f;
            if (fFloatValue != -1.0f) {
                c8042aM10596b.f27933f = fFloatValue;
            }
            c8042a = c8042aM10596b;
        }
        if (c8042a != null) {
            Object obj8 = this.f27912P;
            if (obj8 != null) {
                c8042a.f27930d0 = C8047f.b.END_TO_START;
                c8042a.f27912P = obj8;
                c8042a.mo10575k(this.f27945m).m10577m(this.f27951s);
            } else {
                Object obj9 = this.f27913Q;
                if (obj9 != null) {
                    c8042a.m10573i(obj9);
                    c8042a.mo10575k(this.f27945m).m10577m(this.f27951s);
                } else {
                    Object obj10 = this.f27908L;
                    if (obj10 != null) {
                        c8042a.f27930d0 = C8047f.b.END_TO_START;
                        c8042a.f27912P = obj10;
                        c8042a.mo10575k(this.f27943k).m10577m(this.f27949q);
                    } else {
                        Object obj11 = this.f27909M;
                        if (obj11 != null) {
                            c8042a.m10573i(obj11);
                            c8042a.mo10575k(this.f27943k).m10577m(this.f27949q);
                        } else {
                            String string5 = c8042a.f27923a.toString();
                            c8042a.m10573i(0);
                            c8042a.mo10576l(Float.valueOf(m10897u(string5))).m10578n(Float.valueOf(m10896t(string5)));
                        }
                    }
                }
            }
        }
        if (c8042a2 == null) {
            return;
        }
        float f10 = this.f29094n0;
        if (f10 != 0.5f) {
            c8042a2.f27937h = f10;
        }
        int i10 = a.f29148a[this.f29100t0.ordinal()];
        if (i10 == 1) {
            c8042a2.f27929d = 0;
        } else if (i10 == 2) {
            c8042a2.f27929d = 1;
        } else {
            if (i10 != 3) {
                return;
            }
            c8042a2.f27929d = 2;
        }
    }
}
