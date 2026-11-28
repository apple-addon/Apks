package com.apple.android.music.social.viewmodel;

import G4.I;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.jvm.internal.l;
import p079db.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<MediaEntity> f50514a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<? extends MediaEntity> list) {
            this.f50514a = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && l.c(this.f50514a, ((a) obj).f50514a);
        }

        public final int hashCode() {
            return this.f50514a.hashCode();
        }

        public final String toString() {
            return I.b(new StringBuilder("Content(entities="), this.f50514a, ")");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f50515a = new b();
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0610c extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Exception f50516a;

        public C0610c(Exception exc) {
            this.f50516a = exc;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0610c) && l.c(this.f50516a, ((C0610c) obj).f50516a);
        }

        public final int hashCode() {
            Exception exc = this.f50516a;
            if (exc == null) {
                return 0;
            }
            return exc.hashCode();
        }

        public final String toString() {
            return "Error(error=" + this.f50516a + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f50517a = new d();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<g> f50518a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<MediaEntity> f50519b;

        /* JADX WARN: Multi-variable type inference failed */
        public e(List<g> list, List<? extends MediaEntity> list2) {
            this.f50518a = list;
            this.f50519b = list2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return l.c(this.f50518a, eVar.f50518a) && l.c(this.f50519b, eVar.f50519b);
        }

        public final int hashCode() {
            return this.f50519b.hashCode() + (this.f50518a.hashCode() * 31);
        }

        public final String toString() {
            return "People(people=" + this.f50518a + ", entities=" + this.f50519b + ")";
        }
    }
}
