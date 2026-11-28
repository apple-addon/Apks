package com.apple.android.music.common.actionsheet.lyrics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 42\u00020\u0001:\u00015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0015\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00120\u00110\n¢\u0006\u0004\b\u0015\u0010\rJ\u0019\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\n¢\u0006\u0004\b\u0018\u0010\rJ\u0013\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010$\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!2\b\u0010#\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b$\u0010%J!\u0010(\u001a\u00020\u00172\b\u0010&\u001a\u0004\u0018\u00010\u00172\b\u0010'\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b(\u0010)R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00170*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R \u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R,\u00102\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00120\u00110/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00101R\u001c\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00101¨\u00066"}, d2 = {"Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "clearState", "()V", "onCleared", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;", "getSongInfoLiveResult", "()Landroidx/lifecycle/H;", "songInfoPtr", "setSongInfo", "(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;)V", "Lcom/apple/android/music/player/viewmodel/a;", "Lcom/apple/android/music/common/T0;", "Lkotlin/Function0;", "", "getInteractionLiveResult", "Ljava/util/SortedSet;", "", "getLiveSelectedLines", "getSelectedLyricLines", "()Ljava/util/SortedSet;", "lineId", "", "canAddToSelection", "notifyObservers", "toggleSelectedLine", "(IZZ)Z", "Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;", "songInfo", "initialSelectedLine", "buildCharacterCounts", "(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;Ljava/lang/Integer;)V", "from", "to", "sumCharacterCount", "(Ljava/lang/Integer;Ljava/lang/Integer;)I", "", "mCharCounts", "Ljava/util/List;", "mSelectedLines", "Ljava/util/SortedSet;", "Landroidx/lifecycle/MutableLiveData;", "mLiveSelectedLines", "Landroidx/lifecycle/MutableLiveData;", "mLiveResult", "mLiveSongInfo", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShareLyricsLineStateViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.common.actionsheet.lyrics.ShareLyricsLineStateViewModel.a Companion = null;
    private static final java.lang.String TAG = "ShareLyricsLineStateViewModel";
    private final java.util.List<java.lang.Integer> mCharCounts;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.player.viewmodel.a<com.apple.android.music.common.T0<p308oi.a<java.lang.Object>>>> mLiveResult;
    private final androidx.lifecycle.MutableLiveData<java.util.SortedSet<java.lang.Integer>> mLiveSelectedLines;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr> mLiveSongInfo;
    private final java.util.SortedSet<java.lang.Integer> mSelectedLines;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsLineStateViewModel$a r0 = new com.apple.android.music.common.actionsheet.lyrics.ShareLyricsLineStateViewModel$a
            r0.<init>()
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsLineStateViewModel.Companion = r0
            return
    }

    public ShareLyricsLineStateViewModel(android.app.Application r2) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.mCharCounts = r2
            r2 = 0
            java.lang.Integer[] r2 = new java.lang.Integer[r2]
            java.util.TreeSet r0 = new java.util.TreeSet
            r0.<init>()
            p042bi.n.h0(r2, r0)
            r1.mSelectedLines = r0
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>(r0)
            r1.mLiveSelectedLines = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.mLiveResult = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.mLiveSongInfo = r2
            return
    }

    public static /* synthetic */ boolean a(int r0, java.lang.Integer r1) {
            boolean r0 = toggleSelectedLine$lambda$0(r0, r1)
            return r0
    }

    public static /* synthetic */ kotlin.Unit b(com.apple.android.music.common.actionsheet.lyrics.ShareLyricsLineStateViewModel r0, int r1) {
            kotlin.Unit r0 = toggleSelectedLine$lambda$1(r0, r1)
            return r0
    }

    private final void clearState() {
            r2 = this;
            java.util.List<java.lang.Integer> r0 = r2.mCharCounts
            r0.clear()
            java.util.SortedSet<java.lang.Integer> r0 = r2.mSelectedLines
            r0.clear()
            androidx.lifecycle.MutableLiveData<java.util.SortedSet<java.lang.Integer>> r0 = r2.mLiveSelectedLines
            java.util.SortedSet<java.lang.Integer> r1 = r2.mSelectedLines
            r0.setValue(r1)
            androidx.lifecycle.MutableLiveData<com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr> r2 = r2.mLiveSongInfo
            r0 = 0
            r2.setValue(r0)
            return
    }

    public static /* synthetic */ boolean toggleSelectedLine$default(com.apple.android.music.common.actionsheet.lyrics.ShareLyricsLineStateViewModel r0, int r1, boolean r2, boolean r3, int r4, java.lang.Object r5) {
            r4 = r4 & 4
            if (r4 == 0) goto L5
            r3 = 1
        L5:
            boolean r0 = r0.toggleSelectedLine(r1, r2, r3)
            return r0
    }

    private static final boolean toggleSelectedLine$lambda$0(int r0, java.lang.Integer r1) {
            if (r1 != 0) goto L3
            goto L9
        L3:
            int r1 = r1.intValue()
            if (r1 == r0) goto Lb
        L9:
            r0 = 1
            return r0
        Lb:
            r0 = 0
            return r0
    }

    private static final kotlin.Unit toggleSelectedLine$lambda$1(com.apple.android.music.common.actionsheet.lyrics.ShareLyricsLineStateViewModel r1, int r2) {
            java.util.SortedSet<java.lang.Integer> r0 = r1.mSelectedLines
            r0.clear()
            java.util.SortedSet<java.lang.Integer> r0 = r1.mSelectedLines
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.add(r2)
            androidx.lifecycle.MutableLiveData<java.util.SortedSet<java.lang.Integer>> r2 = r1.mLiveSelectedLines
            java.util.SortedSet<java.lang.Integer> r1 = r1.mSelectedLines
            r2.postValue(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    public final void buildCharacterCounts(com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoNative r7, java.lang.Integer r8) {
            r6 = this;
            java.lang.String r0 = "songInfo"
            kotlin.jvm.internal.l.g(r7, r0)
            java.util.List<java.lang.Integer> r0 = r6.mCharCounts
            r0.clear()
            com.apple.android.music.ttml.javanative.model.LyricsSectionVector r7 = r7.getSections()
            com.apple.android.music.ttml.j r0 = new com.apple.android.music.ttml.j
            r0.<init>(r7)
            int r7 = r0.b()
            java.util.List<java.lang.Integer> r1 = r6.mCharCounts
            r2 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r1.add(r3)
            r1 = r2
        L22:
            if (r1 >= r7) goto L52
            com.apple.android.music.ttml.javanative.model.LyricsLine$LyricsLinePtr r3 = r0.a(r1)
            com.apple.android.music.ttml.javanative.model.LyricsLine$LyricsLineNative r3 = r3.get()
            kotlin.jvm.internal.l.d(r3)
            java.lang.String r3 = com.apple.android.music.common.actionsheet.lyrics.a.a(r3)
            java.util.List<java.lang.Integer> r4 = r6.mCharCounts
            java.lang.Object r5 = r4.get(r1)
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            if (r3 == 0) goto L46
            int r3 = r3.length()
            goto L47
        L46:
            r3 = r2
        L47:
            int r5 = r5 + r3
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            r4.add(r3)
            int r1 = r1 + 1
            goto L22
        L52:
            if (r8 == 0) goto L5c
            int r7 = r8.intValue()
            r8 = 1
            r6.toggleSelectedLine(r7, r8, r2)
        L5c:
            return
    }

    public final androidx.lifecycle.H<com.apple.android.music.player.viewmodel.a<com.apple.android.music.common.T0<p308oi.a<java.lang.Object>>>> getInteractionLiveResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.player.viewmodel.a<com.apple.android.music.common.T0<oi.a<java.lang.Object>>>> r0 = r0.mLiveResult
            return r0
    }

    public final androidx.lifecycle.H<java.util.SortedSet<java.lang.Integer>> getLiveSelectedLines() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.util.SortedSet<java.lang.Integer>> r0 = r0.mLiveSelectedLines
            return r0
    }

    public final java.util.SortedSet<java.lang.Integer> getSelectedLyricLines() {
            r0 = this;
            java.util.SortedSet<java.lang.Integer> r0 = r0.mSelectedLines
            return r0
    }

    public final androidx.lifecycle.H<com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr> getSongInfoLiveResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr> r0 = r0.mLiveSongInfo
            return r0
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
            r0 = this;
            super.onCleared()
            r0.clearState()
            return
    }

    public final void setSongInfo(com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr r2) {
            r1 = this;
            java.lang.String r0 = "songInfoPtr"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.lifecycle.MutableLiveData<com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr> r1 = r1.mLiveSongInfo
            r1.setValue(r2)
            return
    }

    public final int sumCharacterCount(java.lang.Integer r4, java.lang.Integer r5) {
            r3 = this;
            r0 = 0
            if (r4 == 0) goto L8
            int r1 = r4.intValue()
            goto L9
        L8:
            r1 = r0
        L9:
            if (r1 < 0) goto L12
            if (r4 == 0) goto L12
            int r4 = r4.intValue()
            goto L13
        L12:
            r4 = r0
        L13:
            java.util.List<java.lang.Integer> r1 = r3.mCharCounts
            int r1 = p042bi.o.s(r1)
            if (r4 > r1) goto L1c
            goto L22
        L1c:
            java.util.List<java.lang.Integer> r4 = r3.mCharCounts
            int r4 = p042bi.o.s(r4)
        L22:
            if (r5 == 0) goto L29
            int r1 = r5.intValue()
            goto L2a
        L29:
            r1 = r0
        L2a:
            if (r1 < 0) goto L32
            if (r5 == 0) goto L32
            int r0 = r5.intValue()
        L32:
            java.util.List<java.lang.Integer> r5 = r3.mCharCounts
            int r5 = p042bi.o.s(r5)
            if (r0 > r5) goto L3b
            goto L41
        L3b:
            java.util.List<java.lang.Integer> r5 = r3.mCharCounts
            int r0 = p042bi.o.s(r5)
        L41:
            if (r4 <= r0) goto L44
            goto L47
        L44:
            r2 = r0
            r0 = r4
            r4 = r2
        L47:
            java.util.List<java.lang.Integer> r5 = r3.mCharCounts
            int r4 = r4 + 1
            int r1 = p042bi.o.s(r5)
            int r4 = java.lang.Math.min(r4, r1)
            java.lang.Object r4 = r5.get(r4)
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            java.util.List<java.lang.Integer> r3 = r3.mCharCounts
            java.lang.Object r3 = r3.get(r0)
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            int r4 = r4 - r3
            return r4
    }

    public final boolean toggleSelectedLine(int r4, boolean r5, boolean r6) {
            r3 = this;
            java.util.SortedSet<java.lang.Integer> r0 = r3.mSelectedLines
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            boolean r0 = r0.contains(r1)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L2e
            java.util.SortedSet<java.lang.Integer> r5 = r3.mSelectedLines
            int r5 = r5.size()
            if (r5 != r2) goto L21
            java.util.SortedSet<java.lang.Integer> r5 = r3.mSelectedLines
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r5.remove(r4)
            goto Lbb
        L21:
            java.util.SortedSet<java.lang.Integer> r5 = r3.mSelectedLines
            com.apple.android.music.common.actionsheet.lyrics.n r0 = new com.apple.android.music.common.actionsheet.lyrics.n
            r0.<init>(r4)
            p042bi.s.J(r5, r0)
        L2b:
            r1 = r2
            goto Lbb
        L2e:
            java.util.SortedSet<java.lang.Integer> r0 = r3.mSelectedLines
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lb0
            if (r5 == 0) goto L80
            java.util.SortedSet<java.lang.Integer> r5 = r3.mSelectedLines
            java.lang.Object r5 = r5.first()
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            if (r4 >= r5) goto L48
            r5 = r4
            goto L55
        L48:
            java.util.SortedSet<java.lang.Integer> r5 = r3.mSelectedLines
            java.lang.Object r5 = r5.last()
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            int r5 = r5 + r2
        L55:
            java.util.SortedSet<java.lang.Integer> r0 = r3.mSelectedLines
            java.lang.Object r0 = r0.first()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r4 >= r0) goto L70
            java.util.SortedSet<java.lang.Integer> r4 = r3.mSelectedLines
            java.lang.Object r4 = r4.first()
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            int r4 = r4 - r2
        L70:
            if (r5 > r4) goto L2b
        L72:
            java.util.SortedSet<java.lang.Integer> r0 = r3.mSelectedLines
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            r0.add(r1)
            if (r5 == r4) goto L2b
            int r5 = r5 + 1
            goto L72
        L80:
            com.apple.android.music.common.actionsheet.lyrics.o r5 = new com.apple.android.music.common.actionsheet.lyrics.o
            r5.<init>(r3, r4)
            java.util.SortedSet<java.lang.Integer> r0 = r3.mSelectedLines
            int r0 = r0.size()
            if (r0 <= r2) goto La0
            androidx.lifecycle.MutableLiveData<com.apple.android.music.player.viewmodel.a<com.apple.android.music.common.T0<oi.a<java.lang.Object>>>> r3 = r3.mLiveResult
            com.apple.android.music.player.viewmodel.a r4 = new com.apple.android.music.player.viewmodel.a
            com.apple.android.music.common.T0 r6 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.CONFIRMATION_REQUIRED
            r2 = 0
            r6.<init>(r0, r5, r2)
            r4.<init>(r6)
            r3.setValue(r4)
            return r1
        La0:
            java.util.SortedSet<java.lang.Integer> r5 = r3.mSelectedLines
            r5.clear()
            java.util.SortedSet<java.lang.Integer> r5 = r3.mSelectedLines
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r5.add(r4)
            goto L2b
        Lb0:
            java.util.SortedSet<java.lang.Integer> r5 = r3.mSelectedLines
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r5.add(r4)
            goto L2b
        Lbb:
            if (r6 == 0) goto Lc4
            androidx.lifecycle.MutableLiveData<java.util.SortedSet<java.lang.Integer>> r4 = r3.mLiveSelectedLines
            java.util.SortedSet<java.lang.Integer> r3 = r3.mSelectedLines
            r4.setValue(r3)
        Lc4:
            return r1
    }
}
