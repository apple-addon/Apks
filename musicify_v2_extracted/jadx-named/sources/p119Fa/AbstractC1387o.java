package p119Fa;

import android.view.View;
import android.widget.ImageButton;
import androidx.appcompat.widget.SearchView;
import com.airbnb.epoxy.AbstractC10382D;
import com.airbnb.epoxy.AbstractC10467u;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.mediaapi.models.Album;
import kotlin.jvm.internal.C19981l;
import p712ja.C19390M0;

/* JADX INFO: renamed from: Fa.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1387o extends AbstractC10382D<a> {

    /* JADX INFO: renamed from: k */
    public Album f4221k;

    /* JADX INFO: renamed from: l */
    public boolean f4222l;

    /* JADX INFO: renamed from: Fa.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends AbstractC10467u {

        /* JADX INFO: renamed from: a */
        public SearchView f4223a;

        /* JADX INFO: renamed from: b */
        public CustomTextView f4224b;

        /* JADX INFO: renamed from: c */
        public View f4225c;

        public a() {
            throw null;
        }

        @Override // com.airbnb.epoxy.AbstractC10467u
        /* JADX INFO: renamed from: a */
        public final void mo2335a(View itemView) {
            C19981l.m26525g(itemView, "itemView");
            SearchView searchView = (SearchView) itemView.findViewById(R.id.searchview);
            C19981l.m26525g(searchView, "<set-?>");
            this.f4223a = searchView;
            C19981l.m26525g((ImageButton) itemView.findViewById(R.id.btn_back), "<set-?>");
            CustomTextView customTextView = (CustomTextView) itemView.findViewById(R.id.dummyView);
            C19981l.m26525g(customTextView, "<set-?>");
            this.f4224b = customTextView;
            this.f4225c = itemView;
        }

        /* JADX INFO: renamed from: b */
        public final CustomTextView m2388b() {
            CustomTextView customTextView = this.f4224b;
            if (customTextView != null) {
                return customTextView;
            }
            C19981l.m26531m("dummyView");
            throw null;
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public final void mo2334i(a holder) {
        C19981l.m26525g(holder, "holder");
        View view = holder.f4225c;
        if (view == null) {
            C19981l.m26531m("root");
            throw null;
        }
        view.setVisibility(((C1388p) this).f4222l ? 0 : 4);
        SearchView searchView = holder.f4223a;
        if (searchView == null) {
            C19981l.m26531m("searchView");
            throw null;
        }
        searchView.setIconifiedByDefault(false);
        boolean z10 = C19390M0.m25704b() == 0;
        String string = z10 ? holder.m2388b().getContext().getString(R.string.search_hint_complete) : holder.m2388b().getContext().getString(R.string.search_your_library);
        C19981l.m26522d(string);
        String string2 = z10 ? holder.m2388b().getContext().getString(R.string.ax_search_view_apple_store_search_content_description) : holder.m2388b().getContext().getString(R.string.ax_search_view_your_library_search_content_description);
        C19981l.m26522d(string2);
        SearchView searchView2 = holder.f4223a;
        if (searchView2 == null) {
            C19981l.m26531m("searchView");
            throw null;
        }
        searchView2.setQueryHint(string);
        holder.m2388b().setVisibility(0);
        holder.m2388b().setContentDescription(string2);
        View view2 = holder.f4225c;
        if (view2 == null) {
            C19981l.m26531m("root");
            throw null;
        }
        view2.setPaddingRelative(view2.getResources().getDimensionPixelSize(R.dimen.endMargin), view2.getPaddingTop(), view2.getResources().getDimensionPixelSize(R.dimen.endMargin), view2.getResources().getDimensionPixelSize(R.dimen.margin_18));
        view2.setBackground(null);
    }
}
