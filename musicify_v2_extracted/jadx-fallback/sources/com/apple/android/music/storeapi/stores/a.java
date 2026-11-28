package com.apple.android.music.storeapi.stores;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f50593b;

    public /* synthetic */ a(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f50592a = r2
            r0.f50593b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f50592a
            switch(r0) {
                case 0: goto L20;
                default: goto L5;
            }
        L5:
            java.lang.Integer r2 = (java.lang.Integer) r2
            r2.intValue()
            java.util.List r3 = (java.util.List) r3
            java.lang.String r0 = "entitiesInShelf"
            kotlin.jvm.internal.l.g(r3, r0)
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.Object r1 = r1.f50593b
            oi.q r1 = (p308oi.q) r1
            r1.invoke(r2, r3, r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L20:
            com.apple.android.music.storeapi.model.Bag r2 = (com.apple.android.music.storeapi.model.Bag) r2
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Object r1 = r1.f50593b
            com.apple.android.music.storeapi.stores.ConfigurationStore r1 = (com.apple.android.music.storeapi.stores.ConfigurationStore) r1
            kotlin.Unit r1 = com.apple.android.music.storeapi.stores.ConfigurationStore.b(r1, r2, r3)
            return r1
    }
}
