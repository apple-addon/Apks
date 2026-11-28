package androidx.glance.appwidget.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class A extends IOException {
    private static final long serialVersionUID = -1616151763072450476L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f31222a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends A {
        private static final long serialVersionUID = 3283890091615336259L;
    }

    public static A a() {
        return new A("Protocol message contained an invalid tag (zero).");
    }

    public static A b() {
        return new A("Protocol message had invalid UTF-8.");
    }

    public static a c() {
        return new a("Protocol message tag had invalid wire type.");
    }

    public static A d() {
        return new A("CodedInputStream encountered a malformed varint.");
    }

    public static A e() {
        return new A("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static A f() {
        return new A("Failed to parse the message.");
    }

    public static A g() {
        return new A("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
