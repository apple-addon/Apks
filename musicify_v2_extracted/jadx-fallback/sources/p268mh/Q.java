package p268mh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "dev.chrisbanes.haze.RenderScriptBlurEffect$updateSurface$2$2$1", f = "RenderScriptBlurEffect.kt", l = {}, m = "invokeSuspend")
public final class Q extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p268mh.U f65531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f65532b;

    public Q(p268mh.U r1, float r2, kotlin.coroutines.Continuation<? super p268mh.Q> r3) {
            r0 = this;
            r0.f65531a = r1
            r0.f65532b = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            mh.Q r2 = new mh.Q
            mh.U r0 = r1.f65531a
            float r1 = r1.f65532b
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            mh.Q r0 = (p268mh.Q) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            r2 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r3)
            mh.U r3 = r2.f65531a
            boolean r0 = r3.f65541h
            if (r0 == 0) goto Lc
            goto L28
        Lc:
            float r2 = r2.f65532b
            r0 = 1103626240(0x41c80000, float:25.0)
            int r1 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r1 <= 0) goto L15
            r2 = r0
        L15:
            android.renderscript.ScriptIntrinsicBlur r0 = r3.f65536c
            r0.setRadius(r2)
            android.renderscript.Allocation r2 = r3.f65538e
            r0.forEach(r2)
            boolean r0 = r3.f65541h
            if (r0 != 0) goto L28
            android.graphics.Bitmap r3 = r3.f65539f
            r2.copyTo(r3)
        L28:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
