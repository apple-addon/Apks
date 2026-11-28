package androidx.recyclerview.widget;

import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p.c f33578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f33579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f33580c;

    public q(p pVar, p.c cVar, int i10) {
        this.f33580c = pVar;
        this.f33578a = cVar;
        this.f33579b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p pVar = this.f33580c;
        RecyclerView recyclerView = pVar.f33548r;
        if (recyclerView == null || !recyclerView.f33159V) {
            return;
        }
        p.c cVar = this.f33578a;
        if (cVar.l) {
            return;
        }
        RecyclerView.D d10 = cVar.f33570e;
        if (d10.b() != -1) {
            RecyclerView.k itemAnimator = pVar.f33548r.getItemAnimator();
            if (itemAnimator == null || !itemAnimator.g()) {
                ArrayList arrayList = pVar.f33546p;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (((p.f) arrayList.get(i10)).f33576x) {
                    }
                }
                pVar.f33543m.t(d10, this.f33579b);
                return;
            }
            pVar.f33548r.post(this);
        }
    }
}
