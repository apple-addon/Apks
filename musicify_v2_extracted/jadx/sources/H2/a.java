package H2;

import F.c0;
import F.d0;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.Log;
import com.google.android.material.chip.Chip;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import p468x2.C6757a;
import p468x2.E;
import p468x2.Q;
import p488y2.j;
import p488y2.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends C6757a {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final Rect f6013H = new Rect(Log.LOG_LEVEL_OFF, Log.LOG_LEVEL_OFF, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final C0062a f6014L = new C0062a();

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final b f6015M = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AccessibilityManager f6020h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Chip f6021j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public c f6022k;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f6016d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f6017e = new Rect();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f6018f = new Rect();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f6019g = new int[2];
    public int l = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f6023x = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f6024y = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: H2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0062a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends k {
        public c() {
        }

        @Override // p488y2.k
        public final j b(int i10) {
            return new j(AccessibilityNodeInfo.obtain(a.this.n(i10).f84798a));
        }

        @Override // p488y2.k
        public final j c(int i10) {
            a aVar = a.this;
            int i11 = i10 == 2 ? aVar.l : aVar.f6023x;
            if (i11 == Integer.MIN_VALUE) {
                return null;
            }
            return b(i11);
        }

        @Override // p488y2.k
        public final boolean d(int i10, int i11, Bundle bundle) {
            int i12;
            a aVar = a.this;
            Chip chip = aVar.f6021j;
            if (i10 == -1) {
                WeakHashMap<View, Q> weakHashMap = E.f82782a;
                return chip.performAccessibilityAction(i11, bundle);
            }
            if (i11 == 1) {
                return aVar.p(i10);
            }
            if (i11 == 2) {
                return aVar.j(i10);
            }
            boolean z10 = false;
            if (i11 == 64) {
                AccessibilityManager accessibilityManager = aVar.f6020h;
                if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled() || (i12 = aVar.l) == i10) {
                    return false;
                }
                if (i12 != Integer.MIN_VALUE) {
                    aVar.l = Integer.MIN_VALUE;
                    aVar.f6021j.invalidate();
                    aVar.q(i12, C.DEFAULT_BUFFER_SEGMENT_SIZE);
                }
                aVar.l = i10;
                chip.invalidate();
                aVar.q(i10, 32768);
                return true;
            }
            if (i11 == 128) {
                if (aVar.l != i10) {
                    return false;
                }
                aVar.l = Integer.MIN_VALUE;
                chip.invalidate();
                aVar.q(i10, C.DEFAULT_BUFFER_SEGMENT_SIZE);
                return true;
            }
            Chip.b bVar = (Chip.b) aVar;
            if (i11 == 16) {
                Chip chip2 = Chip.this;
                if (i10 == 0) {
                    return chip2.performClick();
                }
                if (i10 == 1) {
                    chip2.playSoundEffect(0);
                    View.OnClickListener onClickListener = chip2.f54559h;
                    if (onClickListener != null) {
                        onClickListener.onClick(chip2);
                        z10 = true;
                    }
                    if (chip2.f54552V) {
                        chip2.f54551U.q(1, 1);
                    }
                }
            }
            return z10;
        }
    }

    public a(Chip chip) {
        this.f6021j = chip;
        this.f6020h = (AccessibilityManager) chip.getContext().getSystemService("accessibility");
        chip.setFocusable(true);
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        if (chip.getImportantForAccessibility() == 0) {
            chip.setImportantForAccessibility(1);
        }
    }

    @Override // p468x2.C6757a
    public final k b(View view) {
        if (this.f6022k == null) {
            this.f6022k = new c();
        }
        return this.f6022k;
    }

    @Override // p468x2.C6757a
    public final void d(View view, j jVar) {
        View.AccessibilityDelegate accessibilityDelegate = this.f82839a;
        AccessibilityNodeInfo accessibilityNodeInfo = jVar.f84798a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        Chip chip = Chip.this;
        com.google.android.material.chip.a aVar = chip.f54556e;
        accessibilityNodeInfo.setCheckable(aVar != null && aVar.f54621t0);
        accessibilityNodeInfo.setClickable(chip.isClickable());
        jVar.h(chip.getAccessibilityClassName());
        jVar.l(chip.getText());
    }

    public final boolean j(int i10) {
        if (this.f6023x != i10) {
            return false;
        }
        this.f6023x = Integer.MIN_VALUE;
        Chip.b bVar = (Chip.b) this;
        if (i10 == 1) {
            Chip chip = Chip.this;
            chip.f54546H = false;
            chip.refreshDrawableState();
        }
        q(i10, 8);
        return true;
    }

    public final j k(int i10) {
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
        j jVar = new j(accessibilityNodeInfoObtain);
        accessibilityNodeInfoObtain.setEnabled(true);
        accessibilityNodeInfoObtain.setFocusable(true);
        jVar.h("android.view.View");
        Rect rect = f6013H;
        accessibilityNodeInfoObtain.setBoundsInParent(rect);
        accessibilityNodeInfoObtain.setBoundsInScreen(rect);
        jVar.f84799b = -1;
        Chip chip = this.f6021j;
        accessibilityNodeInfoObtain.setParent(chip);
        o(i10, jVar);
        if (jVar.g() == null && accessibilityNodeInfoObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        Rect rect2 = this.f6017e;
        jVar.f(rect2);
        if (rect2.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int actions = accessibilityNodeInfoObtain.getActions();
        if ((actions & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((actions & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        accessibilityNodeInfoObtain.setPackageName(chip.getContext().getPackageName());
        jVar.f84800c = i10;
        accessibilityNodeInfoObtain.setSource(chip, i10);
        if (this.l == i10) {
            accessibilityNodeInfoObtain.setAccessibilityFocused(true);
            jVar.a(128);
        } else {
            accessibilityNodeInfoObtain.setAccessibilityFocused(false);
            jVar.a(64);
        }
        boolean z10 = this.f6023x == i10;
        if (z10) {
            jVar.a(2);
        } else if (accessibilityNodeInfoObtain.isFocusable()) {
            jVar.a(1);
        }
        accessibilityNodeInfoObtain.setFocused(z10);
        int[] iArr = this.f6019g;
        chip.getLocationOnScreen(iArr);
        Rect rect3 = this.f6016d;
        accessibilityNodeInfoObtain.getBoundsInScreen(rect3);
        if (rect3.equals(rect)) {
            jVar.f(rect3);
            if (jVar.f84799b != -1) {
                j jVar2 = new j(AccessibilityNodeInfo.obtain());
                for (int i11 = jVar.f84799b; i11 != -1; i11 = jVar2.f84799b) {
                    jVar2.f84799b = -1;
                    AccessibilityNodeInfo accessibilityNodeInfo = jVar2.f84798a;
                    accessibilityNodeInfo.setParent(chip, -1);
                    accessibilityNodeInfo.setBoundsInParent(rect);
                    o(i11, jVar2);
                    jVar2.f(rect2);
                    rect3.offset(rect2.left, rect2.top);
                }
            }
            rect3.offset(iArr[0] - chip.getScrollX(), iArr[1] - chip.getScrollY());
        }
        Rect rect4 = this.f6018f;
        if (chip.getLocalVisibleRect(rect4)) {
            rect4.offset(iArr[0] - chip.getScrollX(), iArr[1] - chip.getScrollY());
            if (rect3.intersect(rect4)) {
                AccessibilityNodeInfo accessibilityNodeInfo2 = jVar.f84798a;
                accessibilityNodeInfo2.setBoundsInScreen(rect3);
                if (!rect3.isEmpty() && chip.getWindowVisibility() == 0) {
                    Object parent = chip.getParent();
                    while (parent instanceof View) {
                        View view = (View) parent;
                        if (view.getAlpha() > 0.0f && view.getVisibility() == 0) {
                            parent = view.getParent();
                        }
                    }
                    if (parent != null) {
                        accessibilityNodeInfo2.setVisibleToUser(true);
                    }
                }
            }
        }
        return jVar;
    }

    public abstract void l(ArrayList arrayList);

    /* JADX WARN: Code duplicated, block: B:118:0x0159 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x0159 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x0159 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x0159 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:51:0x010b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0114  */
    /* JADX WARN: Code duplicated, block: B:57:0x0121  */
    /* JADX WARN: Code duplicated, block: B:66:0x0136  */
    /* JADX WARN: Code duplicated, block: B:68:0x0154  */
    /* JADX WARN: Code duplicated, block: B:89:0x01b1  */
    public final boolean m(int i10, Rect rect) {
        int i11;
        int i12;
        Object obj;
        Object obj2;
        j jVar;
        int i13;
        Rect rect2;
        int iH;
        Rect rect3;
        int i14;
        j jVar2;
        int i15;
        int iD;
        int iE;
        ArrayList arrayList = new ArrayList();
        l(arrayList);
        c0 c0Var = new c0();
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            c0Var.g(((Integer) arrayList.get(i16)).intValue(), k(((Integer) arrayList.get(i16)).intValue()));
        }
        int i17 = this.f6023x;
        int iF = Integer.MIN_VALUE;
        j jVar3 = i17 == Integer.MIN_VALUE ? null : (j) c0Var.e(i17);
        C0062a c0062a = f6014L;
        b bVar = f6015M;
        Chip chip = this.f6021j;
        if (i10 == 1 || i10 == 2) {
            i11 = 0;
            i12 = -1;
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            boolean z10 = chip.getLayoutDirection() == 1;
            bVar.getClass();
            int iH2 = c0Var.h();
            ArrayList arrayList2 = new ArrayList(iH2);
            for (int i18 = 0; i18 < iH2; i18++) {
                arrayList2.add((j) c0Var.i(i18));
            }
            Collections.sort(arrayList2, new H2.b.a(z10, c0062a));
            if (i10 == 1) {
                int size = arrayList2.size();
                if (jVar3 != null) {
                    size = arrayList2.indexOf(jVar3);
                }
                int i19 = size - 1;
                if (i19 >= 0) {
                    obj = arrayList2.get(i19);
                    obj2 = obj;
                } else {
                    obj2 = null;
                }
            } else {
                if (i10 != 2) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
                }
                int size2 = arrayList2.size();
                int iLastIndexOf = (jVar3 == null ? -1 : arrayList2.lastIndexOf(jVar3)) + 1;
                if (iLastIndexOf < size2) {
                    obj = arrayList2.get(iLastIndexOf);
                    obj2 = obj;
                } else {
                    obj2 = null;
                }
            }
            jVar = (j) obj2;
        } else {
            if (i10 != 17 && i10 != 33 && i10 != 66 && i10 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect4 = new Rect();
            int i20 = this.f6023x;
            if (i20 != Integer.MIN_VALUE) {
                n(i20).f(rect4);
            } else {
                if (rect != null) {
                    rect4.set(rect);
                } else {
                    int width = chip.getWidth();
                    int height = chip.getHeight();
                    if (i10 == 17) {
                        i12 = -1;
                        rect4.set(width, 0, width, height);
                    } else if (i10 == 33) {
                        i12 = -1;
                        rect4.set(0, height, width, height);
                    } else if (i10 == 66) {
                        rect4.set(-1, 0, -1, height);
                        i12 = -1;
                    } else {
                        if (i10 != 130) {
                            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        }
                        rect4.set(0, -1, width, -1);
                        i12 = -1;
                    }
                }
                rect2 = new Rect(rect4);
                if (i10 != 17) {
                    i11 = 0;
                    rect2.offset(rect4.width() + 1, 0);
                } else if (i10 != 33) {
                    i11 = 0;
                    rect2.offset(0, rect4.height() + 1);
                } else if (i10 != 66) {
                    i11 = 0;
                    rect2.offset(-(rect4.width() + 1), 0);
                } else {
                    if (i10 == 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    i11 = 0;
                    rect2.offset(0, -(rect4.height() + 1));
                }
                bVar.getClass();
                iH = c0Var.h();
                rect3 = new Rect();
                jVar = null;
                for (i14 = i11; i14 < iH; i14++) {
                    jVar2 = (j) c0Var.i(i14);
                    if (jVar2 == jVar3) {
                        c0062a.getClass();
                        jVar2.f(rect3);
                        if (H2.b.c(i10, rect4, rect3)) {
                            if (H2.b.c(i10, rect4, rect2) || H2.b.a(i10, rect4, rect3, rect2)) {
                                rect2.set(rect3);
                                jVar = jVar2;
                            } else if (H2.b.a(i10, rect4, rect2, rect3)) {
                                int iD2 = H2.b.d(i10, rect4, rect3);
                                int iE2 = H2.b.e(i10, rect4, rect3);
                                i15 = (iE2 * iE2) + (iD2 * 13 * iD2);
                                iD = H2.b.d(i10, rect4, rect2);
                                iE = H2.b.e(i10, rect4, rect2);
                                if (i15 < (iE * iE) + (iD * 13 * iD)) {
                                    rect2.set(rect3);
                                    jVar = jVar2;
                                }
                            }
                        }
                    }
                }
            }
            i12 = -1;
            rect2 = new Rect(rect4);
            if (i10 != 17) {
                i11 = 0;
                rect2.offset(rect4.width() + 1, 0);
            } else if (i10 != 33) {
                i11 = 0;
                rect2.offset(0, rect4.height() + 1);
            } else if (i10 != 66) {
                i11 = 0;
                rect2.offset(-(rect4.width() + 1), 0);
            } else {
                if (i10 == 130) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                }
                i11 = 0;
                rect2.offset(0, -(rect4.height() + 1));
            }
            bVar.getClass();
            iH = c0Var.h();
            rect3 = new Rect();
            jVar = null;
            while (i14 < iH) {
                jVar2 = (j) c0Var.i(i14);
                if (jVar2 == jVar3) {
                    c0062a.getClass();
                    jVar2.f(rect3);
                    if (H2.b.c(i10, rect4, rect3)) {
                        if (H2.b.c(i10, rect4, rect2)) {
                            rect2.set(rect3);
                            jVar = jVar2;
                        } else if (H2.b.a(i10, rect4, rect2, rect3)) {
                            int iD3 = H2.b.d(i10, rect4, rect3);
                            int iE3 = H2.b.e(i10, rect4, rect3);
                            i15 = (iE3 * iE3) + (iD3 * 13 * iD3);
                            iD = H2.b.d(i10, rect4, rect2);
                            iE = H2.b.e(i10, rect4, rect2);
                            if (i15 < (iE * iE) + (iD * 13 * iD)) {
                                rect2.set(rect3);
                                jVar = jVar2;
                            }
                        }
                    }
                }
            }
        }
        j jVar4 = jVar;
        if (jVar4 != null) {
            if (c0Var.f3595a) {
                d0.a(c0Var);
            }
            int i21 = c0Var.f3598d;
            int i22 = i11;
            while (true) {
                if (i22 >= i21) {
                    i13 = i12;
                    break;
                }
                if (c0Var.f3597c[i22] == jVar4) {
                    i13 = i22;
                    break;
                }
                i22++;
            }
            iF = c0Var.f(i13);
        }
        return p(iF);
    }

    public final j n(int i10) {
        if (i10 != -1) {
            return k(i10);
        }
        Chip chip = this.f6021j;
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(chip);
        j jVar = new j(accessibilityNodeInfoObtain);
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        chip.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
        ArrayList arrayList = new ArrayList();
        l(arrayList);
        if (accessibilityNodeInfoObtain.getChildCount() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            jVar.f84798a.addChild(chip, ((Integer) arrayList.get(i11)).intValue());
        }
        return jVar;
    }

    public abstract void o(int i10, j jVar);

    public final boolean p(int i10) {
        int i11;
        Chip chip = this.f6021j;
        if ((!chip.isFocused() && !chip.requestFocus()) || (i11 = this.f6023x) == i10) {
            return false;
        }
        if (i11 != Integer.MIN_VALUE) {
            j(i11);
        }
        if (i10 == Integer.MIN_VALUE) {
            return false;
        }
        this.f6023x = i10;
        Chip.b bVar = (Chip.b) this;
        if (i10 == 1) {
            Chip chip2 = Chip.this;
            chip2.f54546H = true;
            chip2.refreshDrawableState();
        }
        q(i10, 8);
        return true;
    }

    public final void q(int i10, int i11) {
        View view;
        ViewParent parent;
        AccessibilityEvent accessibilityEventObtain;
        if (i10 == Integer.MIN_VALUE || !this.f6020h.isEnabled() || (parent = (view = this.f6021j).getParent()) == null) {
            return;
        }
        if (i10 != -1) {
            accessibilityEventObtain = AccessibilityEvent.obtain(i11);
            j jVarN = n(i10);
            accessibilityEventObtain.getText().add(jVarN.g());
            AccessibilityNodeInfo accessibilityNodeInfo = jVarN.f84798a;
            accessibilityEventObtain.setContentDescription(accessibilityNodeInfo.getContentDescription());
            accessibilityEventObtain.setScrollable(accessibilityNodeInfo.isScrollable());
            accessibilityEventObtain.setPassword(accessibilityNodeInfo.isPassword());
            accessibilityEventObtain.setEnabled(accessibilityNodeInfo.isEnabled());
            accessibilityEventObtain.setChecked(accessibilityNodeInfo.isChecked());
            if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
                throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
            }
            accessibilityEventObtain.setClassName(accessibilityNodeInfo.getClassName());
            accessibilityEventObtain.setSource(view, i10);
            accessibilityEventObtain.setPackageName(view.getContext().getPackageName());
        } else {
            accessibilityEventObtain = AccessibilityEvent.obtain(i11);
            view.onInitializeAccessibilityEvent(accessibilityEventObtain);
        }
        parent.requestSendAccessibilityEvent(view, accessibilityEventObtain);
    }
}
