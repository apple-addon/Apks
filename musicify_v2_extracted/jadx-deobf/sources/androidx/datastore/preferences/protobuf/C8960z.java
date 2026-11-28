package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C8960z extends IOException {
    private static final long serialVersionUID = -1616151763072450476L;

    /* JADX INFO: renamed from: a */
    public boolean f31226a;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends C8960z {
        private static final long serialVersionUID = 3283890091615336259L;
    }

    /* JADX INFO: renamed from: a */
    public static C8960z m12085a() {
        return new C8960z("Protocol message had invalid UTF-8.");
    }

    /* JADX INFO: renamed from: b */
    public static a m12086b() {
        return new a("Protocol message tag had invalid wire type.");
    }

    /* JADX INFO: renamed from: c */
    public static C8960z m12087c() {
        return new C8960z("CodedInputStream encountered a malformed varint.");
    }

    /* JADX INFO: renamed from: d */
    public static C8960z m12088d() {
        return new C8960z("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX INFO: renamed from: e */
    public static C8960z m12089e() {
        return new C8960z("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
