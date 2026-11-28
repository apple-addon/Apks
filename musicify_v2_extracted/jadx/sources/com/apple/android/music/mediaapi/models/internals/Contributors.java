package com.apple.android.music.mediaapi.models.internals;

import ek.b;
import fk.i0;
import fk.k0;
import fk.o0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.G;
import p044bk.c;
import p044bk.h;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001c\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B+\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0002\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R0\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\b\u0010\u0015\u0012\u0004\b\u001a\u0010\u0003\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Contributors;", "Ljava/io/Serializable;", "<init>", "()V", "", "seen0", "", "", "socialProfiles", "Lfk/k0;", "serializationConstructorMarker", "(I[Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/Contributors;Lek/b;Ldk/e;)V", "write$Self", "[Ljava/lang/String;", "getSocialProfiles", "()[Ljava/lang/String;", "setSocialProfiles", "([Ljava/lang/String;)V", "getSocialProfiles$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public final class Contributors implements Serializable {
    private String[] socialProfiles;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final c<Object>[] $childSerializers = {new i0(G.f62970a.b(String.class), o0.f58340a)};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Contributors$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/Contributors;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final c<Contributors> serializer() {
            return Contributors$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }
    }

    public Contributors() {
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(Contributors self, b output, e serialDesc) {
        c<Object>[] cVarArr = $childSerializers;
        if (!output.u0(serialDesc) && self.socialProfiles == null) {
            return;
        }
        output.Z(serialDesc, 0, cVarArr[0], self.socialProfiles);
    }

    public final String[] getSocialProfiles() {
        return this.socialProfiles;
    }

    public final void setSocialProfiles(String[] strArr) {
        this.socialProfiles = strArr;
    }

    public /* synthetic */ Contributors(int i10, String[] strArr, k0 k0Var) {
        if ((i10 & 1) == 0) {
            this.socialProfiles = null;
        } else {
            this.socialProfiles = strArr;
        }
    }

    public static /* synthetic */ void getSocialProfiles$annotations() {
    }
}
