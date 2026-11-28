package p433v5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import com.apple.android.music.R;
import java.util.HashMap;
import p468x2.E;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class B extends p {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final String[] f77234f0 = {"android:visibility:visibility", "android:visibility:parent"};

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f77235e0 = 3;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AnimatorListenerAdapter implements p.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f77236a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f77237b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ViewGroup f77238c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f77240e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f77241f = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f77239d = true;

        public a(View view, int i10) {
            this.f77236a = view;
            this.f77237b = i10;
            this.f77238c = (ViewGroup) view.getParent();
            h(true);
        }

        @Override // v5.p.d
        public final void a() {
            h(false);
            if (this.f77241f) {
                return;
            }
            x.a aVar = x.f77392a;
            this.f77236a.setTransitionVisibility(this.f77237b);
        }

        @Override // v5.p.d
        public final void d() {
            h(true);
            if (this.f77241f) {
                return;
            }
            x.a aVar = x.f77392a;
            this.f77236a.setTransitionVisibility(0);
        }

        @Override // v5.p.d
        public final void e(p pVar) {
            pVar.y(this);
        }

        public final void h(boolean z10) {
            ViewGroup viewGroup;
            if (!this.f77239d || this.f77240e == z10 || (viewGroup = this.f77238c) == null) {
                return;
            }
            this.f77240e = z10;
            viewGroup.suppressLayout(z10);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.f77241f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (!this.f77241f) {
                x.a aVar = x.f77392a;
                this.f77236a.setTransitionVisibility(this.f77237b);
                ViewGroup viewGroup = this.f77238c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            h(false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator, boolean z10) {
            if (z10) {
                x.a aVar = x.f77392a;
                this.f77236a.setTransitionVisibility(0);
                ViewGroup viewGroup = this.f77238c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator, boolean z10) {
            if (z10) {
                return;
            }
            if (!this.f77241f) {
                x.a aVar = x.f77392a;
                this.f77236a.setTransitionVisibility(this.f77237b);
                ViewGroup viewGroup = this.f77238c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            h(false);
        }

        @Override // v5.p.d
        public final void c(p pVar) {
        }

        @Override // v5.p.d
        public final void f(p pVar) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends AnimatorListenerAdapter implements p.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ViewGroup f77242a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final View f77243b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final View f77244c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f77245d = true;

        public b(ViewGroup viewGroup, View view, View view2) {
            this.f77242a = viewGroup;
            this.f77243b = view;
            this.f77244c = view2;
        }

        @Override // v5.p.d
        public final void c(p pVar) {
            if (this.f77245d) {
                h();
            }
        }

        @Override // v5.p.d
        public final void e(p pVar) {
            pVar.y(this);
        }

        public final void h() {
            this.f77244c.setTag(R.id.save_overlay_view, null);
            this.f77242a.getOverlay().remove(this.f77243b);
            this.f77245d = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            h();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public final void onAnimationPause(Animator animator) {
            this.f77242a.getOverlay().remove(this.f77243b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public final void onAnimationResume(Animator animator) {
            View view = this.f77243b;
            if (view.getParent() == null) {
                E.a(this.f77242a, view);
            } else {
                B.this.cancel();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator, boolean z10) {
            if (z10) {
                View view = this.f77244c;
                View view2 = this.f77243b;
                view.setTag(R.id.save_overlay_view, view2);
                E.a(this.f77242a, view2);
                this.f77245d = true;
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator, boolean z10) {
            if (z10) {
                return;
            }
            h();
        }

        @Override // v5.p.d
        public final void a() {
        }

        @Override // v5.p.d
        public final void d() {
        }

        @Override // v5.p.d
        public final void f(p pVar) {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f77247a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f77248b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f77249c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f77250d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ViewGroup f77251e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public ViewGroup f77252f;
    }

    public static void K(v vVar) {
        int visibility = vVar.f77386b.getVisibility();
        HashMap map = vVar.f77385a;
        map.put("android:visibility:visibility", Integer.valueOf(visibility));
        View view = vVar.f77386b;
        map.put("android:visibility:parent", view.getParent());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        map.put("android:visibility:screenLocation", iArr);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0052  */
    /* JADX WARN: Code duplicated, block: B:7:0x002f  */
    public static c M(v vVar, v vVar2) {
        c cVar = new c();
        cVar.f77247a = false;
        cVar.f77248b = false;
        if (vVar != null) {
            HashMap map = vVar.f77385a;
            if (map.containsKey("android:visibility:visibility")) {
                cVar.f77249c = ((Integer) map.get("android:visibility:visibility")).intValue();
                cVar.f77251e = (ViewGroup) map.get("android:visibility:parent");
            } else {
                cVar.f77249c = -1;
                cVar.f77251e = null;
            }
        } else {
            cVar.f77249c = -1;
            cVar.f77251e = null;
        }
        if (vVar2 != null) {
            HashMap map2 = vVar2.f77385a;
            if (map2.containsKey("android:visibility:visibility")) {
                cVar.f77250d = ((Integer) map2.get("android:visibility:visibility")).intValue();
                cVar.f77252f = (ViewGroup) map2.get("android:visibility:parent");
            } else {
                cVar.f77250d = -1;
                cVar.f77252f = null;
            }
        } else {
            cVar.f77250d = -1;
            cVar.f77252f = null;
        }
        if (vVar != null && vVar2 != null) {
            int i10 = cVar.f77249c;
            int i11 = cVar.f77250d;
            if (i10 != i11 || cVar.f77251e != cVar.f77252f) {
                if (i10 != i11) {
                    if (i10 == 0) {
                        cVar.f77248b = false;
                        cVar.f77247a = true;
                        return cVar;
                    }
                    if (i11 == 0) {
                        cVar.f77248b = true;
                        cVar.f77247a = true;
                        return cVar;
                    }
                } else {
                    if (cVar.f77252f == null) {
                        cVar.f77248b = false;
                        cVar.f77247a = true;
                        return cVar;
                    }
                    if (cVar.f77251e == null) {
                        cVar.f77248b = true;
                        cVar.f77247a = true;
                        return cVar;
                    }
                }
            }
        } else {
            if (vVar == null && cVar.f77250d == 0) {
                cVar.f77248b = true;
                cVar.f77247a = true;
                return cVar;
            }
            if (vVar2 == null && cVar.f77249c == 0) {
                cVar.f77248b = false;
                cVar.f77247a = true;
            }
        }
        return cVar;
    }

    @Override // p433v5.p
    public final void e(v vVar) {
        K(vVar);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x009e  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:57:0x0132 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x0134  */
    /* JADX WARN: Code duplicated, block: B:59:0x013c  */
    /* JADX WARN: Code duplicated, block: B:60:0x0152  */
    /* JADX WARN: Code duplicated, block: B:63:0x016e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:65:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:67:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:69:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:74:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:77:0x01f0  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
    
        if (M(o(r3, false), s(r3, false)).f77247a != false) goto L9;
     */
    @Override // p433v5.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.animation.Animator l(android.view.ViewGroup r25, p433v5.v r26, p433v5.v r27) {
        /*
            Method dump skipped, instruction units count: 689
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p433v5.B.l(android.view.ViewGroup, v5.v, v5.v):android.animation.Animator");
    }

    @Override // p433v5.p
    public final String[] r() {
        return f77234f0;
    }

    @Override // p433v5.p
    public final boolean t(v vVar, v vVar2) {
        if (vVar == null && vVar2 == null) {
            return false;
        }
        if (vVar != null && vVar2 != null && vVar2.f77385a.containsKey("android:visibility:visibility") != vVar.f77385a.containsKey("android:visibility:visibility")) {
            return false;
        }
        c cVarM = M(vVar, vVar2);
        if (cVarM.f77247a) {
            return cVarM.f77249c == 0 || cVarM.f77250d == 0;
        }
        return false;
    }
}
