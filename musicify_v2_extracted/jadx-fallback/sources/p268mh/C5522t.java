package p268mh;

/* JADX INFO: renamed from: mh.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C5522t implements p268mh.B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p268mh.C5523u f65601a;

    public /* synthetic */ C5522t(p268mh.C5523u r1) {
            r0 = this;
            r0.<init>()
            r0.f65601a = r1
            return
    }

    @Override // p268mh.B
    public final void invoke() {
            r1 = this;
            mh.u r1 = r1.f65601a
            mh.g r1 = r1.f65602L
            java.util.LinkedHashSet r1 = r1.f65558e
            java.util.Iterator r1 = r1.iterator()
        La:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1a
            java.lang.Object r0 = r1.next()
            mh.B r0 = (p268mh.B) r0
            r0.invoke()
            goto La
        L1a:
            return
    }
}
