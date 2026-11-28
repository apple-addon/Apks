package com.apple.android.music.model.notifications;

import com.apple.mediaservices.amskit.accounts.AccountProperties;
import dk.InterfaceC18177e;
import fk.C18558k0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p134G4.C1505A;
import p170I.C2084W;
import p195J3.C2448C;
import p210Ji.C2933e;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u0000 62\u00020\u0001:\u000276B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nB?\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\t\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b!\u0010 J8\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b$\u0010 J\u0010\u0010%\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b%\u0010\u001eJ\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010*\u0012\u0004\b,\u0010-\u001a\u0004\b+\u0010\u001cR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010.\u0012\u0004\b0\u0010-\u001a\u0004\b/\u0010\u001eR \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u00101\u0012\u0004\b3\u0010-\u001a\u0004\b2\u0010 R \u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u00101\u0012\u0004\b5\u0010-\u001a\u0004\b4\u0010 ¨\u00068"}, m26487d2 = {"Lcom/apple/android/music/model/notifications/ApsPayload;", "", "", AccountProperties.DSID, "", "pushTypeIndex", "", "contentType", "aps", "<init>", "(JILjava/lang/String;Ljava/lang/String;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(IJILjava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/notifications/ApsPayload;Lek/b;Ldk/e;)V", "write$Self", "Lcom/apple/android/music/model/notifications/PushType;", "getPushType", "()Lcom/apple/android/music/model/notifications/PushType;", "component1", "()J", "component2", "()I", "component3", "()Ljava/lang/String;", "component4", "copy", "(JILjava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/model/notifications/ApsPayload;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getDsid", "getDsid$annotations", "()V", "I", "getPushTypeIndex", "getPushTypeIndex$annotations", "Ljava/lang/String;", "getContentType", "getContentType$annotations", "getAps", "getAps$annotations", "Companion", "$serializer", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final /* data */ class ApsPayload {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String aps;
    private final String contentType;
    private final long dsid;
    private final int pushTypeIndex;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/model/notifications/ApsPayload$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/notifications/ApsPayload;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<ApsPayload> serializer() {
            return ApsPayload$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public /* synthetic */ ApsPayload(int i10, long j10, int i11, String str, String str2, C18558k0 c18558k0) {
        if (15 != (i10 & 15)) {
            C2933e.m4762h(i10, 15, ApsPayload$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.dsid = j10;
        this.pushTypeIndex = i11;
        this.contentType = str;
        this.aps = str2;
    }

    public static /* synthetic */ ApsPayload copy$default(ApsPayload apsPayload, long j10, int i10, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j10 = apsPayload.dsid;
        }
        long j11 = j10;
        if ((i11 & 2) != 0) {
            i10 = apsPayload.pushTypeIndex;
        }
        int i12 = i10;
        if ((i11 & 4) != 0) {
            str = apsPayload.contentType;
        }
        String str3 = str;
        if ((i11 & 8) != 0) {
            str2 = apsPayload.aps;
        }
        return apsPayload.copy(j11, i12, str3, str2);
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(ApsPayload self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        output.mo3431S(serialDesc, 0, self.dsid);
        output.mo3433Y(1, self.pushTypeIndex, serialDesc);
        output.mo3460w0(serialDesc, 2, self.contentType);
        output.mo3460w0(serialDesc, 3, self.aps);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getDsid() {
        return this.dsid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getPushTypeIndex() {
        return this.pushTypeIndex;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContentType() {
        return this.contentType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAps() {
        return this.aps;
    }

    public final ApsPayload copy(long dsid, int pushTypeIndex, String contentType, String aps) {
        C19981l.m26525g(contentType, "contentType");
        C19981l.m26525g(aps, "aps");
        return new ApsPayload(dsid, pushTypeIndex, contentType, aps);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApsPayload)) {
            return false;
        }
        ApsPayload apsPayload = (ApsPayload) other;
        return this.dsid == apsPayload.dsid && this.pushTypeIndex == apsPayload.pushTypeIndex && C19981l.m26521c(this.contentType, apsPayload.contentType) && C19981l.m26521c(this.aps, apsPayload.aps);
    }

    public final String getAps() {
        return this.aps;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final long getDsid() {
        return this.dsid;
    }

    public final PushType getPushType() {
        PushType pushType = PushType.INSTANCE.getPushType(this.pushTypeIndex);
        return pushType == null ? PushType.Unknown : pushType;
    }

    public final int getPushTypeIndex() {
        return this.pushTypeIndex;
    }

    public int hashCode() {
        return this.aps.hashCode() + C2448C.m3853a(C2084W.m3470a(this.pushTypeIndex, Long.hashCode(this.dsid) * 31, 31), 31, this.contentType);
    }

    public String toString() {
        long j10 = this.dsid;
        int i10 = this.pushTypeIndex;
        String str = this.contentType;
        String str2 = this.aps;
        StringBuilder sb2 = new StringBuilder("ApsPayload(dsid=");
        sb2.append(j10);
        sb2.append(", pushTypeIndex=");
        sb2.append(i10);
        C1505A.m2596c(sb2, ", contentType=", str, ", aps=", str2);
        sb2.append(")");
        return sb2.toString();
    }

    public ApsPayload(long j10, int i10, String contentType, String aps) {
        C19981l.m26525g(contentType, "contentType");
        C19981l.m26525g(aps, "aps");
        this.dsid = j10;
        this.pushTypeIndex = i10;
        this.contentType = contentType;
        this.aps = aps;
    }

    public static /* synthetic */ void getAps$annotations() {
    }

    public static /* synthetic */ void getContentType$annotations() {
    }

    public static /* synthetic */ void getDsid$annotations() {
    }

    public static /* synthetic */ void getPushTypeIndex$annotations() {
    }
}
