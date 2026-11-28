package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.protobuf.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C17951L extends IOException {
    private static final long serialVersionUID = -1616151763072450476L;

    /* JADX INFO: renamed from: a */
    public InterfaceC17988g0 f57255a;

    /* JADX INFO: renamed from: com.google.protobuf.L$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends C17951L {
        private static final long serialVersionUID = 3283890091615336259L;
    }

    public C17951L(String str) {
        super(str);
        this.f57255a = null;
    }

    /* JADX INFO: renamed from: a */
    public static C17951L m23283a() {
        return new C17951L("Protocol message end-group tag did not match expected tag.");
    }

    /* JADX INFO: renamed from: b */
    public static C17951L m23284b() {
        return new C17951L("Protocol message contained an invalid tag (zero).");
    }

    /* JADX INFO: renamed from: c */
    public static C17951L m23285c() {
        return new C17951L("Protocol message had invalid UTF-8.");
    }

    /* JADX INFO: renamed from: d */
    public static a m23286d() {
        return new a("Protocol message tag had invalid wire type.");
    }

    /* JADX INFO: renamed from: e */
    public static C17951L m23287e() {
        return new C17951L("CodedInputStream encountered a malformed varint.");
    }

    /* JADX INFO: renamed from: f */
    public static C17951L m23288f() {
        return new C17951L("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX INFO: renamed from: g */
    public static C17951L m23289g() {
        return new C17951L("Failed to parse the message.");
    }

    /* JADX INFO: renamed from: h */
    public static C17951L m23290h() {
        return new C17951L("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX INFO: renamed from: i */
    public final IOException m23291i() {
        return getCause() instanceof IOException ? (IOException) getCause() : this;
    }

    public C17951L(IOException iOException) {
        super(iOException.getMessage(), iOException);
        this.f57255a = null;
    }
}
