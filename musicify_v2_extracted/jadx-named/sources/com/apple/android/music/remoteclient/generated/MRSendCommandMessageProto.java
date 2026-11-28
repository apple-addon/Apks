package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.C18007q;
import com.google.protobuf.C18017v;
import com.google.protobuf.C18021x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class MRSendCommandMessageProto {
    private static C18007q.h descriptor = C18007q.h.m23973s(new String[]{"\n\u001aMRSendCommandMessage.proto\u001a\u000fMRCommand.proto\u001a\u0016MRCommandOptions.proto\u001a\u001cMRNowPlayingPlayerPath.proto\"\u009c\u0001\n\u001aSendCommandMessageProtobuf\u0012!\n\u0007command\u0018\u0001 \u0001(\u000e2\u0010.CommandProtobuf\u0012(\n\u0007options\u0018\u0002 \u0001(\u000b2\u0017.CommandOptionsProtobuf\u00121\n\nplayerPath\u0018\u0003 \u0001(\u000b2\u001d.NowPlayingPlayerPathProtobufBM\n.com.apple.android.music.remoteclient.generatedB\u0019MRSendCommandMessageProtoP\u0001"}, new C18007q.h[]{MRCommandProto.getDescriptor(), MRCommandOptionsProto.getDescriptor(), MRNowPlayingPlayerPathProto.getDescriptor()});
    static final C18007q.b internal_static_SendCommandMessageProtobuf_descriptor;
    static final AbstractC17945I.f internal_static_SendCommandMessageProtobuf_fieldAccessorTable;

    static {
        C18007q.b bVar = getDescriptor().m23975q().get(0);
        internal_static_SendCommandMessageProtobuf_descriptor = bVar;
        internal_static_SendCommandMessageProtobuf_fieldAccessorTable = new AbstractC17945I.f(bVar, new String[]{"Command", "Options", "PlayerPath"});
        MRCommandProto.getDescriptor();
        MRCommandOptionsProto.getDescriptor();
        MRNowPlayingPlayerPathProto.getDescriptor();
    }

    private MRSendCommandMessageProto() {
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
