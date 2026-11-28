package com.apple.android.music.library3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class P implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f44497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.io.Serializable f44498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f44499d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f44500e;

    public /* synthetic */ P(com.apple.android.music.library.model.LibraryState r2, com.apple.android.music.library.model.LibrarySections r3, p308oi.a r4, p506z0.InterfaceC7000t0 r5) {
            r1 = this;
            r0 = 0
            r1.f44496a = r0
            r1.<init>()
            r1.f44498c = r2
            r1.f44499d = r3
            r1.f44497b = r4
            r1.f44500e = r5
            return
    }

    public /* synthetic */ P(p308oi.a r2, com.apple.android.music.model.CollectionItemView r3, android.content.Context r4, android.view.View r5) {
            r1 = this;
            r0 = 1
            r1.f44496a = r0
            r1.<init>()
            r1.f44497b = r2
            r1.f44498c = r3
            r1.f44499d = r4
            r1.f44500e = r5
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            int r0 = r3.f44496a
            switch(r0) {
                case 0: goto L23;
                default: goto L5;
            }
        L5:
            oi.a r0 = r3.f44497b
            r0.invoke()
            java.io.Serializable r0 = r3.f44498c
            com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
            if (r0 == 0) goto L20
            com.apple.android.music.common.actionsheet.e r1 = new com.apple.android.music.common.actionsheet.e
            java.lang.Object r2 = r3.f44499d
            android.content.Context r2 = (android.content.Context) r2
            r1.<init>(r2, r0)
            java.lang.Object r3 = r3.f44500e
            android.view.View r3 = (android.view.View) r3
            r1.x(r3, r0)
        L20:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L23:
            com.apple.android.music.library.model.LibraryState r0 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            java.io.Serializable r1 = r3.f44498c
            com.apple.android.music.library.model.LibraryState r1 = (com.apple.android.music.library.model.LibraryState) r1
            if (r1 != r0) goto L54
            java.lang.Object r0 = r3.f44500e
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r1 = r1 ^ 1
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            java.lang.Object r3 = r3.f44499d
            com.apple.android.music.library.model.LibrarySections r3 = (com.apple.android.music.library.model.LibrarySections) r3
            r3.setEnabled(r0)
            goto L59
        L54:
            oi.a r3 = r3.f44497b
            r3.invoke()
        L59:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
