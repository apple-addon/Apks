package Z6;

import N8.q;
import T4.Y;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C3568x;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.model.notifications.InappPayload;
import java.util.ArrayList;
import p338q8.InterfaceC6171w0;
import p338q8.W2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a<T> extends Y<T, b> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LayoutInflater f28190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C3568x f28191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public R0 f28192g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public InterfaceC6171w0 f28193h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f28194i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final N8.d f28195j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f28196k;
    public p239l7.b l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f28197m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ViewOnAttachStateChangeListenerC0316a f28198n;

    /* JADX INFO: renamed from: Z6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewOnAttachStateChangeListenerC0316a implements View.OnAttachStateChangeListener {
        public ViewOnAttachStateChangeListenerC0316a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            N8.d dVar = a.this.f28195j;
            if (dVar == null || !(view instanceof RecyclerView)) {
                return;
            }
            dVar.a((RecyclerView) view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            N8.d dVar = a.this.f28195j;
            if (dVar == null || !(view instanceof RecyclerView)) {
                return;
            }
            dVar.m((RecyclerView) view);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends RecyclerView.D {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public ViewDataBinding f28200u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public ArrayList f28201v;
        public String w;

        @Override // androidx.recyclerview.widget.RecyclerView.D
        public final String toString() {
            return super.toString() + " context = " + this.w;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(Context context, C3568x c3568x, m.e<T> eVar) {
        super(eVar);
        this.f28197m = "Unknown!";
        this.f28198n = new ViewOnAttachStateChangeListenerC0316a();
        this.f28190e = LayoutInflater.from(context);
        this.f28191f = c3568x;
        this.f28193h = new W2();
        if (context != 0) {
            if (context instanceof TopNavigationActivity) {
                BaseActivityFragment baseActivityFragmentY0 = ((TopNavigationActivity) context).Y0();
                if (baseActivityFragmentY0 != null) {
                    this.f28195j = baseActivityFragmentY0.getF26924a();
                }
            } else if (context instanceof q) {
                this.f28195j = ((q) context).getF26924a();
            }
            this.f28197m = context.getClass().getSimpleName();
            new RecyclerView.t();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void k(RecyclerView recyclerView) {
        N8.d dVar = this.f28195j;
        if (dVar != null) {
            dVar.a(recyclerView);
            recyclerView.addOnAttachStateChangeListener(this.f28198n);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final RecyclerView.D n(ViewGroup viewGroup, int i10) {
        ViewDataBinding viewDataBindingD = androidx.databinding.g.d(this.f28190e, this.f28191f.b(i10), viewGroup, false, this.f28193h);
        b bVar = new b(viewDataBindingD.f30564d);
        bVar.w = "";
        bVar.f28200u = viewDataBindingD;
        bVar.f28201v = new ArrayList();
        bVar.w = this.f28197m;
        return bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void o(RecyclerView recyclerView) {
        N8.d dVar = this.f28195j;
        if (dVar != null) {
            dVar.m(recyclerView);
            recyclerView.removeOnAttachStateChangeListener(this.f28198n);
        }
    }

    public final void x(int i10, CollectionItemView collectionItemView) {
        if (this.f28195j == null || collectionItemView == null || !collectionItemView.isImpressionEnabled()) {
            return;
        }
        if (collectionItemView instanceof InappPayload) {
            ((InappPayload) collectionItemView).incrementViewCount();
        }
        if (!collectionItemView.isGroupedCollection()) {
            String id2 = collectionItemView.getId();
            String str = this.f28196k;
            this.f28195j.g(i10, this.f28194i, collectionItemView.getContentType(), id2, str);
            return;
        }
        if (collectionItemView instanceof PageModule) {
            PageModule pageModule = (PageModule) collectionItemView;
            if (pageModule.getContentItems() != null) {
                for (CollectionItemView collectionItemView2 : pageModule.getContentItems()) {
                    String id3 = collectionItemView2.getId();
                    String str2 = this.f28196k;
                    this.f28195j.g(i10, this.f28194i, collectionItemView2.getContentType(), id3, str2);
                }
            }
        }
    }
}
