package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.C18007q;
import com.google.protobuf.C18017v;
import com.google.protobuf.C18021x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class MRErrorProto {
    private static C18007q.h descriptor = C18007q.h.m23973s(new String[]{"\n\rMRError.proto\"\u0095\u0001\n\rErrorProtobuf\u0012\u000e\n\u0006domain\u0018\u0001 \u0001(\t\u0012\f\n\u0004code\u0018\u0002 \u0001(\u0005\u0012\u001c\n\u0014localizedDescription\u0018\u0003 \u0001(\t\u0012\u001e\n\u0016localizedFailureReason\u0018\u0004 \u0001(\t\u0012(\n\u0010underlyingErrors\u0018\u0005 \u0003(\u000b2\u000e.ErrorProtobufB@\n.com.apple.android.music.remoteclient.generatedB\fMRErrorProtoP\u0001"}, new C18007q.h[0]);
    static final C18007q.b internal_static_ErrorProtobuf_descriptor;
    static final AbstractC17945I.f internal_static_ErrorProtobuf_fieldAccessorTable;

    static {
        C18007q.b bVar = getDescriptor().m23975q().get(0);
        internal_static_ErrorProtobuf_descriptor = bVar;
        internal_static_ErrorProtobuf_fieldAccessorTable = new AbstractC17945I.f(bVar, new String[]{"Domain", "Code", "LocalizedDescription", "LocalizedFailureReason", "UnderlyingErrors"});
    }

    private MRErrorProto() {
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
