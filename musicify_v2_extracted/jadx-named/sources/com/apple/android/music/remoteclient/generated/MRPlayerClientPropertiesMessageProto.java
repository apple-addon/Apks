package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.C18007q;
import com.google.protobuf.C18017v;
import com.google.protobuf.C18021x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class MRPlayerClientPropertiesMessageProto {
    private static C18007q.h descriptor = C18007q.h.m23973s(new String[]{"\n%MRPlayerClientPropertiesMessage.proto\u001a\u001cMRNowPlayingPlayerPath.proto\"x\n%PlayerClientPropertiesMessageProtobuf\u00121\n\nplayerPath\u0018\u0001 \u0001(\u000b2\u001d.NowPlayingPlayerPathProtobuf\u0012\u001c\n\u0014lastPlayingTimestamp\u0018\u0002 \u0001(\u0001BX\n.com.apple.android.music.remoteclient.generatedB$MRPlayerClientPropertiesMessageProtoP\u0001"}, new C18007q.h[]{MRNowPlayingPlayerPathProto.getDescriptor()});
    static final C18007q.b internal_static_PlayerClientPropertiesMessageProtobuf_descriptor;

    /* JADX INFO: renamed from: internal_static_PlayerClientPropertiesMessageProtobuf_fieldAccessorTable */
    static final AbstractC17945I.f f49650x6c4f1fa8;

    static {
        C18007q.b bVar = getDescriptor().m23975q().get(0);
        internal_static_PlayerClientPropertiesMessageProtobuf_descriptor = bVar;
        f49650x6c4f1fa8 = new AbstractC17945I.f(bVar, new String[]{"PlayerPath", "LastPlayingTimestamp"});
        MRNowPlayingPlayerPathProto.getDescriptor();
    }

    private MRPlayerClientPropertiesMessageProto() {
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
