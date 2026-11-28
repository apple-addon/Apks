package p042bi;

/* JADX INFO: renamed from: bi.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C3140d implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f36244b;

    public /* synthetic */ C3140d(com.apple.android.music.player.V0 r1, int r2) {
            r0 = this;
            r2 = 3
            r0.f36243a = r2
            r0.<init>()
            r0.f36244b = r1
            return
    }

    public /* synthetic */ C3140d(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f36243a = r2
            r0.f36244b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r7) {
            r6 = this;
            r0 = 2
            java.lang.String r1 = "it"
            r2 = 0
            r3 = 1
            java.lang.Object r4 = r6.f36244b
            int r6 = r6.f36243a
            switch(r6) {
                case 0: goto Le4;
                case 1: goto Ldb;
                case 2: goto Lb7;
                case 3: goto L7a;
                case 4: goto L6d;
                case 5: goto L3e;
                case 6: goto L21;
                default: goto Lc;
            }
        Lc:
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            int r7 = com.apple.android.music.profiles2.ArtistFragment.f47871f
            com.apple.android.music.common.views.b0 r7 = new com.apple.android.music.common.views.b0
            r7.<init>(r6)
            com.apple.android.music.profiles2.ArtistFragment r4 = (com.apple.android.music.profiles2.ArtistFragment) r4
            r4.onOptionsItemSelected(r7)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L21:
            com.apple.android.music.library.model.LibrarySections r7 = (com.apple.android.music.library.model.LibrarySections) r7
            kotlin.jvm.internal.l.g(r7, r1)
            ja.Y r6 = p202ja.Y.f60604a
            r6.getClass()
            ja.E0 r6 = p202ja.Y.j()
            com.apple.android.music.library.model.LibrarySections r4 = (com.apple.android.music.library.model.LibrarySections) r4
            O2.e$a r7 = p202ja.Y.b(r4)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r6 = r6.d(r7, r0)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            return r6
        L3e:
            oi.a r7 = (p308oi.a) r7
            g0.b r4 = (p132g0.C4984b) r4
            android.view.View r6 = r4.f58392a
            android.os.Handler r6 = r6.getHandler()
            if (r6 == 0) goto L4f
            android.os.Looper r6 = r6.getLooper()
            goto L50
        L4f:
            r6 = 0
        L50:
            android.os.Looper r0 = android.os.Looper.myLooper()
            if (r6 != r0) goto L5a
            r7.invoke()
            goto L6a
        L5a:
            android.view.View r6 = r4.f58392a
            android.os.Handler r6 = r6.getHandler()
            if (r6 == 0) goto L6a
            com.apple.android.music.library.fragments.p r0 = new com.apple.android.music.library.fragments.p
            r0.<init>(r7, r3)
            r6.post(r0)
        L6a:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L6d:
            com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r4 = (com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent) r4
            com.apple.android.music.mediaapi.models.MediaEntity r7 = (com.apple.android.music.mediaapi.models.MediaEntity) r7
            boolean r6 = com.apple.android.music.search.Search2PageResultsViewModel.d(r4, r7)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            return r6
        L7a:
            android.widget.TextView r7 = (android.widget.TextView) r7
            com.apple.android.music.player.V0 r4 = (com.apple.android.music.player.V0) r4
            r4.getClass()
            android.util.Property r6 = android.view.View.SCALE_X
            float r1 = r4.f46261v
            float r4 = r4.f46260u
            float[] r5 = new float[r0]
            r5[r2] = r1
            r5[r3] = r4
            android.animation.PropertyValuesHolder r6 = android.animation.PropertyValuesHolder.ofFloat(r6, r5)
            android.util.Property r5 = android.view.View.SCALE_Y
            float[] r0 = new float[r0]
            r0[r2] = r1
            r0[r3] = r4
            android.animation.PropertyValuesHolder r0 = android.animation.PropertyValuesHolder.ofFloat(r5, r0)
            android.animation.PropertyValuesHolder[] r6 = new android.animation.PropertyValuesHolder[]{r6, r0}
            android.animation.ObjectAnimator r6 = android.animation.ObjectAnimator.ofPropertyValuesHolder(r7, r6)
            r7 = 150(0x96, float:2.1E-43)
            long r0 = (long) r7
            r6.setStartDelay(r0)
            r7 = 500(0x1f4, float:7.0E-43)
            long r0 = (long) r7
            r6.setDuration(r0)
            android.view.animation.PathInterpolator r7 = com.apple.android.music.utils.G.f51112i
            r6.setInterpolator(r7)
            return r6
        Lb7:
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            if (r7 != 0) goto Ld3
            com.apple.android.music.common.views.VocalAttenuationControl r4 = (com.apple.android.music.common.views.VocalAttenuationControl) r4
            q8.eg r6 = r4.f42506e
            com.apple.android.music.common.views.MaskingView r7 = r6.f72273a0
            int r7 = r7.getVisibility()
            if (r7 != 0) goto Ld8
            com.apple.android.music.common.views.MaskingView r6 = r6.f72273a0
            boolean r6 = r6.isActivated()
            if (r6 == 0) goto Ld8
            r4.q(r2)
            goto Ld8
        Ld3:
            int r6 = com.apple.android.music.common.views.VocalAttenuationControl.f42483T
            r7.toString()
        Ld8:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        Ldb:
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r4 = (com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel) r4
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            androidx.lifecycle.H r6 = com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.b(r4, r7)
            return r6
        Le4:
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            kotlin.jvm.internal.l.g(r7, r1)
            bi.e r4 = (p042bi.AbstractC3141e) r4
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.Object r0 = r7.getKey()
            java.lang.String r1 = "(this Map)"
            if (r0 != r4) goto Lfa
            r0 = r1
            goto Lfe
        Lfa:
            java.lang.String r0 = java.lang.String.valueOf(r0)
        Lfe:
            r6.append(r0)
            r0 = 61
            r6.append(r0)
            java.lang.Object r7 = r7.getValue()
            if (r7 != r4) goto L10d
            goto L111
        L10d:
            java.lang.String r1 = java.lang.String.valueOf(r7)
        L111:
            r6.append(r1)
            java.lang.String r6 = r6.toString()
            return r6
    }
}
