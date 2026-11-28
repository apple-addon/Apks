package com.google.android.material.datepicker;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Calendar;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends RecyclerView.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Calendar f54683a = E.e(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Calendar f54684b = E.e(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f54685c;

    public l(j jVar) {
        this.f54685c = jVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void g(Canvas canvas, RecyclerView recyclerView, RecyclerView.z zVar) {
        Long l;
        if ((recyclerView.getAdapter() instanceof G) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
            G g10 = (G) recyclerView.getAdapter();
            GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
            j jVar = this.f54685c;
            for (p448w2.b<Long, Long> bVar : jVar.f54670c.P()) {
                Long l10 = bVar.f80194a;
                if (l10 != null && (l = bVar.f80195b) != null) {
                    long jLongValue = l10.longValue();
                    Calendar calendar = this.f54683a;
                    calendar.setTimeInMillis(jLongValue);
                    long jLongValue2 = l.longValue();
                    Calendar calendar2 = this.f54684b;
                    calendar2.setTimeInMillis(jLongValue2);
                    int i10 = calendar.get(1) - g10.f54632d.f54671d.f54636a.f54734c;
                    int i11 = calendar2.get(1) - g10.f54632d.f54671d.f54636a.f54734c;
                    View viewE = gridLayoutManager.E(i10);
                    View viewE2 = gridLayoutManager.E(i11);
                    int i12 = gridLayoutManager.f33058i0;
                    int i13 = i10 / i12;
                    int i14 = i11 / i12;
                    int i15 = i13;
                    while (i15 <= i14) {
                        View viewE3 = gridLayoutManager.E(gridLayoutManager.f33058i0 * i15);
                        if (viewE3 != null) {
                            canvas.drawRect((i15 != i13 || viewE == null) ? 0 : (viewE.getWidth() / 2) + viewE.getLeft(), viewE3.getTop() + jVar.f54675h.f54655d.f54646a.top, (i15 != i14 || viewE2 == null) ? recyclerView.getWidth() : (viewE2.getWidth() / 2) + viewE2.getLeft(), viewE3.getBottom() - jVar.f54675h.f54655d.f54646a.bottom, jVar.f54675h.f54659h);
                        }
                        i15++;
                    }
                }
            }
        }
    }
}
