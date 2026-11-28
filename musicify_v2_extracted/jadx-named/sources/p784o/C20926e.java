package p784o;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.C8606f;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.C8657a;
import java.lang.ref.WeakReference;
import p722k.LayoutInflaterFactory2C19613h;

/* JADX INFO: renamed from: o.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20926e extends AbstractC20923b implements C8606f.a {

    /* JADX INFO: renamed from: c */
    public Context f67914c;

    /* JADX INFO: renamed from: d */
    public ActionBarContextView f67915d;

    /* JADX INFO: renamed from: e */
    public LayoutInflaterFactory2C19613h.d f67916e;

    /* JADX INFO: renamed from: f */
    public WeakReference<View> f67917f;

    /* JADX INFO: renamed from: g */
    public boolean f67918g;

    /* JADX INFO: renamed from: h */
    public C8606f f67919h;

    @Override // androidx.appcompat.view.menu.C8606f.a
    /* JADX INFO: renamed from: a */
    public final boolean mo11258a(C8606f c8606f, MenuItem menuItem) {
        return this.f67916e.f63221a.mo18977z0(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.C8606f.a
    /* JADX INFO: renamed from: b */
    public final void mo11259b(C8606f c8606f) {
        mo26186i();
        C8657a c8657a = this.f67915d.f70488d;
        if (c8657a != null) {
            c8657a.m11354n();
        }
    }

    @Override // p784o.AbstractC20923b
    /* JADX INFO: renamed from: c */
    public final void mo26180c() {
        if (this.f67918g) {
            return;
        }
        this.f67918g = true;
        this.f67916e.mo18969M(this);
    }

    @Override // p784o.AbstractC20923b
    /* JADX INFO: renamed from: d */
    public final View mo26181d() {
        WeakReference<View> weakReference = this.f67917f;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // p784o.AbstractC20923b
    /* JADX INFO: renamed from: e */
    public final C8606f mo26182e() {
        return this.f67919h;
    }

    @Override // p784o.AbstractC20923b
    /* JADX INFO: renamed from: f */
    public final MenuInflater mo26183f() {
        return new C20928g(this.f67915d.getContext());
    }

    @Override // p784o.AbstractC20923b
    /* JADX INFO: renamed from: g */
    public final CharSequence mo26184g() {
        return this.f67915d.getSubtitle();
    }

    @Override // p784o.AbstractC20923b
    /* JADX INFO: renamed from: h */
    public final CharSequence mo26185h() {
        return this.f67915d.getTitle();
    }

    @Override // p784o.AbstractC20923b
    /* JADX INFO: renamed from: i */
    public final void mo26186i() {
        this.f67916e.mo18976x(this, this.f67919h);
    }

    @Override // p784o.AbstractC20923b
    /* JADX INFO: renamed from: j */
    public final boolean mo26187j() {
        return this.f67915d.f29959U;
    }

    @Override // p784o.AbstractC20923b
    /* JADX INFO: renamed from: k */
    public final void mo26188k(View view) {
        this.f67915d.setCustomView(view);
        this.f67917f = view != null ? new WeakReference<>(view) : null;
    }

    @Override // p784o.AbstractC20923b
    /* JADX INFO: renamed from: l */
    public final void mo26189l(int i10) {
        mo26190m(this.f67914c.getString(i10));
    }

    @Override // p784o.AbstractC20923b
    /* JADX INFO: renamed from: m */
    public final void mo26190m(CharSequence charSequence) {
        this.f67915d.setSubtitle(charSequence);
    }

    @Override // p784o.AbstractC20923b
    /* JADX INFO: renamed from: n */
    public final void mo26191n(int i10) {
        mo26192o(this.f67914c.getString(i10));
    }

    @Override // p784o.AbstractC20923b
    /* JADX INFO: renamed from: o */
    public final void mo26192o(CharSequence charSequence) {
        this.f67915d.setTitle(charSequence);
    }

    @Override // p784o.AbstractC20923b
    /* JADX INFO: renamed from: p */
    public final void mo26193p(boolean z10) {
        this.f67907b = z10;
        this.f67915d.setTitleOptional(z10);
    }
}
