package androidx.databinding;

import android.R;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import p134G4.C1505A;
import p722k.ActivityC19609d;
import p829q8.C22245W2;

/* JADX INFO: renamed from: androidx.databinding.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8878g {

    /* JADX INFO: renamed from: a */
    public static final DataBinderMapperImpl f31038a = new DataBinderMapperImpl();

    /* JADX INFO: renamed from: b */
    public static C22245W2 f31039b = null;

    /* JADX INFO: renamed from: a */
    public static <T extends ViewDataBinding> T m11712a(View view) {
        C22245W2 c22245w2 = f31039b;
        T t9 = (T) ViewDataBinding.m11676o(view);
        if (t9 != null) {
            return t9;
        }
        Object tag = view.getTag();
        if (!(tag instanceof String)) {
            throw new IllegalArgumentException("View is not a binding layout");
        }
        DataBinderMapperImpl dataBinderMapperImpl = f31038a;
        int layoutId = dataBinderMapperImpl.getLayoutId((String) tag);
        if (layoutId != 0) {
            return (T) dataBinderMapperImpl.getDataBinder(c22245w2, view, layoutId);
        }
        throw new IllegalArgumentException(C1505A.m2595b(tag, "View is not a binding layout. Tag: "));
    }

    /* JADX INFO: renamed from: b */
    public static <T extends ViewDataBinding> T m11713b(InterfaceC8877f interfaceC8877f, ViewGroup viewGroup, int i10, int i11) {
        int childCount = viewGroup.getChildCount();
        int i12 = childCount - i10;
        DataBinderMapperImpl dataBinderMapperImpl = f31038a;
        if (i12 == 1) {
            return (T) dataBinderMapperImpl.getDataBinder(interfaceC8877f, viewGroup.getChildAt(childCount - 1), i11);
        }
        View[] viewArr = new View[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            viewArr[i13] = viewGroup.getChildAt(i13 + i10);
        }
        return (T) dataBinderMapperImpl.getDataBinder(interfaceC8877f, viewArr, i11);
    }

    /* JADX INFO: renamed from: c */
    public static <T extends ViewDataBinding> T m11714c(View view) {
        while (view != null) {
            T t9 = (T) ViewDataBinding.m11676o(view);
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

    /* JADX INFO: renamed from: d */
    public static <T extends ViewDataBinding> T m11715d(LayoutInflater layoutInflater, int i10, ViewGroup viewGroup, boolean z10, InterfaceC8877f interfaceC8877f) {
        boolean z11 = viewGroup != null && z10;
        return z11 ? (T) m11713b(interfaceC8877f, viewGroup, z11 ? viewGroup.getChildCount() : 0, i10) : (T) f31038a.getDataBinder(interfaceC8877f, layoutInflater.inflate(i10, viewGroup, z10), i10);
    }

    /* JADX INFO: renamed from: e */
    public static ViewDataBinding m11716e(ActivityC19609d activityC19609d, int i10) {
        C22245W2 c22245w2 = f31039b;
        activityC19609d.setContentView(i10);
        return m11713b(c22245w2, (ViewGroup) activityC19609d.getWindow().getDecorView().findViewById(R.id.content), 0, i10);
    }
}
