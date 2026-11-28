package Bf;

import N5.b0;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final h f1347m = new h(0.5f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f1348a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f1349b = new i();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f1350c = new i();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f1351d = new i();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f1352e = new Bf.a(0.0f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f1353f = new Bf.a(0.0f);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f1354g = new Bf.a(0.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f1355h = new Bf.a(0.0f);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f1356i = new f();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public f f1357j = new f();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f1358k = new f();
    public f l = new f();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public d f1359a = new i();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public d f1360b = new i();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public d f1361c = new i();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public d f1362d = new i();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public c f1363e = new Bf.a(0.0f);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public c f1364f = new Bf.a(0.0f);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public c f1365g = new Bf.a(0.0f);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public c f1366h = new Bf.a(0.0f);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public f f1367i = new f();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public f f1368j = new f();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public f f1369k = new f();
        public f l = new f();

        public static float b(d dVar) {
            if (dVar instanceof i) {
                ((i) dVar).getClass();
                return -1.0f;
            }
            if (dVar instanceof e) {
                ((e) dVar).getClass();
            }
            return -1.0f;
        }

        public final j a() {
            j jVar = new j();
            jVar.f1348a = this.f1359a;
            jVar.f1349b = this.f1360b;
            jVar.f1350c = this.f1361c;
            jVar.f1351d = this.f1362d;
            jVar.f1352e = this.f1363e;
            jVar.f1353f = this.f1364f;
            jVar.f1354g = this.f1365g;
            jVar.f1355h = this.f1366h;
            jVar.f1356i = this.f1367i;
            jVar.f1357j = this.f1368j;
            jVar.f1358k = this.f1369k;
            jVar.l = this.l;
            return jVar;
        }

        public final void c(float f10) {
            f(f10);
            g(f10);
            e(f10);
            d(f10);
        }

        public final void d(float f10) {
            this.f1366h = new Bf.a(f10);
        }

        public final void e(float f10) {
            this.f1365g = new Bf.a(f10);
        }

        public final void f(float f10) {
            this.f1363e = new Bf.a(f10);
        }

        public final void g(float f10) {
            this.f1364f = new Bf.a(f10);
        }
    }

    public static a a(Context context, int i10, int i11) {
        return b(context, i10, i11, new Bf.a(0));
    }

    public static a b(Context context, int i10, int i11, c cVar) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i10);
        if (i11 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i11);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(We.a.f25022R);
        try {
            int i12 = typedArrayObtainStyledAttributes.getInt(0, 0);
            int i13 = typedArrayObtainStyledAttributes.getInt(3, i12);
            int i14 = typedArrayObtainStyledAttributes.getInt(4, i12);
            int i15 = typedArrayObtainStyledAttributes.getInt(2, i12);
            int i16 = typedArrayObtainStyledAttributes.getInt(1, i12);
            c cVarE = e(typedArrayObtainStyledAttributes, 5, cVar);
            c cVarE2 = e(typedArrayObtainStyledAttributes, 8, cVarE);
            c cVarE3 = e(typedArrayObtainStyledAttributes, 9, cVarE);
            c cVarE4 = e(typedArrayObtainStyledAttributes, 7, cVarE);
            c cVarE5 = e(typedArrayObtainStyledAttributes, 6, cVarE);
            a aVar = new a();
            d dVarC = b0.c(i13);
            aVar.f1359a = dVarC;
            a.b(dVarC);
            aVar.f1363e = cVarE2;
            d dVarC2 = b0.c(i14);
            aVar.f1360b = dVarC2;
            a.b(dVarC2);
            aVar.f1364f = cVarE3;
            d dVarC3 = b0.c(i15);
            aVar.f1361c = dVarC3;
            a.b(dVarC3);
            aVar.f1365g = cVarE4;
            d dVarC4 = b0.c(i16);
            aVar.f1362d = dVarC4;
            a.b(dVarC4);
            aVar.f1366h = cVarE5;
            return aVar;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static a c(Context context, AttributeSet attributeSet, int i10, int i11) {
        return d(context, attributeSet, i10, i11, new Bf.a(0));
    }

    public static a d(Context context, AttributeSet attributeSet, int i10, int i11, c cVar) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, We.a.f25010F, i10, i11);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return b(context, resourceId, resourceId2, cVar);
    }

    public static c e(TypedArray typedArray, int i10, c cVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i10);
        if (typedValuePeekValue != null) {
            int i11 = typedValuePeekValue.type;
            if (i11 == 5) {
                return new Bf.a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i11 == 6) {
                return new h(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return cVar;
    }

    public final boolean f(RectF rectF) {
        boolean z10 = this.l.getClass().equals(f.class) && this.f1357j.getClass().equals(f.class) && this.f1356i.getClass().equals(f.class) && this.f1358k.getClass().equals(f.class);
        float fA = this.f1352e.a(rectF);
        return z10 && ((this.f1353f.a(rectF) > fA ? 1 : (this.f1353f.a(rectF) == fA ? 0 : -1)) == 0 && (this.f1355h.a(rectF) > fA ? 1 : (this.f1355h.a(rectF) == fA ? 0 : -1)) == 0 && (this.f1354g.a(rectF) > fA ? 1 : (this.f1354g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.f1349b instanceof i) && (this.f1348a instanceof i) && (this.f1350c instanceof i) && (this.f1351d instanceof i));
    }

    public final a g() {
        a aVar = new a();
        aVar.f1359a = new i();
        aVar.f1360b = new i();
        aVar.f1361c = new i();
        aVar.f1362d = new i();
        aVar.f1363e = new Bf.a(0.0f);
        aVar.f1364f = new Bf.a(0.0f);
        aVar.f1365g = new Bf.a(0.0f);
        aVar.f1366h = new Bf.a(0.0f);
        aVar.f1367i = new f();
        aVar.f1368j = new f();
        aVar.f1369k = new f();
        new f();
        aVar.f1359a = this.f1348a;
        aVar.f1360b = this.f1349b;
        aVar.f1361c = this.f1350c;
        aVar.f1362d = this.f1351d;
        aVar.f1363e = this.f1352e;
        aVar.f1364f = this.f1353f;
        aVar.f1365g = this.f1354g;
        aVar.f1366h = this.f1355h;
        aVar.f1367i = this.f1356i;
        aVar.f1368j = this.f1357j;
        aVar.f1369k = this.f1358k;
        aVar.l = this.l;
        return aVar;
    }
}
