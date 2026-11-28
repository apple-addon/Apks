package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.C18007q;
import com.google.protobuf.C18017v;
import com.google.protobuf.C18021x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class MRRequestDetailsProto {
    private static C18007q.h descriptor = C18007q.h.m23973s(new String[]{"\n\u0016MRRequestDetails.proto\"\u0080\u0001\n\u0016RequestDetailsProtobuf\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\u0012\u0011\n\trequestID\u0018\u0002 \u0001(\t\u0012\u000e\n\u0006reason\u0018\u0003 \u0001(\t\u0012\u000b\n\u0003qos\u0018\u0004 \u0001(\r\u0012\u0011\n\tstartDate\u0018\u0005 \u0001(\u0004\u0012\u0015\n\ruserInitiated\u0018\u0006 \u0001(\b\"§\u0003\n(GroupTopologyModificationRequestProtobuf\u0012(\n\u0007details\u0018\u0001 \u0001(\u000b2\u0017.RequestDetailsProtobuf\u0012\\\n\u0004type\u0018\u0002 \u0001(\u000e2N.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType\u0012\u0018\n\u0010outputDeviceUIDs\u0018\u0003 \u0003(\t\u0012\u0011\n\tfadeAudio\u0018\u0004 \u0001(\b\u0012\u0010\n\bpassword\u0018\u0005 \u0001(\t\u0012\u001b\n\u0013suppressErrorDialog\u0018\u0006 \u0001(\b\u0012)\n!shouldNotPauseIfLastDeviceRemoved\u0018\u0007 \u0001(\b\u0012\u0019\n\u0011muteUntilFinished\u0018\b \u0001(\b\"Q\n$GroupTopologyModificationRequestType\u0012\u000b\n\u0007Unknown\u0010\u0000\u0012\u0007\n\u0003Add\u0010\u0001\u0012\n\n\u0006Remove\u0010\u0002\u0012\u0007\n\u0003Set\u0010\u0003BI\n.com.apple.android.music.remoteclient.generatedB\u0015MRRequestDetailsProtoP\u0001"}, new C18007q.h[0]);

    /* JADX INFO: renamed from: internal_static_GroupTopologyModificationRequestProtobuf_descriptor */
    static final C18007q.b f49651x57981f4f;

    /* JADX INFO: renamed from: internal_static_GroupTopologyModificationRequestProtobuf_fieldAccessorTable */
    static final AbstractC17945I.f f49652x6d9686cd;
    static final C18007q.b internal_static_RequestDetailsProtobuf_descriptor;
    static final AbstractC17945I.f internal_static_RequestDetailsProtobuf_fieldAccessorTable;

    static {
        C18007q.b bVar = getDescriptor().m23975q().get(0);
        internal_static_RequestDetailsProtobuf_descriptor = bVar;
        internal_static_RequestDetailsProtobuf_fieldAccessorTable = new AbstractC17945I.f(bVar, new String[]{"Name", "RequestID", "Reason", "Qos", "StartDate", "UserInitiated"});
        C18007q.b bVar2 = getDescriptor().m23975q().get(1);
        f49651x57981f4f = bVar2;
        f49652x6d9686cd = new AbstractC17945I.f(bVar2, new String[]{"Details", "Type", "OutputDeviceUIDs", "FadeAudio", "Password", "SuppressErrorDialog", "ShouldNotPauseIfLastDeviceRemoved", "MuteUntilFinished"});
    }

    private MRRequestDetailsProto() {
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
