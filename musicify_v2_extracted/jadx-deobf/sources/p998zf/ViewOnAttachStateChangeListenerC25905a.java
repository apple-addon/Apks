package p998zf;

import android.view.View;
import com.google.android.material.search.SearchBar;
import p965y2.AccessibilityManagerTouchExplorationStateChangeListenerC25276e;

/* JADX INFO: renamed from: zf.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ViewOnAttachStateChangeListenerC25905a implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SearchBar f89457a;

    public ViewOnAttachStateChangeListenerC25905a(SearchBar searchBar) {
        this.f89457a = searchBar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        SearchBar searchBar = this.f89457a;
        searchBar.f56403M0.addTouchExplorationStateChangeListener(new AccessibilityManagerTouchExplorationStateChangeListenerC25276e(searchBar.f56404N0));
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        SearchBar searchBar = this.f89457a;
        searchBar.f56403M0.removeTouchExplorationStateChangeListener(new AccessibilityManagerTouchExplorationStateChangeListenerC25276e(searchBar.f56404N0));
    }
}
