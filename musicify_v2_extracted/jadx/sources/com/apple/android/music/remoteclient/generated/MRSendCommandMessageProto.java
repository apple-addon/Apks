package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.C4908q;
import com.google.protobuf.C4917v;
import com.google.protobuf.C4919x;
import com.google.protobuf.I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class MRSendCommandMessageProto {
    private static C4908q.h descriptor = C4908q.h.s(new String[]{"\n\u001aMRSendCommandMessage.proto\u001a\u000fMRCommand.proto\u001a\u0016MRCommandOptions.proto\u001a\u001cMRNowPlayingPlayerPath.proto\"\u009c\u0001\n\u001aSendCommandMessageProtobuf\u0012!\n\u0007command\u0018\u0001 \u0001(\u000e2\u0010.CommandProtobuf\u0012(\n\u0007options\u0018\u0002 \u0001(\u000b2\u0017.CommandOptionsProtobuf\u00121\n\nplayerPath\u0018\u0003 \u0001(\u000b2\u001d.NowPlayingPlayerPathProtobufBM\n.com.apple.android.music.remoteclient.generatedB\u0019MRSendCommandMessageProtoP\u0001"}, new C4908q.h[]{MRCommandProto.getDescriptor(), MRCommandOptionsProto.getDescriptor(), MRNowPlayingPlayerPathProto.getDescriptor()});
    static final C4908q.b internal_static_SendCommandMessageProtobuf_descriptor;
    static final I.f internal_static_SendCommandMessageProtobuf_fieldAccessorTable;

    static {
        C4908q.b bVar = getDescriptor().q().get(0);
        internal_static_SendCommandMessageProtobuf_descriptor = bVar;
        internal_static_SendCommandMessageProtobuf_fieldAccessorTable = new I.f(bVar, new String[]{"Command", "Options", "PlayerPath"});
        MRCommandProto.getDescriptor();
        MRCommandOptionsProto.getDescriptor();
        MRNowPlayingPlayerPathProto.getDescriptor();
    }

    private MRSendCommandMessageProto() {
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
