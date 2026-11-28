package com.apple.android.music.social.viewmodel;

import G4.I;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f50510a = new a();
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0609b extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Exception f50511a;

        public C0609b(Exception exc) {
            this.f50511a = exc;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0609b) && l.c(this.f50511a, ((C0609b) obj).f50511a);
        }

        public final int hashCode() {
            Exception exc = this.f50511a;
            if (exc == null) {
                return 0;
            }
            return exc.hashCode();
        }

        public final String toString() {
            return "Error(error=" + this.f50511a + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f50512a = new c();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<p079db.d> f50513a;

        public d(List<p079db.d> list) {
            this.f50513a = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && l.c(this.f50513a, ((d) obj).f50513a);
        }

        public final int hashCode() {
            return this.f50513a.hashCode();
        }

        public final String toString() {
            return I.b(new StringBuilder("Success(requests="), this.f50513a, ")");
        }
    }
}
