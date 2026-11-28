package com.apple.android.music.common.actionsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\f¨\u0006\r"}, d2 = {"Lcom/apple/android/music/common/actionsheet/CitationsEpoxyViewController;", "Lcom/airbnb/epoxy/TypedEpoxyController;", "", "Lcom/apple/android/music/mediaapi/models/internals/Citation;", "Lcom/apple/android/music/common/actionsheet/T$a;", "onItemClickListener", "<init>", "(Lcom/apple/android/music/common/actionsheet/T$a;)V", "citations", "", "buildModels", "([Lcom/apple/android/music/mediaapi/models/internals/Citation;)V", "Lcom/apple/android/music/common/actionsheet/T$a;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CitationsEpoxyViewController extends com.airbnb.epoxy.TypedEpoxyController<com.apple.android.music.mediaapi.models.internals.Citation[]> {
    public static final int $stable = 8;
    private final com.apple.android.music.common.actionsheet.T.a onItemClickListener;

    public CitationsEpoxyViewController(com.apple.android.music.common.actionsheet.T.a r1) {
            r0 = this;
            r0.<init>()
            r0.onItemClickListener = r1
            return
    }

    public static /* synthetic */ void a(com.apple.android.music.common.actionsheet.CitationsEpoxyViewController r0, com.apple.android.music.mediaapi.models.internals.Citation r1, android.view.View r2) {
            buildModels$lambda$4$lambda$3$lambda$2$lambda$1(r0, r1, r2)
            return
    }

    public static /* synthetic */ void b(com.apple.android.music.common.actionsheet.CitationsEpoxyViewController r0, com.apple.android.music.mediaapi.models.internals.Citation r1, com.apple.android.music.C4061s0 r2, com.airbnb.epoxy.AbstractC3235l.a r3, int r4) {
            buildModels$lambda$4$lambda$3$lambda$2(r0, r1, r2, r3, r4)
            return
    }

    private static final void buildModels$lambda$4$lambda$3$lambda$2(com.apple.android.music.common.actionsheet.CitationsEpoxyViewController r0, com.apple.android.music.mediaapi.models.internals.Citation r1, com.apple.android.music.C4061s0 r2, com.airbnb.epoxy.AbstractC3235l.a r3, int r4) {
            androidx.databinding.ViewDataBinding r2 = r3.f37500a
            android.view.View r2 = r2.f30564d
            com.apple.android.music.common.actionsheet.F r3 = new com.apple.android.music.common.actionsheet.F
            r3.<init>(r0, r1)
            r2.setOnClickListener(r3)
            return
    }

    private static final void buildModels$lambda$4$lambda$3$lambda$2$lambda$1(com.apple.android.music.common.actionsheet.CitationsEpoxyViewController r0, com.apple.android.music.mediaapi.models.internals.Citation r1, android.view.View r2) {
            com.apple.android.music.common.actionsheet.T$a r0 = r0.onItemClickListener
            if (r0 == 0) goto L7
            r0.a(r1)
        L7:
            return
    }

    @Override // com.airbnb.epoxy.TypedEpoxyController
    public /* bridge */ /* synthetic */ void buildModels(com.apple.android.music.mediaapi.models.internals.Citation[] r1) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Citation[] r1 = (com.apple.android.music.mediaapi.models.internals.Citation[]) r1
            r0.buildModels2(r1)
            return
    }

    /* JADX INFO: renamed from: buildModels, reason: avoid collision after fix types in other method */
    public void buildModels2(com.apple.android.music.mediaapi.models.internals.Citation[] r6) {
            r5 = this;
            java.lang.String r0 = "citations"
            kotlin.jvm.internal.l.g(r6, r0)
            com.apple.android.music.t0 r0 = new com.apple.android.music.t0
            r0.<init>()
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2132019264(0x7f140840, float:1.9676858E38)
            java.lang.String r1 = r1.getString(r2)
            java.lang.String r2 = "getString(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r0.t()
            r0.f50597k = r1
            java.lang.String r1 = "title"
            r0.p(r1)
            r5.add(r0)
            int r0 = r6.length
            r1 = 0
        L2f:
            if (r1 >= r0) goto L58
            r2 = r6[r1]
            com.apple.android.music.s0 r3 = new com.apple.android.music.s0
            r3.<init>()
            java.lang.String r4 = r2.getSource()
            r3.t()
            r3.l = r4
            java.lang.String r4 = r2.getId()
            r3.p(r4)
            com.apple.android.music.common.actionsheet.G r4 = new com.apple.android.music.common.actionsheet.G
            r4.<init>(r5, r2)
            r3.t()
            r3.f48700k = r4
            r5.add(r3)
            int r1 = r1 + 1
            goto L2f
        L58:
            return
    }
}
