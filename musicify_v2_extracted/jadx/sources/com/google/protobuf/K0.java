package com.google.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K0 extends RuntimeException {
    private static final long serialVersionUID = -7466929953374883507L;

    public K0() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final L a() {
        return new L(getMessage());
    }
}
