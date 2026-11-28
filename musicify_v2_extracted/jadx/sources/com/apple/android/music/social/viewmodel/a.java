package com.apple.android.music.social.viewmodel;

import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0608a extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Throwable f50507a;

        public C0608a(Throwable th2) {
            this.f50507a = th2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0608a) && l.c(this.f50507a, ((C0608a) obj).f50507a);
        }

        public final int hashCode() {
            Throwable th2 = this.f50507a;
            if (th2 == null) {
                return 0;
            }
            return th2.hashCode();
        }

        public final String toString() {
            return "Error(error=" + this.f50507a + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f50508a = new b();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p079db.b f50509a;

        public c(p079db.b bVar) {
            this.f50509a = bVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && l.c(this.f50509a, ((c) obj).f50509a);
        }

        public final int hashCode() {
            return this.f50509a.hashCode();
        }

        public final String toString() {
            return "Success(data=" + this.f50509a + ")";
        }
    }
}
