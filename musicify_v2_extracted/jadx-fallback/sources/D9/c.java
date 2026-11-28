package D9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f2801k = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.lang.ref.WeakReference<android.content.Context> f2802j;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends com.google.android.material.snackbar.Snackbar.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ D9.c f2803a;

        public a(D9.c r1) {
                r0 = this;
                r0.f2803a = r1
                r0.<init>()
                return
        }

        @Override // com.google.android.material.snackbar.Snackbar.a, com.google.android.material.snackbar.BaseTransientBottomBar.e
        public final /* bridge */ /* synthetic */ void a(com.google.android.material.snackbar.BaseTransientBottomBar r1, int r2) {
                r0 = this;
                com.google.android.material.snackbar.Snackbar r1 = (com.google.android.material.snackbar.Snackbar) r1
                r0.c(r1, r2)
                return
        }

        @Override // com.google.android.material.snackbar.Snackbar.a, com.google.android.material.snackbar.BaseTransientBottomBar.e
        public final /* bridge */ /* synthetic */ void b(com.google.android.material.snackbar.BaseTransientBottomBar r1) {
                r0 = this;
                com.google.android.material.snackbar.Snackbar r1 = (com.google.android.material.snackbar.Snackbar) r1
                return
        }

        @Override // com.google.android.material.snackbar.Snackbar.a
        public final void c(com.google.android.material.snackbar.Snackbar r3, int r4) {
                r2 = this;
                D9.c r2 = r2.f2803a
                boolean r3 = r2.f2832d
                if (r3 == 0) goto L23
                com.apple.android.music.model.BaseContentItem r3 = r2.f45402h
                if (r3 == 0) goto L23
                com.apple.android.music.medialibrary.events.UndoRemoveFromLibraryEvent r4 = new com.apple.android.music.medialibrary.events.UndoRemoveFromLibraryEvent
                java.lang.String r2 = r2.f45401g
                long r0 = r3.getPersistentId()
                int r3 = r3.getContentType()
                r4.<init>(r3, r0, r2)
                P9.d r2 = new P9.d
                r3 = 76
                r2.<init>(r3, r4)
                P9.f.a(r2)
            L23:
                return
        }

        @Override // com.google.android.material.snackbar.Snackbar.a
        public final void d(com.google.android.material.snackbar.Snackbar r1) {
                r0 = this;
                return
        }
    }

    public c(java.lang.ref.WeakReference<android.content.Context> r1, com.apple.android.music.model.BaseContentItem r2) {
            r0 = this;
            r0.<init>(r2)
            r0.f2802j = r1
            return
    }

    @Override // D9.e
    public final void d() {
            r2 = this;
            r2.b()     // Catch: java.lang.Exception -> L11
            C2.a r0 = new C2.a     // Catch: java.lang.Exception -> Ld
            r1 = 1
            r0.<init>(r2, r1)     // Catch: java.lang.Exception -> Ld
            r2.e(r0)     // Catch: java.lang.Exception -> Ld
            goto L14
        Ld:
            r2.a()     // Catch: java.lang.Exception -> L11
            goto L14
        L11:
            r2.a()
        L14:
            return
    }

    @Override // com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction, D9.q
    public final android.view.View.OnClickListener l() {
            r2 = this;
            D9.b r0 = new D9.b
            r1 = 0
            r0.<init>(r2, r1)
            return r0
    }

    @Override // D9.q
    public final com.google.android.material.snackbar.Snackbar.a o() {
            r1 = this;
            D9.c$a r0 = new D9.c$a
            r0.<init>(r1)
            return r0
    }
}
