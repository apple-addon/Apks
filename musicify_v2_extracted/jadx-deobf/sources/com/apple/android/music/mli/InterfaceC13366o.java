package com.apple.android.music.mli;

import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;

/* JADX INFO: renamed from: com.apple.android.music.mli.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC13366o {

    /* JADX INFO: renamed from: com.apple.android.music.mli.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC13366o {

        /* JADX INFO: renamed from: a */
        public static final a f46762a = new a();
    }

    /* JADX INFO: renamed from: com.apple.android.music.mli.o$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC13366o {

        /* JADX INFO: renamed from: a */
        public static final b f46763a = new b();
    }

    /* JADX INFO: renamed from: com.apple.android.music.mli.o$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC13366o {

        /* JADX INFO: renamed from: a */
        public final String f46764a;

        public c(String sessionId) {
            C19981l.m26525g(sessionId, "sessionId");
            this.f46764a = sessionId;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && C19981l.m26521c(this.f46764a, ((c) obj).f46764a);
        }

        public final int hashCode() {
            return this.f46764a.hashCode();
        }

        public final String toString() {
            return C2446B.m3847a(new StringBuilder("ShowProgressBanner(sessionId="), this.f46764a, ")");
        }
    }
}
