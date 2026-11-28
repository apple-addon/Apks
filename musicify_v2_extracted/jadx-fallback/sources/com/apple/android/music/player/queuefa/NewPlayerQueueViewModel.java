package com.apple.android.music.player.queuefa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J3\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001d\u001a\u00020\u00062\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u001c0\t¢\u0006\u0004\b\u001d\u0010\u001eJ;\u0010!\u001a\u00020\u00062\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000e¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00062\b\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00172\b\u0010(\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b)\u0010*J\u001f\u0010,\u001a\u00020\u00062\b\u0010+\u001a\u0004\u0018\u00010#2\u0006\u0010'\u001a\u00020\u0017¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010.R\u001c\u00100\u001a\n /*\u0004\u0018\u00010#0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R \u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\t028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020#028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00104R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020#028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00104R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020#028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00104R \u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\t028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00104R\u0016\u0010\u001f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u00108R\u0016\u0010 \u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u00108R\u0016\u00109\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010;\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00108R#\u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\t028\u0006¢\u0006\f\n\u0004\b<\u00104\u001a\u0004\b=\u0010>¨\u0006?"}, d2 = {"Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;", "Landroidx/lifecycle/b0;", "Lea/d;", "stringResource", "<init>", "(Lea/d;)V", "", "updateDataItems", "()V", "", "Lfa/e;", "queueItems", "Lcom/apple/android/music/player/e1;", "controller", "", "isRepeatOn", "Lfa/a;", "decorateQueueItems", "(Ljava/util/List;Lcom/apple/android/music/player/e1;Z)Ljava/util/List;", "items", "isAutoPlayOn", "addHeadersInEachSection", "(Ljava/util/List;ZZ)Ljava/util/List;", "", "type", "Lfa/c;", "getHeaderItemByType", "(I)Lfa/c;", "Lfa/d;", "updateHistory", "(Ljava/util/List;)V", "hasQueueSection", "hasMultipleContainers", "updateQueue", "(Ljava/util/List;Lcom/apple/android/music/player/e1;ZZZ)V", "", "title", "updateContinuePlayingSubtitle", "(Ljava/lang/String;)V", "repeatableSongsCount", "currentTrackNumber", "updateNumberOfMoreSongsTitle", "(ILjava/lang/Integer;)V", "containerTitle", "updateRepeatModeTitle", "(Ljava/lang/String;I)V", "Lea/d;", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "Landroidx/lifecycle/MutableLiveData;", "historyItems", "Landroidx/lifecycle/MutableLiveData;", "continuePlayingSubtitle", "numberOfMoreSongsTitle", "repeatModeTitle", "Z", "numOfQueuedSongs", "I", "onlyHasAutoplayItems", "dataItems", "getDataItems", "()Landroidx/lifecycle/MutableLiveData;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NewPlayerQueueViewModel extends androidx.lifecycle.b0 {
    public static final int $stable = 8;
    private final java.lang.String TAG;
    private final androidx.lifecycle.MutableLiveData<java.lang.String> continuePlayingSubtitle;
    private final androidx.lifecycle.MutableLiveData<java.util.List<p121fa.a>> dataItems;
    private boolean hasMultipleContainers;
    private boolean hasQueueSection;
    private final androidx.lifecycle.MutableLiveData<java.util.List<p121fa.a>> historyItems;
    private int numOfQueuedSongs;
    private final androidx.lifecycle.MutableLiveData<java.lang.String> numberOfMoreSongsTitle;
    private boolean onlyHasAutoplayItems;
    private final androidx.lifecycle.MutableLiveData<java.util.List<p121fa.a>> queueItems;
    private final androidx.lifecycle.MutableLiveData<java.lang.String> repeatModeTitle;
    private final p100ea.d stringResource;

    public NewPlayerQueueViewModel(p100ea.d r2) {
            r1 = this;
            java.lang.String r0 = "stringResource"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.stringResource = r2
            java.lang.String r2 = "NewPlayerQueueViewModel"
            r1.TAG = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            bi.x r0 = p042bi.x.f36258a
            r2.<init>(r0)
            r1.historyItems = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.continuePlayingSubtitle = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.numberOfMoreSongsTitle = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.repeatModeTitle = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>(r0)
            r1.queueItems = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.dataItems = r2
            return
    }

    private final java.util.List<p121fa.a> addHeadersInEachSection(java.util.List<p121fa.e> r8, boolean r9, boolean r10) {
            r7 = this;
            r0 = 0
            r7.numOfQueuedSongs = r0
            boolean r1 = r8.isEmpty()
            if (r1 == 0) goto Lc
            bi.x r7 = p042bi.x.f36258a
            return r7
        Lc:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.lang.Object r2 = p042bi.v.b0(r8)
            fa.e r2 = (p121fa.e) r2
            int r2 = r2.f58061a
            r3 = 9
            if (r2 != r3) goto L29
            r3 = 7
            fa.c r3 = r7.getHeaderItemByType(r3)
            r1.add(r3)
            r3 = 1
            r7.onlyHasAutoplayItems = r3
            goto L32
        L29:
            fa.c r3 = r7.getHeaderItemByType(r2)
            r1.add(r3)
            r7.onlyHasAutoplayItems = r0
        L32:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
        L37:
            int r4 = r8.size()
            r5 = 4
            if (r0 >= r4) goto L66
            java.lang.Object r4 = r8.get(r0)
            fa.e r4 = (p121fa.e) r4
            int r6 = r4.f58061a
            if (r6 != r2) goto L4e
            r3.add(r4)
            int r0 = r0 + 1
            goto L37
        L4e:
            r1.addAll(r3)
            if (r2 != r5) goto L59
            int r2 = r3.size()
            r7.numOfQueuedSongs = r2
        L59:
            r3.clear()
            int r2 = r4.f58061a
            fa.c r4 = r7.getHeaderItemByType(r2)
            r1.add(r4)
            goto L37
        L66:
            boolean r8 = r3.isEmpty()
            if (r8 != 0) goto L77
            r1.addAll(r3)
            if (r2 != r5) goto L77
            int r8 = r3.size()
            r7.numOfQueuedSongs = r8
        L77:
            if (r9 == 0) goto L83
            fa.g r8 = new fa.g
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r7.repeatModeTitle
            r8.<init>(r0)
            r1.add(r8)
        L83:
            if (r10 != 0) goto L91
            if (r9 != 0) goto L91
            fa.f r8 = new fa.f
            androidx.lifecycle.MutableLiveData<java.lang.String> r7 = r7.numberOfMoreSongsTitle
            r8.<init>(r7)
            r1.add(r8)
        L91:
            return r1
    }

    private final java.util.List<p121fa.a> decorateQueueItems(java.util.List<p121fa.e> r8, com.apple.android.music.player.e1 r9, boolean r10) {
            r7 = this;
            com.apple.android.music.player.Y0 r9 = r9.f46401V
            int r0 = r9.f46293H
            r1 = 1
            r2 = 0
            if (r0 == 0) goto La
            r0 = r1
            goto Lb
        La:
            r0 = r2
        Lb:
            int r9 = r9.f46294L
            r3 = 2
            if (r9 != r3) goto L12
            r9 = r1
            goto L13
        L12:
            r9 = r2
        L13:
            int r3 = r8.size()
            java.util.List r8 = r8.subList(r1, r3)
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r8 = r8.iterator()
        L26:
            boolean r4 = r8.hasNext()
            if (r4 == 0) goto L51
            java.lang.Object r4 = r8.next()
            r5 = r4
            fa.e r5 = (p121fa.e) r5
            z3.w r5 = r5.f58065b
            z3.y r5 = r5.f86992d
            android.os.Bundle r5 = r5.f87167J
            if (r5 == 0) goto L42
            java.lang.String r6 = "com.apple.android.music.playback.metadata.METADATA_KEY_IS_FROM_CONTINUOUS_PLAYBACK"
            boolean r5 = r5.getBoolean(r6, r2)
            goto L43
        L42:
            r5 = r2
        L43:
            if (r5 == 0) goto L4a
            if (r0 != 0) goto L48
            goto L4a
        L48:
            r5 = r2
            goto L4b
        L4a:
            r5 = r1
        L4b:
            if (r5 == 0) goto L26
            r3.add(r4)
            goto L26
        L51:
            java.util.List r7 = r7.addHeadersInEachSection(r3, r10, r9)
            return r7
    }

    private final p121fa.c getHeaderItemByType(int r3) {
            r2 = this;
            r0 = 4
            if (r3 == r0) goto L20
            r1 = 7
            if (r3 == r1) goto L18
            r2 = 9
            if (r3 != r2) goto L12
            fa.c r2 = new fa.c
            r3 = 8
            r2.<init>(r3, r0)
            return r2
        L12:
            java.lang.Exception r2 = new java.lang.Exception
            r2.<init>()
            throw r2
        L18:
            fa.b r3 = new fa.b
            androidx.lifecycle.MutableLiveData<java.lang.String> r2 = r2.continuePlayingSubtitle
            r3.<init>(r2)
            return r3
        L20:
            fa.c r2 = new fa.c
            r3 = 3
            r0 = 2
            r2.<init>(r3, r0)
            return r2
    }

    private final void updateDataItems() {
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            androidx.lifecycle.MutableLiveData<java.util.List<fa.a>> r1 = r3.historyItems
            java.lang.Object r1 = r1.getValue()
            java.util.List r1 = (java.util.List) r1
            bi.x r2 = p042bi.x.f36258a
            if (r1 == 0) goto L14
            java.util.Collection r1 = (java.util.Collection) r1
            goto L15
        L14:
            r1 = r2
        L15:
            r0.addAll(r1)
            androidx.lifecycle.MutableLiveData<java.util.List<fa.a>> r1 = r3.queueItems
            java.lang.Object r1 = r1.getValue()
            java.util.Collection r1 = (java.util.Collection) r1
            if (r1 == 0) goto L3a
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L29
            goto L3a
        L29:
            androidx.lifecycle.MutableLiveData<java.util.List<fa.a>> r1 = r3.queueItems
            java.lang.Object r1 = r1.getValue()
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L36
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
        L36:
            r0.addAll(r2)
            goto L44
        L3a:
            fa.a r1 = new fa.a
            r2 = 11
            r1.<init>(r2)
            r0.add(r1)
        L44:
            androidx.lifecycle.MutableLiveData<java.util.List<fa.a>> r3 = r3.dataItems
            r3.setValue(r0)
            return
    }

    public final androidx.lifecycle.MutableLiveData<java.util.List<p121fa.a>> getDataItems() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.util.List<fa.a>> r0 = r0.dataItems
            return r0
    }

    public final void updateContinuePlayingSubtitle(java.lang.String r2) {
            r1 = this;
            boolean r0 = r1.onlyHasAutoplayItems
            if (r0 == 0) goto L10
            androidx.lifecycle.MutableLiveData<java.lang.String> r2 = r1.continuePlayingSubtitle
            ea.d r1 = r1.stringResource
            java.lang.String r1 = r1.b()
            r2.setValue(r1)
            return
        L10:
            if (r2 == 0) goto L25
            int r0 = r2.length()
            if (r0 != 0) goto L19
            goto L25
        L19:
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r1.continuePlayingSubtitle
            ea.d r1 = r1.stringResource
            java.lang.String r1 = r1.a(r2)
            r0.setValue(r1)
            return
        L25:
            androidx.lifecycle.MutableLiveData<java.lang.String> r1 = r1.continuePlayingSubtitle
            java.lang.String r2 = ""
            r1.setValue(r2)
            return
    }

    public final void updateHistory(java.util.List<p121fa.d> r2) {
            r1 = this;
            java.lang.String r0 = "items"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.lifecycle.MutableLiveData<java.util.List<fa.a>> r0 = r1.historyItems
            r0.setValue(r2)
            r1.updateDataItems()
            return
    }

    public final void updateNumberOfMoreSongsTitle(int r3, java.lang.Integer r4) {
            r2 = this;
            java.lang.String r0 = ""
            if (r4 != 0) goto La
            androidx.lifecycle.MutableLiveData<java.lang.String> r2 = r2.numberOfMoreSongsTitle
            r2.setValue(r0)
            return
        La:
            int r4 = r4.intValue()
            int r3 = r3 - r4
            int r4 = r3 + 1
            r1 = 100
            if (r4 <= r1) goto L23
            int r3 = r3 + (-99)
            androidx.lifecycle.MutableLiveData<java.lang.String> r4 = r2.numberOfMoreSongsTitle
            ea.d r2 = r2.stringResource
            java.lang.String r2 = r2.e(r3)
            r4.setValue(r2)
            return
        L23:
            androidx.lifecycle.MutableLiveData<java.lang.String> r2 = r2.numberOfMoreSongsTitle
            r2.setValue(r0)
            return
    }

    public final void updateQueue(java.util.List<p121fa.e> r2, com.apple.android.music.player.e1 r3, boolean r4, boolean r5, boolean r6) {
            r1 = this;
            java.lang.String r0 = "items"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "controller"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.hasQueueSection = r5
            r1.hasMultipleContainers = r6
            androidx.lifecycle.MutableLiveData<java.util.List<fa.a>> r5 = r1.queueItems
            java.util.List r2 = r1.decorateQueueItems(r2, r3, r4)
            r5.setValue(r2)
            r1.updateDataItems()
            return
    }

    public final void updateRepeatModeTitle(java.lang.String r8, int r9) {
            r7 = this;
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r7.repeatModeTitle
            ea.d r1 = r7.stringResource
            boolean r2 = r7.hasQueueSection
            boolean r3 = r7.hasMultipleContainers
            int r6 = r7.numOfQueuedSongs
            r4 = r8
            r5 = r9
            java.lang.String r7 = r1.d(r2, r3, r4, r5, r6)
            r0.setValue(r7)
            return
    }
}
