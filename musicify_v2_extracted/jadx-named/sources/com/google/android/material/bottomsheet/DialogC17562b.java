package com.google.android.material.bottomsheet;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsetsController;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.apple.android.music.R;
import com.google.android.exoplayer2.C16311C;
import java.util.WeakHashMap;
import nf.C20870a;
import p037Bf.C0385g;
import p111F2.C1236a;
import p605df.C18151f;
import p605df.ViewOnClickListenerC18150e;
import p605df.ViewOnTouchListenerC18152g;
import p722k.DialogC19623r;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24875T;
import p943x2.C24877V;
import p943x2.C24878W;
import p943x2.C24900v;
import tf.C23331d;

/* JADX INFO: renamed from: com.google.android.material.bottomsheet.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class DialogC17562b extends DialogC19623r {

    /* JADX INFO: renamed from: H */
    public final boolean f55887H;

    /* JADX INFO: renamed from: L */
    public C23331d f55888L;

    /* JADX INFO: renamed from: M */
    public final a f55889M;

    /* JADX INFO: renamed from: f */
    public BottomSheetBehavior<FrameLayout> f55890f;

    /* JADX INFO: renamed from: g */
    public FrameLayout f55891g;

    /* JADX INFO: renamed from: h */
    public CoordinatorLayout f55892h;

    /* JADX INFO: renamed from: j */
    public FrameLayout f55893j;

    /* JADX INFO: renamed from: k */
    public boolean f55894k;

    /* JADX INFO: renamed from: l */
    public boolean f55895l;

    /* JADX INFO: renamed from: x */
    public boolean f55896x;

    /* JADX INFO: renamed from: y */
    public b f55897y;

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends BottomSheetBehavior.AbstractC17558c {

        /* JADX INFO: renamed from: a */
        public final Boolean f55899a;

        /* JADX INFO: renamed from: b */
        public final C24877V f55900b;

        /* JADX INFO: renamed from: c */
        public Window f55901c;

        /* JADX INFO: renamed from: d */
        public boolean f55902d;

        public b(View view, C24877V c24877v) {
            ColorStateList colorStateListM30933b;
            this.f55900b = c24877v;
            C0385g c0385g = BottomSheetBehavior.m22228D(view).f55852j;
            if (c0385g != null) {
                colorStateListM30933b = c0385g.f1299a.f1315c;
            } else {
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                colorStateListM30933b = C24861E.d.m30933b(view);
            }
            if (colorStateListM30933b != null) {
                this.f55899a = Boolean.valueOf(C1236a.m2157i(colorStateListM30933b.getDefaultColor()));
                return;
            }
            ColorStateList colorStateListM27437a = C20870a.m27437a(view.getBackground());
            Integer numValueOf = colorStateListM27437a != null ? Integer.valueOf(colorStateListM27437a.getDefaultColor()) : null;
            if (numValueOf != null) {
                this.f55899a = Boolean.valueOf(C1236a.m2157i(numValueOf.intValue()));
            } else {
                this.f55899a = null;
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC17558c
        /* JADX INFO: renamed from: a */
        public final void mo22254a(View view) {
            m22258d(view);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC17558c
        /* JADX INFO: renamed from: b */
        public final void mo15934b(View view, float f10) {
            m22258d(view);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC17558c
        /* JADX INFO: renamed from: c */
        public final void mo15935c(View view, int i10) {
            m22258d(view);
        }

        /* JADX INFO: renamed from: d */
        public final void m22258d(View view) {
            int top = view.getTop();
            C24877V c24877v = this.f55900b;
            if (top < c24877v.m30982d()) {
                Window window = this.f55901c;
                if (window != null) {
                    Boolean bool = this.f55899a;
                    boolean zBooleanValue = bool == null ? this.f55902d : bool.booleanValue();
                    C24900v c24900v = new C24900v(window.getDecorView());
                    C24878W.a cVar = Build.VERSION.SDK_INT >= 35 ? new C24878W.c(window, c24900v) : new C24878W.a(window, c24900v);
                    Window window2 = cVar.f84686c;
                    WindowInsetsController windowInsetsController = cVar.f84684a;
                    if (zBooleanValue) {
                        if (window2 != null) {
                            cVar.m31027d(C16311C.ROLE_FLAG_EASY_TO_READ);
                        }
                        windowInsetsController.setSystemBarsAppearance(8, 8);
                    } else {
                        if (window2 != null) {
                            cVar.m31028e(C16311C.ROLE_FLAG_EASY_TO_READ);
                        }
                        windowInsetsController.setSystemBarsAppearance(0, 8);
                    }
                }
                view.setPadding(view.getPaddingLeft(), c24877v.m30982d() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
                return;
            }
            if (view.getTop() != 0) {
                Window window3 = this.f55901c;
                if (window3 != null) {
                    boolean z10 = this.f55902d;
                    C24900v c24900v2 = new C24900v(window3.getDecorView());
                    C24878W.a cVar2 = Build.VERSION.SDK_INT >= 35 ? new C24878W.c(window3, c24900v2) : new C24878W.a(window3, c24900v2);
                    Window window4 = cVar2.f84686c;
                    WindowInsetsController windowInsetsController2 = cVar2.f84684a;
                    if (z10) {
                        if (window4 != null) {
                            cVar2.m31027d(C16311C.ROLE_FLAG_EASY_TO_READ);
                        }
                        windowInsetsController2.setSystemBarsAppearance(8, 8);
                    } else {
                        if (window4 != null) {
                            cVar2.m31028e(C16311C.ROLE_FLAG_EASY_TO_READ);
                        }
                        windowInsetsController2.setSystemBarsAppearance(0, 8);
                    }
                }
                view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m22259e(Window window) {
            if (this.f55901c == window) {
                return;
            }
            this.f55901c = window;
            if (window != null) {
                C24900v c24900v = new C24900v(window.getDecorView());
                this.f55902d = (Build.VERSION.SDK_INT >= 35 ? new C24878W.c(window, c24900v) : new C24878W.a(window, c24900v)).mo31025b();
            }
        }
    }

    public DialogC17562b(Context context, int i10) {
        if (i10 == 0) {
            TypedValue typedValue = new TypedValue();
            i10 = context.getTheme().resolveAttribute(R.attr.bottomSheetDialogTheme, typedValue, true) ? typedValue.resourceId : R.style.Theme_Design_Light_BottomSheetDialog;
        }
        super(context, i10);
        this.f55894k = true;
        this.f55895l = true;
        this.f55889M = new a();
        m26168c().mo26115n(1);
        this.f55887H = getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.enableEdgeToEdge}).getBoolean(0, false);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
        if (this.f55890f == null) {
            m22256e();
        }
        super.cancel();
    }

    /* JADX INFO: renamed from: e */
    public final void m22256e() {
        if (this.f55891g == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), R.layout.design_bottom_sheet_dialog, null);
            this.f55891g = frameLayout;
            this.f55892h = (CoordinatorLayout) frameLayout.findViewById(R.id.coordinator);
            FrameLayout frameLayout2 = (FrameLayout) this.f55891g.findViewById(R.id.design_bottom_sheet);
            this.f55893j = frameLayout2;
            BottomSheetBehavior<FrameLayout> bottomSheetBehaviorM22228D = BottomSheetBehavior.m22228D(frameLayout2);
            this.f55890f = bottomSheetBehaviorM22228D;
            bottomSheetBehaviorM22228D.m22251x(this.f55889M);
            this.f55890f.m22237K(this.f55894k);
            this.f55888L = new C23331d(this.f55890f, this.f55893j);
        }
    }

    /* JADX INFO: renamed from: f */
    public final FrameLayout m22257f(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        m22256e();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f55891g.findViewById(R.id.coordinator);
        if (i10 != 0 && view == null) {
            view = getLayoutInflater().inflate(i10, (ViewGroup) coordinatorLayout, false);
        }
        if (this.f55887H) {
            FrameLayout frameLayout = this.f55893j;
            C17561a c17561a = new C17561a(this);
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            C24861E.d.m30944m(frameLayout, c17561a);
        }
        this.f55893j.removeAllViews();
        if (layoutParams == null) {
            this.f55893j.addView(view);
        } else {
            this.f55893j.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(R.id.touch_outside).setOnClickListener(new ViewOnClickListenerC18150e(this));
        C24861E.m30926k(this.f55893j, new C18151f(this));
        this.f55893j.setOnTouchListener(new ViewOnTouchListenerC18152g());
        return this.f55891g;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            boolean z10 = this.f55887H && Color.alpha(window.getNavigationBarColor()) < 255;
            FrameLayout frameLayout = this.f55891g;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z10);
            }
            CoordinatorLayout coordinatorLayout = this.f55892h;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z10);
            }
            C24875T.m30975a(window, !z10);
            b bVar = this.f55897y;
            if (bVar != null) {
                bVar.m22259e(window);
            }
        }
        C23331d c23331d = this.f55888L;
        if (c23331d == null) {
            return;
        }
        if (this.f55894k) {
            c23331d.m29633a(false);
            return;
        }
        C23331d.a aVar = c23331d.f78002a;
        if (aVar != null) {
            aVar.m29636c(c23331d.f78004c);
        }
    }

    @Override // p722k.DialogC19623r, p609e.DialogC18202m, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            window.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        C23331d.a aVar;
        b bVar = this.f55897y;
        if (bVar != null) {
            bVar.m22259e(null);
        }
        C23331d c23331d = this.f55888L;
        if (c23331d == null || (aVar = c23331d.f78002a) == null) {
            return;
        }
        aVar.m29636c(c23331d.f78004c);
    }

    @Override // p609e.DialogC18202m, android.app.Dialog
    public final void onStart() {
        super.onStart();
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f55890f;
        if (bottomSheetBehavior == null || bottomSheetBehavior.f55859n0 != 5) {
            return;
        }
        bottomSheetBehavior.m22239M(4);
    }

    @Override // android.app.Dialog
    public final void setCancelable(boolean z10) {
        C23331d c23331d;
        super.setCancelable(z10);
        if (this.f55894k != z10) {
            this.f55894k = z10;
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f55890f;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.m22237K(z10);
            }
            if (getWindow() == null || (c23331d = this.f55888L) == null) {
                return;
            }
            if (this.f55894k) {
                c23331d.m29633a(false);
                return;
            }
            C23331d.a aVar = c23331d.f78002a;
            if (aVar != null) {
                aVar.m29636c(c23331d.f78004c);
            }
        }
    }

    @Override // android.app.Dialog
    public final void setCanceledOnTouchOutside(boolean z10) {
        super.setCanceledOnTouchOutside(z10);
        if (z10 && !this.f55894k) {
            this.f55894k = true;
        }
        this.f55895l = z10;
        this.f55896x = true;
    }

    @Override // p722k.DialogC19623r, p609e.DialogC18202m, android.app.Dialog
    public void setContentView(int i10) {
        super.setContentView(m22257f(null, i10, null));
    }

    @Override // p722k.DialogC19623r, p609e.DialogC18202m, android.app.Dialog
    public void setContentView(View view) {
        super.setContentView(m22257f(view, 0, null));
    }

    @Override // p722k.DialogC19623r, p609e.DialogC18202m, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(m22257f(view, 0, layoutParams));
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends BottomSheetBehavior.AbstractC17558c {
        public a() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC17558c
        /* JADX INFO: renamed from: c */
        public final void mo15935c(View view, int i10) {
            if (i10 == 5) {
                DialogC17562b.this.cancel();
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC17558c
        /* JADX INFO: renamed from: b */
        public final void mo15934b(View view, float f10) {
        }
    }
}
