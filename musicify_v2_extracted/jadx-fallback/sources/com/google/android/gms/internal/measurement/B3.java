package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class B3 extends java.io.IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f53391a = 0;

    public static com.google.android.gms.internal.measurement.B3 a() {
            com.google.android.gms.internal.measurement.B3 r0 = new com.google.android.gms.internal.measurement.B3
            java.lang.String r1 = "Protocol message had invalid UTF-8."
            r0.<init>(r1)
            return r0
    }

    public static com.google.android.gms.internal.measurement.B3 b() {
            com.google.android.gms.internal.measurement.B3 r0 = new com.google.android.gms.internal.measurement.B3
            java.lang.String r1 = "CodedInputStream encountered an embedded string or message which claimed to have negative size."
            r0.<init>(r1)
            return r0
    }

    public static com.google.android.gms.internal.measurement.B3 c() {
            com.google.android.gms.internal.measurement.B3 r0 = new com.google.android.gms.internal.measurement.B3
            java.lang.String r1 = "Failed to parse the message."
            r0.<init>(r1)
            return r0
    }

    public static com.google.android.gms.internal.measurement.B3 d() {
            com.google.android.gms.internal.measurement.B3 r0 = new com.google.android.gms.internal.measurement.B3
            java.lang.String r1 = "While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length."
            r0.<init>(r1)
            return r0
    }
}
