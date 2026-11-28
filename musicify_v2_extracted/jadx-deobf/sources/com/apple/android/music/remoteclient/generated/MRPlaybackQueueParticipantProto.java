package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.C18007q;
import com.google.protobuf.C18017v;
import com.google.protobuf.C18021x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class MRPlaybackQueueParticipantProto {
    private static C18007q.h descriptor = C18007q.h.m23973s(new String[]{"\n MRPlaybackQueueParticipant.proto\u001a\u0014MRUserIdentity.proto\u001a\u001cMRNowPlayingPlayerPath.proto\"_\n PlaybackQueueParticipantProtobuf\u0012\u0012\n\nidentifier\u0018\u0001 \u0001(\t\u0012'\n\bidentity\u0018\u0002 \u0001(\u000b2\u0015.UserIdentityProtobuf\"\u009b\u0001\n-PlayerClientParticipantsUpdateMessageProtobuf\u00121\n\nplayerPath\u0018\u0001 \u0001(\u000b2\u001d.NowPlayingPlayerPathProtobuf\u00127\n\fparticipants\u0018\u0002 \u0003(\u000b2!.PlaybackQueueParticipantProtobufBS\n.com.apple.android.music.remoteclient.generatedB\u001fMRPlaybackQueueParticipantProtoP\u0001"}, new C18007q.h[]{MRUserIdentityProto.getDescriptor(), MRNowPlayingPlayerPathProto.getDescriptor()});
    static final C18007q.b internal_static_PlaybackQueueParticipantProtobuf_descriptor;

    /* JADX INFO: renamed from: internal_static_PlaybackQueueParticipantProtobuf_fieldAccessorTable */
    static final AbstractC17945I.f f49642xe1898b95;

    /* JADX INFO: renamed from: internal_static_PlayerClientParticipantsUpdateMessageProtobuf_descriptor */
    static final C18007q.b f49643x4bd85000;

    /* JADX INFO: renamed from: internal_static_PlayerClientParticipantsUpdateMessageProtobuf_fieldAccessorTable */
    static final AbstractC17945I.f f49644x79f7767e;

    static {
        C18007q.b bVar = getDescriptor().m23975q().get(0);
        internal_static_PlaybackQueueParticipantProtobuf_descriptor = bVar;
        f49642xe1898b95 = new AbstractC17945I.f(bVar, new String[]{"Identifier", "Identity"});
        C18007q.b bVar2 = getDescriptor().m23975q().get(1);
        f49643x4bd85000 = bVar2;
        f49644x79f7767e = new AbstractC17945I.f(bVar2, new String[]{"PlayerPath", "Participants"});
        MRUserIdentityProto.getDescriptor();
        MRNowPlayingPlayerPathProto.getDescriptor();
    }

    private MRPlaybackQueueParticipantProto() {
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
