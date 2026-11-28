package Cd;

import C4.f;
import O1.n;
import V0.C2537c;
import V0.C2559z;
import V0.InterfaceC2557x;
import X0.e;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.l;
import p020ai.t;
import p425ui.j;
import p506z0.C0;
import p506z0.InterfaceC6961c1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends Z0.c implements InterfaceC6961c1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Drawable f2122f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0 f2123g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0 f2124h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final t f2125j;

    /* JADX INFO: renamed from: Cd.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C0021a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2126a;

        static {
            int[] iArr = new int[n.values().length];
            try {
                iArr[n.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[n.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f2126a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<Cd.b> {
        public b() {
            super(0);
        }

        @Override // p308oi.a
        public final Cd.b invoke() {
            return new Cd.b(a.this);
        }
    }

    public a(Drawable drawable) {
        l.g(drawable, "drawable");
        this.f2122f = drawable;
        this.f2123g = f.h(0);
        Object obj = c.f2129a;
        this.f2124h = f.h(new U0.f((drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) ? 9205357640488583168L : J2.a.b(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight())));
        this.f2125j = p020ai.l.b(new b());
        if (drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) {
            return;
        }
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    @Override // Z0.c
    public final boolean a(float f10) {
        this.f2122f.setAlpha(j.h(p347qi.a.b(f10 * 255), 0, 255));
        return true;
    }

    @Override // Z0.c
    public final boolean b(C2559z c2559z) {
        this.f2122f.setColorFilter(c2559z != null ? c2559z.f23314a : null);
        return true;
    }

    @Override // Z0.c
    public final void c(n layoutDirection) {
        l.g(layoutDirection, "layoutDirection");
        int i10 = C0021a.f2126a[layoutDirection.ordinal()];
        int i11 = 1;
        if (i10 == 1) {
            i11 = 0;
        } else if (i10 != 2) {
            throw new p020ai.n();
        }
        this.f2122f.setLayoutDirection(i11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p506z0.InterfaceC6961c1
    public final void d() {
        Drawable.Callback callback = (Drawable.Callback) this.f2125j.getValue();
        Drawable drawable = this.f2122f;
        drawable.setCallback(callback);
        drawable.setVisible(true, true);
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).start();
        }
    }

    @Override // p506z0.InterfaceC6961c1
    public final void e() {
        f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p506z0.InterfaceC6961c1
    public final void f() {
        Drawable drawable = this.f2122f;
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).stop();
        }
        drawable.setVisible(false, false);
        drawable.setCallback(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Z0.c
    public final long h() {
        return ((U0.f) this.f2124h.getValue()).f21757a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Z0.c
    public final void i(e eVar) {
        l.g(eVar, "<this>");
        InterfaceC2557x interfaceC2557xA = eVar.E1().a();
        ((Number) this.f2123g.getValue()).intValue();
        int iB = p347qi.a.b(U0.f.d(eVar.c()));
        int iB2 = p347qi.a.b(U0.f.b(eVar.c()));
        Drawable drawable = this.f2122f;
        drawable.setBounds(0, 0, iB, iB2);
        try {
            interfaceC2557xA.save();
            drawable.draw(C2537c.b(interfaceC2557xA));
        } finally {
            interfaceC2557xA.g();
        }
    }
}
