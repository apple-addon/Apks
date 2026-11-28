package androidx.glance.appwidget.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class A extends java.io.IOException {
    private static final long serialVersionUID = -1616151763072450476L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f31222a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends androidx.glance.appwidget.protobuf.A {
        private static final long serialVersionUID = 3283890091615336259L;
    }

    public static androidx.glance.appwidget.protobuf.A a() {
            androidx.glance.appwidget.protobuf.A r0 = new androidx.glance.appwidget.protobuf.A
            java.lang.String r1 = "Protocol message contained an invalid tag (zero)."
            r0.<init>(r1)
            return r0
    }

    public static androidx.glance.appwidget.protobuf.A b() {
            androidx.glance.appwidget.protobuf.A r0 = new androidx.glance.appwidget.protobuf.A
            java.lang.String r1 = "Protocol message had invalid UTF-8."
            r0.<init>(r1)
            return r0
    }

    public static androidx.glance.appwidget.protobuf.A.a c() {
            androidx.glance.appwidget.protobuf.A$a r0 = new androidx.glance.appwidget.protobuf.A$a
            java.lang.String r1 = "Protocol message tag had invalid wire type."
            r0.<init>(r1)
            return r0
    }

    public static androidx.glance.appwidget.protobuf.A d() {
            androidx.glance.appwidget.protobuf.A r0 = new androidx.glance.appwidget.protobuf.A
            java.lang.String r1 = "CodedInputStream encountered a malformed varint."
            r0.<init>(r1)
            return r0
    }

    public static androidx.glance.appwidget.protobuf.A e() {
            androidx.glance.appwidget.protobuf.A r0 = new androidx.glance.appwidget.protobuf.A
            java.lang.String r1 = "CodedInputStream encountered an embedded string or message which claimed to have negative size."
            r0.<init>(r1)
            return r0
    }

    public static androidx.glance.appwidget.protobuf.A f() {
            androidx.glance.appwidget.protobuf.A r0 = new androidx.glance.appwidget.protobuf.A
            java.lang.String r1 = "Failed to parse the message."
            r0.<init>(r1)
            return r0
    }

    public static androidx.glance.appwidget.protobuf.A g() {
            androidx.glance.appwidget.protobuf.A r0 = new androidx.glance.appwidget.protobuf.A
            java.lang.String r1 = "While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length."
            r0.<init>(r1)
            return r0
    }
}
