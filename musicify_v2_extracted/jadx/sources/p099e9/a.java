package p099e9;

import android.view.View;
import android.widget.TextView;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Song;
import com.apple.android.music.utils.f1;
import p338q8.W2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class a extends W2 {
    @Override // p338q8.W2, p338q8.InterfaceC6171w0
    public void a(int i10, View view, CollectionItemView collectionItemView) {
        if (view.getId() == R.id.header_section_divider) {
            if (i10 == 1 || i10 == 2) {
                view.setVisibility(8);
                return;
            } else {
                view.setVisibility(0);
                return;
            }
        }
        if (view.getId() == R.id.divider) {
            if (i10 == 1) {
                view.setVisibility(8);
                return;
            } else {
                view.setVisibility(0);
                return;
            }
        }
        if (collectionItemView != null && collectionItemView.getContentType() == 6) {
            view.setVisibility(8);
        } else if (collectionItemView != null) {
            super.a(i10, view, collectionItemView);
        }
    }

    @Override // p338q8.W2, p338q8.InterfaceC6171w0
    public final void i(TextView textView, CollectionItemView collectionItemView, boolean z10) {
        if (collectionItemView == null || collectionItemView.getContentType() != 1) {
            super.i(textView, collectionItemView, z10);
            return;
        }
        textView.setVisibility(0);
        textView.setText(Bj.a.d((int) ((Song) collectionItemView).getPlaybackDuration(), new StringBuilder()));
    }

    @Override // p338q8.W2, p338q8.InterfaceC6171w0
    public final void u(View view, float f10, float f11, CollectionItemView collectionItemView, int i10) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        int dimension = (int) AppleMusicApplication.a.a().getResources().getDimension(R.dimen.endMargin);
        if (view.getId() == R.id.button_group_play_shuffle && f1.j(AppleMusicApplication.a.a())) {
            view.setPaddingRelative(view.getPaddingStart(), view.getPaddingTop(), dimension, view.getPaddingBottom());
        } else {
            super.u(view, f10, f11, collectionItemView, i10);
        }
    }

    @Override // p338q8.W2, p338q8.InterfaceC6171w0
    public final void x(View view) {
        if (f1.j(view.getContext())) {
            view.setVisibility(8);
        } else {
            view.setVisibility(0);
        }
    }
}
