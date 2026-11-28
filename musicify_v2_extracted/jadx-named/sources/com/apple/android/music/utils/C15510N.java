package com.apple.android.music.utils;

import kotlin.jvm.internal.C19981l;
import p655g7.C18683a;

/* JADX INFO: renamed from: com.apple.android.music.utils.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15510N implements InterfaceC15530V {

    /* JADX INFO: renamed from: a */
    public final C18683a f52534a;

    public C15510N(C18683a c18683a) {
        this.f52534a = c18683a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C15510N) && C19981l.m26521c(this.f52534a, ((C15510N) obj).f52534a);
    }

    public final int hashCode() {
        return this.f52534a.hashCode();
    }

    public final String toString() {
        return "Show(dialogState=" + this.f52534a + ")";
    }
}
