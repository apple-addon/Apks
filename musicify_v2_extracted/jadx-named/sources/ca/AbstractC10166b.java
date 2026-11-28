package ca;

import kotlin.jvm.internal.C19981l;
import p278N4.C3832m;

/* JADX INFO: renamed from: ca.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10166b {

    /* JADX INFO: renamed from: ca.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC10166b {

        /* JADX INFO: renamed from: a */
        public final C3832m.g f37212a;

        public a(C3832m.g gVar) {
            this.f37212a = gVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && C19981l.m26521c(this.f37212a, ((a) obj).f37212a);
        }

        public final int hashCode() {
            return this.f37212a.hashCode();
        }

        public final String toString() {
            return "Connected(route=" + this.f37212a + ")";
        }
    }

    /* JADX INFO: renamed from: ca.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC10166b {

        /* JADX INFO: renamed from: a */
        public final C3832m.g f37213a;

        public b(C3832m.g gVar) {
            this.f37213a = gVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && C19981l.m26521c(this.f37213a, ((b) obj).f37213a);
        }

        public final int hashCode() {
            return this.f37213a.hashCode();
        }

        public final String toString() {
            return "Connecting(route=" + this.f37213a + ")";
        }
    }

    /* JADX INFO: renamed from: ca.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC10166b {

        /* JADX INFO: renamed from: a */
        public static final c f37214a = new c();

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
