package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.Arrays;
import java.util.HashMap;
import p048c2.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class b extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f30282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f30283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f30284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j f30285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f30286e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f30287f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View[] f30288g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap<Integer, String> f30289h;

    public b(Context context) {
        super(context);
        this.f30282a = new int[32];
        this.f30288g = null;
        this.f30289h = new HashMap<>();
        this.f30284c = context;
        h(null);
    }

    public final void a(String str) {
        if (str == null || str.length() == 0 || this.f30284c == null) {
            return;
        }
        String strTrim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
        }
        int iG = g(strTrim);
        if (iG != 0) {
            this.f30289h.put(Integer.valueOf(iG), strTrim);
            b(iG);
        }
    }

    public final void b(int i10) {
        if (i10 == getId()) {
            return;
        }
        int i11 = this.f30283b + 1;
        int[] iArr = this.f30282a;
        if (i11 > iArr.length) {
            this.f30282a = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f30282a;
        int i12 = this.f30283b;
        iArr2[i12] = i10;
        this.f30283b = i12 + 1;
    }

    public final void c(String str) {
        if (str == null || str.length() == 0 || this.f30284c == null) {
            return;
        }
        String strTrim = str.trim();
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (constraintLayout == null) {
            return;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof ConstraintLayout.b) && strTrim.equals(((ConstraintLayout.b) layoutParams).f30220Y) && childAt.getId() != -1) {
                b(childAt.getId());
            }
        }
    }

    public final void d(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i10 = 0; i10 < this.f30283b; i10++) {
            View viewC = constraintLayout.c(this.f30282a[i10]);
            if (viewC != null) {
                viewC.setVisibility(visibility);
                if (elevation > 0.0f) {
                    viewC.setTranslationZ(viewC.getTranslationZ() + elevation);
                }
            }
        }
    }

    public final int f(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String resourceEntryName;
        if (str != null && (resources = this.f30284c.getResources()) != null) {
            int childCount = constraintLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = constraintLayout.getChildAt(i10);
                if (childAt.getId() != -1) {
                    try {
                        resourceEntryName = resources.getResourceEntryName(childAt.getId());
                    } catch (Resources.NotFoundException unused) {
                        resourceEntryName = null;
                    }
                    if (str.equals(resourceEntryName)) {
                        return childAt.getId();
                    }
                }
            }
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0038  */
    public final int g(String str) {
        int iF;
        HashMap<String, Integer> map;
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (!isInEditMode() || constraintLayout == null) {
            iF = 0;
        } else {
            Integer num = (str == null || (map = constraintLayout.f30194y) == null || !map.containsKey(str)) ? null : constraintLayout.f30194y.get(str);
            if (num instanceof Integer) {
                iF = num.intValue();
            } else {
                iF = 0;
            }
        }
        if (iF == 0 && constraintLayout != null) {
            iF = f(constraintLayout, str);
        }
        if (iF == 0) {
            try {
                iF = p134g2.c.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        if (iF != 0) {
            return iF;
        }
        Context context = this.f30284c;
        return context.getResources().getIdentifier(str, "id", context.getPackageName());
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f30282a, this.f30283b);
    }

    public void h(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, p134g2.d.f58507b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 35) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f30286e = string;
                    setIds(string);
                } else if (index == 36) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.f30287f = string2;
                    setReferenceTags(string2);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void i(c.a aVar, j jVar, d.a aVar2, SparseArray sparseArray) {
        c.b bVar = aVar.f30303e;
        int[] iArr = bVar.f30364j0;
        int i10 = 0;
        if (iArr != null) {
            setReferencedIds(iArr);
        } else {
            String str = bVar.f30366k0;
            if (str != null) {
                if (str.length() > 0) {
                    String[] strArrSplit = bVar.f30366k0.split(",");
                    getContext();
                    int[] iArrCopyOf = new int[strArrSplit.length];
                    int i11 = 0;
                    for (String str2 : strArrSplit) {
                        int iG = g(str2.trim());
                        if (iG != 0) {
                            iArrCopyOf[i11] = iG;
                            i11++;
                        }
                    }
                    if (i11 != strArrSplit.length) {
                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i11);
                    }
                    bVar.f30364j0 = iArrCopyOf;
                } else {
                    bVar.f30364j0 = null;
                }
            }
        }
        jVar.b();
        if (bVar.f30364j0 == null) {
            return;
        }
        while (true) {
            int[] iArr2 = bVar.f30364j0;
            if (i10 >= iArr2.length) {
                return;
            }
            p048c2.e eVar = (p048c2.e) sparseArray.get(iArr2[i10]);
            if (eVar != null) {
                jVar.a(eVar);
            }
            i10++;
        }
    }

    public final void k() {
        if (this.f30285d == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.b) {
            ((ConstraintLayout.b) layoutParams).f30254q0 = this.f30285d;
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f30286e;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f30287f;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        setMeasuredDimension(0, 0);
    }

    public void setIds(String str) {
        this.f30286e = str;
        if (str == null) {
            return;
        }
        int i10 = 0;
        this.f30283b = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i10);
            if (iIndexOf == -1) {
                a(str.substring(i10));
                return;
            } else {
                a(str.substring(i10, iIndexOf));
                i10 = iIndexOf + 1;
            }
        }
    }

    public void setReferenceTags(String str) {
        this.f30287f = str;
        if (str == null) {
            return;
        }
        int i10 = 0;
        this.f30283b = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i10);
            if (iIndexOf == -1) {
                c(str.substring(i10));
                return;
            } else {
                c(str.substring(i10, iIndexOf));
                i10 = iIndexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f30286e = null;
        this.f30283b = 0;
        for (int i10 : iArr) {
            b(i10);
        }
    }

    @Override // android.view.View
    public final void setTag(int i10, Object obj) {
        super.setTag(i10, obj);
        if (obj == null && this.f30286e == null) {
            b(i10);
        }
    }

    public b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f30282a = new int[32];
        this.f30288g = null;
        this.f30289h = new HashMap<>();
        this.f30284c = context;
        h(attributeSet);
    }

    public b(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f30282a = new int[32];
        this.f30288g = null;
        this.f30289h = new HashMap<>();
        this.f30284c = context;
        h(attributeSet);
    }

    public void e(ConstraintLayout constraintLayout) {
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    public void j(p048c2.e eVar, boolean z10) {
    }
}
