package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import p047C3.RunnableC0520e;
import p843r2.C22903d;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: renamed from: androidx.fragment.app.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UnknownNullness"})
public abstract class AbstractC9006Y {
    /* JADX INFO: renamed from: d */
    public static void m12291d(View view, List list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (list.get(i10) == view) {
                return;
            }
        }
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        if (C24861E.d.m30936e(view) != null) {
            list.add(view);
        }
        for (int i11 = size; i11 < list.size(); i11++) {
            View view2 = (View) list.get(i11);
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                int childCount = viewGroup.getChildCount();
                for (int i12 = 0; i12 < childCount; i12++) {
                    View childAt = viewGroup.getChildAt(i12);
                    int i13 = 0;
                    while (true) {
                        if (i13 >= size) {
                            if (C24861E.d.m30936e(childAt) == null) {
                                break;
                            }
                            list.add(childAt);
                            break;
                        } else if (list.get(i13) == childAt) {
                            break;
                        } else {
                            i13++;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m12292g(Rect rect, View view) {
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        if (view.isAttachedToWindow()) {
            RectF rectF = new RectF();
            rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
            view.getMatrix().mapRect(rectF);
            rectF.offset(view.getLeft(), view.getTop());
            Object parent = view.getParent();
            while (parent instanceof View) {
                View view2 = (View) parent;
                rectF.offset(-view2.getScrollX(), -view2.getScrollY());
                view2.getMatrix().mapRect(rectF);
                rectF.offset(view2.getLeft(), view2.getTop());
                parent = view2.getParent();
            }
            int[] iArr = new int[2];
            view.getRootView().getLocationOnScreen(iArr);
            rectF.offset(iArr[0], iArr[1]);
            rect.set(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
        }
    }

    /* JADX INFO: renamed from: h */
    public static boolean m12293h(List list) {
        return list == null || list.isEmpty();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo12275a(View view, Object obj);

    /* JADX INFO: renamed from: b */
    public abstract void mo12276b(Object obj, ArrayList<View> arrayList);

    /* JADX INFO: renamed from: c */
    public abstract void mo12277c(ViewGroup viewGroup, Object obj);

    /* JADX INFO: renamed from: e */
    public abstract boolean mo12278e(Object obj);

    /* JADX INFO: renamed from: f */
    public abstract Object mo12279f(Object obj);

    /* JADX INFO: renamed from: i */
    public abstract Object mo12280i(Object obj, Object obj2, Object obj3);

    /* JADX INFO: renamed from: j */
    public abstract Object mo12281j(Object obj, Object obj2);

    /* JADX INFO: renamed from: k */
    public abstract void mo12282k(Object obj, View view, ArrayList<View> arrayList);

    /* JADX INFO: renamed from: l */
    public abstract void mo12283l(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2);

    /* JADX INFO: renamed from: m */
    public abstract void mo12284m(View view, Object obj);

    /* JADX INFO: renamed from: n */
    public abstract void mo12285n(Object obj, Rect rect);

    /* JADX INFO: renamed from: o */
    public void mo12286o(Object obj, C22903d c22903d, RunnableC0520e runnableC0520e) {
        runnableC0520e.run();
    }

    /* JADX INFO: renamed from: p */
    public abstract void mo12287p(Object obj, View view, ArrayList<View> arrayList);

    /* JADX INFO: renamed from: q */
    public abstract void mo12288q(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2);

    /* JADX INFO: renamed from: r */
    public abstract Object mo12289r(Object obj);
}
