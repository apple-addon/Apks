package Sb;

/* JADX INFO: renamed from: Sb.o5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.component.TrackActionButtonStateHolder$registerLibraryEvents$1", f = "TrackActionButtonStateHolder.kt", l = {819}, m = "invokeSuspend")
public final class C2256o5 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f20365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Sb.C2214i5 f20366c;

    /* JADX INFO: renamed from: Sb.o5$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Nj.G f20367a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Sb.C2214i5 f20368b;

        public a(Nj.G r1, Sb.C2214i5 r2) {
                r0 = this;
                r0.<init>()
                r0.f20367a = r1
                r0.f20368b = r2
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                r4 = this;
                P9.d r5 = (P9.d) r5
                Nj.G r6 = r4.f20367a
                boolean r6 = Nj.H.g(r6)
                if (r6 != 0) goto Ld
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
            Ld:
                Sb.i5 r4 = r4.f20368b
                java.lang.Object r5 = r5.f15331b
                java.util.Set<t8.d> r6 = Sb.C2214i5.f20215o
                r4.getClass()
                boolean r6 = r5 instanceof com.apple.android.music.medialibrary.actions.AddToLibraryMLAction.AddToLibraryStartMLEvent
                r0 = 4
                r1 = 1
                if (r6 == 0) goto L29
                E9.b r5 = (E9.b) r5
                boolean r5 = r4.h(r5)
                if (r5 == 0) goto L1d1
                r4.l(r0, r1)
                goto L1d1
            L29:
                boolean r6 = r5 instanceof com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent
                r2 = 0
                if (r6 == 0) goto L4d
                E9.b r5 = (E9.b) r5
                boolean r5 = r4.h(r5)
                if (r5 == 0) goto L1d1
                com.apple.android.music.mediaapi.models.MediaEntity r5 = r4.f()
                if (r5 == 0) goto L45
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r5.getLibraryAttributes()
                if (r5 == 0) goto L45
                r5.setInMyLibrary(r1)
            L45:
                r4.l(r1, r2)
                r4.n(r1)
                goto L1d1
            L4d:
                boolean r6 = r5 instanceof com.apple.android.music.medialibrary.events.AddToLibraryFailedMLEvent
                if (r6 == 0) goto L66
                E9.b r5 = (E9.b) r5
                boolean r5 = r4.h(r5)
                if (r5 == 0) goto L1d1
                com.apple.android.music.mediaapi.models.MediaEntity r5 = r4.f()
                if (r5 != 0) goto L61
                goto L1d1
            L61:
                r4.d(r5)
                goto L1d1
            L66:
                boolean r6 = r5 instanceof com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction.RemoveFromLibraryStartMLEvent
                r3 = 0
                if (r6 == 0) goto L85
                E9.b r5 = (E9.b) r5
                boolean r6 = r4.h(r5)
                if (r6 != 0) goto L79
                boolean r5 = r4.g(r5)
                if (r5 == 0) goto L1d1
            L79:
                Nj.J0 r5 = r4.l
                if (r5 == 0) goto L80
                r5.a(r3)
            L80:
                r4.l(r0, r1)
                goto L1d1
            L85:
                boolean r6 = r5 instanceof com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent
                if (r6 == 0) goto L113
                E9.b r5 = (E9.b) r5
                boolean r6 = r4.h(r5)
                if (r6 != 0) goto L97
                boolean r5 = r4.g(r5)
                if (r5 == 0) goto L1d1
            L97:
                Nj.J0 r5 = r4.l
                if (r5 == 0) goto L9e
                r5.a(r3)
            L9e:
                com.apple.android.music.mediaapi.models.MediaEntity r5 = r4.f()
                if (r5 == 0) goto Lad
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r5.getLibraryAttributes()
                if (r5 == 0) goto Lad
                r5.setInMyLibrary(r2)
            Lad:
                com.apple.android.music.mediaapi.models.MediaEntity r5 = r4.f()
                if (r5 == 0) goto Lbc
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r5.getLibraryAttributes()
                if (r5 == 0) goto Lbc
                r5.setDownloaded(r2)
            Lbc:
                com.apple.android.music.mediaapi.models.MediaEntity r5 = r4.f()
                boolean r5 = r5 instanceof com.apple.android.music.mediaapi.models.Playlist
                if (r5 == 0) goto Ld7
                com.apple.android.music.mediaapi.models.MediaEntity r5 = r4.f()
                if (r5 == 0) goto Ld7
                com.apple.android.music.mediaapi.models.internals.Attributes r5 = r5.getAttributes()
                if (r5 == 0) goto Ld7
                java.lang.Integer r6 = java.lang.Integer.valueOf(r2)
                r5.setPlaylistItemsDownloadedCount(r6)
            Ld7:
                com.apple.android.music.mediaapi.models.MediaEntity r5 = r4.f()
                if (r5 == 0) goto Le2
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r5.getLibraryAttributes()
                goto Le3
            Le2:
                r5 = r3
            Le3:
                boolean r6 = r5 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
                if (r6 == 0) goto Lea
                r3 = r5
                com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r3 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r3
            Lea:
                if (r3 == 0) goto Lf2
                r3.setLibraryItemCount(r2)
                r3.setDownloadedItemCount(r2)
            Lf2:
                com.apple.android.music.mediaapi.models.MediaEntity r5 = r4.f()
                r0 = 0
                if (r5 == 0) goto L103
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r5.getLibraryAttributes()
                if (r5 == 0) goto L103
                r5.setPersistentId(r0)
            L103:
                java.lang.Long r5 = java.lang.Long.valueOf(r0)
                z0.C0 r6 = r4.f20219d
                r6.setValue(r5)
                r4.f20223h = r0
                r4.l(r2, r2)
                goto L1d1
            L113:
                boolean r6 = r5 instanceof com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent
                if (r6 == 0) goto L132
                E9.b r5 = (E9.b) r5
                boolean r6 = r4.h(r5)
                if (r6 != 0) goto L125
                boolean r5 = r4.g(r5)
                if (r5 == 0) goto L1d1
            L125:
                com.apple.android.music.mediaapi.models.MediaEntity r5 = r4.f()
                if (r5 != 0) goto L12d
                goto L1d1
            L12d:
                r4.d(r5)
                goto L1d1
            L132:
                boolean r6 = r5 instanceof com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction.a
                if (r6 == 0) goto L149
                E9.b r5 = (E9.b) r5
                boolean r6 = r4.h(r5)
                if (r6 != 0) goto L144
                boolean r5 = r4.g(r5)
                if (r5 == 0) goto L1d1
            L144:
                r4.l(r0, r1)
                goto L1d1
            L149:
                boolean r6 = r5 instanceof com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent
                if (r6 == 0) goto L1b5
                E9.b r5 = (E9.b) r5
                boolean r6 = r4.h(r5)
                if (r6 != 0) goto L15b
                boolean r5 = r4.g(r5)
                if (r5 == 0) goto L1d1
            L15b:
                com.apple.android.music.mediaapi.models.MediaEntity r5 = r4.f()
                if (r5 == 0) goto L16a
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r5.getLibraryAttributes()
                if (r5 == 0) goto L16a
                r5.setInMyLibrary(r1)
            L16a:
                com.apple.android.music.mediaapi.models.MediaEntity r5 = r4.f()
                if (r5 == 0) goto L179
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r5.getLibraryAttributes()
                if (r5 == 0) goto L179
                r5.setDownloaded(r2)
            L179:
                com.apple.android.music.mediaapi.models.MediaEntity r5 = r4.f()
                boolean r6 = r5 instanceof com.apple.android.music.mediaapi.models.Album
                if (r6 == 0) goto L19a
                com.apple.android.music.mediaapi.models.MediaEntity r5 = r4.f()
                if (r5 == 0) goto L18c
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r5.getLibraryAttributes()
                goto L18d
            L18c:
                r5 = r3
            L18d:
                boolean r6 = r5 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
                if (r6 == 0) goto L194
                r3 = r5
                com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r3 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r3
            L194:
                if (r3 == 0) goto L1b1
                r3.setDownloadedItemCount(r2)
                goto L1b1
            L19a:
                boolean r5 = r5 instanceof com.apple.android.music.mediaapi.models.Playlist
                if (r5 == 0) goto L1b1
                com.apple.android.music.mediaapi.models.MediaEntity r5 = r4.f()
                if (r5 == 0) goto L1b1
                com.apple.android.music.mediaapi.models.internals.Attributes r5 = r5.getAttributes()
                if (r5 == 0) goto L1b1
                java.lang.Integer r6 = java.lang.Integer.valueOf(r2)
                r5.setPlaylistItemsDownloadedCount(r6)
            L1b1:
                r4.l(r1, r2)
                goto L1d1
            L1b5:
                boolean r6 = r5 instanceof com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction.RemoveOfflineAvailableFailedMLEvent
                if (r6 == 0) goto L1d1
                E9.b r5 = (E9.b) r5
                boolean r6 = r4.h(r5)
                if (r6 != 0) goto L1c7
                boolean r5 = r4.g(r5)
                if (r5 == 0) goto L1d1
            L1c7:
                com.apple.android.music.mediaapi.models.MediaEntity r5 = r4.f()
                if (r5 != 0) goto L1ce
                goto L1d1
            L1ce:
                r4.d(r5)
            L1d1:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public C2256o5(Sb.C2214i5 r1, kotlin.coroutines.Continuation<? super Sb.C2256o5> r2) {
            r0 = this;
            r0.f20366c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            Sb.o5 r0 = new Sb.o5
            Sb.i5 r1 = r1.f20366c
            r0.<init>(r1, r3)
            r0.f20365b = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Sb.o5 r0 = (Sb.C2256o5) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f20364a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 == r2) goto L11
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L11:
            p020ai.r.b(r6)     // Catch: java.lang.Exception -> L3b
            goto L35
        L15:
            p020ai.r.b(r6)
            java.lang.Object r6 = r5.f20365b
            Nj.G r6 = (Nj.G) r6
            P9.f r1 = P9.f.f15333a     // Catch: java.lang.Exception -> L3b
            r1.getClass()     // Catch: java.lang.Exception -> L3b
            Qj.k0 r1 = P9.f.f15343k     // Catch: java.lang.Exception -> L3b
            Sb.o5$a r3 = new Sb.o5$a     // Catch: java.lang.Exception -> L3b
            Sb.i5 r4 = r5.f20366c     // Catch: java.lang.Exception -> L3b
            r3.<init>(r6, r4)     // Catch: java.lang.Exception -> L3b
            r5.f20364a = r2     // Catch: java.lang.Exception -> L3b
            Qj.i0 r6 = r1.f16132a     // Catch: java.lang.Exception -> L3b
            java.lang.Object r5 = r6.collect(r3, r5)     // Catch: java.lang.Exception -> L3b
            if (r5 != r0) goto L35
            return r0
        L35:
            ai.h r5 = new ai.h     // Catch: java.lang.Exception -> L3b
            r5.<init>()     // Catch: java.lang.Exception -> L3b
            throw r5     // Catch: java.lang.Exception -> L3b
        L3b:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
