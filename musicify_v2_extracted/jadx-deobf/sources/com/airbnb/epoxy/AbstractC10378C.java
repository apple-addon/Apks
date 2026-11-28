package com.airbnb.epoxy;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.AbstractC10469w;
import com.apple.android.music.R;

/* JADX INFO: renamed from: com.airbnb.epoxy.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10378C<T extends AbstractC10469w> extends AbstractC10391I implements InterfaceC10422g {

    /* JADX INFO: renamed from: d */
    public final AbstractC10449r f37947d;

    /* JADX INFO: renamed from: e */
    public final Class<T> f37948e;

    /* JADX INFO: renamed from: f */
    public C10392J f37949f;

    /* JADX INFO: renamed from: g */
    public C10392J f37950g;

    /* JADX INFO: renamed from: com.airbnb.epoxy.C$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ RecyclerView f37951a;

        public a(RecyclerView recyclerView) {
            this.f37951a = recyclerView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AbstractC10378C.this.getClass();
            this.f37951a.setTag(R.id.epoxy_touch_helper_selection_status, null);
        }
    }

    public AbstractC10378C(AbstractC10449r abstractC10449r, Class<T> cls) {
        this.f37947d = abstractC10449r;
        this.f37948e = cls;
    }

    @Override // com.airbnb.epoxy.AbstractC10391I
    /* JADX INFO: renamed from: u */
    public final void mo14880u(RecyclerView recyclerView, C10392J c10392j) {
        super.mo14880u(recyclerView, c10392j);
        c10392j.m14895s();
        mo3718x(c10392j.f37987u, c10392j.f33718a);
        recyclerView.postDelayed(new a(recyclerView), 300L);
    }

    @Override // com.airbnb.epoxy.AbstractC10391I
    /* JADX INFO: renamed from: w */
    public final void mo14881w(Canvas canvas, RecyclerView recyclerView, C10392J c10392j, float f10, float f11, int i10, boolean z10) {
        super.mo14881w(canvas, recyclerView, c10392j, f10, f11, i10, z10);
        try {
            c10392j.m14895s();
            AbstractC10469w<?> abstractC10469w = c10392j.f37987u;
            if (!mo3719y(abstractC10469w)) {
                throw new IllegalStateException("A model was selected that is not a valid target: " + abstractC10469w.getClass());
            }
            float fAbs = Math.abs(f10);
            float fAbs2 = Math.abs(f11);
            View view = c10392j.f33718a;
            mo3712E(abstractC10469w, view, Math.max(-1.0f, Math.min(1.0f, fAbs > fAbs2 ? f10 / view.getWidth() : f11 / view.getHeight())), canvas);
        } catch (IllegalStateException unused) {
        }
    }

    /* JADX INFO: renamed from: x */
    public abstract void mo3718x(T t9, View view);

    /* JADX INFO: renamed from: y */
    public abstract boolean mo3719y(AbstractC10469w<?> abstractC10469w);

    /* JADX INFO: renamed from: A */
    public void mo14877A() {
    }

    /* JADX INFO: renamed from: B */
    public void mo14878B() {
    }

    /* JADX INFO: renamed from: F */
    public void mo3713F() {
    }

    /* JADX INFO: renamed from: G */
    public void mo3714G(T t9, View view, int i10) {
    }

    /* JADX INFO: renamed from: C */
    public void mo14879C(int i10, int i11, View view, AbstractC10469w abstractC10469w) {
    }

    /* JADX INFO: renamed from: D */
    public void mo3711D(int i10, int i11, View view, AbstractC10469w abstractC10469w) {
    }

    /* JADX INFO: renamed from: E */
    public void mo3712E(T t9, View view, float f10, Canvas canvas) {
    }
}
