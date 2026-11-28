package com.airbnb.epoxy;

import android.os.Handler;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.airbnb.epoxy.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3241s extends AbstractC3229f {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final a f37532n = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a0 f37533i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C3228e f37534j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final r f37535k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f37536m;

    /* JADX INFO: renamed from: com.airbnb.epoxy.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends androidx.recyclerview.widget.m.e<AbstractC3245w<?>> {
        @Override // androidx.recyclerview.widget.m.e
        public final boolean a(AbstractC3245w<?> abstractC3245w, AbstractC3245w<?> abstractC3245w2) {
            return abstractC3245w.equals(abstractC3245w2);
        }

        @Override // androidx.recyclerview.widget.m.e
        public final boolean b(AbstractC3245w<?> abstractC3245w, AbstractC3245w<?> abstractC3245w2) {
            return abstractC3245w.f37592a == abstractC3245w2.f37592a;
        }

        @Override // androidx.recyclerview.widget.m.e
        public final Object c(AbstractC3245w<?> abstractC3245w, AbstractC3245w<?> abstractC3245w2) {
            return new C3237n(abstractC3245w);
        }
    }

    public C3241s(r rVar, Handler handler) {
        a0 a0Var = new a0();
        this.f37533i = a0Var;
        this.f37536m = new ArrayList();
        this.f37535k = rVar;
        this.f37534j = new C3228e(handler, this, f37532n);
        t(a0Var);
    }

    @Override // com.airbnb.epoxy.AbstractC3229f
    public final void B(RuntimeException runtimeException) {
        this.f37535k.onExceptionSwallowed(runtimeException);
    }

    @Override // com.airbnb.epoxy.AbstractC3229f
    public final void C(J j10, AbstractC3245w<?> abstractC3245w) {
        this.f37535k.onModelUnbound(j10, abstractC3245w);
    }

    @Override // com.airbnb.epoxy.AbstractC3229f, androidx.recyclerview.widget.RecyclerView.f
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public final void q(J j10) {
        super.q(j10);
        j10.s();
        this.f37535k.onViewAttachedToWindow(j10, j10.f37401u);
    }

    @Override // com.airbnb.epoxy.AbstractC3229f, androidx.recyclerview.widget.RecyclerView.f
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public final void r(J j10) {
        super.r(j10);
        j10.s();
        this.f37535k.onViewDetachedFromWindow(j10, j10.f37401u);
    }

    @Override // com.airbnb.epoxy.AbstractC3229f
    public final void F(View view) {
        this.f37535k.setupStickyHeaderView(view);
    }

    @Override // com.airbnb.epoxy.AbstractC3229f
    public final void G(View view) {
        this.f37535k.teardownStickyHeaderView(view);
    }

    public final AbstractC3245w H() {
        return this.f37534j.f37479f.get(0);
    }

    public final int I(AbstractC3245w<?> abstractC3245w) {
        int size = this.f37534j.f37479f.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f37534j.f37479f.get(i10).f37592a == abstractC3245w.f37592a) {
                return i10;
            }
        }
        return -1;
    }

    @Override // com.airbnb.epoxy.AbstractC3229f, androidx.recyclerview.widget.RecyclerView.f
    public final int d() {
        return this.l;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void k(RecyclerView recyclerView) {
        this.f37535k.onAttachedToRecyclerViewInternal(recyclerView);
    }

    @Override // com.airbnb.epoxy.AbstractC3229f, androidx.recyclerview.widget.RecyclerView.f
    public final void o(RecyclerView recyclerView) {
        super.o(recyclerView);
        this.f37535k.onDetachedFromRecyclerViewInternal(recyclerView);
    }

    @Override // com.airbnb.epoxy.AbstractC3229f
    public final C3231h w() {
        return this.f37487f;
    }

    @Override // com.airbnb.epoxy.AbstractC3229f
    public final List<? extends AbstractC3245w<?>> x() {
        return this.f37534j.f37479f;
    }

    @Override // com.airbnb.epoxy.AbstractC3229f
    public final boolean z(int i10) {
        return this.f37535k.isStickyHeader(i10);
    }
}
