package com.apple.android.music.songcredits2.viewmodel;

import F9.j;
import G4.I;
import J3.B;
import com.apple.android.music.mediaapi.models.Error;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.l;
import p183ib.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface a {

    /* JADX INFO: renamed from: com.apple.android.music.songcredits2.viewmodel.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0611a implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<Error> f50548a;

        public C0611a(List<Error> list) {
            this.f50548a = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0611a) && l.c(this.f50548a, ((C0611a) obj).f50548a);
        }

        public final int hashCode() {
            List<Error> list = this.f50548a;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public final String toString() {
            return I.b(new StringBuilder("Error(errors="), this.f50548a, ")");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f50549a = new b();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public final int hashCode() {
            return 1133094344;
        }

        public final String toString() {
            return "Loading";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f50550a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f50551b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList f50552c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f50553d;

        public c(d dVar, boolean z10, ArrayList arrayList, String str) {
            this.f50550a = dVar;
            this.f50551b = z10;
            this.f50552c = arrayList;
            this.f50553d = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f50550a.equals(cVar.f50550a) && this.f50551b == cVar.f50551b && this.f50552c.equals(cVar.f50552c) && this.f50553d.equals(cVar.f50553d);
        }

        public final int hashCode() {
            return this.f50553d.hashCode() + ((this.f50552c.hashCode() + j.b(this.f50550a.hashCode() * 31, 31, this.f50551b)) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Success(headerData=");
            sb2.append(this.f50550a);
            sb2.append(", hasLyrics=");
            sb2.append(this.f50551b);
            sb2.append(", creditSections=");
            sb2.append(this.f50552c);
            sb2.append(", songId=");
            return B.a(sb2, this.f50553d, ")");
        }
    }
}
