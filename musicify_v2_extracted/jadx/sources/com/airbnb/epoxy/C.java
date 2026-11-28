package com.airbnb.epoxy;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class C<T extends AbstractC3245w> extends I implements InterfaceC3230g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f37363d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Class<T> f37364e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public J f37365f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public J f37366g;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RecyclerView f37367a;

        public a(RecyclerView recyclerView) {
            this.f37367a = recyclerView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C.this.getClass();
            this.f37367a.setTag(R.id.epoxy_touch_helper_selection_status, null);
        }
    }

    public C(r rVar, Class<T> cls) {
        this.f37363d = rVar;
        this.f37364e = cls;
    }

    @Override // com.airbnb.epoxy.I
    public final void u(RecyclerView recyclerView, J j10) {
        super.u(recyclerView, j10);
        j10.s();
        x(j10.f37401u, j10.f33215a);
        recyclerView.postDelayed(new a(recyclerView), 300L);
    }

    @Override // com.airbnb.epoxy.I
    public final void w(Canvas canvas, RecyclerView recyclerView, J j10, float f10, float f11, int i10, boolean z10) {
        super.w(canvas, recyclerView, j10, f10, f11, i10, z10);
        try {
            j10.s();
            AbstractC3245w<?> abstractC3245w = j10.f37401u;
            if (!y(abstractC3245w)) {
                throw new IllegalStateException("A model was selected that is not a valid target: " + abstractC3245w.getClass());
            }
            float fAbs = Math.abs(f10);
            float fAbs2 = Math.abs(f11);
            View view = j10.f33215a;
            E(abstractC3245w, view, Math.max(-1.0f, Math.min(1.0f, fAbs > fAbs2 ? f10 / view.getWidth() : f11 / view.getHeight())), canvas);
        } catch (IllegalStateException unused) {
        }
    }

    public abstract void x(T t9, View view);

    public abstract boolean y(AbstractC3245w<?> abstractC3245w);

    public void A() {
    }

    public void B() {
    }

    public void F() {
    }

    public void G(T t9, View view, int i10) {
    }

    public void C(int i10, int i11, View view, AbstractC3245w abstractC3245w) {
    }

    public void D(int i10, int i11, View view, AbstractC3245w abstractC3245w) {
    }

    public void E(T t9, View view, float f10, Canvas canvas) {
    }
}
