package sa;

import ai.C8541r;
import android.content.Context;
import android.util.Log;
import ba.C9906a;
import bi.C10075n;
import bi.C10083v;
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
import com.google.protobuf.C17951L;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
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
import kotlin.jvm.internal.C19981l;
import p032Ba.C0331q;
import p111F2.C1236a;
import p149Gj.C1710a;
import p149Gj.C1715f;
import p149Gj.C1732w;
import p169Hj.C2035a;
import p292Nj.C4054H;
import p292Nj.C4059J0;
import p292Nj.C4068O;
import p292Nj.C4073Q0;
import p292Nj.C4076S0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.C4130u0;
import p292Nj.InterfaceC4052G;
import p314P.C4544e;
import p437V.C6948t;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p507Y9.C7951b;
import p507Y9.C7952c;
import p507Y9.C7955f;
import p507Y9.C7955f.d;
import p527Z9.InterfaceC8251a;
import p549aa.C8465a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p851ra.C22941a;
import p932wc.C24676a;
import p932wc.InterfaceC24677b;
import p953xc.C25093d;
import pa.C21546a;
import pa.C21549d;
import pa.C21550e;

/* JADX INFO: renamed from: sa.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23144l {

    /* JADX INFO: renamed from: a */
    public final Context f77268a;

    /* JADX INFO: renamed from: d */
    public InterfaceC24677b f77271d;

    /* JADX INFO: renamed from: g */
    public C23138f f77274g;

    /* JADX INFO: renamed from: h */
    public final C4068O f77275h;

    /* JADX INFO: renamed from: i */
    public final ArrayList f77276i;

    /* JADX INFO: renamed from: b */
    public final String f77269b = C23144l.class.getSimpleName();

    /* JADX INFO: renamed from: c */
    public final a f77270c = new a();

    /* JADX INFO: renamed from: e */
    public final C23136d f77272e = new C23136d(0);

    /* JADX INFO: renamed from: f */
    public final Map<UUID, InterfaceC21233l<MediaRemoteMessageProtobuf, Unit>> f77273f = Collections.synchronizedMap(new LinkedHashMap());

    /* JADX INFO: renamed from: sa.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements InterfaceC24677b.a {

        /* JADX INFO: renamed from: sa.l$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C26268a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f77278a;

            static {
                int[] iArr = new int[InterfaceC24677b.b.values().length];
                try {
                    iArr[InterfaceC24677b.b.CONNECTED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[InterfaceC24677b.b.ERROR.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f77278a = iArr;
            }
        }

        public a() {
        }

        @Override // p932wc.InterfaceC24677b.a
        /* JADX INFO: renamed from: a */
        public final void mo29464a() {
            PlayerMediaItem item;
            List listM14426M0;
            int i10 = 0;
            C23144l c23144l = C23144l.this;
            ArrayList arrayList = c23144l.f77276i;
            arrayList.size();
            arrayList.clear();
            C23138f c23138f = c23144l.f77274g;
            if (c23138f != null) {
                C4059J0 c4059j0 = c23138f.f77247k;
                if (c4059j0 != null) {
                    C4130u0.m6262f(c4059j0, "Cancel Joni attempt because the Connection pipe was closed.");
                }
                c23138f.f77247k = null;
                C7955f c7955f = C21550e.this.f69914b;
                if (c7955f.f27193j) {
                    return;
                }
                c7955f.f27193j = true;
                c7955f.m10411a(new C7951b(c7955f, i10, new C7955f.c(C7955f.c.a.RemoteEndDisconnected)));
                InterfaceC8251a interfaceC8251a = c7955f.f27192h;
                C8465a c8465a = interfaceC8251a instanceof C8465a ? (C8465a) interfaceC8251a : null;
                if (c8465a != null) {
                    synchronized (c8465a.f29339c) {
                        listM14426M0 = C10083v.m14426M0(c8465a.f29339c);
                    }
                    Iterator it = listM14426M0.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC8251a.a) it.next()).mo9878a();
                    }
                }
                PlayerQueueItem itemAtIndex = c7955f.f27189e.getItemAtIndex(0);
                PlayerMediaItem item2 = itemAtIndex != null ? itemAtIndex.getItem() : null;
                StoreMediaItem storeMediaItem = item2 instanceof StoreMediaItem ? (StoreMediaItem) item2 : null;
                String radioStationId = storeMediaItem != null ? storeMediaItem.getRadioStationId() : null;
                if (itemAtIndex != null && (item = itemAtIndex.getItem()) != null) {
                    item.getType();
                }
                if (itemAtIndex == null || radioStationId == null || !C1732w.m2973E(radioStationId, "ra.", false)) {
                    return;
                }
                C7858c c7858c = C4087Y.f13770a;
                C4101g.m6219a(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, c7955f.new d(radioStationId, null), 3);
            }
        }

        @Override // p932wc.InterfaceC24677b.a
        /* JADX INFO: renamed from: b */
        public final void mo29465b(InterfaceC24677b.b oldState, InterfaceC24677b.b newState) {
            C23138f c23138f;
            int i10;
            C19981l.m26525g(oldState, "oldState");
            C19981l.m26525g(newState, "newState");
            C23144l c23144l = C23144l.this;
            String str = c23144l.f77269b;
            oldState.toString();
            newState.toString();
            int i11 = C26268a.f77278a[newState.ordinal()];
            if (i11 == 1) {
                C23138f c23138f2 = c23144l.f77274g;
                if (c23138f2 != null) {
                    C4059J0 c4059j0 = c23138f2.f77247k;
                    if (c4059j0 != null) {
                        C4130u0.m6262f(c4059j0, "Cancel previous handshake job because a new one is about to start");
                    }
                    c23138f2.f77247k = null;
                    C21546a c21546a = c23138f2.f77246j;
                    if (c21546a != null) {
                        C7858c c7858c = C4087Y.f13770a;
                        c23138f2.f77247k = C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new C23140h(c23138f2, c21546a, null), 3);
                    }
                }
            } else if (i11 == 2 && (c23138f = c23144l.f77274g) != null) {
                RuntimeException runtimeException = new RuntimeException("TODO: way to pull out of groupActivity?");
                C23144l c23144l2 = c23138f.f77237a;
                InterfaceC24677b interfaceC24677b = c23144l2.f77271d;
                if (interfaceC24677b == null) {
                    C19981l.m26531m("groupActivities");
                    throw null;
                }
                InterfaceC24677b.b bVarState = interfaceC24677b.state();
                runtimeException.toString();
                Objects.toString(bVarState);
                InterfaceC24677b interfaceC24677b2 = c23144l2.f77271d;
                if (interfaceC24677b2 == null) {
                    C19981l.m26531m("groupActivities");
                    throw null;
                }
                InterfaceC24677b.b bVarState2 = interfaceC24677b2.state();
                InterfaceC24677b.b bVar = InterfaceC24677b.b.ERROR;
                C21550e.a aVar = c23138f.f77238b;
                if (bVarState2 == bVar && (i10 = c23138f.f77244h) > 0) {
                    c23138f.f77244h = i10 - 1;
                    C23138f.a aVar2 = C23138f.a.ReConnecting;
                    C23138f.a aVar3 = c23138f.f77240d;
                    c23138f.f77240d = aVar2;
                    aVar.m28263a(aVar3, aVar2);
                    C7858c c7858c2 = C4087Y.f13770a;
                    C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new C23141i(c23138f, null), 3);
                }
                C21550e c21550e = C21550e.this;
                String str2 = c21550e.f69916d;
                String.valueOf(runtimeException);
                c21550e.f69914b.m10412b(runtimeException);
            }
            ArrayList<b> arrayList = c23144l.f77276i;
            arrayList.size();
            Objects.toString(newState);
            ArrayList arrayList2 = new ArrayList();
            for (b bVar2 : arrayList) {
                if (((Boolean) bVar2.f77279a.invoke(newState)).booleanValue()) {
                    Objects.toString(newState);
                    bVar2.f77280b.invoke();
                    arrayList2.add(bVar2);
                }
            }
            arrayList.removeAll(arrayList2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p932wc.InterfaceC24677b.a
        /* JADX INFO: renamed from: c */
        public final void mo29466c(byte[] bArr) throws C17951L {
            UUID uuidFromString;
            QueueEndActionProtobuf currentQueueEndAction;
            ShuffleModeProtobuf shuffleMode;
            RepeatModeProtobuf repeatMode;
            C22941a c22941a;
            PlaybackStateProtobuf playbackStateProtobuf;
            int i10 = 3;
            int i11 = 0;
            C23144l c23144l = C23144l.this;
            String str = c23144l.f77269b;
            C23136d c23136d = c23144l.f77272e;
            c23136d.getClass();
            ((ArrayList) c23136d.f77236b).addAll(C10075n.m14375i0(bArr));
            C23136d c23136d2 = c23144l.f77272e;
            c23136d2.getClass();
            C23135c c23135c = new C23135c(c23136d2);
            while (c23135c.hasNext()) {
                byte[] bArr2 = (byte[]) c23135c.next();
                try {
                    MediaRemoteMessageProtobuf mediaRemoteMessageProtobufBuild = ((MediaRemoteMessageProtobuf.Builder) MediaRemoteMessageProtobuf.newBuilder().mergeFrom(bArr2)).build();
                    C1710a.m2904r(c23144l.f77269b, "Received msg: " + mediaRemoteMessageProtobufBuild);
                    String replyIdentifier = mediaRemoteMessageProtobufBuild.getReplyIdentifier();
                    C19981l.m26524f(replyIdentifier, "getReplyIdentifier(...)");
                    try {
                        uuidFromString = UUID.fromString(replyIdentifier);
                    } catch (Exception unused) {
                        uuidFromString = null;
                    }
                    if (uuidFromString == null) {
                        C23138f c23138f = c23144l.f77274g;
                        if (c23138f != null) {
                            boolean zHasDeviceInfoMessage = mediaRemoteMessageProtobufBuild.hasDeviceInfoMessage();
                            C21550e.a aVar = c23138f.f77238b;
                            C21550e c21550e = C21550e.this;
                            if (zHasDeviceInfoMessage) {
                                DeviceInfoMessageProtobuf deviceInfoMessage = mediaRemoteMessageProtobufBuild.getDeviceInfoMessage();
                                C19981l.m26524f(deviceInfoMessage, "getDeviceInfoMessage(...)");
                                C7955f c7955f = c21550e.f69914b;
                                deviceInfoMessage.toString();
                            }
                            boolean zHasSetStateMessage = mediaRemoteMessageProtobufBuild.hasSetStateMessage();
                            C22941a c22941a2 = c23138f.f77241e;
                            if (zHasSetStateMessage) {
                                if (mediaRemoteMessageProtobufBuild.getSetStateMessage().hasPlaybackQueue()) {
                                    mediaRemoteMessageProtobufBuild.getSetStateMessage().getPlaybackQueue().getContentItemCount();
                                    mediaRemoteMessageProtobufBuild.getSetStateMessage().getPlaybackQueue().getQueueIdentifier();
                                    if (mediaRemoteMessageProtobufBuild.hasPlaybackQueueRequest()) {
                                        C19981l.m26524f(mediaRemoteMessageProtobufBuild.getSetStateMessage().getPlaybackQueue(), "getPlaybackQueue(...)");
                                        C7955f c7955f2 = c21550e.f69914b;
                                    } else {
                                        PlaybackQueueProtobuf playbackQueue = mediaRemoteMessageProtobufBuild.getSetStateMessage().getPlaybackQueue();
                                        C19981l.m26524f(playbackQueue, "getPlaybackQueue(...)");
                                        C23138f c23138f2 = C21550e.this.f69917e;
                                        c23138f2.getClass();
                                        C1236a.m2159k(c23138f2.f77241e, playbackQueue);
                                        C21549d c21549d = C21550e.this.f69918f;
                                        c21549d.getClass();
                                        int contentItemCount = playbackQueue.getContentItemCount();
                                        for (int i12 = 0; i12 < contentItemCount; i12++) {
                                            ContentItemProtobuf contentItemProtobuf = playbackQueue.getContentItemList().get(i12);
                                            synchronized (c21549d) {
                                                C19981l.m26522d(contentItemProtobuf);
                                                c21549d.m28240a(contentItemProtobuf);
                                                Unit unit = Unit.f64582a;
                                            }
                                        }
                                        C21550e.this.f69914b.m10415e(playbackQueue);
                                    }
                                }
                                if (mediaRemoteMessageProtobufBuild.getSetStateMessage().hasPlaybackState()) {
                                    PlaybackStateProtobuf oldState = c22941a2.f76616a;
                                    SetStateMessageProtobuf setStateMessage = mediaRemoteMessageProtobufBuild.getSetStateMessage();
                                    C19981l.m26524f(setStateMessage, "getSetStateMessage(...)");
                                    if (setStateMessage.hasPlaybackState()) {
                                        PlaybackStateProtobuf playbackState = setStateMessage.getPlaybackState();
                                        C19981l.m26525g(playbackState, "<set-?>");
                                        c22941a2.f76616a = playbackState;
                                    }
                                    if (setStateMessage.hasNowPlayingInfo()) {
                                        NowPlayingInfoProtobuf nowPlayingInfo = setStateMessage.getNowPlayingInfo();
                                        C19981l.m26524f(nowPlayingInfo, "getNowPlayingInfo(...)");
                                        if (nowPlayingInfo.hasRepeatMode()) {
                                            RepeatModeProtobuf repeatMode2 = nowPlayingInfo.getRepeatMode();
                                            C19981l.m26525g(repeatMode2, "<set-?>");
                                            c22941a2.f76618c = repeatMode2;
                                        }
                                        if (nowPlayingInfo.hasShuffleMode()) {
                                            ShuffleModeProtobuf shuffleMode2 = nowPlayingInfo.getShuffleMode();
                                            C19981l.m26525g(shuffleMode2, "<set-?>");
                                            c22941a2.f76619d = shuffleMode2;
                                        }
                                    }
                                    if (setStateMessage.hasPlaybackQueue()) {
                                        PlaybackQueueProtobuf playbackQueue2 = setStateMessage.getPlaybackQueue();
                                        C19981l.m26524f(playbackQueue2, "getPlaybackQueue(...)");
                                        C1236a.m2159k(c22941a2, playbackQueue2);
                                    }
                                    if (setStateMessage.hasSupportedCommands()) {
                                        SupportedCommandsProtobuf supportedCommands = setStateMessage.getSupportedCommands();
                                        C19981l.m26524f(supportedCommands, "getSupportedCommands(...)");
                                        C1236a.m2160l(c22941a2, supportedCommands);
                                    }
                                    c22941a2.toString();
                                    PlaybackStateProtobuf newState = c22941a2.f76616a;
                                    aVar.getClass();
                                    C19981l.m26525g(oldState, "oldState");
                                    C19981l.m26525g(newState, "newState");
                                    C7955f c7955f3 = C21550e.this.f69914b;
                                    c7955f3.getClass();
                                    C19981l.m26525g(oldState, "oldState");
                                    C19981l.m26525g(newState, "newState");
                                    oldState.name();
                                    newState.name();
                                    c7955f3.m10411a(new C7952c(c7955f3, oldState, newState, i11));
                                }
                                if (mediaRemoteMessageProtobufBuild.getSetStateMessage().getNowPlayingInfo().hasShuffleMode() || mediaRemoteMessageProtobufBuild.getSetStateMessage().getNowPlayingInfo().hasRepeatMode()) {
                                    ShuffleModeProtobuf shuffleMode3 = c22941a2.f76619d;
                                    RepeatModeProtobuf repeatMode3 = c22941a2.f76618c;
                                    aVar.getClass();
                                    C19981l.m26525g(shuffleMode3, "shuffleMode");
                                    C19981l.m26525g(repeatMode3, "repeatMode");
                                    C7955f c7955f4 = C21550e.this.f69914b;
                                    c7955f4.getClass();
                                    C19981l.m26525g(shuffleMode3, "shuffleMode");
                                    C19981l.m26525g(repeatMode3, "repeatMode");
                                    shuffleMode3.name();
                                    repeatMode3.name();
                                    LocalPlaybackQueueManager localPlaybackQueueManager = c7955f4.f27189e;
                                    localPlaybackQueueManager.setShuffleMode(C9906a.m14192e(shuffleMode3), false);
                                    localPlaybackQueueManager.setRepeatMode(C9906a.m14191d(repeatMode3));
                                }
                                if (mediaRemoteMessageProtobufBuild.getSetStateMessage().hasSupportedCommands()) {
                                    c23138f.f77242f = mediaRemoteMessageProtobufBuild.getSetStateMessage().getSupportedCommands();
                                    SupportedCommandsProtobuf supportedCommands2 = mediaRemoteMessageProtobufBuild.getSetStateMessage().getSupportedCommands();
                                    C19981l.m26524f(supportedCommands2, "getSupportedCommands(...)");
                                    C1236a.m2160l(c22941a2, supportedCommands2);
                                    SupportedCommandsProtobuf newSupportedCommands = c23138f.f77242f;
                                    C19981l.m26524f(newSupportedCommands, "supportedCommands");
                                    aVar.getClass();
                                    C19981l.m26525g(newSupportedCommands, "newSupportedCommands");
                                    final C7955f c7955f5 = C21550e.this.f69914b;
                                    c7955f5.getClass();
                                    C19981l.m26525g(newSupportedCommands, "newSupportedCommands");
                                    C21550e c21550e2 = c7955f5.f27190f;
                                    final int iM14193f = (c21550e2 == null || (c22941a = c21550e2.f69917e.f77241e) == null || (playbackStateProtobuf = c22941a.f76616a) == null) ? 3 : C9906a.m14193f(playbackStateProtobuf);
                                    c7955f5.m10411a(new InterfaceC21233l() { // from class: Y9.d
                                        @Override // p803oi.InterfaceC21233l
                                        public final Object invoke(Object obj) {
                                            MediaPlayerController.Listener listener = (MediaPlayerController.Listener) obj;
                                            C19981l.m26525g(listener, "listener");
                                            C7955f c7955f6 = c7955f5;
                                            int i13 = iM14193f;
                                            listener.onPlaybackStateChanged(c7955f6, i13, i13);
                                            return Unit.f64582a;
                                        }
                                    });
                                    CommandInfoProtobuf commandInfoProtobufM2919e = C1715f.m2919e(newSupportedCommands, CommandProtobuf.CommandProtobuf_ChangeRepeatMode);
                                    LocalPlaybackQueueManager localPlaybackQueueManager2 = c7955f5.f27189e;
                                    if (commandInfoProtobufM2919e != null && (repeatMode = commandInfoProtobufM2919e.getRepeatMode()) != null) {
                                        if (localPlaybackQueueManager2.canSetRepeatMode()) {
                                            C9906a.m14191d(repeatMode);
                                            localPlaybackQueueManager2.setRepeatMode(C9906a.m14191d(repeatMode));
                                        } else {
                                            C9906a.m14191d(repeatMode);
                                            c7955f5.f27194k = true;
                                        }
                                    }
                                    CommandInfoProtobuf commandInfoProtobufM2919e2 = C1715f.m2919e(newSupportedCommands, CommandProtobuf.CommandProtobuf_ChangeShuffleMode);
                                    if (commandInfoProtobufM2919e2 != null && (shuffleMode = commandInfoProtobufM2919e2.getShuffleMode()) != null) {
                                        if (localPlaybackQueueManager2.canSetShuffleMode()) {
                                            C9906a.m14192e(shuffleMode);
                                            localPlaybackQueueManager2.setShuffleMode(C9906a.m14192e(shuffleMode), false);
                                        } else {
                                            C9906a.m14192e(shuffleMode);
                                            c7955f5.f27194k = true;
                                        }
                                    }
                                    CommandInfoProtobuf commandInfoProtobufM2919e3 = C1715f.m2919e(newSupportedCommands, CommandProtobuf.CommandProtobuf_ChangeQueueEndAction);
                                    if (commandInfoProtobufM2919e3 == null || (currentQueueEndAction = commandInfoProtobufM2919e3.getCurrentQueueEndAction()) == null) {
                                        currentQueueEndAction = QueueEndActionProtobuf.Reset;
                                    }
                                    boolean z10 = currentQueueEndAction == QueueEndActionProtobuf.AutoPlay;
                                    if (localPlaybackQueueManager2.canSetContinuousPlaybackMode()) {
                                        localPlaybackQueueManager2.setContinuousPlaybackState(z10);
                                    } else {
                                        c7955f5.f27194k = true;
                                    }
                                }
                            }
                            if (mediaRemoteMessageProtobufBuild.hasUpdateContentItemMessage()) {
                                UpdateContentItemMessageProtobuf updateContentItemMessage = mediaRemoteMessageProtobufBuild.getUpdateContentItemMessage();
                                C19981l.m26524f(updateContentItemMessage, "getUpdateContentItemMessage(...)");
                                C19981l.m26525g(c22941a2, "<this>");
                                if (updateContentItemMessage.getContentItemsCount() > 0) {
                                    ContentItemProtobuf contentItemProtobuf2 = updateContentItemMessage.getContentItemsList().get(0);
                                    if (contentItemProtobuf2.hasMetadata()) {
                                        ContentItemMetadataProtobuf metadata = contentItemProtobuf2.getMetadata();
                                        C19981l.m26524f(metadata, "getMetadata(...)");
                                        if (metadata.hasPlaybackRate()) {
                                            c22941a2.f76617b = metadata.getPlaybackRate();
                                        }
                                    }
                                }
                                UpdateContentItemMessageProtobuf updateContentItemMessage2 = mediaRemoteMessageProtobufBuild.getUpdateContentItemMessage();
                                C19981l.m26524f(updateContentItemMessage2, "getUpdateContentItemMessage(...)");
                                C21549d c21549d2 = C21550e.this.f69918f;
                                c21549d2.getClass();
                                int contentItemsCount = updateContentItemMessage2.getContentItemsCount();
                                for (int i13 = 0; i13 < contentItemsCount; i13++) {
                                    ContentItemProtobuf contentItemProtobuf3 = updateContentItemMessage2.getContentItemsList().get(i13);
                                    synchronized (c21549d2) {
                                        C19981l.m26522d(contentItemProtobuf3);
                                        c21549d2.m28240a(contentItemProtobuf3);
                                        Unit unit2 = Unit.f64582a;
                                    }
                                }
                                C7955f c7955f6 = C21550e.this.f69914b;
                                c7955f6.getClass();
                                updateContentItemMessage2.getContentItemsCount();
                                c7955f6.m10411a(new C4544e(c7955f6, i10, updateContentItemMessage2));
                            }
                            if (mediaRemoteMessageProtobufBuild.hasPlayerClientParticipantsUpdateMessage()) {
                                PlayerClientParticipantsUpdateMessageProtobuf playerClientParticipantsUpdateMessage = mediaRemoteMessageProtobufBuild.getPlayerClientParticipantsUpdateMessage();
                                c23138f.f77248l = playerClientParticipantsUpdateMessage;
                                playerClientParticipantsUpdateMessage.getParticipantsCount();
                            }
                            Objects.toString(c22941a2);
                        } else {
                            continue;
                        }
                    } else {
                        ArrayList<Pair> arrayList = new ArrayList();
                        synchronized (c23144l) {
                            try {
                                Map<UUID, InterfaceC21233l<MediaRemoteMessageProtobuf, Unit>> waitingReply = c23144l.f77273f;
                                C19981l.m26524f(waitingReply, "waitingReply");
                                Iterator<Map.Entry<UUID, InterfaceC21233l<MediaRemoteMessageProtobuf, Unit>>> it = waitingReply.entrySet().iterator();
                                while (it.hasNext()) {
                                    Map.Entry<UUID, InterfaceC21233l<MediaRemoteMessageProtobuf, Unit>> next = it.next();
                                    UUID key = next.getKey();
                                    InterfaceC21233l<MediaRemoteMessageProtobuf, Unit> value = next.getValue();
                                    if (uuidFromString.compareTo(key) == 0) {
                                        Objects.toString(key);
                                        arrayList.add(new Pair(mediaRemoteMessageProtobufBuild, value));
                                        it.remove();
                                    }
                                }
                                Unit unit3 = Unit.f64582a;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        for (Pair pair : arrayList) {
                            ((InterfaceC21233l) pair.getSecond()).invoke(pair.getFirst());
                        }
                    }
                } catch (C17951L e10) {
                    String str2 = c23144l.f77269b;
                    String string = Arrays.toString(bArr2);
                    C19981l.m26524f(string, "toString(...)");
                    C1710a.m2904r(str2, string);
                    throw e10;
                }
            }
        }

        @Override // p932wc.InterfaceC24677b.a
        /* JADX INFO: renamed from: d */
        public final void mo29467d(C24676a[] participants) {
            C19981l.m26525g(participants, "participants");
            C23144l c23144l = C23144l.this;
            String str = c23144l.f77269b;
            for (C24676a c24676a : participants) {
                Objects.toString(c24676a);
            }
            C23138f c23138f = c23144l.f77274g;
            if (c23138f != null) {
                c23138f.f77243g = participants;
                C21550e.a aVar = c23138f.f77238b;
                aVar.getClass();
                C19981l.m26525g(participants, "participants");
                C7955f c7955f = C21550e.this.f69914b;
                c7955f.getClass();
                C19981l.m26525g(participants, "participants");
                C7858c c7858c = C4087Y.f13770a;
                C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new C7955f.e(participants, c7955f, null), 3);
            }
        }
    }

    /* JADX INFO: renamed from: sa.l$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final C0331q f77279a;

        /* JADX INFO: renamed from: b */
        public final C6948t f77280b;

        public b(C0331q c0331q, C6948t c6948t) {
            this.f77279a = c0331q;
            this.f77280b = c6948t;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f77279a.equals(bVar.f77279a) && this.f77280b.equals(bVar.f77280b);
        }

        public final int hashCode() {
            return this.f77280b.hashCode() + (this.f77279a.hashCode() * 31);
        }

        public final String toString() {
            return "Subscriber(check=" + this.f77279a + ", block=" + this.f77280b + ")";
        }
    }

    /* JADX INFO: renamed from: sa.l$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.remoteclient.transport.ProtoTransport$constructorTask$1", m24904f = "ProtoTransport.kt", m24905l = {77}, m24906m = "invokeSuspend")
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Integer>, Object> {

        /* JADX INFO: renamed from: a */
        public C23144l f77281a;

        /* JADX INFO: renamed from: b */
        public int f77282b;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C23144l.this.new c(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Integer> continuation) {
            return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            C23144l c23144l;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f77282b;
            C23144l c23144l2 = C23144l.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                String str = c23144l2.f77269b;
                C25093d.a aVar = C25093d.f85607o;
                Context context = c23144l2.f77268a;
                this.f77281a = c23144l2;
                this.f77282b = 1;
                obj = aVar.m31190a(context, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
                c23144l = c23144l2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c23144l = this.f77281a;
                C8541r.m11034b(obj);
            }
            c23144l.f77271d = (InterfaceC24677b) obj;
            InterfaceC24677b interfaceC24677b = c23144l2.f77271d;
            if (interfaceC24677b != null) {
                interfaceC24677b.mo30688d(c23144l2.f77270c);
                return new Integer(Log.i(c23144l2.f77269b, "SVGroupActivitiesImpl instance created."));
            }
            C19981l.m26531m("groupActivities");
            throw null;
        }
    }

    public C23144l(Context context) {
        this.f77268a = context;
        C7858c c7858c = C4087Y.f13770a;
        this.f77275h = C4101g.m6219a(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new c(null), 3);
        this.f77276i = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public final void m29462a(MediaRemoteMessageProtobuf msg) throws IOException {
        C19981l.m26525g(msg, "msg");
        MediaRemoteMessageProtobuf mediaRemoteMessageProtobufBuild = msg.toBuilder().setUniqueIdentifier(UUID.randomUUID().toString()).build();
        Objects.toString(mediaRemoteMessageProtobufBuild);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        mediaRemoteMessageProtobufBuild.writeDelimitedTo(byteArrayOutputStream);
        InterfaceC24677b interfaceC24677b = this.f77271d;
        if (interfaceC24677b == null) {
            C19981l.m26531m("groupActivities");
            throw null;
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        C19981l.m26524f(byteArray, "toByteArray(...)");
        interfaceC24677b.mo30685a(byteArray);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Serializable m29463b(MediaRemoteMessageProtobuf mediaRemoteMessageProtobuf, long j10, AbstractC18775c abstractC18775c) {
        C23145m c23145m;
        if (abstractC18775c instanceof C23145m) {
            c23145m = (C23145m) abstractC18775c;
            int i10 = c23145m.f77289f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c23145m.f77289f = i10 - Integer.MIN_VALUE;
            } else {
                c23145m = new C23145m(this, abstractC18775c);
            }
        } else {
            c23145m = new C23145m(this, abstractC18775c);
        }
        Object objM6184c = c23145m.f77287d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c23145m.f77289f;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM6184c);
                UUID uuidRandomUUID = UUID.randomUUID();
                MediaRemoteMessageProtobuf mediaRemoteMessageProtobufBuild = mediaRemoteMessageProtobuf.toBuilder().setUniqueIdentifier(UUID.randomUUID().toString()).setReplyIdentifier(uuidRandomUUID.toString()).build();
                Objects.toString(mediaRemoteMessageProtobufBuild);
                C23146n c23146n = new C23146n(null, mediaRemoteMessageProtobufBuild, this, uuidRandomUUID);
                c23145m.f77284a = this;
                c23145m.f77285b = mediaRemoteMessageProtobuf;
                c23145m.f77286c = j10;
                c23145m.f77289f = 1;
                objM6184c = C4076S0.m6184c(j10, c23146n, c23145m);
                if (objM6184c == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j10 = c23145m.f77286c;
                mediaRemoteMessageProtobuf = c23145m.f77285b;
                this = c23145m.f77284a;
                C8541r.m11034b(objM6184c);
            }
            return (MediaRemoteMessageProtobuf) objM6184c;
        } catch (C4073Q0 e10) {
            String str = this.f77269b;
            MediaRemoteMessageType type = mediaRemoteMessageProtobuf.getType();
            C2035a.m3380u(j10);
            Objects.toString(type);
            mediaRemoteMessageProtobuf.toString();
            C23138f c23138f = this.f77274g;
            if (c23138f != null) {
                c23138f.m29458c();
            }
            throw e10;
        }
    }
}
