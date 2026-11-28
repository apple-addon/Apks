package com.apple.android.music.data.update;

import com.apple.android.music.model.BaseResponse;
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
@Metadata(m26486d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00172\u00020\u00012\u00020\u0002:\u0002\u0018\u0017B\u0007¢\u0006\u0004\b\u0003\u0010\u0004B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0003\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u0012\u0004\b\u0016\u0010\u0004¨\u0006\u0019"}, m26487d2 = {"Lcom/apple/android/music/data/update/SoftwareUpdates;", "Lcom/apple/android/music/model/BaseResponse;", "Ljava/io/Serializable;", "<init>", "()V", "", "seen0", "Lcom/apple/android/music/data/update/AppleApps;", "appleApps", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/data/update/AppleApps;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$app_fuseRelease", "(Lcom/apple/android/music/data/update/SoftwareUpdates;Lek/b;Ldk/e;)V", "write$Self", "Lcom/apple/android/music/data/update/AppleApps;", "getAppleApps$annotations", "Companion", "$serializer", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class SoftwareUpdates extends BaseResponse implements Serializable {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public final AppleApps appleApps;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/data/update/SoftwareUpdates$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/data/update/SoftwareUpdates;", "serializer", "()Lbk/c;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<SoftwareUpdates> serializer() {
            return SoftwareUpdates$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public /* synthetic */ SoftwareUpdates(int i10, AppleApps appleApps, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.appleApps = null;
        } else {
            this.appleApps = appleApps;
        }
    }

    public static final /* synthetic */ void write$Self$app_fuseRelease(SoftwareUpdates self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (!output.mo24452u0(serialDesc) && self.appleApps == null) {
            return;
        }
        output.mo3434Z(serialDesc, 0, AppleApps$$serializer.INSTANCE, self.appleApps);
    }

    public SoftwareUpdates() {
    }

    public static /* synthetic */ void getAppleApps$annotations() {
    }
}
