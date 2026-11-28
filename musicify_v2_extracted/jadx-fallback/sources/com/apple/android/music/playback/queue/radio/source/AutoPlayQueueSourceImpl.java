package com.apple.android.music.playback.queue.radio.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 .2\u00020\u0001:\u0002./B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\fH\u0016J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\fH\u0016J\b\u0010\u0013\u001a\u00020\u0010H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0010H\u0016J\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J\u001e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010 \u001a\u00020\u001a2\b\b\u0002\u0010!\u001a\u00020\u001aJ\n\u0010\"\u001a\u0004\u0018\u00010#H\u0002J\u001c\u0010$\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020&0%2\u0006\u0010'\u001a\u00020\u001cH\u0002J\u0016\u0010(\u001a\u00020\u00102\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002J\u0014\u0010*\u001a\u00020\u00102\n\u0010+\u001a\u00060,j\u0002`-H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u00060\u000eR\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;", "configInformationProvider", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;", "responseParser", "Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;", "backgroundExecutorService", "Ljava/util/concurrent/ExecutorService;", "<init>", "(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;Ljava/util/concurrent/ExecutorService;)V", "listeners", "", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;", "fetchTracksTask", "Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$FetchTracksTask;", "addListener", "", "listener", "removeListener", "fetchItemsIfNeeded", "getDuplicatesAllowed", "", "getSourceType", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;", "release", "getRemainingTracksCount", "", "currentMediaItem", "Lcom/apple/android/music/playback/model/PlayerMediaItem;", "fetchTracks", "", "Lcom/apple/android/music/playback/model/StoreMediaItem;", "reasonType", "numItemsToFetch", "buildAutoplayRequestFromQueue", "Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;", "getDataFromItem", "Lkotlin/Pair;", "", "mediaItem", "notifySourceUpdate", "items", "notifySourceError", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Companion", "FetchTracksTask", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AutoPlayQueueSourceImpl implements com.apple.android.music.playback.queue.radio.source.RadioQueueSource {
    public static final com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.Companion Companion = null;
    private static final int MAX_AUTO_PLAY_REQUEST_BODY_DATA = 10;
    private static final int MAX_AUTO_PLAY_RESPONSE_LIMIT = 10;
    private static final int MIN_ITEMS_TO_MAINTAIN = 3;
    private static final java.lang.String TAG = null;
    private final java.util.concurrent.ExecutorService backgroundExecutorService;
    private final com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider configInformationProvider;
    private final com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.FetchTracksTask fetchTracksTask;
    private final java.util.Set<com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener> listeners;
    private final com.apple.android.music.playback.queue.radio.parser.ResponseParser responseParser;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "MIN_ITEMS_TO_MAINTAIN", "", "MAX_AUTO_PLAY_REQUEST_BODY_DATA", "MAX_AUTO_PLAY_RESPONSE_LIMIT", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$FetchTracksTask;", "Ljava/lang/Runnable;", "<init>", "(Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;)V", "run", "", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class FetchTracksTask implements java.lang.Runnable {
        final /* synthetic */ com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl this$0;

        public FetchTracksTask(com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        @Override // java.lang.Runnable
        public void run() {
                r12 = this;
                com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.access$getTAG$cp()
                java.lang.Class<com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl$FetchTracksTask> r0 = com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.FetchTracksTask.class
                kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
                vi.d r0 = r1.b(r0)
                com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl r1 = r12.this$0
                monitor-enter(r0)
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r2 = com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.access$getConfigInformationProvider$p(r1)     // Catch: java.lang.Throwable -> L24
                int r2 = r2.getReasonType()     // Catch: java.lang.Throwable -> L24
                r3 = 1
                if (r2 == r3) goto L30
                r4 = 3
                if (r2 == r4) goto L27
                r4 = 6
                if (r2 == r4) goto L30
                com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.access$getTAG$cp()     // Catch: java.lang.Throwable -> L24
                r2 = -1
                goto L38
            L24:
                r12 = move-exception
                goto L18b
            L27:
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r2 = com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.access$getConfigInformationProvider$p(r1)     // Catch: java.lang.Throwable -> L24
                int r2 = r2.getNumTracksToFetch()     // Catch: java.lang.Throwable -> L24
                goto L38
            L30:
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r2 = com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.access$getConfigInformationProvider$p(r1)     // Catch: java.lang.Throwable -> L24
                int r2 = r2.getMinTracksToMaintain()     // Catch: java.lang.Throwable -> L24
            L38:
                r4 = 0
                r5 = 0
                r6 = r4
                r7 = r5
            L3c:
                if (r4 >= r2) goto L174
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r8 = com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.access$getConfigInformationProvider$p(r1)     // Catch: java.lang.Throwable -> L24
                int r8 = r8.getMaxRetryCount()     // Catch: java.lang.Throwable -> L24
                if (r6 >= r8) goto L174
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r7 = com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.access$getConfigInformationProvider$p(r1)     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                int r7 = r7.getReasonType()     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                int r8 = r2 - r4
                java.util.List r7 = r1.fetchTracks(r7, r8)     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                int r8 = r7.size()     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                int r4 = r4 + r8
                com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.access$getTAG$cp()     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                r7.size()     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                com.apple.android.music.playback.queue.radio.parser.ResponseParser r8 = com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.access$getResponseParser$p(r1)     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                java.lang.String r8 = r8.getStationHash()     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                if (r8 == 0) goto La4
                int r8 = r8.length()     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                if (r8 != 0) goto L72
                goto La4
            L72:
                com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.access$getTAG$cp()     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                com.apple.android.music.playback.queue.radio.parser.ResponseParser r8 = com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.access$getResponseParser$p(r1)     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                r8.getStationHash()     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                java.util.Set r8 = com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.access$getListeners$p(r1)     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                java.lang.Iterable r8 = (java.lang.Iterable) r8     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                java.util.Iterator r8 = r8.iterator()     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
            L86:
                boolean r9 = r8.hasNext()     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                if (r9 == 0) goto La4
                java.lang.Object r9 = r8.next()     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource$Listener r9 = (com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener) r9     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                com.apple.android.music.playback.queue.radio.parser.ResponseParser r10 = com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.access$getResponseParser$p(r1)     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                java.lang.String r10 = r10.getStationHash()     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                r9.onStationHashChanged(r10)     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                goto L86
            L9e:
                r6 = move-exception
                goto L159
            La1:
                r7 = move-exception
                goto L16b
            La4:
                com.apple.android.music.playback.queue.radio.parser.ResponseParser r8 = com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.access$getResponseParser$p(r1)     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                java.lang.String r8 = r8.getStationId()     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                if (r8 == 0) goto Le1
                int r8 = r8.length()     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                if (r8 != 0) goto Lb5
                goto Le1
            Lb5:
                com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.access$getTAG$cp()     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                com.apple.android.music.playback.queue.radio.parser.ResponseParser r8 = com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.access$getResponseParser$p(r1)     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                r8.getStationId()     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                java.util.Set r8 = com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.access$getListeners$p(r1)     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                java.lang.Iterable r8 = (java.lang.Iterable) r8     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                java.util.Iterator r8 = r8.iterator()     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
            Lc9:
                boolean r9 = r8.hasNext()     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                if (r9 == 0) goto Le1
                java.lang.Object r9 = r8.next()     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource$Listener r9 = (com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener) r9     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                com.apple.android.music.playback.queue.radio.parser.ResponseParser r10 = com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.access$getResponseParser$p(r1)     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                java.lang.String r10 = r10.getStationId()     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                r9.onStationIdChanged(r10)     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                goto Lc9
            Le1:
                com.apple.android.music.playback.queue.radio.parser.ResponseParser r8 = com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.access$getResponseParser$p(r1)     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                java.util.Map r8 = r8.getTrackInfoById()     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                boolean r8 = r8.isEmpty()     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                if (r8 != 0) goto L111
                java.util.Set r8 = com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.access$getListeners$p(r1)     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                java.lang.Iterable r8 = (java.lang.Iterable) r8     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                java.util.Iterator r8 = r8.iterator()     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
            Lf9:
                boolean r9 = r8.hasNext()     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                if (r9 == 0) goto L111
                java.lang.Object r9 = r8.next()     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource$Listener r9 = (com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener) r9     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                com.apple.android.music.playback.queue.radio.parser.ResponseParser r10 = com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.access$getResponseParser$p(r1)     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                java.util.Map r10 = r10.getTrackInfoById()     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                r9.onStationTrackInfoChanged(r10)     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                goto Lf9
            L111:
                com.apple.android.music.playback.queue.radio.parser.ResponseParser r8 = com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.access$getResponseParser$p(r1)     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                com.apple.android.music.playback.model.RadioMediaItem r8 = r8.getStreamItem()     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                if (r8 == 0) goto L14b
                com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.access$getTAG$cp()     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                com.apple.android.music.playback.queue.radio.parser.ResponseParser r8 = com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.access$getResponseParser$p(r1)     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                com.apple.android.music.playback.model.RadioMediaItem r8 = r8.getStreamItem()     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                java.util.Objects.toString(r8)     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                java.util.Set r8 = com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.access$getListeners$p(r1)     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                java.lang.Iterable r8 = (java.lang.Iterable) r8     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                java.util.Iterator r8 = r8.iterator()     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
            L133:
                boolean r9 = r8.hasNext()     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                if (r9 == 0) goto L14b
                java.lang.Object r9 = r8.next()     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource$Listener r9 = (com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener) r9     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                com.apple.android.music.playback.queue.radio.parser.ResponseParser r10 = com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.access$getResponseParser$p(r1)     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                com.apple.android.music.playback.model.RadioMediaItem r10 = r10.getStreamItem()     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                r9.onRadioStreamItemChanged(r10)     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                goto L133
            L14b:
                r8 = r7
                java.util.Collection r8 = (java.util.Collection) r8     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                boolean r8 = r8.isEmpty()     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
                if (r8 != 0) goto L157
                com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.access$notifySourceUpdate(r1, r7)     // Catch: java.lang.Throwable -> L24 com.apple.android.music.playback.model.HTTPErrorException -> L9e com.apple.android.music.playback.model.ErrorConditionException -> La1
            L157:
                r7 = r5
                goto L171
            L159:
                com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.access$getTAG$cp()     // Catch: java.lang.Throwable -> L24
                android.util.Log.getStackTraceString(r6)     // Catch: java.lang.Throwable -> L24
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r7 = com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.access$getConfigInformationProvider$p(r1)     // Catch: java.lang.Throwable -> L24
                int r7 = r7.getMaxRetryCount()     // Catch: java.lang.Throwable -> L24
                r11 = r7
                r7 = r6
                r6 = r11
                goto L171
            L16b:
                com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.access$getTAG$cp()     // Catch: java.lang.Throwable -> L24
                android.util.Log.getStackTraceString(r7)     // Catch: java.lang.Throwable -> L24
            L171:
                int r6 = r6 + r3
                goto L3c
            L174:
                kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L24
                monitor-exit(r0)
                if (r7 == 0) goto L17e
                com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl r0 = r12.this$0
                com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.access$notifySourceError(r0, r7)
            L17e:
                if (r4 < r2) goto L18a
                com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.access$getTAG$cp()
                com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl r12 = r12.this$0
                bi.x r0 = p042bi.x.f36258a
                com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.access$notifySourceUpdate(r12, r0)
            L18a:
                return
            L18b:
                monitor-exit(r0)
                throw r12
        }
    }

    static {
            com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl$Companion r0 = new com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.Companion = r0
            java.lang.String r0 = "AutoPlayQueueSourceImpl"
            com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.TAG = r0
            return
    }

    public AutoPlayQueueSourceImpl(com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider r2, com.apple.android.music.playback.queue.radio.parser.ResponseParser r3, java.util.concurrent.ExecutorService r4) {
            r1 = this;
            java.lang.String r0 = "configInformationProvider"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "responseParser"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "backgroundExecutorService"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.configInformationProvider = r2
            r1.responseParser = r3
            r1.backgroundExecutorService = r4
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            r1.listeners = r2
            com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl$FetchTracksTask r2 = new com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl$FetchTracksTask
            r2.<init>(r1)
            r1.fetchTracksTask = r2
            return
    }

    public static final /* synthetic */ com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider access$getConfigInformationProvider$p(com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl r0) {
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r0 = r0.configInformationProvider
            return r0
    }

    public static final /* synthetic */ java.util.Set access$getListeners$p(com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl r0) {
            java.util.Set<com.apple.android.music.playback.queue.radio.source.RadioQueueSource$Listener> r0 = r0.listeners
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.playback.queue.radio.parser.ResponseParser access$getResponseParser$p(com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl r0) {
            com.apple.android.music.playback.queue.radio.parser.ResponseParser r0 = r0.responseParser
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl.TAG
            return r0
    }

    public static final /* synthetic */ void access$notifySourceError(com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl r0, java.lang.Exception r1) {
            r0.notifySourceError(r1)
            return
    }

    public static final /* synthetic */ void access$notifySourceUpdate(com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl r0, java.util.List r1) {
            r0.notifySourceUpdate(r1)
            return
    }

    private final com.apple.android.music.mediaapi.models.AutoPlayRequestBody buildAutoplayRequestFromQueue() {
            r14 = this;
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r0 = r14.configInformationProvider
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager()
            int r1 = r0.getItemCount()
            int r2 = r1 + (-1)
            int r1 = r1 + (-10)
            r3 = 0
            int r1 = java.lang.Math.max(r3, r1)
            r4 = 0
            if (r1 > r2) goto L8c
            r5 = r4
        L17:
            com.apple.android.music.playback.model.PlayerQueueItem r6 = r0.getItemAtIndex(r2)
            int r7 = r0.getContainerTypeAtIndex(r2)
            long r8 = r0.getContainerPersistentIdAtIndex(r2)
            java.lang.String r10 = r0.getContainerStoreIdAtIndex(r2)
            java.lang.String r11 = r0.getContainerCloudLibraryUniversalId(r2)
            r12 = 0
            int r8 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            r9 = 1
            if (r8 == 0) goto L3d
            if (r11 == 0) goto L3d
            int r8 = r11.length()
            if (r8 != 0) goto L3b
            goto L3d
        L3b:
            r8 = r9
            goto L3e
        L3d:
            r8 = r3
        L3e:
            r12 = 2
            if (r7 == r9) goto L48
            if (r7 == r12) goto L45
            r7 = r4
            goto L4a
        L45:
            java.lang.String r7 = "playlists"
            goto L4a
        L48:
            java.lang.String r7 = "albums"
        L4a:
            if (r7 == 0) goto L58
            if (r8 == 0) goto L51
            java.lang.String r9 = "library-"
            goto L53
        L51:
            java.lang.String r9 = ""
        L53:
            java.lang.String r7 = r9.concat(r7)
            goto L59
        L58:
            r7 = r4
        L59:
            if (r8 == 0) goto L5c
            r10 = r11
        L5c:
            if (r6 == 0) goto L86
            com.apple.android.music.playback.model.PlayerMediaItem r6 = r6.getItem()
            if (r6 == 0) goto L86
            kotlin.Pair r8 = r14.getDataFromItem(r6)
            java.lang.Object r9 = r8.component1()
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r8 = r8.component2()
            java.lang.String r8 = (java.lang.String) r8
            if (r5 == 0) goto L7a
            r5.addData(r9, r8, r10, r7)
            goto L86
        L7a:
            int r6 = r6.getType()
            if (r6 != r12) goto L81
            goto L86
        L81:
            com.apple.android.music.mediaapi.models.AutoPlayRequestBody r5 = new com.apple.android.music.mediaapi.models.AutoPlayRequestBody
            r5.<init>(r9, r8, r10, r7)
        L86:
            if (r2 == r1) goto L8b
            int r2 = r2 + (-1)
            goto L17
        L8b:
            return r5
        L8c:
            return r4
    }

    public static /* synthetic */ java.util.List fetchTracks$default(com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl r0, int r1, int r2, int r3, java.lang.Object r4) throws java.io.IOException {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = -1
        L5:
            java.util.List r0 = r0.fetchTracks(r1, r2)
            return r0
    }

    private final kotlin.Pair<java.lang.String, java.lang.String> getDataFromItem(com.apple.android.music.playback.model.PlayerMediaItem r2) {
            r1 = this;
            int r1 = r2.getType()
            r0 = 2
            if (r1 != r0) goto L13
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = r2.getPlaybackStoreId()
            java.lang.String r0 = "music-videos"
            r1.<init>(r2, r0)
            return r1
        L13:
            boolean r1 = r2.inLibrary()
            if (r1 == 0) goto L2a
            java.lang.String r1 = r2.getCloudLibraryUniversalId()
            if (r1 == 0) goto L27
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r0 = "library-songs"
            r2.<init>(r1, r0)
            return r2
        L27:
            r2.getTitle()
        L2a:
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = r2.getPlaybackStoreId()
            java.lang.String r0 = "songs"
            r1.<init>(r2, r0)
            return r1
    }

    private final int getRemainingTracksCount(com.apple.android.music.playback.model.PlayerMediaItem r6) {
            r5 = this;
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r0 = r5.configInformationProvider
            int r0 = r0.getStartItemIndex()
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r1 = r5.configInformationProvider
            int r1 = r1.getCurrentIndex()
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r2 = r5.configInformationProvider
            android.database.Cursor r2 = r2.getCursor()
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r5 = r5.configInformationProvider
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
            com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl$FetchTracksTask r1 = r1.fetchTracksTask
            r0.submit(r1)
            return
    }

    public final java.util.List<com.apple.android.music.playback.model.StoreMediaItem> fetchTracks(int r8, int r9) throws java.io.IOException {
            r7 = this;
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r0 = r7.configInformationProvider
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r0.getMediaPlayerContext()
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r1 = r7.configInformationProvider
            r1.getMinTracksToMaintain()
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r1 = r7.configInformationProvider
            java.lang.String r1 = r1.getDeviceForwarded()
            bi.x r2 = p042bi.x.f36258a
            boolean r3 = r0.canMakeNetworkRequestWithCurrentConditions()
            if (r3 != 0) goto L1b
            goto Lf3
        L1b:
            android.content.Context r0 = r0.getApplicationContext()
            java.lang.String r3 = "getApplicationContext(...)"
            kotlin.jvm.internal.l.f(r0, r3)
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r0 = r7.configInformationProvider
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.playbackQueueManager()
            int r3 = r0.getCurrentIndex()
            com.apple.android.music.playback.model.PlayerQueueItem r0 = r0.getItemAtIndex(r3)
            kotlin.jvm.internal.D r3 = new kotlin.jvm.internal.D
            r3.<init>()
            r4 = -1
            r3.f62967a = r4
            if (r1 == 0) goto L45
            int r1 = r1.length()
            if (r1 != 0) goto L43
            goto L45
        L43:
            r1 = 0
            goto L46
        L45:
            r1 = 1
        L46:
            r4 = 3
            r5 = 6
            r6 = 0
            if (r1 == 0) goto L63
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r1 = r7.configInformationProvider
            int r1 = r1.getReasonType()
            if (r1 == r5) goto L63
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r1 = r7.configInformationProvider
            int r1 = r1.getInitialReasonType()
            if (r1 != r5) goto L76
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r1 = r7.configInformationProvider
            int r1 = r1.getReasonType()
            if (r1 != r4) goto L76
        L63:
            if (r0 == 0) goto L6a
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r0.getItem()
            goto L6b
        L6a:
            r0 = r6
        L6b:
            r7.getRemainingTracksCount(r0)
            r0 = 10
            int r9 = java.lang.Integer.min(r0, r9)
            r3.f62967a = r9
        L76:
            if (r8 == r4) goto Lbe
            if (r8 == r5) goto L7c
            goto Lf3
        L7c:
            com.apple.android.music.mediaapi.models.AutoPlayRequestBody r8 = r7.buildAutoplayRequestFromQueue()
            if (r8 != 0) goto L84
            goto Lf3
        L84:
            java.util.List r9 = r8.getData()
            r9.size()
            com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1 r9 = new com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1
            r9.<init>(r8, r3, r6)
            ei.f r8 = p108ei.f.f57341a
            java.lang.Object r8 = Nj.C1699g.d(r8, r9)
            com.apple.android.music.mediaapi.repository.MediaApiAutoPlayResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiAutoPlayResponse) r8
            java.lang.Class<com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider> r9 = com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider.class
            monitor-enter(r9)
            if (r8 == 0) goto Lbc
            com.apple.android.music.playback.queue.radio.parser.ResponseParser r0 = r7.responseParser     // Catch: java.lang.Throwable -> Lb4
            java.util.List r8 = r0.parseTracksResponse(r8)     // Catch: java.lang.Throwable -> Lb4
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r7 = r7.configInformationProvider     // Catch: java.lang.Throwable -> Lb4
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider$CancellationContext r7 = r7.getCancellationContext()     // Catch: java.lang.Throwable -> Lb4
            boolean r7 = r7.isCanceled()     // Catch: java.lang.Throwable -> Lb4
            if (r7 == 0) goto Lb6
            r8.size()     // Catch: java.lang.Throwable -> Lb4
            monitor-exit(r9)
            return r2
        Lb4:
            r7 = move-exception
            goto Lba
        Lb6:
            kotlin.Unit r7 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lb4
            r2 = r8
            goto Lbc
        Lba:
            monitor-exit(r9)
            throw r7
        Lbc:
            monitor-exit(r9)
            return r2
        Lbe:
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r8 = r7.configInformationProvider
            java.lang.String r8 = r8.getStationId()
            if (r8 == 0) goto Lf3
            int r9 = r8.length()
            if (r9 != 0) goto Lcd
            goto Lf3
        Lcd:
            com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl$fetchTracks$mediaApiResponse$1 r9 = new com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl$fetchTracks$mediaApiResponse$1
            r9.<init>(r8, r3, r6)
            ei.f r8 = p108ei.f.f57341a
            java.lang.Object r8 = Nj.C1699g.d(r8, r9)
            com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r8
            if (r8 == 0) goto Lf3
            com.apple.android.music.playback.queue.radio.parser.ResponseParser r9 = r7.responseParser
            java.util.List r8 = r9.parseTracksResponse(r8)
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r7 = r7.configInformationProvider
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider$CancellationContext r7 = r7.getCancellationContext()
            boolean r7 = r7.isCanceled()
            if (r7 == 0) goto Lf2
            r8.size()
            return r2
        Lf2:
            return r8
        Lf3:
            return r2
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
