package com.fasterxml.jackson.core;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g implements java.io.Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.fasterxml.jackson.core.g f52473a = null;
    private static final long serialVersionUID = 1;

    static {
            com.fasterxml.jackson.core.g r0 = new com.fasterxml.jackson.core.g
            r0.<init>()
            com.fasterxml.jackson.core.g.f52473a = r0
            return
    }

    public g() {
            r0 = this;
            r0.<init>()
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            r0 = 1
            if (r2 != r1) goto L4
            return r0
        L4:
            if (r2 != 0) goto L7
            goto Lb
        L7:
            boolean r1 = r2 instanceof com.fasterxml.jackson.core.g
            if (r1 != 0) goto Ld
        Lb:
            r1 = 0
            return r1
        Ld:
            com.fasterxml.jackson.core.g r2 = (com.fasterxml.jackson.core.g) r2
            return r0
    }

    public final int hashCode() {
            r2 = this;
            r2 = 1
            r2 = r2 ^ (-1)
            int r2 = r2 + (-1)
            r0 = -1
            int r0 = (int) r0
            r2 = r2 ^ r0
            int r2 = r2 + r0
            return r2
    }

    public final java.lang.String toString() {
            r1 = this;
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r0 = 80
            r1.<init>(r0)
            java.lang.String r0 = "[Source: "
            r1.append(r0)
            java.lang.String r0 = "UNKNOWN"
            r1.append(r0)
            java.lang.String r0 = "; line: -1, column: -1]"
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            return r1
    }
}
