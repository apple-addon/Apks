package p204jc;

import A.c;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.G;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.common.I0;
import java.util.HashMap;
import p160h8.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends G.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f61091a = new HashMap();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.G.m
    public final void d(ComponentCallbacksC2867o componentCallbacksC2867o, Bundle bundle) {
        if (componentCallbacksC2867o instanceof b) {
            k((b) componentCallbacksC2867o, bundle);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.G.m
    public final void e(ComponentCallbacksC2867o componentCallbacksC2867o) {
        if (componentCallbacksC2867o instanceof b) {
            i((b) componentCallbacksC2867o);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.G.m
    public final void f(ComponentCallbacksC2867o componentCallbacksC2867o) {
        if (componentCallbacksC2867o instanceof b) {
            k((b) componentCallbacksC2867o, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.G.m
    public final void g(G g10, ComponentCallbacksC2867o componentCallbacksC2867o, View view, Bundle bundle) {
        if (componentCallbacksC2867o instanceof b) {
            i((b) componentCallbacksC2867o);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.G.m
    public final void h(ComponentCallbacksC2867o componentCallbacksC2867o) {
        if (componentCallbacksC2867o instanceof b) {
            k((b) componentCallbacksC2867o, null);
        }
    }

    public final void i(b bVar) {
        if (bVar.getCallback() == null || bVar.getRecyclerView() == null) {
            return;
        }
        for (p160h8.a aVar : bVar.getTitleScrollListenerViewBundles()) {
            int i10 = aVar.f59083b;
            String str = bVar.toString() + "," + aVar.toString();
            if (j(str) != null) {
                I0 i0J = j(str);
                if (i0J != null) {
                    i0J.f();
                }
            } else {
                RecyclerView recyclerView = bVar.getRecyclerView();
                I0 i11 = new I0(bVar.getActivity().findViewById(aVar.f59084c), i10, aVar.f59082a, bVar.getCallback());
                recyclerView.h(i11);
                recyclerView.j(i11);
                View viewFindViewById = recyclerView.findViewById(i10);
                if (viewFindViewById != null) {
                    i11.d(viewFindViewById);
                }
                HashMap map = this.f61091a;
                if (map.containsKey(str)) {
                    throw new RuntimeException("We are mishandling the title scroll view creation process!");
                }
                map.put(str, i11);
            }
        }
    }

    public final I0 j(String str) {
        HashMap map = this.f61091a;
        if (map.containsKey(str)) {
            return (I0) map.get(str);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(b bVar, Bundle bundle) {
        if (bVar.getCallback() != null) {
            for (p160h8.a aVar : bVar.getTitleScrollListenerViewBundles()) {
                int i10 = aVar.f59083b;
                String str = bVar.toString() + "," + aVar.toString();
                if (j(str) != null) {
                    I0 i0J = j(str);
                    if (bundle != null) {
                        String str2 = "BUNDLE_appBarScrollListener" + (i10 + ":" + aVar.f59082a);
                        i0J.getClass();
                        bundle.putFloat(c.d(str2, "_PERCENTAGE"), i0J.f40484j);
                        bundle.putInt(str2 + "_BOTTOM", I0.l.bottom);
                        bundle.putInt(str2 + "_TOP", I0.l.top);
                        Rect rect = i0J.f40480f;
                        bundle.putInt(str2 + "_WINDOW_BOTTOM", rect.bottom);
                        bundle.putInt(str2 + "_WINDOW__TOP", rect.top);
                        int[] iArr = i0J.f40479e;
                        bundle.putInt(str2 + "targetViewCoordinates_0", iArr[0]);
                        bundle.putInt(str2 + "targetViewCoordinates_1", iArr[1]);
                    }
                    if (((ComponentCallbacksC2867o) bVar).isRemoving()) {
                        i0J.f40483i = true;
                        View view = i0J.f40475a;
                        if (view != null) {
                            view.getViewTreeObserver().removeOnGlobalLayoutListener(i0J.f40485k);
                        }
                    }
                    HashMap map = this.f61091a;
                    if (map.containsKey(str)) {
                        map.remove(str);
                    }
                }
            }
        }
    }

    @Override // androidx.fragment.app.G.m
    public final void a(ComponentCallbacksC2867o componentCallbacksC2867o) {
    }

    @Override // androidx.fragment.app.G.m
    public final void b(ComponentCallbacksC2867o componentCallbacksC2867o) {
    }

    @Override // androidx.fragment.app.G.m
    public final void c(ComponentCallbacksC2867o componentCallbacksC2867o) {
    }
}
