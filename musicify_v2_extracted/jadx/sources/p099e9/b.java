package p099e9;

import android.view.View;
import android.widget.TextView;
import com.apple.android.music.R;
import com.apple.android.music.model.BasePlaybackItem;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f57185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f57186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f57187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f57188e = false;

    public b(boolean z10) {
        this.f57185b = z10;
    }

    public final boolean P(CollectionItemView collectionItemView) {
        return !(!this.f57185b || collectionItemView.isDownloaded() || collectionItemView.getContentType() == 26) || (this.f57188e && (collectionItemView instanceof BasePlaybackItem) && ((BasePlaybackItem) collectionItemView).getPlaybackEndpointType() == 2);
    }

    @Override // p099e9.a, p338q8.W2, p338q8.InterfaceC6171w0
    public final void a(int i10, View view, CollectionItemView collectionItemView) {
        if (i10 == 0 && view.getId() != R.id.page_header_divider) {
            view.setVisibility(8);
            return;
        }
        boolean z10 = this.f57186c;
        if (z10 && i10 == 1) {
            if (view.getId() == R.id.divider) {
                view.setVisibility(8);
                return;
            } else {
                if (view.getId() == R.id.top_divider_optional) {
                    view.setVisibility(0);
                    return;
                }
                return;
            }
        }
        if (z10 && i10 == 3) {
            if (view.getId() == R.id.divider) {
                view.setVisibility(8);
                return;
            } else {
                if (view.getId() == R.id.top_divider_optional) {
                    view.setVisibility(0);
                    return;
                }
                return;
            }
        }
        if (collectionItemView == null) {
            super.a(i10, view, collectionItemView);
            return;
        }
        if (collectionItemView.getContentType() == 17 && view.getId() == R.id.top_divider_optional) {
            if ("recent_playlist_header".equals(collectionItemView.getLabel())) {
                view.setVisibility(0);
                return;
            } else {
                view.setVisibility(8);
                return;
            }
        }
        if (collectionItemView.getContentType() == 17 || view.getVisibility() == 0) {
            super.a(i10, view, collectionItemView);
        } else {
            view.setVisibility(0);
        }
    }

    @Override // p338q8.W2, p338q8.InterfaceC6171w0
    public final void m(TextView textView, CollectionItemView collectionItemView) {
        if (!P(collectionItemView)) {
            textView.setTextColor(textView.getContext().getResources().getColor(R.color.system_gray));
            return;
        }
        if (this.f57187d == 0) {
            this.f57187d = (textView.getCurrentTextColor() & 16777215) | 2130706432;
        }
        textView.setTextColor(this.f57187d);
    }

    @Override // p338q8.W2, p338q8.InterfaceC6171w0
    public final void s(TextView textView, CollectionItemView collectionItemView) {
        if (!P(collectionItemView)) {
            textView.setTextColor(textView.getContext().getResources().getColor(R.color.label_color));
            return;
        }
        if (this.f57187d == 0) {
            this.f57187d = (textView.getCurrentTextColor() & 16777215) | 2130706432;
        }
        textView.setTextColor(this.f57187d);
    }
}
