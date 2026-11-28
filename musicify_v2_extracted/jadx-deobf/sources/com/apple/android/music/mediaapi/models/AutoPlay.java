package com.apple.android.music.mediaapi.models;

import com.apple.android.music.mediaapi.models.internals.Relationship;
import dk.InterfaceC18177e;
import fk.C18554i0;
import fk.C18558k0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19976g;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0002 \u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B5\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0002\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014R-\u0010\b\u001a\u000f\u0012\t\u0012\u00070\u0007¢\u0006\u0002\b\u0016\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0017\u0012\u0004\b\u001a\u0010\u0003\u001a\u0004\b\u0018\u0010\u0019R'\u0010\t\u001a\t\u0018\u00010\u0007¢\u0006\u0002\b\u00168\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010\u001b\u0012\u0004\b\u001e\u0010\u0003\u001a\u0004\b\u001c\u0010\u001d¨\u0006!"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/AutoPlay;", "", "<init>", "()V", "", "seen0", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "tracks", Relationship.STATION_RELATIONSHIP_KEY, "Lfk/k0;", "serializationConstructorMarker", "(I[Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/AutoPlay;Lek/b;Ldk/e;)V", "write$Self", "Lbk/e;", "[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getTracks", "()[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getTracks$annotations", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getStation", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getStation$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class AutoPlay {
    private static final InterfaceC10091c<Object>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final MediaEntity station;
    private final MediaEntity[] tracks;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/AutoPlay$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/AutoPlay;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<AutoPlay> serializer() {
            return AutoPlay$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    static {
        InterfaceC23815d interfaceC23815dMo26494b = C19965G.f64588a.mo26494b(MediaEntity.class);
        MediaEntity.Companion companion = MediaEntity.INSTANCE;
        $childSerializers = new InterfaceC10091c[]{new C18554i0(interfaceC23815dMo26494b, companion.serializer()), companion.serializer()};
    }

    public AutoPlay() {
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(AutoPlay self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        if (output.mo24452u0(serialDesc) || self.tracks != null) {
            output.mo3434Z(serialDesc, 0, interfaceC10091cArr[0], self.tracks);
        }
        if (!output.mo24452u0(serialDesc) && self.station == null) {
            return;
        }
        output.mo3434Z(serialDesc, 1, interfaceC10091cArr[1], self.station);
    }

    public final MediaEntity getStation() {
        return this.station;
    }

    public final MediaEntity[] getTracks() {
        return this.tracks;
    }

    public /* synthetic */ AutoPlay(int i10, MediaEntity[] mediaEntityArr, MediaEntity mediaEntity, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.tracks = null;
        } else {
            this.tracks = mediaEntityArr;
        }
        if ((i10 & 2) == 0) {
            this.station = null;
        } else {
            this.station = mediaEntity;
        }
    }

    public static /* synthetic */ void getStation$annotations() {
    }

    public static /* synthetic */ void getTracks$annotations() {
    }
}
