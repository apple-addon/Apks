package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.C4908q;
import com.google.protobuf.C4917v;
import com.google.protobuf.C4919x;
import com.google.protobuf.I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class MRErrorProto {
    private static C4908q.h descriptor = C4908q.h.s(new String[]{"\n\rMRError.proto\"\u0095\u0001\n\rErrorProtobuf\u0012\u000e\n\u0006domain\u0018\u0001 \u0001(\t\u0012\f\n\u0004code\u0018\u0002 \u0001(\u0005\u0012\u001c\n\u0014localizedDescription\u0018\u0003 \u0001(\t\u0012\u001e\n\u0016localizedFailureReason\u0018\u0004 \u0001(\t\u0012(\n\u0010underlyingErrors\u0018\u0005 \u0003(\u000b2\u000e.ErrorProtobufB@\n.com.apple.android.music.remoteclient.generatedB\fMRErrorProtoP\u0001"}, new C4908q.h[0]);
    static final C4908q.b internal_static_ErrorProtobuf_descriptor;
    static final I.f internal_static_ErrorProtobuf_fieldAccessorTable;

    static {
        C4908q.b bVar = getDescriptor().q().get(0);
        internal_static_ErrorProtobuf_descriptor = bVar;
        internal_static_ErrorProtobuf_fieldAccessorTable = new I.f(bVar, new String[]{"Domain", "Code", "LocalizedDescription", "LocalizedFailureReason", "UnderlyingErrors"});
    }

    private MRErrorProto() {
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
