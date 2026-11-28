package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C4874z extends java.io.IOException {
    private static final long serialVersionUID = -1616151763072450476L;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends com.google.crypto.tink.shaded.protobuf.C4874z {
        private static final long serialVersionUID = 3283890091615336259L;
    }

    public static com.google.crypto.tink.shaded.protobuf.C4874z a() {
            com.google.crypto.tink.shaded.protobuf.z r0 = new com.google.crypto.tink.shaded.protobuf.z
            java.lang.String r1 = "Protocol message had invalid UTF-8."
            r0.<init>(r1)
            return r0
    }

    public static com.google.crypto.tink.shaded.protobuf.C4874z.a b() {
            com.google.crypto.tink.shaded.protobuf.z$a r0 = new com.google.crypto.tink.shaded.protobuf.z$a
            java.lang.String r1 = "Protocol message tag had invalid wire type."
            r0.<init>(r1)
            return r0
    }

    public static com.google.crypto.tink.shaded.protobuf.C4874z c() {
            com.google.crypto.tink.shaded.protobuf.z r0 = new com.google.crypto.tink.shaded.protobuf.z
            java.lang.String r1 = "CodedInputStream encountered a malformed varint."
            r0.<init>(r1)
            return r0
    }

    public static com.google.crypto.tink.shaded.protobuf.C4874z d() {
            com.google.crypto.tink.shaded.protobuf.z r0 = new com.google.crypto.tink.shaded.protobuf.z
            java.lang.String r1 = "CodedInputStream encountered an embedded string or message which claimed to have negative size."
            r0.<init>(r1)
            return r0
    }

    public static com.google.crypto.tink.shaded.protobuf.C4874z e() {
            com.google.crypto.tink.shaded.protobuf.z r0 = new com.google.crypto.tink.shaded.protobuf.z
            java.lang.String r1 = "Failed to parse the message."
            r0.<init>(r1)
            return r0
    }

    public static com.google.crypto.tink.shaded.protobuf.C4874z f() {
            com.google.crypto.tink.shaded.protobuf.z r0 = new com.google.crypto.tink.shaded.protobuf.z
            java.lang.String r1 = "While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length."
            r0.<init>(r1)
            return r0
    }
}
