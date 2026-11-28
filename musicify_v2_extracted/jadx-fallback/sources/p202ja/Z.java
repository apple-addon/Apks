package p202ja;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Z<T> implements Qj.InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1833h f60632a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.LibraryPreferencesManager$addToFavoritesBehaviorFlow$$inlined$map$1$2", f = "LibraryPreferencesManager.kt", l = {50}, m = "emit")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f60633a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f60634b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p202ja.Z f60635c;

        public a(p202ja.Z r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f60635c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f60633a = r2
                int r2 = r1.f60634b
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f60634b = r2
                ja.Z r2 = r1.f60635c
                r0 = 0
                java.lang.Object r1 = r2.emit(r0, r1)
                return r1
        }
    }

    public Z(Qj.InterfaceC1833h r1) {
            r0 = this;
            r0.<init>()
            r0.f60632a = r1
            return
    }

    @Override // Qj.InterfaceC1833h
    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
            r4 = this;
            boolean r0 = r6 instanceof ja.Z.a
            if (r0 == 0) goto L13
            r0 = r6
            ja.Z$a r0 = (ja.Z.a) r0
            int r1 = r0.f60634b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f60634b = r1
            goto L18
        L13:
            ja.Z$a r0 = new ja.Z$a
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f60633a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f60634b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L51
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r6)
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            com.apple.android.medialibrary.library.MediaLibrary$a[] r6 = com.apple.android.medialibrary.library.MediaLibrary.a.values()
            if (r5 < 0) goto L44
            int r2 = r6.length
            if (r5 >= r2) goto L44
            r5 = r6[r5]
            goto L46
        L44:
            com.apple.android.medialibrary.library.MediaLibrary$a r5 = p202ja.Y.f60593E
        L46:
            r0.f60634b = r3
            Qj.h r4 = r4.f60632a
            java.lang.Object r4 = r4.emit(r5, r0)
            if (r4 != r1) goto L51
            return r1
        L51:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
