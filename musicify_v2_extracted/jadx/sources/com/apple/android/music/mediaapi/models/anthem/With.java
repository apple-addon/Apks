package com.apple.android.music.mediaapi.models.anthem;

import ek.b;
import fk.k0;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import p044bk.c;
import p044bk.h;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0002\u001a\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B%\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0002\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/With;", "", "<init>", "()V", "", "seen0", "Lcom/apple/android/music/mediaapi/models/anthem/SuggestedEdits;", "suggestedEdits", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/mediaapi/models/anthem/SuggestedEdits;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/anthem/With;Lek/b;Ldk/e;)V", "write$Self", "Lcom/apple/android/music/mediaapi/models/anthem/SuggestedEdits;", "getSuggestedEdits", "()Lcom/apple/android/music/mediaapi/models/anthem/SuggestedEdits;", "setSuggestedEdits", "(Lcom/apple/android/music/mediaapi/models/anthem/SuggestedEdits;)V", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public final class With {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private SuggestedEdits suggestedEdits;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/With$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/anthem/With;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final c<With> serializer() {
            return With$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }
    }

    public With() {
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(With self, b output, e serialDesc) {
        if (!output.u0(serialDesc) && self.suggestedEdits == null) {
            return;
        }
        output.Z(serialDesc, 0, SuggestedEdits$$serializer.INSTANCE, self.suggestedEdits);
    }

    public final SuggestedEdits getSuggestedEdits() {
        return this.suggestedEdits;
    }

    public final void setSuggestedEdits(SuggestedEdits suggestedEdits) {
        this.suggestedEdits = suggestedEdits;
    }

    public /* synthetic */ With(int i10, SuggestedEdits suggestedEdits, k0 k0Var) {
        if ((i10 & 1) == 0) {
            this.suggestedEdits = null;
        } else {
            this.suggestedEdits = suggestedEdits;
        }
    }
}
