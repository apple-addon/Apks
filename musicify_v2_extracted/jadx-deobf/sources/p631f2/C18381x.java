package p631f2;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Rect;
import android.util.Xml;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.widget.C8837a;
import androidx.constraintlayout.widget.C8839c;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.apple.android.music.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;
import p003A3.RunnableC0054i;
import p253M0.C3578k;
import p479X1.C7576c;
import p650g2.C18632d;

/* JADX INFO: renamed from: f2.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18381x {

    /* JADX INFO: renamed from: a */
    public int f59345a;

    /* JADX INFO: renamed from: e */
    public int f59349e;

    /* JADX INFO: renamed from: f */
    public final C18364g f59350f;

    /* JADX INFO: renamed from: g */
    public final C8839c.a f59351g;

    /* JADX INFO: renamed from: j */
    public int f59354j;

    /* JADX INFO: renamed from: k */
    public String f59355k;

    /* JADX INFO: renamed from: o */
    public final Context f59359o;

    /* JADX INFO: renamed from: b */
    public int f59346b = -1;

    /* JADX INFO: renamed from: c */
    public boolean f59347c = false;

    /* JADX INFO: renamed from: d */
    public int f59348d = 0;

    /* JADX INFO: renamed from: h */
    public int f59352h = -1;

    /* JADX INFO: renamed from: i */
    public int f59353i = -1;

    /* JADX INFO: renamed from: l */
    public int f59356l = 0;

    /* JADX INFO: renamed from: m */
    public String f59357m = null;

    /* JADX INFO: renamed from: n */
    public int f59358n = -1;

    /* JADX INFO: renamed from: p */
    public int f59360p = -1;

    /* JADX INFO: renamed from: q */
    public int f59361q = -1;

    /* JADX INFO: renamed from: r */
    public int f59362r = -1;

    /* JADX INFO: renamed from: s */
    public int f59363s = -1;

    /* JADX INFO: renamed from: t */
    public int f59364t = -1;

    /* JADX INFO: renamed from: u */
    public int f59365u = -1;

    /* JADX INFO: renamed from: f2.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final int f59366a;

        /* JADX INFO: renamed from: b */
        public final int f59367b;

        /* JADX INFO: renamed from: c */
        public final C18371n f59368c;

        /* JADX INFO: renamed from: d */
        public final int f59369d;

        /* JADX INFO: renamed from: f */
        public final C18382y f59371f;

        /* JADX INFO: renamed from: g */
        public final Interpolator f59372g;

        /* JADX INFO: renamed from: i */
        public float f59374i;

        /* JADX INFO: renamed from: j */
        public float f59375j;

        /* JADX INFO: renamed from: m */
        public final boolean f59378m;

        /* JADX INFO: renamed from: e */
        public final C3578k f59370e = new C3578k();

        /* JADX INFO: renamed from: h */
        public boolean f59373h = false;

        /* JADX INFO: renamed from: l */
        public final Rect f59377l = new Rect();

        /* JADX INFO: renamed from: k */
        public long f59376k = System.nanoTime();

        public a(C18382y c18382y, C18371n c18371n, int i10, int i11, int i12, Interpolator interpolator, int i13, int i14) {
            this.f59378m = false;
            this.f59371f = c18382y;
            this.f59368c = c18371n;
            this.f59369d = i11;
            if (c18382y.f59382d == null) {
                c18382y.f59382d = new ArrayList<>();
            }
            c18382y.f59382d.add(this);
            this.f59372g = interpolator;
            this.f59366a = i13;
            this.f59367b = i14;
            if (i12 == 3) {
                this.f59378m = true;
            }
            this.f59375j = i10 == 0 ? Float.MAX_VALUE : 1.0f / i10;
            m24548a();
        }

        /* JADX INFO: renamed from: a */
        public final void m24548a() {
            boolean z10 = this.f59373h;
            C18382y c18382y = this.f59371f;
            Interpolator interpolator = this.f59372g;
            C18371n c18371n = this.f59368c;
            int i10 = this.f59367b;
            int i11 = this.f59366a;
            if (!z10) {
                long jNanoTime = System.nanoTime();
                long j10 = jNanoTime - this.f59376k;
                this.f59376k = jNanoTime;
                float f10 = (((float) (j10 * 1.0E-6d)) * this.f59375j) + this.f59374i;
                this.f59374i = f10;
                if (f10 >= 1.0f) {
                    this.f59374i = 1.0f;
                }
                boolean zM24485d = c18371n.m24485d(interpolator == null ? this.f59374i : interpolator.getInterpolation(this.f59374i), jNanoTime, this.f59370e, c18371n.f59125b);
                if (this.f59374i >= 1.0f) {
                    if (i11 != -1) {
                        c18371n.f59125b.setTag(i11, Long.valueOf(System.nanoTime()));
                    }
                    if (i10 != -1) {
                        c18371n.f59125b.setTag(i10, null);
                    }
                    if (!this.f59378m) {
                        c18382y.f59383e.add(this);
                    }
                }
                if (this.f59374i < 1.0f || zM24485d) {
                    c18382y.f59379a.invalidate();
                    return;
                }
                return;
            }
            long jNanoTime2 = System.nanoTime();
            long j11 = jNanoTime2 - this.f59376k;
            this.f59376k = jNanoTime2;
            float f11 = this.f59374i - (((float) (j11 * 1.0E-6d)) * this.f59375j);
            this.f59374i = f11;
            if (f11 < 0.0f) {
                this.f59374i = 0.0f;
            }
            float interpolation = this.f59374i;
            if (interpolator != null) {
                interpolation = interpolator.getInterpolation(interpolation);
            }
            boolean zM24485d2 = c18371n.m24485d(interpolation, jNanoTime2, this.f59370e, c18371n.f59125b);
            if (this.f59374i <= 0.0f) {
                if (i11 != -1) {
                    c18371n.f59125b.setTag(i11, Long.valueOf(System.nanoTime()));
                }
                if (i10 != -1) {
                    c18371n.f59125b.setTag(i10, null);
                }
                c18382y.f59383e.add(this);
            }
            if (this.f59374i > 0.0f || zM24485d2) {
                c18382y.f59379a.invalidate();
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m24549b() {
            this.f59373h = true;
            int i10 = this.f59369d;
            if (i10 != -1) {
                this.f59375j = i10 == 0 ? Float.MAX_VALUE : 1.0f / i10;
            }
            this.f59371f.f59379a.invalidate();
            this.f59376k = System.nanoTime();
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007e  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public C18381x(Context context, XmlResourceParser xmlResourceParser) {
        byte b10;
        this.f59359o = context;
        try {
            int eventType = xmlResourceParser.getEventType();
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlResourceParser.getName();
                    switch (name.hashCode()) {
                        case -1962203927:
                            if (!name.equals("ConstraintOverride")) {
                                b10 = -1;
                            } else {
                                b10 = 2;
                            }
                            break;
                        case -1239391468:
                            if (!name.equals("KeyFrameSet")) {
                                b10 = -1;
                            } else {
                                b10 = 1;
                            }
                            break;
                        case 61998586:
                            if (!name.equals("ViewTransition")) {
                                b10 = -1;
                            } else {
                                b10 = 0;
                            }
                            break;
                        case 366511058:
                            if (!name.equals("CustomMethod")) {
                                b10 = -1;
                            } else {
                                b10 = 4;
                            }
                            break;
                        case 1791837707:
                            if (!name.equals("CustomAttribute")) {
                                b10 = -1;
                            } else {
                                b10 = 3;
                            }
                            break;
                        default:
                            b10 = -1;
                            break;
                    }
                    if (b10 == 0) {
                        m24547d(context, xmlResourceParser);
                    } else if (b10 == 1) {
                        this.f59350f = new C18364g(context, xmlResourceParser);
                    } else if (b10 == 2) {
                        this.f59351g = C8839c.m11560d(context, xmlResourceParser);
                    } else if (b10 == 3 || b10 == 4) {
                        C8837a.m11546d(context, xmlResourceParser, this.f59351g.f30750g);
                    } else {
                        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
                        stackTraceElement.getFileName();
                        stackTraceElement.getLineNumber();
                        stackTraceElement.getMethodName();
                        xmlResourceParser.getLineNumber();
                    }
                } else if (eventType == 3 && "ViewTransition".equals(xmlResourceParser.getName())) {
                    return;
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m24544a(C18382y c18382y, C18374q c18374q, int i10, C8839c c8839c, View... viewArr) {
        Interpolator interpolatorLoadInterpolator;
        Interpolator interpolator;
        if (this.f59347c) {
            return;
        }
        int i11 = this.f59349e;
        C18364g c18364g = this.f59350f;
        if (i11 == 2) {
            View view = viewArr[0];
            C18371n c18371n = new C18371n(view);
            C18375r c18375r = c18371n.f59129f;
            c18375r.f59260c = 0.0f;
            c18375r.f59261d = 0.0f;
            c18371n.f59123H = true;
            c18375r.m24524n(view.getX(), view.getY(), view.getWidth(), view.getHeight());
            c18371n.f59130g.m24524n(view.getX(), view.getY(), view.getWidth(), view.getHeight());
            C18369l c18369l = c18371n.f59131h;
            c18369l.getClass();
            view.getX();
            view.getY();
            view.getWidth();
            view.getHeight();
            c18369l.m24479e(view);
            C18369l c18369l2 = c18371n.f59132i;
            c18369l2.getClass();
            view.getX();
            view.getY();
            view.getWidth();
            view.getHeight();
            c18369l2.m24479e(view);
            ArrayList<AbstractC18361d> arrayList = c18364g.f59047a.get(-1);
            if (arrayList != null) {
                c18371n.f59146w.addAll(arrayList);
            }
            int width = c18374q.getWidth();
            int height = c18374q.getHeight();
            System.nanoTime();
            c18371n.m24487g(width, height);
            int i12 = this.f59352h;
            int i13 = this.f59353i;
            int i14 = this.f59346b;
            Context context = c18374q.getContext();
            int i15 = this.f59356l;
            if (i15 == -2) {
                interpolatorLoadInterpolator = AnimationUtils.loadInterpolator(context, this.f59358n);
            } else if (i15 == -1) {
                interpolatorLoadInterpolator = new InterpolatorC18380w(C7576c.m10067c(this.f59357m));
            } else if (i15 == 0) {
                interpolatorLoadInterpolator = new AccelerateDecelerateInterpolator();
            } else if (i15 == 1) {
                interpolatorLoadInterpolator = new AccelerateInterpolator();
            } else if (i15 == 2) {
                interpolatorLoadInterpolator = new DecelerateInterpolator();
            } else if (i15 == 4) {
                interpolatorLoadInterpolator = new BounceInterpolator();
            } else {
                if (i15 != 5) {
                    if (i15 != 6) {
                        interpolator = null;
                    } else {
                        interpolatorLoadInterpolator = new AnticipateInterpolator();
                    }
                    new a(c18382y, c18371n, i12, i13, i14, interpolator, this.f59360p, this.f59361q);
                    return;
                }
                interpolatorLoadInterpolator = new OvershootInterpolator();
            }
            interpolator = interpolatorLoadInterpolator;
            new a(c18382y, c18371n, i12, i13, i14, interpolator, this.f59360p, this.f59361q);
            return;
        }
        C8839c.a aVar = this.f59351g;
        if (i11 == 1) {
            for (int i16 : c18374q.getConstraintSetIds()) {
                if (i16 != i10) {
                    C18376s c18376s = c18374q.f59175U;
                    C8839c c8839cM24527b = c18376s == null ? null : c18376s.m24527b(i16);
                    for (View view2 : viewArr) {
                        C8839c.a aVarM11573j = c8839cM24527b.m11573j(view2.getId());
                        if (aVar != null) {
                            C8839c.a.C26088a c26088a = aVar.f30751h;
                            if (c26088a != null) {
                                c26088a.m11584e(aVarM11573j);
                            }
                            aVarM11573j.f30750g.putAll(aVar.f30750g);
                        }
                    }
                }
            }
        }
        C8839c c8839c2 = new C8839c();
        HashMap<Integer, C8839c.a> map = c8839c2.f30743f;
        map.clear();
        for (Integer num : c8839c.f30743f.keySet()) {
            C8839c.a aVar2 = c8839c.f30743f.get(num);
            if (aVar2 != null) {
                map.put(num, aVar2.clone());
            }
        }
        for (View view3 : viewArr) {
            C8839c.a aVarM11573j2 = c8839c2.m11573j(view3.getId());
            if (aVar != null) {
                C8839c.a.C26088a c26088a2 = aVar.f30751h;
                if (c26088a2 != null) {
                    c26088a2.m11584e(aVarM11573j2);
                }
                aVarM11573j2.f30750g.putAll(aVar.f30750g);
            }
        }
        c18374q.m24496H(i10, c8839c2);
        c18374q.m24496H(R.id.view_transition, c8839c);
        c18374q.m24492D(R.id.view_transition);
        C18376s.b bVar = new C18376s.b(c18374q.f59175U, i10);
        for (View view4 : viewArr) {
            int i17 = this.f59352h;
            if (i17 != -1) {
                bVar.f59298h = Math.max(i17, 8);
            }
            bVar.f59306p = this.f59348d;
            int i18 = this.f59356l;
            String str = this.f59357m;
            int i19 = this.f59358n;
            bVar.f59295e = i18;
            bVar.f59296f = str;
            bVar.f59297g = i19;
            int id2 = view4.getId();
            if (c18364g != null) {
                ArrayList<AbstractC18361d> arrayList2 = c18364g.f59047a.get(-1);
                C18364g c18364g2 = new C18364g();
                Iterator<AbstractC18361d> it = arrayList2.iterator();
                while (it.hasNext()) {
                    AbstractC18361d abstractC18361dClone = it.next().clone();
                    abstractC18361dClone.f59007b = id2;
                    c18364g2.m24472b(abstractC18361dClone);
                }
                bVar.f59301k.add(c18364g2);
            }
        }
        c18374q.setTransition(bVar);
        RunnableC0054i runnableC0054i = new RunnableC0054i(this, 2, viewArr);
        c18374q.m24498r(1.0f);
        c18374q.f59182Y0 = runnableC0054i;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m24545b(View view) {
        int i10 = this.f59362r;
        boolean z10 = i10 == -1 || view.getTag(i10) != null;
        int i11 = this.f59363s;
        return z10 && (i11 == -1 || view.getTag(i11) == null);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m24546c(View view) {
        String str;
        if (view == null) {
            return false;
        }
        if ((this.f59354j == -1 && this.f59355k == null) || !m24545b(view)) {
            return false;
        }
        if (view.getId() == this.f59354j) {
            return true;
        }
        return this.f59355k != null && (view.getLayoutParams() instanceof ConstraintLayout.C8835b) && (str = ((ConstraintLayout.C8835b) view.getLayoutParams()).f30663Y) != null && str.matches(this.f59355k);
    }

    /* JADX INFO: renamed from: d */
    public final void m24547d(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), C18632d.f60083y);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == 0) {
                this.f59345a = typedArrayObtainStyledAttributes.getResourceId(index, this.f59345a);
            } else if (index == 8) {
                if (C18374q.f59154i1) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f59354j);
                    this.f59354j = resourceId;
                    if (resourceId == -1) {
                        this.f59355k = typedArrayObtainStyledAttributes.getString(index);
                    }
                } else if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                    this.f59355k = typedArrayObtainStyledAttributes.getString(index);
                } else {
                    this.f59354j = typedArrayObtainStyledAttributes.getResourceId(index, this.f59354j);
                }
            } else if (index == 9) {
                this.f59346b = typedArrayObtainStyledAttributes.getInt(index, this.f59346b);
            } else if (index == 12) {
                this.f59347c = typedArrayObtainStyledAttributes.getBoolean(index, this.f59347c);
            } else if (index == 10) {
                this.f59348d = typedArrayObtainStyledAttributes.getInt(index, this.f59348d);
            } else if (index == 4) {
                this.f59352h = typedArrayObtainStyledAttributes.getInt(index, this.f59352h);
            } else if (index == 13) {
                this.f59353i = typedArrayObtainStyledAttributes.getInt(index, this.f59353i);
            } else if (index == 14) {
                this.f59349e = typedArrayObtainStyledAttributes.getInt(index, this.f59349e);
            } else if (index == 7) {
                int i11 = typedArrayObtainStyledAttributes.peekValue(index).type;
                if (i11 == 1) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    this.f59358n = resourceId2;
                    if (resourceId2 != -1) {
                        this.f59356l = -2;
                    }
                } else if (i11 == 3) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f59357m = string;
                    if (string == null || string.indexOf("/") <= 0) {
                        this.f59356l = -1;
                    } else {
                        this.f59358n = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        this.f59356l = -2;
                    }
                } else {
                    this.f59356l = typedArrayObtainStyledAttributes.getInteger(index, this.f59356l);
                }
            } else if (index == 11) {
                this.f59360p = typedArrayObtainStyledAttributes.getResourceId(index, this.f59360p);
            } else if (index == 3) {
                this.f59361q = typedArrayObtainStyledAttributes.getResourceId(index, this.f59361q);
            } else if (index == 6) {
                this.f59362r = typedArrayObtainStyledAttributes.getResourceId(index, this.f59362r);
            } else if (index == 5) {
                this.f59363s = typedArrayObtainStyledAttributes.getResourceId(index, this.f59363s);
            } else if (index == 2) {
                this.f59365u = typedArrayObtainStyledAttributes.getResourceId(index, this.f59365u);
            } else if (index == 1) {
                this.f59364t = typedArrayObtainStyledAttributes.getInteger(index, this.f59364t);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final String toString() {
        return "ViewTransition(" + C18358a.m24461b(this.f59359o, this.f59345a) + ")";
    }
}
