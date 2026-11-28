package com.apple.android.music.mediaapi.models.internals;

import dk.InterfaceC18177e;
import fk.C18558k0;
import fk.C18566o0;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p118F9.C1364j;
import p210Ji.C2933e;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;
import p993z9.C25763a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002*)B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B-\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0004\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u001c\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001aJ\u0010\u0010\u001e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010!\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u001aR\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010%\u001a\u0004\b\t\u0010&\"\u0004\b'\u0010(¨\u0006+"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Timestamp;", "", "", "timestamp", "<init>", "(Ljava/lang/String;)V", "", "seen0", "", "isInvalidated", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;ZLfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/Timestamp;Lek/b;Ldk/e;)V", "write$Self", "Ljava/util/Date;", "toDate", "()Ljava/util/Date;", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/Timestamp;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTimestamp", "Z", "()Z", "setInvalidated", "(Z)V", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final /* data */ class Timestamp {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private boolean isInvalidated;
    private final String timestamp;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Timestamp$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/Timestamp;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<Timestamp> serializer() {
            return Timestamp$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public /* synthetic */ Timestamp(int i10, String str, boolean z10, C18558k0 c18558k0) {
        if (1 != (i10 & 1)) {
            C2933e.m4762h(i10, 1, Timestamp$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.timestamp = str;
        if ((i10 & 2) == 0) {
            this.isInvalidated = false;
        } else {
            this.isInvalidated = z10;
        }
    }

    public static /* synthetic */ Timestamp copy$default(Timestamp timestamp, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = timestamp.timestamp;
        }
        return timestamp.copy(str);
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(Timestamp self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        output.mo3434Z(serialDesc, 0, C18566o0.f59891a, self.timestamp);
        if (output.mo24452u0(serialDesc) || self.isInvalidated) {
            output.mo3462y(serialDesc, 1, self.isInvalidated);
        }
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTimestamp() {
        return this.timestamp;
    }

    public final Timestamp copy(String timestamp) {
        return new Timestamp(timestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Timestamp) && C19981l.m26521c(this.timestamp, ((Timestamp) other).timestamp);
    }

    public final String getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        String str = this.timestamp;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    /* JADX INFO: renamed from: isInvalidated, reason: from getter */
    public final boolean getIsInvalidated() {
        return this.isInvalidated;
    }

    public final void setInvalidated(boolean z10) {
        this.isInvalidated = z10;
    }

    public final Date toDate() throws Exception {
        try {
            return C25763a.m32186a(this.timestamp);
        } catch (Exception e10) {
            throw new Exception(C0001b.m5e("the timestamp string is NOT a valid ISO date string: ", this.timestamp), e10);
        }
    }

    public String toString() {
        return C1364j.m2297c("Timestamp(timestamp=", this.timestamp, ")");
    }

    public Timestamp(String str) {
        this.timestamp = str;
    }
}
