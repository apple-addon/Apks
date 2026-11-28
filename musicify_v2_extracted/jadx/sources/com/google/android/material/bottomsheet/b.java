package com.google.android.material.bottomsheet;

import Bf.g;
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
import com.google.android.exoplayer2.C;
import java.util.WeakHashMap;
import p083df.e;
import p083df.f;
import p212k.r;
import p404tf.d;
import p468x2.C6777v;
import p468x2.E;
import p468x2.Q;
import p468x2.T;
import p468x2.V;
import p468x2.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class b extends r {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final boolean f54437H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public d f54438L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final a f54439M;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public BottomSheetBehavior<FrameLayout> f54440f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public FrameLayout f54441g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CoordinatorLayout f54442h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public FrameLayout f54443j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f54444k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f54445x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public C0632b f54446y;

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0632b extends BottomSheetBehavior.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Boolean f54448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final V f54449b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Window f54450c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f54451d;

        public C0632b(View view, V v9) {
            ColorStateList colorStateListB;
            this.f54449b = v9;
            g gVar = BottomSheetBehavior.D(view).f54403j;
            if (gVar != null) {
                colorStateListB = gVar.f1316a.f1331c;
            } else {
                WeakHashMap<View, Q> weakHashMap = E.f82782a;
                colorStateListB = E.d.b(view);
            }
            if (colorStateListB != null) {
                this.f54448a = Boolean.valueOf(F2.a.i(colorStateListB.getDefaultColor()));
                return;
            }
            ColorStateList colorStateListA = p284nf.a.a(view.getBackground());
            Integer numValueOf = colorStateListA != null ? Integer.valueOf(colorStateListA.getDefaultColor()) : null;
            if (numValueOf != null) {
                this.f54448a = Boolean.valueOf(F2.a.i(numValueOf.intValue()));
            } else {
                this.f54448a = null;
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.c
        public final void a(View view) {
            d(view);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.c
        public final void b(View view, float f10) {
            d(view);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.c
        public final void c(View view, int i10) {
            d(view);
        }

        public final void d(View view) {
            int top = view.getTop();
            V v9 = this.f54449b;
            if (top < v9.d()) {
                Window window = this.f54450c;
                if (window != null) {
                    Boolean bool = this.f54448a;
                    boolean zBooleanValue = bool == null ? this.f54451d : bool.booleanValue();
                    C6777v c6777v = new C6777v(window.getDecorView());
                    W.a cVar = Build.VERSION.SDK_INT >= 35 ? new W.c(window, c6777v) : new W.a(window, c6777v);
                    Window window2 = cVar.f82837c;
                    WindowInsetsController windowInsetsController = cVar.f82835a;
                    if (zBooleanValue) {
                        if (window2 != null) {
                            cVar.d(C.ROLE_FLAG_EASY_TO_READ);
                        }
                        windowInsetsController.setSystemBarsAppearance(8, 8);
                    } else {
                        if (window2 != null) {
                            cVar.e(C.ROLE_FLAG_EASY_TO_READ);
                        }
                        windowInsetsController.setSystemBarsAppearance(0, 8);
                    }
                }
                view.setPadding(view.getPaddingLeft(), v9.d() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
                return;
            }
            if (view.getTop() != 0) {
                Window window3 = this.f54450c;
                if (window3 != null) {
                    boolean z10 = this.f54451d;
                    C6777v c6777v2 = new C6777v(window3.getDecorView());
                    W.a cVar2 = Build.VERSION.SDK_INT >= 35 ? new W.c(window3, c6777v2) : new W.a(window3, c6777v2);
                    Window window4 = cVar2.f82837c;
                    WindowInsetsController windowInsetsController2 = cVar2.f82835a;
                    if (z10) {
                        if (window4 != null) {
                            cVar2.d(C.ROLE_FLAG_EASY_TO_READ);
                        }
                        windowInsetsController2.setSystemBarsAppearance(8, 8);
                    } else {
                        if (window4 != null) {
                            cVar2.e(C.ROLE_FLAG_EASY_TO_READ);
                        }
                        windowInsetsController2.setSystemBarsAppearance(0, 8);
                    }
                }
                view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
            }
        }

        public final void e(Window window) {
            if (this.f54450c == window) {
                return;
            }
            this.f54450c = window;
            if (window != null) {
                C6777v c6777v = new C6777v(window.getDecorView());
                this.f54451d = (Build.VERSION.SDK_INT >= 35 ? new W.c(window, c6777v) : new W.a(window, c6777v)).b();
            }
        }
    }

    public b(Context context, int i10) {
        if (i10 == 0) {
            TypedValue typedValue = new TypedValue();
            i10 = context.getTheme().resolveAttribute(R.attr.bottomSheetDialogTheme, typedValue, true) ? typedValue.resourceId : R.style.Theme_Design_Light_BottomSheetDialog;
        }
        super(context, i10);
        this.f54444k = true;
        this.l = true;
        this.f54439M = new a();
        c().n(1);
        this.f54437H = getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.enableEdgeToEdge}).getBoolean(0, false);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
        if (this.f54440f == null) {
            e();
        }
        super.cancel();
    }

    public final void e() {
        if (this.f54441g == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), R.layout.design_bottom_sheet_dialog, null);
            this.f54441g = frameLayout;
            this.f54442h = (CoordinatorLayout) frameLayout.findViewById(R.id.coordinator);
            FrameLayout frameLayout2 = (FrameLayout) this.f54441g.findViewById(R.id.design_bottom_sheet);
            this.f54443j = frameLayout2;
            BottomSheetBehavior<FrameLayout> bottomSheetBehaviorD = BottomSheetBehavior.D(frameLayout2);
            this.f54440f = bottomSheetBehaviorD;
            bottomSheetBehaviorD.x(this.f54439M);
            this.f54440f.K(this.f54444k);
            this.f54438L = new d(this.f54440f, this.f54443j);
        }
    }

    public final FrameLayout f(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        e();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f54441g.findViewById(R.id.coordinator);
        if (i10 != 0 && view == null) {
            view = getLayoutInflater().inflate(i10, (ViewGroup) coordinatorLayout, false);
        }
        if (this.f54437H) {
            FrameLayout frameLayout = this.f54443j;
            com.google.android.material.bottomsheet.a aVar = new com.google.android.material.bottomsheet.a(this);
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            E.d.m(frameLayout, aVar);
        }
        this.f54443j.removeAllViews();
        if (layoutParams == null) {
            this.f54443j.addView(view);
        } else {
            this.f54443j.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(R.id.touch_outside).setOnClickListener(new e(this));
        E.k(this.f54443j, new f(this));
        this.f54443j.setOnTouchListener(new p083df.g());
        return this.f54441g;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            boolean z10 = this.f54437H && Color.alpha(window.getNavigationBarColor()) < 255;
            FrameLayout frameLayout = this.f54441g;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z10);
            }
            CoordinatorLayout coordinatorLayout = this.f54442h;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z10);
            }
            T.a(window, !z10);
            C0632b c0632b = this.f54446y;
            if (c0632b != null) {
                c0632b.e(window);
            }
        }
        d dVar = this.f54438L;
        if (dVar == null) {
            return;
        }
        if (this.f54444k) {
            dVar.a(false);
            return;
        }
        d.a aVar = dVar.f76257a;
        if (aVar != null) {
            aVar.c(dVar.f76259c);
        }
    }

    @Override // p212k.r, p089e.m, android.app.Dialog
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
        d.a aVar;
        C0632b c0632b = this.f54446y;
        if (c0632b != null) {
            c0632b.e(null);
        }
        d dVar = this.f54438L;
        if (dVar == null || (aVar = dVar.f76257a) == null) {
            return;
        }
        aVar.c(dVar.f76259c);
    }

    @Override // p089e.m, android.app.Dialog
    public final void onStart() {
        super.onStart();
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f54440f;
        if (bottomSheetBehavior == null || bottomSheetBehavior.f54409n0 != 5) {
            return;
        }
        bottomSheetBehavior.M(4);
    }

    @Override // android.app.Dialog
    public final void setCancelable(boolean z10) {
        d dVar;
        super.setCancelable(z10);
        if (this.f54444k != z10) {
            this.f54444k = z10;
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f54440f;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.K(z10);
            }
            if (getWindow() == null || (dVar = this.f54438L) == null) {
                return;
            }
            if (this.f54444k) {
                dVar.a(false);
                return;
            }
            d.a aVar = dVar.f76257a;
            if (aVar != null) {
                aVar.c(dVar.f76259c);
            }
        }
    }

    @Override // android.app.Dialog
    public final void setCanceledOnTouchOutside(boolean z10) {
        super.setCanceledOnTouchOutside(z10);
        if (z10 && !this.f54444k) {
            this.f54444k = true;
        }
        this.l = z10;
        this.f54445x = true;
    }

    @Override // p212k.r, p089e.m, android.app.Dialog
    public void setContentView(int i10) {
        super.setContentView(f(null, i10, null));
    }

    @Override // p212k.r, p089e.m, android.app.Dialog
    public void setContentView(View view) {
        super.setContentView(f(view, 0, null));
    }

    @Override // p212k.r, p089e.m, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(f(view, 0, layoutParams));
    }

    /* JADX INFO: compiled from: MusicApp */
    public class a extends BottomSheetBehavior.c {
        public a() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.c
        public final void c(View view, int i10) {
            if (i10 == 5) {
                b.this.cancel();
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.c
        public final void b(View view, float f10) {
        }
    }
}
