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
import p573c2.C10111e;
import p573c2.C10116j;
import p650g2.C18631c;
import p650g2.C18632d;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8838b extends View {

    /* JADX INFO: renamed from: a */
    public int[] f30727a;

    /* JADX INFO: renamed from: b */
    public int f30728b;

    /* JADX INFO: renamed from: c */
    public final Context f30729c;

    /* JADX INFO: renamed from: d */
    public C10116j f30730d;

    /* JADX INFO: renamed from: e */
    public String f30731e;

    /* JADX INFO: renamed from: f */
    public String f30732f;

    /* JADX INFO: renamed from: g */
    public View[] f30733g;

    /* JADX INFO: renamed from: h */
    public final HashMap<Integer, String> f30734h;

    public AbstractC8838b(Context context) {
        super(context);
        this.f30727a = new int[32];
        this.f30733g = null;
        this.f30734h = new HashMap<>();
        this.f30729c = context;
        mo11530h(null);
    }

    /* JADX INFO: renamed from: a */
    public final void m11552a(String str) {
        if (str == null || str.length() == 0 || this.f30729c == null) {
            return;
        }
        String strTrim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
        }
        int iM11558g = m11558g(strTrim);
        if (iM11558g != 0) {
            this.f30734h.put(Integer.valueOf(iM11558g), strTrim);
            m11553b(iM11558g);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m11553b(int i10) {
        if (i10 == getId()) {
            return;
        }
        int i11 = this.f30728b + 1;
        int[] iArr = this.f30727a;
        if (i11 > iArr.length) {
            this.f30727a = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f30727a;
        int i12 = this.f30728b;
        iArr2[i12] = i10;
        this.f30728b = i12 + 1;
    }

    /* JADX INFO: renamed from: c */
    public final void m11554c(String str) {
        if (str == null || str.length() == 0 || this.f30729c == null) {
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
            if ((layoutParams instanceof ConstraintLayout.C8835b) && strTrim.equals(((ConstraintLayout.C8835b) layoutParams).f30663Y) && childAt.getId() != -1) {
                m11553b(childAt.getId());
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m11555d(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i10 = 0; i10 < this.f30728b; i10++) {
            View viewM11536c = constraintLayout.m11536c(this.f30727a[i10]);
            if (viewM11536c != null) {
                viewM11536c.setVisibility(visibility);
                if (elevation > 0.0f) {
                    viewM11536c.setTranslationZ(viewM11536c.getTranslationZ() + elevation);
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final int m11557f(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String resourceEntryName;
        if (str != null && (resources = this.f30729c.getResources()) != null) {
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
    /* JADX INFO: renamed from: g */
    public final int m11558g(String str) {
        int iM11557f;
        HashMap<String, Integer> map;
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (!isInEditMode() || constraintLayout == null) {
            iM11557f = 0;
        } else {
            Integer num = (str == null || (map = constraintLayout.f30637y) == null || !map.containsKey(str)) ? null : constraintLayout.f30637y.get(str);
            if (num instanceof Integer) {
                iM11557f = num.intValue();
            } else {
                iM11557f = 0;
            }
        }
        if (iM11557f == 0 && constraintLayout != null) {
            iM11557f = m11557f(constraintLayout, str);
        }
        if (iM11557f == 0) {
            try {
                iM11557f = C18631c.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        if (iM11557f != 0) {
            return iM11557f;
        }
        Context context = this.f30729c;
        return context.getResources().getIdentifier(str, "id", context.getPackageName());
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f30727a, this.f30728b);
    }

    /* JADX INFO: renamed from: h */
    public void mo11530h(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C18632d.f60060b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 35) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f30731e = string;
                    setIds(string);
                } else if (index == 36) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.f30732f = string2;
                    setReferenceTags(string2);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: i */
    public void mo11531i(C8839c.a aVar, C10116j c10116j, C8840d.a aVar2, SparseArray sparseArray) {
        C8839c.b bVar = aVar.f30748e;
        int[] iArr = bVar.f30810j0;
        int i10 = 0;
        if (iArr != null) {
            setReferencedIds(iArr);
        } else {
            String str = bVar.f30812k0;
            if (str != null) {
                if (str.length() > 0) {
                    String[] strArrSplit = bVar.f30812k0.split(",");
                    getContext();
                    int[] iArrCopyOf = new int[strArrSplit.length];
                    int i11 = 0;
                    for (String str2 : strArrSplit) {
                        int iM11558g = m11558g(str2.trim());
                        if (iM11558g != 0) {
                            iArrCopyOf[i11] = iM11558g;
                            i11++;
                        }
                    }
                    if (i11 != strArrSplit.length) {
                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i11);
                    }
                    bVar.f30810j0 = iArrCopyOf;
                } else {
                    bVar.f30810j0 = null;
                }
            }
        }
        c10116j.mo14574b();
        if (bVar.f30810j0 == null) {
            return;
        }
        while (true) {
            int[] iArr2 = bVar.f30810j0;
            if (i10 >= iArr2.length) {
                return;
            }
            C10111e c10111e = (C10111e) sparseArray.get(iArr2[i10]);
            if (c10111e != null) {
                c10116j.mo14573a(c10111e);
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m11559k() {
        if (this.f30730d == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.C8835b) {
            ((ConstraintLayout.C8835b) layoutParams).f30698q0 = this.f30730d;
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f30731e;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f30732f;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        setMeasuredDimension(0, 0);
    }

    public void setIds(String str) {
        this.f30731e = str;
        if (str == null) {
            return;
        }
        int i10 = 0;
        this.f30728b = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i10);
            if (iIndexOf == -1) {
                m11552a(str.substring(i10));
                return;
            } else {
                m11552a(str.substring(i10, iIndexOf));
                i10 = iIndexOf + 1;
            }
        }
    }

    public void setReferenceTags(String str) {
        this.f30732f = str;
        if (str == null) {
            return;
        }
        int i10 = 0;
        this.f30728b = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i10);
            if (iIndexOf == -1) {
                m11554c(str.substring(i10));
                return;
            } else {
                m11554c(str.substring(i10, iIndexOf));
                i10 = iIndexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f30731e = null;
        this.f30728b = 0;
        for (int i10 : iArr) {
            m11553b(i10);
        }
    }

    @Override // android.view.View
    public final void setTag(int i10, Object obj) {
        super.setTag(i10, obj);
        if (obj == null && this.f30731e == null) {
            m11553b(i10);
        }
    }

    public AbstractC8838b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f30727a = new int[32];
        this.f30733g = null;
        this.f30734h = new HashMap<>();
        this.f30729c = context;
        mo11530h(attributeSet);
    }

    public AbstractC8838b(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f30727a = new int[32];
        this.f30733g = null;
        this.f30734h = new HashMap<>();
        this.f30729c = context;
        mo11530h(attributeSet);
    }

    /* JADX INFO: renamed from: e */
    public void mo11556e(ConstraintLayout constraintLayout) {
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    /* JADX INFO: renamed from: j */
    public void mo11532j(C10111e c10111e, boolean z10) {
    }
}
