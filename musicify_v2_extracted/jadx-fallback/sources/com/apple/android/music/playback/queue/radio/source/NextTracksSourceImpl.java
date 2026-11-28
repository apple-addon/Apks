package com.apple.android.music.playback.queue.radio.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001(B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0010H\u0016J\u0010\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0010H\u0016J\b\u0010\u0017\u001a\u00020\u0014H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0014H\u0016J\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010 \u001a\u00020!J\u0016\u0010\"\u001a\u00020\u00142\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002J\u0014\u0010$\u001a\u00020\u00142\n\u0010%\u001a\u00060&j\u0002`'H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u00060\u0012R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;", "configInformation", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;", "responseParser", "Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;", "backgroundExecutorService", "Ljava/util/concurrent/ExecutorService;", "<init>", "(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;Ljava/util/concurrent/ExecutorService;)V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "listeners", "", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;", "fetchTracksTask", "Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl$FetchTracksTask;", "addListener", "", "listener", "removeListener", "fetchItemsIfNeeded", "getDuplicatesAllowed", "", "getSourceType", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;", "release", "fetchTracks", "", "Lcom/apple/android/music/playback/model/StoreMediaItem;", "reasonType", "", "notifySourceUpdate", "items", "notifySourceError", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "FetchTracksTask", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NextTracksSourceImpl implements com.apple.android.music.playback.queue.radio.source.RadioQueueSource {
    private final java.lang.String TAG;
    private final java.util.concurrent.ExecutorService backgroundExecutorService;
    private final com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider configInformation;
    private final com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl.FetchTracksTask fetchTracksTask;
    private final java.util.Set<com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener> listeners;
    private final com.apple.android.music.playback.queue.radio.parser.ResponseParser responseParser;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl$FetchTracksTask;", "Ljava/lang/Runnable;", "<init>", "(Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;)V", "run", "", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class FetchTracksTask implements java.lang.Runnable {
        final /* synthetic */ com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl this$0;

        public FetchTracksTask(com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        @Override // java.lang.Runnable
        public void run() {
                r9 = this;
                com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl r0 = r9.this$0
                com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl.access$getTAG$p(r0)
                java.lang.Class<com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl$FetchTracksTask> r0 = com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl.FetchTracksTask.class
                kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
                vi.d r0 = r1.b(r0)
                com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl r1 = r9.this$0
                monitor-enter(r0)
                r2 = 0
                r3 = 0
                r4 = r3
            L13:
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r5 = com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl.access$getConfigInformation$p(r1)     // Catch: java.lang.Throwable -> L76
                boolean r5 = r5.shouldFetchMoreTracks()     // Catch: java.lang.Throwable -> L76
                if (r5 == 0) goto L150
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r5 = com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl.access$getConfigInformation$p(r1)     // Catch: java.lang.Throwable -> L76
                int r5 = r5.getMaxRetryCount()     // Catch: java.lang.Throwable -> L76
                if (r2 >= r5) goto L150
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r4 = com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl.access$getConfigInformation$p(r1)     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                int r4 = r4.getReasonType()     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                java.util.List r4 = r1.fetchTracks(r4)     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl.access$getTAG$p(r1)     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                r4.size()     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                com.apple.android.music.playback.queue.radio.parser.ResponseParser r5 = com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl.access$getResponseParser$p(r1)     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                java.lang.String r5 = r5.getStationHash()     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                if (r5 == 0) goto L7f
                int r5 = r5.length()     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                if (r5 != 0) goto L4a
                goto L7f
            L4a:
                com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl.access$getTAG$p(r1)     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                com.apple.android.music.playback.queue.radio.parser.ResponseParser r5 = com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl.access$getResponseParser$p(r1)     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                r5.getStationHash()     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                java.util.Set r5 = com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl.access$getListeners$p(r1)     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                java.lang.Iterable r5 = (java.lang.Iterable) r5     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
            L5e:
                boolean r6 = r5.hasNext()     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                if (r6 == 0) goto L7f
                java.lang.Object r6 = r5.next()     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource$Listener r6 = (com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener) r6     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                com.apple.android.music.playback.queue.radio.parser.ResponseParser r7 = com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl.access$getResponseParser$p(r1)     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                java.lang.String r7 = r7.getStationHash()     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                r6.onStationHashChanged(r7)     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                goto L5e
            L76:
                r9 = move-exception
                goto L173
            L79:
                r2 = move-exception
                goto L134
            L7c:
                r4 = move-exception
                goto L146
            L7f:
                com.apple.android.music.playback.queue.radio.parser.ResponseParser r5 = com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl.access$getResponseParser$p(r1)     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                java.lang.String r5 = r5.getStationId()     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                if (r5 == 0) goto Lbc
                int r5 = r5.length()     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                if (r5 != 0) goto L90
                goto Lbc
            L90:
                com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl.access$getTAG$p(r1)     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                com.apple.android.music.playback.queue.radio.parser.ResponseParser r5 = com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl.access$getResponseParser$p(r1)     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                r5.getStationId()     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                java.util.Set r5 = com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl.access$getListeners$p(r1)     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                java.lang.Iterable r5 = (java.lang.Iterable) r5     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
            La4:
                boolean r6 = r5.hasNext()     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                if (r6 == 0) goto Lbc
                java.lang.Object r6 = r5.next()     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource$Listener r6 = (com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener) r6     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                com.apple.android.music.playback.queue.radio.parser.ResponseParser r7 = com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl.access$getResponseParser$p(r1)     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                java.lang.String r7 = r7.getStationId()     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                r6.onStationIdChanged(r7)     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                goto La4
            Lbc:
                com.apple.android.music.playback.queue.radio.parser.ResponseParser r5 = com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl.access$getResponseParser$p(r1)     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                java.util.Map r5 = r5.getTrackInfoById()     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                boolean r5 = r5.isEmpty()     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                if (r5 != 0) goto Lec
                java.util.Set r5 = com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl.access$getListeners$p(r1)     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                java.lang.Iterable r5 = (java.lang.Iterable) r5     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
            Ld4:
                boolean r6 = r5.hasNext()     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                if (r6 == 0) goto Lec
                java.lang.Object r6 = r5.next()     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource$Listener r6 = (com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener) r6     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                com.apple.android.music.playback.queue.radio.parser.ResponseParser r7 = com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl.access$getResponseParser$p(r1)     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                java.util.Map r7 = r7.getTrackInfoById()     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                r6.onStationTrackInfoChanged(r7)     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                goto Ld4
            Lec:
                com.apple.android.music.playback.queue.radio.parser.ResponseParser r5 = com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl.access$getResponseParser$p(r1)     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                com.apple.android.music.playback.model.RadioMediaItem r5 = r5.getStreamItem()     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                if (r5 == 0) goto L126
                com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl.access$getTAG$p(r1)     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                com.apple.android.music.playback.queue.radio.parser.ResponseParser r5 = com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl.access$getResponseParser$p(r1)     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                com.apple.android.music.playback.model.RadioMediaItem r5 = r5.getStreamItem()     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                java.util.Objects.toString(r5)     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                java.util.Set r5 = com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl.access$getListeners$p(r1)     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                java.lang.Iterable r5 = (java.lang.Iterable) r5     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
            L10e:
                boolean r6 = r5.hasNext()     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                if (r6 == 0) goto L126
                java.lang.Object r6 = r5.next()     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource$Listener r6 = (com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener) r6     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                com.apple.android.music.playback.queue.radio.parser.ResponseParser r7 = com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl.access$getResponseParser$p(r1)     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                com.apple.android.music.playback.model.RadioMediaItem r7 = r7.getStreamItem()     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                r6.onRadioStreamItemChanged(r7)     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                goto L10e
            L126:
                r5 = r4
                java.util.Collection r5 = (java.util.Collection) r5     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                boolean r5 = r5.isEmpty()     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
                if (r5 != 0) goto L132
                com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl.access$notifySourceUpdate(r1, r4)     // Catch: java.lang.Throwable -> L76 com.apple.android.music.playback.model.HTTPErrorException -> L79 com.apple.android.music.playback.model.ErrorConditionException -> L7c
            L132:
                r4 = r3
                goto L14c
            L134:
                com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl.access$getTAG$p(r1)     // Catch: java.lang.Throwable -> L76
                android.util.Log.getStackTraceString(r2)     // Catch: java.lang.Throwable -> L76
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r4 = com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl.access$getConfigInformation$p(r1)     // Catch: java.lang.Throwable -> L76
                int r4 = r4.getMaxRetryCount()     // Catch: java.lang.Throwable -> L76
                r8 = r4
                r4 = r2
                r2 = r8
                goto L14c
            L146:
                com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl.access$getTAG$p(r1)     // Catch: java.lang.Throwable -> L76
                android.util.Log.getStackTraceString(r4)     // Catch: java.lang.Throwable -> L76
            L14c:
                int r2 = r2 + 1
                goto L13
            L150:
                kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L76
                monitor-exit(r0)
                if (r4 == 0) goto L15a
                com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl r0 = r9.this$0
                com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl.access$notifySourceError(r0, r4)
            L15a:
                com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl r0 = r9.this$0
                com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r0 = com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl.access$getConfigInformation$p(r0)
                boolean r0 = r0.shouldFetchMoreTracks()
                if (r0 != 0) goto L172
                com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl r0 = r9.this$0
                com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl.access$getTAG$p(r0)
                com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl r9 = r9.this$0
                bi.x r0 = p042bi.x.f36258a
                com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl.access$notifySourceUpdate(r9, r0)
            L172:
                return
            L173:
                monitor-exit(r0)
                throw r9
        }
    }

    public NextTracksSourceImpl(com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider r2, com.apple.android.music.playback.queue.radio.parser.ResponseParser r3, java.util.concurrent.ExecutorService r4) {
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
            java.lang.String r2 = "NextTracksSourceImpl"
            r1.TAG = r2
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            r1.listeners = r2
            com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl$FetchTracksTask r2 = new com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl$FetchTracksTask
            r2.<init>(r1)
            r1.fetchTracksTask = r2
            return
    }

    public static final /* synthetic */ com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider access$getConfigInformation$p(com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl r0) {
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r0 = r0.configInformation
            return r0
    }

    public static final /* synthetic */ java.util.Set access$getListeners$p(com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl r0) {
            java.util.Set<com.apple.android.music.playback.queue.radio.source.RadioQueueSource$Listener> r0 = r0.listeners
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.playback.queue.radio.parser.ResponseParser access$getResponseParser$p(com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl r0) {
            com.apple.android.music.playback.queue.radio.parser.ResponseParser r0 = r0.responseParser
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$p(com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl r0) {
            java.lang.String r0 = r0.TAG
            return r0
    }

    public static final /* synthetic */ void access$notifySourceError(com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl r0, java.lang.Exception r1) {
            r0.notifySourceError(r1)
            return
    }

    public static final /* synthetic */ void access$notifySourceUpdate(com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl r0, java.util.List r1) {
            r0.notifySourceUpdate(r1)
            return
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
            r2.size()
            java.util.Set<com.apple.android.music.playback.queue.radio.source.RadioQueueSource$Listener> r1 = r1.listeners
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        Lb:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1b
            java.lang.Object r0 = r1.next()
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$Listener r0 = (com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener) r0
            r0.onItemsFetched(r2)
            goto Lb
        L1b:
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
            com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl$FetchTracksTask r1 = r1.fetchTracksTask
            r0.submit(r1)
            return
    }

    public final java.util.List<com.apple.android.music.playback.model.StoreMediaItem> fetchTracks(int r11) throws java.io.IOException {
            r10 = this;
            com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl$Companion r0 = com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl.Companion
            r0.getTAG()
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r1 = r10.configInformation
            com.apple.android.music.playback.player.MediaPlayerContext r1 = r1.getMediaPlayerContext()
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r2 = r10.configInformation
            r2.getStationHash()
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r2 = r10.configInformation
            java.lang.String r2 = r2.getDeviceForwarded()
            bi.x r3 = p042bi.x.f36258a
            boolean r4 = r1.canMakeNetworkRequestWithCurrentConditions()
            if (r4 != 0) goto L22
            r0.getTAG()
            return r3
        L22:
            android.content.Context r1 = r1.getApplicationContext()
            java.lang.String r4 = "getApplicationContext(...)"
            kotlin.jvm.internal.l.f(r1, r4)
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r1 = r10.configInformation
            java.lang.String r1 = r1.getStationId()
            if (r1 != 0) goto L35
            java.lang.String r1 = ""
        L35:
            r6 = r1
            r0.getTAG()
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r1 = r10.configInformation
            boolean r1 = r1.isContinuePlayback()
            if (r1 == 0) goto L46
            r1 = 1
            if (r11 != r1) goto L46
        L44:
            r5 = r1
            goto L48
        L46:
            r1 = 0
            goto L44
        L48:
            kotlin.jvm.internal.F r8 = new kotlin.jvm.internal.F
            r8.<init>()
            if (r2 == 0) goto L55
            int r1 = r2.length()
            if (r1 != 0) goto L58
        L55:
            r1 = 3
            if (r11 != r1) goto L68
        L58:
            r11 = 10
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            r8.f62969a = r11
            r0.getTAG()
            T r11 = r8.f62969a
            java.util.Objects.toString(r11)
        L68:
            kotlin.jvm.internal.F r7 = new kotlin.jvm.internal.F
            r7.<init>()
            r7.f62969a = r6
            com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl$fetchTracks$mediaApiResponse$1 r4 = new com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl$fetchTracks$mediaApiResponse$1
            r9 = 0
            r4.<init>(r5, r6, r7, r8, r9)
            ei.f r11 = p108ei.f.f57341a
            java.lang.Object r11 = Nj.C1699g.d(r11, r4)
            com.apple.android.music.mediaapi.repository.MediaApiResponse r11 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r11
            java.lang.Class<com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider> r1 = com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider.class
            monitor-enter(r1)
            if (r11 == 0) goto La5
            com.apple.android.music.playback.queue.radio.parser.ResponseParser r2 = r10.responseParser     // Catch: java.lang.Throwable -> L9c
            java.util.List r11 = r2.parseTracksResponse(r11)     // Catch: java.lang.Throwable -> L9c
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource$ConfigInformationProvider r10 = r10.configInformation     // Catch: java.lang.Throwable -> L9c
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider$CancellationContext r10 = r10.getCancellationContext()     // Catch: java.lang.Throwable -> L9c
            boolean r10 = r10.isCanceled()     // Catch: java.lang.Throwable -> L9c
            if (r10 == 0) goto L9f
            r0.getTAG()     // Catch: java.lang.Throwable -> L9c
            r11.size()     // Catch: java.lang.Throwable -> L9c
            monitor-exit(r1)
            return r3
        L9c:
            r0 = move-exception
            r10 = r0
            goto La3
        L9f:
            kotlin.Unit r10 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L9c
            r3 = r11
            goto La5
        La3:
            monitor-exit(r1)
            throw r10
        La5:
            monitor-exit(r1)
            return r3
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource
    public boolean getDuplicatesAllowed() {
            r0 = this;
            r0 = 0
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
