package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.B3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C16941B3 extends IOException {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f54832a = 0;

    /* JADX INFO: renamed from: a */
    public static C16941B3 m20739a() {
        return new C16941B3("Protocol message had invalid UTF-8.");
    }

    /* JADX INFO: renamed from: b */
    public static C16941B3 m20740b() {
        return new C16941B3("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX INFO: renamed from: c */
    public static C16941B3 m20741c() {
        return new C16941B3("Failed to parse the message.");
    }

    /* JADX INFO: renamed from: d */
    public static C16941B3 m20742d() {
        return new C16941B3("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
