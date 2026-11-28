package com.apple.android.music.mediaapi.models.internals;

import dk.InterfaceC18177e;
import fk.C18551h;
import fk.C18554i0;
import fk.C18558k0;
import fk.C18566o0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19976g;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0017\b\u0007\u0018\u0000 +2\u00020\u0001:\u0002,+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003BO\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0002\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R*\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u001f\u001a\u0004\b$\u0010!\"\u0004\b%\u0010#R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006-"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Results;", "Ljava/io/Serializable;", "<init>", "()V", "", "seen0", "", "hideCategories", "", "", "order", "rawOrder", "Lcom/apple/android/music/mediaapi/models/internals/ReasonEmptyResult;", "reason", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/Boolean;[Ljava/lang/String;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/ReasonEmptyResult;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/Results;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/Boolean;", "getHideCategories", "()Ljava/lang/Boolean;", "setHideCategories", "(Ljava/lang/Boolean;)V", "[Ljava/lang/String;", "getOrder", "()[Ljava/lang/String;", "setOrder", "([Ljava/lang/String;)V", "getRawOrder", "setRawOrder", "Lcom/apple/android/music/mediaapi/models/internals/ReasonEmptyResult;", "getReason", "()Lcom/apple/android/music/mediaapi/models/internals/ReasonEmptyResult;", "setReason", "(Lcom/apple/android/music/mediaapi/models/internals/ReasonEmptyResult;)V", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class Results implements Serializable {
    private static final InterfaceC10091c<Object>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Boolean hideCategories;
    private String[] order;
    private String[] rawOrder;
    private ReasonEmptyResult reason;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Results$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/Results;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<Results> serializer() {
            return Results$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    static {
        C19966H c19966h = C19965G.f64588a;
        InterfaceC23815d interfaceC23815dMo26494b = c19966h.mo26494b(String.class);
        C18566o0 c18566o0 = C18566o0.f59891a;
        $childSerializers = new InterfaceC10091c[]{null, new C18554i0(interfaceC23815dMo26494b, c18566o0), new C18554i0(c19966h.mo26494b(String.class), c18566o0), null};
    }

    public Results() {
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(Results self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        if (output.mo24452u0(serialDesc) || self.hideCategories != null) {
            output.mo3434Z(serialDesc, 0, C18551h.f59868a, self.hideCategories);
        }
        if (output.mo24452u0(serialDesc) || self.order != null) {
            output.mo3434Z(serialDesc, 1, interfaceC10091cArr[1], self.order);
        }
        if (output.mo24452u0(serialDesc) || self.rawOrder != null) {
            output.mo3434Z(serialDesc, 2, interfaceC10091cArr[2], self.rawOrder);
        }
        if (!output.mo24452u0(serialDesc) && self.reason == null) {
            return;
        }
        output.mo3434Z(serialDesc, 3, ReasonEmptyResult$$serializer.INSTANCE, self.reason);
    }

    public final Boolean getHideCategories() {
        return this.hideCategories;
    }

    public final String[] getOrder() {
        return this.order;
    }

    public final String[] getRawOrder() {
        return this.rawOrder;
    }

    public final ReasonEmptyResult getReason() {
        return this.reason;
    }

    public final void setHideCategories(Boolean bool) {
        this.hideCategories = bool;
    }

    public final void setOrder(String[] strArr) {
        this.order = strArr;
    }

    public final void setRawOrder(String[] strArr) {
        this.rawOrder = strArr;
    }

    public final void setReason(ReasonEmptyResult reasonEmptyResult) {
        this.reason = reasonEmptyResult;
    }

    public /* synthetic */ Results(int i10, Boolean bool, String[] strArr, String[] strArr2, ReasonEmptyResult reasonEmptyResult, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.hideCategories = null;
        } else {
            this.hideCategories = bool;
        }
        if ((i10 & 2) == 0) {
            this.order = null;
        } else {
            this.order = strArr;
        }
        if ((i10 & 4) == 0) {
            this.rawOrder = null;
        } else {
            this.rawOrder = strArr2;
        }
        if ((i10 & 8) == 0) {
            this.reason = null;
        } else {
            this.reason = reasonEmptyResult;
        }
    }
}
