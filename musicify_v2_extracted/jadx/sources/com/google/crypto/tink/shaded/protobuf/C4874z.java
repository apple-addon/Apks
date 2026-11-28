package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C4874z extends IOException {
    private static final long serialVersionUID = -1616151763072450476L;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends C4874z {
        private static final long serialVersionUID = 3283890091615336259L;
    }

    public static C4874z a() {
        return new C4874z("Protocol message had invalid UTF-8.");
    }

    public static a b() {
        return new a("Protocol message tag had invalid wire type.");
    }

    public static C4874z c() {
        return new C4874z("CodedInputStream encountered a malformed varint.");
    }

    public static C4874z d() {
        return new C4874z("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static C4874z e() {
        return new C4874z("Failed to parse the message.");
    }

    public static C4874z f() {
        return new C4874z("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
