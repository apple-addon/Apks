package androidx.glance.appwidget.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C9053A extends IOException {
    private static final long serialVersionUID = -1616151763072450476L;

    /* JADX INFO: renamed from: a */
    public boolean f31685a;

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.A$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends C9053A {
        private static final long serialVersionUID = 3283890091615336259L;
    }

    /* JADX INFO: renamed from: a */
    public static C9053A m12375a() {
        return new C9053A("Protocol message contained an invalid tag (zero).");
    }

    /* JADX INFO: renamed from: b */
    public static C9053A m12376b() {
        return new C9053A("Protocol message had invalid UTF-8.");
    }

    /* JADX INFO: renamed from: c */
    public static a m12377c() {
        return new a("Protocol message tag had invalid wire type.");
    }

    /* JADX INFO: renamed from: d */
    public static C9053A m12378d() {
        return new C9053A("CodedInputStream encountered a malformed varint.");
    }

    /* JADX INFO: renamed from: e */
    public static C9053A m12379e() {
        return new C9053A("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX INFO: renamed from: f */
    public static C9053A m12380f() {
        return new C9053A("Failed to parse the message.");
    }

    /* JADX INFO: renamed from: g */
    public static C9053A m12381g() {
        return new C9053A("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
