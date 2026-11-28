package p524Z6;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.C8878g;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.C9444m;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C12175x;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.model.notifications.InappPayload;
import java.util.ArrayList;
import p282N8.C3932d;
import p282N8.InterfaceC3945q;
import p402T4.AbstractC6305Y;
import p747l7.InterfaceC20132b;
import p829q8.C22245W2;
import p829q8.InterfaceC22696w0;

/* JADX INFO: renamed from: Z6.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8234a<T> extends AbstractC6305Y<T, b> {

    /* JADX INFO: renamed from: e */
    public final LayoutInflater f28588e;

    /* JADX INFO: renamed from: f */
    public C12175x f28589f;

    /* JADX INFO: renamed from: g */
    public InterfaceC11571R0 f28590g;

    /* JADX INFO: renamed from: h */
    public InterfaceC22696w0 f28591h;

    /* JADX INFO: renamed from: i */
    public int f28592i;

    /* JADX INFO: renamed from: j */
    public final C3932d f28593j;

    /* JADX INFO: renamed from: k */
    public String f28594k;

    /* JADX INFO: renamed from: l */
    public InterfaceC20132b f28595l;

    /* JADX INFO: renamed from: m */
    public final String f28596m;

    /* JADX INFO: renamed from: n */
    public final a f28597n;

    /* JADX INFO: renamed from: Z6.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements View.OnAttachStateChangeListener {
        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            C3932d c3932d = AbstractC8234a.this.f28593j;
            if (c3932d == null || !(view instanceof RecyclerView)) {
                return;
            }
            c3932d.m6028a((RecyclerView) view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            C3932d c3932d = AbstractC8234a.this.f28593j;
            if (c3932d == null || !(view instanceof RecyclerView)) {
                return;
            }
            c3932d.m6040m((RecyclerView) view);
        }
    }

    /* JADX INFO: renamed from: Z6.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends RecyclerView.AbstractC9399D {

        /* JADX INFO: renamed from: u */
        public ViewDataBinding f28599u;

        /* JADX INFO: renamed from: v */
        public ArrayList f28600v;

        /* JADX INFO: renamed from: w */
        public String f28601w;

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9399D
        public final String toString() {
            return super.toString() + " context = " + this.f28601w;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC8234a(Context context, C12175x c12175x, C9444m.e<T> eVar) {
        super(eVar);
        this.f28596m = "Unknown!";
        this.f28597n = new a();
        this.f28588e = LayoutInflater.from(context);
        this.f28589f = c12175x;
        this.f28591h = new C22245W2();
        if (context != 0) {
            if (context instanceof TopNavigationActivity) {
                BaseActivityFragment baseActivityFragmentMo15792Y0 = ((TopNavigationActivity) context).mo15792Y0();
                if (baseActivityFragmentMo15792Y0 != null) {
                    this.f28593j = baseActivityFragmentMo15792Y0.getF27290a();
                }
            } else if (context instanceof InterfaceC3945q) {
                this.f28593j = ((InterfaceC3945q) context).getF27290a();
            }
            this.f28596m = context.getClass().getSimpleName();
            new RecyclerView.C9419t();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: k */
    public final void mo195k(RecyclerView recyclerView) {
        C3932d c3932d = this.f28593j;
        if (c3932d != null) {
            c3932d.m6028a(recyclerView);
            recyclerView.addOnAttachStateChangeListener(this.f28597n);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: n */
    public final RecyclerView.AbstractC9399D mo197n(ViewGroup viewGroup, int i10) {
        ViewDataBinding viewDataBindingM11715d = C8878g.m11715d(this.f28588e, this.f28589f.mo5657b(i10), viewGroup, false, this.f28591h);
        b bVar = new b(viewDataBindingM11715d.f31017d);
        bVar.f28601w = "";
        bVar.f28599u = viewDataBindingM11715d;
        bVar.f28600v = new ArrayList();
        bVar.f28601w = this.f28596m;
        return bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: o */
    public final void mo198o(RecyclerView recyclerView) {
        C3932d c3932d = this.f28593j;
        if (c3932d != null) {
            c3932d.m6040m(recyclerView);
            recyclerView.removeOnAttachStateChangeListener(this.f28597n);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m10764x(int i10, CollectionItemView collectionItemView) {
        if (this.f28593j == null || collectionItemView == null || !collectionItemView.isImpressionEnabled()) {
            return;
        }
        if (collectionItemView instanceof InappPayload) {
            ((InappPayload) collectionItemView).incrementViewCount();
        }
        if (!collectionItemView.isGroupedCollection()) {
            String id2 = collectionItemView.getId();
            String str = this.f28594k;
            this.f28593j.m6034g(i10, this.f28592i, collectionItemView.getContentType(), id2, str);
            return;
        }
        if (collectionItemView instanceof PageModule) {
            PageModule pageModule = (PageModule) collectionItemView;
            if (pageModule.getContentItems() != null) {
                for (CollectionItemView collectionItemView2 : pageModule.getContentItems()) {
                    String id3 = collectionItemView2.getId();
                    String str2 = this.f28594k;
                    this.f28593j.m6034g(i10, this.f28592i, collectionItemView2.getContentType(), id3, str2);
                }
            }
        }
    }
}
