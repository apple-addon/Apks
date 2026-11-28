package com.apple.android.music.mediaapi.models.audioanalysis.attributes;

import dk.InterfaceC18177e;
import fk.C18558k0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0002 \u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B9\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0002\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR$\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001a¨\u0006!"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Loudness;", "Ljava/io/Serializable;", "<init>", "()V", "", "seen0", "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BaseLoudness;", "main", "beginning", "ending", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BaseLoudness;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BaseLoudness;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BaseLoudness;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Loudness;Lek/b;Ldk/e;)V", "write$Self", "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BaseLoudness;", "getMain", "()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BaseLoudness;", "setMain", "(Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BaseLoudness;)V", "getBeginning", "setBeginning", "getEnding", "setEnding", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class Loudness implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private BaseLoudness beginning;
    private BaseLoudness ending;
    private BaseLoudness main;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Loudness$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Loudness;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<Loudness> serializer() {
            return Loudness$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public Loudness() {
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(Loudness self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (output.mo24452u0(serialDesc) || self.main != null) {
            output.mo3434Z(serialDesc, 0, BaseLoudness$$serializer.INSTANCE, self.main);
        }
        if (output.mo24452u0(serialDesc) || self.beginning != null) {
            output.mo3434Z(serialDesc, 1, BaseLoudness$$serializer.INSTANCE, self.beginning);
        }
        if (!output.mo24452u0(serialDesc) && self.ending == null) {
            return;
        }
        output.mo3434Z(serialDesc, 2, BaseLoudness$$serializer.INSTANCE, self.ending);
    }

    public final BaseLoudness getBeginning() {
        return this.beginning;
    }

    public final BaseLoudness getEnding() {
        return this.ending;
    }

    public final BaseLoudness getMain() {
        return this.main;
    }

    public final void setBeginning(BaseLoudness baseLoudness) {
        this.beginning = baseLoudness;
    }

    public final void setEnding(BaseLoudness baseLoudness) {
        this.ending = baseLoudness;
    }

    public final void setMain(BaseLoudness baseLoudness) {
        this.main = baseLoudness;
    }

    public /* synthetic */ Loudness(int i10, BaseLoudness baseLoudness, BaseLoudness baseLoudness2, BaseLoudness baseLoudness3, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.main = null;
        } else {
            this.main = baseLoudness;
        }
        if ((i10 & 2) == 0) {
            this.beginning = null;
        } else {
            this.beginning = baseLoudness2;
        }
        if ((i10 & 4) == 0) {
            this.ending = null;
        } else {
            this.ending = baseLoudness3;
        }
    }
}
