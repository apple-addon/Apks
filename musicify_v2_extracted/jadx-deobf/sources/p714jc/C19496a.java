package p714jc;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.common.C11507I0;
import java.util.HashMap;
import p000A.C0002c;
import p669h8.C18884a;
import p669h8.InterfaceC18885b;

/* JADX INFO: renamed from: jc.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C19496a extends AbstractC8989G.m {

    /* JADX INFO: renamed from: a */
    public final HashMap f62680a = new HashMap();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.AbstractC8989G.m
    /* JADX INFO: renamed from: d */
    public final void mo12225d(ComponentCallbacksC9028o componentCallbacksC9028o, Bundle bundle) {
        if (componentCallbacksC9028o instanceof InterfaceC18885b) {
            m25855k((InterfaceC18885b) componentCallbacksC9028o, bundle);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.AbstractC8989G.m
    /* JADX INFO: renamed from: e */
    public final void mo7031e(ComponentCallbacksC9028o componentCallbacksC9028o) {
        if (componentCallbacksC9028o instanceof InterfaceC18885b) {
            m25853i((InterfaceC18885b) componentCallbacksC9028o);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.AbstractC8989G.m
    /* JADX INFO: renamed from: f */
    public final void mo12226f(ComponentCallbacksC9028o componentCallbacksC9028o) {
        if (componentCallbacksC9028o instanceof InterfaceC18885b) {
            m25855k((InterfaceC18885b) componentCallbacksC9028o, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.AbstractC8989G.m
    /* JADX INFO: renamed from: g */
    public final void mo214g(AbstractC8989G abstractC8989G, ComponentCallbacksC9028o componentCallbacksC9028o, View view, Bundle bundle) {
        if (componentCallbacksC9028o instanceof InterfaceC18885b) {
            m25853i((InterfaceC18885b) componentCallbacksC9028o);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.AbstractC8989G.m
    /* JADX INFO: renamed from: h */
    public final void mo12227h(ComponentCallbacksC9028o componentCallbacksC9028o) {
        if (componentCallbacksC9028o instanceof InterfaceC18885b) {
            m25855k((InterfaceC18885b) componentCallbacksC9028o, null);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m25853i(InterfaceC18885b interfaceC18885b) {
        if (interfaceC18885b.getCallback() == null || interfaceC18885b.getRecyclerView() == null) {
            return;
        }
        for (C18884a c18884a : interfaceC18885b.getTitleScrollListenerViewBundles()) {
            int i10 = c18884a.f60643b;
            String str = interfaceC18885b.toString() + "," + c18884a.toString();
            if (m25854j(str) != null) {
                C11507I0 c11507i0M25854j = m25854j(str);
                if (c11507i0M25854j != null) {
                    c11507i0M25854j.m15784f();
                }
            } else {
                RecyclerView recyclerView = interfaceC18885b.getRecyclerView();
                C11507I0 c11507i0 = new C11507I0(interfaceC18885b.getActivity().findViewById(c18884a.f60644c), i10, c18884a.f60642a, interfaceC18885b.getCallback());
                recyclerView.m13474h(c11507i0);
                recyclerView.m13478j(c11507i0);
                View viewFindViewById = recyclerView.findViewById(i10);
                if (viewFindViewById != null) {
                    c11507i0.mo507d(viewFindViewById);
                }
                HashMap map = this.f62680a;
                if (map.containsKey(str)) {
                    throw new RuntimeException("We are mishandling the title scroll view creation process!");
                }
                map.put(str, c11507i0);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final C11507I0 m25854j(String str) {
        HashMap map = this.f62680a;
        if (map.containsKey(str)) {
            return (C11507I0) map.get(str);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    public final void m25855k(InterfaceC18885b interfaceC18885b, Bundle bundle) {
        if (interfaceC18885b.getCallback() != null) {
            for (C18884a c18884a : interfaceC18885b.getTitleScrollListenerViewBundles()) {
                int i10 = c18884a.f60643b;
                String str = interfaceC18885b.toString() + "," + c18884a.toString();
                if (m25854j(str) != null) {
                    C11507I0 c11507i0M25854j = m25854j(str);
                    if (bundle != null) {
                        String str2 = "BUNDLE_appBarScrollListener" + (i10 + ":" + c18884a.f60642a);
                        c11507i0M25854j.getClass();
                        bundle.putFloat(C0002c.m10d(str2, "_PERCENTAGE"), c11507i0M25854j.f41670j);
                        bundle.putInt(str2 + "_BOTTOM", C11507I0.f41660l.bottom);
                        bundle.putInt(str2 + "_TOP", C11507I0.f41660l.top);
                        Rect rect = c11507i0M25854j.f41666f;
                        bundle.putInt(str2 + "_WINDOW_BOTTOM", rect.bottom);
                        bundle.putInt(str2 + "_WINDOW__TOP", rect.top);
                        int[] iArr = c11507i0M25854j.f41665e;
                        bundle.putInt(str2 + "targetViewCoordinates_0", iArr[0]);
                        bundle.putInt(str2 + "targetViewCoordinates_1", iArr[1]);
                    }
                    if (((ComponentCallbacksC9028o) interfaceC18885b).isRemoving()) {
                        c11507i0M25854j.f41669i = true;
                        View view = c11507i0M25854j.f41661a;
                        if (view != null) {
                            view.getViewTreeObserver().removeOnGlobalLayoutListener(c11507i0M25854j.f41671k);
                        }
                    }
                    HashMap map = this.f62680a;
                    if (map.containsKey(str)) {
                        map.remove(str);
                    }
                }
            }
        }
    }

    @Override // androidx.fragment.app.AbstractC8989G.m
    /* JADX INFO: renamed from: a */
    public final void mo12222a(ComponentCallbacksC9028o componentCallbacksC9028o) {
    }

    @Override // androidx.fragment.app.AbstractC8989G.m
    /* JADX INFO: renamed from: b */
    public final void mo12223b(ComponentCallbacksC9028o componentCallbacksC9028o) {
    }

    @Override // androidx.fragment.app.AbstractC8989G.m
    /* JADX INFO: renamed from: c */
    public final void mo12224c(ComponentCallbacksC9028o componentCallbacksC9028o) {
    }
}
