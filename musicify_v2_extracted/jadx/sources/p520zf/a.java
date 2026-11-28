package p520zf;

import android.view.View;
import com.google.android.material.search.SearchBar;
import p488y2.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SearchBar f87506a;

    public a(SearchBar searchBar) {
        this.f87506a = searchBar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        SearchBar searchBar = this.f87506a;
        searchBar.f54941M0.addTouchExplorationStateChangeListener(new e(searchBar.f54942N0));
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        SearchBar searchBar = this.f87506a;
        searchBar.f54941M0.removeTouchExplorationStateChangeListener(new e(searchBar.f54942N0));
    }
}
