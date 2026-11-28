package com.apple.mediaservices.amskit.webcontainers;

import com.apple.mediaservices.amskit.bindings.AndroidNavigationBar;
import com.apple.mediaservices.amskit.bindings.AndroidViewUtils;
import com.apple.mediaservices.amskit.bindings.IBarButtonItemVector;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import p042bi.E;
import p042bi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u0002\u001a\f\u0010\u0000\u001a\u00020\u0004*\u00020\u0005H\u0000\u001a\f\u0010\u0006\u001a\u00020\u0007*\u00020\u0004H\u0000¨\u0006\b"}, d2 = {"unwrap", "", "Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;", "Lcom/apple/mediaservices/amskit/bindings/IBarButtonItemVector;", "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;", "Lcom/apple/mediaservices/amskit/bindings/INavigationBar;", "nativeWrapper", "Lcom/apple/mediaservices/amskit/bindings/AndroidNavigationBar;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class INavigationBarKt {
    public static final AndroidNavigationBar nativeWrapper(INavigationBar iNavigationBar) {
        kotlin.jvm.internal.l.g(iNavigationBar, "<this>");
        return new INavigationBarWrapper(iNavigationBar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<IBarButtonItem> unwrap(IBarButtonItemVector iBarButtonItemVector) {
        p425ui.i iVarO = p425ui.j.o(iBarButtonItemVector.size());
        ArrayList arrayList = new ArrayList(p.A(iVarO, 10));
        Iterator<Long> it = iVarO.iterator();
        while (((p425ui.h) it).f76989c) {
            com.apple.mediaservices.amskit.bindings.IBarButtonItem iBarButtonItem = iBarButtonItemVector.get(((E) it).a());
            kotlin.jvm.internal.l.f(iBarButtonItem, "get(...)");
            arrayList.add(IBarButtonItemKt.unwrap(iBarButtonItem));
        }
        return arrayList;
    }

    public static final INavigationBar unwrap(com.apple.mediaservices.amskit.bindings.INavigationBar iNavigationBar) {
        kotlin.jvm.internal.l.g(iNavigationBar, "<this>");
        return AndroidViewUtils.INSTANCE.getInternalView(iNavigationBar);
    }
}
