package p059Cf;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.google.android.material.search.SearchBar;
import com.google.android.material.search.SearchView;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.util.WeakHashMap;
import p145Gf.C1679g;
import p153H2.C1884d;
import p278N4.C3820a;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24878W;

/* JADX INFO: renamed from: Cf.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC0636h implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2141a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2142b;

    public /* synthetic */ RunnableC0636h(Object obj, int i10) {
        this.f2141a = i10;
        this.f2142b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f2142b;
        switch (this.f2141a) {
            case 0:
                SideSheetBehavior.C17652d c17652d = (SideSheetBehavior.C17652d) obj;
                c17652d.f56488b = false;
                SideSheetBehavior sideSheetBehavior = c17652d.f56490d;
                C1884d c1884d = sideSheetBehavior.f56479j;
                if (c1884d != null && c1884d.m3152g()) {
                    c17652d.m22479a(c17652d.f56487a);
                } else if (sideSheetBehavior.f56478h == 2) {
                    sideSheetBehavior.m22477y(c17652d.f56487a);
                }
                break;
            case 1:
                ((C1679g) obj).m2810t(true);
                break;
            case 2:
                ((C3820a) obj).m5830n();
                break;
            case 3:
                ((CarouselLayoutManager) obj).m22291n1();
                break;
            default:
                SearchView searchView = (SearchView) obj;
                EditText editText = searchView.f56434k;
                editText.clearFocus();
                SearchBar searchBar = searchView.f56415V;
                if (searchBar != null) {
                    searchBar.requestFocus();
                }
                if (searchView.f56426e0) {
                    WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                    C24878W c24878wM30962c = C24861E.j.m30962c(editText);
                    if (c24878wM30962c != null) {
                        C24878W.a aVar = c24878wM30962c.f84683a;
                        aVar.f84685b.f84733a.mo31050a();
                        aVar.f84684a.hide(0);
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
