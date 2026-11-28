package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.C4908q;
import com.google.protobuf.C4917v;
import com.google.protobuf.C4919x;
import com.google.protobuf.I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class MRUserIdentityProto {
    private static C4908q.h descriptor = C4908q.h.s(new String[]{"\n\u0014MRUserIdentity.proto\"´\u0001\n\u0014UserIdentityProtobuf\u0012\u0012\n\nidentifier\u0018\u0001 \u0001(\t\u0012\u0013\n\u000bdisplayName\u0018\u0002 \u0001(\t\u00124\n\u0004type\u0018\u0003 \u0001(\u000e2&.UserIdentityProtobuf.UserIdentityType\"=\n\u0010UserIdentityType\u0012\u0011\n\rBasicIdentity\u0010\u0000\u0012\u0016\n\u0012ResolvableIdentity\u0010\u0001BG\n.com.apple.android.music.remoteclient.generatedB\u0013MRUserIdentityProtoP\u0001"}, new C4908q.h[0]);
    static final C4908q.b internal_static_UserIdentityProtobuf_descriptor;
    static final I.f internal_static_UserIdentityProtobuf_fieldAccessorTable;

    static {
        C4908q.b bVar = getDescriptor().q().get(0);
        internal_static_UserIdentityProtobuf_descriptor = bVar;
        internal_static_UserIdentityProtobuf_fieldAccessorTable = new I.f(bVar, new String[]{"Identifier", "DisplayName", "Type"});
    }

    private MRUserIdentityProto() {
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
