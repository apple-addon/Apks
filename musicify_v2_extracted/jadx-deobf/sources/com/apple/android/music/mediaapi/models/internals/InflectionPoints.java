package com.apple.android.music.mediaapi.models.internals;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import dk.InterfaceC18177e;
import fk.C18545e;
import fk.C18558k0;
import fk.C18566o0;
import java.io.Serializable;
import java.text.DateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p006A6.C0087m;
import p134G4.C1513I;
import p210Ji.C2933e;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;
import p993z9.C25763a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u0000 92\u00020\u0001:\u00029:B/\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tB?\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001aJ\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010\u001eJ\r\u0010 \u001a\u00020\u001c¢\u0006\u0004\b \u0010\u001eJ\u0015\u0010\"\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u001c¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0014¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010'J\u0018\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b)\u0010*J:\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b-\u0010'J\u0010\u0010.\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b.\u0010/J\u001a\u00102\u001a\u00020\u001c2\b\u00101\u001a\u0004\u0018\u000100HÖ\u0003¢\u0006\u0004\b2\u00103R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00104\u001a\u0004\b5\u0010'R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u00104\u001a\u0004\b6\u0010'R\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u00107\u001a\u0004\b8\u0010*¨\u0006;"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;", "Ljava/io/Serializable;", "", TtmlNode.START, TtmlNode.END, "", "Lcom/apple/android/music/mediaapi/models/internals/Timestamp;", "points", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;Lek/b;Ldk/e;)V", "write$Self", "Ljava/util/Date;", "getStartTime", "()Ljava/util/Date;", "getEndTime", "", "isLive", "()Z", "isExpired", "isUpcoming", "invalidateExpiredPoint", "isDirty", "(Z)Z", "invalidate", "()V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;", "toString", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getStart", "getEnd", "Ljava/util/List;", "getPoints", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final /* data */ class InflectionPoints implements Serializable {
    private final String end;
    private final List<Timestamp> points;
    private final String start;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final InterfaceC10091c<Object>[] $childSerializers = {null, null, new C18545e(Timestamp$$serializer.INSTANCE)};
    private static final String TAG = "InflectionPoints";

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001c\u0010\n\u001a\n \t*\u0004\u0018\u00010\b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;", "serializer", "()Lbk/c;", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final InterfaceC10091c<InflectionPoints> serializer() {
            return InflectionPoints$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ InflectionPoints(int i10, String str, String str2, List list, C18558k0 c18558k0) {
        if (4 != (i10 & 4)) {
            C2933e.m4762h(i10, 4, InflectionPoints$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        if ((i10 & 1) == 0) {
            this.start = null;
        } else {
            this.start = str;
        }
        if ((i10 & 2) == 0) {
            this.end = null;
        } else {
            this.end = str2;
        }
        this.points = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InflectionPoints copy$default(InflectionPoints inflectionPoints, String str, String str2, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = inflectionPoints.start;
        }
        if ((i10 & 2) != 0) {
            str2 = inflectionPoints.end;
        }
        if ((i10 & 4) != 0) {
            list = inflectionPoints.points;
        }
        return inflectionPoints.copy(str, str2, list);
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(InflectionPoints self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        if (output.mo24452u0(serialDesc) || self.start != null) {
            output.mo3434Z(serialDesc, 0, C18566o0.f59891a, self.start);
        }
        if (output.mo24452u0(serialDesc) || self.end != null) {
            output.mo3434Z(serialDesc, 1, C18566o0.f59891a, self.end);
        }
        output.mo3434Z(serialDesc, 2, interfaceC10091cArr[2], self.points);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStart() {
        return this.start;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEnd() {
        return this.end;
    }

    public final List<Timestamp> component3() {
        return this.points;
    }

    public final InflectionPoints copy(String start, String end, List<Timestamp> points) {
        return new InflectionPoints(start, end, points);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InflectionPoints)) {
            return false;
        }
        InflectionPoints inflectionPoints = (InflectionPoints) other;
        return C19981l.m26521c(this.start, inflectionPoints.start) && C19981l.m26521c(this.end, inflectionPoints.end) && C19981l.m26521c(this.points, inflectionPoints.points);
    }

    public final String getEnd() {
        return this.end;
    }

    public final Date getEndTime() throws Exception {
        try {
            return C25763a.m32186a(this.end);
        } catch (Exception e10) {
            throw new Exception(C0001b.m5e("the end string is NOT a valid ISO date string: ", this.end), e10);
        }
    }

    public final List<Timestamp> getPoints() {
        return this.points;
    }

    public final String getStart() {
        return this.start;
    }

    public final Date getStartTime() throws Exception {
        try {
            return C25763a.m32186a(this.start);
        } catch (Exception e10) {
            throw new Exception(C0001b.m5e("the start string is NOT a valid ISO date string: ", this.start), e10);
        }
    }

    public int hashCode() {
        String str = this.start;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.end;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Timestamp> list = this.points;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final void invalidate() {
        List<Timestamp> list = this.points;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((Timestamp) it.next()).setInvalidated(true);
            }
        }
    }

    public final boolean isDirty(boolean invalidateExpiredPoint) {
        Date date = new Date();
        DateFormat dateTimeInstance = DateFormat.getDateTimeInstance(3, 3);
        try {
            if (isExpired()) {
                dateTimeInstance.format(getEndTime());
                return false;
            }
        } catch (Exception unused) {
        }
        List<Timestamp> list = this.points;
        if (list != null) {
            for (Timestamp timestamp : list) {
                try {
                    if (!timestamp.getIsInvalidated() && !date.before(timestamp.toDate())) {
                        if (invalidateExpiredPoint) {
                            dateTimeInstance.format(timestamp.toDate());
                            timestamp.setInvalidated(true);
                        } else {
                            dateTimeInstance.format(date);
                            dateTimeInstance.format(timestamp.toDate());
                        }
                        return true;
                    }
                } catch (Exception unused2) {
                    timestamp.getTimestamp();
                }
            }
        }
        return false;
    }

    public final boolean isExpired() throws Exception {
        return new Date().after(getEndTime());
    }

    public final boolean isLive() throws Exception {
        Date startTime = getStartTime();
        Date endTime = getEndTime();
        Date date = new Date();
        return (date.before(startTime) || date.after(endTime)) ? false : true;
    }

    public final boolean isUpcoming() throws Exception {
        return new Date().before(getStartTime());
    }

    public String toString() {
        String str = this.start;
        String str2 = this.end;
        return C1513I.m2608b(C0087m.m226b("InflectionPoints(start=", str, ", end=", str2, ", points="), this.points, ")");
    }

    public InflectionPoints(String str, String str2, List<Timestamp> list) {
        this.start = str;
        this.end = str2;
        this.points = list;
    }

    public /* synthetic */ InflectionPoints(String str, String str2, List list, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, list);
    }
}
