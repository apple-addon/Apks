package X8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class S implements android.view.View.OnLongClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f25948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f25949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f25950d;

    public /* synthetic */ S(com.apple.android.music.common.S0 r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, int r4) {
            r0 = this;
            r0.f25947a = r4
            r0.f25950d = r1
            r0.f25948b = r2
            r0.f25949c = r3
            r0.<init>()
            return
    }

    public /* synthetic */ S(com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController r3, int r4) {
            r1 = this;
            r0 = 1
            r1.f25947a = r0
            r1.<init>()
            r1.f25948b = r2
            r1.f25950d = r3
            r1.f25949c = r4
            return
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(android.view.View r4) {
            r3 = this;
            int r0 = r3.f25947a
            switch(r0) {
                case 0: goto L23;
                case 1: goto L16;
                default: goto L5;
            }
        L5:
            kotlin.jvm.internal.l.d(r4)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r3.f25948b
            int r1 = r3.f25949c
            java.lang.Object r3 = r3.f25950d
            com.apple.android.music.common.S0 r3 = (com.apple.android.music.common.S0) r3
            r2 = 0
            boolean r3 = r3.q(r0, r4, r1, r2)
            return r3
        L16:
            int r0 = r3.f25949c
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r3.f25948b
            java.lang.Object r3 = r3.f25950d
            com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController r3 = (com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController) r3
            boolean r3 = com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController.d(r1, r3, r0, r4)
            return r3
        L23:
            kotlin.jvm.internal.l.d(r4)
            java.lang.Object r0 = r3.f25950d
            com.apple.android.music.common.t0 r0 = (com.apple.android.music.common.C3492t0) r0
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r3.f25948b
            int r3 = r3.f25949c
            r2 = 0
            boolean r3 = r0.q(r1, r4, r3, r2)
            return r3
    }
}
