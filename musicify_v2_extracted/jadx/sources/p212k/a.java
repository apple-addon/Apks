package p212k;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void a();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Deprecated
    public static abstract class c {
        public abstract CharSequence a();

        public abstract View b();

        public abstract Drawable c();

        public abstract CharSequence d();

        public abstract void e();
    }

    public boolean a() {
        return false;
    }

    public abstract boolean b();

    public abstract void c(boolean z10);

    public abstract int d();

    public abstract Context e();

    public boolean f() {
        return false;
    }

    public abstract void g();

    public abstract boolean i(int i10, KeyEvent keyEvent);

    public boolean j(KeyEvent keyEvent) {
        return false;
    }

    public boolean k() {
        return false;
    }

    public abstract void l(boolean z10);

    public abstract void m(boolean z10);

    public abstract void n(boolean z10);

    public abstract void o(boolean z10);

    public abstract void p();

    public abstract void q(int i10);

    public abstract void r(String str);

    public abstract void s(p250m.b bVar);

    public abstract void t(boolean z10);

    public abstract void u(boolean z10);

    public abstract void v();

    public abstract void w(CharSequence charSequence);

    public p289o.b x(h.d dVar) {
        return null;
    }

    /* JADX INFO: renamed from: k.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0734a extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f61547a;

        public C0734a(C0734a c0734a) {
            super((ViewGroup.MarginLayoutParams) c0734a);
            this.f61547a = 0;
            this.f61547a = c0734a.f61547a;
        }

        public C0734a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f61547a = 0;
        }
    }

    public void h() {
    }
}
