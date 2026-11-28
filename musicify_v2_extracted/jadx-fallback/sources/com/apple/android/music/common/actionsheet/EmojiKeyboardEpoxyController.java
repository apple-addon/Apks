package com.apple.android.music.common.actionsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0014J\u0018\u0010\u0010\u001a\u00020\u000e2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;", "Lcom/airbnb/epoxy/TypedEpoxyController;", "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;", "context", "Landroid/content/Context;", "viewModel", "Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;)V", "getContext", "()Landroid/content/Context;", "TAG", "", "buildModels", "", "emojisResult", "populateModel", "emojiItems", "", "Lcom/apple/android/music/data/emoji/db/entities/Emoji;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiKeyboardEpoxyController extends com.airbnb.epoxy.TypedEpoxyController<com.apple.android.music.data.emoji.providermodel.EmojiResult> {
    public static final int $stable = 8;
    private final java.lang.String TAG;
    private final android.content.Context context;
    private final com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel viewModel;

    public EmojiKeyboardEpoxyController(android.content.Context r2, com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r3) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "viewModel"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.context = r2
            r1.viewModel = r3
            java.lang.String r2 = "EmojiKeyboardEpoxyController"
            r1.TAG = r2
            return
    }

    public static /* synthetic */ void a(com.apple.android.music.common.actionsheet.EmojiKeyboardEpoxyController r0, com.apple.android.music.data.emoji.db.entities.Emoji r1, android.view.View r2) {
            populateModel$lambda$6$lambda$5$lambda$4$lambda$3(r0, r1, r2)
            return
    }

    public static /* synthetic */ void b(com.apple.android.music.data.emoji.db.entities.Emoji r0, com.apple.android.music.common.actionsheet.EmojiKeyboardEpoxyController r1, com.apple.android.music.X r2, com.airbnb.epoxy.AbstractC3235l.a r3, int r4) {
            populateModel$lambda$6$lambda$5$lambda$4(r0, r1, r2, r3, r4)
            return
    }

    public static /* synthetic */ boolean c(com.apple.android.music.common.actionsheet.EmojiKeyboardEpoxyController r0, com.apple.android.music.data.emoji.db.entities.Emoji r1, android.view.View r2) {
            boolean r0 = populateModel$lambda$6$lambda$5$lambda$4$lambda$2(r1, r0, r2)
            return r0
    }

    private final void populateModel(java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji> r4) {
            r3 = this;
            if (r4 == 0) goto L4e
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L8:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L4e
            java.lang.Object r0 = r4.next()
            com.apple.android.music.data.emoji.db.entities.Emoji r0 = (com.apple.android.music.data.emoji.db.entities.Emoji) r0
            com.apple.android.music.X r1 = new com.apple.android.music.X
            r1.<init>()
            java.lang.String r2 = r0.getName()
            r1.p(r2)
            java.lang.String r2 = r0.getEmojiInUnicode()
            r1.t()
            r1.l = r2
            r0.getHasVariation()
            java.util.List r2 = r0.getVariationList()
            r2.size()
            boolean r2 = r0.getHasVariation()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r1.t()
            r1.f38243x = r2
            Od.h r2 = new Od.h
            r2.<init>(r0, r3)
            r1.t()
            r1.f38242k = r2
            r3.add(r1)
            goto L8
        L4e:
            return
    }

    private static final void populateModel$lambda$6$lambda$5$lambda$4(com.apple.android.music.data.emoji.db.entities.Emoji r0, com.apple.android.music.common.actionsheet.EmojiKeyboardEpoxyController r1, com.apple.android.music.X r2, com.airbnb.epoxy.AbstractC3235l.a r3, int r4) {
            androidx.databinding.ViewDataBinding r2 = r3.f37500a
            android.view.View r2 = r2.f30564d
            com.apple.android.music.common.actionsheet.H r4 = new com.apple.android.music.common.actionsheet.H
            r4.<init>(r1, r0)
            r2.setOnLongClickListener(r4)
            androidx.databinding.ViewDataBinding r2 = r3.f37500a
            android.view.View r2 = r2.f30564d
            com.apple.android.music.common.actionsheet.I r3 = new com.apple.android.music.common.actionsheet.I
            r3.<init>(r1, r0)
            r2.setOnClickListener(r3)
            return
    }

    private static final boolean populateModel$lambda$6$lambda$5$lambda$4$lambda$2(com.apple.android.music.data.emoji.db.entities.Emoji r1, com.apple.android.music.common.actionsheet.EmojiKeyboardEpoxyController r2, android.view.View r3) {
            boolean r0 = r1.getHasVariation()
            if (r0 == 0) goto L13
            com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r2 = r2.viewModel
            com.apple.android.music.common.views.Y r0 = new com.apple.android.music.common.views.Y
            kotlin.jvm.internal.l.d(r3)
            r0.<init>(r1, r3)
            r2.updateSelectedEmojiKeyVariation(r0)
        L13:
            r1 = 1
            return r1
    }

    private static final void populateModel$lambda$6$lambda$5$lambda$4$lambda$3(com.apple.android.music.common.actionsheet.EmojiKeyboardEpoxyController r0, com.apple.android.music.data.emoji.db.entities.Emoji r1, android.view.View r2) {
            com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r0 = r0.viewModel
            java.lang.String r1 = r1.getEmojiInUnicode()
            r0.updateEmojiKeySelected(r1)
            return
    }

    /* JADX INFO: renamed from: buildModels, reason: avoid collision after fix types in other method */
    public void buildModels2(com.apple.android.music.data.emoji.providermodel.EmojiResult r3) {
            r2 = this;
            if (r3 == 0) goto L19
            java.util.List r0 = r3.getEmojiItems()
            if (r0 == 0) goto L19
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r1 = 1
            r0 = r0 ^ r1
            if (r0 != r1) goto L19
            java.util.List r0 = r3.getEmojiItems()
            r2.populateModel(r0)
        L19:
            if (r3 == 0) goto L51
            java.util.List r3 = r3.getEmojiGroups()
            if (r3 == 0) goto L51
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L27:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L51
            java.lang.Object r0 = r3.next()
            com.apple.android.music.data.emoji.db.entities.EmojiGroup r0 = (com.apple.android.music.data.emoji.db.entities.EmojiGroup) r0
            java.util.List r0 = r0.getSubGroups()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L3d:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L27
            java.lang.Object r1 = r0.next()
            com.apple.android.music.data.emoji.db.entities.EmojiSubGroup r1 = (com.apple.android.music.data.emoji.db.entities.EmojiSubGroup) r1
            java.util.List r1 = r1.getEmojis()
            r2.populateModel(r1)
            goto L3d
        L51:
            return
    }

    @Override // com.airbnb.epoxy.TypedEpoxyController
    public /* bridge */ /* synthetic */ void buildModels(com.apple.android.music.data.emoji.providermodel.EmojiResult r1) {
            r0 = this;
            com.apple.android.music.data.emoji.providermodel.EmojiResult r1 = (com.apple.android.music.data.emoji.providermodel.EmojiResult) r1
            r0.buildModels2(r1)
            return
    }

    public final android.content.Context getContext() {
            r0 = this;
            android.content.Context r0 = r0.context
            return r0
    }
}
