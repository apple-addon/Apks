package p153H2;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.Log;
import com.google.android.material.chip.C17581a;
import com.google.android.material.chip.Chip;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import p108F.C1204c0;
import p108F.C1206d0;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24879a;
import p965y2.C25281j;
import p965y2.C25282k;

/* JADX INFO: renamed from: H2.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1881a extends C24879a {

    /* JADX INFO: renamed from: H */
    public static final Rect f6060H = new Rect(Log.LOG_LEVEL_OFF, Log.LOG_LEVEL_OFF, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* JADX INFO: renamed from: L */
    public static final a f6061L = new a();

    /* JADX INFO: renamed from: M */
    public static final b f6062M = new b();

    /* JADX INFO: renamed from: h */
    public final AccessibilityManager f6067h;

    /* JADX INFO: renamed from: j */
    public final Chip f6068j;

    /* JADX INFO: renamed from: k */
    public c f6069k;

    /* JADX INFO: renamed from: d */
    public final Rect f6063d = new Rect();

    /* JADX INFO: renamed from: e */
    public final Rect f6064e = new Rect();

    /* JADX INFO: renamed from: f */
    public final Rect f6065f = new Rect();

    /* JADX INFO: renamed from: g */
    public final int[] f6066g = new int[2];

    /* JADX INFO: renamed from: l */
    public int f6070l = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: x */
    public int f6071x = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: y */
    public int f6072y = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: H2.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a {
    }

    /* JADX INFO: renamed from: H2.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b {
    }

    /* JADX INFO: renamed from: H2.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c extends C25282k {
        public c() {
        }

        @Override // p965y2.C25282k
        /* JADX INFO: renamed from: b */
        public final C25281j mo3138b(int i10) {
            return new C25281j(AccessibilityNodeInfo.obtain(AbstractC1881a.this.m3134n(i10).f86683a));
        }

        @Override // p965y2.C25282k
        /* JADX INFO: renamed from: c */
        public final C25281j mo3139c(int i10) {
            AbstractC1881a abstractC1881a = AbstractC1881a.this;
            int i11 = i10 == 2 ? abstractC1881a.f6070l : abstractC1881a.f6071x;
            if (i11 == Integer.MIN_VALUE) {
                return null;
            }
            return mo3138b(i11);
        }

        @Override // p965y2.C25282k
        /* JADX INFO: renamed from: d */
        public final boolean mo3140d(int i10, int i11, Bundle bundle) {
            int i12;
            AbstractC1881a abstractC1881a = AbstractC1881a.this;
            Chip chip = abstractC1881a.f6068j;
            if (i10 == -1) {
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                return chip.performAccessibilityAction(i11, bundle);
            }
            if (i11 == 1) {
                return abstractC1881a.m3136p(i10);
            }
            if (i11 == 2) {
                return abstractC1881a.m3130j(i10);
            }
            boolean z10 = false;
            if (i11 == 64) {
                AccessibilityManager accessibilityManager = abstractC1881a.f6067h;
                if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled() || (i12 = abstractC1881a.f6070l) == i10) {
                    return false;
                }
                if (i12 != Integer.MIN_VALUE) {
                    abstractC1881a.f6070l = Integer.MIN_VALUE;
                    abstractC1881a.f6068j.invalidate();
                    abstractC1881a.m3137q(i12, C16311C.DEFAULT_BUFFER_SEGMENT_SIZE);
                }
                abstractC1881a.f6070l = i10;
                chip.invalidate();
                abstractC1881a.m3137q(i10, 32768);
                return true;
            }
            if (i11 == 128) {
                if (abstractC1881a.f6070l != i10) {
                    return false;
                }
                abstractC1881a.f6070l = Integer.MIN_VALUE;
                chip.invalidate();
                abstractC1881a.m3137q(i10, C16311C.DEFAULT_BUFFER_SEGMENT_SIZE);
                return true;
            }
            Chip.C17580b c17580b = (Chip.C17580b) abstractC1881a;
            if (i11 == 16) {
                Chip chip2 = Chip.this;
                if (i10 == 0) {
                    return chip2.performClick();
                }
                if (i10 == 1) {
                    chip2.playSoundEffect(0);
                    View.OnClickListener onClickListener = chip2.f56013h;
                    if (onClickListener != null) {
                        onClickListener.onClick(chip2);
                        z10 = true;
                    }
                    if (chip2.f56006V) {
                        chip2.f56005U.m3137q(1, 1);
                    }
                }
            }
            return z10;
        }
    }

    public AbstractC1881a(Chip chip) {
        this.f6068j = chip;
        this.f6067h = (AccessibilityManager) chip.getContext().getSystemService("accessibility");
        chip.setFocusable(true);
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        if (chip.getImportantForAccessibility() == 0) {
            chip.setImportantForAccessibility(1);
        }
    }

    @Override // p943x2.C24879a
    /* JADX INFO: renamed from: b */
    public final C25282k mo3129b(View view) {
        if (this.f6069k == null) {
            this.f6069k = new c();
        }
        return this.f6069k;
    }

    @Override // p943x2.C24879a
    /* JADX INFO: renamed from: d */
    public final void mo1513d(View view, C25281j c25281j) {
        View.AccessibilityDelegate accessibilityDelegate = this.f84688a;
        AccessibilityNodeInfo accessibilityNodeInfo = c25281j.f86683a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        Chip chip = Chip.this;
        C17581a c17581a = chip.f56010e;
        accessibilityNodeInfo.setCheckable(c17581a != null && c17581a.f56076t0);
        accessibilityNodeInfo.setClickable(chip.isClickable());
        c25281j.m31342h(chip.getAccessibilityClassName());
        c25281j.m31346l(chip.getText());
    }

    /* JADX INFO: renamed from: j */
    public final boolean m3130j(int i10) {
        if (this.f6071x != i10) {
            return false;
        }
        this.f6071x = Integer.MIN_VALUE;
        Chip.C17580b c17580b = (Chip.C17580b) this;
        if (i10 == 1) {
            Chip chip = Chip.this;
            chip.f56000H = false;
            chip.refreshDrawableState();
        }
        m3137q(i10, 8);
        return true;
    }

    /* JADX INFO: renamed from: k */
    public final C25281j m3131k(int i10) {
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
        C25281j c25281j = new C25281j(accessibilityNodeInfoObtain);
        accessibilityNodeInfoObtain.setEnabled(true);
        accessibilityNodeInfoObtain.setFocusable(true);
        c25281j.m31342h("android.view.View");
        Rect rect = f6060H;
        accessibilityNodeInfoObtain.setBoundsInParent(rect);
        accessibilityNodeInfoObtain.setBoundsInScreen(rect);
        c25281j.f86684b = -1;
        Chip chip = this.f6068j;
        accessibilityNodeInfoObtain.setParent(chip);
        mo3135o(i10, c25281j);
        if (c25281j.m31341g() == null && accessibilityNodeInfoObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        Rect rect2 = this.f6064e;
        c25281j.m31340f(rect2);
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
        c25281j.f86685c = i10;
        accessibilityNodeInfoObtain.setSource(chip, i10);
        if (this.f6070l == i10) {
            accessibilityNodeInfoObtain.setAccessibilityFocused(true);
            c25281j.m31336a(128);
        } else {
            accessibilityNodeInfoObtain.setAccessibilityFocused(false);
            c25281j.m31336a(64);
        }
        boolean z10 = this.f6071x == i10;
        if (z10) {
            c25281j.m31336a(2);
        } else if (accessibilityNodeInfoObtain.isFocusable()) {
            c25281j.m31336a(1);
        }
        accessibilityNodeInfoObtain.setFocused(z10);
        int[] iArr = this.f6066g;
        chip.getLocationOnScreen(iArr);
        Rect rect3 = this.f6063d;
        accessibilityNodeInfoObtain.getBoundsInScreen(rect3);
        if (rect3.equals(rect)) {
            c25281j.m31340f(rect3);
            if (c25281j.f86684b != -1) {
                C25281j c25281j2 = new C25281j(AccessibilityNodeInfo.obtain());
                for (int i11 = c25281j.f86684b; i11 != -1; i11 = c25281j2.f86684b) {
                    c25281j2.f86684b = -1;
                    AccessibilityNodeInfo accessibilityNodeInfo = c25281j2.f86683a;
                    accessibilityNodeInfo.setParent(chip, -1);
                    accessibilityNodeInfo.setBoundsInParent(rect);
                    mo3135o(i11, c25281j2);
                    c25281j2.m31340f(rect2);
                    rect3.offset(rect2.left, rect2.top);
                }
            }
            rect3.offset(iArr[0] - chip.getScrollX(), iArr[1] - chip.getScrollY());
        }
        Rect rect4 = this.f6065f;
        if (chip.getLocalVisibleRect(rect4)) {
            rect4.offset(iArr[0] - chip.getScrollX(), iArr[1] - chip.getScrollY());
            if (rect3.intersect(rect4)) {
                AccessibilityNodeInfo accessibilityNodeInfo2 = c25281j.f86683a;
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
        return c25281j;
    }

    /* JADX INFO: renamed from: l */
    public abstract void mo3132l(ArrayList arrayList);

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
    /* JADX INFO: renamed from: m */
    public final boolean m3133m(int i10, Rect rect) {
        int i11;
        int i12;
        Object obj;
        Object obj2;
        C25281j c25281j;
        int i13;
        Rect rect2;
        int iM2107h;
        Rect rect3;
        int i14;
        C25281j c25281j2;
        int i15;
        int iM3144d;
        int iM3145e;
        ArrayList arrayList = new ArrayList();
        mo3132l(arrayList);
        C1204c0 c1204c0 = new C1204c0();
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            c1204c0.m2106g(((Integer) arrayList.get(i16)).intValue(), m3131k(((Integer) arrayList.get(i16)).intValue()));
        }
        int i17 = this.f6071x;
        int iM2105f = Integer.MIN_VALUE;
        C25281j c25281j3 = i17 == Integer.MIN_VALUE ? null : (C25281j) c1204c0.m2104e(i17);
        a aVar = f6061L;
        b bVar = f6062M;
        Chip chip = this.f6068j;
        if (i10 == 1 || i10 == 2) {
            i11 = 0;
            i12 = -1;
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            boolean z10 = chip.getLayoutDirection() == 1;
            bVar.getClass();
            int iM2107h2 = c1204c0.m2107h();
            ArrayList arrayList2 = new ArrayList(iM2107h2);
            for (int i18 = 0; i18 < iM2107h2; i18++) {
                arrayList2.add((C25281j) c1204c0.m2108i(i18));
            }
            Collections.sort(arrayList2, new C1882b.a(z10, aVar));
            if (i10 == 1) {
                int size = arrayList2.size();
                if (c25281j3 != null) {
                    size = arrayList2.indexOf(c25281j3);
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
                int iLastIndexOf = (c25281j3 == null ? -1 : arrayList2.lastIndexOf(c25281j3)) + 1;
                if (iLastIndexOf < size2) {
                    obj = arrayList2.get(iLastIndexOf);
                    obj2 = obj;
                } else {
                    obj2 = null;
                }
            }
            c25281j = (C25281j) obj2;
        } else {
            if (i10 != 17 && i10 != 33 && i10 != 66 && i10 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect4 = new Rect();
            int i20 = this.f6071x;
            if (i20 != Integer.MIN_VALUE) {
                m3134n(i20).m31340f(rect4);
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
                iM2107h = c1204c0.m2107h();
                rect3 = new Rect();
                c25281j = null;
                for (i14 = i11; i14 < iM2107h; i14++) {
                    c25281j2 = (C25281j) c1204c0.m2108i(i14);
                    if (c25281j2 == c25281j3) {
                        aVar.getClass();
                        c25281j2.m31340f(rect3);
                        if (C1882b.m3143c(i10, rect4, rect3)) {
                            if (C1882b.m3143c(i10, rect4, rect2) || C1882b.m3141a(i10, rect4, rect3, rect2)) {
                                rect2.set(rect3);
                                c25281j = c25281j2;
                            } else if (C1882b.m3141a(i10, rect4, rect2, rect3)) {
                                int iM3144d2 = C1882b.m3144d(i10, rect4, rect3);
                                int iM3145e2 = C1882b.m3145e(i10, rect4, rect3);
                                i15 = (iM3145e2 * iM3145e2) + (iM3144d2 * 13 * iM3144d2);
                                iM3144d = C1882b.m3144d(i10, rect4, rect2);
                                iM3145e = C1882b.m3145e(i10, rect4, rect2);
                                if (i15 < (iM3145e * iM3145e) + (iM3144d * 13 * iM3144d)) {
                                    rect2.set(rect3);
                                    c25281j = c25281j2;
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
            iM2107h = c1204c0.m2107h();
            rect3 = new Rect();
            c25281j = null;
            while (i14 < iM2107h) {
                c25281j2 = (C25281j) c1204c0.m2108i(i14);
                if (c25281j2 == c25281j3) {
                    aVar.getClass();
                    c25281j2.m31340f(rect3);
                    if (C1882b.m3143c(i10, rect4, rect3)) {
                        if (C1882b.m3143c(i10, rect4, rect2)) {
                            rect2.set(rect3);
                            c25281j = c25281j2;
                        } else if (C1882b.m3141a(i10, rect4, rect2, rect3)) {
                            int iM3144d3 = C1882b.m3144d(i10, rect4, rect3);
                            int iM3145e3 = C1882b.m3145e(i10, rect4, rect3);
                            i15 = (iM3145e3 * iM3145e3) + (iM3144d3 * 13 * iM3144d3);
                            iM3144d = C1882b.m3144d(i10, rect4, rect2);
                            iM3145e = C1882b.m3145e(i10, rect4, rect2);
                            if (i15 < (iM3145e * iM3145e) + (iM3144d * 13 * iM3144d)) {
                                rect2.set(rect3);
                                c25281j = c25281j2;
                            }
                        }
                    }
                }
            }
        }
        C25281j c25281j4 = c25281j;
        if (c25281j4 != null) {
            if (c1204c0.f3605a) {
                C1206d0.m2109a(c1204c0);
            }
            int i21 = c1204c0.f3608d;
            int i22 = i11;
            while (true) {
                if (i22 >= i21) {
                    i13 = i12;
                    break;
                }
                if (c1204c0.f3607c[i22] == c25281j4) {
                    i13 = i22;
                    break;
                }
                i22++;
            }
            iM2105f = c1204c0.m2105f(i13);
        }
        return m3136p(iM2105f);
    }

    /* JADX INFO: renamed from: n */
    public final C25281j m3134n(int i10) {
        if (i10 != -1) {
            return m3131k(i10);
        }
        Chip chip = this.f6068j;
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(chip);
        C25281j c25281j = new C25281j(accessibilityNodeInfoObtain);
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        chip.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
        ArrayList arrayList = new ArrayList();
        mo3132l(arrayList);
        if (accessibilityNodeInfoObtain.getChildCount() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            c25281j.f86683a.addChild(chip, ((Integer) arrayList.get(i11)).intValue());
        }
        return c25281j;
    }

    /* JADX INFO: renamed from: o */
    public abstract void mo3135o(int i10, C25281j c25281j);

    /* JADX INFO: renamed from: p */
    public final boolean m3136p(int i10) {
        int i11;
        Chip chip = this.f6068j;
        if ((!chip.isFocused() && !chip.requestFocus()) || (i11 = this.f6071x) == i10) {
            return false;
        }
        if (i11 != Integer.MIN_VALUE) {
            m3130j(i11);
        }
        if (i10 == Integer.MIN_VALUE) {
            return false;
        }
        this.f6071x = i10;
        Chip.C17580b c17580b = (Chip.C17580b) this;
        if (i10 == 1) {
            Chip chip2 = Chip.this;
            chip2.f56000H = true;
            chip2.refreshDrawableState();
        }
        m3137q(i10, 8);
        return true;
    }

    /* JADX INFO: renamed from: q */
    public final void m3137q(int i10, int i11) {
        View view;
        ViewParent parent;
        AccessibilityEvent accessibilityEventObtain;
        if (i10 == Integer.MIN_VALUE || !this.f6067h.isEnabled() || (parent = (view = this.f6068j).getParent()) == null) {
            return;
        }
        if (i10 != -1) {
            accessibilityEventObtain = AccessibilityEvent.obtain(i11);
            C25281j c25281jM3134n = m3134n(i10);
            accessibilityEventObtain.getText().add(c25281jM3134n.m31341g());
            AccessibilityNodeInfo accessibilityNodeInfo = c25281jM3134n.f86683a;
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
