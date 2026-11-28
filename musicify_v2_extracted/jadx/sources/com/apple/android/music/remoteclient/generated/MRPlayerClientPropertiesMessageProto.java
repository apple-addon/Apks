package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.C4908q;
import com.google.protobuf.C4917v;
import com.google.protobuf.C4919x;
import com.google.protobuf.I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class MRPlayerClientPropertiesMessageProto {
    private static C4908q.h descriptor = C4908q.h.s(new String[]{"\n%MRPlayerClientPropertiesMessage.proto\u001a\u001cMRNowPlayingPlayerPath.proto\"x\n%PlayerClientPropertiesMessageProtobuf\u00121\n\nplayerPath\u0018\u0001 \u0001(\u000b2\u001d.NowPlayingPlayerPathProtobuf\u0012\u001c\n\u0014lastPlayingTimestamp\u0018\u0002 \u0001(\u0001BX\n.com.apple.android.music.remoteclient.generatedB$MRPlayerClientPropertiesMessageProtoP\u0001"}, new C4908q.h[]{MRNowPlayingPlayerPathProto.getDescriptor()});
    static final C4908q.b internal_static_PlayerClientPropertiesMessageProtobuf_descriptor;
    static final I.f internal_static_PlayerClientPropertiesMessageProtobuf_fieldAccessorTable;

    static {
        C4908q.b bVar = getDescriptor().q().get(0);
        internal_static_PlayerClientPropertiesMessageProtobuf_descriptor = bVar;
        internal_static_PlayerClientPropertiesMessageProtobuf_fieldAccessorTable = new I.f(bVar, new String[]{"PlayerPath", "LastPlayingTimestamp"});
        MRNowPlayingPlayerPathProto.getDescriptor();
    }

    private MRPlayerClientPropertiesMessageProto() {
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
