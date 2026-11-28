package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.C18007q;
import com.google.protobuf.C18017v;
import com.google.protobuf.C18021x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class MRClientUpdatesConfigurationProto {
    private static C18007q.h descriptor = C18007q.h.m23973s(new String[]{"\n\"MRClientUpdatesConfiguration.proto\u001a\u001cMRNowPlayingPlayerPath.proto\"\u0081\u0002\n\"ClientUpdatesConfigurationProtobuf\u0012\u0019\n\u0011nowPlayingUpdates\u0018\u0001 \u0001(\b\u0012\u0016\n\u000eartworkUpdates\u0018\u0002 \u0001(\b\u0012\u0015\n\rvolumeUpdates\u0018\u0003 \u0001(\b\u0012\u0017\n\u000fkeyboardUpdates\u0018\u0004 \u0001(\b\u0012\u001b\n\u0013outputDeviceUpdates\u0018\u0005 \u0001(\b\u0012\u001d\n\u0015systemEndpointUpdates\u0018\u0006 \u0001(\b\u0012<\n\u0015subscribedPlayerPaths\u0018\u0007 \u0003(\u000b2\u001d.NowPlayingPlayerPathProtobufBU\n.com.apple.android.music.remoteclient.generatedB!MRClientUpdatesConfigurationProtoP\u0001"}, new C18007q.h[]{MRNowPlayingPlayerPathProto.getDescriptor()});
    static final C18007q.b internal_static_ClientUpdatesConfigurationProtobuf_descriptor;

    /* JADX INFO: renamed from: internal_static_ClientUpdatesConfigurationProtobuf_fieldAccessorTable */
    static final AbstractC17945I.f f49636xde7107fb;

    static {
        C18007q.b bVar = getDescriptor().m23975q().get(0);
        internal_static_ClientUpdatesConfigurationProtobuf_descriptor = bVar;
        f49636xde7107fb = new AbstractC17945I.f(bVar, new String[]{"NowPlayingUpdates", "ArtworkUpdates", "VolumeUpdates", "KeyboardUpdates", "OutputDeviceUpdates", "SystemEndpointUpdates", "SubscribedPlayerPaths"});
        MRNowPlayingPlayerPathProto.getDescriptor();
    }

    private MRClientUpdatesConfigurationProto() {
    }

    public static C18007q.h getDescriptor() {
        return descriptor;
    }

    public static void registerAllExtensions(C18021x c18021x) {
    }

    public static void registerAllExtensions(C18017v c18017v) {
        registerAllExtensions((C18021x) c18017v);
    }
}
