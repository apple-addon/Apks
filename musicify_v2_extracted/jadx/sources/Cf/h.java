package Cf;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.google.android.material.search.SearchBar;
import com.google.android.material.search.SearchView;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.util.WeakHashMap;
import p468x2.E;
import p468x2.Q;
import p468x2.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2145b;

    public /* synthetic */ h(Object obj, int i10) {
        this.f2144a = i10;
        this.f2145b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f2145b;
        switch (this.f2144a) {
            case 0:
                SideSheetBehavior.d dVar = (SideSheetBehavior.d) obj;
                dVar.f55023b = false;
                SideSheetBehavior sideSheetBehavior = dVar.f55025d;
                H2.d dVar2 = sideSheetBehavior.f55015j;
                if (dVar2 != null && dVar2.g()) {
                    dVar.a(dVar.f55022a);
                } else if (sideSheetBehavior.f55014h == 2) {
                    sideSheetBehavior.y(dVar.f55022a);
                }
                break;
            case 1:
                ((Gf.g) obj).t(true);
                break;
            case 2:
                ((N4.a) obj).n();
                break;
            case 3:
                ((CarouselLayoutManager) obj).n1();
                break;
            default:
                SearchView searchView = (SearchView) obj;
                EditText editText = searchView.f54972k;
                editText.clearFocus();
                SearchBar searchBar = searchView.f54953V;
                if (searchBar != null) {
                    searchBar.requestFocus();
                }
                if (searchView.f54964e0) {
                    WeakHashMap<View, Q> weakHashMap = E.f82782a;
                    W wC = E.j.c(editText);
                    if (wC != null) {
                        W.a aVar = wC.f82834a;
                        aVar.f82836b.f82884a.a();
                        aVar.f82835a.hide(0);
                    }
                }
                InputMethodManager inputMethodManager = (InputMethodManager) editText.getContext().getSystemService(InputMethodManager.class);
                if (inputMethodManager != null) {
                    inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
                }
                break;
        }
    }
}
