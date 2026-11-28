package p037Bf;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import p279N5.C3874b0;
import p472We.C7477a;

/* JADX INFO: renamed from: Bf.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0388j {

    /* JADX INFO: renamed from: m */
    public static final C0386h f1332m = new C0386h(0.5f);

    /* JADX INFO: renamed from: a */
    public C0382d f1333a = new C0387i();

    /* JADX INFO: renamed from: b */
    public C0382d f1334b = new C0387i();

    /* JADX INFO: renamed from: c */
    public C0382d f1335c = new C0387i();

    /* JADX INFO: renamed from: d */
    public C0382d f1336d = new C0387i();

    /* JADX INFO: renamed from: e */
    public InterfaceC0381c f1337e = new C0379a(0.0f);

    /* JADX INFO: renamed from: f */
    public InterfaceC0381c f1338f = new C0379a(0.0f);

    /* JADX INFO: renamed from: g */
    public InterfaceC0381c f1339g = new C0379a(0.0f);

    /* JADX INFO: renamed from: h */
    public InterfaceC0381c f1340h = new C0379a(0.0f);

    /* JADX INFO: renamed from: i */
    public C0384f f1341i = new C0384f();

    /* JADX INFO: renamed from: j */
    public C0384f f1342j = new C0384f();

    /* JADX INFO: renamed from: k */
    public C0384f f1343k = new C0384f();

    /* JADX INFO: renamed from: l */
    public C0384f f1344l = new C0384f();

    /* JADX INFO: renamed from: Bf.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public C0382d f1345a = new C0387i();

        /* JADX INFO: renamed from: b */
        public C0382d f1346b = new C0387i();

        /* JADX INFO: renamed from: c */
        public C0382d f1347c = new C0387i();

        /* JADX INFO: renamed from: d */
        public C0382d f1348d = new C0387i();

        /* JADX INFO: renamed from: e */
        public InterfaceC0381c f1349e = new C0379a(0.0f);

        /* JADX INFO: renamed from: f */
        public InterfaceC0381c f1350f = new C0379a(0.0f);

        /* JADX INFO: renamed from: g */
        public InterfaceC0381c f1351g = new C0379a(0.0f);

        /* JADX INFO: renamed from: h */
        public InterfaceC0381c f1352h = new C0379a(0.0f);

        /* JADX INFO: renamed from: i */
        public C0384f f1353i = new C0384f();

        /* JADX INFO: renamed from: j */
        public C0384f f1354j = new C0384f();

        /* JADX INFO: renamed from: k */
        public C0384f f1355k = new C0384f();

        /* JADX INFO: renamed from: l */
        public C0384f f1356l = new C0384f();

        /* JADX INFO: renamed from: b */
        public static float m683b(C0382d c0382d) {
            if (c0382d instanceof C0387i) {
                ((C0387i) c0382d).getClass();
                return -1.0f;
            }
            if (c0382d instanceof C0383e) {
                ((C0383e) c0382d).getClass();
            }
            return -1.0f;
        }

        /* JADX INFO: renamed from: a */
        public final C0388j m684a() {
            C0388j c0388j = new C0388j();
            c0388j.f1333a = this.f1345a;
            c0388j.f1334b = this.f1346b;
            c0388j.f1335c = this.f1347c;
            c0388j.f1336d = this.f1348d;
            c0388j.f1337e = this.f1349e;
            c0388j.f1338f = this.f1350f;
            c0388j.f1339g = this.f1351g;
            c0388j.f1340h = this.f1352h;
            c0388j.f1341i = this.f1353i;
            c0388j.f1342j = this.f1354j;
            c0388j.f1343k = this.f1355k;
            c0388j.f1344l = this.f1356l;
            return c0388j;
        }

        /* JADX INFO: renamed from: c */
        public final void m685c(float f10) {
            m688f(f10);
            m689g(f10);
            m687e(f10);
            m686d(f10);
        }

        /* JADX INFO: renamed from: d */
        public final void m686d(float f10) {
            this.f1352h = new C0379a(f10);
        }

        /* JADX INFO: renamed from: e */
        public final void m687e(float f10) {
            this.f1351g = new C0379a(f10);
        }

        /* JADX INFO: renamed from: f */
        public final void m688f(float f10) {
            this.f1349e = new C0379a(f10);
        }

        /* JADX INFO: renamed from: g */
        public final void m689g(float f10) {
            this.f1350f = new C0379a(f10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static a m676a(Context context, int i10, int i11) {
        return m677b(context, i10, i11, new C0379a(0));
    }

    /* JADX INFO: renamed from: b */
    public static a m677b(Context context, int i10, int i11, InterfaceC0381c interfaceC0381c) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i10);
        if (i11 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i11);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(C7477a.f25357R);
        try {
            int i12 = typedArrayObtainStyledAttributes.getInt(0, 0);
            int i13 = typedArrayObtainStyledAttributes.getInt(3, i12);
            int i14 = typedArrayObtainStyledAttributes.getInt(4, i12);
            int i15 = typedArrayObtainStyledAttributes.getInt(2, i12);
            int i16 = typedArrayObtainStyledAttributes.getInt(1, i12);
            InterfaceC0381c interfaceC0381cM680e = m680e(typedArrayObtainStyledAttributes, 5, interfaceC0381c);
            InterfaceC0381c interfaceC0381cM680e2 = m680e(typedArrayObtainStyledAttributes, 8, interfaceC0381cM680e);
            InterfaceC0381c interfaceC0381cM680e3 = m680e(typedArrayObtainStyledAttributes, 9, interfaceC0381cM680e);
            InterfaceC0381c interfaceC0381cM680e4 = m680e(typedArrayObtainStyledAttributes, 7, interfaceC0381cM680e);
            InterfaceC0381c interfaceC0381cM680e5 = m680e(typedArrayObtainStyledAttributes, 6, interfaceC0381cM680e);
            a aVar = new a();
            C0382d c0382dM5958c = C3874b0.m5958c(i13);
            aVar.f1345a = c0382dM5958c;
            a.m683b(c0382dM5958c);
            aVar.f1349e = interfaceC0381cM680e2;
            C0382d c0382dM5958c2 = C3874b0.m5958c(i14);
            aVar.f1346b = c0382dM5958c2;
            a.m683b(c0382dM5958c2);
            aVar.f1350f = interfaceC0381cM680e3;
            C0382d c0382dM5958c3 = C3874b0.m5958c(i15);
            aVar.f1347c = c0382dM5958c3;
            a.m683b(c0382dM5958c3);
            aVar.f1351g = interfaceC0381cM680e4;
            C0382d c0382dM5958c4 = C3874b0.m5958c(i16);
            aVar.f1348d = c0382dM5958c4;
            a.m683b(c0382dM5958c4);
            aVar.f1352h = interfaceC0381cM680e5;
            return aVar;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: c */
    public static a m678c(Context context, AttributeSet attributeSet, int i10, int i11) {
        return m679d(context, attributeSet, i10, i11, new C0379a(0));
    }

    /* JADX INFO: renamed from: d */
    public static a m679d(Context context, AttributeSet attributeSet, int i10, int i11, InterfaceC0381c interfaceC0381c) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7477a.f25345F, i10, i11);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return m677b(context, resourceId, resourceId2, interfaceC0381c);
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC0381c m680e(TypedArray typedArray, int i10, InterfaceC0381c interfaceC0381c) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i10);
        if (typedValuePeekValue != null) {
            int i11 = typedValuePeekValue.type;
            if (i11 == 5) {
                return new C0379a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i11 == 6) {
                return new C0386h(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return interfaceC0381c;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m681f(RectF rectF) {
        boolean z10 = this.f1344l.getClass().equals(C0384f.class) && this.f1342j.getClass().equals(C0384f.class) && this.f1341i.getClass().equals(C0384f.class) && this.f1343k.getClass().equals(C0384f.class);
        float fMo650a = this.f1337e.mo650a(rectF);
        return z10 && ((this.f1338f.mo650a(rectF) > fMo650a ? 1 : (this.f1338f.mo650a(rectF) == fMo650a ? 0 : -1)) == 0 && (this.f1340h.mo650a(rectF) > fMo650a ? 1 : (this.f1340h.mo650a(rectF) == fMo650a ? 0 : -1)) == 0 && (this.f1339g.mo650a(rectF) > fMo650a ? 1 : (this.f1339g.mo650a(rectF) == fMo650a ? 0 : -1)) == 0) && ((this.f1334b instanceof C0387i) && (this.f1333a instanceof C0387i) && (this.f1335c instanceof C0387i) && (this.f1336d instanceof C0387i));
    }

    /* JADX INFO: renamed from: g */
    public final a m682g() {
        a aVar = new a();
        aVar.f1345a = new C0387i();
        aVar.f1346b = new C0387i();
        aVar.f1347c = new C0387i();
        aVar.f1348d = new C0387i();
        aVar.f1349e = new C0379a(0.0f);
        aVar.f1350f = new C0379a(0.0f);
        aVar.f1351g = new C0379a(0.0f);
        aVar.f1352h = new C0379a(0.0f);
        aVar.f1353i = new C0384f();
        aVar.f1354j = new C0384f();
        aVar.f1355k = new C0384f();
        new C0384f();
        aVar.f1345a = this.f1333a;
        aVar.f1346b = this.f1334b;
        aVar.f1347c = this.f1335c;
        aVar.f1348d = this.f1336d;
        aVar.f1349e = this.f1337e;
        aVar.f1350f = this.f1338f;
        aVar.f1351g = this.f1339g;
        aVar.f1352h = this.f1340h;
        aVar.f1353i = this.f1341i;
        aVar.f1354j = this.f1342j;
        aVar.f1355k = this.f1343k;
        aVar.f1356l = this.f1344l;
        return aVar;
    }
}
