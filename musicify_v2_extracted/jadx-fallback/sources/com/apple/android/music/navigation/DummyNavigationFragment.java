package com.apple.android.music.navigation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class DummyNavigationFragment extends com.apple.android.music.common.BaseActivityFragment {
    public DummyNavigationFragment() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final com.apple.android.music.common.I0.b getCallback() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final androidx.recyclerview.widget.RecyclerView getRecyclerView() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r2, android.view.ViewGroup r3, android.os.Bundle r4) {
            r1 = this;
            super.onCreateView(r2, r3, r4)
            r4 = 2131558920(0x7f0d0208, float:1.874317E38)
            r0 = 0
            android.view.View r2 = r2.inflate(r4, r3, r0)
            r1.setAddMusicMode(r0)
            return r2
    }
}
