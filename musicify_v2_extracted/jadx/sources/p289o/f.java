package p289o;

import F.b0;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import java.util.ArrayList;
import p310p.c;
import p310p.e;
import p313p2.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends ActionMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f66257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f66258b;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ActionMode.Callback f66259a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Context f66260b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList<f> f66261c = new ArrayList<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final b0<Menu, Menu> f66262d = new b0<>();

        public a(Context context, ActionMode.Callback callback) {
            this.f66260b = context;
            this.f66259a = callback;
        }

        @Override // o.b.a
        public final boolean G(b bVar, androidx.appcompat.view.menu.f fVar) {
            f fVarA = a(bVar);
            b0<Menu, Menu> b0Var = this.f66262d;
            Menu eVar = b0Var.get(fVar);
            if (eVar == null) {
                eVar = new e(this.f66260b, fVar);
                b0Var.put(fVar, eVar);
            }
            return this.f66259a.onCreateActionMode(fVarA, eVar);
        }

        @Override // o.b.a
        public final void M(b bVar) {
            this.f66259a.onDestroyActionMode(a(bVar));
        }

        public final f a(b bVar) {
            ArrayList<f> arrayList = this.f66261c;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                f fVar = arrayList.get(i10);
                if (fVar != null && fVar.f66258b == bVar) {
                    return fVar;
                }
            }
            f fVar2 = new f(this.f66260b, bVar);
            arrayList.add(fVar2);
            return fVar2;
        }

        @Override // o.b.a
        public final boolean x(b bVar, androidx.appcompat.view.menu.f fVar) {
            f fVarA = a(bVar);
            b0<Menu, Menu> b0Var = this.f66262d;
            Menu eVar = b0Var.get(fVar);
            if (eVar == null) {
                eVar = new e(this.f66260b, fVar);
                b0Var.put(fVar, eVar);
            }
            return this.f66259a.onPrepareActionMode(fVarA, eVar);
        }

        @Override // o.b.a
        public final boolean z0(b bVar, MenuItem menuItem) {
            return this.f66259a.onActionItemClicked(a(bVar), new c(this.f66260b, (b) menuItem));
        }
    }

    public f(Context context, b bVar) {
        this.f66257a = context;
        this.f66258b = bVar;
    }

    @Override // android.view.ActionMode
    public final void finish() {
        this.f66258b.c();
    }

    @Override // android.view.ActionMode
    public final View getCustomView() {
        return this.f66258b.d();
    }

    @Override // android.view.ActionMode
    public final Menu getMenu() {
        return new e(this.f66257a, this.f66258b.e());
    }

    @Override // android.view.ActionMode
    public final MenuInflater getMenuInflater() {
        return this.f66258b.f();
    }

    @Override // android.view.ActionMode
    public final CharSequence getSubtitle() {
        return this.f66258b.g();
    }

    @Override // android.view.ActionMode
    public final Object getTag() {
        return this.f66258b.f66243a;
    }

    @Override // android.view.ActionMode
    public final CharSequence getTitle() {
        return this.f66258b.h();
    }

    @Override // android.view.ActionMode
    public final boolean getTitleOptionalHint() {
        return this.f66258b.f66244b;
    }

    @Override // android.view.ActionMode
    public final void invalidate() {
        this.f66258b.i();
    }

    @Override // android.view.ActionMode
    public final boolean isTitleOptional() {
        return this.f66258b.j();
    }

    @Override // android.view.ActionMode
    public final void setCustomView(View view) {
        this.f66258b.k(view);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(CharSequence charSequence) {
        this.f66258b.m(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTag(Object obj) {
        this.f66258b.f66243a = obj;
    }

    @Override // android.view.ActionMode
    public final void setTitle(CharSequence charSequence) {
        this.f66258b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTitleOptionalHint(boolean z10) {
        this.f66258b.p(z10);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(int i10) {
        this.f66258b.l(i10);
    }

    @Override // android.view.ActionMode
    public final void setTitle(int i10) {
        this.f66258b.n(i10);
    }
}
