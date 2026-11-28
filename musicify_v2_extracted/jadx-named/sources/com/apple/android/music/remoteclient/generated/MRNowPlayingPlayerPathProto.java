package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.C18007q;
import com.google.protobuf.C18017v;
import com.google.protobuf.C18021x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class MRNowPlayingPlayerPathProto {
    private static C18007q.h descriptor = C18007q.h.m23973s(new String[]{"\n\u001cMRNowPlayingPlayerPath.proto\u001a\rMRColor.proto\u001a\u0019MRDeviceInfoMessage.proto\"§\u0001\n\u000eOriginProtobuf\u0012\u0019\n\u0004type\u0018\u0001 \u0001(\u000e2\u000b.OriginType\u0012\u0013\n\u000bdisplayName\u0018\u0002 \u0001(\t\u0012\u0012\n\nidentifier\u0018\u0003 \u0001(\u0005\u00128\n\u0014deviceInfoDeprecated\u0018\u0004 \u0001(\u000b2\u001a.DeviceInfoMessageProtobuf\u0012\u0017\n\u000fisLocallyHosted\u0018\u0005 \u0001(\b\"ã\u0002\n\u0018NowPlayingClientProtobuf\u0012\u0019\n\u0011processIdentifier\u0018\u0001 \u0001(\u0005\u0012\u0018\n\u0010bundleIdentifier\u0018\u0002 \u0001(\t\u0012)\n!parentApplicationBundleIdentifier\u0018\u0003 \u0001(\t\u0012\u001d\n\u0015processUserIdentifier\u0018\u0004 \u0001(\u0005\u00129\n\u0014nowPlayingVisibility\u0018\u0005 \u0001(\u000e2\u001b.NowPlayingClientVisibility\u0012!\n\ttintColor\u0018\u0006 \u0001(\u000b2\u000e.ColorProtobuf\u0012\u0013\n\u000bdisplayName\u0018\u0007 \u0001(\t\u0012)\n!extendedBundleIdentifierHierarchy\u0018\b \u0003(\t\u0012\u0019\n\u0011isEmptyDeprecated\u0018\t \u0001(\b\u0012\u000f\n\u0007iconURL\u0018\n \u0001(\t\"\u0087\u0002\n\u0018NowPlayingPlayerProtobuf\u0012\u0012\n\nidentifier\u0018\u0001 \u0001(\t\u0012\u0013\n\u000bdisplayName\u0018\u0002 \u0001(\t\u0012D\n\u0010audioSessionType\u0018\u0004 \u0001(\u000e2*.NowPlayingPlayerProtobuf.AudioSessionType\u0012\u0013\n\u000bmxSessionID\u0018\u0005 \u0003(\u0003\u0012\u0016\n\u000eaudioSessionID\u0018\u0006 \u0001(\r\u0012\u000f\n\u0007iconURL\u0018\u0007 \u0001(\t\">\n\u0010AudioSessionType\u0012\u000b\n\u0007Default\u0010\u0000\u0012\f\n\bLongForm\u0010\u0001\u0012\u000f\n\u000bIndependent\u0010\u0002\"\u0095\u0001\n\u001cNowPlayingPlayerPathProtobuf\u0012\u001f\n\u0006origin\u0018\u0001 \u0001(\u000b2\u000f.OriginProtobuf\u0012)\n\u0006client\u0018\u0002 \u0001(\u000b2\u0019.NowPlayingClientProtobuf\u0012)\n\u0006player\u0018\u0003 \u0001(\u000b2\u0019.NowPlayingPlayerProtobuf*#\n\nOriginType\u0012\t\n\u0005Local\u0010\u0001\u0012\n\n\u0006Custom\u0010\u0002*m\n\u001aNowPlayingClientVisibility\u0012\r\n\tUndefined\u0010\u0000\u0012\u0011\n\rAlwaysVisible\u0010\u0001\u0012\u001b\n\u0017VisibleWhenBackgrounded\u0010\u0002\u0012\u0010\n\fNeverVisible\u0010\u0003BO\n.com.apple.android.music.remoteclient.generatedB\u001bMRNowPlayingPlayerPathProtoP\u0001"}, new C18007q.h[]{MRColorProto.getDescriptor(), MRDeviceInfoMessageProto.getDescriptor()});
    static final C18007q.b internal_static_NowPlayingClientProtobuf_descriptor;
    static final AbstractC17945I.f internal_static_NowPlayingClientProtobuf_fieldAccessorTable;
    static final C18007q.b internal_static_NowPlayingPlayerPathProtobuf_descriptor;
    static final AbstractC17945I.f internal_static_NowPlayingPlayerPathProtobuf_fieldAccessorTable;
    static final C18007q.b internal_static_NowPlayingPlayerProtobuf_descriptor;
    static final AbstractC17945I.f internal_static_NowPlayingPlayerProtobuf_fieldAccessorTable;
    static final C18007q.b internal_static_OriginProtobuf_descriptor;
    static final AbstractC17945I.f internal_static_OriginProtobuf_fieldAccessorTable;

    static {
        C18007q.b bVar = getDescriptor().m23975q().get(0);
        internal_static_OriginProtobuf_descriptor = bVar;
        internal_static_OriginProtobuf_fieldAccessorTable = new AbstractC17945I.f(bVar, new String[]{"Type", "DisplayName", "Identifier", "DeviceInfoDeprecated", "IsLocallyHosted"});
        C18007q.b bVar2 = getDescriptor().m23975q().get(1);
        internal_static_NowPlayingClientProtobuf_descriptor = bVar2;
        internal_static_NowPlayingClientProtobuf_fieldAccessorTable = new AbstractC17945I.f(bVar2, new String[]{"ProcessIdentifier", "BundleIdentifier", "ParentApplicationBundleIdentifier", "ProcessUserIdentifier", "NowPlayingVisibility", "TintColor", "DisplayName", "ExtendedBundleIdentifierHierarchy", "IsEmptyDeprecated", "IconURL"});
        C18007q.b bVar3 = getDescriptor().m23975q().get(2);
        internal_static_NowPlayingPlayerProtobuf_descriptor = bVar3;
        internal_static_NowPlayingPlayerProtobuf_fieldAccessorTable = new AbstractC17945I.f(bVar3, new String[]{"Identifier", "DisplayName", "AudioSessionType", "MxSessionID", "AudioSessionID", "IconURL"});
        C18007q.b bVar4 = getDescriptor().m23975q().get(3);
        internal_static_NowPlayingPlayerPathProtobuf_descriptor = bVar4;
        internal_static_NowPlayingPlayerPathProtobuf_fieldAccessorTable = new AbstractC17945I.f(bVar4, new String[]{"Origin", "Client", "Player"});
        MRColorProto.getDescriptor();
        MRDeviceInfoMessageProto.getDescriptor();
    }

    private MRNowPlayingPlayerPathProto() {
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
