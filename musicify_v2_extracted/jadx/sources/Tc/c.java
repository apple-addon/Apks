package Tc;

import Kc.r;
import Kc.v;
import P0.o;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class c<T extends Drawable> implements v<T>, r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f21451a;

    public c(T t9) {
        o.h(t9, "Argument must not be null");
        this.f21451a = t9;
    }

    @Override // Kc.r
    public void a() {
        T t9 = this.f21451a;
        if (t9 instanceof BitmapDrawable) {
            ((BitmapDrawable) t9).getBitmap().prepareToDraw();
        } else if (t9 instanceof Vc.c) {
            ((Vc.c) t9).f24119a.f24129a.l.prepareToDraw();
        }
    }

    @Override // Kc.v
    public final Object get() {
        T t9 = this.f21451a;
        Drawable.ConstantState constantState = t9.getConstantState();
        return constantState == null ? t9 : constantState.newDrawable();
    }
}
