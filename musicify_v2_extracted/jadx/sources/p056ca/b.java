package p056ca;

import N4.m;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final m.g f36641a;

        public a(m.g gVar) {
            this.f36641a = gVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && l.c(this.f36641a, ((a) obj).f36641a);
        }

        public final int hashCode() {
            return this.f36641a.hashCode();
        }

        public final String toString() {
            return "Connected(route=" + this.f36641a + ")";
        }
    }

    /* JADX INFO: renamed from: ca.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0447b extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final m.g f36642a;

        public C0447b(m.g gVar) {
            this.f36642a = gVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0447b) && l.c(this.f36642a, ((C0447b) obj).f36642a);
        }

        public final int hashCode() {
            return this.f36642a.hashCode();
        }

        public final String toString() {
            return "Connecting(route=" + this.f36642a + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f36643a = new c();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof c);
        }

        public final int hashCode() {
            return 89338722;
        }

        public final String toString() {
            return "Disconnected";
        }
    }
}
