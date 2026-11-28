package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C2852z extends java.io.IOException {
    private static final long serialVersionUID = -1616151763072450476L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f30770a;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends androidx.datastore.preferences.protobuf.C2852z {
        private static final long serialVersionUID = 3283890091615336259L;
    }

    public static androidx.datastore.preferences.protobuf.C2852z a() {
            androidx.datastore.preferences.protobuf.z r0 = new androidx.datastore.preferences.protobuf.z
            java.lang.String r1 = "Protocol message had invalid UTF-8."
            r0.<init>(r1)
            return r0
    }

    public static androidx.datastore.preferences.protobuf.C2852z.a b() {
            androidx.datastore.preferences.protobuf.z$a r0 = new androidx.datastore.preferences.protobuf.z$a
            java.lang.String r1 = "Protocol message tag had invalid wire type."
            r0.<init>(r1)
            return r0
    }

    public static androidx.datastore.preferences.protobuf.C2852z c() {
            androidx.datastore.preferences.protobuf.z r0 = new androidx.datastore.preferences.protobuf.z
            java.lang.String r1 = "CodedInputStream encountered a malformed varint."
            r0.<init>(r1)
            return r0
    }

    public static androidx.datastore.preferences.protobuf.C2852z d() {
            androidx.datastore.preferences.protobuf.z r0 = new androidx.datastore.preferences.protobuf.z
            java.lang.String r1 = "CodedInputStream encountered an embedded string or message which claimed to have negative size."
            r0.<init>(r1)
            return r0
    }

    public static androidx.datastore.preferences.protobuf.C2852z e() {
            androidx.datastore.preferences.protobuf.z r0 = new androidx.datastore.preferences.protobuf.z
            java.lang.String r1 = "While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length."
            r0.<init>(r1)
            return r0
    }
}
