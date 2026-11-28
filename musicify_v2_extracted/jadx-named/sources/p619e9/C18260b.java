package p619e9;

import android.view.View;
import android.widget.TextView;
import com.apple.android.music.R;
import com.apple.android.music.model.BasePlaybackItem;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: e9.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18260b extends C18259a {

    /* JADX INFO: renamed from: b */
    public boolean f58700b;

    /* JADX INFO: renamed from: c */
    public boolean f58701c;

    /* JADX INFO: renamed from: d */
    public int f58702d;

    /* JADX INFO: renamed from: e */
    public boolean f58703e = false;

    public C18260b(boolean z10) {
        this.f58700b = z10;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m24261P(CollectionItemView collectionItemView) {
        return !(!this.f58700b || collectionItemView.isDownloaded() || collectionItemView.getContentType() == 26) || (this.f58703e && (collectionItemView instanceof BasePlaybackItem) && ((BasePlaybackItem) collectionItemView).getPlaybackEndpointType() == 2);
    }

    @Override // p619e9.C18259a, p829q8.C22245W2, p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: a */
    public final void mo16523a(int i10, View view, CollectionItemView collectionItemView) {
        if (i10 == 0 && view.getId() != R.id.page_header_divider) {
            view.setVisibility(8);
            return;
        }
        boolean z10 = this.f58701c;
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
            super.mo16523a(i10, view, collectionItemView);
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
            super.mo16523a(i10, view, collectionItemView);
        } else {
            view.setVisibility(0);
        }
    }

    @Override // p829q8.C22245W2, p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: m */
    public final void mo24262m(TextView textView, CollectionItemView collectionItemView) {
        if (!m24261P(collectionItemView)) {
            textView.setTextColor(textView.getContext().getResources().getColor(R.color.system_gray));
            return;
        }
        if (this.f58702d == 0) {
            this.f58702d = (textView.getCurrentTextColor() & 16777215) | 2130706432;
        }
        textView.setTextColor(this.f58702d);
    }

    @Override // p829q8.C22245W2, p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: s */
    public final void mo15909s(TextView textView, CollectionItemView collectionItemView) {
        if (!m24261P(collectionItemView)) {
            textView.setTextColor(textView.getContext().getResources().getColor(R.color.label_color));
            return;
        }
        if (this.f58702d == 0) {
            this.f58702d = (textView.getCurrentTextColor() & 16777215) | 2130706432;
        }
        textView.setTextColor(this.f58702d);
    }
}
