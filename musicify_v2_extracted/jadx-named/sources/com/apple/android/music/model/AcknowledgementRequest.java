package com.apple.android.music.model;

import com.apple.mediaservices.amskit.accounts.AccountProperties;
import dk.InterfaceC18177e;
import fk.C18521J;
import fk.C18523L;
import fk.C18558k0;
import fk.C18566o0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\b\u0007\u0018\u0000 $2\u00020\u0001:\u0002%$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B;\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0002\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0017\u001a\u00020\u00122\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b¢\u0006\u0004\b\u0017\u0010\u0018R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0007\u0010\u0019\u0012\u0004\b\u001e\u0010\u0003\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR6\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\t\u0010\u001f\u0012\u0004\b#\u0010\u0003\u001a\u0004\b \u0010!\"\u0004\b\"\u0010\u0018¨\u0006&"}, m26487d2 = {"Lcom/apple/android/music/model/AcknowledgementRequest;", "", "<init>", "()V", "", "seen0", "", "guid", "", AccountProperties.PrivacyAcknowledgement, "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/Map;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/AcknowledgementRequest;Lek/b;Ldk/e;)V", "write$Self", "acknowledges", "setAcknowledges", "(Ljava/util/Map;)V", "Ljava/lang/String;", "getGuid", "()Ljava/lang/String;", "setGuid", "(Ljava/lang/String;)V", "getGuid$annotations", "Ljava/util/Map;", "getPrivacyAcknowledgement", "()Ljava/util/Map;", "setPrivacyAcknowledgement", "getPrivacyAcknowledgement$annotations", "Companion", "$serializer", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class AcknowledgementRequest {
    private String guid;
    private Map<String, Integer> privacyAcknowledgement;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final InterfaceC10091c<Object>[] $childSerializers = {null, new C18523L(C18566o0.f59891a, C18521J.f59822a)};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/model/AcknowledgementRequest$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/AcknowledgementRequest;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<AcknowledgementRequest> serializer() {
            return AcknowledgementRequest$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public AcknowledgementRequest() {
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(AcknowledgementRequest self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        if (output.mo24452u0(serialDesc) || self.guid != null) {
            output.mo3434Z(serialDesc, 0, C18566o0.f59891a, self.guid);
        }
        if (!output.mo24452u0(serialDesc) && self.privacyAcknowledgement == null) {
            return;
        }
        output.mo3434Z(serialDesc, 1, interfaceC10091cArr[1], self.privacyAcknowledgement);
    }

    public final String getGuid() {
        return this.guid;
    }

    public final Map<String, Integer> getPrivacyAcknowledgement() {
        return this.privacyAcknowledgement;
    }

    public final void setAcknowledges(Map<String, Integer> acknowledges) {
        this.privacyAcknowledgement = acknowledges;
    }

    public final void setGuid(String str) {
        this.guid = str;
    }

    public final void setPrivacyAcknowledgement(Map<String, Integer> map) {
        this.privacyAcknowledgement = map;
    }

    public /* synthetic */ AcknowledgementRequest(int i10, String str, Map map, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.guid = null;
        } else {
            this.guid = str;
        }
        if ((i10 & 2) == 0) {
            this.privacyAcknowledgement = null;
        } else {
            this.privacyAcknowledgement = map;
        }
    }

    public static /* synthetic */ void getGuid$annotations() {
    }

    public static /* synthetic */ void getPrivacyAcknowledgement$annotations() {
    }
}
