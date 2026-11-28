package com.apple.android.music.library3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class T0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f44521b;

    public /* synthetic */ T0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f44520a = r2
            r0.f44521b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            java.lang.Object r0 = r1.f44521b
            int r1 = r1.f44520a
            switch(r1) {
                case 0: goto L1f;
                default: goto L7;
            }
        L7:
            yb.d r2 = (p496yb.d) r2
            java.lang.String r1 = "response"
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.Thread.dumpStack()
            Nj.l r0 = (Nj.C1709l) r0
            boolean r1 = r0.w()
            if (r1 != 0) goto L1c
            r0.resumeWith(r2)
        L1c:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L1f:
            java.lang.Number r2 = (java.lang.Number) r2
            int r1 = r2.intValue()
            java.util.List r0 = (java.util.List) r0
            r0.get(r1)
            r1 = 0
            return r1
    }
}
