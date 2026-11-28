package com.apple.android.music.ui.modal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f51009b;

    public /* synthetic */ r(int r1, p308oi.a r2) {
            r0 = this;
            r0.f51008a = r1
            r0.f51009b = r2
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r2 = this;
            int r0 = r2.f51008a
            switch(r0) {
                case 0: goto L23;
                default: goto L5;
            }
        L5:
            oi.a r2 = r2.f51009b
            java.lang.Object r2 = r2.invoke()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            r0 = 0
            int r1 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r1 >= 0) goto L17
            r2 = r0
        L17:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r1 <= 0) goto L1e
            r2 = r0
        L1e:
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            return r2
        L23:
            oi.a r2 = r2.f51009b
            r2.invoke()
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
