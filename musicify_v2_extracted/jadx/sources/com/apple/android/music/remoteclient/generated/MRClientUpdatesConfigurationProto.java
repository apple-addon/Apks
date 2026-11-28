package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.C4908q;
import com.google.protobuf.C4917v;
import com.google.protobuf.C4919x;
import com.google.protobuf.I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class MRClientUpdatesConfigurationProto {
    private static C4908q.h descriptor = C4908q.h.s(new String[]{"\n\"MRClientUpdatesConfiguration.proto\u001a\u001cMRNowPlayingPlayerPath.proto\"\u0081\u0002\n\"ClientUpdatesConfigurationProtobuf\u0012\u0019\n\u0011nowPlayingUpdates\u0018\u0001 \u0001(\b\u0012\u0016\n\u000eartworkUpdates\u0018\u0002 \u0001(\b\u0012\u0015\n\rvolumeUpdates\u0018\u0003 \u0001(\b\u0012\u0017\n\u000fkeyboardUpdates\u0018\u0004 \u0001(\b\u0012\u001b\n\u0013outputDeviceUpdates\u0018\u0005 \u0001(\b\u0012\u001d\n\u0015systemEndpointUpdates\u0018\u0006 \u0001(\b\u0012<\n\u0015subscribedPlayerPaths\u0018\u0007 \u0003(\u000b2\u001d.NowPlayingPlayerPathProtobufBU\n.com.apple.android.music.remoteclient.generatedB!MRClientUpdatesConfigurationProtoP\u0001"}, new C4908q.h[]{MRNowPlayingPlayerPathProto.getDescriptor()});
    static final C4908q.b internal_static_ClientUpdatesConfigurationProtobuf_descriptor;
    static final I.f internal_static_ClientUpdatesConfigurationProtobuf_fieldAccessorTable;

    static {
        C4908q.b bVar = getDescriptor().q().get(0);
        internal_static_ClientUpdatesConfigurationProtobuf_descriptor = bVar;
        internal_static_ClientUpdatesConfigurationProtobuf_fieldAccessorTable = new I.f(bVar, new String[]{"NowPlayingUpdates", "ArtworkUpdates", "VolumeUpdates", "KeyboardUpdates", "OutputDeviceUpdates", "SystemEndpointUpdates", "SubscribedPlayerPaths"});
        MRNowPlayingPlayerPathProto.getDescriptor();
    }

    private MRClientUpdatesConfigurationProto() {
    }

    public static C4908q.h getDescriptor() {
        return descriptor;
    }

    public static void registerAllExtensions(C4919x c4919x) {
    }

    public static void registerAllExtensions(C4917v c4917v) {
        registerAllExtensions((C4919x) c4917v);
    }
}
