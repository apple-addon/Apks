package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.C18007q;
import com.google.protobuf.C18017v;
import com.google.protobuf.C18021x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class MRVolumeMessageProto {
    private static C18007q.h descriptor = C18007q.h.m23973s(new String[]{"\n\u0015MRVolumeMessage.proto\u001a\u0016MRRequestDetails.proto\"F\n+GetVolumeControlCapabilitiesMessageProtobuf\u0012\u0017\n\u000foutputDeviceUID\u0018\u0001 \u0001(\t\"m\n1GetVolumeControlCapabilitiesResultMessageProtobuf\u00128\n\fcapabilities\u0018\u0001 \u0001(\u000b2\".VolumeControlAvailabilityProtobuf\"\u009b\u0001\n1VolumeControlCapabilitiesDidChangeMessageProtobuf\u00128\n\fcapabilities\u0018\u0001 \u0001(\u000b2\".VolumeControlAvailabilityProtobuf\u0012\u0013\n\u000bendpointUID\u0018\u0003 \u0001(\t\u0012\u0017\n\u000foutputDeviceUID\u0018\u0004 \u0001(\t\"_\n!VolumeControlAvailabilityProtobuf\u0012\u001e\n\u0016volumeControlAvailable\u0018\u0001 \u0001(\b\u0012\u001a\n\u0012volumeCapabilities\u0018\u0002 \u0001(\u0005\"3\n\u0018GetVolumeMessageProtobuf\u0012\u0017\n\u000foutputDeviceUID\u0018\u0001 \u0001(\t\"0\n\u001eGetVolumeResultMessageProtobuf\u0012\u000e\n\u0006volume\u0018\u0001 \u0001(\u0002\"m\n\u0018SetVolumeMessageProtobuf\u0012\u000e\n\u0006volume\u0018\u0001 \u0001(\u0002\u0012\u0017\n\u000foutputDeviceUID\u0018\u0002 \u0001(\t\u0012(\n\u0007details\u0018\u0003 \u0001(\u000b2\u0017.RequestDetailsProtobuf\"^\n\u001eVolumeDidChangeMessageProtobuf\u0012\u000e\n\u0006volume\u0018\u0001 \u0001(\u0002\u0012\u0013\n\u000bendpointUID\u0018\u0002 \u0001(\t\u0012\u0017\n\u000foutputDeviceUID\u0018\u0003 \u0001(\t\"\u0098\u0003\n\u001bAdjustVolumeMessageProtobuf\u0012A\n\nadjustment\u0018\u0001 \u0001(\u000e2-.AdjustVolumeMessageProtobuf.VolumeAdjustment\u0012\u0017\n\u000foutputDeviceUID\u0018\u0002 \u0001(\t\u0012(\n\u0007details\u0018\u0003 \u0001(\u000b2\u0017.RequestDetailsProtobuf\"ò\u0001\n\u0010VolumeAdjustment\u0012#\n\u001fVolumeAdjustment_IncrementSmall\u0010\u0001\u0012$\n VolumeAdjustment_IncrementMedium\u0010\u0002\u0012#\n\u001fVolumeAdjustment_IncrementLarge\u0010\u0003\u0012#\n\u001fVolumeAdjustment_DecrementSmall\u0010\u0004\u0012$\n VolumeAdjustment_DecrementMedium\u0010\u0005\u0012#\n\u001fVolumeAdjustment_DecrementLarge\u0010\u0006\"8\n\u001dGetVolumeMutedMessageProtobuf\u0012\u0017\n\u000foutputDeviceUID\u0018\u0001 \u0001(\t\"6\n#GetVolumeMutedResultMessageProtobuf\u0012\u000f\n\u0007isMuted\u0018\u0001 \u0001(\b\"s\n\u001dSetVolumeMutedMessageProtobuf\u0012\u000f\n\u0007isMuted\u0018\u0001 \u0001(\b\u0012\u0017\n\u000foutputDeviceUID\u0018\u0002 \u0001(\t\u0012(\n\u0007details\u0018\u0003 \u0001(\u000b2\u0017.RequestDetailsProtobuf\"O\n#VolumeMutedDidChangeMessageProtobuf\u0012\u000f\n\u0007isMuted\u0018\u0001 \u0001(\b\u0012\u0017\n\u000foutputDeviceUID\u0018\u0002 \u0001(\tBH\n.com.apple.android.music.remoteclient.generatedB\u0014MRVolumeMessageProtoP\u0001"}, new C18007q.h[]{MRRequestDetailsProto.getDescriptor()});
    static final C18007q.b internal_static_AdjustVolumeMessageProtobuf_descriptor;
    static final AbstractC17945I.f internal_static_AdjustVolumeMessageProtobuf_fieldAccessorTable;

    /* JADX INFO: renamed from: internal_static_GetVolumeControlCapabilitiesMessageProtobuf_descriptor */
    static final C18007q.b f49665x8925d80e;

    /* JADX INFO: renamed from: internal_static_GetVolumeControlCapabilitiesMessageProtobuf_fieldAccessorTable */
    static final AbstractC17945I.f f49666x90fb108c;

    /* JADX INFO: renamed from: internal_static_GetVolumeControlCapabilitiesResultMessageProtobuf_descriptor */
    static final C18007q.b f49667xcb0aa48b;

    /* JADX INFO: renamed from: internal_static_GetVolumeControlCapabilitiesResultMessageProtobuf_fieldAccessorTable */
    static final AbstractC17945I.f f49668x9cbe1009;
    static final C18007q.b internal_static_GetVolumeMessageProtobuf_descriptor;
    static final AbstractC17945I.f internal_static_GetVolumeMessageProtobuf_fieldAccessorTable;
    static final C18007q.b internal_static_GetVolumeMutedMessageProtobuf_descriptor;
    static final AbstractC17945I.f internal_static_GetVolumeMutedMessageProtobuf_fieldAccessorTable;
    static final C18007q.b internal_static_GetVolumeMutedResultMessageProtobuf_descriptor;

    /* JADX INFO: renamed from: internal_static_GetVolumeMutedResultMessageProtobuf_fieldAccessorTable */
    static final AbstractC17945I.f f49669x1f593601;
    static final C18007q.b internal_static_GetVolumeResultMessageProtobuf_descriptor;

    /* JADX INFO: renamed from: internal_static_GetVolumeResultMessageProtobuf_fieldAccessorTable */
    static final AbstractC17945I.f f49670x62e4f258;
    static final C18007q.b internal_static_SetVolumeMessageProtobuf_descriptor;
    static final AbstractC17945I.f internal_static_SetVolumeMessageProtobuf_fieldAccessorTable;
    static final C18007q.b internal_static_SetVolumeMutedMessageProtobuf_descriptor;
    static final AbstractC17945I.f internal_static_SetVolumeMutedMessageProtobuf_fieldAccessorTable;
    static final C18007q.b internal_static_VolumeControlAvailabilityProtobuf_descriptor;

    /* JADX INFO: renamed from: internal_static_VolumeControlAvailabilityProtobuf_fieldAccessorTable */
    static final AbstractC17945I.f f49671x25dec232;

    /* JADX INFO: renamed from: internal_static_VolumeControlCapabilitiesDidChangeMessageProtobuf_descriptor */
    static final C18007q.b f49672x84980261;

    /* JADX INFO: renamed from: internal_static_VolumeControlCapabilitiesDidChangeMessageProtobuf_fieldAccessorTable */
    static final AbstractC17945I.f f49673x46d337df;
    static final C18007q.b internal_static_VolumeDidChangeMessageProtobuf_descriptor;

    /* JADX INFO: renamed from: internal_static_VolumeDidChangeMessageProtobuf_fieldAccessorTable */
    static final AbstractC17945I.f f49674xe5014d20;
    static final C18007q.b internal_static_VolumeMutedDidChangeMessageProtobuf_descriptor;

    /* JADX INFO: renamed from: internal_static_VolumeMutedDidChangeMessageProtobuf_fieldAccessorTable */
    static final AbstractC17945I.f f49675xce02fce7;

    static {
        C18007q.b bVar = getDescriptor().m23975q().get(0);
        f49665x8925d80e = bVar;
        f49666x90fb108c = new AbstractC17945I.f(bVar, new String[]{"OutputDeviceUID"});
        C18007q.b bVar2 = getDescriptor().m23975q().get(1);
        f49667xcb0aa48b = bVar2;
        f49668x9cbe1009 = new AbstractC17945I.f(bVar2, new String[]{"Capabilities"});
        C18007q.b bVar3 = getDescriptor().m23975q().get(2);
        f49672x84980261 = bVar3;
        f49673x46d337df = new AbstractC17945I.f(bVar3, new String[]{"Capabilities", "EndpointUID", "OutputDeviceUID"});
        C18007q.b bVar4 = getDescriptor().m23975q().get(3);
        internal_static_VolumeControlAvailabilityProtobuf_descriptor = bVar4;
        f49671x25dec232 = new AbstractC17945I.f(bVar4, new String[]{"VolumeControlAvailable", "VolumeCapabilities"});
        C18007q.b bVar5 = getDescriptor().m23975q().get(4);
        internal_static_GetVolumeMessageProtobuf_descriptor = bVar5;
        internal_static_GetVolumeMessageProtobuf_fieldAccessorTable = new AbstractC17945I.f(bVar5, new String[]{"OutputDeviceUID"});
        C18007q.b bVar6 = getDescriptor().m23975q().get(5);
        internal_static_GetVolumeResultMessageProtobuf_descriptor = bVar6;
        f49670x62e4f258 = new AbstractC17945I.f(bVar6, new String[]{"Volume"});
        C18007q.b bVar7 = getDescriptor().m23975q().get(6);
        internal_static_SetVolumeMessageProtobuf_descriptor = bVar7;
        internal_static_SetVolumeMessageProtobuf_fieldAccessorTable = new AbstractC17945I.f(bVar7, new String[]{"Volume", "OutputDeviceUID", "Details"});
        C18007q.b bVar8 = getDescriptor().m23975q().get(7);
        internal_static_VolumeDidChangeMessageProtobuf_descriptor = bVar8;
        f49674xe5014d20 = new AbstractC17945I.f(bVar8, new String[]{"Volume", "EndpointUID", "OutputDeviceUID"});
        C18007q.b bVar9 = getDescriptor().m23975q().get(8);
        internal_static_AdjustVolumeMessageProtobuf_descriptor = bVar9;
        internal_static_AdjustVolumeMessageProtobuf_fieldAccessorTable = new AbstractC17945I.f(bVar9, new String[]{"Adjustment", "OutputDeviceUID", "Details"});
        C18007q.b bVar10 = getDescriptor().m23975q().get(9);
        internal_static_GetVolumeMutedMessageProtobuf_descriptor = bVar10;
        internal_static_GetVolumeMutedMessageProtobuf_fieldAccessorTable = new AbstractC17945I.f(bVar10, new String[]{"OutputDeviceUID"});
        C18007q.b bVar11 = getDescriptor().m23975q().get(10);
        internal_static_GetVolumeMutedResultMessageProtobuf_descriptor = bVar11;
        f49669x1f593601 = new AbstractC17945I.f(bVar11, new String[]{"IsMuted"});
        C18007q.b bVar12 = getDescriptor().m23975q().get(11);
        internal_static_SetVolumeMutedMessageProtobuf_descriptor = bVar12;
        internal_static_SetVolumeMutedMessageProtobuf_fieldAccessorTable = new AbstractC17945I.f(bVar12, new String[]{"IsMuted", "OutputDeviceUID", "Details"});
        C18007q.b bVar13 = getDescriptor().m23975q().get(12);
        internal_static_VolumeMutedDidChangeMessageProtobuf_descriptor = bVar13;
        f49675xce02fce7 = new AbstractC17945I.f(bVar13, new String[]{"IsMuted", "OutputDeviceUID"});
        MRRequestDetailsProto.getDescriptor();
    }

    private MRVolumeMessageProto() {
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
