package p057Cd;

import ai.C8535l;
import ai.C8537n;
import ai.C8543t;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p194J2.C2443a;
import p295O1.EnumC4300n;
import p419U0.C6546f;
import p438V0.C6984c;
import p438V0.C7018z;
import p438V0.InterfaceC7016x;
import p478X0.InterfaceC7568e;
import p518Z0.AbstractC8041c;
import p803oi.InterfaceC21222a;
import p837qi.C22829a;
import p902ui.C23539j;
import p984z0.C25512C0;
import p984z0.InterfaceC25573c1;

/* JADX INFO: renamed from: Cd.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0621a extends AbstractC8041c implements InterfaceC25573c1 {

    /* JADX INFO: renamed from: f */
    public final Drawable f2119f;

    /* JADX INFO: renamed from: g */
    public final C25512C0 f2120g;

    /* JADX INFO: renamed from: h */
    public final C25512C0 f2121h;

    /* JADX INFO: renamed from: j */
    public final C8543t f2122j;

    /* JADX INFO: renamed from: Cd.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f2123a;

        static {
            int[] iArr = new int[EnumC4300n.values().length];
            try {
                iArr[EnumC4300n.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC4300n.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f2123a = iArr;
        }
    }

    /* JADX INFO: renamed from: Cd.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21222a<C0622b> {
        public b() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C0622b invoke() {
            return new C0622b(C0621a.this);
        }
    }

    public C0621a(Drawable drawable) {
        C19981l.m26525g(drawable, "drawable");
        this.f2119f = drawable;
        this.f2120g = C0558f.m1093h(0);
        Object obj = C0623c.f2126a;
        this.f2121h = C0558f.m1093h(new C6546f((drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) ? 9205357640488583168L : C2443a.m3839b(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight())));
        this.f2122j = C8535l.m11031b(new b());
        if (drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) {
            return;
        }
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    @Override // p518Z0.AbstractC8041c
    /* JADX INFO: renamed from: a */
    public final boolean mo1179a(float f10) {
        this.f2119f.setAlpha(C23539j.m29860h(C22829a.m29134b(f10 * 255), 0, 255));
        return true;
    }

    @Override // p518Z0.AbstractC8041c
    /* JADX INFO: renamed from: b */
    public final boolean mo1180b(C7018z c7018z) {
        this.f2119f.setColorFilter(c7018z != null ? c7018z.f23615a : null);
        return true;
    }

    @Override // p518Z0.AbstractC8041c
    /* JADX INFO: renamed from: c */
    public final void mo1181c(EnumC4300n layoutDirection) {
        C19981l.m26525g(layoutDirection, "layoutDirection");
        int i10 = a.f2123a[layoutDirection.ordinal()];
        int i11 = 1;
        if (i10 == 1) {
            i11 = 0;
        } else if (i10 != 2) {
            throw new C8537n();
        }
        this.f2119f.setLayoutDirection(i11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p984z0.InterfaceC25573c1
    /* JADX INFO: renamed from: d */
    public final void mo1182d() {
        Drawable.Callback callback = (Drawable.Callback) this.f2122j.getValue();
        Drawable drawable = this.f2119f;
        drawable.setCallback(callback);
        drawable.setVisible(true, true);
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).start();
        }
    }

    @Override // p984z0.InterfaceC25573c1
    /* JADX INFO: renamed from: e */
    public final void mo1183e() {
        mo1184f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p984z0.InterfaceC25573c1
    /* JADX INFO: renamed from: f */
    public final void mo1184f() {
        Drawable drawable = this.f2119f;
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).stop();
        }
        drawable.setVisible(false, false);
        drawable.setCallback(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p518Z0.AbstractC8041c
    /* JADX INFO: renamed from: h */
    public final long mo1185h() {
        return ((C6546f) this.f2121h.getValue()).f22033a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p518Z0.AbstractC8041c
    /* JADX INFO: renamed from: i */
    public final void mo1186i(InterfaceC7568e interfaceC7568e) {
        C19981l.m26525g(interfaceC7568e, "<this>");
        InterfaceC7016x interfaceC7016xM10019a = interfaceC7568e.mo10004E1().m10019a();
        ((Number) this.f2120g.getValue()).intValue();
        int iM29134b = C22829a.m29134b(C6546f.m8835d(interfaceC7568e.mo10050c()));
        int iM29134b2 = C22829a.m29134b(C6546f.m8833b(interfaceC7568e.mo10050c()));
        Drawable drawable = this.f2119f;
        drawable.setBounds(0, 0, iM29134b, iM29134b2);
        try {
            interfaceC7016xM10019a.save();
            drawable.draw(C6984c.m9427b(interfaceC7016xM10019a));
        } finally {
            interfaceC7016xM10019a.mo9412g();
        }
    }
}
