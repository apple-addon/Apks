package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\u0019\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002*\u0002H\u0001¢\u0006\u0002\u0010\u0003\u001a$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0002¨\u0006\f"}, d2 = {"linkContentItems", "T", "Lcom/apple/android/music/model/PageModuleResponse;", "(Lcom/apple/android/music/model/PageModuleResponse;)Lcom/apple/android/music/model/PageModuleResponse;", "linkItems", "", "module", "Lcom/apple/android/music/model/PageModule;", "items", "", "", "Lcom/apple/android/music/model/CollectionItemView;", "SV_DataModel_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PageModuleResponseLinkerKt {
    public static final <T extends com.apple.android.music.model.PageModuleResponse> T linkContentItems(T r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.model.PageModule r0 = r2.getRootPageModule()
            if (r0 != 0) goto Lc
            goto L12
        Lc:
            java.util.Map r1 = r2.getContentItems()
            if (r1 != 0) goto L13
        L12:
            return r2
        L13:
            linkItems(r0, r1)
            return r2
    }

    private static final void linkItems(com.apple.android.music.model.PageModule r3, java.util.Map<java.lang.String, ? extends com.apple.android.music.model.CollectionItemView> r4) {
            java.util.List r0 = r3.getContentIds()
            kotlin.jvm.internal.l.d(r0)
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L38
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r0.size()
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L1d:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L35
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r2 = r4.get(r2)
            com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
            if (r2 == 0) goto L1d
            r1.add(r2)
            goto L1d
        L35:
            r3.setContentItems(r1)
        L38:
            java.util.List r3 = r3.getChildren()
            java.util.Iterator r3 = r3.iterator()
        L40:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L53
            java.lang.Object r0 = r3.next()
            com.apple.android.music.model.PageModule r0 = (com.apple.android.music.model.PageModule) r0
            kotlin.jvm.internal.l.d(r0)
            linkItems(r0, r4)
            goto L40
        L53:
            return
    }
}
