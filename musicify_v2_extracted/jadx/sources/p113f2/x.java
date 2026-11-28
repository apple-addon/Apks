package p113f2;

import A3.i;
import M0.k;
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
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.c;
import com.apple.android.music.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;
import p134g2.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f57807a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f57811e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f57812f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c.a f57813g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f57816j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f57817k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Context f57820o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f57808b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f57809c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f57810d = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f57814h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f57815i = -1;
    public int l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f57818m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f57819n = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f57821p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f57822q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f57823r = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f57824s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f57825t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f57826u = -1;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f57827a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f57828b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final n f57829c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f57830d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final y f57832f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Interpolator f57833g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f57835i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f57836j;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final boolean f57838m;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final k f57831e = new k();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f57834h = false;
        public final Rect l = new Rect();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public long f57837k = System.nanoTime();

        public a(y yVar, n nVar, int i10, int i11, int i12, Interpolator interpolator, int i13, int i14) {
            this.f57838m = false;
            this.f57832f = yVar;
            this.f57829c = nVar;
            this.f57830d = i11;
            if (yVar.f57842d == null) {
                yVar.f57842d = new ArrayList<>();
            }
            yVar.f57842d.add(this);
            this.f57833g = interpolator;
            this.f57827a = i13;
            this.f57828b = i14;
            if (i12 == 3) {
                this.f57838m = true;
            }
            this.f57836j = i10 == 0 ? Float.MAX_VALUE : 1.0f / i10;
            a();
        }

        public final void a() {
            boolean z10 = this.f57834h;
            y yVar = this.f57832f;
            Interpolator interpolator = this.f57833g;
            n nVar = this.f57829c;
            int i10 = this.f57828b;
            int i11 = this.f57827a;
            if (!z10) {
                long jNanoTime = System.nanoTime();
                long j10 = jNanoTime - this.f57837k;
                this.f57837k = jNanoTime;
                float f10 = (((float) (j10 * 1.0E-6d)) * this.f57836j) + this.f57835i;
                this.f57835i = f10;
                if (f10 >= 1.0f) {
                    this.f57835i = 1.0f;
                }
                boolean zD = nVar.d(interpolator == null ? this.f57835i : interpolator.getInterpolation(this.f57835i), jNanoTime, this.f57831e, nVar.f57596b);
                if (this.f57835i >= 1.0f) {
                    if (i11 != -1) {
                        nVar.f57596b.setTag(i11, Long.valueOf(System.nanoTime()));
                    }
                    if (i10 != -1) {
                        nVar.f57596b.setTag(i10, null);
                    }
                    if (!this.f57838m) {
                        yVar.f57843e.add(this);
                    }
                }
                if (this.f57835i < 1.0f || zD) {
                    yVar.f57839a.invalidate();
                    return;
                }
                return;
            }
            long jNanoTime2 = System.nanoTime();
            long j11 = jNanoTime2 - this.f57837k;
            this.f57837k = jNanoTime2;
            float f11 = this.f57835i - (((float) (j11 * 1.0E-6d)) * this.f57836j);
            this.f57835i = f11;
            if (f11 < 0.0f) {
                this.f57835i = 0.0f;
            }
            float interpolation = this.f57835i;
            if (interpolator != null) {
                interpolation = interpolator.getInterpolation(interpolation);
            }
            boolean zD2 = nVar.d(interpolation, jNanoTime2, this.f57831e, nVar.f57596b);
            if (this.f57835i <= 0.0f) {
                if (i11 != -1) {
                    nVar.f57596b.setTag(i11, Long.valueOf(System.nanoTime()));
                }
                if (i10 != -1) {
                    nVar.f57596b.setTag(i10, null);
                }
                yVar.f57843e.add(this);
            }
            if (this.f57835i > 0.0f || zD2) {
                yVar.f57839a.invalidate();
            }
        }

        public final void b() {
            this.f57834h = true;
            int i10 = this.f57830d;
            if (i10 != -1) {
                this.f57836j = i10 == 0 ? Float.MAX_VALUE : 1.0f / i10;
            }
            this.f57832f.f57839a.invalidate();
            this.f57837k = System.nanoTime();
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007e  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public x(Context context, XmlResourceParser xmlResourceParser) {
        byte b10;
        this.f57820o = context;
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
                        d(context, xmlResourceParser);
                    } else if (b10 == 1) {
                        this.f57812f = new g(context, xmlResourceParser);
                    } else if (b10 == 2) {
                        this.f57813g = c.d(context, xmlResourceParser);
                    } else if (b10 == 3 || b10 == 4) {
                        androidx.constraintlayout.widget.a.d(context, xmlResourceParser, this.f57813g.f30305g);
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

    public final void a(y yVar, q qVar, int i10, c cVar, View... viewArr) {
        Interpolator interpolatorLoadInterpolator;
        Interpolator interpolator;
        if (this.f57809c) {
            return;
        }
        int i11 = this.f57811e;
        g gVar = this.f57812f;
        if (i11 == 2) {
            View view = viewArr[0];
            n nVar = new n(view);
            r rVar = nVar.f57600f;
            rVar.f57727c = 0.0f;
            rVar.f57728d = 0.0f;
            nVar.f57594H = true;
            rVar.n(view.getX(), view.getY(), view.getWidth(), view.getHeight());
            nVar.f57601g.n(view.getX(), view.getY(), view.getWidth(), view.getHeight());
            l lVar = nVar.f57602h;
            lVar.getClass();
            view.getX();
            view.getY();
            view.getWidth();
            view.getHeight();
            lVar.e(view);
            l lVar2 = nVar.f57603i;
            lVar2.getClass();
            view.getX();
            view.getY();
            view.getWidth();
            view.getHeight();
            lVar2.e(view);
            ArrayList<d> arrayList = gVar.f57523a.get(-1);
            if (arrayList != null) {
                nVar.w.addAll(arrayList);
            }
            int width = qVar.getWidth();
            int height = qVar.getHeight();
            System.nanoTime();
            nVar.g(width, height);
            int i12 = this.f57814h;
            int i13 = this.f57815i;
            int i14 = this.f57808b;
            Context context = qVar.getContext();
            int i15 = this.l;
            if (i15 == -2) {
                interpolatorLoadInterpolator = AnimationUtils.loadInterpolator(context, this.f57819n);
            } else if (i15 == -1) {
                interpolatorLoadInterpolator = new w(X1.c.c(this.f57818m));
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
                    new a(yVar, nVar, i12, i13, i14, interpolator, this.f57821p, this.f57822q);
                    return;
                }
                interpolatorLoadInterpolator = new OvershootInterpolator();
            }
            interpolator = interpolatorLoadInterpolator;
            new a(yVar, nVar, i12, i13, i14, interpolator, this.f57821p, this.f57822q);
            return;
        }
        c.a aVar = this.f57813g;
        if (i11 == 1) {
            for (int i16 : qVar.getConstraintSetIds()) {
                if (i16 != i10) {
                    s sVar = qVar.f57643U;
                    c cVarB = sVar == null ? null : sVar.b(i16);
                    for (View view2 : viewArr) {
                        c.a aVarJ = cVarB.j(view2.getId());
                        if (aVar != null) {
                            c.a.C0351a c0351a = aVar.f30306h;
                            if (c0351a != null) {
                                c0351a.e(aVarJ);
                            }
                            aVarJ.f30305g.putAll(aVar.f30305g);
                        }
                    }
                }
            }
        }
        c cVar2 = new c();
        HashMap<Integer, c.a> map = cVar2.f30298f;
        map.clear();
        for (Integer num : cVar.f30298f.keySet()) {
            c.a aVar2 = cVar.f30298f.get(num);
            if (aVar2 != null) {
                map.put(num, aVar2.clone());
            }
        }
        for (View view3 : viewArr) {
            c.a aVarJ2 = cVar2.j(view3.getId());
            if (aVar != null) {
                c.a.C0351a c0351a2 = aVar.f30306h;
                if (c0351a2 != null) {
                    c0351a2.e(aVarJ2);
                }
                aVarJ2.f30305g.putAll(aVar.f30305g);
            }
        }
        qVar.H(i10, cVar2);
        qVar.H(R.id.view_transition, cVar);
        qVar.D(R.id.view_transition);
        s.b bVar = new s.b(qVar.f57643U, i10);
        for (View view4 : viewArr) {
            int i17 = this.f57814h;
            if (i17 != -1) {
                bVar.f57763h = Math.max(i17, 8);
            }
            bVar.f57770p = this.f57810d;
            int i18 = this.l;
            String str = this.f57818m;
            int i19 = this.f57819n;
            bVar.f57760e = i18;
            bVar.f57761f = str;
            bVar.f57762g = i19;
            int id2 = view4.getId();
            if (gVar != null) {
                ArrayList<d> arrayList2 = gVar.f57523a.get(-1);
                g gVar2 = new g();
                Iterator<d> it = arrayList2.iterator();
                while (it.hasNext()) {
                    d dVarClone = it.next().clone();
                    dVarClone.f57486b = id2;
                    gVar2.b(dVarClone);
                }
                bVar.f57766k.add(gVar2);
            }
        }
        qVar.setTransition(bVar);
        i iVar = new i(this, 2, viewArr);
        qVar.r(1.0f);
        qVar.f57650Y0 = iVar;
    }

    public final boolean b(View view) {
        int i10 = this.f57823r;
        boolean z10 = i10 == -1 || view.getTag(i10) != null;
        int i11 = this.f57824s;
        return z10 && (i11 == -1 || view.getTag(i11) == null);
    }

    public final boolean c(View view) {
        String str;
        if (view == null) {
            return false;
        }
        if ((this.f57816j == -1 && this.f57817k == null) || !b(view)) {
            return false;
        }
        if (view.getId() == this.f57816j) {
            return true;
        }
        return this.f57817k != null && (view.getLayoutParams() instanceof ConstraintLayout.b) && (str = ((ConstraintLayout.b) view.getLayoutParams()).f30220Y) != null && str.matches(this.f57817k);
    }

    public final void d(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), d.f58528y);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == 0) {
                this.f57807a = typedArrayObtainStyledAttributes.getResourceId(index, this.f57807a);
            } else if (index == 8) {
                if (q.f57622i1) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f57816j);
                    this.f57816j = resourceId;
                    if (resourceId == -1) {
                        this.f57817k = typedArrayObtainStyledAttributes.getString(index);
                    }
                } else if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                    this.f57817k = typedArrayObtainStyledAttributes.getString(index);
                } else {
                    this.f57816j = typedArrayObtainStyledAttributes.getResourceId(index, this.f57816j);
                }
            } else if (index == 9) {
                this.f57808b = typedArrayObtainStyledAttributes.getInt(index, this.f57808b);
            } else if (index == 12) {
                this.f57809c = typedArrayObtainStyledAttributes.getBoolean(index, this.f57809c);
            } else if (index == 10) {
                this.f57810d = typedArrayObtainStyledAttributes.getInt(index, this.f57810d);
            } else if (index == 4) {
                this.f57814h = typedArrayObtainStyledAttributes.getInt(index, this.f57814h);
            } else if (index == 13) {
                this.f57815i = typedArrayObtainStyledAttributes.getInt(index, this.f57815i);
            } else if (index == 14) {
                this.f57811e = typedArrayObtainStyledAttributes.getInt(index, this.f57811e);
            } else if (index == 7) {
                int i11 = typedArrayObtainStyledAttributes.peekValue(index).type;
                if (i11 == 1) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    this.f57819n = resourceId2;
                    if (resourceId2 != -1) {
                        this.l = -2;
                    }
                } else if (i11 == 3) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f57818m = string;
                    if (string == null || string.indexOf("/") <= 0) {
                        this.l = -1;
                    } else {
                        this.f57819n = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        this.l = -2;
                    }
                } else {
                    this.l = typedArrayObtainStyledAttributes.getInteger(index, this.l);
                }
            } else if (index == 11) {
                this.f57821p = typedArrayObtainStyledAttributes.getResourceId(index, this.f57821p);
            } else if (index == 3) {
                this.f57822q = typedArrayObtainStyledAttributes.getResourceId(index, this.f57822q);
            } else if (index == 6) {
                this.f57823r = typedArrayObtainStyledAttributes.getResourceId(index, this.f57823r);
            } else if (index == 5) {
                this.f57824s = typedArrayObtainStyledAttributes.getResourceId(index, this.f57824s);
            } else if (index == 2) {
                this.f57826u = typedArrayObtainStyledAttributes.getResourceId(index, this.f57826u);
            } else if (index == 1) {
                this.f57825t = typedArrayObtainStyledAttributes.getInteger(index, this.f57825t);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final String toString() {
        return "ViewTransition(" + p113f2.a.b(this.f57820o, this.f57807a) + ")";
    }
}
