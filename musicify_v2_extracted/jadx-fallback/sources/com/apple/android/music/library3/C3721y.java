package com.apple.android.music.library3;

/* JADX INFO: renamed from: com.apple.android.music.library3.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.library3.LibraryComposeContentFragment$observeLibraryContent$2$1$2", f = "LibraryComposeContentFragment.kt", l = {1989}, m = "invokeSuspend")
public final class C3721y extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f44812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library3.LibraryComposeContentFragment f44813b;

    public C3721y(com.apple.android.music.library3.LibraryComposeContentFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.library3.C3721y> r2) {
            r0 = this;
            r0.f44813b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.library3.y r1 = new com.apple.android.music.library3.y
            com.apple.android.music.library3.LibraryComposeContentFragment r0 = r0.f44813b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.library3.y r0 = (com.apple.android.music.library3.C3721y) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f44812a
            r2 = 1
            com.apple.android.music.library3.LibraryComposeContentFragment r3 = r6.f44813b
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            p020ai.r.b(r7)
            goto L58
        Lf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L17:
            p020ai.r.b(r7)
            android.content.Context r7 = r3.getContext()
            if (r7 == 0) goto L65
            boolean r7 = r3.isAdded()
            if (r7 == 0) goto L65
            com.apple.android.music.library2.LibraryViewModel r7 = r3.getLibraryViewModel()
            com.apple.android.music.library3.G r1 = new com.apple.android.music.library3.G
            r4 = 14
            r5 = 0
            r1.<init>(r5, r4)
            r7.notifyLibraryLoaderDataChanged(r1)
            com.apple.android.music.library2.LibraryViewModel r7 = r3.getLibraryViewModel()
            androidx.lifecycle.H r7 = r7.getRecentItemsLiveResult()
            java.lang.Object r7 = r7.getValue()
            java.util.List r7 = (java.util.List) r7
            if (r7 == 0) goto L65
            boolean r7 = r7.isEmpty()
            if (r7 != r2) goto L65
            com.apple.android.music.library2.LibraryViewModel r7 = r3.getLibraryViewModel()
            r6.f44812a = r2
            java.lang.Object r7 = r7.isLibraryEmpty(r6)
            if (r7 != r0) goto L58
            return r0
        L58:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            if (r6 != 0) goto L65
            com.apple.android.medialibrary.results.SVMediaError$a r6 = com.apple.android.medialibrary.results.SVMediaError.a.Unknown
            r3.a1(r6)
        L65:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
