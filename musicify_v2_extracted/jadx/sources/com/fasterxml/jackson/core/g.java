package com.fasterxml.jackson.core;

import java.io.Serializable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f52473a = new g();
    private static final long serialVersionUID = 1;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof g)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i10 = (int) (-1);
        return (((1 ^ (-1)) - 1) ^ i10) + i10;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(80);
        sb2.append("[Source: ");
        sb2.append("UNKNOWN");
        sb2.append("; line: -1, column: -1]");
        return sb2.toString();
    }
}
