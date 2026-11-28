package com.apple.android.music.concerts;

import com.apple.android.music.mediaapi.models.DataProvider;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Ticket;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p134G4.C1513I;
import p195J3.C2446B;

/* JADX INFO: renamed from: com.apple.android.music.concerts.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC12265l {

    /* JADX INFO: renamed from: com.apple.android.music.concerts.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC12265l {

        /* JADX INFO: renamed from: a */
        public final List<Error> f44085a;

        public a(List<Error> list) {
            this.f44085a = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && C19981l.m26521c(this.f44085a, ((a) obj).f44085a);
        }

        public final int hashCode() {
            List<Error> list = this.f44085a;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public final String toString() {
            return C1513I.m2608b(new StringBuilder("Error(errors="), this.f44085a, ")");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.l$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC12265l {

        /* JADX INFO: renamed from: a */
        public final String f44086a;

        public b(String str) {
            this.f44086a = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && C19981l.m26521c(this.f44086a, ((b) obj).f44086a);
        }

        public final int hashCode() {
            String str = this.f44086a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public final String toString() {
            return C2446B.m3847a(new StringBuilder("Loading(artistId="), this.f44086a, ")");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.l$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC12265l {

        /* JADX INFO: renamed from: a */
        public final String f44087a;

        /* JADX INFO: renamed from: b */
        public final LocalDateTime f44088b;

        /* JADX INFO: renamed from: c */
        public final LocalDateTime f44089c;

        /* JADX INFO: renamed from: d */
        public final ZoneId f44090d;

        /* JADX INFO: renamed from: e */
        public final MediaEntity f44091e;

        /* JADX INFO: renamed from: f */
        public final MediaEntity f44092f;

        /* JADX INFO: renamed from: g */
        public final MediaEntity f44093g;

        /* JADX INFO: renamed from: h */
        public final MediaEntity f44094h;

        /* JADX INFO: renamed from: i */
        public final List<Ticket> f44095i;

        /* JADX INFO: renamed from: j */
        public final DataProvider f44096j;

        /* JADX INFO: renamed from: k */
        public final String f44097k;

        /* JADX INFO: renamed from: l */
        public final String f44098l;

        /* JADX INFO: renamed from: m */
        public final ArrayList f44099m;

        public c(String str, LocalDateTime localDateTime, LocalDateTime localDateTime2, ZoneId zoneId, MediaEntity mediaEntity, MediaEntity mediaEntity2, MediaEntity mediaEntity3, MediaEntity mediaEntity4, List list, DataProvider dataProvider, String str2, String str3, ArrayList arrayList) {
            this.f44087a = str;
            this.f44088b = localDateTime;
            this.f44089c = localDateTime2;
            this.f44090d = zoneId;
            this.f44091e = mediaEntity;
            this.f44092f = mediaEntity2;
            this.f44093g = mediaEntity3;
            this.f44094h = mediaEntity4;
            this.f44095i = list;
            this.f44096j = dataProvider;
            this.f44097k = str2;
            this.f44098l = str3;
            this.f44099m = arrayList;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return C19981l.m26521c(this.f44087a, cVar.f44087a) && this.f44088b.equals(cVar.f44088b) && this.f44089c.equals(cVar.f44089c) && this.f44090d.equals(cVar.f44090d) && this.f44091e.equals(cVar.f44091e) && this.f44092f.equals(cVar.f44092f) && C19981l.m26521c(this.f44093g, cVar.f44093g) && C19981l.m26521c(this.f44094h, cVar.f44094h) && C19981l.m26521c(this.f44095i, cVar.f44095i) && C19981l.m26521c(this.f44096j, cVar.f44096j) && C19981l.m26521c(this.f44097k, cVar.f44097k) && C19981l.m26521c(this.f44098l, cVar.f44098l) && this.f44099m.equals(cVar.f44099m);
        }

        public final int hashCode() {
            String str = this.f44087a;
            int iHashCode = (this.f44092f.hashCode() + ((this.f44091e.hashCode() + ((this.f44090d.hashCode() + ((this.f44089c.hashCode() + ((this.f44088b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
            MediaEntity mediaEntity = this.f44093g;
            int iHashCode2 = (iHashCode + (mediaEntity == null ? 0 : mediaEntity.hashCode())) * 31;
            MediaEntity mediaEntity2 = this.f44094h;
            int iHashCode3 = (iHashCode2 + (mediaEntity2 == null ? 0 : mediaEntity2.hashCode())) * 31;
            List<Ticket> list = this.f44095i;
            int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
            DataProvider dataProvider = this.f44096j;
            int iHashCode5 = (iHashCode4 + (dataProvider == null ? 0 : dataProvider.hashCode())) * 31;
            String str2 = this.f44097k;
            int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f44098l;
            return this.f44099m.hashCode() + ((iHashCode6 + (str3 != null ? str3.hashCode() : 0)) * 31);
        }

        public final String toString() {
            return "Success(concertTitle=" + this.f44087a + ", startLocalDateTime=" + this.f44088b + ", endLocalDateTime=" + this.f44089c + ", zoneId=" + this.f44090d + ", artist=" + this.f44091e + ", venue=" + this.f44092f + ", artistStation=" + this.f44093g + ", setList=" + this.f44094h + ", tickets=" + this.f44095i + ", vendor=" + this.f44096j + ", concertId=" + this.f44097k + ", shareUrl=" + this.f44098l + ", sortedViews=" + this.f44099m + ")";
        }
    }
}
