package p619e9;

import android.view.View;
import android.widget.TextView;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Song;
import com.apple.android.music.utils.C15557f1;
import p041Bj.C0433a;
import p829q8.C22245W2;

/* JADX INFO: renamed from: e9.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C18259a extends C22245W2 {
    @Override // p829q8.C22245W2, p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: a */
    public void mo16523a(int i10, View view, CollectionItemView collectionItemView) {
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
            super.mo16523a(i10, view, collectionItemView);
        }
    }

    @Override // p829q8.C22245W2, p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: i */
    public final void mo24259i(TextView textView, CollectionItemView collectionItemView, boolean z10) {
        if (collectionItemView == null || collectionItemView.getContentType() != 1) {
            super.mo24259i(textView, collectionItemView, z10);
            return;
        }
        textView.setVisibility(0);
        textView.setText(C0433a.m808d((int) ((Song) collectionItemView).getPlaybackDuration(), new StringBuilder()));
    }

    @Override // p829q8.C22245W2, p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: u */
    public final void mo17205u(View view, float f10, float f11, CollectionItemView collectionItemView, int i10) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        int dimension = (int) AppleMusicApplication.C10541a.m15193a().getResources().getDimension(R.dimen.endMargin);
        if (view.getId() == R.id.button_group_play_shuffle && C15557f1.m19406j(AppleMusicApplication.C10541a.m15193a())) {
            view.setPaddingRelative(view.getPaddingStart(), view.getPaddingTop(), dimension, view.getPaddingBottom());
        } else {
            super.mo17205u(view, f10, f11, collectionItemView, i10);
        }
    }

    @Override // p829q8.C22245W2, p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: x */
    public final void mo24260x(View view) {
        if (C15557f1.m19406j(view.getContext())) {
            view.setVisibility(8);
        } else {
            view.setVisibility(0);
        }
    }
}
