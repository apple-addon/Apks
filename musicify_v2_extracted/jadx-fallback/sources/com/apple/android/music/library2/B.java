package com.apple.android.music.library2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.library2.LibraryTabbedContentFragment$setupListeners$4", f = "LibraryTabbedContentFragment.kt", l = {297}, m = "invokeSuspend")
public final class B extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f44051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library2.LibraryTabbedContentFragment f44052b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.LibraryTabbedContentFragment f44053a;

        /* JADX INFO: renamed from: com.apple.android.music.library2.B$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0529a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f44054a = null;

            static {
                    com.apple.android.music.viewmodel.g[] r0 = com.apple.android.music.viewmodel.g.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.apple.android.music.viewmodel.g r1 = com.apple.android.music.viewmodel.g.LIBRARY_EDIT_CATEGORIES     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    com.apple.android.music.viewmodel.g r1 = com.apple.android.music.viewmodel.g.LIBRARY_EDIT_SHOW_ACTION_SHEET_BOTTOM     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    com.apple.android.music.library2.B.a.C0529a.f44054a = r0
                    return
            }
        }

        public a(com.apple.android.music.library2.LibraryTabbedContentFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f44053a = r1
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r19, kotlin.coroutines.Continuation r20) {
                r18 = this;
                r0 = r19
                P9.e r0 = (P9.e) r0
                int r1 = com.apple.android.music.library2.LibraryTabbedContentFragment.f44138W
                com.apple.android.music.viewmodel.g r1 = r0.f15332a
                java.util.Objects.toString(r1)
                int[] r1 = com.apple.android.music.library2.B.a.C0529a.f44054a
                com.apple.android.music.viewmodel.g r0 = r0.f15332a
                int r0 = r0.ordinal()
                r0 = r1[r0]
                r1 = r18
                com.apple.android.music.library2.LibraryTabbedContentFragment r1 = r1.f44053a
                r2 = 1
                if (r0 == r2) goto L77
                r2 = 2
                if (r0 == r2) goto L2b
                java.lang.String r0 = "LibraryTabbedContentFragment"
                java.lang.String r1 = "No handling event"
                int r0 = android.util.Log.d(r0, r1)
                Nj.K.c(r0)
                goto L86
            L2b:
                int r0 = r1.f44144U
                r2 = -1
                if (r0 != r2) goto L31
                goto L86
            L31:
                com.apple.android.music.library2.H r2 = r1.f44152g
                r3 = 0
                if (r2 == 0) goto L41
                java.util.List<? extends com.apple.android.music.library.model.LibrarySections> r2 = r2.l
                if (r2 == 0) goto L41
                java.lang.Object r0 = r2.get(r0)
                com.apple.android.music.library.model.LibrarySections r0 = (com.apple.android.music.library.model.LibrarySections) r0
                goto L42
            L41:
                r0 = r3
            L42:
                java.util.Objects.toString(r0)
                com.apple.android.music.library.model.LibrarySections r2 = com.apple.android.music.library.model.LibrarySections.PINS
                if (r0 != r2) goto L68
                com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
                android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
                r2 = 2132018911(0x7f1406df, float:1.9676142E38)
                java.lang.String r0 = r0.getString(r2)
                com.apple.android.music.library2.D r2 = new com.apple.android.music.library2.D
                r2.<init>(r0)
                ai.t r0 = r1.f44145V
                java.lang.Object r0 = r0.getValue()
                com.apple.android.music.common.t0 r0 = (com.apple.android.music.common.C3492t0) r0
                r1 = 0
                r0.s(r1, r3, r2)
                goto L86
            L68:
                com.apple.android.music.library2.LibraryViewModel r4 = r1.getLibraryViewModel()
                r9 = 8
                r10 = 0
                r5 = 1
                r6 = 0
                r7 = 0
                r8 = 0
                com.apple.android.music.library2.LibraryViewModel.notifyModeChanged$default(r4, r5, r6, r7, r8, r9, r10)
                goto L86
            L77:
                com.apple.android.music.library2.LibraryViewModel r11 = r1.getLibraryViewModel()
                r16 = 8
                r17 = 0
                r12 = 1
                r13 = 0
                r14 = 0
                r15 = 0
                com.apple.android.music.library2.LibraryViewModel.notifyModeChanged$default(r11, r12, r13, r14, r15, r16, r17)
            L86:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public B(com.apple.android.music.library2.LibraryTabbedContentFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.library2.B> r2) {
            r0 = this;
            r0.f44052b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.library2.B r1 = new com.apple.android.music.library2.B
            com.apple.android.music.library2.LibraryTabbedContentFragment r0 = r0.f44052b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.library2.B r0 = (com.apple.android.music.library2.B) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f44051a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 == r2) goto L11
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L11:
            p020ai.r.b(r5)
            goto L31
        L15:
            p020ai.r.b(r5)
            P9.f r5 = P9.f.f15333a
            r5.getClass()
            Qj.k0 r5 = P9.f.f15341i
            com.apple.android.music.library2.B$a r1 = new com.apple.android.music.library2.B$a
            com.apple.android.music.library2.LibraryTabbedContentFragment r3 = r4.f44052b
            r1.<init>(r3)
            r4.f44051a = r2
            Qj.i0 r5 = r5.f16132a
            java.lang.Object r4 = r5.collect(r1, r4)
            if (r4 != r0) goto L31
            return r0
        L31:
            ai.h r4 = new ai.h
            r4.<init>()
            throw r4
    }
}
