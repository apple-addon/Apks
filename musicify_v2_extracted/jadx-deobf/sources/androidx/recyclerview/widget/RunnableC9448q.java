package androidx.recyclerview.widget;

import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.recyclerview.widget.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9448q implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9447p.c f34090a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f34091b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9447p f34092c;

    public RunnableC9448q(C9447p c9447p, C9447p.c cVar, int i10) {
        this.f34092c = c9447p;
        this.f34090a = cVar;
        this.f34091b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C9447p c9447p = this.f34092c;
        RecyclerView recyclerView = c9447p.f34058r;
        if (recyclerView == null || !recyclerView.f33661V) {
            return;
        }
        C9447p.c cVar = this.f34090a;
        if (cVar.f34087l) {
            return;
        }
        RecyclerView.AbstractC9399D abstractC9399D = cVar.f34081e;
        if (abstractC9399D.m13513b() != -1) {
            RecyclerView.AbstractC9410k itemAnimator = c9447p.f34058r.getItemAnimator();
            if (itemAnimator == null || !itemAnimator.mo13553g()) {
                ArrayList arrayList = c9447p.f34056p;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (((C9447p.f) arrayList.get(i10)).f34088x) {
                    }
                }
                c9447p.f34053m.mo3726t(abstractC9399D, this.f34091b);
                return;
            }
            c9447p.f34058r.post(this);
        }
    }
}
