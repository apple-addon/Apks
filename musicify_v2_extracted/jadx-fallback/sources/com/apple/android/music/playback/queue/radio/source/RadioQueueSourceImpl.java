package com.apple.android.music.playback.queue.radio.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 >2\u00020\u0001:\u0002>?B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\fH\u0016J\u0010\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\fH\u0016J\b\u0010\u0019\u001a\u00020\u0016H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0016H\u0016J\u0012\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002J&\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010&\u001a\u00020 2\b\b\u0002\u0010'\u001a\u00020 H\u0086@¢\u0006\u0002\u0010(J`\u0010)\u001aJ\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020,0+j\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020,`-0*j$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020,0+j\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020,`-`.2\u0006\u0010&\u001a\u00020 2\u0006\u0010/\u001a\u00020 H\u0002J4\u00100\u001a\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020,0+j\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020,`-2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u001bH\u0002J>\u00104\u001a\u00020\u00162\"\u00105\u001a\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020,0+j\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020,`-2\u0006\u00106\u001a\u00020\u00112\b\u00107\u001a\u0004\u0018\u00010,H\u0002J\u0016\u00108\u001a\u00020\u00162\f\u00109\u001a\b\u0012\u0004\u0012\u00020%0$H\u0002J\u0014\u0010:\u001a\u00020\u00162\n\u0010;\u001a\u00060<j\u0002`=H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u00060\u000eR\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00120\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;", "configInformation", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;", "responseParser", "Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;", "backgroundExecutorService", "Ljava/util/concurrent/ExecutorService;", "<init>", "(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;Ljava/util/concurrent/ExecutorService;)V", "listeners", "", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;", "fetchTracksTask", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask;", "trackInfoById", "", "", "", "playbackQueueManager", "Lcom/apple/android/music/playback/queue/PlaybackQueueManager;", "addListener", "", "listener", "removeListener", "fetchItemsIfNeeded", "getDuplicatesAllowed", "", "getSourceType", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;", "release", "getRemainingTracksCount", "", "currentMediaItem", "Lcom/apple/android/music/playback/model/PlayerMediaItem;", "fetchTracks", "", "Lcom/apple/android/music/playback/model/StoreMediaItem;", "reasonType", "numItemsToFetch", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildMapFromPlayerQueue", "Ljava/util/ArrayList;", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "Lkotlin/collections/ArrayList;", "maxQueueSize", "mapFromPlayerQueueItem", "playerQueueItem", "Lcom/apple/android/music/playback/model/PlayerQueueItem;", "shouldSendContainerId", "setMapKeyForPlayerQueueItemValue", "entry", "key", "value", "notifySourceUpdate", "items", "notifySourceError", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Companion", "FetchTracksTask", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RadioQueueSourceImpl implements com.apple.android.music.playback.queue.radio.source.RadioQueueSource {
    public static final com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.Companion Companion = null;
    private static final java.lang.String DEVICE_FORWARDED_HEADER = "X-Apple-Device-Forwarded";
    private static final int MIN_ITEMS_TO_MAINTAIN = 3;
    private static final java.lang.String PRIVATE_LISTENING_HEADER = "X-Apple-Private-Listening";
    private static final java.lang.String TAG = null;
    private final java.util.concurrent.ExecutorService backgroundExecutorService;
    private final com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider configInformation;
    private final com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.FetchTracksTask fetchTracksTask;
    private final java.util.Set<com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener> listeners;
    private final com.apple.android.music.playback.queue.PlaybackQueueManager playbackQueueManager;
    private final com.apple.android.music.playback.queue.radio.parser.ResponseParser responseParser;
    private final java.util.Map<java.lang.String, java.util.Map<?, ?>> trackInfoById;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "Ljava/lang/String;", "MIN_ITEMS_TO_MAINTAIN", "", "PRIVATE_LISTENING_HEADER", "DEVICE_FORWARDED_HEADER", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final java.lang.String getTAG() {
                r0 = this;
                java.lang.String r0 = com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.access$getTAG$cp()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask;", "Ljava/lang/Runnable;", "<init>", "(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;)V", "run", "", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class FetchTracksTask implements java.lang.Runnable {
        final /* synthetic */ com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl this$0;

        public FetchTracksTask(com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        @Override // java.lang.Runnable
        public void run() {
                r12 = this;
                com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl$Companion r0 = com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.Companion
                r0.getTAG()
                kotlin.jvm.internal.D r1 = new kotlin.jvm.internal.D
                r1.<init>()
                kotlin.jvm.internal.D r2 = new kotlin.jvm.internal.D
                r2.<init>()
                java.lang.Class<com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl$FetchTracksTask> r3 = com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.FetchTracksTask.class
                kotlin.jvm.internal.H r4 = kotlin.jvm.internal.G.f62970a
                vi.d r3 = r4.b(r3)
                com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl r4 = r12.this$0
                monitor-enter(r3)
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r5 = com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.access$getConfigInformation$p(r4)     // Catch: java.lang.Throwable -> L30
                int r5 = r5.getReasonType()     // Catch: java.lang.Throwable -> L30
                r6 = 1
                if (r5 == r6) goto L3c
                r7 = 3
                if (r5 == r7) goto L33
                r7 = 6
                if (r5 == r7) goto L3c
                r0.getTAG()     // Catch: java.lang.Throwable -> L30
                r0 = -1
                goto L44
            L30:
                r12 = move-exception
                goto L1b3
            L33:
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r0 = com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.access$getConfigInformation$p(r4)     // Catch: java.lang.Throwable -> L30
                int r0 = r0.getNumTracksToFetch()     // Catch: java.lang.Throwable -> L30
                goto L44
            L3c:
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r0 = com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.access$getConfigInformation$p(r4)     // Catch: java.lang.Throwable -> L30
                int r0 = r0.getMinTracksToMaintain()     // Catch: java.lang.Throwable -> L30
            L44:
                r1.f62967a = r0     // Catch: java.lang.Throwable -> L30
                r0 = 0
                r5 = 0
                r7 = r5
            L49:
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r8 = com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.access$getConfigInformation$p(r4)     // Catch: java.lang.Throwable -> L30
                boolean r8 = r8.hasStreamItem()     // Catch: java.lang.Throwable -> L30
                if (r8 != 0) goto L196
                int r8 = r2.f62967a     // Catch: java.lang.Throwable -> L30
                int r9 = r1.f62967a     // Catch: java.lang.Throwable -> L30
                if (r8 >= r9) goto L196
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r8 = com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.access$getConfigInformation$p(r4)     // Catch: java.lang.Throwable -> L30
                int r8 = r8.getMaxRetryCount()     // Catch: java.lang.Throwable -> L30
                if (r0 >= r8) goto L196
                com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl$FetchTracksTask$run$1$items$1 r7 = new com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl$FetchTracksTask$run$1$items$1     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                r7.<init>(r4, r1, r2, r5)     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                ei.f r8 = p108ei.f.f57341a     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                java.lang.Object r7 = Nj.C1699g.d(r8, r7)     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                java.util.List r7 = (java.util.List) r7     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                int r8 = r2.f62967a     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                int r9 = r7.size()     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                int r8 = r8 + r9
                r2.f62967a = r8     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                com.apple.android.music.playback.queue.radio.parser.ResponseParser r8 = com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.access$getResponseParser$p(r4)     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                java.lang.String r8 = r8.getStationHash()     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                if (r8 == 0) goto Lbe
                int r8 = r8.length()     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                if (r8 != 0) goto L8a
                goto Lbe
            L8a:
                com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl$Companion r8 = com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.Companion     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                r8.getTAG()     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                com.apple.android.music.playback.queue.radio.parser.ResponseParser r8 = com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.access$getResponseParser$p(r4)     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                r8.getStationHash()     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                java.util.Set r8 = com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.access$getListeners$p(r4)     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                java.lang.Iterable r8 = (java.lang.Iterable) r8     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                java.util.Iterator r8 = r8.iterator()     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
            La0:
                boolean r9 = r8.hasNext()     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                if (r9 == 0) goto Lbe
                java.lang.Object r9 = r8.next()     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource$Listener r9 = (com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener) r9     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                com.apple.android.music.playback.queue.radio.parser.ResponseParser r10 = com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.access$getResponseParser$p(r4)     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                java.lang.String r10 = r10.getStationHash()     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                r9.onStationHashChanged(r10)     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                goto La0
            Lb8:
                r0 = move-exception
                goto L177
            Lbb:
                r7 = move-exception
                goto L18b
            Lbe:
                com.apple.android.music.playback.queue.radio.parser.ResponseParser r8 = com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.access$getResponseParser$p(r4)     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                java.lang.String r8 = r8.getStationId()     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                if (r8 == 0) goto Lfd
                int r8 = r8.length()     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                if (r8 != 0) goto Lcf
                goto Lfd
            Lcf:
                com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl$Companion r8 = com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.Companion     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                r8.getTAG()     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                com.apple.android.music.playback.queue.radio.parser.ResponseParser r8 = com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.access$getResponseParser$p(r4)     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                r8.getStationId()     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                java.util.Set r8 = com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.access$getListeners$p(r4)     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                java.lang.Iterable r8 = (java.lang.Iterable) r8     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                java.util.Iterator r8 = r8.iterator()     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
            Le5:
                boolean r9 = r8.hasNext()     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                if (r9 == 0) goto Lfd
                java.lang.Object r9 = r8.next()     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource$Listener r9 = (com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener) r9     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                com.apple.android.music.playback.queue.radio.parser.ResponseParser r10 = com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.access$getResponseParser$p(r4)     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                java.lang.String r10 = r10.getStationId()     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                r9.onStationIdChanged(r10)     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                goto Le5
            Lfd:
                com.apple.android.music.playback.queue.radio.parser.ResponseParser r8 = com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.access$getResponseParser$p(r4)     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                java.util.Map r8 = r8.getTrackInfoById()     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                boolean r8 = r8.isEmpty()     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                if (r8 != 0) goto L12d
                java.util.Set r8 = com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.access$getListeners$p(r4)     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                java.lang.Iterable r8 = (java.lang.Iterable) r8     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                java.util.Iterator r8 = r8.iterator()     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
            L115:
                boolean r9 = r8.hasNext()     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                if (r9 == 0) goto L12d
                java.lang.Object r9 = r8.next()     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource$Listener r9 = (com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener) r9     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                com.apple.android.music.playback.queue.radio.parser.ResponseParser r10 = com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.access$getResponseParser$p(r4)     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                java.util.Map r10 = r10.getTrackInfoById()     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                r9.onStationTrackInfoChanged(r10)     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                goto L115
            L12d:
                com.apple.android.music.playback.queue.radio.parser.ResponseParser r8 = com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.access$getResponseParser$p(r4)     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                com.apple.android.music.playback.model.RadioMediaItem r8 = r8.getStreamItem()     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                if (r8 == 0) goto L169
                com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl$Companion r8 = com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.Companion     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                r8.getTAG()     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                com.apple.android.music.playback.queue.radio.parser.ResponseParser r8 = com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.access$getResponseParser$p(r4)     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                com.apple.android.music.playback.model.RadioMediaItem r8 = r8.getStreamItem()     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                java.util.Objects.toString(r8)     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                java.util.Set r8 = com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.access$getListeners$p(r4)     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                java.lang.Iterable r8 = (java.lang.Iterable) r8     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                java.util.Iterator r8 = r8.iterator()     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
            L151:
                boolean r9 = r8.hasNext()     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                if (r9 == 0) goto L169
                java.lang.Object r9 = r8.next()     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource$Listener r9 = (com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener) r9     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                com.apple.android.music.playback.queue.radio.parser.ResponseParser r10 = com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.access$getResponseParser$p(r4)     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                com.apple.android.music.playback.model.RadioMediaItem r10 = r10.getStreamItem()     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                r9.onRadioStreamItemChanged(r10)     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                goto L151
            L169:
                r8 = r7
                java.util.Collection r8 = (java.util.Collection) r8     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                boolean r8 = r8.isEmpty()     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
                if (r8 != 0) goto L175
                com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.access$notifySourceUpdate(r4, r7)     // Catch: java.lang.Throwable -> L30 com.apple.android.music.playback.model.HTTPErrorException -> Lb8 com.apple.android.music.playback.model.ErrorConditionException -> Lbb
            L175:
                r7 = r5
                goto L193
            L177:
                com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl$Companion r7 = com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.Companion     // Catch: java.lang.Throwable -> L30
                r7.getTAG()     // Catch: java.lang.Throwable -> L30
                android.util.Log.getStackTraceString(r0)     // Catch: java.lang.Throwable -> L30
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r7 = com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.access$getConfigInformation$p(r4)     // Catch: java.lang.Throwable -> L30
                int r7 = r7.getMaxRetryCount()     // Catch: java.lang.Throwable -> L30
                r11 = r7
                r7 = r0
                r0 = r11
                goto L193
            L18b:
                com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl$Companion r8 = com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.Companion     // Catch: java.lang.Throwable -> L30
                r8.getTAG()     // Catch: java.lang.Throwable -> L30
                android.util.Log.getStackTraceString(r7)     // Catch: java.lang.Throwable -> L30
            L193:
                int r0 = r0 + r6
                goto L49
            L196:
                kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L30
                monitor-exit(r3)
                if (r7 == 0) goto L1a0
                com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl r0 = r12.this$0
                com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.access$notifySourceError(r0, r7)
            L1a0:
                int r0 = r2.f62967a
                int r1 = r1.f62967a
                if (r0 < r1) goto L1b2
                com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl$Companion r0 = com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.Companion
                r0.getTAG()
                com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl r12 = r12.this$0
                bi.x r0 = p042bi.x.f36258a
                com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.access$notifySourceUpdate(r12, r0)
            L1b2:
                return
            L1b3:
                monitor-exit(r3)
                throw r12
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl$fetchTracks$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl", f = "RadioQueueSourceImpl.kt", l = {126}, m = "fetchTracks")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl this$0;

        public AnonymousClass1(com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.fetchTracks(r0, r0, r1)
                return r1
        }
    }

    static {
            com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl$Companion r0 = new com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.Companion = r0
            java.lang.String r0 = "RadioQueueSourceImpl"
            com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.TAG = r0
            return
    }

    public RadioQueueSourceImpl(com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider r2, com.apple.android.music.playback.queue.radio.parser.ResponseParser r3, java.util.concurrent.ExecutorService r4) {
            r1 = this;
            java.lang.String r0 = "configInformation"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "responseParser"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "backgroundExecutorService"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.configInformation = r2
            r1.responseParser = r3
            r1.backgroundExecutorService = r4
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r3.<init>()
            r1.listeners = r3
            com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl$FetchTracksTask r3 = new com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl$FetchTracksTask
            r3.<init>(r1)
            r1.fetchTracksTask = r3
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            r1.trackInfoById = r3
            com.apple.android.music.playback.queue.PlaybackQueueManager r2 = r2.playbackQueueManager()
            r1.playbackQueueManager = r2
            return
    }

    public static final /* synthetic */ com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider access$getConfigInformation$p(com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl r0) {
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r0 = r0.configInformation
            return r0
    }

    public static final /* synthetic */ java.util.Set access$getListeners$p(com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl r0) {
            java.util.Set<com.apple.android.music.playback.queue.radio.source.RadioQueueSource$Listener> r0 = r0.listeners
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.playback.queue.radio.parser.ResponseParser access$getResponseParser$p(com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl r0) {
            com.apple.android.music.playback.queue.radio.parser.ResponseParser r0 = r0.responseParser
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.TAG
            return r0
    }

    public static final /* synthetic */ void access$notifySourceError(com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl r0, java.lang.Exception r1) {
            r0.notifySourceError(r1)
            return
    }

    public static final /* synthetic */ void access$notifySourceUpdate(com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl r0, java.util.List r1) {
            r0.notifySourceUpdate(r1)
            return
    }

    private final java.util.ArrayList<java.util.HashMap<java.lang.String, java.lang.Object>> buildMapFromPlayerQueue(int r9, int r10) {
            r8 = this;
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r0 = r8.configInformation
            int r0 = r0.getInitialReasonType()
            r1 = 6
            if (r0 == r1) goto Lf
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            return r8
        Lf:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.apple.android.music.playback.queue.PlaybackQueueManager r1 = r8.playbackQueueManager
            int r1 = r1.getCurrentIndex()
            r2 = 1
            int r10 = r10 - r2
            int r10 = r1 - r10
            r3 = 0
            int r10 = java.lang.Math.max(r3, r10)
            if (r10 > r1) goto Laf
        L25:
            com.apple.android.music.playback.queue.PlaybackQueueManager r3 = r8.playbackQueueManager
            com.apple.android.music.playback.model.PlayerQueueItem r3 = r3.getItemAtIndex(r10)
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r4 = r8.configInformation
            com.apple.android.music.playback.queue.PlaybackQueueManager r4 = r4.playbackQueueManager()
            java.lang.String r4 = r4.getFeatureNameAtIndex(r10)
            if (r4 == 0) goto L42
            java.lang.String r5 = "library / songs"
            boolean r4 = Gj.A.F(r4, r5, r2)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            goto L43
        L42:
            r4 = 0
        L43:
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            r6 = 3
            if (r9 != r6) goto L9a
            kotlin.jvm.internal.l.d(r3)
            com.apple.android.music.playback.model.PlayerMediaItem r4 = r3.getItem()
            java.lang.String r4 = r4.getPlaybackStoreId()
            java.lang.String r6 = "getPlaybackStoreId(...)"
            kotlin.jvm.internal.l.f(r4, r6)
            long r6 = java.lang.Long.parseLong(r4)
            java.lang.Long r4 = java.lang.Long.valueOf(r6)
            java.lang.String r6 = "id"
            r5.put(r6, r4)
            if (r10 != r1) goto L71
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            java.lang.String r6 = "is-current-track"
            r5.put(r6, r4)
        L71:
            java.util.Map<java.lang.String, java.util.Map<?, ?>> r4 = r8.trackInfoById
            com.apple.android.music.playback.model.PlayerMediaItem r6 = r3.getItem()
            java.lang.String r6 = r6.getSubscriptionStoreId()
            boolean r4 = r4.containsKey(r6)
            if (r4 == 0) goto La6
            java.util.Map<java.lang.String, java.util.Map<?, ?>> r4 = r8.trackInfoById
            com.apple.android.music.playback.model.PlayerMediaItem r3 = r3.getItem()
            java.lang.String r3 = r3.getSubscriptionStoreId()
            java.lang.Object r3 = r4.get(r3)
            kotlin.jvm.internal.l.d(r3)
            java.util.Map r3 = (java.util.Map) r3
            java.lang.String r4 = "track-info"
            r5.put(r4, r3)
            goto La6
        L9a:
            if (r3 == 0) goto La6
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            java.util.HashMap r5 = r8.mapFromPlayerQueueItem(r3, r4)
        La6:
            r0.add(r5)
            if (r10 == r1) goto Laf
            int r10 = r10 + 1
            goto L25
        Laf:
            return r0
    }

    public static /* synthetic */ java.lang.Object fetchTracks$default(com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl r0, int r1, int r2, kotlin.coroutines.Continuation r3, int r4, java.lang.Object r5) throws java.io.IOException {
            r4 = r4 & 2
            if (r4 == 0) goto L5
            r2 = -1
        L5:
            java.lang.Object r0 = r0.fetchTracks(r1, r2, r3)
            return r0
    }

    private final int getRemainingTracksCount(com.apple.android.music.playback.model.PlayerMediaItem r6) {
            r5 = this;
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r0 = r5.configInformation
            int r0 = r0.getStartItemIndex()
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r1 = r5.configInformation
            int r1 = r1.getCurrentIndex()
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r2 = r5.configInformation
            android.database.Cursor r2 = r2.getCursor()
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r5 = r5.configInformation
            int r5 = r5.getRemovedTracksCount()
            r3 = -1
            r4 = 0
            if (r0 != r3) goto L1d
            goto L22
        L1d:
            int r1 = r1 - r0
            int r1 = java.lang.Math.max(r4, r1)
        L22:
            if (r6 == 0) goto L2c
            boolean r6 = r6.isFromContinuousPlayback()
            if (r6 == 0) goto L2c
            int r1 = r1 + 1
        L2c:
            if (r2 == 0) goto L32
            int r4 = r2.getCount()
        L32:
            int r4 = r4 - r1
            int r4 = r4 - r5
            if (r2 == 0) goto L3f
            int r5 = r2.getCount()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            goto L41
        L3f:
            java.lang.String r5 = "NULL"
        L41:
            r5.toString()
            return r4
    }

    private final java.util.HashMap<java.lang.String, java.lang.Object> mapFromPlayerQueueItem(com.apple.android.music.playback.model.PlayerQueueItem r6, boolean r7) {
            r5 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r6.getItem()
            java.lang.String r1 = r1.getAlbumArtistName()
            java.lang.String r2 = "album-artist"
            r5.setMapKeyForPlayerQueueItemValue(r0, r2, r1)
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r6.getItem()
            java.lang.String r1 = r1.getArtistName()
            java.lang.String r2 = "artist-name"
            r5.setMapKeyForPlayerQueueItemValue(r0, r2, r1)
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r6.getItem()
            java.lang.String r1 = r1.getComposerName()
            java.lang.String r2 = "composer-name"
            r5.setMapKeyForPlayerQueueItemValue(r0, r2, r1)
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r6.getItem()
            long r1 = r1.getDuration()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.String r2 = "duration"
            r5.setMapKeyForPlayerQueueItemValue(r0, r2, r1)
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r6.getItem()
            java.lang.String r1 = r1.getGenreName()
            java.lang.String r2 = "genre-name"
            r5.setMapKeyForPlayerQueueItemValue(r0, r2, r1)
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r6.getItem()
            java.lang.String r1 = r1.getSubscriptionStoreId()
            java.lang.String r2 = "item-id"
            if (r1 != 0) goto L6f
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r6.getItem()
            java.lang.String r1 = r1.getPlaybackStoreId()
            java.lang.String r3 = "getPlaybackStoreId(...)"
            kotlin.jvm.internal.l.f(r1, r3)
            long r3 = java.lang.Long.parseLong(r1)
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            r5.setMapKeyForPlayerQueueItemValue(r0, r2, r1)
            goto L85
        L6f:
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r6.getItem()
            java.lang.String r1 = r1.getSubscriptionStoreId()
            kotlin.jvm.internal.l.d(r1)
            long r3 = java.lang.Long.parseLong(r1)
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            r5.setMapKeyForPlayerQueueItemValue(r0, r2, r1)
        L85:
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r6.getItem()
            java.lang.String r1 = r1.getTitle()
            java.lang.String r2 = "name"
            r5.setMapKeyForPlayerQueueItemValue(r0, r2, r1)
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r6.getItem()
            int r1 = r1.getType()
            java.lang.String r1 = com.apple.android.music.playback.util.PlaybackUtil.mediaItemTypeString(r1)
            java.lang.String r2 = "kind"
            r5.setMapKeyForPlayerQueueItemValue(r0, r2, r1)
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r6.getItem()
            java.lang.String r1 = r1.getStationProviderName()
            java.lang.String r2 = "playlist-name"
            r5.setMapKeyForPlayerQueueItemValue(r0, r2, r1)
            com.apple.android.music.playback.model.PlayerMediaItem r6 = r6.getItem()
            int r6 = r6.getAlbumTrackNumber()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.String r1 = "track-number"
            r5.setMapKeyForPlayerQueueItemValue(r0, r1, r6)
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r6 = r5.configInformation
            java.lang.String r6 = r6.getContainerId()
            if (r6 == 0) goto Ld7
            int r1 = r6.length()
            if (r1 != 0) goto Ld0
            goto Ld7
        Ld0:
            if (r7 == 0) goto Ld7
            java.lang.String r7 = "container-id"
            r5.setMapKeyForPlayerQueueItemValue(r0, r7, r6)
        Ld7:
            return r0
    }

    private final void notifySourceError(java.lang.Exception r2) {
            r1 = this;
            java.util.Set<com.apple.android.music.playback.queue.radio.source.RadioQueueSource$Listener> r1 = r1.listeners
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L8:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L18
            java.lang.Object r0 = r1.next()
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$Listener r0 = (com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener) r0
            r0.onSourceError(r2)
            goto L8
        L18:
            return
    }

    private final void notifySourceUpdate(java.util.List<com.apple.android.music.playback.model.StoreMediaItem> r2) {
            r1 = this;
            java.util.Set<com.apple.android.music.playback.queue.radio.source.RadioQueueSource$Listener> r1 = r1.listeners
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L8:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L18
            java.lang.Object r0 = r1.next()
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$Listener r0 = (com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener) r0
            r0.onItemsFetched(r2)
            goto L8
        L18:
            return
    }

    private final void setMapKeyForPlayerQueueItemValue(java.util.HashMap<java.lang.String, java.lang.Object> r1, java.lang.String r2, java.lang.Object r3) {
            r0 = this;
            if (r3 == 0) goto L5
            r1.put(r2, r3)
        L5:
            return
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource
    public void addListener(com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Set<com.apple.android.music.playback.queue.radio.source.RadioQueueSource$Listener> r1 = r1.listeners
            r1.add(r2)
            return
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource
    public void fetchItemsIfNeeded() {
            r1 = this;
            java.util.concurrent.ExecutorService r0 = r1.backgroundExecutorService
            com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl$FetchTracksTask r1 = r1.fetchTracksTask
            r0.submit(r1)
            return
    }

    public final java.lang.Object fetchTracks(int r11, int r12, kotlin.coroutines.Continuation<? super java.util.List<com.apple.android.music.playback.model.StoreMediaItem>> r13) throws java.io.IOException {
            r10 = this;
            boolean r12 = r13 instanceof com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.AnonymousClass1
            if (r12 == 0) goto L14
            r12 = r13
            com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl$fetchTracks$1 r12 = (com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.AnonymousClass1) r12
            int r0 = r12.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L14
            int r0 = r0 - r1
            r12.label = r0
        L12:
            r8 = r12
            goto L1a
        L14:
            com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl$fetchTracks$1 r12 = new com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl$fetchTracks$1
            r12.<init>(r10, r13)
            goto L12
        L1a:
            java.lang.Object r12 = r8.result
            fi.a r13 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r8.label
            r1 = 1
            if (r0 == 0) goto L3c
            if (r0 != r1) goto L34
            java.lang.Object r10 = r8.L$1
            kotlin.jvm.internal.F r10 = (kotlin.jvm.internal.F) r10
            java.lang.Object r11 = r8.L$0
            com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl r11 = (com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl) r11
            p020ai.r.b(r12)
            r9 = r10
            r10 = r11
            goto Ld7
        L34:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3c:
            p020ai.r.b(r12)
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r12 = r10.configInformation
            com.apple.android.music.playback.player.MediaPlayerContext r12 = r12.getMediaPlayerContext()
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r0 = r10.configInformation
            java.lang.String r0 = r0.getStationHash()
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r2 = r10.configInformation
            r2.getMinTracksToMaintain()
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r2 = r10.configInformation
            java.lang.String r7 = r2.getDeviceForwarded()
            kotlin.jvm.internal.F r9 = new kotlin.jvm.internal.F
            r9.<init>()
            bi.x r2 = p042bi.x.f36258a
            r9.f62969a = r2
            boolean r12 = r12.canMakeNetworkRequestWithCurrentConditions()
            if (r12 != 0) goto L68
            T r10 = r9.f62969a
            return r10
        L68:
            com.apple.android.music.storeapi.model.BagConfig r12 = H.C1151a.b()
            r2 = 0
            if (r12 == 0) goto L111
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r3 = r10.configInformation
            java.lang.String r3 = r3.getStationId()
            if (r3 != 0) goto L7c
            if (r0 != 0) goto L7d
            java.lang.String r0 = ""
            goto L7d
        L7c:
            r0 = r3
        L7d:
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r3 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            boolean r5 = r3.isExplicitContentAllowed()
            r12.getRadioBaseUrl()
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r12 = r10.configInformation
            boolean r12 = r12.isMatch()
            if (r12 == 0) goto L95
            if (r11 != r1) goto L95
            r12 = r2
            r2 = r1
            goto L96
        L95:
            r12 = r2
        L96:
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r3 = r10.configInformation
            boolean r3 = r3.isContinuePlayback()
            if (r3 == 0) goto La2
            if (r11 != r1) goto La2
            r4 = r1
            goto La3
        La2:
            r4 = r12
        La3:
            if (r7 == 0) goto Lab
            int r12 = r7.length()
            if (r12 != 0) goto Lb2
        Lab:
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r12 = r10.configInformation
            int r12 = r12.getInitialReasonType()
            r3 = 6
        Lb2:
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r12 = r10.configInformation
            int r12 = r12.getRequestMaxQueueSize()
            r10.buildMapFromPlayerQueue(r11, r12)
            r3 = r1
            r1 = r0
            lb.b r0 = D1.v.e()
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r12 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            boolean r6 = r12.isPrivateListeningEnabled()
            r8.L$0 = r10
            r8.L$1 = r9
            r8.label = r3
            r3 = r11
            java.lang.Object r12 = Ib.d.a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            if (r12 != r13) goto Ld7
            return r13
        Ld7:
            com.apple.android.music.storeapi.model.responses.radio.RadioGetTracksResponse r12 = (com.apple.android.music.storeapi.model.responses.radio.RadioGetTracksResponse) r12
            java.util.Objects.toString(r12)
            java.lang.Class<com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider> r11 = com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider.class
            monitor-enter(r11)
            com.apple.android.music.playback.queue.radio.parser.ResponseParser r13 = r10.responseParser     // Catch: java.lang.Throwable -> Lfb
            java.util.List r12 = r13.parseTracksResponse(r12)     // Catch: java.lang.Throwable -> Lfb
            r12.size()     // Catch: java.lang.Throwable -> Lfb
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r10 = r10.configInformation     // Catch: java.lang.Throwable -> Lfb
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider$CancellationContext r10 = r10.getCancellationContext()     // Catch: java.lang.Throwable -> Lfb
            boolean r10 = r10.isCanceled()     // Catch: java.lang.Throwable -> Lfb
            if (r10 == 0) goto Lfe
            r12.size()     // Catch: java.lang.Throwable -> Lfb
            T r10 = r9.f62969a     // Catch: java.lang.Throwable -> Lfb
            monitor-exit(r11)
            return r10
        Lfb:
            r0 = move-exception
            r10 = r0
            goto L10f
        Lfe:
            r9.f62969a = r12     // Catch: java.lang.Throwable -> Lfb
            com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl$fetchTracks$2$1 r10 = new com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl$fetchTracks$2$1     // Catch: java.lang.Throwable -> Lfb
            r13 = 0
            r10.<init>(r12, r13)     // Catch: java.lang.Throwable -> Lfb
            Nj.C1699g.e(r10)     // Catch: java.lang.Throwable -> Lfb
            kotlin.Unit r10 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lfb
            monitor-exit(r11)
            T r10 = r9.f62969a
            return r10
        L10f:
            monitor-exit(r11)
            throw r10
        L111:
            r3 = r1
            r12 = r2
            com.apple.android.music.playback.model.ErrorConditionException r10 = new com.apple.android.music.playback.model.ErrorConditionException
            java.lang.String r11 = "Error fetching tracks - invalid request context or store configuration"
            r10.<init>(r11, r12, r3)
            throw r10
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource
    public boolean getDuplicatesAllowed() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource
    public com.apple.android.music.playback.queue.radio.source.RadioQueueSource.SourceType getSourceType() {
            r0 = this;
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$SourceType r0 = com.apple.android.music.playback.queue.radio.source.RadioQueueSource.SourceType.LOCAL
            return r0
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource
    public void release() {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource
    public void removeListener(com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Set<com.apple.android.music.playback.queue.radio.source.RadioQueueSource$Listener> r1 = r1.listeners
            r1.remove(r2)
            return
    }
}
