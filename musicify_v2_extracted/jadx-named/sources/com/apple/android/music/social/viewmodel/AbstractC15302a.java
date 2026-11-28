package com.apple.android.music.social.viewmodel;

import kotlin.jvm.internal.C19981l;
import p602db.C18076b;

/* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC15302a {

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC15302a {

        /* JADX INFO: renamed from: a */
        public final Throwable f51878a;

        public a(Throwable th2) {
            this.f51878a = th2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && C19981l.m26521c(this.f51878a, ((a) obj).f51878a);
        }

        public final int hashCode() {
            Throwable th2 = this.f51878a;
            if (th2 == null) {
                return 0;
            }
            return th2.hashCode();
        }

        public final String toString() {
            return "Error(error=" + this.f51878a + ")";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC15302a {

        /* JADX INFO: renamed from: a */
        public static final b f51879a = new b();
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC15302a {

        /* JADX INFO: renamed from: a */
        public final C18076b f51880a;

        public c(C18076b c18076b) {
            this.f51880a = c18076b;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && C19981l.m26521c(this.f51880a, ((c) obj).f51880a);
        }

        public final int hashCode() {
            return this.f51880a.hashCode();
        }

        public final String toString() {
            return "Success(data=" + this.f51880a + ")";
        }
    }
}
