package com.apple.android.music.data.update;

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
@Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001b\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B+\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0002\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0086D¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\b\u0010\u0019¨\u0006\u001c"}, m26487d2 = {"Lcom/apple/android/music/data/update/AppleMusic;", "Ljava/io/Serializable;", "<init>", "()V", "", "seen0", "version", "", "isMandatoryUpdate", "Lfk/k0;", "serializationConstructorMarker", "(IIZLfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$app_fuseRelease", "(Lcom/apple/android/music/data/update/AppleMusic;Lek/b;Ldk/e;)V", "write$Self", "I", "getVersion", "()I", "Z", "()Z", "Companion", "$serializer", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class AppleMusic implements Serializable {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean isMandatoryUpdate;
    private final int version;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/data/update/AppleMusic$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/data/update/AppleMusic;", "serializer", "()Lbk/c;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<AppleMusic> serializer() {
            return AppleMusic$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public AppleMusic() {
    }

    public static final /* synthetic */ void write$Self$app_fuseRelease(AppleMusic self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (output.mo24452u0(serialDesc) || self.version != 0) {
            output.mo3433Y(0, self.version, serialDesc);
        }
        if (output.mo24452u0(serialDesc) || self.isMandatoryUpdate) {
            output.mo3462y(serialDesc, 1, self.isMandatoryUpdate);
        }
    }

    public final int getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: isMandatoryUpdate, reason: from getter */
    public final boolean getIsMandatoryUpdate() {
        return this.isMandatoryUpdate;
    }

    public /* synthetic */ AppleMusic(int i10, int i11, boolean z10, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.version = 0;
        } else {
            this.version = i11;
        }
        if ((i10 & 2) == 0) {
            this.isMandatoryUpdate = false;
        } else {
            this.isMandatoryUpdate = z10;
        }
    }
}
