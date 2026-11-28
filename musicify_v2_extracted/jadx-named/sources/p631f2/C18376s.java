package p631f2;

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
import androidx.constraintlayout.widget.AbstractC8838b;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.C8839c;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;
import p195J3.C2446B;
import p479X1.C7576c;
import p650g2.C18632d;
import p650g2.C18634f;

/* JADX INFO: renamed from: f2.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18376s {

    /* JADX INFO: renamed from: a */
    public final C18374q f59271a;

    /* JADX INFO: renamed from: b */
    public final C18634f f59272b;

    /* JADX INFO: renamed from: c */
    public b f59273c;

    /* JADX INFO: renamed from: d */
    public final ArrayList<b> f59274d;

    /* JADX INFO: renamed from: e */
    public final b f59275e;

    /* JADX INFO: renamed from: f */
    public final ArrayList<b> f59276f;

    /* JADX INFO: renamed from: g */
    public final SparseArray<C8839c> f59277g;

    /* JADX INFO: renamed from: h */
    public final HashMap<String, Integer> f59278h;

    /* JADX INFO: renamed from: i */
    public final SparseIntArray f59279i;

    /* JADX INFO: renamed from: j */
    public int f59280j;

    /* JADX INFO: renamed from: k */
    public int f59281k;

    /* JADX INFO: renamed from: l */
    public MotionEvent f59282l;

    /* JADX INFO: renamed from: m */
    public boolean f59283m;

    /* JADX INFO: renamed from: n */
    public boolean f59284n;

    /* JADX INFO: renamed from: o */
    public C18374q.g f59285o;

    /* JADX INFO: renamed from: p */
    public boolean f59286p;

    /* JADX INFO: renamed from: q */
    public final C18382y f59287q;

    /* JADX INFO: renamed from: r */
    public float f59288r;

    /* JADX INFO: renamed from: s */
    public float f59289s;

    /* JADX INFO: renamed from: f2.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Interpolator {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C7576c f59290a;

        public a(C7576c c7576c) {
            this.f59290a = c7576c;
        }

        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            return (float) this.f59290a.mo10068a(f10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00d4  */
    public C18376s(Context context, C18374q c18374q, int i10) {
        this.f59272b = null;
        this.f59273c = null;
        ArrayList<b> arrayList = new ArrayList<>();
        this.f59274d = arrayList;
        this.f59275e = null;
        this.f59276f = new ArrayList<>();
        this.f59277g = new SparseArray<>();
        this.f59278h = new HashMap<>();
        this.f59279i = new SparseIntArray();
        this.f59280j = C13449BR.sidePadding;
        this.f59281k = 0;
        this.f59283m = false;
        this.f59284n = false;
        this.f59271a = c18374q;
        this.f59287q = new C18382y(c18374q);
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
                                m24536k(context, xml);
                                break;
                            case "Transition":
                                bVar = new b(this, context, xml);
                                arrayList.add(bVar);
                                if (this.f59273c == null && !bVar.f59292b) {
                                    this.f59273c = bVar;
                                    C18379v c18379v = bVar.f59302l;
                                    if (c18379v != null) {
                                        c18379v.m24543c(this.f59286p);
                                    }
                                }
                                if (bVar.f59292b) {
                                    if (bVar.f59293c == -1) {
                                        this.f59275e = bVar;
                                    } else {
                                        this.f59276f.add(bVar);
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
                                    bVar.f59302l = new C18379v(context, this.f59271a, xml);
                                    break;
                                } else {
                                    break;
                                }
                                break;
                            case "OnClick":
                                if (bVar != null) {
                                    bVar.f59303m.add(new b.a(context, bVar, xml));
                                    break;
                                } else {
                                    break;
                                }
                                break;
                            case "StateSet":
                                this.f59272b = new C18634f(context, xml);
                                break;
                            case "ConstraintSet":
                                m24533h(context, xml);
                                break;
                            case "include":
                            case "Include":
                                m24535j(context, xml);
                                break;
                            case "KeyFrameSet":
                                C18364g c18364g = new C18364g(context, xml);
                                if (bVar != null) {
                                    bVar.f59301k.add(c18364g);
                                    break;
                                } else {
                                    break;
                                }
                                break;
                            case "ViewTransition":
                                C18381x c18381x = new C18381x(context, xml);
                                C18382y c18382y = this.f59287q;
                                c18382y.f59380b.add(c18381x);
                                c18382y.f59381c = null;
                                int i11 = c18381x.f59346b;
                                if (i11 == 4) {
                                    C18382y.m24550a(c18381x);
                                    break;
                                } else {
                                    if (i11 == 5) {
                                        C18382y.m24550a(c18381x);
                                    }
                                    break;
                                }
                                break;
                        }
                    }
                    eventType = xml.next();
                }
                this.f59277g.put(R.id.motion_base, new C8839c());
                this.f59278h.put("motion_base", Integer.valueOf(R.id.motion_base));
                return;
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m24526a(int i10, C18374q c18374q) {
        b bVar;
        if (this.f59285o != null) {
            return false;
        }
        for (b bVar2 : this.f59274d) {
            int i11 = bVar2.f59304n;
            if (i11 != 0 && ((bVar = this.f59273c) != bVar2 || (bVar.f59308r & 2) == 0)) {
                if (i10 == bVar2.f59294d && (i11 == 4 || i11 == 2)) {
                    C18374q.j jVar = C18374q.j.FINISHED;
                    c18374q.setState(jVar);
                    c18374q.setTransition(bVar2);
                    if (bVar2.f59304n == 4) {
                        c18374q.m24498r(1.0f);
                        c18374q.f59182Y0 = null;
                        c18374q.setState(C18374q.j.SETUP);
                        c18374q.setState(C18374q.j.MOVING);
                        return true;
                    }
                    c18374q.setProgress(1.0f);
                    c18374q.m24500t(true);
                    c18374q.setState(C18374q.j.SETUP);
                    c18374q.setState(C18374q.j.MOVING);
                    c18374q.setState(jVar);
                    c18374q.m24506z();
                    return true;
                }
                if (i10 == bVar2.f59293c && (i11 == 3 || i11 == 1)) {
                    C18374q.j jVar2 = C18374q.j.FINISHED;
                    c18374q.setState(jVar2);
                    c18374q.setTransition(bVar2);
                    if (bVar2.f59304n == 3) {
                        c18374q.m24498r(0.0f);
                        c18374q.setState(C18374q.j.SETUP);
                        c18374q.setState(C18374q.j.MOVING);
                        return true;
                    }
                    c18374q.setProgress(0.0f);
                    c18374q.m24500t(true);
                    c18374q.setState(C18374q.j.SETUP);
                    c18374q.setState(C18374q.j.MOVING);
                    c18374q.setState(jVar2);
                    c18374q.m24506z();
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final C8839c m24527b(int i10) {
        int iM24765a;
        SparseArray<C8839c> sparseArray = this.f59277g;
        C18634f c18634f = this.f59272b;
        if (c18634f != null && (iM24765a = c18634f.m24765a(i10)) != -1) {
            i10 = iM24765a;
        }
        if (sparseArray.get(i10) != null) {
            return sparseArray.get(i10);
        }
        C18358a.m24461b(this.f59271a.getContext(), i10);
        return sparseArray.get(sparseArray.keyAt(0));
    }

    /* JADX INFO: renamed from: c */
    public final int m24528c(Context context, String str) {
        int identifier;
        if (str.contains("/")) {
            identifier = context.getResources().getIdentifier(str.substring(str.indexOf(47) + 1), "id", context.getPackageName());
        } else {
            identifier = -1;
        }
        return (identifier != -1 || str.length() <= 1) ? identifier : Integer.parseInt(str.substring(1));
    }

    /* JADX INFO: renamed from: d */
    public final Interpolator m24529d() {
        b bVar = this.f59273c;
        int i10 = bVar.f59295e;
        if (i10 == -2) {
            return AnimationUtils.loadInterpolator(this.f59271a.getContext(), this.f59273c.f59297g);
        }
        if (i10 == -1) {
            return new a(C7576c.m10067c(bVar.f59296f));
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

    /* JADX INFO: renamed from: e */
    public final void m24530e(C18371n c18371n) {
        b bVar = this.f59273c;
        if (bVar != null) {
            Iterator<C18364g> it = bVar.f59301k.iterator();
            while (it.hasNext()) {
                it.next().m24471a(c18371n);
            }
        } else {
            b bVar2 = this.f59275e;
            if (bVar2 != null) {
                Iterator<C18364g> it2 = bVar2.f59301k.iterator();
                while (it2.hasNext()) {
                    it2.next().m24471a(c18371n);
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final float m24531f() {
        C18379v c18379v;
        b bVar = this.f59273c;
        if (bVar == null || (c18379v = bVar.f59302l) == null) {
            return 0.0f;
        }
        return c18379v.f59337t;
    }

    /* JADX INFO: renamed from: g */
    public final int m24532g() {
        b bVar = this.f59273c;
        if (bVar == null) {
            return -1;
        }
        return bVar.f59294d;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:30:0x0089  */
    /* JADX WARN: Code duplicated, block: B:6:0x002d  */
    /* JADX INFO: renamed from: h */
    public final int m24533h(Context context, XmlResourceParser xmlResourceParser) {
        C8839c c8839c = new C8839c();
        c8839c.f30742e = false;
        int attributeCount = xmlResourceParser.getAttributeCount();
        int iM24528c = -1;
        int iM24528c2 = -1;
        for (int i10 = 0; i10 < attributeCount; i10++) {
            String attributeName = xmlResourceParser.getAttributeName(i10);
            String attributeValue = xmlResourceParser.getAttributeValue(i10);
            attributeName.getClass();
            switch (attributeName) {
                case "deriveConstraintsFrom":
                    iM24528c2 = m24528c(context, attributeValue);
                    break;
                case "constraintRotate":
                    try {
                        c8839c.f30740c = Integer.parseInt(attributeValue);
                        break;
                    } catch (NumberFormatException unused) {
                        attributeValue.getClass();
                        switch (attributeValue) {
                            case "x_left":
                                c8839c.f30740c = 4;
                                break;
                            case "left":
                                c8839c.f30740c = 2;
                                break;
                            case "none":
                                c8839c.f30740c = 0;
                                break;
                            case "right":
                                c8839c.f30740c = 1;
                                break;
                            case "x_right":
                                c8839c.f30740c = 3;
                                break;
                        }
                    }
                    break;
                case "id":
                    iM24528c = m24528c(context, attributeValue);
                    int iIndexOf = attributeValue.indexOf(47);
                    if (iIndexOf >= 0) {
                        attributeValue = attributeValue.substring(iIndexOf + 1);
                    }
                    this.f59278h.put(attributeValue, Integer.valueOf(iM24528c));
                    c8839c.f30738a = C18358a.m24461b(context, iM24528c);
                    break;
            }
        }
        if (iM24528c != -1) {
            int i11 = this.f59271a.f59209r0;
            c8839c.m11575l(context, xmlResourceParser);
            if (iM24528c2 != -1) {
                this.f59279i.put(iM24528c, iM24528c2);
            }
            this.f59277g.put(iM24528c, c8839c);
        }
        return iM24528c;
    }

    /* JADX INFO: renamed from: i */
    public final int m24534i(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                String name = xml.getName();
                if (2 == eventType && "ConstraintSet".equals(name)) {
                    return m24533h(context, xml);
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

    /* JADX INFO: renamed from: j */
    public final void m24535j(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), C18632d.f60084z);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == 0) {
                m24534i(context, typedArrayObtainStyledAttributes.getResourceId(index, -1));
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: k */
    public final void m24536k(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), C18632d.f60074p);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == 0) {
                int i11 = typedArrayObtainStyledAttributes.getInt(index, this.f59280j);
                this.f59280j = i11;
                if (i11 < 8) {
                    this.f59280j = 8;
                }
            } else if (index == 1) {
                this.f59281k = typedArrayObtainStyledAttributes.getInteger(index, 0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: l */
    public final void m24537l(int i10, C18374q c18374q) {
        SparseArray<C8839c> sparseArray = this.f59277g;
        C8839c c8839c = sparseArray.get(i10);
        c8839c.f30739b = c8839c.f30738a;
        int i11 = this.f59279i.get(i10);
        HashMap<Integer, C8839c.a> map = c8839c.f30743f;
        if (i11 > 0) {
            m24537l(i11, c18374q);
            C8839c c8839c2 = sparseArray.get(i11);
            if (c8839c2 == null) {
                C18358a.m24461b(this.f59271a.getContext(), i11);
                return;
            }
            c8839c.f30739b += "/" + c8839c2.f30739b;
            HashMap<Integer, C8839c.a> map2 = c8839c2.f30743f;
            for (Integer num : map2.keySet()) {
                num.getClass();
                C8839c.a aVar = map2.get(num);
                if (!map.containsKey(num)) {
                    map.put(num, new C8839c.a());
                }
                C8839c.a aVar2 = map.get(num);
                if (aVar2 != null) {
                    C8839c.b bVar = aVar2.f30748e;
                    if (!bVar.f30793b) {
                        bVar.m11585a(aVar.f30748e);
                    }
                    C8839c.d dVar = aVar2.f30746c;
                    if (!dVar.f30847a) {
                        C8839c.d dVar2 = aVar.f30746c;
                        dVar.f30847a = dVar2.f30847a;
                        dVar.f30848b = dVar2.f30848b;
                        dVar.f30850d = dVar2.f30850d;
                        dVar.f30851e = dVar2.f30851e;
                        dVar.f30849c = dVar2.f30849c;
                    }
                    C8839c.e eVar = aVar2.f30749f;
                    if (!eVar.f30853a) {
                        eVar.m11590a(aVar.f30749f);
                    }
                    C8839c.c cVar = aVar2.f30747d;
                    if (!cVar.f30834a) {
                        cVar.m11587a(aVar.f30747d);
                    }
                    for (String str : aVar.f30750g.keySet()) {
                        if (!aVar2.f30750g.containsKey(str)) {
                            aVar2.f30750g.put(str, aVar.f30750g.get(str));
                        }
                    }
                }
            }
        } else {
            c8839c.f30739b = C2446B.m3847a(new StringBuilder(), c8839c.f30739b, "  layout");
            int childCount = c18374q.getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = c18374q.getChildAt(i12);
                ConstraintLayout.C8835b c8835b = (ConstraintLayout.C8835b) childAt.getLayoutParams();
                int id2 = childAt.getId();
                if (c8839c.f30742e && id2 == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (!map.containsKey(Integer.valueOf(id2))) {
                    map.put(Integer.valueOf(id2), new C8839c.a());
                }
                C8839c.a aVar3 = map.get(Integer.valueOf(id2));
                if (aVar3 != null) {
                    C8839c.b bVar2 = aVar3.f30748e;
                    if (!bVar2.f30793b) {
                        aVar3.m11578c(id2, c8835b);
                        if (childAt instanceof AbstractC8838b) {
                            bVar2.f30810j0 = ((AbstractC8838b) childAt).getReferencedIds();
                            if (childAt instanceof Barrier) {
                                Barrier barrier = (Barrier) childAt;
                                bVar2.f30820o0 = barrier.getAllowsGoneWidget();
                                bVar2.f30804g0 = barrier.getType();
                                bVar2.f30806h0 = barrier.getMargin();
                            }
                        }
                        bVar2.f30793b = true;
                    }
                    C8839c.d dVar3 = aVar3.f30746c;
                    if (!dVar3.f30847a) {
                        dVar3.f30848b = childAt.getVisibility();
                        dVar3.f30850d = childAt.getAlpha();
                        dVar3.f30847a = true;
                    }
                    C8839c.e eVar2 = aVar3.f30749f;
                    if (!eVar2.f30853a) {
                        eVar2.f30853a = true;
                        eVar2.f30854b = childAt.getRotation();
                        eVar2.f30855c = childAt.getRotationX();
                        eVar2.f30856d = childAt.getRotationY();
                        eVar2.f30857e = childAt.getScaleX();
                        eVar2.f30858f = childAt.getScaleY();
                        float pivotX = childAt.getPivotX();
                        float pivotY = childAt.getPivotY();
                        if (pivotX != 0.0d || pivotY != 0.0d) {
                            eVar2.f30859g = pivotX;
                            eVar2.f30860h = pivotY;
                        }
                        eVar2.f30862j = childAt.getTranslationX();
                        eVar2.f30863k = childAt.getTranslationY();
                        eVar2.f30864l = childAt.getTranslationZ();
                        if (eVar2.f30865m) {
                            eVar2.f30866n = childAt.getElevation();
                        }
                    }
                }
            }
        }
        for (C8839c.a aVar4 : map.values()) {
            if (aVar4.f30751h != null) {
                if (aVar4.f30745b != null) {
                    Iterator<Integer> it = map.keySet().iterator();
                    while (it.hasNext()) {
                        C8839c.a aVarM11573j = c8839c.m11573j(it.next().intValue());
                        String str2 = aVarM11573j.f30748e.f30814l0;
                        if (str2 != null && aVar4.f30745b.matches(str2)) {
                            aVar4.f30751h.m11584e(aVarM11573j);
                            aVarM11573j.f30750g.putAll((HashMap) aVar4.f30750g.clone());
                        }
                    }
                } else {
                    aVar4.f30751h.m11584e(c8839c.m11573j(aVar4.f30744a));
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
    /* JADX INFO: renamed from: m */
    public final void m24538m(int i10, int i11) {
        int iM24765a;
        int iM24765a2;
        b bVar;
        ArrayList<b> arrayList;
        Iterator<b> it;
        b bVar2;
        b bVar3;
        b next;
        int i12;
        C18379v c18379v;
        C18634f c18634f = this.f59272b;
        if (c18634f != null) {
            iM24765a = c18634f.m24765a(i10);
            if (iM24765a == -1) {
                iM24765a = i10;
            }
            iM24765a2 = this.f59272b.m24765a(i11);
            if (iM24765a2 == -1) {
            }
            bVar = this.f59273c;
            if (bVar == null && bVar.f59293c == i11 && bVar.f59294d == i10) {
                return;
            }
            arrayList = this.f59274d;
            it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    bVar2 = this.f59275e;
                    for (b bVar4 : this.f59276f) {
                        if (bVar4.f59293c == i11) {
                            bVar2 = bVar4;
                        }
                    }
                    bVar3 = new b(this, bVar2);
                    bVar3.f59294d = iM24765a;
                    bVar3.f59293c = iM24765a2;
                    if (iM24765a != -1) {
                        arrayList.add(bVar3);
                    }
                    this.f59273c = bVar3;
                    return;
                }
                next = it.next();
                i12 = next.f59293c;
                if ((i12 != iM24765a2 && next.f59294d == iM24765a) || (i12 == i11 && next.f59294d == i10)) {
                    break;
                }
            }
            this.f59273c = next;
            c18379v = next.f59302l;
            if (c18379v != null) {
                c18379v.m24543c(this.f59286p);
            }
        }
        iM24765a = i10;
        iM24765a2 = i11;
        bVar = this.f59273c;
        if (bVar == null) {
        }
        arrayList = this.f59274d;
        it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                bVar2 = this.f59275e;
                while (r4.hasNext()) {
                    if (bVar4.f59293c == i11) {
                        bVar2 = bVar4;
                    }
                }
                bVar3 = new b(this, bVar2);
                bVar3.f59294d = iM24765a;
                bVar3.f59293c = iM24765a2;
                if (iM24765a != -1) {
                    arrayList.add(bVar3);
                }
                this.f59273c = bVar3;
                return;
            }
            next = it.next();
            i12 = next.f59293c;
            if (i12 != iM24765a2) {
            }
        }
        this.f59273c = next;
        c18379v = next.f59302l;
        if (c18379v != null) {
            c18379v.m24543c(this.f59286p);
        }
    }

    /* JADX INFO: renamed from: n */
    public final boolean m24539n() {
        Iterator<b> it = this.f59274d.iterator();
        while (it.hasNext()) {
            if (it.next().f59302l != null) {
                return true;
            }
        }
        b bVar = this.f59273c;
        return (bVar == null || bVar.f59302l == null) ? false : true;
    }

    /* JADX INFO: renamed from: f2.s$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final int f59291a;

        /* JADX INFO: renamed from: b */
        public final boolean f59292b;

        /* JADX INFO: renamed from: c */
        public int f59293c;

        /* JADX INFO: renamed from: d */
        public int f59294d;

        /* JADX INFO: renamed from: e */
        public int f59295e;

        /* JADX INFO: renamed from: f */
        public String f59296f;

        /* JADX INFO: renamed from: g */
        public int f59297g;

        /* JADX INFO: renamed from: h */
        public int f59298h;

        /* JADX INFO: renamed from: i */
        public final float f59299i;

        /* JADX INFO: renamed from: j */
        public final C18376s f59300j;

        /* JADX INFO: renamed from: k */
        public final ArrayList<C18364g> f59301k;

        /* JADX INFO: renamed from: l */
        public C18379v f59302l;

        /* JADX INFO: renamed from: m */
        public final ArrayList<a> f59303m;

        /* JADX INFO: renamed from: n */
        public final int f59304n;

        /* JADX INFO: renamed from: o */
        public final boolean f59305o;

        /* JADX INFO: renamed from: p */
        public int f59306p;

        /* JADX INFO: renamed from: q */
        public final int f59307q;

        /* JADX INFO: renamed from: r */
        public final int f59308r;

        /* JADX INFO: renamed from: f2.s$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class a implements View.OnClickListener {

            /* JADX INFO: renamed from: a */
            public final b f59309a;

            /* JADX INFO: renamed from: b */
            public final int f59310b;

            /* JADX INFO: renamed from: c */
            public final int f59311c;

            public a(Context context, b bVar, XmlResourceParser xmlResourceParser) {
                this.f59310b = -1;
                this.f59311c = 17;
                this.f59309a = bVar;
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), C18632d.f60075q);
                int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
                for (int i10 = 0; i10 < indexCount; i10++) {
                    int index = typedArrayObtainStyledAttributes.getIndex(i10);
                    if (index == 1) {
                        this.f59310b = typedArrayObtainStyledAttributes.getResourceId(index, this.f59310b);
                    } else if (index == 0) {
                        this.f59311c = typedArrayObtainStyledAttributes.getInt(index, this.f59311c);
                    }
                }
                typedArrayObtainStyledAttributes.recycle();
            }

            /* JADX INFO: renamed from: a */
            public final void m24540a(C18374q c18374q, int i10, b bVar) {
                int i11 = this.f59310b;
                View viewFindViewById = c18374q;
                if (i11 != -1) {
                    viewFindViewById = c18374q.findViewById(i11);
                }
                if (viewFindViewById == null) {
                    return;
                }
                int i12 = bVar.f59294d;
                int i13 = bVar.f59293c;
                if (i12 == -1) {
                    viewFindViewById.setOnClickListener(this);
                    return;
                }
                int i14 = this.f59311c;
                int i15 = i14 & 1;
                if (((i15 != 0 && i10 == i12) | (i15 != 0 && i10 == i12) | ((i14 & 256) != 0 && i10 == i12) | ((i14 & 16) != 0 && i10 == i13)) || ((i14 & 4096) != 0 && i10 == i13)) {
                    viewFindViewById.setOnClickListener(this);
                }
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                b bVar = this.f59309a;
                C18376s c18376s = bVar.f59300j;
                C18374q c18374q = c18376s.f59271a;
                if (c18374q.f59196g0) {
                    if (bVar.f59294d == -1) {
                        int currentState = c18374q.getCurrentState();
                        if (currentState == -1) {
                            c18374q.m24495G(bVar.f59293c);
                            return;
                        }
                        b bVar2 = new b(c18376s, bVar);
                        bVar2.f59294d = currentState;
                        bVar2.f59293c = bVar.f59293c;
                        c18374q.setTransition(bVar2);
                        c18374q.m24498r(1.0f);
                        c18374q.f59182Y0 = null;
                        return;
                    }
                    b bVar3 = c18376s.f59273c;
                    int i10 = this.f59311c;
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
                            c18374q.setTransition(bVar);
                        }
                        if (c18374q.getCurrentState() != c18374q.getEndState() && c18374q.getProgress() <= 0.5f) {
                            z10 = false;
                            z11 = z12;
                        }
                    } else {
                        z11 = z12;
                    }
                    if (bVar != bVar3) {
                        int i13 = bVar.f59293c;
                        int i14 = bVar.f59294d;
                        if (i14 != -1) {
                            int i15 = c18374q.f59188c0;
                            if (i15 != i14 && i15 != i13) {
                                return;
                            }
                        } else if (c18374q.f59188c0 == i13) {
                            return;
                        }
                    }
                    if (z11 && i11 != 0) {
                        c18374q.setTransition(bVar);
                        c18374q.m24498r(1.0f);
                        c18374q.f59182Y0 = null;
                        return;
                    }
                    if (z10 && i12 != 0) {
                        c18374q.setTransition(bVar);
                        c18374q.m24498r(0.0f);
                    } else if (z11 && (i10 & 256) != 0) {
                        c18374q.setTransition(bVar);
                        c18374q.setProgress(1.0f);
                    } else {
                        if (!z10 || (i10 & 4096) == 0) {
                            return;
                        }
                        c18374q.setTransition(bVar);
                        c18374q.setProgress(0.0f);
                    }
                }
            }
        }

        public b(C18376s c18376s, b bVar) {
            this.f59291a = -1;
            this.f59292b = false;
            this.f59293c = -1;
            this.f59294d = -1;
            this.f59295e = 0;
            this.f59296f = null;
            this.f59297g = -1;
            this.f59298h = C13449BR.sidePadding;
            this.f59299i = 0.0f;
            this.f59301k = new ArrayList<>();
            this.f59302l = null;
            this.f59303m = new ArrayList<>();
            this.f59304n = 0;
            this.f59305o = false;
            this.f59306p = -1;
            this.f59307q = 0;
            this.f59308r = 0;
            this.f59300j = c18376s;
            this.f59298h = c18376s.f59280j;
            if (bVar != null) {
                this.f59306p = bVar.f59306p;
                this.f59295e = bVar.f59295e;
                this.f59296f = bVar.f59296f;
                this.f59297g = bVar.f59297g;
                this.f59298h = bVar.f59298h;
                this.f59301k = bVar.f59301k;
                this.f59299i = bVar.f59299i;
                this.f59307q = bVar.f59307q;
            }
        }

        public b(C18376s c18376s, int i10) {
            this.f59291a = -1;
            this.f59292b = false;
            this.f59293c = -1;
            this.f59294d = -1;
            this.f59295e = 0;
            this.f59296f = null;
            this.f59297g = -1;
            this.f59298h = C13449BR.sidePadding;
            this.f59299i = 0.0f;
            this.f59301k = new ArrayList<>();
            this.f59302l = null;
            this.f59303m = new ArrayList<>();
            this.f59304n = 0;
            this.f59305o = false;
            this.f59306p = -1;
            this.f59307q = 0;
            this.f59308r = 0;
            this.f59291a = -1;
            this.f59300j = c18376s;
            this.f59294d = R.id.view_transition;
            this.f59293c = i10;
            this.f59298h = c18376s.f59280j;
            this.f59307q = c18376s.f59281k;
        }

        public b(C18376s c18376s, Context context, XmlResourceParser xmlResourceParser) {
            this.f59291a = -1;
            this.f59292b = false;
            this.f59293c = -1;
            this.f59294d = -1;
            this.f59295e = 0;
            this.f59296f = null;
            this.f59297g = -1;
            this.f59298h = C13449BR.sidePadding;
            this.f59299i = 0.0f;
            this.f59301k = new ArrayList<>();
            this.f59302l = null;
            this.f59303m = new ArrayList<>();
            this.f59304n = 0;
            this.f59305o = false;
            this.f59306p = -1;
            this.f59307q = 0;
            this.f59308r = 0;
            this.f59298h = c18376s.f59280j;
            this.f59307q = c18376s.f59281k;
            this.f59300j = c18376s;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), C18632d.f60081w);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                SparseArray<C8839c> sparseArray = c18376s.f59277g;
                if (index == 2) {
                    this.f59293c = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f59293c);
                    if (TtmlNode.TAG_LAYOUT.equals(resourceTypeName)) {
                        C8839c c8839c = new C8839c();
                        c8839c.m11574k(context, this.f59293c);
                        sparseArray.append(this.f59293c, c8839c);
                    } else if ("xml".equals(resourceTypeName)) {
                        this.f59293c = c18376s.m24534i(context, this.f59293c);
                    }
                } else if (index == 3) {
                    this.f59294d = typedArrayObtainStyledAttributes.getResourceId(index, this.f59294d);
                    String resourceTypeName2 = context.getResources().getResourceTypeName(this.f59294d);
                    if (TtmlNode.TAG_LAYOUT.equals(resourceTypeName2)) {
                        C8839c c8839c2 = new C8839c();
                        c8839c2.m11574k(context, this.f59294d);
                        sparseArray.append(this.f59294d, c8839c2);
                    } else if ("xml".equals(resourceTypeName2)) {
                        this.f59294d = c18376s.m24534i(context, this.f59294d);
                    }
                } else if (index == 6) {
                    int i11 = typedArrayObtainStyledAttributes.peekValue(index).type;
                    if (i11 == 1) {
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        this.f59297g = resourceId;
                        if (resourceId != -1) {
                            this.f59295e = -2;
                        }
                    } else if (i11 == 3) {
                        String string = typedArrayObtainStyledAttributes.getString(index);
                        this.f59296f = string;
                        if (string != null) {
                            if (string.indexOf("/") > 0) {
                                this.f59297g = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                this.f59295e = -2;
                            } else {
                                this.f59295e = -1;
                            }
                        }
                    } else {
                        this.f59295e = typedArrayObtainStyledAttributes.getInteger(index, this.f59295e);
                    }
                } else if (index == 4) {
                    int i12 = typedArrayObtainStyledAttributes.getInt(index, this.f59298h);
                    this.f59298h = i12;
                    if (i12 < 8) {
                        this.f59298h = 8;
                    }
                } else if (index == 8) {
                    this.f59299i = typedArrayObtainStyledAttributes.getFloat(index, this.f59299i);
                } else if (index == 1) {
                    this.f59304n = typedArrayObtainStyledAttributes.getInteger(index, this.f59304n);
                } else if (index == 0) {
                    this.f59291a = typedArrayObtainStyledAttributes.getResourceId(index, this.f59291a);
                } else if (index == 9) {
                    this.f59305o = typedArrayObtainStyledAttributes.getBoolean(index, this.f59305o);
                } else if (index == 7) {
                    this.f59306p = typedArrayObtainStyledAttributes.getInteger(index, -1);
                } else if (index == 5) {
                    this.f59307q = typedArrayObtainStyledAttributes.getInteger(index, 0);
                } else if (index == 10) {
                    this.f59308r = typedArrayObtainStyledAttributes.getInteger(index, 0);
                }
            }
            if (this.f59294d == -1) {
                this.f59292b = true;
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
