package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class MRPlaybackQueueProto {
    private static com.google.protobuf.C4908q.h descriptor;
    static final com.google.protobuf.C4908q.b internal_static_PlaybackQueueCapabilitiesProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_PlaybackQueueCapabilitiesProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_PlaybackQueueContextProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_PlaybackQueueContextProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_PlaybackQueueProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_PlaybackQueueProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_PlaybackQueueRequestProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_PlaybackQueueRequestProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackCustomDataQueueProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackCustomDataQueueProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackGenericTracklistQueueProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackGenericTracklistQueueProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_SystemPlaybackQueueProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_SystemPlaybackQueueProtobuf_fieldAccessorTable = null;

    static {
            java.lang.String r0 = "\n\u0015MRPlaybackQueue.proto\u001a\u0013MRContentItem.proto\u001a\u001cMRNowPlayingPlayerPath.proto\u001a\u0012MRRepeatMode.proto\u001a\u0013MRShuffleMode.proto\u001a MRPlaybackQueueParticipant.proto\"0\n\u001cPlaybackQueueContextProtobuf\u0012\u0010\n\brevision\u0018\u0001 \u0001(\t\"å\u0002\n\u0015PlaybackQueueProtobuf\u0012\u0010\n\blocation\u0018\u0001 \u0001(\u0005\u0012)\n\u000bcontentItem\u0018\u0002 \u0003(\u000b2\u0014.ContentItemProtobuf\u0012.\n\u0007context\u0018\u0003 \u0001(\u000b2\u001d.PlaybackQueueContextProtobuf\u0012\u0011\n\trequestID\u0018\u0004 \u0001(\t\u00129\n\u0012resolvedPlayerPath\u0018\u0005 \u0001(\u000b2\u001d.NowPlayingPlayerPathProtobuf\u0012+\n\u001fsendingPlaybackQueueTransaction\u0018\u0006 \u0001(\bB\u0002\u0018\u0001\u0012\u0017\n\u000fqueueIdentifier\u0018\u0007 \u0001(\t\u0012.\n\fparticipants\u0018\b \u0003(\u000b2\u0014.ContentItemProtobufB\u0002\u0018\u0001\u0012\u001b\n\u0013homeUserIdentifiers\u0018\t \u0003(\t\"\u0090\u0005\n\u001cPlaybackQueueRequestProtobuf\u0012\u0010\n\blocation\u0018\u0001 \u0001(\u0005\u0012\u000e\n\u0006length\u0018\u0002 \u0001(\u0005\u0012\u0017\n\u000fincludeMetadata\u0018\u0003 \u0001(\b\u0012\u0014\n\fartworkWidth\u0018\u0004 \u0001(\u0001\u0012\u0015\n\rartworkHeight\u0018\u0005 \u0001(\u0001\u0012\u0015\n\rincludeLyrics\u0018\u0006 \u0001(\b\u0012\u0017\n\u000fincludeSections\u0018\u0007 \u0001(\b\u0012\u0013\n\u000bincludeInfo\u0018\b \u0001(\b\u0012\u001e\n\u0016includeLanguageOptions\u0018\t \u0001(\b\u0012.\n\u0007context\u0018\n \u0001(\u000b2\u001d.PlaybackQueueContextProtobuf\u0012\u0011\n\trequestID\u0018\u000b \u0001(\t\u0012\u001e\n\u0016contentItemIdentifiers\u0018\f \u0003(\t\u0012/\n'returnContentItemAssetsInUserCompletion\u0018\r \u0001(\b\u00121\n\nplayerPath\u0018\u000e \u0001(\u000b2\u001d.NowPlayingPlayerPathProtobuf\u0012\u0015\n\rcachingPolicy\u0018\u000f \u0001(\u0005\u0012\r\n\u0005label\u0018\u0010 \u0001(\t\u0012%\n\u001disLegacyNowPlayingInfoRequest\u0018\u0011 \u0001(\b\u0012\u001f\n\u0013includeParticipants\u0018\u0012 \u0001(\bB\u0002\u0018\u0001\u0012&\n\u001eincludeAvailableArtworkFormats\u0018\u0013 \u0001(\b\u0012\u001f\n\u0017requestedArtworkFormats\u0018\u0014 \u0003(\t\u0012%\n\u001drequestedRemoteArtworkFormats\u0018\u0015 \u0003(\t\"s\n!PlaybackQueueCapabilitiesProtobuf\u0012\u0016\n\u000erequestByRange\u0018\u0001 \u0001(\b\u0012\u001c\n\u0014requestByIdentifiers\u0018\u0002 \u0001(\b\u0012\u0018\n\u0010requestByRequest\u0018\u0003 \u0001(\b\"\u008e\t\n\u001bSystemPlaybackQueueProtobuf\u0012B\n\u0004type\u0018\u0001 \u0002(\u000e24.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType\u0012T\n\rreplaceIntent\u0018\u0002 \u0001(\u000e2=.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent\u0012%\n\u001disRequestingImmediatePlayback\u0018\u0003 \u0001(\b\u0012\u0013\n\u000bfeatureName\u0018\u0004 \u0001(\t\u0012V\n\ncustomData\u0018\u0006 \u0001(\u000b2B.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf\u0012[\n\ttracklist\u0018\u0007 \u0001(\u000b2H.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf\u0012\u0010\n\buserInfo\u0018\b \u0001(\f\u0012\u000f\n\u0007metrics\u0018\t \u0001(\f\u001aÚ\u0001\n+SystemPlaybackGenericTracklistQueueProtobuf\u0012\u001c\n\u0014firstTrackIdentifier\u0018\u0001 \u0001(\t\u0012\u0018\n\u0010trackIdentifiers\u0018\u0002 \u0001(\t\u0012\u001f\n\u0017collectionIdentifierSet\u0018\u0003 \u0001(\f\u0012)\n\u000bshuffleMode\u0018\u0004 \u0001(\u000e2\u0014.ShuffleModeProtobuf\u0012'\n\nrepeatMode\u0018\u0005 \u0001(\u000e2\u0013.RepeatModeProtobuf\u001aI\n%SystemPlaybackCustomDataQueueProtobuf\u0012\u0012\n\nidentifier\u0018\u0001 \u0002(\t\u0012\f\n\u0004data\u0018\u0002 \u0002(\f\"¦\u0001\n\u0017SystemPlaybackQueueType\u0012\"\n\u001eSystemPlaybackQueueTypeUnknown\u0010\u0001\u0012\"\n\u001eSystemPlaybackQueueTypeGeneric\u0010\u0002\u0012!\n\u001dSystemPlaybackQueueTypeCustom\u0010\u0003\u0012 \n\u001cSystemPlaybackQueueTypeEmpty\u0010\u0004\"ï\u0001\n SystemPlaybackQueueReplaceIntent\u00122\n.SystemPlaybackQueueReplaceIntentNonDestructive\u0010\u0001\u0012/\n+SystemPlaybackQueueReplaceIntentClearUpNext\u0010\u0002\u0012.\n*SystemPlaybackQueueReplaceIntentKeepUpNext\u0010\u0003\u00126\n2SystemPlaybackQueueReplaceIntentLeaveSharedSession\u0010\u0004BH\n.com.apple.android.music.remoteclient.generatedB\u0014MRPlaybackQueueProtoP\u0001"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            com.google.protobuf.q$h r1 = com.apple.android.music.remoteclient.generated.MRContentItemProto.getDescriptor()
            com.google.protobuf.q$h r2 = com.apple.android.music.remoteclient.generated.MRNowPlayingPlayerPathProto.getDescriptor()
            com.google.protobuf.q$h r3 = com.apple.android.music.remoteclient.generated.MRRepeatModeProto.getDescriptor()
            com.google.protobuf.q$h r4 = com.apple.android.music.remoteclient.generated.MRShuffleModeProto.getDescriptor()
            com.google.protobuf.q$h r5 = com.apple.android.music.remoteclient.generated.MRPlaybackQueueParticipantProto.getDescriptor()
            com.google.protobuf.q$h[] r1 = new com.google.protobuf.C4908q.h[]{r1, r2, r3, r4, r5}
            com.google.protobuf.q$h r0 = com.google.protobuf.C4908q.h.s(r0, r1)
            com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.descriptor = r0
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_PlaybackQueueContextProtobuf_descriptor = r0
            com.google.protobuf.I$f r2 = new com.google.protobuf.I$f
            java.lang.String r3 = "Revision"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r2.<init>(r0, r3)
            com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_PlaybackQueueContextProtobuf_fieldAccessorTable = r2
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r2 = 1
            java.lang.Object r0 = r0.get(r2)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_PlaybackQueueProtobuf_descriptor = r0
            com.google.protobuf.I$f r3 = new com.google.protobuf.I$f
            java.lang.String r11 = "Participants"
            java.lang.String r12 = "HomeUserIdentifiers"
            java.lang.String r4 = "Location"
            java.lang.String r5 = "ContentItem"
            java.lang.String r6 = "Context"
            java.lang.String r7 = "RequestID"
            java.lang.String r8 = "ResolvedPlayerPath"
            java.lang.String r9 = "SendingPlaybackQueueTransaction"
            java.lang.String r10 = "QueueIdentifier"
            java.lang.String[] r4 = new java.lang.String[]{r4, r5, r6, r7, r8, r9, r10, r11, r12}
            r3.<init>(r0, r4)
            com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_PlaybackQueueProtobuf_fieldAccessorTable = r3
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r3 = 2
            java.lang.Object r0 = r0.get(r3)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_PlaybackQueueRequestProtobuf_descriptor = r0
            com.google.protobuf.I$f r3 = new com.google.protobuf.I$f
            java.lang.String r23 = "RequestedArtworkFormats"
            java.lang.String r24 = "RequestedRemoteArtworkFormats"
            java.lang.String r4 = "Location"
            java.lang.String r5 = "Length"
            java.lang.String r6 = "IncludeMetadata"
            java.lang.String r7 = "ArtworkWidth"
            java.lang.String r8 = "ArtworkHeight"
            java.lang.String r9 = "IncludeLyrics"
            java.lang.String r10 = "IncludeSections"
            java.lang.String r11 = "IncludeInfo"
            java.lang.String r12 = "IncludeLanguageOptions"
            java.lang.String r13 = "Context"
            java.lang.String r14 = "RequestID"
            java.lang.String r15 = "ContentItemIdentifiers"
            java.lang.String r16 = "ReturnContentItemAssetsInUserCompletion"
            java.lang.String r17 = "PlayerPath"
            java.lang.String r18 = "CachingPolicy"
            java.lang.String r19 = "Label"
            java.lang.String r20 = "IsLegacyNowPlayingInfoRequest"
            java.lang.String r21 = "IncludeParticipants"
            java.lang.String r22 = "IncludeAvailableArtworkFormats"
            java.lang.String[] r4 = new java.lang.String[]{r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24}
            r3.<init>(r0, r4)
            com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_PlaybackQueueRequestProtobuf_fieldAccessorTable = r3
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r3 = 3
            java.lang.Object r0 = r0.get(r3)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_PlaybackQueueCapabilitiesProtobuf_descriptor = r0
            com.google.protobuf.I$f r3 = new com.google.protobuf.I$f
            java.lang.String r4 = "RequestByIdentifiers"
            java.lang.String r5 = "RequestByRequest"
            java.lang.String r6 = "RequestByRange"
            java.lang.String[] r4 = new java.lang.String[]{r6, r4, r5}
            r3.<init>(r0, r4)
            com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_PlaybackQueueCapabilitiesProtobuf_fieldAccessorTable = r3
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r3 = 4
            java.lang.Object r0 = r0.get(r3)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_descriptor = r0
            com.google.protobuf.I$f r3 = new com.google.protobuf.I$f
            java.lang.String r10 = "UserInfo"
            java.lang.String r11 = "Metrics"
            java.lang.String r4 = "Type"
            java.lang.String r5 = "ReplaceIntent"
            java.lang.String r6 = "IsRequestingImmediatePlayback"
            java.lang.String r7 = "FeatureName"
            java.lang.String r8 = "CustomData"
            java.lang.String r9 = "Tracklist"
            java.lang.String[] r4 = new java.lang.String[]{r4, r5, r6, r7, r8, r9, r10, r11}
            r3.<init>(r0, r4)
            com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_fieldAccessorTable = r3
            java.util.List r3 = r0.t()
            java.lang.Object r1 = r3.get(r1)
            com.google.protobuf.q$b r1 = (com.google.protobuf.C4908q.b) r1
            com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackGenericTracklistQueueProtobuf_descriptor = r1
            com.google.protobuf.I$f r3 = new com.google.protobuf.I$f
            java.lang.String r4 = "ShuffleMode"
            java.lang.String r5 = "RepeatMode"
            java.lang.String r6 = "FirstTrackIdentifier"
            java.lang.String r7 = "TrackIdentifiers"
            java.lang.String r8 = "CollectionIdentifierSet"
            java.lang.String[] r4 = new java.lang.String[]{r6, r7, r8, r4, r5}
            r3.<init>(r1, r4)
            com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackGenericTracklistQueueProtobuf_fieldAccessorTable = r3
            java.util.List r0 = r0.t()
            java.lang.Object r0 = r0.get(r2)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackCustomDataQueueProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String r2 = "Identifier"
            java.lang.String r3 = "Data"
            java.lang.String[] r2 = new java.lang.String[]{r2, r3}
            r1.<init>(r0, r2)
            com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackCustomDataQueueProtobuf_fieldAccessorTable = r1
            com.apple.android.music.remoteclient.generated.MRContentItemProto.getDescriptor()
            com.apple.android.music.remoteclient.generated.MRNowPlayingPlayerPathProto.getDescriptor()
            com.apple.android.music.remoteclient.generated.MRRepeatModeProto.getDescriptor()
            com.apple.android.music.remoteclient.generated.MRShuffleModeProto.getDescriptor()
            com.apple.android.music.remoteclient.generated.MRPlaybackQueueParticipantProto.getDescriptor()
            return
    }

    private MRPlaybackQueueProto() {
            r0 = this;
            r0.<init>()
            return
    }

    public static com.google.protobuf.C4908q.h getDescriptor() {
            com.google.protobuf.q$h r0 = com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.descriptor
            return r0
    }

    public static void registerAllExtensions(com.google.protobuf.C4917v r0) {
            registerAllExtensions(r0)
            return
    }

    public static void registerAllExtensions(com.google.protobuf.C4919x r0) {
            return
    }
}
