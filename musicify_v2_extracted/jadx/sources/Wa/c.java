package Wa;

import android.view.View;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.material.search.SearchView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f24835b;

    public /* synthetic */ c(Object obj, int i10) {
        this.f24834a = i10;
        this.f24835b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f24835b;
        switch (this.f24834a) {
            case 0:
                ExtensionsKt.w((d) obj);
                break;
            case 1:
                PlaylistFragment.a aVar = PlaylistFragment.f38916g0;
                ((PlaylistFragment) obj).C1();
                break;
            default:
                int i10 = SearchView.f54946i0;
                ((SearchView) obj).k();
                break;
        }
    }
}
