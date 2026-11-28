package p468Wa;

import android.view.View;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.material.search.SearchView;

/* JADX INFO: renamed from: Wa.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ViewOnClickListenerC7433c implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25168a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f25169b;

    public /* synthetic */ ViewOnClickListenerC7433c(Object obj, int i10) {
        this.f25168a = i10;
        this.f25169b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f25169b;
        switch (this.f25168a) {
            case 0:
                ExtensionsKt.m19317w((C7434d) obj);
                break;
            case 1:
                PlaylistFragment.C10894a c10894a = PlaylistFragment.f40088g0;
                ((PlaylistFragment) obj).m15532C1();
                break;
            default:
                int i10 = SearchView.f56408i0;
                ((SearchView) obj).m22459k();
                break;
        }
    }
}
