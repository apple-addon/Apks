package com.google.android.material.datepicker;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Calendar;
import p922w2.C24287b;

/* JADX INFO: renamed from: com.google.android.material.datepicker.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17600l extends RecyclerView.AbstractC9412m {

    /* JADX INFO: renamed from: a */
    public final Calendar f56139a = C17586E.m22362e(null);

    /* JADX INFO: renamed from: b */
    public final Calendar f56140b = C17586E.m22362e(null);

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C17598j f56141c;

    public C17600l(C17598j c17598j) {
        this.f56141c = c17598j;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9412m
    /* JADX INFO: renamed from: g */
    public final void mo9555g(Canvas canvas, RecyclerView recyclerView, RecyclerView.C9425z c9425z) {
        Long l;
        if ((recyclerView.getAdapter() instanceof C17588G) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
            C17588G c17588g = (C17588G) recyclerView.getAdapter();
            GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
            C17598j c17598j = this.f56141c;
            for (C24287b<Long, Long> c24287b : c17598j.f56125c.m22372P()) {
                Long l10 = c24287b.f82021a;
                if (l10 != null && (l = c24287b.f82022b) != null) {
                    long jLongValue = l10.longValue();
                    Calendar calendar = this.f56139a;
                    calendar.setTimeInMillis(jLongValue);
                    long jLongValue2 = l.longValue();
                    Calendar calendar2 = this.f56140b;
                    calendar2.setTimeInMillis(jLongValue2);
                    int i10 = calendar.get(1) - c17588g.f56087d.f56126d.f56091a.f56191c;
                    int i11 = calendar2.get(1) - c17588g.f56087d.f56126d.f56091a.f56191c;
                    View viewMo13383E = gridLayoutManager.mo13383E(i10);
                    View viewMo13383E2 = gridLayoutManager.mo13383E(i11);
                    int i12 = gridLayoutManager.f33559i0;
                    int i13 = i10 / i12;
                    int i14 = i11 / i12;
                    int i15 = i13;
                    while (i15 <= i14) {
                        View viewMo13383E3 = gridLayoutManager.mo13383E(gridLayoutManager.f33559i0 * i15);
                        if (viewMo13383E3 != null) {
                            canvas.drawRect((i15 != i13 || viewMo13383E == null) ? 0 : (viewMo13383E.getWidth() / 2) + viewMo13383E.getLeft(), viewMo13383E3.getTop() + c17598j.f56130h.f56110d.f56101a.top, (i15 != i14 || viewMo13383E2 == null) ? recyclerView.getWidth() : (viewMo13383E2.getWidth() / 2) + viewMo13383E2.getLeft(), viewMo13383E3.getBottom() - c17598j.f56130h.f56110d.f56101a.bottom, c17598j.f56130h.f56114h);
                        }
                        i15++;
                    }
                }
            }
        }
    }
}
