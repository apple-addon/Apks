package com.apple.android.music.storeapi.model.responses.icloud;

import dk.InterfaceC18177e;
import fk.C18551h;
import fk.C18558k0;
import fk.C18566o0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001f\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B/\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0002\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0019R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u0012\u0004\b\u001b\u0010\u0003R\u001e\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\t\u0010\u001c\u0012\u0004\b\u001d\u0010\u0003¨\u0006 "}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;", "Ljava/io/Serializable;", "<init>", "()V", "", "seen0", "", "country", "", "under13", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/Boolean;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$StoreApi_musicRelease", "(Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;Lek/b;Ldk/e;)V", "write$Self", "setCountry", "(Ljava/lang/String;)V", "setUnder13", "(Z)V", "Ljava/lang/String;", "getCountry$annotations", "Ljava/lang/Boolean;", "getUnder13$annotations", "Companion", "$serializer", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class TosDataRequest implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String country;
    private Boolean under13;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;", "serializer", "()Lbk/c;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<TosDataRequest> serializer() {
            return TosDataRequest$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public TosDataRequest() {
    }

    public static final /* synthetic */ void write$Self$StoreApi_musicRelease(TosDataRequest self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (output.mo24452u0(serialDesc) || self.country != null) {
            output.mo3434Z(serialDesc, 0, C18566o0.f59891a, self.country);
        }
        if (!output.mo24452u0(serialDesc) && self.under13 == null) {
            return;
        }
        output.mo3434Z(serialDesc, 1, C18551h.f59868a, self.under13);
    }

    public final void setCountry(String country) {
        this.country = country;
    }

    public final void setUnder13(boolean under13) {
        this.under13 = Boolean.valueOf(under13);
    }

    public /* synthetic */ TosDataRequest(int i10, String str, Boolean bool, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.country = null;
        } else {
            this.country = str;
        }
        if ((i10 & 2) == 0) {
            this.under13 = null;
        } else {
            this.under13 = bool;
        }
    }

    private static /* synthetic */ void getCountry$annotations() {
    }

    private static /* synthetic */ void getUnder13$annotations() {
    }
}
