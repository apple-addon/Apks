package com.apple.android.music.social.viewmodel;

import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p134G4.C1513I;
import p602db.C18081g;

/* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC15304c {

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC15304c {

        /* JADX INFO: renamed from: a */
        public final List<MediaEntity> f51885a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<? extends MediaEntity> list) {
            this.f51885a = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && C19981l.m26521c(this.f51885a, ((a) obj).f51885a);
        }

        public final int hashCode() {
            return this.f51885a.hashCode();
        }

        public final String toString() {
            return C1513I.m2608b(new StringBuilder("Content(entities="), this.f51885a, ")");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC15304c {

        /* JADX INFO: renamed from: a */
        public static final b f51886a = new b();
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC15304c {

        /* JADX INFO: renamed from: a */
        public final Exception f51887a;

        public c(Exception exc) {
            this.f51887a = exc;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && C19981l.m26521c(this.f51887a, ((c) obj).f51887a);
        }

        public final int hashCode() {
            Exception exc = this.f51887a;
            if (exc == null) {
                return 0;
            }
            return exc.hashCode();
        }

        public final String toString() {
            return "Error(error=" + this.f51887a + ")";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.c$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC15304c {

        /* JADX INFO: renamed from: a */
        public static final d f51888a = new d();
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.c$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends AbstractC15304c {

        /* JADX INFO: renamed from: a */
        public final List<C18081g> f51889a;

        /* JADX INFO: renamed from: b */
        public final List<MediaEntity> f51890b;

        /* JADX WARN: Multi-variable type inference failed */
        public e(List<C18081g> list, List<? extends MediaEntity> list2) {
            this.f51889a = list;
            this.f51890b = list2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return C19981l.m26521c(this.f51889a, eVar.f51889a) && C19981l.m26521c(this.f51890b, eVar.f51890b);
        }

        public final int hashCode() {
            return this.f51890b.hashCode() + (this.f51889a.hashCode() * 31);
        }

        public final String toString() {
            return "People(people=" + this.f51889a + ", entities=" + this.f51890b + ")";
        }
    }
}
