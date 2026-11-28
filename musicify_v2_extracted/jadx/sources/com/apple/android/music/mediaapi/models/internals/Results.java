package com.apple.android.music.mediaapi.models.internals;

import ek.b;
import fk.C4965h;
import fk.i0;
import fk.k0;
import fk.o0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.H;
import p044bk.c;
import p044bk.h;
import p088dk.e;
import p445vi.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0017\b\u0007\u0018\u0000 +2\u00020\u0001:\u0002,+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003BO\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0002\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R*\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u001f\u001a\u0004\b$\u0010!\"\u0004\b%\u0010#R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Results;", "Ljava/io/Serializable;", "<init>", "()V", "", "seen0", "", "hideCategories", "", "", "order", "rawOrder", "Lcom/apple/android/music/mediaapi/models/internals/ReasonEmptyResult;", "reason", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/Boolean;[Ljava/lang/String;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/ReasonEmptyResult;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/Results;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/Boolean;", "getHideCategories", "()Ljava/lang/Boolean;", "setHideCategories", "(Ljava/lang/Boolean;)V", "[Ljava/lang/String;", "getOrder", "()[Ljava/lang/String;", "setOrder", "([Ljava/lang/String;)V", "getRawOrder", "setRawOrder", "Lcom/apple/android/music/mediaapi/models/internals/ReasonEmptyResult;", "getReason", "()Lcom/apple/android/music/mediaapi/models/internals/ReasonEmptyResult;", "setReason", "(Lcom/apple/android/music/mediaapi/models/internals/ReasonEmptyResult;)V", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public final class Results implements Serializable {
    private static final c<Object>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Boolean hideCategories;
    private String[] order;
    private String[] rawOrder;
    private ReasonEmptyResult reason;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Results$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/Results;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final c<Results> serializer() {
            return Results$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }
    }

    static {
        H h3 = G.f62970a;
        d dVarB = h3.b(String.class);
        o0 o0Var = o0.f58340a;
        $childSerializers = new c[]{null, new i0(dVarB, o0Var), new i0(h3.b(String.class), o0Var), null};
    }

    public Results() {
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(Results self, b output, e serialDesc) {
        c<Object>[] cVarArr = $childSerializers;
        if (output.u0(serialDesc) || self.hideCategories != null) {
            output.Z(serialDesc, 0, C4965h.f58317a, self.hideCategories);
        }
        if (output.u0(serialDesc) || self.order != null) {
            output.Z(serialDesc, 1, cVarArr[1], self.order);
        }
        if (output.u0(serialDesc) || self.rawOrder != null) {
            output.Z(serialDesc, 2, cVarArr[2], self.rawOrder);
        }
        if (!output.u0(serialDesc) && self.reason == null) {
            return;
        }
        output.Z(serialDesc, 3, ReasonEmptyResult$$serializer.INSTANCE, self.reason);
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

    public /* synthetic */ Results(int i10, Boolean bool, String[] strArr, String[] strArr2, ReasonEmptyResult reasonEmptyResult, k0 k0Var) {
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
