package p171i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends p171i.a<p152h.j, p152h.a> {
    @Override // p171i.a
    public final android.content.Intent a(android.content.Context r1, p152h.j r2) {
            r0 = this;
            h.j r2 = (p152h.j) r2
            java.lang.String r0 = "input"
            kotlin.jvm.internal.l.g(r2, r0)
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r1 = "androidx.activity.result.contract.action.INTENT_SENDER_REQUEST"
            r0.<init>(r1)
            java.lang.String r1 = "androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST"
            android.content.Intent r0 = r0.putExtra(r1, r2)
            java.lang.String r1 = "Intent(ACTION_INTENT_SEN…NT_SENDER_REQUEST, input)"
            kotlin.jvm.internal.l.f(r0, r1)
            return r0
    }

    @Override // p171i.a
    public final p152h.a c(int r1, android.content.Intent r2) {
            r0 = this;
            h.a r0 = new h.a
            r0.<init>(r1, r2)
            return r0
    }
}
