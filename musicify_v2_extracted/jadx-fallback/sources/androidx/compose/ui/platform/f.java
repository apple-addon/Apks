package androidx.compose.ui.platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends kotlin.jvm.internal.n implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.platform.h f30162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> f30163b;

    public f(androidx.compose.ui.platform.h r1, p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r2) {
            r0 = this;
            r0.f30162a = r1
            r0.f30163b = r2
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r5, java.lang.Integer r6) {
            r4 = this;
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            r0 = r6 & 3
            r1 = 2
            r2 = 0
            r3 = 1
            if (r0 == r1) goto L11
            r0 = r3
            goto L12
        L11:
            r0 = r2
        L12:
            r6 = r6 & r3
            boolean r6 = r5.s(r6, r0)
            if (r6 == 0) goto L23
            androidx.compose.ui.platform.h r6 = r4.f30162a
            androidx.compose.ui.platform.a r6 = r6.f30166a
            oi.p<z0.n, java.lang.Integer, kotlin.Unit> r4 = r4.f30163b
            androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.a(r6, r4, r5, r2)
            goto L26
        L23:
            r5.I()
        L26:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
