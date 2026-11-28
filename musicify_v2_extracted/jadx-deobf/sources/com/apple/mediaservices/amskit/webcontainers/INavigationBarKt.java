package com.apple.mediaservices.amskit.webcontainers;

import bi.AbstractC10053E;
import bi.C10077p;
import com.apple.mediaservices.amskit.bindings.AndroidNavigationBar;
import com.apple.mediaservices.amskit.bindings.AndroidViewUtils;
import com.apple.mediaservices.amskit.bindings.IBarButtonItemVector;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p902ui.C23537h;
import p902ui.C23538i;
import p902ui.C23539j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u0002\u001a\f\u0010\u0000\u001a\u00020\u0004*\u00020\u0005H\u0000\u001a\f\u0010\u0006\u001a\u00020\u0007*\u00020\u0004H\u0000¨\u0006\b"}, m26487d2 = {"unwrap", "", "Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;", "Lcom/apple/mediaservices/amskit/bindings/IBarButtonItemVector;", "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;", "Lcom/apple/mediaservices/amskit/bindings/INavigationBar;", "nativeWrapper", "Lcom/apple/mediaservices/amskit/bindings/AndroidNavigationBar;", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class INavigationBarKt {
    public static final AndroidNavigationBar nativeWrapper(INavigationBar iNavigationBar) {
        C19981l.m26525g(iNavigationBar, "<this>");
        return new INavigationBarWrapper(iNavigationBar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<IBarButtonItem> unwrap(IBarButtonItemVector iBarButtonItemVector) {
        C23538i c23538iM29867o = C23539j.m29867o(iBarButtonItemVector.size());
        ArrayList arrayList = new ArrayList(C10077p.m14397A(c23538iM29867o, 10));
        Iterator<Long> it = c23538iM29867o.iterator();
        while (((C23537h) it).f78745c) {
            com.apple.mediaservices.amskit.bindings.IBarButtonItem iBarButtonItem = iBarButtonItemVector.get(((AbstractC10053E) it).mo14315a());
            C19981l.m26524f(iBarButtonItem, "get(...)");
            arrayList.add(IBarButtonItemKt.unwrap(iBarButtonItem));
        }
        return arrayList;
    }

    public static final INavigationBar unwrap(com.apple.mediaservices.amskit.bindings.INavigationBar iNavigationBar) {
        C19981l.m26525g(iNavigationBar, "<this>");
        return AndroidViewUtils.INSTANCE.getInternalView(iNavigationBar);
    }
}
