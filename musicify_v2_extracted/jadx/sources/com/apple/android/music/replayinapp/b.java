package com.apple.android.music.replayinapp;

import G4.I;
import J3.B;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import p456wa.B0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface b {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f48498a;

        public a(String message) {
            kotlin.jvm.internal.l.g(message, "message");
            this.f48498a = message;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && kotlin.jvm.internal.l.c(this.f48498a, ((a) obj).f48498a);
        }

        public final int hashCode() {
            return this.f48498a.hashCode();
        }

        public final String toString() {
            return B.a(new StringBuilder("Empty(message="), this.f48498a, ")");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0565b implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<Error> f48499a;

        public C0565b(List<Error> list) {
            this.f48499a = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0565b) && kotlin.jvm.internal.l.c(this.f48499a, ((C0565b) obj).f48499a);
        }

        public final int hashCode() {
            List<Error> list = this.f48499a;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public final String toString() {
            return I.b(new StringBuilder("Error(errors="), this.f48499a, ")");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f48500a = new c();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof c);
        }

        public final int hashCode() {
            return 1733137389;
        }

        public final String toString() {
            return "Loading";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final B0 f48501a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final MediaEntity f48502b;

        public d(B0 selectedTab, MediaEntity mainContent) {
            kotlin.jvm.internal.l.g(selectedTab, "selectedTab");
            kotlin.jvm.internal.l.g(mainContent, "mainContent");
            this.f48501a = selectedTab;
            this.f48502b = mainContent;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return kotlin.jvm.internal.l.c(this.f48501a, dVar.f48501a) && kotlin.jvm.internal.l.c(this.f48502b, dVar.f48502b);
        }

        public final int hashCode() {
            return this.f48502b.hashCode() + (this.f48501a.hashCode() * 31);
        }

        public final String toString() {
            return "Success(selectedTab=" + this.f48501a + ", mainContent=" + this.f48502b + ")";
        }
    }
}
