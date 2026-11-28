package p637f8;

import androidx.recyclerview.widget.C9433b;
import androidx.recyclerview.widget.C9444m;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.SnappyGridLayoutManager;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.player.fragment.PlayerMainFragment;
import java.util.ArrayList;
import p524Z6.C8237d;
import p524Z6.InterfaceC8239f;
import p596d5.InterfaceC18051b;
import p603dc.C18088c;

/* JADX INFO: renamed from: f8.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C18415a implements InterfaceC18421g, InterfaceC18051b, InterfaceC11571R0.a {

    /* JADX INFO: renamed from: a */
    public RecyclerView.AbstractC9413n f59540a;

    /* JADX INFO: renamed from: b */
    public InterfaceC8239f f59541b = null;

    /* JADX INFO: renamed from: c */
    public C8237d f59542c;

    /* JADX INFO: renamed from: d */
    public final ArrayList<InterfaceC18421g> f59543d;

    public C18415a(C8237d c8237d, RecyclerView.AbstractC9413n abstractC9413n, InterfaceC11571R0 interfaceC11571R0) {
        this.f59542c = c8237d;
        this.f59540a = abstractC9413n;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo15843l(this);
        }
        this.f59543d = new ArrayList<>(0);
        c8237d.f28605f = this;
        for (int i10 = 0; i10 < 0; i10++) {
            this.f59543d.add(EnumC18420f.DUMMY);
        }
    }

    @Override // com.apple.android.music.common.InterfaceC11571R0.a
    /* JADX INFO: renamed from: c */
    public final PlayerMainFragment.EnumC13745l mo15849c() {
        return null;
    }

    @Override // p637f8.InterfaceC18421g
    /* JADX INFO: renamed from: g */
    public void mo24572g(InterfaceC8239f interfaceC8239f, boolean z10) {
        int iMax;
        C9444m.d dVarM13731a;
        InterfaceC8239f interfaceC8239f2 = this.f59541b;
        int i10 = 0;
        boolean z11 = interfaceC8239f2 == null;
        C18416b c18416b = new C18416b(interfaceC8239f2, interfaceC8239f);
        InterfaceC8239f interfaceC8239f3 = this.f59541b;
        int itemCount = interfaceC8239f3 == null ? 0 : interfaceC8239f3.getItemCount();
        RecyclerView.AbstractC9413n abstractC9413n = this.f59540a;
        if (abstractC9413n instanceof GridLayoutManager) {
            iMax = Math.max(0, ((GridLayoutManager) abstractC9413n).m13398e1() - 2);
            itemCount = Math.min(itemCount, ((GridLayoutManager) this.f59540a).m13400f1() + 2);
        } else if (abstractC9413n instanceof LinearLayoutManager) {
            iMax = Math.max(0, ((LinearLayoutManager) abstractC9413n).m13398e1() - 2);
            itemCount = Math.min(itemCount, ((LinearLayoutManager) this.f59540a).m13400f1() + 2);
        } else if (abstractC9413n instanceof SnappyGridLayoutManager) {
            iMax = Math.max(0, ((SnappyGridLayoutManager) abstractC9413n).f41842Q - 2);
            SnappyGridLayoutManager snappyGridLayoutManager = (SnappyGridLayoutManager) this.f59540a;
            int i11 = snappyGridLayoutManager.f41842Q;
            itemCount = Math.min(itemCount, (i11 == 0 ? 0 : Math.min(i11 + 1, snappyGridLayoutManager.m13588T() - 1)) + 2);
        } else {
            iMax = 0;
        }
        if (z10) {
            c18416b.f59546c = iMax;
            c18416b.f59547d = itemCount;
            dVarM13731a = C9444m.m13731a(c18416b);
        } else {
            dVarM13731a = null;
        }
        while (true) {
            ArrayList<InterfaceC18421g> arrayList = this.f59543d;
            if (i10 >= arrayList.size()) {
                break;
            }
            InterfaceC18421g interfaceC18421g = arrayList.get(i10);
            if (interfaceC18421g != EnumC18420f.DUMMY) {
                CollectionItemView itemAtIndex = interfaceC8239f == null ? null : interfaceC8239f.getItemAtIndex(i10);
                if (itemAtIndex instanceof InterfaceC8239f) {
                    interfaceC18421g.mo24572g((InterfaceC8239f) itemAtIndex, z10);
                }
            }
            i10++;
        }
        if (interfaceC8239f instanceof BaseCollectionItemView) {
            Cloneable cloneable = (BaseCollectionItemView) interfaceC8239f.mo32323clone();
            if (cloneable instanceof InterfaceC8239f) {
                this.f59541b = (InterfaceC8239f) cloneable;
            }
        }
        if (this.f59541b == null) {
            this.f59541b = interfaceC8239f;
        }
        this.f59542c.mo10766A(interfaceC8239f);
        if (!z10) {
            C18088c.m24077d("UpdateData", "notifyDatasetChanged, Not Animated", true);
            this.f59542c.m13533g();
            return;
        }
        if (z11) {
            C18088c.m24077d("UpdateData", "notifyDatasetChanged PriorDSNull Animated", true);
            this.f59542c.m13533g();
            return;
        }
        if (c18416b.f59548e) {
            RecyclerView.AbstractC9413n abstractC9413n2 = this.f59540a;
            if (!(abstractC9413n2 instanceof SnappyGridLayoutManager)) {
                C18088c.m24077d("UpdateData", "hasDiff, dispatchUpdates", true);
                C8237d c8237d = this.f59542c;
                dVarM13731a.getClass();
                dVarM13731a.m13734b(new C9433b(c8237d));
                return;
            }
            ((SnappyGridLayoutManager) abstractC9413n2).getClass();
            C18088c.m24077d("UpdateData", "hasDiff, dispatchUpdates for Snappy", true);
            C8237d c8237d2 = this.f59542c;
            dVarM13731a.getClass();
            dVarM13731a.m13734b(new C9433b(c8237d2));
        }
    }

    @Override // com.apple.android.music.common.InterfaceC11571R0.a
    /* JADX INFO: renamed from: k */
    public void mo15850k(int i10, CollectionItemView collectionItemView) {
        InterfaceC8239f interfaceC8239f = this.f59541b;
        if (interfaceC8239f == null) {
            return;
        }
        int itemPosition = interfaceC8239f.getItemPosition(collectionItemView);
        C18088c.m24077d("BaseSC", "removeItemAt : " + itemPosition, true);
        if (itemPosition != -1) {
            this.f59541b.removeItemAt(itemPosition);
            this.f59542c.m13536j(itemPosition);
        }
    }

    @Override // com.apple.android.music.common.InterfaceC11571R0.a
    /* JADX INFO: renamed from: r */
    public final boolean mo15851r() {
        return false;
    }

    @Override // com.apple.android.music.common.InterfaceC11571R0.a
    /* JADX INFO: renamed from: v */
    public final boolean mo15852v() {
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m24571f(C18415a c18415a) {
    }

    @Override // p596d5.InterfaceC18051b
    /* JADX INFO: renamed from: a */
    public void mo8623a(int i10, int i11) {
    }

    @Override // p596d5.InterfaceC18051b
    /* JADX INFO: renamed from: b */
    public void mo8624b(int i10, int i11) {
    }

    @Override // p596d5.InterfaceC18051b
    /* JADX INFO: renamed from: e */
    public final void mo8626e(int i10, int i11) {
    }

    @Override // com.apple.android.music.common.InterfaceC11571R0.a
    /* JADX INFO: renamed from: o */
    public void mo15473o(int i10, CollectionItemView collectionItemView) {
    }

    @Override // p596d5.InterfaceC18051b
    /* JADX INFO: renamed from: d */
    public final void mo8625d(int i10, int i11, Object obj) {
    }
}
