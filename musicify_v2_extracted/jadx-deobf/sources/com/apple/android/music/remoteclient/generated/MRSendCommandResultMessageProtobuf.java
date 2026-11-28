package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.C18007q;
import com.google.protobuf.C18017v;
import com.google.protobuf.C18021x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class MRSendCommandResultMessageProtobuf {
    private static C18007q.h descriptor = C18007q.h.m23973s(new String[]{"\n MRSendCommandResultMessage.proto\u001a\u001cMRNowPlayingPlayerPath.proto\u001a\u001aMRSendCommandMessage.proto\u001a\rMRError.proto\"Ç\f\n SendCommandResultMessageProtobuf\u0012>\n\tsendError\u0018\u0001 \u0001(\u000e2+.SendCommandResultMessageProtobuf.SendError\u0012S\n\u0013handlerReturnStatus\u0018\u0002 \u0003(\u000e26.SendCommandResultMessageProtobuf.CommandHandlerStatus\u0012\u001f\n\u0017handlerReturnStatusData\u0018\u0003 \u0003(\f\u0012\u0011\n\tcommandID\u0018\u0004 \u0001(\t\u00121\n\nplayerPath\u0018\u0005 \u0001(\u000b2\u001d.NowPlayingPlayerPathProtobuf\u00121\n\rcommandResult\u0018\u0006 \u0001(\u000b2\u001a.SendCommandResultProtobuf\"Þ\u0002\n\tSendError\u0012\u0012\n\u000eSendError_None\u0010\u0000\u0012!\n\u001dSendError_ApplicationNotFound\u0010\u0001\u0012\u001e\n\u001aSendError_ConnectionFailed\u0010\u0002\u0012\u0015\n\u0011SendError_Ignored\u0010\u0003\u0012'\n#SendError_CouldNotLaunchApplication\u0010\u0004\u0012\u0016\n\u0012SendError_TimedOut\u0010\u0005\u0012 \n\u001cSendError_OriginDoesNotExist\u0010\u0006\u0012\u001c\n\u0018SendError_InvalidOptions\u0010\u0007\u0012\u001f\n\u001bSendError_NoCommandHandlers\u0010\b\u0012%\n!SendError_ApplicationNotInstalled\u0010\t\u0012\u001a\n\u0016SendError_NotSupported\u0010\n\"\u0092\u0007\n\u0014CommandHandlerStatus\u0012 \n\u001cCommandHandlerStatus_Success\u0010\u0000\u0012&\n\"CommandHandlerStatus_NoSuchContent\u0010\u0001\u0012&\n\"CommandHandlerStatus_CommandFailed\u0010\u0002\u00123\n/CommandHandlerStatus_NoActionableNowPlayingItem\u0010\n\u0012'\n#CommandHandlerStatus_DeviceNotFound\u0010\u0014\u0012$\n CommandHandlerStatus_UIKitLegacy\u0010\u0003\u0012)\n%CommandHandlerStatus_SkipAdProhibited\u0010d\u0012+\n'CommandHandlerStatus_QueueIsUserCurated\u0010e\u00121\n-CommandHandlerStatus_UserModifiedQueueDisable\u0010f\u0012H\nDCommandHandlerStatus_UserQueueModificationNotSupportedForCurrentItem\u0010g\u0012;\n7CommandHandlerStatus_SubscriptionRequiredForSharedQueue\u0010h\u00126\n2CommandHandlerStatus_InsertionPositionNotSpecified\u0010i\u00121\n-CommandHandlerStatus_InvalidInsertionPosition\u0010j\u00125\n1CommandHandlerStatus_RequestParametersOutOfBounds\u0010k\u0012)\n%CommandHandlerStatus_SkipLimitReached\u0010l\u0012@\n<CommandHandlerStatus_CannotModifyQueueWithPlaybackTokenItems\u0010m\u0012/\n*CommandHandlerStatus_AuthenticationFailure\u0010\u0091\u0003\u00122\n-CommandHandlerStatus_MediaServicesUnavailable\u0010õ\u0003\"à\u0001\n\u0019SendCommandResultProtobuf\u00121\n\nplayerPath\u0018\u0001 \u0001(\u000b2\u001d.NowPlayingPlayerPathProtobuf\u0012>\n\tsendError\u0018\u0002 \u0001(\u000e2+.SendCommandResultMessageProtobuf.SendError\u00122\n\bstatuses\u0018\u0003 \u0003(\u000b2 .SendCommandResultStatusProtobuf\u0012\u001c\n\u0014sendErrorDescription\u0018\u0004 \u0001(\t\"Ú\u0003\n\u001fSendCommandResultStatusProtobuf\u0012J\n\nstatusCode\u0018\u0001 \u0001(\u000e26.SendCommandResultMessageProtobuf.CommandHandlerStatus\u0012D\n\u0004type\u0018\u0002 \u0001(\u000e26.SendCommandResultStatusProtobuf.SendCommandResultType\u00127\n\u0006dialog\u0018\u0003 \u0001(\u000b2'.SendCommandResultHandlerDialogProtobuf\u0012\u001d\n\u0005error\u0018\u0004 \u0001(\u000b2\u000e.ErrorProtobuf\u0012\u0012\n\ncustomData\u0018\u0005 \u0001(\f\u0012\u0016\n\u000ecustomDataType\u0018\u0006 \u0001(\t\" \u0001\n\u0015SendCommandResultType\u0012!\n\u001dSendCommandResultType_Unknown\u0010\u0000\u0012 \n\u001cSendCommandResultType_Dialog\u0010\u0001\u0012\u001f\n\u001bSendCommandResultType_Error\u0010\u0002\u0012!\n\u001cSendCommandResultType_Custom\u0010ç\u0007\"¡\u0003\n,SendCommandResultHandlerDialogActionProtobuf\u0012d\n\u0004type\u0018\u0001 \u0002(\u000e2V.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType\u0012\r\n\u0005title\u0018\u0002 \u0002(\t\u0012*\n\u0005event\u0018\u0003 \u0001(\u000b2\u001b.SendCommandMessageProtobuf\"Ï\u0001\n(SendCommandResultHandlerDialogActionType\u00124\n0SendCommandResultHandlerDialogActionType_Default\u0010\u0000\u00123\n/SendCommandResultHandlerDialogActionType_Cancel\u0010\u0001\u00128\n4SendCommandResultHandlerDialogActionType_Destructive\u0010\u0002\"\u009a\u0001\n&SendCommandResultHandlerDialogProtobuf\u0012>\n\u0007actions\u0018\u0001 \u0003(\u000b2-.SendCommandResultHandlerDialogActionProtobuf\u0012\u0016\n\u000elocalizedTitle\u0018\u0002 \u0001(\t\u0012\u0018\n\u0010localizedMessage\u0018\u0003 \u0001(\tBV\n.com.apple.android.music.remoteclient.generatedB\"MRSendCommandResultMessageProtobufP\u0001"}, new C18007q.h[]{MRNowPlayingPlayerPathProto.getDescriptor(), MRSendCommandMessageProto.getDescriptor(), MRErrorProto.getDescriptor()});

    /* JADX INFO: renamed from: internal_static_SendCommandResultHandlerDialogActionProtobuf_descriptor */
    static final C18007q.b f49653x32bb950c;

    /* JADX INFO: renamed from: internal_static_SendCommandResultHandlerDialogActionProtobuf_fieldAccessorTable */
    static final AbstractC17945I.f f49654x32faef8a;

    /* JADX INFO: renamed from: internal_static_SendCommandResultHandlerDialogProtobuf_descriptor */
    static final C18007q.b f49655xec9e5e62;

    /* JADX INFO: renamed from: internal_static_SendCommandResultHandlerDialogProtobuf_fieldAccessorTable */
    static final AbstractC17945I.f f49656x750202e0;
    static final C18007q.b internal_static_SendCommandResultMessageProtobuf_descriptor;

    /* JADX INFO: renamed from: internal_static_SendCommandResultMessageProtobuf_fieldAccessorTable */
    static final AbstractC17945I.f f49657x2faf97ab;
    static final C18007q.b internal_static_SendCommandResultProtobuf_descriptor;
    static final AbstractC17945I.f internal_static_SendCommandResultProtobuf_fieldAccessorTable;
    static final C18007q.b internal_static_SendCommandResultStatusProtobuf_descriptor;

    /* JADX INFO: renamed from: internal_static_SendCommandResultStatusProtobuf_fieldAccessorTable */
    static final AbstractC17945I.f f49658xfa02269e;

    static {
        C18007q.b bVar = getDescriptor().m23975q().get(0);
        internal_static_SendCommandResultMessageProtobuf_descriptor = bVar;
        f49657x2faf97ab = new AbstractC17945I.f(bVar, new String[]{"SendError", "HandlerReturnStatus", "HandlerReturnStatusData", "CommandID", "PlayerPath", "CommandResult"});
        C18007q.b bVar2 = getDescriptor().m23975q().get(1);
        internal_static_SendCommandResultProtobuf_descriptor = bVar2;
        internal_static_SendCommandResultProtobuf_fieldAccessorTable = new AbstractC17945I.f(bVar2, new String[]{"PlayerPath", "SendError", "Statuses", "SendErrorDescription"});
        C18007q.b bVar3 = getDescriptor().m23975q().get(2);
        internal_static_SendCommandResultStatusProtobuf_descriptor = bVar3;
        f49658xfa02269e = new AbstractC17945I.f(bVar3, new String[]{"StatusCode", "Type", "Dialog", "Error", "CustomData", "CustomDataType"});
        C18007q.b bVar4 = getDescriptor().m23975q().get(3);
        f49653x32bb950c = bVar4;
        f49654x32faef8a = new AbstractC17945I.f(bVar4, new String[]{"Type", "Title", "Event"});
        C18007q.b bVar5 = getDescriptor().m23975q().get(4);
        f49655xec9e5e62 = bVar5;
        f49656x750202e0 = new AbstractC17945I.f(bVar5, new String[]{"Actions", "LocalizedTitle", "LocalizedMessage"});
        MRNowPlayingPlayerPathProto.getDescriptor();
        MRSendCommandMessageProto.getDescriptor();
        MRErrorProto.getDescriptor();
    }

    private MRSendCommandResultMessageProtobuf() {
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
