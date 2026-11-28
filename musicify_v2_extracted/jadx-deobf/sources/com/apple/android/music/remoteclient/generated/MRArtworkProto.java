package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.C18007q;
import com.google.protobuf.C18017v;
import com.google.protobuf.C18021x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class MRArtworkProto {
    private static C18007q.h descriptor = C18007q.h.m23973s(new String[]{"\n\u000fMRArtwork.proto\"6\n\u0013DataArtworkProtobuf\u0012\f\n\u0004type\u0018\u0001 \u0001(\t\u0012\u0011\n\timageData\u0018\u0002 \u0001(\f\"_\n\u0015RemoteArtworkProtobuf\u0012\f\n\u0004type\u0018\u0001 \u0001(\t\u0012\u0018\n\u0010artworkURLString\u0018\u0002 \u0001(\t\u0012\u001e\n\u0016artworkURLTemplateData\u0018\u0003 \u0001(\fBB\n.com.apple.android.music.remoteclient.generatedB\u000eMRArtworkProtoP\u0001"}, new C18007q.h[0]);
    static final C18007q.b internal_static_DataArtworkProtobuf_descriptor;
    static final AbstractC17945I.f internal_static_DataArtworkProtobuf_fieldAccessorTable;
    static final C18007q.b internal_static_RemoteArtworkProtobuf_descriptor;
    static final AbstractC17945I.f internal_static_RemoteArtworkProtobuf_fieldAccessorTable;

    static {
        C18007q.b bVar = getDescriptor().m23975q().get(0);
        internal_static_DataArtworkProtobuf_descriptor = bVar;
        internal_static_DataArtworkProtobuf_fieldAccessorTable = new AbstractC17945I.f(bVar, new String[]{"Type", "ImageData"});
        C18007q.b bVar2 = getDescriptor().m23975q().get(1);
        internal_static_RemoteArtworkProtobuf_descriptor = bVar2;
        internal_static_RemoteArtworkProtobuf_fieldAccessorTable = new AbstractC17945I.f(bVar2, new String[]{"Type", "ArtworkURLString", "ArtworkURLTemplateData"});
    }

    private MRArtworkProto() {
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
