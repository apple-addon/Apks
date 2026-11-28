package androidx.databinding;

import G4.A;
import android.R;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import p338q8.W2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DataBinderMapperImpl f30584a = new DataBinderMapperImpl();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static W2 f30585b = null;

    public static <T extends ViewDataBinding> T a(View view) {
        W2 w10 = f30585b;
        T t9 = (T) ViewDataBinding.o(view);
        if (t9 != null) {
            return t9;
        }
        Object tag = view.getTag();
        if (!(tag instanceof String)) {
            throw new IllegalArgumentException("View is not a binding layout");
        }
        DataBinderMapperImpl dataBinderMapperImpl = f30584a;
        int layoutId = dataBinderMapperImpl.getLayoutId((String) tag);
        if (layoutId != 0) {
            return (T) dataBinderMapperImpl.getDataBinder(w10, view, layoutId);
        }
        throw new IllegalArgumentException(A.b(tag, "View is not a binding layout. Tag: "));
    }

    public static <T extends ViewDataBinding> T b(f fVar, ViewGroup viewGroup, int i10, int i11) {
        int childCount = viewGroup.getChildCount();
        int i12 = childCount - i10;
        DataBinderMapperImpl dataBinderMapperImpl = f30584a;
        if (i12 == 1) {
            return (T) dataBinderMapperImpl.getDataBinder(fVar, viewGroup.getChildAt(childCount - 1), i11);
        }
        View[] viewArr = new View[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            viewArr[i13] = viewGroup.getChildAt(i13 + i10);
        }
        return (T) dataBinderMapperImpl.getDataBinder(fVar, viewArr, i11);
    }

    public static <T extends ViewDataBinding> T c(View view) {
        while (view != null) {
            T t9 = (T) ViewDataBinding.o(view);
            if (t9 != null) {
                return t9;
            }
            Object tag = view.getTag();
            if (tag instanceof String) {
                String str = (String) tag;
                if (str.startsWith(TtmlNode.TAG_LAYOUT) && str.endsWith("_0")) {
                    char cCharAt = str.charAt(6);
                    int iIndexOf = str.indexOf(47, 7);
                    if (cCharAt == '/') {
                        if (iIndexOf == -1) {
                            return null;
                        }
                    } else if (cCharAt == '-' && iIndexOf != -1 && str.indexOf(47, iIndexOf + 1) == -1) {
                        return null;
                    }
                }
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    public static <T extends ViewDataBinding> T d(LayoutInflater layoutInflater, int i10, ViewGroup viewGroup, boolean z10, f fVar) {
        boolean z11 = viewGroup != null && z10;
        return z11 ? (T) b(fVar, viewGroup, z11 ? viewGroup.getChildCount() : 0, i10) : (T) f30584a.getDataBinder(fVar, layoutInflater.inflate(i10, viewGroup, z10), i10);
    }

    public static ViewDataBinding e(p212k.d dVar, int i10) {
        W2 w10 = f30585b;
        dVar.setContentView(i10);
        return b(w10, (ViewGroup) dVar.getWindow().getDecorView().findViewById(R.id.content), 0, i10);
    }
}
