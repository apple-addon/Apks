package p468x2;

import android.view.View;
import android.view.ViewParent;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: x2.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6769m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewParent f82872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewParent f82873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f82874c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f82875d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f82876e;

    public C6769m(View view) {
        this.f82874c = view;
    }

    public final boolean a(float f10, float f11, boolean z10) {
        ViewParent viewParentE;
        if (this.f82875d && (viewParentE = e(0)) != null) {
            try {
                return viewParentE.onNestedFling(this.f82874c, f10, f11, z10);
            } catch (AbstractMethodError unused) {
                Objects.toString(viewParentE);
            }
        }
        return false;
    }

    public final boolean b(float f10, float f11) {
        ViewParent viewParentE;
        if (this.f82875d && (viewParentE = e(0)) != null) {
            try {
                return viewParentE.onNestedPreFling(this.f82874c, f10, f11);
            } catch (AbstractMethodError unused) {
                Objects.toString(viewParentE);
            }
        }
        return false;
    }

    public final boolean c(int i10, int i11, int i12, int[] iArr, int[] iArr2) {
        ViewParent viewParentE;
        int i13;
        int i14;
        int[] iArr3;
        if (!this.f82875d || (viewParentE = e(i12)) == null) {
            return false;
        }
        if (i10 == 0 && i11 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        View view = this.f82874c;
        if (iArr2 != null) {
            view.getLocationInWindow(iArr2);
            i13 = iArr2[0];
            i14 = iArr2[1];
        } else {
            i13 = 0;
            i14 = 0;
        }
        if (iArr == null) {
            if (this.f82876e == null) {
                this.f82876e = new int[2];
            }
            iArr3 = this.f82876e;
        } else {
            iArr3 = iArr;
        }
        iArr3[0] = 0;
        iArr3[1] = 0;
        boolean z10 = viewParentE instanceof InterfaceC6770n;
        View view2 = this.f82874c;
        if (z10) {
            ((InterfaceC6770n) viewParentE).k(view2, i10, i11, iArr3, i12);
        } else if (i12 == 0) {
            try {
                viewParentE.onNestedPreScroll(view2, i10, i11, iArr3);
            } catch (AbstractMethodError unused) {
                Objects.toString(viewParentE);
            }
        }
        if (iArr2 != null) {
            view.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i13;
            iArr2[1] = iArr2[1] - i14;
        }
        return (iArr3[0] == 0 && iArr3[1] == 0) ? false : true;
    }

    public final boolean d(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        ViewParent viewParentE;
        int i15;
        int i16;
        int[] iArr3;
        if (this.f82875d && (viewParentE = e(i14)) != null) {
            if (i10 != 0 || i11 != 0 || i12 != 0 || i13 != 0) {
                View view = this.f82874c;
                if (iArr != null) {
                    view.getLocationInWindow(iArr);
                    i15 = iArr[0];
                    i16 = iArr[1];
                } else {
                    i15 = 0;
                    i16 = 0;
                }
                if (iArr2 == null) {
                    if (this.f82876e == null) {
                        this.f82876e = new int[2];
                    }
                    int[] iArr4 = this.f82876e;
                    iArr4[0] = 0;
                    iArr4[1] = 0;
                    iArr3 = iArr4;
                } else {
                    iArr3 = iArr2;
                }
                boolean z10 = viewParentE instanceof InterfaceC6771o;
                View view2 = this.f82874c;
                if (z10) {
                    ((InterfaceC6771o) viewParentE).m(view2, i10, i11, i12, i13, i14, iArr3);
                } else {
                    iArr3[0] = iArr3[0] + i12;
                    iArr3[1] = iArr3[1] + i13;
                    if (viewParentE instanceof InterfaceC6770n) {
                        ((InterfaceC6770n) viewParentE).n(view2, i10, i11, i12, i13, i14);
                    } else if (i14 == 0) {
                        try {
                            viewParentE.onNestedScroll(view2, i10, i11, i12, i13);
                        } catch (AbstractMethodError unused) {
                            Objects.toString(viewParentE);
                        }
                    }
                }
                if (iArr != null) {
                    view.getLocationInWindow(iArr);
                    iArr[0] = iArr[0] - i15;
                    iArr[1] = iArr[1] - i16;
                }
                return true;
            }
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                return false;
            }
        }
        return false;
    }

    public final ViewParent e(int i10) {
        if (i10 == 0) {
            return this.f82872a;
        }
        if (i10 != 1) {
            return null;
        }
        return this.f82873b;
    }

    public final boolean f(int i10) {
        return e(i10) != null;
    }

    public final void g(boolean z10) {
        if (this.f82875d) {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            E.d.p(this.f82874c);
        }
        this.f82875d = z10;
    }

    public final boolean h(int i10, int i11) {
        boolean zOnStartNestedScroll;
        if (!f(i11)) {
            if (this.f82875d) {
                View view = this.f82874c;
                View view2 = view;
                for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                    boolean z10 = parent instanceof InterfaceC6770n;
                    if (z10) {
                        zOnStartNestedScroll = ((InterfaceC6770n) parent).o(view2, view, i10, i11);
                    } else if (i11 == 0) {
                        try {
                            zOnStartNestedScroll = parent.onStartNestedScroll(view2, view, i10);
                        } catch (AbstractMethodError unused) {
                            Objects.toString(parent);
                            zOnStartNestedScroll = false;
                        }
                    } else {
                        zOnStartNestedScroll = false;
                    }
                    if (zOnStartNestedScroll) {
                        if (i11 == 0) {
                            this.f82872a = parent;
                        } else if (i11 == 1) {
                            this.f82873b = parent;
                        }
                        if (z10) {
                            ((InterfaceC6770n) parent).i(view2, view, i10, i11);
                        } else if (i11 == 0) {
                            try {
                                parent.onNestedScrollAccepted(view2, view, i10);
                            } catch (AbstractMethodError unused2) {
                                Objects.toString(parent);
                            }
                        }
                    } else {
                        if (parent instanceof View) {
                            view2 = (View) parent;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final void i(int i10) {
        ViewParent viewParentE = e(i10);
        if (viewParentE != null) {
            boolean z10 = viewParentE instanceof InterfaceC6770n;
            View view = this.f82874c;
            if (z10) {
                ((InterfaceC6770n) viewParentE).j(view, i10);
            } else if (i10 == 0) {
                try {
                    viewParentE.onStopNestedScroll(view);
                } catch (AbstractMethodError unused) {
                    Objects.toString(viewParentE);
                }
            }
            if (i10 == 0) {
                this.f82872a = null;
            } else {
                if (i10 != 1) {
                    return;
                }
                this.f82873b = null;
            }
        }
    }
}
