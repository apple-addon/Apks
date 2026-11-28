package com.airbnb.epoxy;

import android.os.Handler;
import android.view.View;
import androidx.recyclerview.widget.C9444m;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.airbnb.epoxy.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10451s extends AbstractC10420f {

    /* JADX INFO: renamed from: n */
    public static final a f38120n = new a();

    /* JADX INFO: renamed from: i */
    public final C10409a0 f38121i;

    /* JADX INFO: renamed from: j */
    public final C10418e f38122j;

    /* JADX INFO: renamed from: k */
    public final AbstractC10449r f38123k;

    /* JADX INFO: renamed from: l */
    public int f38124l;

    /* JADX INFO: renamed from: m */
    public final ArrayList f38125m;

    /* JADX INFO: renamed from: com.airbnb.epoxy.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends C9444m.e<AbstractC10469w<?>> {
        @Override // androidx.recyclerview.widget.C9444m.e
        /* JADX INFO: renamed from: a */
        public final boolean mo13735a(AbstractC10469w<?> abstractC10469w, AbstractC10469w<?> abstractC10469w2) {
            return abstractC10469w.equals(abstractC10469w2);
        }

        @Override // androidx.recyclerview.widget.C9444m.e
        /* JADX INFO: renamed from: b */
        public final boolean mo13736b(AbstractC10469w<?> abstractC10469w, AbstractC10469w<?> abstractC10469w2) {
            return abstractC10469w.f38181a == abstractC10469w2.f38181a;
        }

        @Override // androidx.recyclerview.widget.C9444m.e
        /* JADX INFO: renamed from: c */
        public final Object mo13737c(AbstractC10469w<?> abstractC10469w, AbstractC10469w<?> abstractC10469w2) {
            return new C10436n(abstractC10469w);
        }
    }

    public C10451s(AbstractC10449r abstractC10449r, Handler handler) {
        C10409a0 c10409a0 = new C10409a0();
        this.f38121i = c10409a0;
        this.f38125m = new ArrayList();
        this.f38123k = abstractC10449r;
        this.f38122j = new C10418e(handler, this, f38120n);
        m13538t(c10409a0);
    }

    @Override // com.airbnb.epoxy.AbstractC10420f
    /* JADX INFO: renamed from: B */
    public final void mo14944B(RuntimeException runtimeException) {
        this.f38123k.onExceptionSwallowed(runtimeException);
    }

    @Override // com.airbnb.epoxy.AbstractC10420f
    /* JADX INFO: renamed from: C */
    public final void mo14945C(C10392J c10392j, AbstractC10469w<?> abstractC10469w) {
        this.f38123k.onModelUnbound(c10392j, abstractC10469w);
    }

    @Override // com.airbnb.epoxy.AbstractC10420f, androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public final void mo200q(C10392J c10392j) {
        super.mo200q(c10392j);
        c10392j.m14895s();
        this.f38123k.onViewAttachedToWindow(c10392j, c10392j.f37987u);
    }

    @Override // com.airbnb.epoxy.AbstractC10420f, androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public final void mo13537r(C10392J c10392j) {
        super.mo13537r(c10392j);
        c10392j.m14895s();
        this.f38123k.onViewDetachedFromWindow(c10392j, c10392j.f37987u);
    }

    @Override // com.airbnb.epoxy.AbstractC10420f
    /* JADX INFO: renamed from: F */
    public final void mo14948F(View view) {
        this.f38123k.setupStickyHeaderView(view);
    }

    @Override // com.airbnb.epoxy.AbstractC10420f
    /* JADX INFO: renamed from: G */
    public final void mo14949G(View view) {
        this.f38123k.teardownStickyHeaderView(view);
    }

    /* JADX INFO: renamed from: H */
    public final AbstractC10469w m14970H() {
        return this.f38122j.f38067f.get(0);
    }

    /* JADX INFO: renamed from: I */
    public final int m14971I(AbstractC10469w<?> abstractC10469w) {
        int size = this.f38122j.f38067f.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f38122j.f38067f.get(i10).f38181a == abstractC10469w.f38181a) {
                return i10;
            }
        }
        return -1;
    }

    @Override // com.airbnb.epoxy.AbstractC10420f, androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: d */
    public final int mo8627d() {
        return this.f38124l;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: k */
    public final void mo195k(RecyclerView recyclerView) {
        this.f38123k.onAttachedToRecyclerViewInternal(recyclerView);
    }

    @Override // com.airbnb.epoxy.AbstractC10420f, androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: o */
    public final void mo198o(RecyclerView recyclerView) {
        super.mo198o(recyclerView);
        this.f38123k.onDetachedFromRecyclerViewInternal(recyclerView);
    }

    @Override // com.airbnb.epoxy.AbstractC10420f
    /* JADX INFO: renamed from: w */
    public final C10424h mo14950w() {
        return this.f38075f;
    }

    @Override // com.airbnb.epoxy.AbstractC10420f
    /* JADX INFO: renamed from: x */
    public final List<? extends AbstractC10469w<?>> mo14951x() {
        return this.f38122j.f38067f;
    }

    @Override // com.airbnb.epoxy.AbstractC10420f
    /* JADX INFO: renamed from: z */
    public final boolean mo14953z(int i10) {
        return this.f38123k.isStickyHeader(i10);
    }
}
