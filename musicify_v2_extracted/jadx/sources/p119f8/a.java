package p119f8;

import Z6.d;
import Z6.f;
import androidx.recyclerview.widget.C2958b;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.SnappyGridLayoutManager;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.player.fragment.PlayerMainFragment;
import java.util.ArrayList;
import p073d5.b;
import p080dc.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class a implements g, b, R0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RecyclerView.n f57997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f57998b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f57999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList<g> f58000d;

    public a(d dVar, RecyclerView.n nVar, R0 r10) {
        this.f57999c = dVar;
        this.f57997a = nVar;
        if (r10 != null) {
            r10.l(this);
        }
        this.f58000d = new ArrayList<>(0);
        dVar.f28205f = this;
        for (int i10 = 0; i10 < 0; i10++) {
            this.f58000d.add(f.DUMMY);
        }
    }

    @Override // com.apple.android.music.common.R0.a
    public final PlayerMainFragment.l c() {
        return null;
    }

    @Override // p119f8.g
    public void g(f fVar, boolean z10) {
        int iMax;
        m.d dVarA;
        f fVar2 = this.f57998b;
        int i10 = 0;
        boolean z11 = fVar2 == null;
        b bVar = new b(fVar2, fVar);
        f fVar3 = this.f57998b;
        int itemCount = fVar3 == null ? 0 : fVar3.getItemCount();
        RecyclerView.n nVar = this.f57997a;
        if (nVar instanceof GridLayoutManager) {
            iMax = Math.max(0, ((GridLayoutManager) nVar).e1() - 2);
            itemCount = Math.min(itemCount, ((GridLayoutManager) this.f57997a).f1() + 2);
        } else if (nVar instanceof LinearLayoutManager) {
            iMax = Math.max(0, ((LinearLayoutManager) nVar).e1() - 2);
            itemCount = Math.min(itemCount, ((LinearLayoutManager) this.f57997a).f1() + 2);
        } else if (nVar instanceof SnappyGridLayoutManager) {
            iMax = Math.max(0, ((SnappyGridLayoutManager) nVar).f40655Q - 2);
            SnappyGridLayoutManager snappyGridLayoutManager = (SnappyGridLayoutManager) this.f57997a;
            int i11 = snappyGridLayoutManager.f40655Q;
            itemCount = Math.min(itemCount, (i11 == 0 ? 0 : Math.min(i11 + 1, snappyGridLayoutManager.T() - 1)) + 2);
        } else {
            iMax = 0;
        }
        if (z10) {
            bVar.f58003c = iMax;
            bVar.f58004d = itemCount;
            dVarA = m.a(bVar);
        } else {
            dVarA = null;
        }
        while (true) {
            ArrayList<g> arrayList = this.f58000d;
            if (i10 >= arrayList.size()) {
                break;
            }
            g gVar = arrayList.get(i10);
            if (gVar != f.DUMMY) {
                CollectionItemView itemAtIndex = fVar == null ? null : fVar.getItemAtIndex(i10);
                if (itemAtIndex instanceof f) {
                    gVar.g((f) itemAtIndex, z10);
                }
            }
            i10++;
        }
        if (fVar instanceof BaseCollectionItemView) {
            Cloneable cloneable = (BaseCollectionItemView) fVar.mo18clone();
            if (cloneable instanceof f) {
                this.f57998b = (f) cloneable;
            }
        }
        if (this.f57998b == null) {
            this.f57998b = fVar;
        }
        this.f57999c.A(fVar);
        if (!z10) {
            c.d("UpdateData", "notifyDatasetChanged, Not Animated", true);
            this.f57999c.g();
            return;
        }
        if (z11) {
            c.d("UpdateData", "notifyDatasetChanged PriorDSNull Animated", true);
            this.f57999c.g();
            return;
        }
        if (bVar.f58005e) {
            RecyclerView.n nVar2 = this.f57997a;
            if (!(nVar2 instanceof SnappyGridLayoutManager)) {
                c.d("UpdateData", "hasDiff, dispatchUpdates", true);
                d dVar = this.f57999c;
                dVarA.getClass();
                dVarA.b(new C2958b(dVar));
                return;
            }
            ((SnappyGridLayoutManager) nVar2).getClass();
            c.d("UpdateData", "hasDiff, dispatchUpdates for Snappy", true);
            d dVar2 = this.f57999c;
            dVarA.getClass();
            dVarA.b(new C2958b(dVar2));
        }
    }

    @Override // com.apple.android.music.common.R0.a
    public void k(int i10, CollectionItemView collectionItemView) {
        f fVar = this.f57998b;
        if (fVar == null) {
            return;
        }
        int itemPosition = fVar.getItemPosition(collectionItemView);
        c.d("BaseSC", "removeItemAt : " + itemPosition, true);
        if (itemPosition != -1) {
            this.f57998b.removeItemAt(itemPosition);
            this.f57999c.j(itemPosition);
        }
    }

    @Override // com.apple.android.music.common.R0.a
    public final boolean r() {
        return false;
    }

    @Override // com.apple.android.music.common.R0.a
    public final boolean v() {
        return false;
    }

    public final void f(a aVar) {
    }

    @Override // p073d5.b
    public void a(int i10, int i11) {
    }

    @Override // p073d5.b
    public void b(int i10, int i11) {
    }

    @Override // p073d5.b
    public final void e(int i10, int i11) {
    }

    @Override // com.apple.android.music.common.R0.a
    public void o(int i10, CollectionItemView collectionItemView) {
    }

    @Override // p073d5.b
    public final void d(int i10, int i11, Object obj) {
    }
}
