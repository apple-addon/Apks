package com.apple.android.music.common.actionsheet.lyrics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B!\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00022\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0016R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0017R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController;", "Lcom/airbnb/epoxy/Typed2EpoxyController;", "Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;", "Ljava/util/SortedSet;", "", "Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;", "mLineStateViewModel", "Landroid/content/Context;", "mCtx", "Lcom/apple/android/music/common/R0;", "mViewCtrl", "<init>", "(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;Landroid/content/Context;Lcom/apple/android/music/common/R0;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "songInfo", "selectedLines", "buildModels", "(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;Ljava/util/SortedSet;)V", "Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;", "Landroid/content/Context;", "Lcom/apple/android/music/common/R0;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShareLyricsEpoxyController extends com.airbnb.epoxy.Typed2EpoxyController<com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoNative, java.util.SortedSet<java.lang.Integer>> {
    public static final int $stable = 8;
    private final android.content.Context mCtx;
    private com.apple.android.music.common.actionsheet.lyrics.ShareLyricsLineStateViewModel mLineStateViewModel;
    private final com.apple.android.music.common.R0 mViewCtrl;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements com.airbnb.epoxy.b0<com.apple.android.music.C3254b1, com.airbnb.epoxy.AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.lyrics.ShareLyricsEpoxyController f41062a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.ttml.javanative.model.LyricsLine.LyricsLineNative f41063b;

        public a(com.apple.android.music.common.actionsheet.lyrics.ShareLyricsEpoxyController r1, com.apple.android.music.ttml.javanative.model.LyricsLine.LyricsLineNative r2) {
                r0 = this;
                r0.<init>()
                r0.f41062a = r1
                r0.f41063b = r2
                return
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
                r0 = this;
                com.apple.android.music.b1 r1 = (com.apple.android.music.C3254b1) r1
                com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
                r1 = 0
                if (r2 == 0) goto La
                androidx.databinding.ViewDataBinding r2 = r2.f37500a
                goto Lb
            La:
                r2 = r1
            Lb:
                boolean r3 = r2 instanceof p338q8.AbstractC6200xc
                if (r3 == 0) goto L12
                r1 = r2
                q8.xc r1 = (p338q8.AbstractC6200xc) r1
            L12:
                if (r1 == 0) goto L22
                com.apple.android.music.common.actionsheet.lyrics.m r2 = new com.apple.android.music.common.actionsheet.lyrics.m
                com.apple.android.music.common.actionsheet.lyrics.ShareLyricsEpoxyController r3 = r0.f41062a
                com.apple.android.music.ttml.javanative.model.LyricsLine$LyricsLineNative r0 = r0.f41063b
                r2.<init>(r3, r0, r1)
                com.google.android.material.card.MaterialCardView r0 = r1.f73861c0
                r0.setOnClickListener(r2)
            L22:
                return
        }
    }

    public ShareLyricsEpoxyController(com.apple.android.music.common.actionsheet.lyrics.ShareLyricsLineStateViewModel r2, android.content.Context r3, com.apple.android.music.common.R0 r4) {
            r1 = this;
            java.lang.String r0 = "mCtx"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "mViewCtrl"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.mLineStateViewModel = r2
            r1.mCtx = r3
            r1.mViewCtrl = r4
            return
    }

    public static final /* synthetic */ android.content.Context access$getMCtx$p(com.apple.android.music.common.actionsheet.lyrics.ShareLyricsEpoxyController r0) {
            android.content.Context r0 = r0.mCtx
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.common.actionsheet.lyrics.ShareLyricsLineStateViewModel access$getMLineStateViewModel$p(com.apple.android.music.common.actionsheet.lyrics.ShareLyricsEpoxyController r0) {
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsLineStateViewModel r0 = r0.mLineStateViewModel
            return r0
    }

    /* JADX INFO: renamed from: buildModels, reason: avoid collision after fix types in other method */
    public void buildModels2(com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoNative r23, java.util.SortedSet<java.lang.Integer> r24) {
            r22 = this;
            r0 = r22
            r1 = r24
            java.lang.String r2 = "songInfo"
            r3 = r23
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "selectedLines"
            kotlin.jvm.internal.l.g(r1, r2)
            com.apple.android.music.ttml.javanative.model.LyricsSectionVector r2 = r3.getSections()
            com.apple.android.music.ttml.j r4 = new com.apple.android.music.ttml.j
            r4.<init>(r2)
            int r2 = r4.b()
            com.apple.android.music.storeapi.model.BagConfig r5 = H.C1151a.b()
            if (r5 == 0) goto L28
            int r5 = r5.getLyricsShareCharLimit()
            goto L2a
        L28:
            r5 = 149(0x95, float:2.09E-43)
        L2a:
            r6 = 0
            r7 = r6
        L2c:
            if (r7 >= r2) goto L1fe
            com.apple.android.music.ttml.javanative.model.LyricsLine$LyricsLinePtr r8 = r4.a(r7)
            com.apple.android.music.ttml.javanative.model.LyricsLine$LyricsLineNative r8 = r8.get()
            kotlin.jvm.internal.l.d(r8)
            java.lang.String r9 = com.apple.android.music.common.actionsheet.lyrics.a.a(r8)
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsLineStateViewModel r10 = r0.mLineStateViewModel
            if (r10 == 0) goto L59
            boolean r11 = r1.isEmpty()
            if (r11 == 0) goto L48
            goto L59
        L48:
            java.lang.Object r11 = r1.first()
            java.lang.Integer r11 = (java.lang.Integer) r11
            java.lang.Object r12 = r1.last()
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r10 = r10.sumCharacterCount(r11, r12)
            goto L5a
        L59:
            r10 = r6
        L5a:
            boolean r11 = r1.isEmpty()
            r12 = 1
            r13 = 0
            if (r11 == 0) goto L6d
            if (r9 == 0) goto Lc9
            int r11 = r9.length()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r11)
            goto Lc9
        L6d:
            java.lang.Object r11 = r1.first()
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            if (r7 >= r11) goto L99
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsLineStateViewModel r11 = r0.mLineStateViewModel
            if (r11 == 0) goto Lc9
            java.lang.Integer r13 = java.lang.Integer.valueOf(r7)
            java.lang.Object r14 = r1.first()
            java.lang.Number r14 = (java.lang.Number) r14
            int r14 = r14.intValue()
            int r14 = r14 - r12
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            int r11 = r11.sumCharacterCount(r13, r14)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r11)
            goto Lc9
        L99:
            java.lang.Object r11 = r1.last()
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            if (r7 <= r11) goto Lc5
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsLineStateViewModel r11 = r0.mLineStateViewModel
            if (r11 == 0) goto Lc9
            java.lang.Object r13 = r1.last()
            java.lang.Number r13 = (java.lang.Number) r13
            int r13 = r13.intValue()
            int r13 = r13 + r12
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            java.lang.Integer r14 = java.lang.Integer.valueOf(r7)
            int r11 = r11.sumCharacterCount(r13, r14)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r11)
            goto Lc9
        Lc5:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r6)
        Lc9:
            if (r13 == 0) goto Ld0
            int r11 = r13.intValue()
            goto Ld1
        Ld0:
            r11 = r6
        Ld1:
            boolean r13 = r1.isEmpty()
            r14 = 2131166609(0x7f070591, float:1.7947468E38)
            if (r13 != 0) goto L166
            int r13 = r1.size()
            if (r13 == r12) goto L166
            java.lang.Integer r13 = java.lang.Integer.valueOf(r7)
            boolean r13 = r1.contains(r13)
            if (r13 != 0) goto Lec
            goto L166
        Lec:
            java.lang.Object r13 = r1.first()
            java.lang.Integer r13 = (java.lang.Integer) r13
            r15 = 2131166608(0x7f070590, float:1.7947466E38)
            if (r13 != 0) goto Lf8
            goto L122
        Lf8:
            int r13 = r13.intValue()
            if (r13 != r7) goto L122
            android.content.Context r13 = r0.mCtx
            android.content.res.Resources r13 = r13.getResources()
            float r13 = r13.getDimension(r14)
            android.content.Context r14 = r0.mCtx
            android.content.res.Resources r14 = r14.getResources()
            float r14 = r14.getDimension(r15)
            r15 = 2131232800(0x7f080820, float:1.808172E38)
            r16 = 2131232805(0x7f080825, float:1.808173E38)
            r17 = 2132083397(0x7f1502c5, float:1.9806935E38)
        L11b:
            r18 = r2
        L11d:
            r6 = r16
            r12 = r17
            goto L17a
        L122:
            java.lang.Object r13 = r1.last()
            java.lang.Integer r13 = (java.lang.Integer) r13
            if (r13 != 0) goto L12b
            goto L14f
        L12b:
            int r13 = r13.intValue()
            if (r13 != r7) goto L14f
            android.content.Context r13 = r0.mCtx
            android.content.res.Resources r13 = r13.getResources()
            float r13 = r13.getDimension(r15)
            android.content.Context r15 = r0.mCtx
            android.content.res.Resources r15 = r15.getResources()
            float r14 = r15.getDimension(r14)
            r15 = 2131232798(0x7f08081e, float:1.8081715E38)
            r16 = 2131232803(0x7f080823, float:1.8081726E38)
            r17 = 2132083395(0x7f1502c3, float:1.9806931E38)
            goto L11b
        L14f:
            android.content.Context r13 = r0.mCtx
            android.content.res.Resources r13 = r13.getResources()
            float r13 = r13.getDimension(r15)
            r15 = 2131232799(0x7f08081f, float:1.8081717E38)
            r16 = 2131232804(0x7f080824, float:1.8081728E38)
            r17 = 2132083396(0x7f1502c4, float:1.9806933E38)
        L162:
            r18 = r2
            r14 = r13
            goto L11d
        L166:
            android.content.Context r13 = r0.mCtx
            android.content.res.Resources r13 = r13.getResources()
            float r13 = r13.getDimension(r14)
            r15 = 2131232801(0x7f080821, float:1.8081722E38)
            r16 = 2131232802(0x7f080822, float:1.8081724E38)
            r17 = 2132083398(0x7f1502c6, float:1.9806937E38)
            goto L162
        L17a:
            com.apple.android.music.b1 r2 = new com.apple.android.music.b1
            r2.<init>()
            long r19 = r3.getAdamId()
            java.lang.String r3 = java.lang.String.valueOf(r19)
            r19 = r4
            int r4 = r8.getLineId()
            r20 = r10
            r21 = r11
            long r10 = (long) r4
            r2.N(r10, r3)
            r2.t()
            r2.f38341y = r9
            if (r7 != 0) goto L19e
            r3 = 1
            goto L19f
        L19e:
            r3 = 0
        L19f:
            r2.t()
            r2.l = r3
            int r3 = r18 + (-1)
            if (r7 != r3) goto L1aa
            r3 = 1
            goto L1ab
        L1aa:
            r3 = 0
        L1ab:
            r2.t()
            r2.f38340x = r3
            int r3 = r8.getLineId()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            boolean r3 = r1.contains(r3)
            r2.t()
            r2.f38333L = r3
            int r11 = r21 + r20
            if (r11 > r5) goto L1c7
            r3 = 1
            goto L1c8
        L1c7:
            r3 = 0
        L1c8:
            r2.t()
            r2.f38332H = r3
            r2.t()
            r2.f38337U = r15
            r2.t()
            r2.f38338V = r6
            r2.t()
            r2.f38334M = r12
            r2.t()
            r2.f38335Q = r13
            r2.t()
            r2.f38336T = r14
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsEpoxyController$a r3 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsEpoxyController$a
            r3.<init>(r0, r8)
            r2.t()
            r2.f38339k = r3
            r0.add(r2)
            int r7 = r7 + 1
            r3 = r23
            r2 = r18
            r4 = r19
            r6 = 0
            goto L2c
        L1fe:
            return
    }

    @Override // com.airbnb.epoxy.Typed2EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoNative r1, java.util.SortedSet<java.lang.Integer> r2) {
            r0 = this;
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r1 = (com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoNative) r1
            java.util.SortedSet r2 = (java.util.SortedSet) r2
            r0.buildModels2(r1, r2)
            return
    }

    @Override // com.airbnb.epoxy.r
    public void onAttachedToRecyclerView(androidx.recyclerview.widget.RecyclerView r2) {
            r1 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onAttachedToRecyclerView(r2)
            androidx.recyclerview.widget.RecyclerView$n r1 = r2.getLayoutManager()
            boolean r2 = r1 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r2 == 0) goto L13
            androidx.recyclerview.widget.LinearLayoutManager r1 = (androidx.recyclerview.widget.LinearLayoutManager) r1
            goto L14
        L13:
            r1 = 0
        L14:
            if (r1 == 0) goto L19
            r2 = 1
            r1.f33095b0 = r2
        L19:
            return
    }
}
