package com.apple.android.music.concerts;

import G4.I;
import J3.B;
import com.apple.android.music.mediaapi.models.DataProvider;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Ticket;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface l {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<Error> f42878a;

        public a(List<Error> list) {
            this.f42878a = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && kotlin.jvm.internal.l.c(this.f42878a, ((a) obj).f42878a);
        }

        public final int hashCode() {
            List<Error> list = this.f42878a;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public final String toString() {
            return I.b(new StringBuilder("Error(errors="), this.f42878a, ")");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f42879a;

        public b(String str) {
            this.f42879a = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && kotlin.jvm.internal.l.c(this.f42879a, ((b) obj).f42879a);
        }

        public final int hashCode() {
            String str = this.f42879a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public final String toString() {
            return B.a(new StringBuilder("Loading(artistId="), this.f42879a, ")");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f42880a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final LocalDateTime f42881b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final LocalDateTime f42882c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ZoneId f42883d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final MediaEntity f42884e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final MediaEntity f42885f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final MediaEntity f42886g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final MediaEntity f42887h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final List<Ticket> f42888i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final DataProvider f42889j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final String f42890k;
        public final String l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final ArrayList f42891m;

        public c(String str, LocalDateTime localDateTime, LocalDateTime localDateTime2, ZoneId zoneId, MediaEntity mediaEntity, MediaEntity mediaEntity2, MediaEntity mediaEntity3, MediaEntity mediaEntity4, List list, DataProvider dataProvider, String str2, String str3, ArrayList arrayList) {
            this.f42880a = str;
            this.f42881b = localDateTime;
            this.f42882c = localDateTime2;
            this.f42883d = zoneId;
            this.f42884e = mediaEntity;
            this.f42885f = mediaEntity2;
            this.f42886g = mediaEntity3;
            this.f42887h = mediaEntity4;
            this.f42888i = list;
            this.f42889j = dataProvider;
            this.f42890k = str2;
            this.l = str3;
            this.f42891m = arrayList;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return kotlin.jvm.internal.l.c(this.f42880a, cVar.f42880a) && this.f42881b.equals(cVar.f42881b) && this.f42882c.equals(cVar.f42882c) && this.f42883d.equals(cVar.f42883d) && this.f42884e.equals(cVar.f42884e) && this.f42885f.equals(cVar.f42885f) && kotlin.jvm.internal.l.c(this.f42886g, cVar.f42886g) && kotlin.jvm.internal.l.c(this.f42887h, cVar.f42887h) && kotlin.jvm.internal.l.c(this.f42888i, cVar.f42888i) && kotlin.jvm.internal.l.c(this.f42889j, cVar.f42889j) && kotlin.jvm.internal.l.c(this.f42890k, cVar.f42890k) && kotlin.jvm.internal.l.c(this.l, cVar.l) && this.f42891m.equals(cVar.f42891m);
        }

        public final int hashCode() {
            String str = this.f42880a;
            int iHashCode = (this.f42885f.hashCode() + ((this.f42884e.hashCode() + ((this.f42883d.hashCode() + ((this.f42882c.hashCode() + ((this.f42881b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
            MediaEntity mediaEntity = this.f42886g;
            int iHashCode2 = (iHashCode + (mediaEntity == null ? 0 : mediaEntity.hashCode())) * 31;
            MediaEntity mediaEntity2 = this.f42887h;
            int iHashCode3 = (iHashCode2 + (mediaEntity2 == null ? 0 : mediaEntity2.hashCode())) * 31;
            List<Ticket> list = this.f42888i;
            int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
            DataProvider dataProvider = this.f42889j;
            int iHashCode5 = (iHashCode4 + (dataProvider == null ? 0 : dataProvider.hashCode())) * 31;
            String str2 = this.f42890k;
            int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.l;
            return this.f42891m.hashCode() + ((iHashCode6 + (str3 != null ? str3.hashCode() : 0)) * 31);
        }

        public final String toString() {
            return "Success(concertTitle=" + this.f42880a + ", startLocalDateTime=" + this.f42881b + ", endLocalDateTime=" + this.f42882c + ", zoneId=" + this.f42883d + ", artist=" + this.f42884e + ", venue=" + this.f42885f + ", artistStation=" + this.f42886g + ", setList=" + this.f42887h + ", tickets=" + this.f42888i + ", vendor=" + this.f42889j + ", concertId=" + this.f42890k + ", shareUrl=" + this.l + ", sortedViews=" + this.f42891m + ")";
        }
    }
}
