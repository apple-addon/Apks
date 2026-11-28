package p289o;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.a;
import java.lang.ref.WeakReference;
import p212k.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends b implements f.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f66251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ActionBarContextView f66252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h.d f66253e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WeakReference<View> f66254f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f66255g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f f66256h;

    @Override // androidx.appcompat.view.menu.f.a
    public final boolean a(f fVar, MenuItem menuItem) {
        return this.f66253e.f61622a.z0(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.f.a
    public final void b(f fVar) {
        i();
        a aVar = this.f66252d.f68793d;
        if (aVar != null) {
            aVar.n();
        }
    }

    @Override // p289o.b
    public final void c() {
        if (this.f66255g) {
            return;
        }
        this.f66255g = true;
        this.f66253e.M(this);
    }

    @Override // p289o.b
    public final View d() {
        WeakReference<View> weakReference = this.f66254f;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // p289o.b
    public final f e() {
        return this.f66256h;
    }

    @Override // p289o.b
    public final MenuInflater f() {
        return new g(this.f66252d.getContext());
    }

    @Override // p289o.b
    public final CharSequence g() {
        return this.f66252d.getSubtitle();
    }

    @Override // p289o.b
    public final CharSequence h() {
        return this.f66252d.getTitle();
    }

    @Override // p289o.b
    public final void i() {
        this.f66253e.x(this, this.f66256h);
    }

    @Override // p289o.b
    public final boolean j() {
        return this.f66252d.f29531U;
    }

    @Override // p289o.b
    public final void k(View view) {
        this.f66252d.setCustomView(view);
        this.f66254f = view != null ? new WeakReference<>(view) : null;
    }

    @Override // p289o.b
    public final void l(int i10) {
        m(this.f66251c.getString(i10));
    }

    @Override // p289o.b
    public final void m(CharSequence charSequence) {
        this.f66252d.setSubtitle(charSequence);
    }

    @Override // p289o.b
    public final void n(int i10) {
        o(this.f66251c.getString(i10));
    }

    @Override // p289o.b
    public final void o(CharSequence charSequence) {
        this.f66252d.setTitle(charSequence);
    }

    @Override // p289o.b
    public final void p(boolean z10) {
        this.f66244b = z10;
        this.f66252d.setTitleOptional(z10);
    }
}
