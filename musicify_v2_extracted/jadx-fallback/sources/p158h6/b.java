package p158h6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends kotlin.jvm.internal.n implements p308oi.a<jk.w> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p158h6.c f59058a;

    public b(p158h6.c r1) {
            r0 = this;
            r0.f59058a = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p308oi.a
    public final jk.w invoke() {
            r1 = this;
            h6.c r1 = r1.f59058a
            jk.t r1 = r1.f59064f
            java.lang.String r0 = "Content-Type"
            java.lang.String r1 = r1.d(r0)
            if (r1 == 0) goto L13
            java.util.regex.Pattern r0 = jk.w.f61470e
            jk.w r1 = jk.w.a.b(r1)
            return r1
        L13:
            r1 = 0
            return r1
    }
}
