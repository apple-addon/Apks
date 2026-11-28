package com.google.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class L extends java.io.IOException {
    private static final long serialVersionUID = -1616151763072450476L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.protobuf.InterfaceC4889g0 f55777a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends com.google.protobuf.L {
        private static final long serialVersionUID = 3283890091615336259L;
    }

    public L(java.io.IOException r2) {
            r1 = this;
            java.lang.String r0 = r2.getMessage()
            r1.<init>(r0, r2)
            r2 = 0
            r1.f55777a = r2
            return
    }

    public L(java.lang.String r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = 0
            r0.f55777a = r1
            return
    }

    public static com.google.protobuf.L a() {
            com.google.protobuf.L r0 = new com.google.protobuf.L
            java.lang.String r1 = "Protocol message end-group tag did not match expected tag."
            r0.<init>(r1)
            return r0
    }

    public static com.google.protobuf.L b() {
            com.google.protobuf.L r0 = new com.google.protobuf.L
            java.lang.String r1 = "Protocol message contained an invalid tag (zero)."
            r0.<init>(r1)
            return r0
    }

    public static com.google.protobuf.L c() {
            com.google.protobuf.L r0 = new com.google.protobuf.L
            java.lang.String r1 = "Protocol message had invalid UTF-8."
            r0.<init>(r1)
            return r0
    }

    public static com.google.protobuf.L.a d() {
            com.google.protobuf.L$a r0 = new com.google.protobuf.L$a
            java.lang.String r1 = "Protocol message tag had invalid wire type."
            r0.<init>(r1)
            return r0
    }

    public static com.google.protobuf.L e() {
            com.google.protobuf.L r0 = new com.google.protobuf.L
            java.lang.String r1 = "CodedInputStream encountered a malformed varint."
            r0.<init>(r1)
            return r0
    }

    public static com.google.protobuf.L f() {
            com.google.protobuf.L r0 = new com.google.protobuf.L
            java.lang.String r1 = "CodedInputStream encountered an embedded string or message which claimed to have negative size."
            r0.<init>(r1)
            return r0
    }

    public static com.google.protobuf.L g() {
            com.google.protobuf.L r0 = new com.google.protobuf.L
            java.lang.String r1 = "Failed to parse the message."
            r0.<init>(r1)
            return r0
    }

    public static com.google.protobuf.L h() {
            com.google.protobuf.L r0 = new com.google.protobuf.L
            java.lang.String r1 = "While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length."
            r0.<init>(r1)
            return r0
    }

    public final java.io.IOException i() {
            r1 = this;
            java.lang.Throwable r0 = r1.getCause()
            boolean r0 = r0 instanceof java.io.IOException
            if (r0 == 0) goto Le
            java.lang.Throwable r1 = r1.getCause()
            java.io.IOException r1 = (java.io.IOException) r1
        Le:
            return r1
    }
}
