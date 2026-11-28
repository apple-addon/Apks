package p943x2;

import android.view.View;
import android.view.ViewParent;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: x2.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24891m {

    /* JADX INFO: renamed from: a */
    public ViewParent f84721a;

    /* JADX INFO: renamed from: b */
    public ViewParent f84722b;

    /* JADX INFO: renamed from: c */
    public final View f84723c;

    /* JADX INFO: renamed from: d */
    public boolean f84724d;

    /* JADX INFO: renamed from: e */
    public int[] f84725e;

    public C24891m(View view) {
        this.f84723c = view;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m31038a(float f10, float f11, boolean z10) {
        ViewParent viewParentM31042e;
        if (this.f84724d && (viewParentM31042e = m31042e(0)) != null) {
            try {
                return viewParentM31042e.onNestedFling(this.f84723c, f10, f11, z10);
            } catch (AbstractMethodError unused) {
                Objects.toString(viewParentM31042e);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m31039b(float f10, float f11) {
        ViewParent viewParentM31042e;
        if (this.f84724d && (viewParentM31042e = m31042e(0)) != null) {
            try {
                return viewParentM31042e.onNestedPreFling(this.f84723c, f10, f11);
            } catch (AbstractMethodError unused) {
                Objects.toString(viewParentM31042e);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m31040c(int i10, int i11, int i12, int[] iArr, int[] iArr2) {
        ViewParent viewParentM31042e;
        int i13;
        int i14;
        int[] iArr3;
        if (!this.f84724d || (viewParentM31042e = m31042e(i12)) == null) {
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
        View view = this.f84723c;
        if (iArr2 != null) {
            view.getLocationInWindow(iArr2);
            i13 = iArr2[0];
            i14 = iArr2[1];
        } else {
            i13 = 0;
            i14 = 0;
        }
        if (iArr == null) {
            if (this.f84725e == null) {
                this.f84725e = new int[2];
            }
            iArr3 = this.f84725e;
        } else {
            iArr3 = iArr;
        }
        iArr3[0] = 0;
        iArr3[1] = 0;
        boolean z10 = viewParentM31042e instanceof InterfaceC24892n;
        View view2 = this.f84723c;
        if (z10) {
            ((InterfaceC24892n) viewParentM31042e).mo7163k(view2, i10, i11, iArr3, i12);
        } else if (i12 == 0) {
            try {
                viewParentM31042e.onNestedPreScroll(view2, i10, i11, iArr3);
            } catch (AbstractMethodError unused) {
                Objects.toString(viewParentM31042e);
            }
        }
        if (iArr2 != null) {
            view.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i13;
            iArr2[1] = iArr2[1] - i14;
        }
        return (iArr3[0] == 0 && iArr3[1] == 0) ? false : true;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m31041d(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        ViewParent viewParentM31042e;
        int i15;
        int i16;
        int[] iArr3;
        if (this.f84724d && (viewParentM31042e = m31042e(i14)) != null) {
            if (i10 != 0 || i11 != 0 || i12 != 0 || i13 != 0) {
                View view = this.f84723c;
                if (iArr != null) {
                    view.getLocationInWindow(iArr);
                    i15 = iArr[0];
                    i16 = iArr[1];
                } else {
                    i15 = 0;
                    i16 = 0;
                }
                if (iArr2 == null) {
                    if (this.f84725e == null) {
                        this.f84725e = new int[2];
                    }
                    int[] iArr4 = this.f84725e;
                    iArr4[0] = 0;
                    iArr4[1] = 0;
                    iArr3 = iArr4;
                } else {
                    iArr3 = iArr2;
                }
                boolean z10 = viewParentM31042e instanceof InterfaceC24893o;
                View view2 = this.f84723c;
                if (z10) {
                    ((InterfaceC24893o) viewParentM31042e).mo7164m(view2, i10, i11, i12, i13, i14, iArr3);
                } else {
                    iArr3[0] = iArr3[0] + i12;
                    iArr3[1] = iArr3[1] + i13;
                    if (viewParentM31042e instanceof InterfaceC24892n) {
                        ((InterfaceC24892n) viewParentM31042e).mo7165n(view2, i10, i11, i12, i13, i14);
                    } else if (i14 == 0) {
                        try {
                            viewParentM31042e.onNestedScroll(view2, i10, i11, i12, i13);
                        } catch (AbstractMethodError unused) {
                            Objects.toString(viewParentM31042e);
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

    /* JADX INFO: renamed from: e */
    public final ViewParent m31042e(int i10) {
        if (i10 == 0) {
            return this.f84721a;
        }
        if (i10 != 1) {
            return null;
        }
        return this.f84722b;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m31043f(int i10) {
        return m31042e(i10) != null;
    }

    /* JADX INFO: renamed from: g */
    public final void m31044g(boolean z10) {
        if (this.f84724d) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            C24861E.d.m30947p(this.f84723c);
        }
        this.f84724d = z10;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m31045h(int i10, int i11) {
        boolean zOnStartNestedScroll;
        if (!m31043f(i11)) {
            if (this.f84724d) {
                View view = this.f84723c;
                View view2 = view;
                for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                    boolean z10 = parent instanceof InterfaceC24892n;
                    if (z10) {
                        zOnStartNestedScroll = ((InterfaceC24892n) parent).mo7166o(view2, view, i10, i11);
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
                            this.f84721a = parent;
                        } else if (i11 == 1) {
                            this.f84722b = parent;
                        }
                        if (z10) {
                            ((InterfaceC24892n) parent).mo7161i(view2, view, i10, i11);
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

    /* JADX INFO: renamed from: i */
    public final void m31046i(int i10) {
        ViewParent viewParentM31042e = m31042e(i10);
        if (viewParentM31042e != null) {
            boolean z10 = viewParentM31042e instanceof InterfaceC24892n;
            View view = this.f84723c;
            if (z10) {
                ((InterfaceC24892n) viewParentM31042e).mo7162j(view, i10);
            } else if (i10 == 0) {
                try {
                    viewParentM31042e.onStopNestedScroll(view);
                } catch (AbstractMethodError unused) {
                    Objects.toString(viewParentM31042e);
                }
            }
            if (i10 == 0) {
                this.f84721a = null;
            } else {
                if (i10 != 1) {
                    return;
                }
                this.f84722b = null;
            }
        }
    }
}
