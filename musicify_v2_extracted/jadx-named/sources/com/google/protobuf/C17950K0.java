package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.K0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17950K0 extends RuntimeException {
    private static final long serialVersionUID = -7466929953374883507L;

    public C17950K0() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    /* JADX INFO: renamed from: a */
    public final C17951L m23282a() {
        return new C17951L(getMessage());
    }
}
