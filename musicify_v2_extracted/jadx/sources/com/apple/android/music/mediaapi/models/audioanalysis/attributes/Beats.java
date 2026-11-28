package com.apple.android.music.mediaapi.models.audioanalysis.attributes;

import ek.b;
import fk.J;
import fk.i0;
import fk.k0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.H;
import p044bk.c;
import p044bk.h;
import p088dk.e;
import p445vi.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001d\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B;\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0002\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019¨\u0006\u001e"}, d2 = {"Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Beats;", "Ljava/io/Serializable;", "<init>", "()V", "", "seen0", "", "beatsInMilliseconds", "barsInMilliseconds", "Lfk/k0;", "serializationConstructorMarker", "(I[Ljava/lang/Integer;[Ljava/lang/Integer;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Beats;Lek/b;Ldk/e;)V", "write$Self", "[Ljava/lang/Integer;", "getBeatsInMilliseconds", "()[Ljava/lang/Integer;", "setBeatsInMilliseconds", "([Ljava/lang/Integer;)V", "getBarsInMilliseconds", "setBarsInMilliseconds", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public final class Beats implements Serializable {
    private static final c<Object>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Integer[] barsInMilliseconds;
    private Integer[] beatsInMilliseconds;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Beats$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Beats;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final c<Beats> serializer() {
            return Beats$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }
    }

    static {
        H h3 = G.f62970a;
        d dVarB = h3.b(Integer.class);
        J j10 = J.f58272a;
        $childSerializers = new c[]{new i0(dVarB, j10), new i0(h3.b(Integer.class), j10)};
    }

    public Beats() {
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(Beats self, b output, e serialDesc) {
        c<Object>[] cVarArr = $childSerializers;
        if (output.u0(serialDesc) || self.beatsInMilliseconds != null) {
            output.Z(serialDesc, 0, cVarArr[0], self.beatsInMilliseconds);
        }
        if (!output.u0(serialDesc) && self.barsInMilliseconds == null) {
            return;
        }
        output.Z(serialDesc, 1, cVarArr[1], self.barsInMilliseconds);
    }

    public final Integer[] getBarsInMilliseconds() {
        return this.barsInMilliseconds;
    }

    public final Integer[] getBeatsInMilliseconds() {
        return this.beatsInMilliseconds;
    }

    public final void setBarsInMilliseconds(Integer[] numArr) {
        this.barsInMilliseconds = numArr;
    }

    public final void setBeatsInMilliseconds(Integer[] numArr) {
        this.beatsInMilliseconds = numArr;
    }

    public /* synthetic */ Beats(int i10, Integer[] numArr, Integer[] numArr2, k0 k0Var) {
        if ((i10 & 1) == 0) {
            this.beatsInMilliseconds = null;
        } else {
            this.beatsInMilliseconds = numArr;
        }
        if ((i10 & 2) == 0) {
            this.barsInMilliseconds = null;
        } else {
            this.barsInMilliseconds = numArr2;
        }
    }
}
