package com.apple.android.music.storeapi.model.responses.p000private;

import F9.j;
import Hd.b;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.Gson;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/private/FpdiSetupStatus;", "", "data", "", "<init>", "(Ljava/lang/String;)V", "getData", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FpdiSetupStatus {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String data;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/private/FpdiSetupStatus$Companion;", "", "<init>", "()V", "toFpdiSetupStatus", "Lcom/apple/android/music/storeapi/model/responses/private/FpdiSetupStatus;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final FpdiSetupStatus toFpdiSetupStatus(Response response) {
            l.g(response, "<this>");
            return (FpdiSetupStatus) b.a(response, new Gson(), FpdiSetupStatus.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    public FpdiSetupStatus(String data) {
        l.g(data, "data");
        this.data = data;
    }

    public static /* synthetic */ FpdiSetupStatus copy$default(FpdiSetupStatus fpdiSetupStatus, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = fpdiSetupStatus.data;
        }
        return fpdiSetupStatus.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getData() {
        return this.data;
    }

    public final FpdiSetupStatus copy(String data) {
        l.g(data, "data");
        return new FpdiSetupStatus(data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FpdiSetupStatus) && l.c(this.data, ((FpdiSetupStatus) other).data);
    }

    public final String getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        return j.c("FpdiSetupStatus(data=", this.data, ")");
    }
}
