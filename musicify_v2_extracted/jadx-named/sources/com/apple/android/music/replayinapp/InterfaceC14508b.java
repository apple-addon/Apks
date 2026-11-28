package com.apple.android.music.replayinapp;

import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p134G4.C1513I;
import p195J3.C2446B;
import p930wa.InterfaceC24556B0;

/* JADX INFO: renamed from: com.apple.android.music.replayinapp.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC14508b {

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC14508b {

        /* JADX INFO: renamed from: a */
        public final String f49856a;

        public a(String message) {
            C19981l.m26525g(message, "message");
            this.f49856a = message;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && C19981l.m26521c(this.f49856a, ((a) obj).f49856a);
        }

        public final int hashCode() {
            return this.f49856a.hashCode();
        }

        public final String toString() {
            return C2446B.m3847a(new StringBuilder("Empty(message="), this.f49856a, ")");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC14508b {

        /* JADX INFO: renamed from: a */
        public final List<Error> f49857a;

        public b(List<Error> list) {
            this.f49857a = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && C19981l.m26521c(this.f49857a, ((b) obj).f49857a);
        }

        public final int hashCode() {
            List<Error> list = this.f49857a;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public final String toString() {
            return C1513I.m2608b(new StringBuilder("Error(errors="), this.f49857a, ")");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC14508b {

        /* JADX INFO: renamed from: a */
        public static final c f49858a = new c();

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

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.b$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements InterfaceC14508b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC24556B0 f49859a;

        /* JADX INFO: renamed from: b */
        public final MediaEntity f49860b;

        public d(InterfaceC24556B0 selectedTab, MediaEntity mainContent) {
            C19981l.m26525g(selectedTab, "selectedTab");
            C19981l.m26525g(mainContent, "mainContent");
            this.f49859a = selectedTab;
            this.f49860b = mainContent;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return C19981l.m26521c(this.f49859a, dVar.f49859a) && C19981l.m26521c(this.f49860b, dVar.f49860b);
        }

        public final int hashCode() {
            return this.f49860b.hashCode() + (this.f49859a.hashCode() * 31);
        }

        public final String toString() {
            return "Success(selectedTab=" + this.f49859a + ", mainContent=" + this.f49860b + ")";
        }
    }
}
