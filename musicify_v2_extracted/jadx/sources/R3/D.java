package R3;

import C3.C1005x;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.google.android.material.search.SearchView;
import java.util.WeakHashMap;
import p468x2.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class D implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16504b;

    public /* synthetic */ D(Object obj, int i10) {
        this.f16503a = i10;
        this.f16504b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f16504b;
        switch (this.f16503a) {
            case 0:
                F f10 = (F) obj;
                if (!f10.f16548t0) {
                    InterfaceC1870u.a aVar = f10.f16513U;
                    aVar.getClass();
                    aVar.c(f10);
                }
                break;
            case 1:
                StringBuilder sb2 = new StringBuilder("release() isReleased: ");
                androidx.media3.exoplayer.drm.b.d dVar = (androidx.media3.exoplayer.drm.b.d) obj;
                sb2.append(dVar.f31906c);
                C1005x.b(sb2.toString());
                if (!dVar.f31906c) {
                    if (dVar.f31905b != null) {
                        C1005x.b("release() releasing session...");
                        dVar.f31905b.d(dVar.f31904a);
                    }
                    androidx.media3.exoplayer.drm.b.this.f31892n.remove(dVar);
                    dVar.f31906c = true;
                    break;
                }
                break;
            case 2:
                p089e.m.a((p089e.m) obj);
                break;
            default:
                SearchView searchView = (SearchView) obj;
                EditText editText = searchView.f54972k;
                if (editText.requestFocus()) {
                    editText.sendAccessibilityEvent(8);
                }
                if (searchView.f54964e0) {
                    WeakHashMap<View, p468x2.Q> weakHashMap = p468x2.E.f82782a;
                    W wC = x2.E.j.c(editText);
                    if (wC != null) {
                        W.a aVar2 = wC.f82834a;
                        aVar2.f82836b.f82884a.b();
                        aVar2.f82835a.show(0);
                    }
                }
                ((InputMethodManager) editText.getContext().getSystemService(InputMethodManager.class)).showSoftInput(editText, 1);
                break;
        }
    }
}
