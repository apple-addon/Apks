package com.apple.android.music.mediaapi.repository;

import com.apple.android.music.mediaapi.models.AutoPlay;
import com.apple.android.music.mediaapi.models.AutoPlay$$serializer;
import dk.InterfaceC18177e;
import fk.C18558k0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0002'&B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001c\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\"\u0012\u0004\b$\u0010%\u001a\u0004\b#\u0010\u0015¨\u0006("}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;", "Ljava/io/Serializable;", "Lcom/apple/android/music/mediaapi/models/AutoPlay;", "autoPlayResponse", "<init>", "(Lcom/apple/android/music/mediaapi/models/AutoPlay;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/mediaapi/models/AutoPlay;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Lcom/apple/android/music/mediaapi/models/AutoPlay;", "copy", "(Lcom/apple/android/music/mediaapi/models/AutoPlay;)Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/apple/android/music/mediaapi/models/AutoPlay;", "getAutoPlayResponse", "getAutoPlayResponse$annotations", "()V", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final /* data */ class MediaApiAutoPlayResponse implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AutoPlay autoPlayResponse;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<MediaApiAutoPlayResponse> serializer() {
            return MediaApiAutoPlayResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MediaApiAutoPlayResponse() {
        this((AutoPlay) null, 1, (C19976g) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ MediaApiAutoPlayResponse copy$default(MediaApiAutoPlayResponse mediaApiAutoPlayResponse, AutoPlay autoPlay, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            autoPlay = mediaApiAutoPlayResponse.autoPlayResponse;
        }
        return mediaApiAutoPlayResponse.copy(autoPlay);
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(MediaApiAutoPlayResponse self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (!output.mo24452u0(serialDesc) && self.autoPlayResponse == null) {
            return;
        }
        output.mo3434Z(serialDesc, 0, AutoPlay$$serializer.INSTANCE, self.autoPlayResponse);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AutoPlay getAutoPlayResponse() {
        return this.autoPlayResponse;
    }

    public final MediaApiAutoPlayResponse copy(AutoPlay autoPlayResponse) {
        return new MediaApiAutoPlayResponse(autoPlayResponse);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MediaApiAutoPlayResponse) && C19981l.m26521c(this.autoPlayResponse, ((MediaApiAutoPlayResponse) other).autoPlayResponse);
    }

    public final AutoPlay getAutoPlayResponse() {
        return this.autoPlayResponse;
    }

    public int hashCode() {
        AutoPlay autoPlay = this.autoPlayResponse;
        if (autoPlay == null) {
            return 0;
        }
        return autoPlay.hashCode();
    }

    public String toString() {
        return "MediaApiAutoPlayResponse(autoPlayResponse=" + this.autoPlayResponse + ")";
    }

    public /* synthetic */ MediaApiAutoPlayResponse(int i10, AutoPlay autoPlay, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.autoPlayResponse = null;
        } else {
            this.autoPlayResponse = autoPlay;
        }
    }

    public MediaApiAutoPlayResponse(AutoPlay autoPlay) {
        this.autoPlayResponse = autoPlay;
    }

    public /* synthetic */ MediaApiAutoPlayResponse(AutoPlay autoPlay, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : autoPlay);
    }

    public static /* synthetic */ void getAutoPlayResponse$annotations() {
    }
}
