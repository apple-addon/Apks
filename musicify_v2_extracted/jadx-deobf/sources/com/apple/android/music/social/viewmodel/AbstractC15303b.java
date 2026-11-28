package com.apple.android.music.social.viewmodel;

import java.util.List;
import kotlin.jvm.internal.C19981l;
import p134G4.C1513I;
import p602db.C18078d;

/* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC15303b {

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC15303b {

        /* JADX INFO: renamed from: a */
        public static final a f51881a = new a();
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC15303b {

        /* JADX INFO: renamed from: a */
        public final Exception f51882a;

        public b(Exception exc) {
            this.f51882a = exc;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && C19981l.m26521c(this.f51882a, ((b) obj).f51882a);
        }

        public final int hashCode() {
            Exception exc = this.f51882a;
            if (exc == null) {
                return 0;
            }
            return exc.hashCode();
        }

        public final String toString() {
            return "Error(error=" + this.f51882a + ")";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC15303b {

        /* JADX INFO: renamed from: a */
        public static final c f51883a = new c();
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.b$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC15303b {

        /* JADX INFO: renamed from: a */
        public final List<C18078d> f51884a;

        public d(List<C18078d> list) {
            this.f51884a = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && C19981l.m26521c(this.f51884a, ((d) obj).f51884a);
        }

        public final int hashCode() {
            return this.f51884a.hashCode();
        }

        public final String toString() {
            return C1513I.m2608b(new StringBuilder("Success(requests="), this.f51884a, ")");
        }
    }
}
