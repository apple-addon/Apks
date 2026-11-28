package com.google.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K0 extends java.lang.RuntimeException {
    private static final long serialVersionUID = -7466929953374883507L;

    public K0() {
            r1 = this;
            java.lang.String r0 = "Message was missing required fields.  (Lite runtime could not determine which fields were missing)."
            r1.<init>(r0)
            return
    }

    public final com.google.protobuf.L a() {
            r1 = this;
            com.google.protobuf.L r0 = new com.google.protobuf.L
            java.lang.String r1 = r1.getMessage()
            r0.<init>(r1)
            return r0
    }
}
