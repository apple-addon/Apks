package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class MRVolumeMessageProto {
    private static com.google.protobuf.C4908q.h descriptor;
    static final com.google.protobuf.C4908q.b internal_static_AdjustVolumeMessageProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_AdjustVolumeMessageProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_GetVolumeControlCapabilitiesMessageProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_GetVolumeControlCapabilitiesMessageProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_GetVolumeControlCapabilitiesResultMessageProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_GetVolumeControlCapabilitiesResultMessageProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_GetVolumeMessageProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_GetVolumeMessageProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_GetVolumeMutedMessageProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_GetVolumeMutedMessageProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_GetVolumeMutedResultMessageProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_GetVolumeMutedResultMessageProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_GetVolumeResultMessageProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_GetVolumeResultMessageProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_SetVolumeMessageProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_SetVolumeMessageProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_SetVolumeMutedMessageProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_SetVolumeMutedMessageProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_VolumeControlAvailabilityProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_VolumeControlAvailabilityProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_VolumeControlCapabilitiesDidChangeMessageProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_VolumeControlCapabilitiesDidChangeMessageProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_VolumeDidChangeMessageProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_VolumeDidChangeMessageProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_VolumeMutedDidChangeMessageProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_VolumeMutedDidChangeMessageProtobuf_fieldAccessorTable = null;

    static {
            java.lang.String r0 = "\n\u0015MRVolumeMessage.proto\u001a\u0016MRRequestDetails.proto\"F\n+GetVolumeControlCapabilitiesMessageProtobuf\u0012\u0017\n\u000foutputDeviceUID\u0018\u0001 \u0001(\t\"m\n1GetVolumeControlCapabilitiesResultMessageProtobuf\u00128\n\fcapabilities\u0018\u0001 \u0001(\u000b2\".VolumeControlAvailabilityProtobuf\"\u009b\u0001\n1VolumeControlCapabilitiesDidChangeMessageProtobuf\u00128\n\fcapabilities\u0018\u0001 \u0001(\u000b2\".VolumeControlAvailabilityProtobuf\u0012\u0013\n\u000bendpointUID\u0018\u0003 \u0001(\t\u0012\u0017\n\u000foutputDeviceUID\u0018\u0004 \u0001(\t\"_\n!VolumeControlAvailabilityProtobuf\u0012\u001e\n\u0016volumeControlAvailable\u0018\u0001 \u0001(\b\u0012\u001a\n\u0012volumeCapabilities\u0018\u0002 \u0001(\u0005\"3\n\u0018GetVolumeMessageProtobuf\u0012\u0017\n\u000foutputDeviceUID\u0018\u0001 \u0001(\t\"0\n\u001eGetVolumeResultMessageProtobuf\u0012\u000e\n\u0006volume\u0018\u0001 \u0001(\u0002\"m\n\u0018SetVolumeMessageProtobuf\u0012\u000e\n\u0006volume\u0018\u0001 \u0001(\u0002\u0012\u0017\n\u000foutputDeviceUID\u0018\u0002 \u0001(\t\u0012(\n\u0007details\u0018\u0003 \u0001(\u000b2\u0017.RequestDetailsProtobuf\"^\n\u001eVolumeDidChangeMessageProtobuf\u0012\u000e\n\u0006volume\u0018\u0001 \u0001(\u0002\u0012\u0013\n\u000bendpointUID\u0018\u0002 \u0001(\t\u0012\u0017\n\u000foutputDeviceUID\u0018\u0003 \u0001(\t\"\u0098\u0003\n\u001bAdjustVolumeMessageProtobuf\u0012A\n\nadjustment\u0018\u0001 \u0001(\u000e2-.AdjustVolumeMessageProtobuf.VolumeAdjustment\u0012\u0017\n\u000foutputDeviceUID\u0018\u0002 \u0001(\t\u0012(\n\u0007details\u0018\u0003 \u0001(\u000b2\u0017.RequestDetailsProtobuf\"ò\u0001\n\u0010VolumeAdjustment\u0012#\n\u001fVolumeAdjustment_IncrementSmall\u0010\u0001\u0012$\n VolumeAdjustment_IncrementMedium\u0010\u0002\u0012#\n\u001fVolumeAdjustment_IncrementLarge\u0010\u0003\u0012#\n\u001fVolumeAdjustment_DecrementSmall\u0010\u0004\u0012$\n VolumeAdjustment_DecrementMedium\u0010\u0005\u0012#\n\u001fVolumeAdjustment_DecrementLarge\u0010\u0006\"8\n\u001dGetVolumeMutedMessageProtobuf\u0012\u0017\n\u000foutputDeviceUID\u0018\u0001 \u0001(\t\"6\n#GetVolumeMutedResultMessageProtobuf\u0012\u000f\n\u0007isMuted\u0018\u0001 \u0001(\b\"s\n\u001dSetVolumeMutedMessageProtobuf\u0012\u000f\n\u0007isMuted\u0018\u0001 \u0001(\b\u0012\u0017\n\u000foutputDeviceUID\u0018\u0002 \u0001(\t\u0012(\n\u0007details\u0018\u0003 \u0001(\u000b2\u0017.RequestDetailsProtobuf\"O\n#VolumeMutedDidChangeMessageProtobuf\u0012\u000f\n\u0007isMuted\u0018\u0001 \u0001(\b\u0012\u0017\n\u000foutputDeviceUID\u0018\u0002 \u0001(\tBH\n.com.apple.android.music.remoteclient.generatedB\u0014MRVolumeMessageProtoP\u0001"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            com.google.protobuf.q$h r1 = com.apple.android.music.remoteclient.generated.MRRequestDetailsProto.getDescriptor()
            com.google.protobuf.q$h[] r1 = new com.google.protobuf.C4908q.h[]{r1}
            com.google.protobuf.q$h r0 = com.google.protobuf.C4908q.h.s(r0, r1)
            com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.descriptor = r0
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_GetVolumeControlCapabilitiesMessageProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String r2 = "OutputDeviceUID"
            java.lang.String[] r3 = new java.lang.String[]{r2}
            r1.<init>(r0, r3)
            com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_GetVolumeControlCapabilitiesMessageProtobuf_fieldAccessorTable = r1
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 1
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_GetVolumeControlCapabilitiesResultMessageProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String r3 = "Capabilities"
            java.lang.String[] r4 = new java.lang.String[]{r3}
            r1.<init>(r0, r4)
            com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_GetVolumeControlCapabilitiesResultMessageProtobuf_fieldAccessorTable = r1
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 2
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_VolumeControlCapabilitiesDidChangeMessageProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String r4 = "EndpointUID"
            java.lang.String[] r3 = new java.lang.String[]{r3, r4, r2}
            r1.<init>(r0, r3)
            com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_VolumeControlCapabilitiesDidChangeMessageProtobuf_fieldAccessorTable = r1
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 3
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_VolumeControlAvailabilityProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String r3 = "VolumeControlAvailable"
            java.lang.String r5 = "VolumeCapabilities"
            java.lang.String[] r3 = new java.lang.String[]{r3, r5}
            r1.<init>(r0, r3)
            com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_VolumeControlAvailabilityProtobuf_fieldAccessorTable = r1
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 4
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_GetVolumeMessageProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String[] r3 = new java.lang.String[]{r2}
            r1.<init>(r0, r3)
            com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_GetVolumeMessageProtobuf_fieldAccessorTable = r1
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 5
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_GetVolumeResultMessageProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String r3 = "Volume"
            java.lang.String[] r5 = new java.lang.String[]{r3}
            r1.<init>(r0, r5)
            com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_GetVolumeResultMessageProtobuf_fieldAccessorTable = r1
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 6
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_SetVolumeMessageProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String r5 = "Details"
            java.lang.String[] r6 = new java.lang.String[]{r3, r2, r5}
            r1.<init>(r0, r6)
            com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_SetVolumeMessageProtobuf_fieldAccessorTable = r1
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 7
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_VolumeDidChangeMessageProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String[] r3 = new java.lang.String[]{r3, r4, r2}
            r1.<init>(r0, r3)
            com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_VolumeDidChangeMessageProtobuf_fieldAccessorTable = r1
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 8
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_AdjustVolumeMessageProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String r3 = "Adjustment"
            java.lang.String[] r3 = new java.lang.String[]{r3, r2, r5}
            r1.<init>(r0, r3)
            com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_AdjustVolumeMessageProtobuf_fieldAccessorTable = r1
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 9
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_GetVolumeMutedMessageProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String[] r3 = new java.lang.String[]{r2}
            r1.<init>(r0, r3)
            com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_GetVolumeMutedMessageProtobuf_fieldAccessorTable = r1
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 10
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_GetVolumeMutedResultMessageProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String r3 = "IsMuted"
            java.lang.String[] r4 = new java.lang.String[]{r3}
            r1.<init>(r0, r4)
            com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_GetVolumeMutedResultMessageProtobuf_fieldAccessorTable = r1
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 11
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_SetVolumeMutedMessageProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String[] r4 = new java.lang.String[]{r3, r2, r5}
            r1.<init>(r0, r4)
            com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_SetVolumeMutedMessageProtobuf_fieldAccessorTable = r1
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 12
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_VolumeMutedDidChangeMessageProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String[] r2 = new java.lang.String[]{r3, r2}
            r1.<init>(r0, r2)
            com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_VolumeMutedDidChangeMessageProtobuf_fieldAccessorTable = r1
            com.apple.android.music.remoteclient.generated.MRRequestDetailsProto.getDescriptor()
            return
    }

    private MRVolumeMessageProto() {
            r0 = this;
            r0.<init>()
            return
    }

    public static com.google.protobuf.C4908q.h getDescriptor() {
            com.google.protobuf.q$h r0 = com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.descriptor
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
