package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class MRSendCommandResultMessageProtobuf {
    private static com.google.protobuf.C4908q.h descriptor;
    static final com.google.protobuf.C4908q.b internal_static_SendCommandResultHandlerDialogActionProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_SendCommandResultHandlerDialogActionProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_SendCommandResultHandlerDialogProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_SendCommandResultHandlerDialogProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_SendCommandResultMessageProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_SendCommandResultMessageProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_SendCommandResultProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_SendCommandResultProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_SendCommandResultStatusProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_SendCommandResultStatusProtobuf_fieldAccessorTable = null;

    static {
            java.lang.String r0 = "\n MRSendCommandResultMessage.proto\u001a\u001cMRNowPlayingPlayerPath.proto\u001a\u001aMRSendCommandMessage.proto\u001a\rMRError.proto\"Ç\f\n SendCommandResultMessageProtobuf\u0012>\n\tsendError\u0018\u0001 \u0001(\u000e2+.SendCommandResultMessageProtobuf.SendError\u0012S\n\u0013handlerReturnStatus\u0018\u0002 \u0003(\u000e26.SendCommandResultMessageProtobuf.CommandHandlerStatus\u0012\u001f\n\u0017handlerReturnStatusData\u0018\u0003 \u0003(\f\u0012\u0011\n\tcommandID\u0018\u0004 \u0001(\t\u00121\n\nplayerPath\u0018\u0005 \u0001(\u000b2\u001d.NowPlayingPlayerPathProtobuf\u00121\n\rcommandResult\u0018\u0006 \u0001(\u000b2\u001a.SendCommandResultProtobuf\"Þ\u0002\n\tSendError\u0012\u0012\n\u000eSendError_None\u0010\u0000\u0012!\n\u001dSendError_ApplicationNotFound\u0010\u0001\u0012\u001e\n\u001aSendError_ConnectionFailed\u0010\u0002\u0012\u0015\n\u0011SendError_Ignored\u0010\u0003\u0012'\n#SendError_CouldNotLaunchApplication\u0010\u0004\u0012\u0016\n\u0012SendError_TimedOut\u0010\u0005\u0012 \n\u001cSendError_OriginDoesNotExist\u0010\u0006\u0012\u001c\n\u0018SendError_InvalidOptions\u0010\u0007\u0012\u001f\n\u001bSendError_NoCommandHandlers\u0010\b\u0012%\n!SendError_ApplicationNotInstalled\u0010\t\u0012\u001a\n\u0016SendError_NotSupported\u0010\n\"\u0092\u0007\n\u0014CommandHandlerStatus\u0012 \n\u001cCommandHandlerStatus_Success\u0010\u0000\u0012&\n\"CommandHandlerStatus_NoSuchContent\u0010\u0001\u0012&\n\"CommandHandlerStatus_CommandFailed\u0010\u0002\u00123\n/CommandHandlerStatus_NoActionableNowPlayingItem\u0010\n\u0012'\n#CommandHandlerStatus_DeviceNotFound\u0010\u0014\u0012$\n CommandHandlerStatus_UIKitLegacy\u0010\u0003\u0012)\n%CommandHandlerStatus_SkipAdProhibited\u0010d\u0012+\n'CommandHandlerStatus_QueueIsUserCurated\u0010e\u00121\n-CommandHandlerStatus_UserModifiedQueueDisable\u0010f\u0012H\nDCommandHandlerStatus_UserQueueModificationNotSupportedForCurrentItem\u0010g\u0012;\n7CommandHandlerStatus_SubscriptionRequiredForSharedQueue\u0010h\u00126\n2CommandHandlerStatus_InsertionPositionNotSpecified\u0010i\u00121\n-CommandHandlerStatus_InvalidInsertionPosition\u0010j\u00125\n1CommandHandlerStatus_RequestParametersOutOfBounds\u0010k\u0012)\n%CommandHandlerStatus_SkipLimitReached\u0010l\u0012@\n<CommandHandlerStatus_CannotModifyQueueWithPlaybackTokenItems\u0010m\u0012/\n*CommandHandlerStatus_AuthenticationFailure\u0010\u0091\u0003\u00122\n-CommandHandlerStatus_MediaServicesUnavailable\u0010õ\u0003\"à\u0001\n\u0019SendCommandResultProtobuf\u00121\n\nplayerPath\u0018\u0001 \u0001(\u000b2\u001d.NowPlayingPlayerPathProtobuf\u0012>\n\tsendError\u0018\u0002 \u0001(\u000e2+.SendCommandResultMessageProtobuf.SendError\u00122\n\bstatuses\u0018\u0003 \u0003(\u000b2 .SendCommandResultStatusProtobuf\u0012\u001c\n\u0014sendErrorDescription\u0018\u0004 \u0001(\t\"Ú\u0003\n\u001fSendCommandResultStatusProtobuf\u0012J\n\nstatusCode\u0018\u0001 \u0001(\u000e26.SendCommandResultMessageProtobuf.CommandHandlerStatus\u0012D\n\u0004type\u0018\u0002 \u0001(\u000e26.SendCommandResultStatusProtobuf.SendCommandResultType\u00127\n\u0006dialog\u0018\u0003 \u0001(\u000b2'.SendCommandResultHandlerDialogProtobuf\u0012\u001d\n\u0005error\u0018\u0004 \u0001(\u000b2\u000e.ErrorProtobuf\u0012\u0012\n\ncustomData\u0018\u0005 \u0001(\f\u0012\u0016\n\u000ecustomDataType\u0018\u0006 \u0001(\t\" \u0001\n\u0015SendCommandResultType\u0012!\n\u001dSendCommandResultType_Unknown\u0010\u0000\u0012 \n\u001cSendCommandResultType_Dialog\u0010\u0001\u0012\u001f\n\u001bSendCommandResultType_Error\u0010\u0002\u0012!\n\u001cSendCommandResultType_Custom\u0010ç\u0007\"¡\u0003\n,SendCommandResultHandlerDialogActionProtobuf\u0012d\n\u0004type\u0018\u0001 \u0002(\u000e2V.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType\u0012\r\n\u0005title\u0018\u0002 \u0002(\t\u0012*\n\u0005event\u0018\u0003 \u0001(\u000b2\u001b.SendCommandMessageProtobuf\"Ï\u0001\n(SendCommandResultHandlerDialogActionType\u00124\n0SendCommandResultHandlerDialogActionType_Default\u0010\u0000\u00123\n/SendCommandResultHandlerDialogActionType_Cancel\u0010\u0001\u00128\n4SendCommandResultHandlerDialogActionType_Destructive\u0010\u0002\"\u009a\u0001\n&SendCommandResultHandlerDialogProtobuf\u0012>\n\u0007actions\u0018\u0001 \u0003(\u000b2-.SendCommandResultHandlerDialogActionProtobuf\u0012\u0016\n\u000elocalizedTitle\u0018\u0002 \u0001(\t\u0012\u0018\n\u0010localizedMessage\u0018\u0003 \u0001(\tBV\n.com.apple.android.music.remoteclient.generatedB\"MRSendCommandResultMessageProtobufP\u0001"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            com.google.protobuf.q$h r1 = com.apple.android.music.remoteclient.generated.MRNowPlayingPlayerPathProto.getDescriptor()
            com.google.protobuf.q$h r2 = com.apple.android.music.remoteclient.generated.MRSendCommandMessageProto.getDescriptor()
            com.google.protobuf.q$h r3 = com.apple.android.music.remoteclient.generated.MRErrorProto.getDescriptor()
            com.google.protobuf.q$h[] r1 = new com.google.protobuf.C4908q.h[]{r1, r2, r3}
            com.google.protobuf.q$h r0 = com.google.protobuf.C4908q.h.s(r0, r1)
            com.apple.android.music.remoteclient.generated.MRSendCommandResultMessageProtobuf.descriptor = r0
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultMessageProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String r6 = "PlayerPath"
            java.lang.String r7 = "CommandResult"
            java.lang.String r2 = "SendError"
            java.lang.String r3 = "HandlerReturnStatus"
            java.lang.String r4 = "HandlerReturnStatusData"
            java.lang.String r5 = "CommandID"
            java.lang.String[] r2 = new java.lang.String[]{r2, r3, r4, r5, r6, r7}
            r1.<init>(r0, r2)
            com.apple.android.music.remoteclient.generated.MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultMessageProtobuf_fieldAccessorTable = r1
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 1
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String r2 = "Statuses"
            java.lang.String r3 = "SendErrorDescription"
            java.lang.String r4 = "PlayerPath"
            java.lang.String r5 = "SendError"
            java.lang.String[] r2 = new java.lang.String[]{r4, r5, r2, r3}
            r1.<init>(r0, r2)
            com.apple.android.music.remoteclient.generated.MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultProtobuf_fieldAccessorTable = r1
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 2
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultStatusProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String r6 = "CustomData"
            java.lang.String r7 = "CustomDataType"
            java.lang.String r2 = "StatusCode"
            java.lang.String r3 = "Type"
            java.lang.String r4 = "Dialog"
            java.lang.String r5 = "Error"
            java.lang.String[] r2 = new java.lang.String[]{r2, r3, r4, r5, r6, r7}
            r1.<init>(r0, r2)
            com.apple.android.music.remoteclient.generated.MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultStatusProtobuf_fieldAccessorTable = r1
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 3
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultHandlerDialogActionProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String r2 = "Title"
            java.lang.String r3 = "Event"
            java.lang.String r4 = "Type"
            java.lang.String[] r2 = new java.lang.String[]{r4, r2, r3}
            r1.<init>(r0, r2)
            com.apple.android.music.remoteclient.generated.MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultHandlerDialogActionProtobuf_fieldAccessorTable = r1
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 4
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultHandlerDialogProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String r2 = "LocalizedTitle"
            java.lang.String r3 = "LocalizedMessage"
            java.lang.String r4 = "Actions"
            java.lang.String[] r2 = new java.lang.String[]{r4, r2, r3}
            r1.<init>(r0, r2)
            com.apple.android.music.remoteclient.generated.MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultHandlerDialogProtobuf_fieldAccessorTable = r1
            com.apple.android.music.remoteclient.generated.MRNowPlayingPlayerPathProto.getDescriptor()
            com.apple.android.music.remoteclient.generated.MRSendCommandMessageProto.getDescriptor()
            com.apple.android.music.remoteclient.generated.MRErrorProto.getDescriptor()
            return
    }

    private MRSendCommandResultMessageProtobuf() {
            r0 = this;
            r0.<init>()
            return
    }

    public static com.google.protobuf.C4908q.h getDescriptor() {
            com.google.protobuf.q$h r0 = com.apple.android.music.remoteclient.generated.MRSendCommandResultMessageProtobuf.descriptor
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
