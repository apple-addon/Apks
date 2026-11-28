package com.apple.android.music.utils;

import kotlin.jvm.internal.C19981l;
import p655g7.C18683a;

/* JADX INFO: renamed from: com.apple.android.music.utils.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15514P implements InterfaceC15530V {

    /* JADX INFO: renamed from: a */
    public final C18683a f52541a;

    public C15514P(C18683a c18683a) {
        this.f52541a = c18683a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C15514P) && C19981l.m26521c(this.f52541a, ((C15514P) obj).f52541a);
    }

    public final int hashCode() {
        C18683a c18683a = this.f52541a;
        if (c18683a == null) {
            return 0;
        }
        return c18683a.hashCode();
    }

    public final String toString() {
        return "Show(dialogState=" + this.f52541a + ")";
    }
}
