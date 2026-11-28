package p722k;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import p755m.C20419b;
import p784o.AbstractC20923b;

/* JADX INFO: renamed from: k.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC19606a {

    /* JADX INFO: renamed from: k.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: a */
        void m26095a();
    }

    /* JADX INFO: renamed from: k.a$c */
    /* JADX INFO: compiled from: MusicApp */
    @Deprecated
    public static abstract class c {
        /* JADX INFO: renamed from: a */
        public abstract CharSequence m26096a();

        /* JADX INFO: renamed from: b */
        public abstract View m26097b();

        /* JADX INFO: renamed from: c */
        public abstract Drawable m26098c();

        /* JADX INFO: renamed from: d */
        public abstract CharSequence m26099d();

        /* JADX INFO: renamed from: e */
        public abstract void m26100e();
    }

    /* JADX INFO: renamed from: a */
    public boolean mo26071a() {
        return false;
    }

    /* JADX INFO: renamed from: b */
    public abstract boolean mo26072b();

    /* JADX INFO: renamed from: c */
    public abstract void mo26073c(boolean z10);

    /* JADX INFO: renamed from: d */
    public abstract int mo26074d();

    /* JADX INFO: renamed from: e */
    public abstract Context mo26075e();

    /* JADX INFO: renamed from: f */
    public boolean mo26076f() {
        return false;
    }

    /* JADX INFO: renamed from: g */
    public abstract void mo26077g();

    /* JADX INFO: renamed from: i */
    public abstract boolean mo26079i(int i10, KeyEvent keyEvent);

    /* JADX INFO: renamed from: j */
    public boolean mo26080j(KeyEvent keyEvent) {
        return false;
    }

    /* JADX INFO: renamed from: k */
    public boolean mo26081k() {
        return false;
    }

    /* JADX INFO: renamed from: l */
    public abstract void mo26082l(boolean z10);

    /* JADX INFO: renamed from: m */
    public abstract void mo26083m(boolean z10);

    /* JADX INFO: renamed from: n */
    public abstract void mo26084n(boolean z10);

    /* JADX INFO: renamed from: o */
    public abstract void mo26085o(boolean z10);

    /* JADX INFO: renamed from: p */
    public abstract void mo26086p();

    /* JADX INFO: renamed from: q */
    public abstract void mo26087q(int i10);

    /* JADX INFO: renamed from: r */
    public abstract void mo26088r(String str);

    /* JADX INFO: renamed from: s */
    public abstract void mo26089s(C20419b c20419b);

    /* JADX INFO: renamed from: t */
    public abstract void mo26090t(boolean z10);

    /* JADX INFO: renamed from: u */
    public abstract void mo26091u(boolean z10);

    /* JADX INFO: renamed from: v */
    public abstract void mo26092v();

    /* JADX INFO: renamed from: w */
    public abstract void mo26093w(CharSequence charSequence);

    /* JADX INFO: renamed from: x */
    public AbstractC20923b mo26094x(LayoutInflaterFactory2C19613h.d dVar) {
        return null;
    }

    /* JADX INFO: renamed from: k.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a */
        public int f63145a;

        public a(a aVar) {
            super((ViewGroup.MarginLayoutParams) aVar);
            this.f63145a = 0;
            this.f63145a = aVar.f63145a;
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f63145a = 0;
        }
    }

    /* JADX INFO: renamed from: h */
    public void mo26078h() {
    }
}
