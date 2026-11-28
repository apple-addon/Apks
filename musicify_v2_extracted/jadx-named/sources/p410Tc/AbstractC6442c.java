package p410Tc;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import p225Kc.InterfaceC3277r;
import p225Kc.InterfaceC3281v;
import p315P0.C4569o;
import p450Vc.C7175c;

/* JADX INFO: renamed from: Tc.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6442c<T extends Drawable> implements InterfaceC3281v<T>, InterfaceC3277r {

    /* JADX INFO: renamed from: a */
    public final T f21717a;

    public AbstractC6442c(T t9) {
        C4569o.m6867h(t9, "Argument must not be null");
        this.f21717a = t9;
    }

    @Override // p225Kc.InterfaceC3277r
    /* JADX INFO: renamed from: a */
    public void mo5169a() {
        T t9 = this.f21717a;
        if (t9 instanceof BitmapDrawable) {
            ((BitmapDrawable) t9).getBitmap().prepareToDraw();
        } else if (t9 instanceof C7175c) {
            ((C7175c) t9).f24437a.f24447a.f24460l.prepareToDraw();
        }
    }

    @Override // p225Kc.InterfaceC3281v
    public final Object get() {
        T t9 = this.f21717a;
        Drawable.ConstantState constantState = t9.getConstantState();
        return constantState == null ? t9 : constantState.newDrawable();
    }
}
