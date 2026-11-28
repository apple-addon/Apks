package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.C18007q;
import com.google.protobuf.C18017v;
import com.google.protobuf.C18021x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class MRNotificationMessageProto {
    private static C18007q.h descriptor = C18007q.h.m23973s(new String[]{"\n\u001bMRNotificationMessage.proto\u001a\u001cMRNowPlayingPlayerPath.proto\"x\n\u001bNotificationMessageProtobuf\u0012\u0014\n\fnotification\u0018\u0001 \u0003(\t\u0012\u0010\n\buserInfo\u0018\u0002 \u0003(\f\u00121\n\nplayerPath\u0018\u0003 \u0003(\u000b2\u001d.NowPlayingPlayerPathProtobufBN\n.com.apple.android.music.remoteclient.generatedB\u001aMRNotificationMessageProtoP\u0001"}, new C18007q.h[]{MRNowPlayingPlayerPathProto.getDescriptor()});
    static final C18007q.b internal_static_NotificationMessageProtobuf_descriptor;
    static final AbstractC17945I.f internal_static_NotificationMessageProtobuf_fieldAccessorTable;

    static {
        C18007q.b bVar = getDescriptor().m23975q().get(0);
        internal_static_NotificationMessageProtobuf_descriptor = bVar;
        internal_static_NotificationMessageProtobuf_fieldAccessorTable = new AbstractC17945I.f(bVar, new String[]{"Notification", "UserInfo", "PlayerPath"});
        MRNowPlayingPlayerPathProto.getDescriptor();
    }

    private MRNotificationMessageProto() {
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
