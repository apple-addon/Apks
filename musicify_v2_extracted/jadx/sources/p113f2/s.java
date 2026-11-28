package p113f2;

import J3.B;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.c;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;
import p134g2.d;
import p134g2.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f57737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f57738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f57739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList<b> f57740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f57741e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList<b> f57742f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SparseArray<c> f57743g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap<String, Integer> f57744h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SparseIntArray f57745i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f57746j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f57747k;
    public MotionEvent l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f57748m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f57749n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public q.g f57750o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f57751p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final y f57752q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f57753r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f57754s;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Interpolator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ X1.c f57755a;

        public a(X1.c cVar) {
            this.f57755a = cVar;
        }

        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            return (float) this.f57755a.a(f10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00d4  */
    public s(Context context, q qVar, int i10) {
        this.f57738b = null;
        this.f57739c = null;
        ArrayList<b> arrayList = new ArrayList<>();
        this.f57740d = arrayList;
        this.f57741e = null;
        this.f57742f = new ArrayList<>();
        this.f57743g = new SparseArray<>();
        this.f57744h = new HashMap<>();
        this.f57745i = new SparseIntArray();
        this.f57746j = BR.sidePadding;
        this.f57747k = 0;
        this.f57748m = false;
        this.f57749n = false;
        this.f57737a = qVar;
        this.f57752q = new y(qVar);
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            int eventType = xml.getEventType();
            b bVar = null;
            while (true) {
                if (eventType != 1) {
                    if (eventType == 0) {
                        xml.getName();
                    } else if (eventType == 2) {
                        switch (xml.getName()) {
                            case "MotionScene":
                                k(context, xml);
                                break;
                            case "Transition":
                                bVar = new b(this, context, xml);
                                arrayList.add(bVar);
                                if (this.f57739c == null && !bVar.f57757b) {
                                    this.f57739c = bVar;
                                    v vVar = bVar.l;
                                    if (vVar != null) {
                                        vVar.c(this.f57751p);
                                    }
                                }
                                if (bVar.f57757b) {
                                    if (bVar.f57758c == -1) {
                                        this.f57741e = bVar;
                                    } else {
                                        this.f57742f.add(bVar);
                                    }
                                    arrayList.remove(bVar);
                                    break;
                                } else {
                                    break;
                                }
                                break;
                            case "OnSwipe":
                                if (bVar == null) {
                                    context.getResources().getResourceEntryName(i10);
                                    xml.getLineNumber();
                                }
                                if (bVar != null) {
                                    bVar.l = new v(context, this.f57737a, xml);
                                    break;
                                } else {
                                    break;
                                }
                                break;
                            case "OnClick":
                                if (bVar != null) {
                                    bVar.f57767m.add(new b.a(context, bVar, xml));
                                    break;
                                } else {
                                    break;
                                }
                                break;
                            case "StateSet":
                                this.f57738b = new f(context, xml);
                                break;
                            case "ConstraintSet":
                                h(context, xml);
                                break;
                            case "include":
                            case "Include":
                                j(context, xml);
                                break;
                            case "KeyFrameSet":
                                g gVar = new g(context, xml);
                                if (bVar != null) {
                                    bVar.f57766k.add(gVar);
                                    break;
                                } else {
                                    break;
                                }
                                break;
                            case "ViewTransition":
                                x xVar = new x(context, xml);
                                y yVar = this.f57752q;
                                yVar.f57840b.add(xVar);
                                yVar.f57841c = null;
                                int i11 = xVar.f57808b;
                                if (i11 == 4) {
                                    y.a(xVar);
                                    break;
                                } else {
                                    if (i11 == 5) {
                                        y.a(xVar);
                                    }
                                    break;
                                }
                                break;
                        }
                    }
                    eventType = xml.next();
                }
                this.f57743g.put(R.id.motion_base, new c());
                this.f57744h.put("motion_base", Integer.valueOf(R.id.motion_base));
                return;
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    public final boolean a(int i10, q qVar) {
        b bVar;
        if (this.f57750o != null) {
            return false;
        }
        for (b bVar2 : this.f57740d) {
            int i11 = bVar2.f57768n;
            if (i11 != 0 && ((bVar = this.f57739c) != bVar2 || (bVar.f57772r & 2) == 0)) {
                if (i10 == bVar2.f57759d && (i11 == 4 || i11 == 2)) {
                    q.j jVar = q.j.FINISHED;
                    qVar.setState(jVar);
                    qVar.setTransition(bVar2);
                    if (bVar2.f57768n == 4) {
                        qVar.r(1.0f);
                        qVar.f57650Y0 = null;
                        qVar.setState(q.j.SETUP);
                        qVar.setState(q.j.MOVING);
                        return true;
                    }
                    qVar.setProgress(1.0f);
                    qVar.t(true);
                    qVar.setState(q.j.SETUP);
                    qVar.setState(q.j.MOVING);
                    qVar.setState(jVar);
                    qVar.z();
                    return true;
                }
                if (i10 == bVar2.f57758c && (i11 == 3 || i11 == 1)) {
                    q.j jVar2 = q.j.FINISHED;
                    qVar.setState(jVar2);
                    qVar.setTransition(bVar2);
                    if (bVar2.f57768n == 3) {
                        qVar.r(0.0f);
                        qVar.setState(q.j.SETUP);
                        qVar.setState(q.j.MOVING);
                        return true;
                    }
                    qVar.setProgress(0.0f);
                    qVar.t(true);
                    qVar.setState(q.j.SETUP);
                    qVar.setState(q.j.MOVING);
                    qVar.setState(jVar2);
                    qVar.z();
                    return true;
                }
            }
        }
        return false;
    }

    public final c b(int i10) {
        int iA;
        SparseArray<c> sparseArray = this.f57743g;
        f fVar = this.f57738b;
        if (fVar != null && (iA = fVar.a(i10)) != -1) {
            i10 = iA;
        }
        if (sparseArray.get(i10) != null) {
            return sparseArray.get(i10);
        }
        p113f2.a.b(this.f57737a.getContext(), i10);
        return sparseArray.get(sparseArray.keyAt(0));
    }

    public final int c(Context context, String str) {
        int identifier;
        if (str.contains("/")) {
            identifier = context.getResources().getIdentifier(str.substring(str.indexOf(47) + 1), "id", context.getPackageName());
        } else {
            identifier = -1;
        }
        return (identifier != -1 || str.length() <= 1) ? identifier : Integer.parseInt(str.substring(1));
    }

    public final Interpolator d() {
        b bVar = this.f57739c;
        int i10 = bVar.f57760e;
        if (i10 == -2) {
            return AnimationUtils.loadInterpolator(this.f57737a.getContext(), this.f57739c.f57762g);
        }
        if (i10 == -1) {
            return new a(X1.c.c(bVar.f57761f));
        }
        if (i10 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i10 == 1) {
            return new AccelerateInterpolator();
        }
        if (i10 == 2) {
            return new DecelerateInterpolator();
        }
        if (i10 == 4) {
            return new BounceInterpolator();
        }
        if (i10 == 5) {
            return new OvershootInterpolator();
        }
        if (i10 != 6) {
            return null;
        }
        return new AnticipateInterpolator();
    }

    public final void e(n nVar) {
        b bVar = this.f57739c;
        if (bVar != null) {
            Iterator<g> it = bVar.f57766k.iterator();
            while (it.hasNext()) {
                it.next().a(nVar);
            }
        } else {
            b bVar2 = this.f57741e;
            if (bVar2 != null) {
                Iterator<g> it2 = bVar2.f57766k.iterator();
                while (it2.hasNext()) {
                    it2.next().a(nVar);
                }
            }
        }
    }

    public final float f() {
        v vVar;
        b bVar = this.f57739c;
        if (bVar == null || (vVar = bVar.l) == null) {
            return 0.0f;
        }
        return vVar.f57800t;
    }

    public final int g() {
        b bVar = this.f57739c;
        if (bVar == null) {
            return -1;
        }
        return bVar.f57759d;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:30:0x0089  */
    /* JADX WARN: Code duplicated, block: B:6:0x002d  */
    public final int h(Context context, XmlResourceParser xmlResourceParser) {
        c cVar = new c();
        cVar.f30297e = false;
        int attributeCount = xmlResourceParser.getAttributeCount();
        int iC = -1;
        int iC2 = -1;
        for (int i10 = 0; i10 < attributeCount; i10++) {
            String attributeName = xmlResourceParser.getAttributeName(i10);
            String attributeValue = xmlResourceParser.getAttributeValue(i10);
            attributeName.getClass();
            switch (attributeName) {
                case "deriveConstraintsFrom":
                    iC2 = c(context, attributeValue);
                    break;
                case "constraintRotate":
                    try {
                        cVar.f30295c = Integer.parseInt(attributeValue);
                        break;
                    } catch (NumberFormatException unused) {
                        attributeValue.getClass();
                        switch (attributeValue) {
                            case "x_left":
                                cVar.f30295c = 4;
                                break;
                            case "left":
                                cVar.f30295c = 2;
                                break;
                            case "none":
                                cVar.f30295c = 0;
                                break;
                            case "right":
                                cVar.f30295c = 1;
                                break;
                            case "x_right":
                                cVar.f30295c = 3;
                                break;
                        }
                    }
                    break;
                case "id":
                    iC = c(context, attributeValue);
                    int iIndexOf = attributeValue.indexOf(47);
                    if (iIndexOf >= 0) {
                        attributeValue = attributeValue.substring(iIndexOf + 1);
                    }
                    this.f57744h.put(attributeValue, Integer.valueOf(iC));
                    cVar.f30293a = p113f2.a.b(context, iC);
                    break;
            }
        }
        if (iC != -1) {
            int i11 = this.f57737a.f57677r0;
            cVar.l(context, xmlResourceParser);
            if (iC2 != -1) {
                this.f57745i.put(iC, iC2);
            }
            this.f57743g.put(iC, cVar);
        }
        return iC;
    }

    public final int i(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                String name = xml.getName();
                if (2 == eventType && "ConstraintSet".equals(name)) {
                    return h(context, xml);
                }
            }
            return -1;
        } catch (IOException e10) {
            e10.printStackTrace();
            return -1;
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
            return -1;
        }
    }

    public final void j(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), d.f58529z);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == 0) {
                i(context, typedArrayObtainStyledAttributes.getResourceId(index, -1));
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void k(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), d.f58520p);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == 0) {
                int i11 = typedArrayObtainStyledAttributes.getInt(index, this.f57746j);
                this.f57746j = i11;
                if (i11 < 8) {
                    this.f57746j = 8;
                }
            } else if (index == 1) {
                this.f57747k = typedArrayObtainStyledAttributes.getInteger(index, 0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void l(int i10, q qVar) {
        SparseArray<c> sparseArray = this.f57743g;
        c cVar = sparseArray.get(i10);
        cVar.f30294b = cVar.f30293a;
        int i11 = this.f57745i.get(i10);
        HashMap<Integer, c.a> map = cVar.f30298f;
        if (i11 > 0) {
            l(i11, qVar);
            c cVar2 = sparseArray.get(i11);
            if (cVar2 == null) {
                p113f2.a.b(this.f57737a.getContext(), i11);
                return;
            }
            cVar.f30294b += "/" + cVar2.f30294b;
            HashMap<Integer, c.a> map2 = cVar2.f30298f;
            for (Integer num : map2.keySet()) {
                num.getClass();
                c.a aVar = map2.get(num);
                if (!map.containsKey(num)) {
                    map.put(num, new c.a());
                }
                c.a aVar2 = map.get(num);
                if (aVar2 != null) {
                    c.b bVar = aVar2.f30303e;
                    if (!bVar.f30347b) {
                        bVar.a(aVar.f30303e);
                    }
                    c.d dVar = aVar2.f30301c;
                    if (!dVar.f30398a) {
                        c.d dVar2 = aVar.f30301c;
                        dVar.f30398a = dVar2.f30398a;
                        dVar.f30399b = dVar2.f30399b;
                        dVar.f30401d = dVar2.f30401d;
                        dVar.f30402e = dVar2.f30402e;
                        dVar.f30400c = dVar2.f30400c;
                    }
                    c.e eVar = aVar2.f30304f;
                    if (!eVar.f30404a) {
                        eVar.a(aVar.f30304f);
                    }
                    c.C0352c c0352c = aVar2.f30302d;
                    if (!c0352c.f30386a) {
                        c0352c.a(aVar.f30302d);
                    }
                    for (String str : aVar.f30305g.keySet()) {
                        if (!aVar2.f30305g.containsKey(str)) {
                            aVar2.f30305g.put(str, aVar.f30305g.get(str));
                        }
                    }
                }
            }
        } else {
            cVar.f30294b = B.a(new StringBuilder(), cVar.f30294b, "  layout");
            int childCount = qVar.getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = qVar.getChildAt(i12);
                ConstraintLayout.b bVar2 = (ConstraintLayout.b) childAt.getLayoutParams();
                int id2 = childAt.getId();
                if (cVar.f30297e && id2 == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (!map.containsKey(Integer.valueOf(id2))) {
                    map.put(Integer.valueOf(id2), new c.a());
                }
                c.a aVar3 = map.get(Integer.valueOf(id2));
                if (aVar3 != null) {
                    c.b bVar3 = aVar3.f30303e;
                    if (!bVar3.f30347b) {
                        aVar3.c(id2, bVar2);
                        if (childAt instanceof androidx.constraintlayout.widget.b) {
                            bVar3.f30364j0 = ((androidx.constraintlayout.widget.b) childAt).getReferencedIds();
                            if (childAt instanceof Barrier) {
                                Barrier barrier = (Barrier) childAt;
                                bVar3.f30373o0 = barrier.getAllowsGoneWidget();
                                bVar3.f30358g0 = barrier.getType();
                                bVar3.f30360h0 = barrier.getMargin();
                            }
                        }
                        bVar3.f30347b = true;
                    }
                    c.d dVar3 = aVar3.f30301c;
                    if (!dVar3.f30398a) {
                        dVar3.f30399b = childAt.getVisibility();
                        dVar3.f30401d = childAt.getAlpha();
                        dVar3.f30398a = true;
                    }
                    c.e eVar2 = aVar3.f30304f;
                    if (!eVar2.f30404a) {
                        eVar2.f30404a = true;
                        eVar2.f30405b = childAt.getRotation();
                        eVar2.f30406c = childAt.getRotationX();
                        eVar2.f30407d = childAt.getRotationY();
                        eVar2.f30408e = childAt.getScaleX();
                        eVar2.f30409f = childAt.getScaleY();
                        float pivotX = childAt.getPivotX();
                        float pivotY = childAt.getPivotY();
                        if (pivotX != 0.0d || pivotY != 0.0d) {
                            eVar2.f30410g = pivotX;
                            eVar2.f30411h = pivotY;
                        }
                        eVar2.f30413j = childAt.getTranslationX();
                        eVar2.f30414k = childAt.getTranslationY();
                        eVar2.l = childAt.getTranslationZ();
                        if (eVar2.f30415m) {
                            eVar2.f30416n = childAt.getElevation();
                        }
                    }
                }
            }
        }
        for (c.a aVar4 : map.values()) {
            if (aVar4.f30306h != null) {
                if (aVar4.f30300b != null) {
                    Iterator<Integer> it = map.keySet().iterator();
                    while (it.hasNext()) {
                        c.a aVarJ = cVar.j(it.next().intValue());
                        String str2 = aVarJ.f30303e.f30367l0;
                        if (str2 != null && aVar4.f30300b.matches(str2)) {
                            aVar4.f30306h.e(aVarJ);
                            aVarJ.f30305g.putAll((HashMap) aVar4.f30305g.clone());
                        }
                    }
                } else {
                    aVar4.f30306h.e(cVar.j(aVar4.f30299a));
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0033  */
    /* JADX WARN: Code duplicated, block: B:32:0x004d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0061  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:45:0x0053 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x006b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x005b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    public final void m(int i10, int i11) {
        int iA;
        int iA2;
        b bVar;
        ArrayList<b> arrayList;
        Iterator<b> it;
        b bVar2;
        b bVar3;
        b next;
        int i12;
        v vVar;
        f fVar = this.f57738b;
        if (fVar != null) {
            iA = fVar.a(i10);
            if (iA == -1) {
                iA = i10;
            }
            iA2 = this.f57738b.a(i11);
            if (iA2 == -1) {
            }
            bVar = this.f57739c;
            if (bVar == null && bVar.f57758c == i11 && bVar.f57759d == i10) {
                return;
            }
            arrayList = this.f57740d;
            it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    bVar2 = this.f57741e;
                    for (b bVar4 : this.f57742f) {
                        if (bVar4.f57758c == i11) {
                            bVar2 = bVar4;
                        }
                    }
                    bVar3 = new b(this, bVar2);
                    bVar3.f57759d = iA;
                    bVar3.f57758c = iA2;
                    if (iA != -1) {
                        arrayList.add(bVar3);
                    }
                    this.f57739c = bVar3;
                    return;
                }
                next = it.next();
                i12 = next.f57758c;
                if ((i12 != iA2 && next.f57759d == iA) || (i12 == i11 && next.f57759d == i10)) {
                    break;
                }
            }
            this.f57739c = next;
            vVar = next.l;
            if (vVar != null) {
                vVar.c(this.f57751p);
            }
        }
        iA = i10;
        iA2 = i11;
        bVar = this.f57739c;
        if (bVar == null) {
        }
        arrayList = this.f57740d;
        it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                bVar2 = this.f57741e;
                while (r4.hasNext()) {
                    if (bVar4.f57758c == i11) {
                        bVar2 = bVar4;
                    }
                }
                bVar3 = new b(this, bVar2);
                bVar3.f57759d = iA;
                bVar3.f57758c = iA2;
                if (iA != -1) {
                    arrayList.add(bVar3);
                }
                this.f57739c = bVar3;
                return;
            }
            next = it.next();
            i12 = next.f57758c;
            if (i12 != iA2) {
            }
        }
        this.f57739c = next;
        vVar = next.l;
        if (vVar != null) {
            vVar.c(this.f57751p);
        }
    }

    public final boolean n() {
        Iterator<b> it = this.f57740d.iterator();
        while (it.hasNext()) {
            if (it.next().l != null) {
                return true;
            }
        }
        b bVar = this.f57739c;
        return (bVar == null || bVar.l == null) ? false : true;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f57756a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f57757b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f57758c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f57759d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f57760e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f57761f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f57762g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f57763h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final float f57764i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final s f57765j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final ArrayList<g> f57766k;
        public v l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final ArrayList<a> f57767m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final int f57768n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final boolean f57769o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f57770p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final int f57771q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final int f57772r;

        /* JADX INFO: compiled from: MusicApp */
        public static class a implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final b f57773a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f57774b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final int f57775c;

            public a(Context context, b bVar, XmlResourceParser xmlResourceParser) {
                this.f57774b = -1;
                this.f57775c = 17;
                this.f57773a = bVar;
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), d.f58521q);
                int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
                for (int i10 = 0; i10 < indexCount; i10++) {
                    int index = typedArrayObtainStyledAttributes.getIndex(i10);
                    if (index == 1) {
                        this.f57774b = typedArrayObtainStyledAttributes.getResourceId(index, this.f57774b);
                    } else if (index == 0) {
                        this.f57775c = typedArrayObtainStyledAttributes.getInt(index, this.f57775c);
                    }
                }
                typedArrayObtainStyledAttributes.recycle();
            }

            public final void a(q qVar, int i10, b bVar) {
                int i11 = this.f57774b;
                View viewFindViewById = qVar;
                if (i11 != -1) {
                    viewFindViewById = qVar.findViewById(i11);
                }
                if (viewFindViewById == null) {
                    return;
                }
                int i12 = bVar.f57759d;
                int i13 = bVar.f57758c;
                if (i12 == -1) {
                    viewFindViewById.setOnClickListener(this);
                    return;
                }
                int i14 = this.f57775c;
                int i15 = i14 & 1;
                if (((i15 != 0 && i10 == i12) | (i15 != 0 && i10 == i12) | ((i14 & 256) != 0 && i10 == i12) | ((i14 & 16) != 0 && i10 == i13)) || ((i14 & 4096) != 0 && i10 == i13)) {
                    viewFindViewById.setOnClickListener(this);
                }
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                b bVar = this.f57773a;
                s sVar = bVar.f57765j;
                q qVar = sVar.f57737a;
                if (qVar.f57664g0) {
                    if (bVar.f57759d == -1) {
                        int currentState = qVar.getCurrentState();
                        if (currentState == -1) {
                            qVar.G(bVar.f57758c);
                            return;
                        }
                        b bVar2 = new b(sVar, bVar);
                        bVar2.f57759d = currentState;
                        bVar2.f57758c = bVar.f57758c;
                        qVar.setTransition(bVar2);
                        qVar.r(1.0f);
                        qVar.f57650Y0 = null;
                        return;
                    }
                    b bVar3 = sVar.f57739c;
                    int i10 = this.f57775c;
                    int i11 = i10 & 1;
                    boolean z10 = true;
                    boolean z11 = false;
                    boolean z12 = (i11 == 0 && (i10 & 256) == 0) ? false : true;
                    int i12 = i10 & 16;
                    if (i12 == 0 && (i10 & 4096) == 0) {
                        z10 = false;
                    }
                    if (z12 && z10) {
                        if (bVar3 != bVar) {
                            qVar.setTransition(bVar);
                        }
                        if (qVar.getCurrentState() != qVar.getEndState() && qVar.getProgress() <= 0.5f) {
                            z10 = false;
                            z11 = z12;
                        }
                    } else {
                        z11 = z12;
                    }
                    if (bVar != bVar3) {
                        int i13 = bVar.f57758c;
                        int i14 = bVar.f57759d;
                        if (i14 != -1) {
                            int i15 = qVar.f57656c0;
                            if (i15 != i14 && i15 != i13) {
                                return;
                            }
                        } else if (qVar.f57656c0 == i13) {
                            return;
                        }
                    }
                    if (z11 && i11 != 0) {
                        qVar.setTransition(bVar);
                        qVar.r(1.0f);
                        qVar.f57650Y0 = null;
                        return;
                    }
                    if (z10 && i12 != 0) {
                        qVar.setTransition(bVar);
                        qVar.r(0.0f);
                    } else if (z11 && (i10 & 256) != 0) {
                        qVar.setTransition(bVar);
                        qVar.setProgress(1.0f);
                    } else {
                        if (!z10 || (i10 & 4096) == 0) {
                            return;
                        }
                        qVar.setTransition(bVar);
                        qVar.setProgress(0.0f);
                    }
                }
            }
        }

        public b(s sVar, b bVar) {
            this.f57756a = -1;
            this.f57757b = false;
            this.f57758c = -1;
            this.f57759d = -1;
            this.f57760e = 0;
            this.f57761f = null;
            this.f57762g = -1;
            this.f57763h = BR.sidePadding;
            this.f57764i = 0.0f;
            this.f57766k = new ArrayList<>();
            this.l = null;
            this.f57767m = new ArrayList<>();
            this.f57768n = 0;
            this.f57769o = false;
            this.f57770p = -1;
            this.f57771q = 0;
            this.f57772r = 0;
            this.f57765j = sVar;
            this.f57763h = sVar.f57746j;
            if (bVar != null) {
                this.f57770p = bVar.f57770p;
                this.f57760e = bVar.f57760e;
                this.f57761f = bVar.f57761f;
                this.f57762g = bVar.f57762g;
                this.f57763h = bVar.f57763h;
                this.f57766k = bVar.f57766k;
                this.f57764i = bVar.f57764i;
                this.f57771q = bVar.f57771q;
            }
        }

        public b(s sVar, int i10) {
            this.f57756a = -1;
            this.f57757b = false;
            this.f57758c = -1;
            this.f57759d = -1;
            this.f57760e = 0;
            this.f57761f = null;
            this.f57762g = -1;
            this.f57763h = BR.sidePadding;
            this.f57764i = 0.0f;
            this.f57766k = new ArrayList<>();
            this.l = null;
            this.f57767m = new ArrayList<>();
            this.f57768n = 0;
            this.f57769o = false;
            this.f57770p = -1;
            this.f57771q = 0;
            this.f57772r = 0;
            this.f57756a = -1;
            this.f57765j = sVar;
            this.f57759d = R.id.view_transition;
            this.f57758c = i10;
            this.f57763h = sVar.f57746j;
            this.f57771q = sVar.f57747k;
        }

        public b(s sVar, Context context, XmlResourceParser xmlResourceParser) {
            this.f57756a = -1;
            this.f57757b = false;
            this.f57758c = -1;
            this.f57759d = -1;
            this.f57760e = 0;
            this.f57761f = null;
            this.f57762g = -1;
            this.f57763h = BR.sidePadding;
            this.f57764i = 0.0f;
            this.f57766k = new ArrayList<>();
            this.l = null;
            this.f57767m = new ArrayList<>();
            this.f57768n = 0;
            this.f57769o = false;
            this.f57770p = -1;
            this.f57771q = 0;
            this.f57772r = 0;
            this.f57763h = sVar.f57746j;
            this.f57771q = sVar.f57747k;
            this.f57765j = sVar;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), d.w);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                SparseArray<c> sparseArray = sVar.f57743g;
                if (index == 2) {
                    this.f57758c = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f57758c);
                    if (TtmlNode.TAG_LAYOUT.equals(resourceTypeName)) {
                        c cVar = new c();
                        cVar.k(context, this.f57758c);
                        sparseArray.append(this.f57758c, cVar);
                    } else if ("xml".equals(resourceTypeName)) {
                        this.f57758c = sVar.i(context, this.f57758c);
                    }
                } else if (index == 3) {
                    this.f57759d = typedArrayObtainStyledAttributes.getResourceId(index, this.f57759d);
                    String resourceTypeName2 = context.getResources().getResourceTypeName(this.f57759d);
                    if (TtmlNode.TAG_LAYOUT.equals(resourceTypeName2)) {
                        c cVar2 = new c();
                        cVar2.k(context, this.f57759d);
                        sparseArray.append(this.f57759d, cVar2);
                    } else if ("xml".equals(resourceTypeName2)) {
                        this.f57759d = sVar.i(context, this.f57759d);
                    }
                } else if (index == 6) {
                    int i11 = typedArrayObtainStyledAttributes.peekValue(index).type;
                    if (i11 == 1) {
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        this.f57762g = resourceId;
                        if (resourceId != -1) {
                            this.f57760e = -2;
                        }
                    } else if (i11 == 3) {
                        String string = typedArrayObtainStyledAttributes.getString(index);
                        this.f57761f = string;
                        if (string != null) {
                            if (string.indexOf("/") > 0) {
                                this.f57762g = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                this.f57760e = -2;
                            } else {
                                this.f57760e = -1;
                            }
                        }
                    } else {
                        this.f57760e = typedArrayObtainStyledAttributes.getInteger(index, this.f57760e);
                    }
                } else if (index == 4) {
                    int i12 = typedArrayObtainStyledAttributes.getInt(index, this.f57763h);
                    this.f57763h = i12;
                    if (i12 < 8) {
                        this.f57763h = 8;
                    }
                } else if (index == 8) {
                    this.f57764i = typedArrayObtainStyledAttributes.getFloat(index, this.f57764i);
                } else if (index == 1) {
                    this.f57768n = typedArrayObtainStyledAttributes.getInteger(index, this.f57768n);
                } else if (index == 0) {
                    this.f57756a = typedArrayObtainStyledAttributes.getResourceId(index, this.f57756a);
                } else if (index == 9) {
                    this.f57769o = typedArrayObtainStyledAttributes.getBoolean(index, this.f57769o);
                } else if (index == 7) {
                    this.f57770p = typedArrayObtainStyledAttributes.getInteger(index, -1);
                } else if (index == 5) {
                    this.f57771q = typedArrayObtainStyledAttributes.getInteger(index, 0);
                } else if (index == 10) {
                    this.f57772r = typedArrayObtainStyledAttributes.getInteger(index, 0);
                }
            }
            if (this.f57759d == -1) {
                this.f57757b = true;
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
