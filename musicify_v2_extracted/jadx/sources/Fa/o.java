package Fa;

import android.view.View;
import android.widget.ImageButton;
import androidx.appcompat.widget.SearchView;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.D;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.mediaapi.models.Album;
import p202ja.M0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class o extends D<a> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Album f4203k;
    public boolean l;

    /* JADX INFO: compiled from: MusicApp */
    public final class a extends AbstractC3243u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public SearchView f4204a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public CustomTextView f4205b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public View f4206c;

        public a() {
            throw null;
        }

        @Override // com.airbnb.epoxy.AbstractC3243u
        public final void a(View itemView) {
            kotlin.jvm.internal.l.g(itemView, "itemView");
            SearchView searchView = (SearchView) itemView.findViewById(R.id.searchview);
            kotlin.jvm.internal.l.g(searchView, "<set-?>");
            this.f4204a = searchView;
            kotlin.jvm.internal.l.g((ImageButton) itemView.findViewById(R.id.btn_back), "<set-?>");
            CustomTextView customTextView = (CustomTextView) itemView.findViewById(R.id.dummyView);
            kotlin.jvm.internal.l.g(customTextView, "<set-?>");
            this.f4205b = customTextView;
            this.f4206c = itemView;
        }

        public final CustomTextView b() {
            CustomTextView customTextView = this.f4205b;
            if (customTextView != null) {
                return customTextView;
            }
            kotlin.jvm.internal.l.m("dummyView");
            throw null;
        }
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public final void i(a holder) {
        kotlin.jvm.internal.l.g(holder, "holder");
        View view = holder.f4206c;
        if (view == null) {
            kotlin.jvm.internal.l.m("root");
            throw null;
        }
        view.setVisibility(((p) this).l ? 0 : 4);
        SearchView searchView = holder.f4204a;
        if (searchView == null) {
            kotlin.jvm.internal.l.m("searchView");
            throw null;
        }
        searchView.setIconifiedByDefault(false);
        boolean z10 = M0.b() == 0;
        String string = z10 ? holder.b().getContext().getString(R.string.search_hint_complete) : holder.b().getContext().getString(R.string.search_your_library);
        kotlin.jvm.internal.l.d(string);
        String string2 = z10 ? holder.b().getContext().getString(R.string.ax_search_view_apple_store_search_content_description) : holder.b().getContext().getString(R.string.ax_search_view_your_library_search_content_description);
        kotlin.jvm.internal.l.d(string2);
        SearchView searchView2 = holder.f4204a;
        if (searchView2 == null) {
            kotlin.jvm.internal.l.m("searchView");
            throw null;
        }
        searchView2.setQueryHint(string);
        holder.b().setVisibility(0);
        holder.b().setContentDescription(string2);
        View view2 = holder.f4206c;
        if (view2 == null) {
            kotlin.jvm.internal.l.m("root");
            throw null;
        }
        view2.setPaddingRelative(view2.getResources().getDimensionPixelSize(R.dimen.endMargin), view2.getPaddingTop(), view2.getResources().getDimensionPixelSize(R.dimen.endMargin), view2.getResources().getDimensionPixelSize(R.dimen.margin_18));
        view2.setBackground(null);
    }
}
