package com.apple.android.music.model.automotive;

import com.apple.android.music.data.emoji.db.entities.EmojiClass;
import ek.b;
import fk.k0;
import fk.o0;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import p044bk.c;
import p044bk.h;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001f\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B/\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0002\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0007\u0010\u0015\u0012\u0004\b\u001a\u0010\u0003\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R*\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\b\u0010\u0015\u0012\u0004\b\u001d\u0010\u0003\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019¨\u0006 "}, d2 = {"Lcom/apple/android/music/model/automotive/DeviceLinkResultResponse;", "", "<init>", "()V", "", "seen0", "", "wait", EmojiClass.COLUMN_EMOJI_STATUS, "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/automotive/DeviceLinkResultResponse;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getWait", "()Ljava/lang/String;", "setWait", "(Ljava/lang/String;)V", "getWait$annotations", "getStatus", "setStatus", "getStatus$annotations", "Companion", "$serializer", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public final class DeviceLinkResultResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String status;
    private String wait;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/model/automotive/DeviceLinkResultResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/automotive/DeviceLinkResultResponse;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final c<DeviceLinkResultResponse> serializer() {
            return DeviceLinkResultResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }
    }

    public DeviceLinkResultResponse() {
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(DeviceLinkResultResponse self, b output, e serialDesc) {
        if (output.u0(serialDesc) || self.wait != null) {
            output.Z(serialDesc, 0, o0.f58340a, self.wait);
        }
        if (!output.u0(serialDesc) && self.status == null) {
            return;
        }
        output.Z(serialDesc, 1, o0.f58340a, self.status);
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getWait() {
        return this.wait;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public final void setWait(String str) {
        this.wait = str;
    }

    public /* synthetic */ DeviceLinkResultResponse(int i10, String str, String str2, k0 k0Var) {
        if ((i10 & 1) == 0) {
            this.wait = null;
        } else {
            this.wait = str;
        }
        if ((i10 & 2) == 0) {
            this.status = null;
        } else {
            this.status = str2;
        }
    }

    public static /* synthetic */ void getStatus$annotations() {
    }

    public static /* synthetic */ void getWait$annotations() {
    }
}
