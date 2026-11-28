package p360R3;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.media3.exoplayer.drm.C9203b;
import com.google.android.material.search.SearchView;
import java.util.WeakHashMap;
import p047C3.C0550x;
import p609e.DialogC18202m;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24878W;

/* JADX INFO: renamed from: R3.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC4960D implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f16705a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f16706b;

    public /* synthetic */ RunnableC4960D(Object obj, int i10) {
        this.f16705a = i10;
        this.f16706b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f16706b;
        switch (this.f16705a) {
            case 0:
                C4962F c4962f = (C4962F) obj;
                if (!c4962f.f16751t0) {
                    InterfaceC4998u.a aVar = c4962f.f16715U;
                    aVar.getClass();
                    aVar.mo5359c(c4962f);
                }
                break;
            case 1:
                StringBuilder sb2 = new StringBuilder("release() isReleased: ");
                C9203b.d dVar = (C9203b.d) obj;
                sb2.append(dVar.f32382c);
                C0550x.m1057b(sb2.toString());
                if (!dVar.f32382c) {
                    if (dVar.f32381b != null) {
                        C0550x.m1057b("release() releasing session...");
                        dVar.f32381b.mo12962d(dVar.f32380a);
                    }
                    C9203b.this.f32367n.remove(dVar);
                    dVar.f32382c = true;
                    break;
                }
                break;
            case 2:
                DialogC18202m.m24219a((DialogC18202m) obj);
                break;
            default:
                SearchView searchView = (SearchView) obj;
                EditText editText = searchView.f56434k;
                if (editText.requestFocus()) {
                    editText.sendAccessibilityEvent(8);
                }
                if (searchView.f56426e0) {
                    WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                    C24878W c24878wM30962c = C24861E.j.m30962c(editText);
                    if (c24878wM30962c != null) {
                        C24878W.a aVar2 = c24878wM30962c.f84683a;
                        aVar2.f84685b.f84733a.mo31051b();
                        aVar2.f84684a.show(0);
                    }
                }
                ((InputMethodManager) editText.getContext().getSystemService(InputMethodManager.class)).showSoftInput(editText, 1);
                break;
        }
    }
}
