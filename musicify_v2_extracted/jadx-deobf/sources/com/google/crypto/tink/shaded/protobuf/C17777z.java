package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C17777z extends IOException {
    private static final long serialVersionUID = -1616151763072450476L;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends C17777z {
        private static final long serialVersionUID = 3283890091615336259L;
    }

    /* JADX INFO: renamed from: a */
    public static C17777z m23016a() {
        return new C17777z("Protocol message had invalid UTF-8.");
    }

    /* JADX INFO: renamed from: b */
    public static a m23017b() {
        return new a("Protocol message tag had invalid wire type.");
    }

    /* JADX INFO: renamed from: c */
    public static C17777z m23018c() {
        return new C17777z("CodedInputStream encountered a malformed varint.");
    }

    /* JADX INFO: renamed from: d */
    public static C17777z m23019d() {
        return new C17777z("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX INFO: renamed from: e */
    public static C17777z m23020e() {
        return new C17777z("Failed to parse the message.");
    }

    /* JADX INFO: renamed from: f */
    public static C17777z m23021f() {
        return new C17777z("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
