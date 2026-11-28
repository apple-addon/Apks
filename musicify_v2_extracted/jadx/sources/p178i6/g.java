package p178i6;

import F9.i;
import F9.j;
import Nj.C;
import Oj.e;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.AbstractC2922u;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import jk.t;
import kotlin.jvm.internal.l;
import p042bi.H;
import p042bi.x;
import p198j6.c;
import p198j6.d;
import p198j6.f;
import p198j6.h;
import p198j6.k;
import p276n6.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final ColorDrawable f59585A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final Integer f59586B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final ColorDrawable f59587C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final d f59588D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final c f59589E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f59590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f59591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p219k6.a f59592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f59593d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bitmap.Config f59594e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f59595f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List<p238l6.c> f59596g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final m6.c.a f59597h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final t f59598i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p f59599j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f59600k;
    public final boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f59601m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f59602n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final b f59603o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final b f59604p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final b f59605q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C f59606r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final C f59607s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C f59608t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final C f59609u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final AbstractC2922u f59610v;
    public final h w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final f f59611x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final l f59612y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Integer f59613z;

    public g() {
        throw null;
    }

    public g(Context context, Object obj, p219k6.a aVar, String str, Bitmap.Config config, c cVar, List list, m6.c.a aVar2, t tVar, p pVar, boolean z10, boolean z11, boolean z12, boolean z13, b bVar, b bVar2, b bVar3, C c10, C c11, C c12, C c13, AbstractC2922u abstractC2922u, h hVar, f fVar, l lVar, Integer num, ColorDrawable colorDrawable, Integer num2, ColorDrawable colorDrawable2, d dVar, c cVar2) {
        this.f59590a = context;
        this.f59591b = obj;
        this.f59592c = aVar;
        this.f59593d = str;
        this.f59594e = config;
        this.f59595f = cVar;
        this.f59596g = list;
        this.f59597h = aVar2;
        this.f59598i = tVar;
        this.f59599j = pVar;
        this.f59600k = z10;
        this.l = z11;
        this.f59601m = z12;
        this.f59602n = z13;
        this.f59603o = bVar;
        this.f59604p = bVar2;
        this.f59605q = bVar3;
        this.f59606r = c10;
        this.f59607s = c11;
        this.f59608t = c12;
        this.f59609u = c13;
        this.f59610v = abstractC2922u;
        this.w = hVar;
        this.f59611x = fVar;
        this.f59612y = lVar;
        this.f59613z = num;
        this.f59585A = colorDrawable;
        this.f59586B = num2;
        this.f59587C = colorDrawable2;
        this.f59588D = dVar;
        this.f59589E = cVar2;
    }

    public static a a(g gVar) {
        Context context = gVar.f59590a;
        gVar.getClass();
        return new a(gVar, context);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return l.c(this.f59590a, gVar.f59590a) && l.c(this.f59591b, gVar.f59591b) && l.c(this.f59592c, gVar.f59592c) && l.c(this.f59593d, gVar.f59593d) && this.f59594e == gVar.f59594e && this.f59595f == gVar.f59595f && l.c(this.f59596g, gVar.f59596g) && l.c(this.f59597h, gVar.f59597h) && l.c(this.f59598i, gVar.f59598i) && l.c(this.f59599j, gVar.f59599j) && this.f59600k == gVar.f59600k && this.l == gVar.l && this.f59601m == gVar.f59601m && this.f59602n == gVar.f59602n && this.f59603o == gVar.f59603o && this.f59604p == gVar.f59604p && this.f59605q == gVar.f59605q && l.c(this.f59606r, gVar.f59606r) && l.c(this.f59607s, gVar.f59607s) && l.c(this.f59608t, gVar.f59608t) && l.c(this.f59609u, gVar.f59609u) && l.c(this.f59613z, gVar.f59613z) && l.c(this.f59585A, gVar.f59585A) && l.c(this.f59586B, gVar.f59586B) && l.c(this.f59587C, gVar.f59587C) && l.c(this.f59610v, gVar.f59610v) && l.c(this.w, gVar.w) && this.f59611x == gVar.f59611x && l.c(this.f59612y, gVar.f59612y) && l.c(this.f59588D, gVar.f59588D) && l.c(this.f59589E, gVar.f59589E);
    }

    public final int hashCode() {
        int iHashCode = (this.f59591b.hashCode() + (this.f59590a.hashCode() * 31)) * 31;
        p219k6.a aVar = this.f59592c;
        int iHashCode2 = (iHashCode + (aVar != null ? aVar.hashCode() : 0)) * 29791;
        String str = this.f59593d;
        int iHashCode3 = (this.f59612y.f59651a.hashCode() + ((this.f59611x.hashCode() + ((this.w.hashCode() + ((this.f59610v.hashCode() + ((this.f59609u.hashCode() + ((this.f59608t.hashCode() + ((this.f59607s.hashCode() + ((this.f59606r.hashCode() + ((this.f59605q.hashCode() + ((this.f59604p.hashCode() + ((this.f59603o.hashCode() + j.b(j.b(j.b(j.b((this.f59599j.f59665a.hashCode() + ((((this.f59597h.hashCode() + i.d((this.f59595f.hashCode() + ((this.f59594e.hashCode() + ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31)) * 961)) * 29791, 31, this.f59596g)) * 31) + Arrays.hashCode(this.f59598i.f61449a)) * 31)) * 31, 31, this.f59600k), 31, this.l), 31, this.f59601m), 31, this.f59602n)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 961;
        Integer num = this.f59613z;
        int iHashCode4 = (iHashCode3 + (num != null ? num.hashCode() : 0)) * 31;
        ColorDrawable colorDrawable = this.f59585A;
        int iHashCode5 = (iHashCode4 + (colorDrawable != null ? colorDrawable.hashCode() : 0)) * 31;
        Integer num2 = this.f59586B;
        int iHashCode6 = (iHashCode5 + (num2 != null ? num2.hashCode() : 0)) * 31;
        ColorDrawable colorDrawable2 = this.f59587C;
        return this.f59589E.hashCode() + ((this.f59588D.hashCode() + ((iHashCode6 + (colorDrawable2 != null ? colorDrawable2.hashCode() : 0)) * 29791)) * 31);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f59614a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c f59615b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f59616c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public p219k6.a f59617d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f59618e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public c f59619f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public List<? extends p238l6.c> f59620g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public m6.c.a f59621h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final t.a f59622i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final LinkedHashMap f59623j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final boolean f59624k;
        public Boolean l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final boolean f59625m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public l.a f59626n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public Integer f59627o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public ColorDrawable f59628p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public Integer f59629q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public ColorDrawable f59630r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public h f59631s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public f f59632t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public AbstractC2922u f59633u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public h f59634v;
        public f w;

        public a(Context context) {
            this.f59614a = context;
            this.f59615b = p276n6.f.f65739a;
            this.f59616c = null;
            this.f59617d = null;
            this.f59618e = null;
            this.f59619f = null;
            this.f59620g = x.f36258a;
            this.f59621h = null;
            this.f59622i = null;
            this.f59623j = null;
            this.f59624k = true;
            this.l = null;
            this.f59625m = true;
            this.f59626n = null;
            this.f59627o = null;
            this.f59628p = null;
            this.f59629q = null;
            this.f59630r = null;
            this.f59631s = null;
            this.f59632t = null;
            this.f59633u = null;
            this.f59634v = null;
            this.w = null;
        }

        public static void d(a aVar, String str, Object obj) {
            String string = obj != null ? obj.toString() : null;
            l.a aVar2 = aVar.f59626n;
            if (aVar2 == null) {
                aVar2 = new l.a();
                aVar.f59626n = aVar2;
            }
            aVar2.f59652a.put(str, new l.b(obj, string));
        }

        public final g a() {
            AbstractC2922u abstractC2922u;
            View view;
            ImageView.ScaleType scaleType;
            AbstractC2922u lifecycle;
            Object obj = this.f59616c;
            if (obj == null) {
                obj = i.f59635a;
            }
            Object obj2 = obj;
            p219k6.a aVar = this.f59617d;
            String str = this.f59618e;
            c cVar = this.f59615b;
            Bitmap.Config config = cVar.f59570g;
            c cVar2 = this.f59619f;
            if (cVar2 == null) {
                cVar2 = cVar.f59569f;
            }
            c cVar3 = cVar2;
            List<? extends p238l6.c> list = this.f59620g;
            m6.c.a aVar2 = this.f59621h;
            if (aVar2 == null) {
                aVar2 = cVar.f59568e;
            }
            m6.c.a aVar3 = aVar2;
            t.a aVar4 = this.f59622i;
            t tVarE = aVar4 != null ? aVar4.e() : null;
            if (tVarE == null) {
                tVarE = p276n6.g.f65743c;
            } else {
                Bitmap.Config[] configArr = p276n6.g.f65741a;
            }
            t tVar = tVarE;
            LinkedHashMap linkedHashMap = this.f59623j;
            p pVar = linkedHashMap != null ? new p(b.b(linkedHashMap)) : null;
            if (pVar == null) {
                pVar = p.f59664b;
            }
            p pVar2 = pVar;
            Boolean bool = this.l;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : this.f59615b.f59571h;
            this.f59615b.getClass();
            c cVar4 = this.f59615b;
            b bVar = cVar4.f59572i;
            b bVar2 = cVar4.f59573j;
            b bVar3 = cVar4.f59574k;
            e eVar = cVar4.f59564a;
            C c10 = cVar4.f59565b;
            C c11 = cVar4.f59566c;
            C c12 = cVar4.f59567d;
            AbstractC2922u abstractC2922u2 = this.f59633u;
            Context context = this.f59614a;
            if (abstractC2922u2 == null) {
                p219k6.a aVar5 = this.f59617d;
                Object context2 = aVar5 instanceof p219k6.b ? ((p219k6.b) aVar5).getView().getContext() : context;
                while (true) {
                    if (context2 instanceof androidx.lifecycle.C) {
                        lifecycle = ((androidx.lifecycle.C) context2).getLifecycle();
                        break;
                    }
                    if (!(context2 instanceof ContextWrapper)) {
                        lifecycle = null;
                        break;
                    }
                    context2 = ((ContextWrapper) context2).getBaseContext();
                }
                if (lifecycle == null) {
                    lifecycle = f.f59583b;
                }
                abstractC2922u = lifecycle;
            } else {
                abstractC2922u = abstractC2922u2;
            }
            h bVar4 = this.f59631s;
            if (bVar4 == null && (bVar4 = this.f59634v) == null) {
                p219k6.a aVar6 = this.f59617d;
                if (aVar6 instanceof p219k6.b) {
                    View view2 = ((p219k6.b) aVar6).getView();
                    bVar4 = ((view2 instanceof ImageView) && ((scaleType = ((ImageView) view2).getScaleType()) == ImageView.ScaleType.CENTER || scaleType == ImageView.ScaleType.MATRIX)) ? new d(p198j6.g.f60224c) : new p198j6.e(view2);
                } else {
                    bVar4 = new p198j6.b(context);
                }
            }
            h hVar = bVar4;
            f fVar = this.f59632t;
            if (fVar == null && (fVar = this.w) == null) {
                h hVar2 = this.f59631s;
                k kVar = hVar2 instanceof k ? (k) hVar2 : null;
                if (kVar == null || (view = kVar.getView()) == null) {
                    p219k6.a aVar7 = this.f59617d;
                    p219k6.b bVar5 = aVar7 instanceof p219k6.b ? (p219k6.b) aVar7 : null;
                    view = bVar5 != null ? bVar5.getView() : null;
                }
                if (view instanceof ImageView) {
                    Bitmap.Config[] configArr2 = p276n6.g.f65741a;
                    ImageView.ScaleType scaleType2 = ((ImageView) view).getScaleType();
                    int i10 = scaleType2 == null ? -1 : n6.g.a.f65745b[scaleType2.ordinal()];
                    fVar = (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) ? f.FIT : f.FILL;
                } else {
                    fVar = f.FIT;
                }
            }
            f fVar2 = fVar;
            l.a aVar8 = this.f59626n;
            l lVar = aVar8 != null ? new l(b.b(aVar8.f59652a)) : null;
            if (lVar == null) {
                lVar = l.f59650b;
            }
            return new g(this.f59614a, obj2, aVar, str, config, cVar3, list, aVar3, tVar, pVar2, this.f59624k, zBooleanValue, false, this.f59625m, bVar, bVar2, bVar3, eVar, c10, c11, c12, abstractC2922u, hVar, fVar2, lVar, this.f59627o, this.f59628p, this.f59629q, this.f59630r, new d(this.f59631s, this.f59632t, this.f59621h, this.f59619f, this.l), this.f59615b);
        }

        public final void b(boolean z10) {
            int i10 = z10 ? 100 : 0;
            this.f59621h = i10 > 0 ? new p257m6.a.C0771a(i10, 2) : m6.c.a.f65111a;
        }

        public final void c() {
            this.f59633u = null;
            this.f59634v = null;
            this.w = null;
        }

        public final void e(int i10, int i11) {
            this.f59631s = new d(new p198j6.g(new p198j6.a.C0719a(i10), new p198j6.a.C0719a(i11)));
            c();
        }

        public a(g gVar, Context context) {
            this.f59614a = context;
            this.f59615b = gVar.f59589E;
            this.f59616c = gVar.f59591b;
            this.f59617d = gVar.f59592c;
            this.f59618e = gVar.f59593d;
            d dVar = gVar.f59588D;
            dVar.getClass();
            this.f59619f = dVar.f59578d;
            this.f59620g = gVar.f59596g;
            this.f59621h = dVar.f59577c;
            this.f59622i = gVar.f59598i.f();
            this.f59623j = H.B(gVar.f59599j.f59665a);
            this.f59624k = gVar.f59600k;
            this.l = dVar.f59579e;
            this.f59625m = gVar.f59602n;
            l lVar = gVar.f59612y;
            lVar.getClass();
            this.f59626n = new l.a(lVar);
            this.f59627o = gVar.f59613z;
            this.f59628p = gVar.f59585A;
            this.f59629q = gVar.f59586B;
            this.f59630r = gVar.f59587C;
            this.f59631s = dVar.f59575a;
            this.f59632t = dVar.f59576b;
            if (gVar.f59590a == context) {
                this.f59633u = gVar.f59610v;
                this.f59634v = gVar.w;
                this.w = gVar.f59611x;
            } else {
                this.f59633u = null;
                this.f59634v = null;
                this.w = null;
            }
        }
    }
}
