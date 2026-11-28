package p547a8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.databinding.C8878g;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import java.util.ArrayList;
import p829q8.AbstractC22720x7;

/* JADX INFO: renamed from: a8.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C8443d extends RecyclerView.AbstractC9405f<b> {

    /* JADX INFO: renamed from: d */
    public final ArrayList f29267d;

    /* JADX INFO: renamed from: e */
    public final a f29268e;

    /* JADX INFO: renamed from: f */
    public final View f29269f;

    /* JADX INFO: renamed from: g */
    public final PopupWindow f29270g;

    /* JADX INFO: renamed from: a8.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo10963a(C8440a c8440a, PopupWindow popupWindow);
    }

    /* JADX INFO: renamed from: a8.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends RecyclerView.AbstractC9399D {

        /* JADX INFO: renamed from: u */
        public AbstractC22720x7 f29271u;
    }

    public C8443d(View view, ArrayList arrayList, a aVar, PopupWindow popupWindow) {
        this.f29269f = view;
        this.f29267d = arrayList;
        this.f29268e = aVar;
        this.f29270g = popupWindow;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: d */
    public final int mo8627d() {
        return this.f29267d.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: l */
    public final void mo196l(RecyclerView.AbstractC9399D abstractC9399D, int i10) {
        b bVar = (b) abstractC9399D;
        C8440a c8440a = (C8440a) this.f29267d.get(i10);
        bVar.f29271u.mo29082o0(c8440a);
        AbstractC22720x7 abstractC22720x7 = bVar.f29271u;
        if (abstractC22720x7 != null) {
            abstractC22720x7.f75551Z.setSelected(true);
        }
        abstractC22720x7.f31017d.setOnClickListener(new ViewOnClickListenerC8442c(this, c8440a));
        abstractC22720x7.m11694n();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: n */
    public final RecyclerView.AbstractC9399D mo197n(ViewGroup viewGroup, int i10) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        int i11 = AbstractC22720x7.f75548e0;
        AbstractC22720x7 abstractC22720x7 = (AbstractC22720x7) ViewDataBinding.m11680w(layoutInflaterFrom, R.layout.item_sort_submenu, viewGroup, false, C8878g.f31039b);
        b bVar = new b(abstractC22720x7.f31017d);
        bVar.f29271u = abstractC22720x7;
        return bVar;
    }
}
