package p010a8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.g;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import java.util.ArrayList;
import p338q8.AbstractC6195x7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends RecyclerView.f<b> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f28857d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f28858e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f28859f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final PopupWindow f28860g;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a(p010a8.a aVar, PopupWindow popupWindow);
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends RecyclerView.D {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public AbstractC6195x7 f28861u;
    }

    public d(View view, ArrayList arrayList, a aVar, PopupWindow popupWindow) {
        this.f28859f = view;
        this.f28857d = arrayList;
        this.f28858e = aVar;
        this.f28860g = popupWindow;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int d() {
        return this.f28857d.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void l(RecyclerView.D d10, int i10) {
        b bVar = (b) d10;
        p010a8.a aVar = (p010a8.a) this.f28857d.get(i10);
        bVar.f28861u.o0(aVar);
        AbstractC6195x7 abstractC6195x7 = bVar.f28861u;
        if (abstractC6195x7 != null) {
            abstractC6195x7.f73843Z.setSelected(true);
        }
        abstractC6195x7.f30564d.setOnClickListener(new c(this, aVar));
        abstractC6195x7.n();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final RecyclerView.D n(ViewGroup viewGroup, int i10) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        int i11 = AbstractC6195x7.f73840e0;
        AbstractC6195x7 abstractC6195x7 = (AbstractC6195x7) ViewDataBinding.w(layoutInflaterFrom, R.layout.item_sort_submenu, viewGroup, false, g.f30585b);
        b bVar = new b(abstractC6195x7.f30564d);
        bVar.f28861u = abstractC6195x7;
        return bVar;
    }
}
