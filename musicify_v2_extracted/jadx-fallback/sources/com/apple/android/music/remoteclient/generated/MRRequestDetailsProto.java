package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class MRRequestDetailsProto {
    private static com.google.protobuf.C4908q.h descriptor;
    static final com.google.protobuf.C4908q.b internal_static_GroupTopologyModificationRequestProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_GroupTopologyModificationRequestProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_RequestDetailsProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_RequestDetailsProtobuf_fieldAccessorTable = null;

    static {
            java.lang.String r0 = "\n\u0016MRRequestDetails.proto\"\u0080\u0001\n\u0016RequestDetailsProtobuf\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\u0012\u0011\n\trequestID\u0018\u0002 \u0001(\t\u0012\u000e\n\u0006reason\u0018\u0003 \u0001(\t\u0012\u000b\n\u0003qos\u0018\u0004 \u0001(\r\u0012\u0011\n\tstartDate\u0018\u0005 \u0001(\u0004\u0012\u0015\n\ruserInitiated\u0018\u0006 \u0001(\b\"§\u0003\n(GroupTopologyModificationRequestProtobuf\u0012(\n\u0007details\u0018\u0001 \u0001(\u000b2\u0017.RequestDetailsProtobuf\u0012\\\n\u0004type\u0018\u0002 \u0001(\u000e2N.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType\u0012\u0018\n\u0010outputDeviceUIDs\u0018\u0003 \u0003(\t\u0012\u0011\n\tfadeAudio\u0018\u0004 \u0001(\b\u0012\u0010\n\bpassword\u0018\u0005 \u0001(\t\u0012\u001b\n\u0013suppressErrorDialog\u0018\u0006 \u0001(\b\u0012)\n!shouldNotPauseIfLastDeviceRemoved\u0018\u0007 \u0001(\b\u0012\u0019\n\u0011muteUntilFinished\u0018\b \u0001(\b\"Q\n$GroupTopologyModificationRequestType\u0012\u000b\n\u0007Unknown\u0010\u0000\u0012\u0007\n\u0003Add\u0010\u0001\u0012\n\n\u0006Remove\u0010\u0002\u0012\u0007\n\u0003Set\u0010\u0003BI\n.com.apple.android.music.remoteclient.generatedB\u0015MRRequestDetailsProtoP\u0001"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r1 = 0
            com.google.protobuf.q$h[] r2 = new com.google.protobuf.C4908q.h[r1]
            com.google.protobuf.q$h r0 = com.google.protobuf.C4908q.h.s(r0, r2)
            com.apple.android.music.remoteclient.generated.MRRequestDetailsProto.descriptor = r0
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRRequestDetailsProto.internal_static_RequestDetailsProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String r6 = "StartDate"
            java.lang.String r7 = "UserInitiated"
            java.lang.String r2 = "Name"
            java.lang.String r3 = "RequestID"
            java.lang.String r4 = "Reason"
            java.lang.String r5 = "Qos"
            java.lang.String[] r2 = new java.lang.String[]{r2, r3, r4, r5, r6, r7}
            r1.<init>(r0, r2)
            com.apple.android.music.remoteclient.generated.MRRequestDetailsProto.internal_static_RequestDetailsProtobuf_fieldAccessorTable = r1
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 1
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRRequestDetailsProto.internal_static_GroupTopologyModificationRequestProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String r8 = "ShouldNotPauseIfLastDeviceRemoved"
            java.lang.String r9 = "MuteUntilFinished"
            java.lang.String r2 = "Details"
            java.lang.String r3 = "Type"
            java.lang.String r4 = "OutputDeviceUIDs"
            java.lang.String r5 = "FadeAudio"
            java.lang.String r6 = "Password"
            java.lang.String r7 = "SuppressErrorDialog"
            java.lang.String[] r2 = new java.lang.String[]{r2, r3, r4, r5, r6, r7, r8, r9}
            r1.<init>(r0, r2)
            com.apple.android.music.remoteclient.generated.MRRequestDetailsProto.internal_static_GroupTopologyModificationRequestProtobuf_fieldAccessorTable = r1
            return
    }

    private MRRequestDetailsProto() {
            r0 = this;
            r0.<init>()
            return
    }

    public static com.google.protobuf.C4908q.h getDescriptor() {
            com.google.protobuf.q$h r0 = com.apple.android.music.remoteclient.generated.MRRequestDetailsProto.descriptor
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
