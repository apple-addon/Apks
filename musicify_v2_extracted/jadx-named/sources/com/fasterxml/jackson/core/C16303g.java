package com.fasterxml.jackson.core;

import java.io.Serializable;

/* JADX INFO: renamed from: com.fasterxml.jackson.core.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C16303g implements Serializable {

    /* JADX INFO: renamed from: a */
    public static final C16303g f53889a = new C16303g();
    private static final long serialVersionUID = 1;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof C16303g)) {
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
