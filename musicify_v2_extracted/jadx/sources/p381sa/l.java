package p381sa;

import Ba.C0974q;
import Gj.C1149a;
import Gj.w;
import Nj.C1699g;
import Nj.C1727u0;
import Nj.G;
import Nj.H;
import Nj.J0;
import Nj.O;
import Nj.Q0;
import Nj.S0;
import Nj.Y;
import V.C2528t;
import Y9.f;
import Y9.f.d;
import android.content.Context;
import android.util.Log;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.model.PlayerQueueItem;
import com.apple.android.music.playback.model.StoreMediaItem;
import com.apple.android.music.playback.queue.LocalPlaybackQueueManager;
import com.apple.android.music.remoteclient.generated.CommandInfoProtobuf;
import com.apple.android.music.remoteclient.generated.CommandProtobuf;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.remoteclient.generated.ContentItemProtobuf;
import com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf;
import com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf;
import com.apple.android.music.remoteclient.generated.MediaRemoteMessageType;
import com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf;
import com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf;
import com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf;
import com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf;
import com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf;
import com.apple.android.music.remoteclient.generated.RepeatModeProtobuf;
import com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf;
import com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf;
import com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf;
import com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf;
import com.google.protobuf.L;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p042bi.n;
import p042bi.v;
import p150gi.i;
import p308oi.p;
import p320pa.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f75535a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p458wc.b f75538d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public f f75541g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final O f75542h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f75543i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f75536b = l.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f75537c = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f75539e = new d(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map<UUID, p308oi.l<MediaRemoteMessageProtobuf, Unit>> f75540f = Collections.synchronizedMap(new LinkedHashMap());

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements wc.b.a {

        /* JADX INFO: renamed from: sa.l$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0824a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f75545a;

            static {
                int[] iArr = new int[p458wc.b.EnumC0873b.values().length];
                try {
                    iArr[p458wc.b.EnumC0873b.CONNECTED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[p458wc.b.EnumC0873b.ERROR.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f75545a = iArr;
            }
        }

        public a() {
        }

        @Override // wc.b.a
        public final void a() {
            PlayerMediaItem item;
            List listM0;
            int i10 = 0;
            l lVar = l.this;
            ArrayList arrayList = lVar.f75543i;
            arrayList.size();
            arrayList.clear();
            f fVar = lVar.f75541g;
            if (fVar != null) {
                J0 j10 = fVar.f75515k;
                if (j10 != null) {
                    C1727u0.f(j10, "Cancel Joni attempt because the Connection pipe was closed.");
                }
                fVar.f75515k = null;
                f fVar2 = e.this.f68226b;
                if (fVar2.f26828j) {
                    return;
                }
                fVar2.f26828j = true;
                fVar2.a(new Y9.b(fVar2, i10, new f.c(f.c.a.RemoteEndDisconnected)));
                Z9.a aVar = fVar2.f26827h;
                p012aa.a aVar2 = aVar instanceof p012aa.a ? (p012aa.a) aVar : null;
                if (aVar2 != null) {
                    synchronized (aVar2.f28928c) {
                        listM0 = v.M0(aVar2.f28928c);
                    }
                    Iterator it = listM0.iterator();
                    while (it.hasNext()) {
                        ((Z9.a.InterfaceC0318a) it.next()).a();
                    }
                }
                PlayerQueueItem itemAtIndex = fVar2.f26824e.getItemAtIndex(0);
                PlayerMediaItem item2 = itemAtIndex != null ? itemAtIndex.getItem() : null;
                StoreMediaItem storeMediaItem = item2 instanceof StoreMediaItem ? (StoreMediaItem) item2 : null;
                String radioStationId = storeMediaItem != null ? storeMediaItem.getRadioStationId() : null;
                if (itemAtIndex != null && (item = itemAtIndex.getItem()) != null) {
                    item.getType();
                }
                if (itemAtIndex == null || radioStationId == null || !w.E(radioStationId, "ra.", false)) {
                    return;
                }
                Xj.c cVar = Y.f13596a;
                C1699g.a(H.a(Xj.b.f26480b), null, null, fVar2.new d(radioStationId, null), 3);
            }
        }

        @Override // wc.b.a
        public final void b(p458wc.b.EnumC0873b oldState, p458wc.b.EnumC0873b newState) {
            f fVar;
            int i10;
            kotlin.jvm.internal.l.g(oldState, "oldState");
            kotlin.jvm.internal.l.g(newState, "newState");
            l lVar = l.this;
            String str = lVar.f75536b;
            oldState.toString();
            newState.toString();
            int i11 = C0824a.f75545a[newState.ordinal()];
            if (i11 == 1) {
                f fVar2 = lVar.f75541g;
                if (fVar2 != null) {
                    J0 j10 = fVar2.f75515k;
                    if (j10 != null) {
                        C1727u0.f(j10, "Cancel previous handshake job because a new one is about to start");
                    }
                    fVar2.f75515k = null;
                    p320pa.a aVar = fVar2.f75514j;
                    if (aVar != null) {
                        Xj.c cVar = Y.f13596a;
                        fVar2.f75515k = C1699g.c(H.a(Xj.b.f26480b), null, null, new h(fVar2, aVar, null), 3);
                    }
                }
            } else if (i11 == 2 && (fVar = lVar.f75541g) != null) {
                RuntimeException runtimeException = new RuntimeException("TODO: way to pull out of groupActivity?");
                l lVar2 = fVar.f75505a;
                p458wc.b bVar = lVar2.f75538d;
                if (bVar == null) {
                    kotlin.jvm.internal.l.m("groupActivities");
                    throw null;
                }
                p458wc.b.EnumC0873b enumC0873bState = bVar.state();
                runtimeException.toString();
                Objects.toString(enumC0873bState);
                p458wc.b bVar2 = lVar2.f75538d;
                if (bVar2 == null) {
                    kotlin.jvm.internal.l.m("groupActivities");
                    throw null;
                }
                p458wc.b.EnumC0873b enumC0873bState2 = bVar2.state();
                p458wc.b.EnumC0873b enumC0873b = p458wc.b.EnumC0873b.ERROR;
                e.a aVar2 = fVar.f75506b;
                if (enumC0873bState2 == enumC0873b && (i10 = fVar.f75512h) > 0) {
                    fVar.f75512h = i10 - 1;
                    f.a aVar3 = f.a.ReConnecting;
                    f.a aVar4 = fVar.f75508d;
                    fVar.f75508d = aVar3;
                    aVar2.a(aVar4, aVar3);
                    Xj.c cVar2 = Y.f13596a;
                    C1699g.c(H.a(Xj.b.f26480b), null, null, new i(fVar, null), 3);
                }
                e eVar = e.this;
                String str2 = eVar.f68228d;
                String.valueOf(runtimeException);
                eVar.f68226b.b(runtimeException);
            }
            ArrayList<b> arrayList = lVar.f75543i;
            arrayList.size();
            Objects.toString(newState);
            ArrayList arrayList2 = new ArrayList();
            for (b bVar3 : arrayList) {
                if (((Boolean) bVar3.f75546a.invoke(newState)).booleanValue()) {
                    Objects.toString(newState);
                    bVar3.f75547b.invoke();
                    arrayList2.add(bVar3);
                }
            }
            arrayList.removeAll(arrayList2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // wc.b.a
        public final void c(byte[] bArr) throws L {
            UUID uuidFromString;
            QueueEndActionProtobuf currentQueueEndAction;
            ShuffleModeProtobuf shuffleMode;
            RepeatModeProtobuf repeatMode;
            p360ra.a aVar;
            PlaybackStateProtobuf playbackStateProtobuf;
            int i10 = 3;
            int i11 = 0;
            l lVar = l.this;
            String str = lVar.f75536b;
            d dVar = lVar.f75539e;
            dVar.getClass();
            ((ArrayList) dVar.f75504b).addAll(n.i0(bArr));
            d dVar2 = lVar.f75539e;
            dVar2.getClass();
            p381sa.c cVar = new p381sa.c(dVar2);
            while (cVar.hasNext()) {
                byte[] bArr2 = (byte[]) cVar.next();
                try {
                    MediaRemoteMessageProtobuf mediaRemoteMessageProtobufBuild = ((MediaRemoteMessageProtobuf.Builder) MediaRemoteMessageProtobuf.newBuilder().mergeFrom(bArr2)).build();
                    C1149a.r(lVar.f75536b, "Received msg: " + mediaRemoteMessageProtobufBuild);
                    String replyIdentifier = mediaRemoteMessageProtobufBuild.getReplyIdentifier();
                    kotlin.jvm.internal.l.f(replyIdentifier, "getReplyIdentifier(...)");
                    try {
                        uuidFromString = UUID.fromString(replyIdentifier);
                    } catch (Exception unused) {
                        uuidFromString = null;
                    }
                    if (uuidFromString == null) {
                        f fVar = lVar.f75541g;
                        if (fVar != null) {
                            boolean zHasDeviceInfoMessage = mediaRemoteMessageProtobufBuild.hasDeviceInfoMessage();
                            e.a aVar2 = fVar.f75506b;
                            e eVar = e.this;
                            if (zHasDeviceInfoMessage) {
                                DeviceInfoMessageProtobuf deviceInfoMessage = mediaRemoteMessageProtobufBuild.getDeviceInfoMessage();
                                kotlin.jvm.internal.l.f(deviceInfoMessage, "getDeviceInfoMessage(...)");
                                f fVar2 = eVar.f68226b;
                                deviceInfoMessage.toString();
                            }
                            boolean zHasSetStateMessage = mediaRemoteMessageProtobufBuild.hasSetStateMessage();
                            p360ra.a aVar3 = fVar.f75509e;
                            if (zHasSetStateMessage) {
                                if (mediaRemoteMessageProtobufBuild.getSetStateMessage().hasPlaybackQueue()) {
                                    mediaRemoteMessageProtobufBuild.getSetStateMessage().getPlaybackQueue().getContentItemCount();
                                    mediaRemoteMessageProtobufBuild.getSetStateMessage().getPlaybackQueue().getQueueIdentifier();
                                    if (mediaRemoteMessageProtobufBuild.hasPlaybackQueueRequest()) {
                                        kotlin.jvm.internal.l.f(mediaRemoteMessageProtobufBuild.getSetStateMessage().getPlaybackQueue(), "getPlaybackQueue(...)");
                                        f fVar3 = eVar.f68226b;
                                    } else {
                                        PlaybackQueueProtobuf playbackQueue = mediaRemoteMessageProtobufBuild.getSetStateMessage().getPlaybackQueue();
                                        kotlin.jvm.internal.l.f(playbackQueue, "getPlaybackQueue(...)");
                                        f fVar4 = e.this.f68229e;
                                        fVar4.getClass();
                                        F2.a.k(fVar4.f75509e, playbackQueue);
                                        p320pa.d dVar3 = e.this.f68230f;
                                        dVar3.getClass();
                                        int contentItemCount = playbackQueue.getContentItemCount();
                                        for (int i12 = 0; i12 < contentItemCount; i12++) {
                                            ContentItemProtobuf contentItemProtobuf = playbackQueue.getContentItemList().get(i12);
                                            synchronized (dVar3) {
                                                kotlin.jvm.internal.l.d(contentItemProtobuf);
                                                dVar3.a(contentItemProtobuf);
                                                Unit unit = Unit.f62964a;
                                            }
                                        }
                                        e.this.f68226b.e(playbackQueue);
                                    }
                                }
                                if (mediaRemoteMessageProtobufBuild.getSetStateMessage().hasPlaybackState()) {
                                    PlaybackStateProtobuf oldState = aVar3.f74894a;
                                    SetStateMessageProtobuf setStateMessage = mediaRemoteMessageProtobufBuild.getSetStateMessage();
                                    kotlin.jvm.internal.l.f(setStateMessage, "getSetStateMessage(...)");
                                    if (setStateMessage.hasPlaybackState()) {
                                        PlaybackStateProtobuf playbackState = setStateMessage.getPlaybackState();
                                        kotlin.jvm.internal.l.g(playbackState, "<set-?>");
                                        aVar3.f74894a = playbackState;
                                    }
                                    if (setStateMessage.hasNowPlayingInfo()) {
                                        NowPlayingInfoProtobuf nowPlayingInfo = setStateMessage.getNowPlayingInfo();
                                        kotlin.jvm.internal.l.f(nowPlayingInfo, "getNowPlayingInfo(...)");
                                        if (nowPlayingInfo.hasRepeatMode()) {
                                            RepeatModeProtobuf repeatMode2 = nowPlayingInfo.getRepeatMode();
                                            kotlin.jvm.internal.l.g(repeatMode2, "<set-?>");
                                            aVar3.f74896c = repeatMode2;
                                        }
                                        if (nowPlayingInfo.hasShuffleMode()) {
                                            ShuffleModeProtobuf shuffleMode2 = nowPlayingInfo.getShuffleMode();
                                            kotlin.jvm.internal.l.g(shuffleMode2, "<set-?>");
                                            aVar3.f74897d = shuffleMode2;
                                        }
                                    }
                                    if (setStateMessage.hasPlaybackQueue()) {
                                        PlaybackQueueProtobuf playbackQueue2 = setStateMessage.getPlaybackQueue();
                                        kotlin.jvm.internal.l.f(playbackQueue2, "getPlaybackQueue(...)");
                                        F2.a.k(aVar3, playbackQueue2);
                                    }
                                    if (setStateMessage.hasSupportedCommands()) {
                                        SupportedCommandsProtobuf supportedCommands = setStateMessage.getSupportedCommands();
                                        kotlin.jvm.internal.l.f(supportedCommands, "getSupportedCommands(...)");
                                        F2.a.l(aVar3, supportedCommands);
                                    }
                                    aVar3.toString();
                                    PlaybackStateProtobuf newState = aVar3.f74894a;
                                    aVar2.getClass();
                                    kotlin.jvm.internal.l.g(oldState, "oldState");
                                    kotlin.jvm.internal.l.g(newState, "newState");
                                    f fVar5 = e.this.f68226b;
                                    fVar5.getClass();
                                    kotlin.jvm.internal.l.g(oldState, "oldState");
                                    kotlin.jvm.internal.l.g(newState, "newState");
                                    oldState.name();
                                    newState.name();
                                    fVar5.a(new Y9.c(fVar5, oldState, newState, i11));
                                }
                                if (mediaRemoteMessageProtobufBuild.getSetStateMessage().getNowPlayingInfo().hasShuffleMode() || mediaRemoteMessageProtobufBuild.getSetStateMessage().getNowPlayingInfo().hasRepeatMode()) {
                                    ShuffleModeProtobuf shuffleMode3 = aVar3.f74897d;
                                    RepeatModeProtobuf repeatMode3 = aVar3.f74896c;
                                    aVar2.getClass();
                                    kotlin.jvm.internal.l.g(shuffleMode3, "shuffleMode");
                                    kotlin.jvm.internal.l.g(repeatMode3, "repeatMode");
                                    f fVar6 = e.this.f68226b;
                                    fVar6.getClass();
                                    kotlin.jvm.internal.l.g(shuffleMode3, "shuffleMode");
                                    kotlin.jvm.internal.l.g(repeatMode3, "repeatMode");
                                    shuffleMode3.name();
                                    repeatMode3.name();
                                    LocalPlaybackQueueManager localPlaybackQueueManager = fVar6.f26824e;
                                    localPlaybackQueueManager.setShuffleMode(p034ba.a.e(shuffleMode3), false);
                                    localPlaybackQueueManager.setRepeatMode(p034ba.a.d(repeatMode3));
                                }
                                if (mediaRemoteMessageProtobufBuild.getSetStateMessage().hasSupportedCommands()) {
                                    fVar.f75510f = mediaRemoteMessageProtobufBuild.getSetStateMessage().getSupportedCommands();
                                    SupportedCommandsProtobuf supportedCommands2 = mediaRemoteMessageProtobufBuild.getSetStateMessage().getSupportedCommands();
                                    kotlin.jvm.internal.l.f(supportedCommands2, "getSupportedCommands(...)");
                                    F2.a.l(aVar3, supportedCommands2);
                                    SupportedCommandsProtobuf newSupportedCommands = fVar.f75510f;
                                    kotlin.jvm.internal.l.f(newSupportedCommands, "supportedCommands");
                                    aVar2.getClass();
                                    kotlin.jvm.internal.l.g(newSupportedCommands, "newSupportedCommands");
                                    final f fVar7 = e.this.f68226b;
                                    fVar7.getClass();
                                    kotlin.jvm.internal.l.g(newSupportedCommands, "newSupportedCommands");
                                    e eVar2 = fVar7.f26825f;
                                    final int iF = (eVar2 == null || (aVar = eVar2.f68229e.f75509e) == null || (playbackStateProtobuf = aVar.f74894a) == null) ? 3 : p034ba.a.f(playbackStateProtobuf);
                                    fVar7.a(new p308oi.l() { // from class: Y9.d
                                        @Override // p308oi.l
                                        public final Object invoke(Object obj) {
                                            MediaPlayerController.Listener listener = (MediaPlayerController.Listener) obj;
                                            kotlin.jvm.internal.l.g(listener, "listener");
                                            f fVar8 = fVar7;
                                            int i13 = iF;
                                            listener.onPlaybackStateChanged(fVar8, i13, i13);
                                            return Unit.f62964a;
                                        }
                                    });
                                    CommandInfoProtobuf commandInfoProtobufE = Gj.f.e(newSupportedCommands, CommandProtobuf.CommandProtobuf_ChangeRepeatMode);
                                    LocalPlaybackQueueManager localPlaybackQueueManager2 = fVar7.f26824e;
                                    if (commandInfoProtobufE != null && (repeatMode = commandInfoProtobufE.getRepeatMode()) != null) {
                                        if (localPlaybackQueueManager2.canSetRepeatMode()) {
                                            p034ba.a.d(repeatMode);
                                            localPlaybackQueueManager2.setRepeatMode(p034ba.a.d(repeatMode));
                                        } else {
                                            p034ba.a.d(repeatMode);
                                            fVar7.f26829k = true;
                                        }
                                    }
                                    CommandInfoProtobuf commandInfoProtobufE2 = Gj.f.e(newSupportedCommands, CommandProtobuf.CommandProtobuf_ChangeShuffleMode);
                                    if (commandInfoProtobufE2 != null && (shuffleMode = commandInfoProtobufE2.getShuffleMode()) != null) {
                                        if (localPlaybackQueueManager2.canSetShuffleMode()) {
                                            p034ba.a.e(shuffleMode);
                                            localPlaybackQueueManager2.setShuffleMode(p034ba.a.e(shuffleMode), false);
                                        } else {
                                            p034ba.a.e(shuffleMode);
                                            fVar7.f26829k = true;
                                        }
                                    }
                                    CommandInfoProtobuf commandInfoProtobufE3 = Gj.f.e(newSupportedCommands, CommandProtobuf.CommandProtobuf_ChangeQueueEndAction);
                                    if (commandInfoProtobufE3 == null || (currentQueueEndAction = commandInfoProtobufE3.getCurrentQueueEndAction()) == null) {
                                        currentQueueEndAction = QueueEndActionProtobuf.Reset;
                                    }
                                    boolean z10 = currentQueueEndAction == QueueEndActionProtobuf.AutoPlay;
                                    if (localPlaybackQueueManager2.canSetContinuousPlaybackMode()) {
                                        localPlaybackQueueManager2.setContinuousPlaybackState(z10);
                                    } else {
                                        fVar7.f26829k = true;
                                    }
                                }
                            }
                            if (mediaRemoteMessageProtobufBuild.hasUpdateContentItemMessage()) {
                                UpdateContentItemMessageProtobuf updateContentItemMessage = mediaRemoteMessageProtobufBuild.getUpdateContentItemMessage();
                                kotlin.jvm.internal.l.f(updateContentItemMessage, "getUpdateContentItemMessage(...)");
                                kotlin.jvm.internal.l.g(aVar3, "<this>");
                                if (updateContentItemMessage.getContentItemsCount() > 0) {
                                    ContentItemProtobuf contentItemProtobuf2 = updateContentItemMessage.getContentItemsList().get(0);
                                    if (contentItemProtobuf2.hasMetadata()) {
                                        ContentItemMetadataProtobuf metadata = contentItemProtobuf2.getMetadata();
                                        kotlin.jvm.internal.l.f(metadata, "getMetadata(...)");
                                        if (metadata.hasPlaybackRate()) {
                                            aVar3.f74895b = metadata.getPlaybackRate();
                                        }
                                    }
                                }
                                UpdateContentItemMessageProtobuf updateContentItemMessage2 = mediaRemoteMessageProtobufBuild.getUpdateContentItemMessage();
                                kotlin.jvm.internal.l.f(updateContentItemMessage2, "getUpdateContentItemMessage(...)");
                                p320pa.d dVar4 = e.this.f68230f;
                                dVar4.getClass();
                                int contentItemsCount = updateContentItemMessage2.getContentItemsCount();
                                for (int i13 = 0; i13 < contentItemsCount; i13++) {
                                    ContentItemProtobuf contentItemProtobuf3 = updateContentItemMessage2.getContentItemsList().get(i13);
                                    synchronized (dVar4) {
                                        kotlin.jvm.internal.l.d(contentItemProtobuf3);
                                        dVar4.a(contentItemProtobuf3);
                                        Unit unit2 = Unit.f62964a;
                                    }
                                }
                                f fVar8 = e.this.f68226b;
                                fVar8.getClass();
                                updateContentItemMessage2.getContentItemsCount();
                                fVar8.a(new P.e(fVar8, i10, updateContentItemMessage2));
                            }
                            if (mediaRemoteMessageProtobufBuild.hasPlayerClientParticipantsUpdateMessage()) {
                                PlayerClientParticipantsUpdateMessageProtobuf playerClientParticipantsUpdateMessage = mediaRemoteMessageProtobufBuild.getPlayerClientParticipantsUpdateMessage();
                                fVar.l = playerClientParticipantsUpdateMessage;
                                playerClientParticipantsUpdateMessage.getParticipantsCount();
                            }
                            Objects.toString(aVar3);
                        } else {
                            continue;
                        }
                    } else {
                        ArrayList<Pair> arrayList = new ArrayList();
                        synchronized (lVar) {
                            try {
                                Map<UUID, p308oi.l<MediaRemoteMessageProtobuf, Unit>> waitingReply = lVar.f75540f;
                                kotlin.jvm.internal.l.f(waitingReply, "waitingReply");
                                Iterator<Map.Entry<UUID, p308oi.l<MediaRemoteMessageProtobuf, Unit>>> it = waitingReply.entrySet().iterator();
                                while (it.hasNext()) {
                                    Map.Entry<UUID, p308oi.l<MediaRemoteMessageProtobuf, Unit>> next = it.next();
                                    UUID key = next.getKey();
                                    p308oi.l<MediaRemoteMessageProtobuf, Unit> value = next.getValue();
                                    if (uuidFromString.compareTo(key) == 0) {
                                        Objects.toString(key);
                                        arrayList.add(new Pair(mediaRemoteMessageProtobufBuild, value));
                                        it.remove();
                                    }
                                }
                                Unit unit3 = Unit.f62964a;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        for (Pair pair : arrayList) {
                            ((p308oi.l) pair.getSecond()).invoke(pair.getFirst());
                        }
                    }
                } catch (L e10) {
                    String str2 = lVar.f75536b;
                    String string = Arrays.toString(bArr2);
                    kotlin.jvm.internal.l.f(string, "toString(...)");
                    C1149a.r(str2, string);
                    throw e10;
                }
            }
        }

        @Override // wc.b.a
        public final void d(p458wc.a[] participants) {
            kotlin.jvm.internal.l.g(participants, "participants");
            l lVar = l.this;
            String str = lVar.f75536b;
            for (p458wc.a aVar : participants) {
                Objects.toString(aVar);
            }
            f fVar = lVar.f75541g;
            if (fVar != null) {
                fVar.f75511g = participants;
                e.a aVar2 = fVar.f75506b;
                aVar2.getClass();
                kotlin.jvm.internal.l.g(participants, "participants");
                f fVar2 = e.this.f68226b;
                fVar2.getClass();
                kotlin.jvm.internal.l.g(participants, "participants");
                Xj.c cVar = Y.f13596a;
                C1699g.c(H.a(Xj.b.f26480b), null, null, new f.e(participants, fVar2, null), 3);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C0974q f75546a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C2528t f75547b;

        public b(C0974q c0974q, C2528t c2528t) {
            this.f75546a = c0974q;
            this.f75547b = c2528t;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f75546a.equals(bVar.f75546a) && this.f75547b.equals(bVar.f75547b);
        }

        public final int hashCode() {
            return this.f75547b.hashCode() + (this.f75546a.hashCode() * 31);
        }

        public final String toString() {
            return "Subscriber(check=" + this.f75546a + ", block=" + this.f75547b + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.remoteclient.transport.ProtoTransport$constructorTask$1", f = "ProtoTransport.kt", l = {77}, m = "invokeSuspend")
    public static final class c extends i implements p<G, Continuation<? super Integer>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public l f75548a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f75549b;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return l.this.new c(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Integer> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            l lVar;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f75549b;
            l lVar2 = l.this;
            if (i10 == 0) {
                r.b(obj);
                String str = lVar2.f75536b;
                xc.d.a aVar2 = p477xc.d.f83753o;
                Context context = lVar2.f75535a;
                this.f75548a = lVar2;
                this.f75549b = 1;
                obj = aVar2.a(context, this);
                if (obj == aVar) {
                    return aVar;
                }
                lVar = lVar2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                lVar = this.f75548a;
                r.b(obj);
            }
            lVar.f75538d = (p458wc.b) obj;
            p458wc.b bVar = lVar2.f75538d;
            if (bVar != null) {
                bVar.d(lVar2.f75537c);
                return new Integer(Log.i(lVar2.f75536b, "SVGroupActivitiesImpl instance created."));
            }
            kotlin.jvm.internal.l.m("groupActivities");
            throw null;
        }
    }

    public l(Context context) {
        this.f75535a = context;
        Xj.c cVar = Y.f13596a;
        this.f75542h = C1699g.a(H.a(Xj.b.f26480b), null, null, new c(null), 3);
        this.f75543i = new ArrayList();
    }

    public final void a(MediaRemoteMessageProtobuf msg) throws IOException {
        kotlin.jvm.internal.l.g(msg, "msg");
        MediaRemoteMessageProtobuf mediaRemoteMessageProtobufBuild = msg.toBuilder().setUniqueIdentifier(UUID.randomUUID().toString()).build();
        Objects.toString(mediaRemoteMessageProtobufBuild);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        mediaRemoteMessageProtobufBuild.writeDelimitedTo(byteArrayOutputStream);
        p458wc.b bVar = this.f75538d;
        if (bVar == null) {
            kotlin.jvm.internal.l.m("groupActivities");
            throw null;
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        kotlin.jvm.internal.l.f(byteArray, "toByteArray(...)");
        bVar.a(byteArray);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable b(MediaRemoteMessageProtobuf mediaRemoteMessageProtobuf, long j10, p150gi.c cVar) {
        m mVar;
        if (cVar instanceof m) {
            mVar = (m) cVar;
            int i10 = mVar.f75556f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mVar.f75556f = i10 - Integer.MIN_VALUE;
            } else {
                mVar = new m(this, cVar);
            }
        } else {
            mVar = new m(this, cVar);
        }
        Object objC = mVar.f75554d;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = mVar.f75556f;
        try {
            if (i11 == 0) {
                r.b(objC);
                UUID uuidRandomUUID = UUID.randomUUID();
                MediaRemoteMessageProtobuf mediaRemoteMessageProtobufBuild = mediaRemoteMessageProtobuf.toBuilder().setUniqueIdentifier(UUID.randomUUID().toString()).setReplyIdentifier(uuidRandomUUID.toString()).build();
                Objects.toString(mediaRemoteMessageProtobufBuild);
                n nVar = new n(null, mediaRemoteMessageProtobufBuild, this, uuidRandomUUID);
                mVar.f75551a = this;
                mVar.f75552b = mediaRemoteMessageProtobuf;
                mVar.f75553c = j10;
                mVar.f75556f = 1;
                objC = S0.c(j10, nVar, mVar);
                if (objC == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j10 = mVar.f75553c;
                mediaRemoteMessageProtobuf = mVar.f75552b;
                this = mVar.f75551a;
                r.b(objC);
            }
            return (MediaRemoteMessageProtobuf) objC;
        } catch (Q0 e10) {
            String str = this.f75536b;
            MediaRemoteMessageType type = mediaRemoteMessageProtobuf.getType();
            Hj.a.u(j10);
            Objects.toString(type);
            mediaRemoteMessageProtobuf.toString();
            f fVar = this.f75541g;
            if (fVar != null) {
                fVar.c();
            }
            throw e10;
        }
    }
}
