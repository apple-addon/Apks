package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class B3 extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f53391a = 0;

    public static B3 a() {
        return new B3("Protocol message had invalid UTF-8.");
    }

    public static B3 b() {
        return new B3("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static B3 c() {
        return new B3("Failed to parse the message.");
    }

    public static B3 d() {
        return new B3("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
