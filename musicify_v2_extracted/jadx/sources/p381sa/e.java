package p381sa;

import com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf;
import com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufKt;
import com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf;
import com.apple.android.music.remoteclient.generated.CommandOptionsProtobufKt;
import com.apple.android.music.remoteclient.generated.CommandProtobuf;
import com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf;
import com.apple.android.music.remoteclient.generated.Container;
import com.apple.android.music.remoteclient.generated.ContainerIdentifierSet;
import com.apple.android.music.remoteclient.generated.ContainerIdentifierSetKt;
import com.apple.android.music.remoteclient.generated.ContainerKt;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.remoteclient.generated.DelegateInfo;
import com.apple.android.music.remoteclient.generated.DelegateInfoKt;
import com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf;
import com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufKt;
import com.apple.android.music.remoteclient.generated.Item;
import com.apple.android.music.remoteclient.generated.ItemIdentifierSet;
import com.apple.android.music.remoteclient.generated.ItemIdentifierSetKt;
import com.apple.android.music.remoteclient.generated.ItemKt;
import com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf;
import com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt;
import com.apple.android.music.remoteclient.generated.MediaRemoteMessageType;
import com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf;
import com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufKt;
import com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf;
import com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufKt;
import com.apple.android.music.remoteclient.generated.RadioCreationProperties;
import com.apple.android.music.remoteclient.generated.RadioCreationPropertiesKt;
import com.apple.android.music.remoteclient.generated.RepeatModeProtobuf;
import com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf;
import com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufKt;
import com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf;
import com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobufKt;
import com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf;
import com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobufKt;
import com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf;
import com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf;
import com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt;
import com.apple.android.music.remoteclient.generated.Tracklist;
import com.apple.android.music.remoteclient.generated.TracklistKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p085dh.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    public static final NowPlayingClientProtobuf a() {
        NowPlayingClientProtobufKt.Dsl.Companion companion = NowPlayingClientProtobufKt.Dsl.INSTANCE;
        NowPlayingClientProtobuf.Builder builderNewBuilder = NowPlayingClientProtobuf.newBuilder();
        l.f(builderNewBuilder, "newBuilder(...)");
        NowPlayingClientProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setBundleIdentifier("(System Media Application)");
        return dsl_create._build();
    }

    public static final MediaRemoteMessageProtobuf b() {
        MediaRemoteMessageProtobufKt.Dsl.Companion companion = MediaRemoteMessageProtobufKt.Dsl.INSTANCE;
        MediaRemoteMessageProtobuf.Builder builderNewBuilder = MediaRemoteMessageProtobuf.newBuilder();
        l.f(builderNewBuilder, "newBuilder(...)");
        MediaRemoteMessageProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setType(MediaRemoteMessageType.MediaRemoteMessageType_ClientUpdatesConfiguration);
        ClientUpdatesConfigurationProtobufKt.Dsl.Companion companion2 = ClientUpdatesConfigurationProtobufKt.Dsl.INSTANCE;
        ClientUpdatesConfigurationProtobuf.Builder builderNewBuilder2 = ClientUpdatesConfigurationProtobuf.newBuilder();
        l.f(builderNewBuilder2, "newBuilder(...)");
        ClientUpdatesConfigurationProtobufKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
        dsl_create2.setNowPlayingUpdates(true);
        a subscribedPlayerPaths = dsl_create2.getSubscribedPlayerPaths();
        NowPlayingPlayerPathProtobufKt.Dsl.Companion companion3 = NowPlayingPlayerPathProtobufKt.Dsl.INSTANCE;
        NowPlayingPlayerPathProtobuf.Builder builderNewBuilder3 = NowPlayingPlayerPathProtobuf.newBuilder();
        l.f(builderNewBuilder3, "newBuilder(...)");
        NowPlayingPlayerPathProtobufKt.Dsl dsl_create3 = companion3._create(builderNewBuilder3);
        dsl_create3.setClient(a());
        Unit unit = Unit.f62964a;
        dsl_create2.addSubscribedPlayerPaths(subscribedPlayerPaths, dsl_create3._build());
        dsl_create.setClientUpdatesConfigMessage(dsl_create2._build());
        return dsl_create._build();
    }

    public static final MediaRemoteMessageProtobuf c(ConnectionStateProtobuf state) {
        l.g(state, "state");
        state.toString();
        MediaRemoteMessageProtobufKt.Dsl.Companion companion = MediaRemoteMessageProtobufKt.Dsl.INSTANCE;
        MediaRemoteMessageProtobuf.Builder builderNewBuilder = MediaRemoteMessageProtobuf.newBuilder();
        l.f(builderNewBuilder, "newBuilder(...)");
        MediaRemoteMessageProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setType(MediaRemoteMessageType.MediaRemoteMessageType_SetConnectionState);
        SetConnectionStateMessageProtobufKt.Dsl.Companion companion2 = SetConnectionStateMessageProtobufKt.Dsl.INSTANCE;
        SetConnectionStateMessageProtobuf.Builder builderNewBuilder2 = SetConnectionStateMessageProtobuf.newBuilder();
        l.f(builderNewBuilder2, "newBuilder(...)");
        SetConnectionStateMessageProtobufKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
        dsl_create2.setState(state);
        dsl_create.setConnectionState(dsl_create2._build());
        return dsl_create._build();
    }

    public static final MediaRemoteMessageProtobuf d(String str, String name, String moduleId) {
        l.g(name, "name");
        l.g(moduleId, "moduleId");
        MediaRemoteMessageProtobufKt.Dsl.Companion companion = MediaRemoteMessageProtobufKt.Dsl.INSTANCE;
        MediaRemoteMessageProtobuf.Builder builderNewBuilder = MediaRemoteMessageProtobuf.newBuilder();
        l.f(builderNewBuilder, "newBuilder(...)");
        MediaRemoteMessageProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setType(MediaRemoteMessageType.MediaRemoteMessageType_DeviceInfo);
        DeviceInfoMessageProtobufKt.Dsl.Companion companion2 = DeviceInfoMessageProtobufKt.Dsl.INSTANCE;
        DeviceInfoMessageProtobuf.Builder builderNewBuilder2 = DeviceInfoMessageProtobuf.newBuilder();
        l.f(builderNewBuilder2, "newBuilder(...)");
        DeviceInfoMessageProtobufKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
        dsl_create2.setDeviceUID(str);
        dsl_create2.setName(name);
        dsl_create2.setModelID(moduleId);
        dsl_create2.setProtocolVersion(1L);
        dsl_create2.setSupportsSharedQueue(true);
        dsl_create2.setPreferredEncoding(DeviceInfoMessageProtobuf.PreferredEncoding.JSON);
        dsl_create2.setLastSupportedMessageType(132);
        dsl_create.setDeviceInfoMessage(dsl_create2._build());
        return dsl_create._build();
    }

    public static final MediaRemoteMessageProtobuf e(RepeatModeProtobuf repeatMode) {
        l.g(repeatMode, "repeatMode");
        repeatMode.toString();
        MediaRemoteMessageProtobufKt.Dsl.Companion companion = MediaRemoteMessageProtobufKt.Dsl.INSTANCE;
        MediaRemoteMessageProtobuf.Builder builderNewBuilder = MediaRemoteMessageProtobuf.newBuilder();
        l.f(builderNewBuilder, "newBuilder(...)");
        MediaRemoteMessageProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setType(MediaRemoteMessageType.MediaRemoteMessageType_SendCommand);
        SendCommandMessageProtobufKt.Dsl.Companion companion2 = SendCommandMessageProtobufKt.Dsl.INSTANCE;
        SendCommandMessageProtobuf.Builder builderNewBuilder2 = SendCommandMessageProtobuf.newBuilder();
        l.f(builderNewBuilder2, "newBuilder(...)");
        SendCommandMessageProtobufKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
        dsl_create2.setCommand(CommandProtobuf.CommandProtobuf_ChangeRepeatMode);
        CommandOptionsProtobufKt.Dsl.Companion companion3 = CommandOptionsProtobufKt.Dsl.INSTANCE;
        CommandOptionsProtobuf.Builder builderNewBuilder3 = CommandOptionsProtobuf.newBuilder();
        l.f(builderNewBuilder3, "newBuilder(...)");
        CommandOptionsProtobufKt.Dsl dsl_create3 = companion3._create(builderNewBuilder3);
        dsl_create3.setRepeatMode(repeatMode);
        dsl_create2.setOptions(dsl_create3._build());
        NowPlayingPlayerPathProtobufKt.Dsl.Companion companion4 = NowPlayingPlayerPathProtobufKt.Dsl.INSTANCE;
        NowPlayingPlayerPathProtobuf.Builder builderNewBuilder4 = NowPlayingPlayerPathProtobuf.newBuilder();
        l.f(builderNewBuilder4, "newBuilder(...)");
        NowPlayingPlayerPathProtobufKt.Dsl dsl_create4 = companion4._create(builderNewBuilder4);
        dsl_create4.setClient(a());
        dsl_create2.setPlayerPath(dsl_create4._build());
        dsl_create.setSendCommandMessage(dsl_create2._build());
        return dsl_create._build();
    }

    public static final MediaRemoteMessageProtobuf f(ShuffleModeProtobuf shuffleMode) {
        l.g(shuffleMode, "shuffleMode");
        shuffleMode.toString();
        MediaRemoteMessageProtobufKt.Dsl.Companion companion = MediaRemoteMessageProtobufKt.Dsl.INSTANCE;
        MediaRemoteMessageProtobuf.Builder builderNewBuilder = MediaRemoteMessageProtobuf.newBuilder();
        l.f(builderNewBuilder, "newBuilder(...)");
        MediaRemoteMessageProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setType(MediaRemoteMessageType.MediaRemoteMessageType_SendCommand);
        SendCommandMessageProtobufKt.Dsl.Companion companion2 = SendCommandMessageProtobufKt.Dsl.INSTANCE;
        SendCommandMessageProtobuf.Builder builderNewBuilder2 = SendCommandMessageProtobuf.newBuilder();
        l.f(builderNewBuilder2, "newBuilder(...)");
        SendCommandMessageProtobufKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
        dsl_create2.setCommand(CommandProtobuf.CommandProtobuf_ChangeShuffleMode);
        CommandOptionsProtobufKt.Dsl.Companion companion3 = CommandOptionsProtobufKt.Dsl.INSTANCE;
        CommandOptionsProtobuf.Builder builderNewBuilder3 = CommandOptionsProtobuf.newBuilder();
        l.f(builderNewBuilder3, "newBuilder(...)");
        CommandOptionsProtobufKt.Dsl dsl_create3 = companion3._create(builderNewBuilder3);
        dsl_create3.setShuffleMode(shuffleMode);
        dsl_create2.setOptions(dsl_create3._build());
        NowPlayingPlayerPathProtobufKt.Dsl.Companion companion4 = NowPlayingPlayerPathProtobufKt.Dsl.INSTANCE;
        NowPlayingPlayerPathProtobuf.Builder builderNewBuilder4 = NowPlayingPlayerPathProtobuf.newBuilder();
        l.f(builderNewBuilder4, "newBuilder(...)");
        NowPlayingPlayerPathProtobufKt.Dsl dsl_create4 = companion4._create(builderNewBuilder4);
        dsl_create4.setClient(a());
        dsl_create2.setPlayerPath(dsl_create4._build());
        dsl_create.setSendCommandMessage(dsl_create2._build());
        return dsl_create._build();
    }

    public static final MediaRemoteMessageProtobuf g(String contentItemId) {
        l.g(contentItemId, "contentItemId");
        MediaRemoteMessageProtobufKt.Dsl.Companion companion = MediaRemoteMessageProtobufKt.Dsl.INSTANCE;
        MediaRemoteMessageProtobuf.Builder builderNewBuilder = MediaRemoteMessageProtobuf.newBuilder();
        l.f(builderNewBuilder, "newBuilder(...)");
        MediaRemoteMessageProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setType(MediaRemoteMessageType.MediaRemoteMessageType_SendCommand);
        SendCommandMessageProtobufKt.Dsl.Companion companion2 = SendCommandMessageProtobufKt.Dsl.INSTANCE;
        SendCommandMessageProtobuf.Builder builderNewBuilder2 = SendCommandMessageProtobuf.newBuilder();
        l.f(builderNewBuilder2, "newBuilder(...)");
        SendCommandMessageProtobufKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
        dsl_create2.setCommand(CommandProtobuf.CommandProtobuf_PlayItemInPlaybackQueue);
        CommandOptionsProtobufKt.Dsl.Companion companion3 = CommandOptionsProtobufKt.Dsl.INSTANCE;
        CommandOptionsProtobuf.Builder builderNewBuilder3 = CommandOptionsProtobuf.newBuilder();
        l.f(builderNewBuilder3, "newBuilder(...)");
        CommandOptionsProtobufKt.Dsl dsl_create3 = companion3._create(builderNewBuilder3);
        dsl_create3.setContentItemID(contentItemId);
        dsl_create2.setOptions(dsl_create3._build());
        NowPlayingPlayerPathProtobufKt.Dsl.Companion companion4 = NowPlayingPlayerPathProtobufKt.Dsl.INSTANCE;
        NowPlayingPlayerPathProtobuf.Builder builderNewBuilder4 = NowPlayingPlayerPathProtobuf.newBuilder();
        l.f(builderNewBuilder4, "newBuilder(...)");
        NowPlayingPlayerPathProtobufKt.Dsl dsl_create4 = companion4._create(builderNewBuilder4);
        dsl_create4.setClient(a());
        dsl_create2.setPlayerPath(dsl_create4._build());
        dsl_create.setSendCommandMessage(dsl_create2._build());
        return dsl_create._build();
    }

    public static final MediaRemoteMessageProtobuf h(double d10) {
        MediaRemoteMessageProtobufKt.Dsl.Companion companion = MediaRemoteMessageProtobufKt.Dsl.INSTANCE;
        MediaRemoteMessageProtobuf.Builder builderNewBuilder = MediaRemoteMessageProtobuf.newBuilder();
        l.f(builderNewBuilder, "newBuilder(...)");
        MediaRemoteMessageProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setType(MediaRemoteMessageType.MediaRemoteMessageType_SendCommand);
        SendCommandMessageProtobufKt.Dsl.Companion companion2 = SendCommandMessageProtobufKt.Dsl.INSTANCE;
        SendCommandMessageProtobuf.Builder builderNewBuilder2 = SendCommandMessageProtobuf.newBuilder();
        l.f(builderNewBuilder2, "newBuilder(...)");
        SendCommandMessageProtobufKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
        dsl_create2.setCommand(CommandProtobuf.CommandProtobuf_SeekToPlaybackPosition);
        CommandOptionsProtobufKt.Dsl.Companion companion3 = CommandOptionsProtobufKt.Dsl.INSTANCE;
        CommandOptionsProtobuf.Builder builderNewBuilder3 = CommandOptionsProtobuf.newBuilder();
        l.f(builderNewBuilder3, "newBuilder(...)");
        CommandOptionsProtobufKt.Dsl dsl_create3 = companion3._create(builderNewBuilder3);
        dsl_create3.setPlaybackPosition(d10 / ((double) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE));
        dsl_create2.setOptions(dsl_create3._build());
        NowPlayingPlayerPathProtobufKt.Dsl.Companion companion4 = NowPlayingPlayerPathProtobufKt.Dsl.INSTANCE;
        NowPlayingPlayerPathProtobuf.Builder builderNewBuilder4 = NowPlayingPlayerPathProtobuf.newBuilder();
        l.f(builderNewBuilder4, "newBuilder(...)");
        NowPlayingPlayerPathProtobufKt.Dsl dsl_create4 = companion4._create(builderNewBuilder4);
        dsl_create4.setClient(a());
        dsl_create2.setPlayerPath(dsl_create4._build());
        dsl_create.setSendCommandMessage(dsl_create2._build());
        return dsl_create._build();
    }

    public static final MediaRemoteMessageProtobuf i(Container.ContainerType containerType, ArrayList items, b insertPosition, String featureName, String str, boolean z10) {
        l.g(containerType, "containerType");
        l.g(items, "items");
        l.g(insertPosition, "insertPosition");
        l.g(featureName, "featureName");
        TracklistKt.Dsl.Companion companion = TracklistKt.Dsl.INSTANCE;
        Tracklist.Builder builderNewBuilder = Tracklist.newBuilder();
        l.f(builderNewBuilder, "newBuilder(...)");
        TracklistKt.Dsl dsl_create = companion._create(builderNewBuilder);
        a container = dsl_create.getContainer();
        ContainerKt.Dsl.Companion companion2 = ContainerKt.Dsl.INSTANCE;
        Container.Builder builderNewBuilder2 = Container.newBuilder();
        l.f(builderNewBuilder2, "newBuilder(...)");
        ContainerKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
        dsl_create2.setContainerType(containerType);
        ContainerIdentifierSetKt.Dsl.Companion companion3 = ContainerIdentifierSetKt.Dsl.INSTANCE;
        ContainerIdentifierSet.Builder builderNewBuilder3 = ContainerIdentifierSet.newBuilder();
        l.f(builderNewBuilder3, "newBuilder(...)");
        ContainerIdentifierSetKt.Dsl dsl_create3 = companion3._create(builderNewBuilder3);
        dsl_create3.setStoreAdamID(0L);
        dsl_create2.setIdentifierSet(dsl_create3._build());
        Iterator it = items.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            a item = dsl_create2.getItem();
            ItemKt.Dsl.Companion companion4 = ItemKt.Dsl.INSTANCE;
            Item.Builder builderNewBuilder4 = Item.newBuilder();
            l.f(builderNewBuilder4, "newBuilder(...)");
            ItemKt.Dsl dsl_create4 = companion4._create(builderNewBuilder4);
            dsl_create4.setMediaType(aVar.f75501b);
            ItemIdentifierSetKt.Dsl.Companion companion5 = ItemIdentifierSetKt.Dsl.INSTANCE;
            ItemIdentifierSet.Builder builderNewBuilder5 = ItemIdentifierSet.newBuilder();
            l.f(builderNewBuilder5, "newBuilder(...)");
            ItemIdentifierSetKt.Dsl dsl_create5 = companion5._create(builderNewBuilder5);
            dsl_create5.setStoreAdamID(aVar.f75500a);
            dsl_create4.setIdentifierSet(dsl_create5._build());
            Unit unit = Unit.f62964a;
            dsl_create2.addItem(item, dsl_create4._build());
        }
        dsl_create2.setPlayActivityFeatureName(featureName);
        Unit unit2 = Unit.f62964a;
        dsl_create.addContainer(container, dsl_create2._build());
        a accountInfo = dsl_create.getAccountInfo();
        DelegateInfoKt.Dsl.Companion companion6 = DelegateInfoKt.Dsl.INSTANCE;
        DelegateInfo.Builder builderNewBuilder6 = DelegateInfo.newBuilder();
        l.f(builderNewBuilder6, "newBuilder(...)");
        DelegateInfoKt.Dsl dsl_create6 = companion6._create(builderNewBuilder6);
        dsl_create6.addAccountCapabilities(dsl_create6.getAccountCapabilities(), z10 ? DelegateInfo.AccountCapabilities.CATALOG_PLAYBACK : DelegateInfo.AccountCapabilities.NONE);
        dsl_create.addAccountInfo(accountInfo, dsl_create6._build());
        Tracklist tracklist_build = dsl_create._build();
        CommandOptionsProtobufKt.Dsl.Companion companion7 = CommandOptionsProtobufKt.Dsl.INSTANCE;
        CommandOptionsProtobuf.Builder builderNewBuilder7 = CommandOptionsProtobuf.newBuilder();
        l.f(builderNewBuilder7, "newBuilder(...)");
        CommandOptionsProtobufKt.Dsl dsl_create7 = companion7._create(builderNewBuilder7);
        dsl_create7.setPlaybackQueueInsertionPosition(insertPosition.g());
        if (insertPosition == b.Specified) {
            if (insertPosition.a() != null) {
                String strA = insertPosition.a();
                l.d(strA);
                dsl_create7.setInsertAfterContentItemID(strA);
            } else {
                String strE = insertPosition.e();
                l.d(strE);
                dsl_create7.setInsertBeforeContentItemID(strE);
            }
        }
        SystemPlaybackQueueProtobufKt.Dsl.Companion companion8 = SystemPlaybackQueueProtobufKt.Dsl.INSTANCE;
        SystemPlaybackQueueProtobuf.Builder builderNewBuilder8 = SystemPlaybackQueueProtobuf.newBuilder();
        l.f(builderNewBuilder8, "newBuilder(...)");
        SystemPlaybackQueueProtobufKt.Dsl dsl_create8 = companion8._create(builderNewBuilder8);
        dsl_create8.setReplaceIntent(SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent.SystemPlaybackQueueReplaceIntentNonDestructive);
        dsl_create8.setType(SystemPlaybackQueueProtobuf.SystemPlaybackQueueType.SystemPlaybackQueueTypeCustom);
        dsl_create8.setIsRequestingImmediatePlayback(false);
        dsl_create8.setCustomData(SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.newBuilder().setIdentifier("com.apple.music.playbackqueue.tracklist").setData(tracklist_build.toByteString()).build());
        dsl_create7.setSystemAppPlaybackQueue(dsl_create8._build());
        if (str != null) {
            dsl_create7.setAssociatedParticipantIdentifier(str);
        }
        return m(CommandProtobuf.CommandProtobuf_InsertIntoPlaybackQueue, dsl_create7._build());
    }

    public static final MediaRemoteMessageProtobuf j(Container.ContainerType containerType, ArrayList items, boolean z10, String featureName, String str, boolean z11, Boolean bool) {
        l.g(containerType, "containerType");
        l.g(items, "items");
        l.g(featureName, "featureName");
        TracklistKt.Dsl.Companion companion = TracklistKt.Dsl.INSTANCE;
        Tracklist.Builder builderNewBuilder = Tracklist.newBuilder();
        l.f(builderNewBuilder, "newBuilder(...)");
        TracklistKt.Dsl dsl_create = companion._create(builderNewBuilder);
        a container = dsl_create.getContainer();
        ContainerKt.Dsl.Companion companion2 = ContainerKt.Dsl.INSTANCE;
        Container.Builder builderNewBuilder2 = Container.newBuilder();
        l.f(builderNewBuilder2, "newBuilder(...)");
        ContainerKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
        dsl_create2.setContainerType(containerType);
        ContainerIdentifierSetKt.Dsl.Companion companion3 = ContainerIdentifierSetKt.Dsl.INSTANCE;
        ContainerIdentifierSet.Builder builderNewBuilder3 = ContainerIdentifierSet.newBuilder();
        l.f(builderNewBuilder3, "newBuilder(...)");
        ContainerIdentifierSetKt.Dsl dsl_create3 = companion3._create(builderNewBuilder3);
        dsl_create3.setStoreAdamID(0L);
        dsl_create2.setIdentifierSet(dsl_create3._build());
        Iterator it = items.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            a item = dsl_create2.getItem();
            ItemKt.Dsl.Companion companion4 = ItemKt.Dsl.INSTANCE;
            Item.Builder builderNewBuilder4 = Item.newBuilder();
            l.f(builderNewBuilder4, "newBuilder(...)");
            ItemKt.Dsl dsl_create4 = companion4._create(builderNewBuilder4);
            dsl_create4.setMediaType(aVar.f75501b);
            ItemIdentifierSetKt.Dsl.Companion companion5 = ItemIdentifierSetKt.Dsl.INSTANCE;
            ItemIdentifierSet.Builder builderNewBuilder5 = ItemIdentifierSet.newBuilder();
            l.f(builderNewBuilder5, "newBuilder(...)");
            ItemIdentifierSetKt.Dsl dsl_create5 = companion5._create(builderNewBuilder5);
            dsl_create5.setStoreAdamID(aVar.f75500a);
            dsl_create4.setIdentifierSet(dsl_create5._build());
            Unit unit = Unit.f62964a;
            dsl_create2.addItem(item, dsl_create4._build());
        }
        dsl_create2.setPlayActivityFeatureName(featureName);
        Unit unit2 = Unit.f62964a;
        dsl_create.addContainer(container, dsl_create2._build());
        a accountInfo = dsl_create.getAccountInfo();
        DelegateInfoKt.Dsl.Companion companion6 = DelegateInfoKt.Dsl.INSTANCE;
        DelegateInfo.Builder builderNewBuilder6 = DelegateInfo.newBuilder();
        l.f(builderNewBuilder6, "newBuilder(...)");
        DelegateInfoKt.Dsl dsl_create6 = companion6._create(builderNewBuilder6);
        dsl_create6.addAccountCapabilities(dsl_create6.getAccountCapabilities(), z11 ? DelegateInfo.AccountCapabilities.CATALOG_PLAYBACK : DelegateInfo.AccountCapabilities.NONE);
        dsl_create.addAccountInfo(accountInfo, dsl_create6._build());
        Tracklist tracklist_build = dsl_create._build();
        Objects.toString(tracklist_build);
        CommandOptionsProtobufKt.Dsl.Companion companion7 = CommandOptionsProtobufKt.Dsl.INSTANCE;
        CommandOptionsProtobuf.Builder builderNewBuilder7 = CommandOptionsProtobuf.newBuilder();
        l.f(builderNewBuilder7, "newBuilder(...)");
        CommandOptionsProtobufKt.Dsl dsl_create7 = companion7._create(builderNewBuilder7);
        SystemPlaybackQueueProtobufKt.Dsl.Companion companion8 = SystemPlaybackQueueProtobufKt.Dsl.INSTANCE;
        SystemPlaybackQueueProtobuf.Builder builderNewBuilder8 = SystemPlaybackQueueProtobuf.newBuilder();
        l.f(builderNewBuilder8, "newBuilder(...)");
        SystemPlaybackQueueProtobufKt.Dsl dsl_create8 = companion8._create(builderNewBuilder8);
        dsl_create8.setReplaceIntent(SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent.SystemPlaybackQueueReplaceIntentClearUpNext);
        dsl_create8.setType(SystemPlaybackQueueProtobuf.SystemPlaybackQueueType.SystemPlaybackQueueTypeCustom);
        dsl_create8.setIsRequestingImmediatePlayback(z10);
        dsl_create8.setCustomData(SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.newBuilder().setIdentifier("com.apple.music.playbackqueue.tracklist").setData(tracklist_build.toByteString()).build());
        dsl_create7.setSystemAppPlaybackQueue(dsl_create8._build());
        if ((bool.booleanValue() ? Boolean.TRUE : null) != null) {
            dsl_create7.setShuffleMode(ShuffleModeProtobuf.ShuffleModeProtobuf_Songs);
        }
        if (str != null) {
            dsl_create7.setAssociatedParticipantIdentifier(str);
        }
        return m(CommandProtobuf.CommandProtobuf_SetPlaybackQueue, dsl_create7._build());
    }

    public static final MediaRemoteMessageProtobuf k(String stationId, boolean z10, String str, boolean z11) {
        l.g(stationId, "stationId");
        RadioCreationPropertiesKt.Dsl.Companion companion = RadioCreationPropertiesKt.Dsl.INSTANCE;
        RadioCreationProperties.Builder builderNewBuilder = RadioCreationProperties.newBuilder();
        l.f(builderNewBuilder, "newBuilder(...)");
        RadioCreationPropertiesKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setRadioStationID(stationId);
        DelegateInfoKt.Dsl.Companion companion2 = DelegateInfoKt.Dsl.INSTANCE;
        DelegateInfo.Builder builderNewBuilder2 = DelegateInfo.newBuilder();
        l.f(builderNewBuilder2, "newBuilder(...)");
        DelegateInfoKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
        dsl_create2.addAccountCapabilities(dsl_create2.getAccountCapabilities(), z11 ? DelegateInfo.AccountCapabilities.CATALOG_PLAYBACK : DelegateInfo.AccountCapabilities.NONE);
        dsl_create.setAccountInfo(dsl_create2._build());
        RadioCreationProperties radioCreationProperties_build = dsl_create._build();
        CommandOptionsProtobufKt.Dsl.Companion companion3 = CommandOptionsProtobufKt.Dsl.INSTANCE;
        CommandOptionsProtobuf.Builder builderNewBuilder3 = CommandOptionsProtobuf.newBuilder();
        l.f(builderNewBuilder3, "newBuilder(...)");
        CommandOptionsProtobufKt.Dsl dsl_create3 = companion3._create(builderNewBuilder3);
        SystemPlaybackQueueProtobufKt.Dsl.Companion companion4 = SystemPlaybackQueueProtobufKt.Dsl.INSTANCE;
        SystemPlaybackQueueProtobuf.Builder builderNewBuilder4 = SystemPlaybackQueueProtobuf.newBuilder();
        l.f(builderNewBuilder4, "newBuilder(...)");
        SystemPlaybackQueueProtobufKt.Dsl dsl_create4 = companion4._create(builderNewBuilder4);
        dsl_create4.setReplaceIntent(SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent.SystemPlaybackQueueReplaceIntentClearUpNext);
        dsl_create4.setType(SystemPlaybackQueueProtobuf.SystemPlaybackQueueType.SystemPlaybackQueueTypeCustom);
        dsl_create4.setIsRequestingImmediatePlayback(z10);
        dsl_create4.setCustomData(SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.newBuilder().setIdentifier("com.apple.music.playbackqueue.radio").setData(radioCreationProperties_build.toByteString()).build());
        dsl_create3.setSystemAppPlaybackQueue(dsl_create4._build());
        if (str != null) {
            dsl_create3.setAssociatedParticipantIdentifier(str);
        }
        return m(CommandProtobuf.CommandProtobuf_SetPlaybackQueue, dsl_create3._build());
    }

    public static final MediaRemoteMessageProtobuf l(float f10) {
        MediaRemoteMessageProtobufKt.Dsl.Companion companion = MediaRemoteMessageProtobufKt.Dsl.INSTANCE;
        MediaRemoteMessageProtobuf.Builder builderNewBuilder = MediaRemoteMessageProtobuf.newBuilder();
        l.f(builderNewBuilder, "newBuilder(...)");
        MediaRemoteMessageProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setType(MediaRemoteMessageType.MediaRemoteMessageType_SetVolume);
        SetVolumeMessageProtobufKt.Dsl.Companion companion2 = SetVolumeMessageProtobufKt.Dsl.INSTANCE;
        SetVolumeMessageProtobuf.Builder builderNewBuilder2 = SetVolumeMessageProtobuf.newBuilder();
        l.f(builderNewBuilder2, "newBuilder(...)");
        SetVolumeMessageProtobufKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
        dsl_create2.setVolume(f10);
        dsl_create.setSetVolumeMessage(dsl_create2._build());
        return dsl_create._build();
    }

    public static final MediaRemoteMessageProtobuf m(CommandProtobuf commandProtobuf, CommandOptionsProtobuf commandOptionsProtobuf) {
        Objects.toString(commandProtobuf);
        MediaRemoteMessageProtobufKt.Dsl.Companion companion = MediaRemoteMessageProtobufKt.Dsl.INSTANCE;
        MediaRemoteMessageProtobuf.Builder builderNewBuilder = MediaRemoteMessageProtobuf.newBuilder();
        l.f(builderNewBuilder, "newBuilder(...)");
        MediaRemoteMessageProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setType(MediaRemoteMessageType.MediaRemoteMessageType_SendCommand);
        SendCommandMessageProtobufKt.Dsl.Companion companion2 = SendCommandMessageProtobufKt.Dsl.INSTANCE;
        SendCommandMessageProtobuf.Builder builderNewBuilder2 = SendCommandMessageProtobuf.newBuilder();
        l.f(builderNewBuilder2, "newBuilder(...)");
        SendCommandMessageProtobufKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
        dsl_create2.setCommand(commandProtobuf);
        dsl_create2.setOptions(commandOptionsProtobuf);
        NowPlayingPlayerPathProtobufKt.Dsl.Companion companion3 = NowPlayingPlayerPathProtobufKt.Dsl.INSTANCE;
        NowPlayingPlayerPathProtobuf.Builder builderNewBuilder3 = NowPlayingPlayerPathProtobuf.newBuilder();
        l.f(builderNewBuilder3, "newBuilder(...)");
        NowPlayingPlayerPathProtobufKt.Dsl dsl_create3 = companion3._create(builderNewBuilder3);
        dsl_create3.setClient(a());
        dsl_create2.setPlayerPath(dsl_create3._build());
        dsl_create.setSendCommandMessage(dsl_create2._build());
        return dsl_create._build();
    }
}
