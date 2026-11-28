package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.C4908q;
import com.google.protobuf.C4917v;
import com.google.protobuf.C4919x;
import com.google.protobuf.I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class MRArtworkProto {
    private static C4908q.h descriptor = C4908q.h.s(new String[]{"\n\u000fMRArtwork.proto\"6\n\u0013DataArtworkProtobuf\u0012\f\n\u0004type\u0018\u0001 \u0001(\t\u0012\u0011\n\timageData\u0018\u0002 \u0001(\f\"_\n\u0015RemoteArtworkProtobuf\u0012\f\n\u0004type\u0018\u0001 \u0001(\t\u0012\u0018\n\u0010artworkURLString\u0018\u0002 \u0001(\t\u0012\u001e\n\u0016artworkURLTemplateData\u0018\u0003 \u0001(\fBB\n.com.apple.android.music.remoteclient.generatedB\u000eMRArtworkProtoP\u0001"}, new C4908q.h[0]);
    static final C4908q.b internal_static_DataArtworkProtobuf_descriptor;
    static final I.f internal_static_DataArtworkProtobuf_fieldAccessorTable;
    static final C4908q.b internal_static_RemoteArtworkProtobuf_descriptor;
    static final I.f internal_static_RemoteArtworkProtobuf_fieldAccessorTable;

    static {
        C4908q.b bVar = getDescriptor().q().get(0);
        internal_static_DataArtworkProtobuf_descriptor = bVar;
        internal_static_DataArtworkProtobuf_fieldAccessorTable = new I.f(bVar, new String[]{"Type", "ImageData"});
        C4908q.b bVar2 = getDescriptor().q().get(1);
        internal_static_RemoteArtworkProtobuf_descriptor = bVar2;
        internal_static_RemoteArtworkProtobuf_fieldAccessorTable = new I.f(bVar2, new String[]{"Type", "ArtworkURLString", "ArtworkURLTemplateData"});
    }

    private MRArtworkProto() {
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
