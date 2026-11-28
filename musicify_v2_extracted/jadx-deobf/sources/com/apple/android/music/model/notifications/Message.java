package com.apple.android.music.model.notifications;

import com.apple.mediaservices.amskit.accounts.AccountProperties;
import dk.InterfaceC18177e;
import fk.C18558k0;
import fk.C18566o0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p210Ji.C2933e;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;
import p660gk.AbstractC18817l;
import p660gk.C18819n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0002-,B3\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bBA\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\n\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u001b\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001dR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010 \u0012\u0004\b\"\u0010\u001f\u001a\u0004\b!\u0010\u001aR\u001a\u0010\u0007\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u0012\u0004\b$\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b&\u0010'R\u0011\u0010+\u001a\u00020(8F¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006."}, m26487d2 = {"Lcom/apple/android/music/model/notifications/Message;", "", "Lgk/l;", "aps", "", "contentType", "", "pushTypeIndex", "Lcom/apple/android/music/model/notifications/AccountFlags;", AccountProperties.Flags, "<init>", "(Lgk/l;Ljava/lang/String;ILcom/apple/android/music/model/notifications/AccountFlags;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILgk/l;Ljava/lang/String;ILcom/apple/android/music/model/notifications/AccountFlags;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/notifications/Message;Lek/b;Ldk/e;)V", "write$Self", "toString", "()Ljava/lang/String;", "Lgk/l;", "getAps", "()Lgk/l;", "getAps$annotations", "()V", "Ljava/lang/String;", "getContentType", "getContentType$annotations", "I", "getPushTypeIndex$annotations", "Lcom/apple/android/music/model/notifications/AccountFlags;", "getAccountFlags", "()Lcom/apple/android/music/model/notifications/AccountFlags;", "Lcom/apple/android/music/model/notifications/PushType;", "getPushType", "()Lcom/apple/android/music/model/notifications/PushType;", "pushType", "Companion", "$serializer", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class Message {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AccountFlags accountFlags;
    private final AbstractC18817l aps;
    private final String contentType;
    private final int pushTypeIndex;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/model/notifications/Message$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/notifications/Message;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<Message> serializer() {
            return Message$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public /* synthetic */ Message(int i10, AbstractC18817l abstractC18817l, String str, int i11, AccountFlags accountFlags, C18558k0 c18558k0) {
        if (4 != (i10 & 4)) {
            C2933e.m4762h(i10, 4, Message$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        if ((i10 & 1) == 0) {
            this.aps = null;
        } else {
            this.aps = abstractC18817l;
        }
        if ((i10 & 2) == 0) {
            this.contentType = null;
        } else {
            this.contentType = str;
        }
        this.pushTypeIndex = i11;
        if ((i10 & 8) == 0) {
            this.accountFlags = null;
        } else {
            this.accountFlags = accountFlags;
        }
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(Message self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (output.mo24452u0(serialDesc) || self.aps != null) {
            output.mo3434Z(serialDesc, 0, C18819n.f60492a, self.aps);
        }
        if (output.mo24452u0(serialDesc) || self.contentType != null) {
            output.mo3434Z(serialDesc, 1, C18566o0.f59891a, self.contentType);
        }
        output.mo3433Y(2, self.pushTypeIndex, serialDesc);
        if (!output.mo24452u0(serialDesc) && self.accountFlags == null) {
            return;
        }
        output.mo3434Z(serialDesc, 3, AccountFlags$$serializer.INSTANCE, self.accountFlags);
    }

    public final AccountFlags getAccountFlags() {
        return this.accountFlags;
    }

    public final AbstractC18817l getAps() {
        return this.aps;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final PushType getPushType() {
        PushType pushType = PushType.INSTANCE.getPushType(this.pushTypeIndex);
        return pushType == null ? PushType.Unknown : pushType;
    }

    public String toString() {
        return "Message(pushType=" + getPushType() + ", pushTypeIndex=" + this.pushTypeIndex + ", contentType=" + this.contentType + ", accountFlags=" + this.accountFlags + ", aps=" + this.aps + ")";
    }

    public Message(AbstractC18817l abstractC18817l, String str, int i10, AccountFlags accountFlags) {
        this.aps = abstractC18817l;
        this.contentType = str;
        this.pushTypeIndex = i10;
        this.accountFlags = accountFlags;
    }

    public /* synthetic */ Message(AbstractC18817l abstractC18817l, String str, int i10, AccountFlags accountFlags, int i11, C19976g c19976g) {
        this((i11 & 1) != 0 ? null : abstractC18817l, (i11 & 2) != 0 ? null : str, i10, (i11 & 8) != 0 ? null : accountFlags);
    }

    public static /* synthetic */ void getAps$annotations() {
    }

    public static /* synthetic */ void getContentType$annotations() {
    }

    private static /* synthetic */ void getPushTypeIndex$annotations() {
    }
}
