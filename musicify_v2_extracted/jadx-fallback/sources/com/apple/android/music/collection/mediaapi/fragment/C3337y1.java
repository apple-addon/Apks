package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.y1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$getPlaylistEditMultiSelectActions$onDeleteTrackFromSession$1$1$1", f = "PlaylistEditFragment.kt", l = {}, m = "invokeSuspend")
public final class C3337y1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment f39333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f39334b;

    public C3337y1(com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r1, int r2, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.fragment.C3337y1> r3) {
            r0 = this;
            r0.f39333a = r1
            r0.f39334b = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.collection.mediaapi.fragment.y1 r2 = new com.apple.android.music.collection.mediaapi.fragment.y1
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r0 = r1.f39333a
            int r1 = r1.f39334b
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.collection.mediaapi.fragment.y1 r0 = (com.apple.android.music.collection.mediaapi.fragment.C3337y1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            r8 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r9)
            java.util.HashMap<java.lang.String, java.lang.String> r9 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r0 = r8.f39333a
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r9 = r0.A1()
            J9.a r9 = r9.getPlaylistSession()
            r1 = 0
            int r8 = r8.f39334b
            if (r9 == 0) goto L1b
            com.apple.android.music.mediaapi.models.MediaEntity r9 = r9.k(r8)
            goto L1c
        L1b:
            r9 = r1
        L1c:
            if (r9 == 0) goto L47
            com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel r2 = r0.y1()
            z0.t0 r2 = r2.getItemPreviewed()
            java.lang.Object r2 = r2.getValue()
            if (r2 != r9) goto L33
            com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel r2 = r0.y1()
            r2.resetPreviewState()
        L33:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.DELETE
            r3 = r1
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.shelfItem
            java.lang.String r4 = r9.getId()
            java.util.ArrayList r5 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.z1(r9, r1, r3)
            r3 = 0
            r6 = 0
            r7 = 364(0x16c, float:5.1E-43)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.C1(r0, r1, r2, r3, r4, r5, r6, r7)
        L47:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r9 = r0.A1()
            r9.removeItemAtIndex(r8)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
