package com.apple.android.music.pushnotifications;

import com.apple.android.music.model.notifications.Payload;
import dk.InterfaceC18177e;
import fk.C18558k0;
import java.lang.annotation.Annotation;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19976g;
import p210Ji.C2933e;
import p569bk.C10094f;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10093e;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0002#\"B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B5\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u0012\u0004\b\u001f\u0010 R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010!¨\u0006$"}, m26487d2 = {"Lcom/apple/android/music/pushnotifications/PendingDialog;", "", "", "pushType", "Lcom/apple/android/music/model/notifications/Payload;", "payload", "<init>", "(ILcom/apple/android/music/model/notifications/Payload;)V", "seen0", "", "timestamp", "Lfk/k0;", "serializationConstructorMarker", "(IILcom/apple/android/music/model/notifications/Payload;JLfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$app_fuseRelease", "(Lcom/apple/android/music/pushnotifications/PendingDialog;Lek/b;Ldk/e;)V", "write$Self", "getPushType", "()I", "getTimestamp", "()J", "getPayload", "()Lcom/apple/android/music/model/notifications/Payload;", "I", "Lcom/apple/android/music/model/notifications/Payload;", "getPayload$annotations", "()V", "J", "Companion", "$serializer", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class PendingDialog {
    private final Payload payload;
    private final int pushType;
    private final long timestamp;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final InterfaceC10091c<Object>[] $childSerializers = {null, new C10094f(C19965G.f64588a.mo26494b(Payload.class), new Annotation[0]), null};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/pushnotifications/PendingDialog$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/pushnotifications/PendingDialog;", "serializer", "()Lbk/c;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<PendingDialog> serializer() {
            return PendingDialog$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public /* synthetic */ PendingDialog(int i10, int i11, Payload payload, long j10, C18558k0 c18558k0) {
        if (2 != (i10 & 2)) {
            C2933e.m4762h(i10, 2, PendingDialog$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.pushType = (i10 & 1) == 0 ? -1 : i11;
        this.payload = payload;
        if ((i10 & 4) == 0) {
            this.timestamp = new Date().getTime();
        } else {
            this.timestamp = j10;
        }
    }

    public static final /* synthetic */ void write$Self$app_fuseRelease(PendingDialog self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        if (output.mo24452u0(serialDesc) || self.pushType != -1) {
            output.mo3433Y(0, self.pushType, serialDesc);
        }
        output.mo3434Z(serialDesc, 1, interfaceC10091cArr[1], self.payload);
        if (!output.mo24452u0(serialDesc) && self.timestamp == new Date().getTime()) {
            return;
        }
        output.mo3431S(serialDesc, 2, self.timestamp);
    }

    public final Payload getPayload() {
        return this.payload;
    }

    public final int getPushType() {
        return this.pushType;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public PendingDialog(int i10, Payload payload) {
        this.pushType = i10;
        this.payload = payload;
        this.timestamp = new Date().getTime();
    }

    public /* synthetic */ PendingDialog(int i10, Payload payload, int i11, C19976g c19976g) {
        this((i11 & 1) != 0 ? -1 : i10, payload);
    }

    @InterfaceC10093e
    private static /* synthetic */ void getPayload$annotations() {
    }
}
