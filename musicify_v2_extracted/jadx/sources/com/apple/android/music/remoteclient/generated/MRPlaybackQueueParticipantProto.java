package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.C4908q;
import com.google.protobuf.C4917v;
import com.google.protobuf.C4919x;
import com.google.protobuf.I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class MRPlaybackQueueParticipantProto {
    private static C4908q.h descriptor = C4908q.h.s(new String[]{"\n MRPlaybackQueueParticipant.proto\u001a\u0014MRUserIdentity.proto\u001a\u001cMRNowPlayingPlayerPath.proto\"_\n PlaybackQueueParticipantProtobuf\u0012\u0012\n\nidentifier\u0018\u0001 \u0001(\t\u0012'\n\bidentity\u0018\u0002 \u0001(\u000b2\u0015.UserIdentityProtobuf\"\u009b\u0001\n-PlayerClientParticipantsUpdateMessageProtobuf\u00121\n\nplayerPath\u0018\u0001 \u0001(\u000b2\u001d.NowPlayingPlayerPathProtobuf\u00127\n\fparticipants\u0018\u0002 \u0003(\u000b2!.PlaybackQueueParticipantProtobufBS\n.com.apple.android.music.remoteclient.generatedB\u001fMRPlaybackQueueParticipantProtoP\u0001"}, new C4908q.h[]{MRUserIdentityProto.getDescriptor(), MRNowPlayingPlayerPathProto.getDescriptor()});
    static final C4908q.b internal_static_PlaybackQueueParticipantProtobuf_descriptor;
    static final I.f internal_static_PlaybackQueueParticipantProtobuf_fieldAccessorTable;
    static final C4908q.b internal_static_PlayerClientParticipantsUpdateMessageProtobuf_descriptor;
    static final I.f internal_static_PlayerClientParticipantsUpdateMessageProtobuf_fieldAccessorTable;

    static {
        C4908q.b bVar = getDescriptor().q().get(0);
        internal_static_PlaybackQueueParticipantProtobuf_descriptor = bVar;
        internal_static_PlaybackQueueParticipantProtobuf_fieldAccessorTable = new I.f(bVar, new String[]{"Identifier", "Identity"});
        C4908q.b bVar2 = getDescriptor().q().get(1);
        internal_static_PlayerClientParticipantsUpdateMessageProtobuf_descriptor = bVar2;
        internal_static_PlayerClientParticipantsUpdateMessageProtobuf_fieldAccessorTable = new I.f(bVar2, new String[]{"PlayerPath", "Participants"});
        MRUserIdentityProto.getDescriptor();
        MRNowPlayingPlayerPathProto.getDescriptor();
    }

    private MRPlaybackQueueParticipantProto() {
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
