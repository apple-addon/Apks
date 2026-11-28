package p786o1;

import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import p195J3.C2497f;
import p295O1.C4290d;
import p649g1.C18623c;

/* JADX INFO: renamed from: o1.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20964I {

    /* JADX INFO: renamed from: a */
    public static final C4290d f68197a = C18623c.m24747b();

    /* JADX INFO: renamed from: a */
    public static final InterfaceC21021q0 m27619a(C20956E c20956e) {
        ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = c20956e.f68137L;
        if (viewTreeObserverOnGlobalLayoutListenerC8824a != null) {
            return viewTreeObserverOnGlobalLayoutListenerC8824a;
        }
        throw C2497f.m3983a("LayoutNode should be attached to an owner");
    }
}
