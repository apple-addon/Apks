package com.apple.android.music.data.update;

import ek.b;
import fk.k0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import p044bk.c;
import p044bk.h;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0002\u0017\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B%\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0002\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u0012\u0004\b\u0015\u0010\u0003¨\u0006\u0018"}, d2 = {"Lcom/apple/android/music/data/update/AppleApps;", "Ljava/io/Serializable;", "<init>", "()V", "", "seen0", "Lcom/apple/android/music/data/update/AppleMusic;", "appleMusic", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/data/update/AppleMusic;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$app_fuseRelease", "(Lcom/apple/android/music/data/update/AppleApps;Lek/b;Ldk/e;)V", "write$Self", "Lcom/apple/android/music/data/update/AppleMusic;", "getAppleMusic$annotations", "Companion", "$serializer", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public final class AppleApps implements Serializable {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public final AppleMusic appleMusic;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/data/update/AppleApps$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/data/update/AppleApps;", "serializer", "()Lbk/c;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final c<AppleApps> serializer() {
            return AppleApps$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }
    }

    public AppleApps() {
    }

    public static final /* synthetic */ void write$Self$app_fuseRelease(AppleApps self, b output, e serialDesc) {
        if (!output.u0(serialDesc) && self.appleMusic == null) {
            return;
        }
        output.Z(serialDesc, 0, AppleMusic$$serializer.INSTANCE, self.appleMusic);
    }

    public /* synthetic */ AppleApps(int i10, AppleMusic appleMusic, k0 k0Var) {
        if ((i10 & 1) == 0) {
            this.appleMusic = null;
        } else {
            this.appleMusic = appleMusic;
        }
    }

    public static /* synthetic */ void getAppleMusic$annotations() {
    }
}
