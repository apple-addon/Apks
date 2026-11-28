package com.apple.android.music.radio2;

import com.airbnb.epoxy.C3238o;
import com.airbnb.epoxy.c0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class x implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f48252a;

    public x(w wVar) {
        this.f48252a = wVar;
    }

    @Override // com.airbnb.epoxy.c0
    public final void a(C3238o result) {
        kotlin.jvm.internal.l.g(result, "result");
        w wVar = this.f48252a;
        RadioEpoxyController radioEpoxyController = wVar.f48236h;
        if (radioEpoxyController != null) {
            radioEpoxyController.removeModelBuildListener(this);
        }
        result.a(new a(wVar));
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p073d5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ w f48253a;

        public a(w wVar) {
            this.f48253a = wVar;
        }

        @Override // p073d5.b
        public final void a(int i10, int i11) {
            if (i10 == 0 && i11 == 1) {
                this.f48253a.scrollToTop();
            }
        }

        @Override // p073d5.b
        public final void b(int i10, int i11) {
        }

        @Override // p073d5.b
        public final void e(int i10, int i11) {
        }

        @Override // p073d5.b
        public final void d(int i10, int i11, Object obj) {
        }
    }
}
