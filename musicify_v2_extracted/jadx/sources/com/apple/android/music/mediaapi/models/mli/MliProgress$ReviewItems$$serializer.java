package com.apple.android.music.mediaapi.models.mli;

import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.profiles.BaseProfileEpoxyController;
import ek.a;
import ek.b;
import ek.d;
import fk.C;
import fk.C4958b0;
import fk.C4960c0;
import fk.J;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p044bk.c;
import p044bk.k;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/mediaapi/models/mli/MliProgress.ReviewItems.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@InterfaceC2824d
public /* synthetic */ class MliProgress$ReviewItems$$serializer implements C<MliProgress.ReviewItems> {
    public static final MliProgress$ReviewItems$$serializer INSTANCE;
    private static final e descriptor;

    static {
        MliProgress$ReviewItems$$serializer mliProgress$ReviewItems$$serializer = new MliProgress$ReviewItems$$serializer();
        INSTANCE = mliProgress$ReviewItems$$serializer;
        C4958b0 c4958b0 = new C4958b0("com.apple.android.music.mediaapi.models.mli.MliProgress.ReviewItems", mliProgress$ReviewItems$$serializer, 3);
        c4958b0.j(Relationship.ALBUMS_RELATIONSHIP_KEY, true);
        c4958b0.j("songs", true);
        c4958b0.j(BaseProfileEpoxyController.MUSIC_VIDEOS, true);
        descriptor = c4958b0;
    }

    private MliProgress$ReviewItems$$serializer() {
    }

    @Override // fk.C
    public final c<?>[] childSerializers() {
        J j10 = J.f58272a;
        return new c[]{j10, j10, j10};
    }

    @Override // p044bk.b
    public final MliProgress.ReviewItems deserialize(ek.c decoder) {
        l.g(decoder, "decoder");
        e eVar = descriptor;
        a aVarE = decoder.e(eVar);
        boolean z10 = true;
        int i10 = 0;
        int iC = 0;
        int iC2 = 0;
        int iC3 = 0;
        while (z10) {
            int iV0 = aVarE.v0(eVar);
            if (iV0 == -1) {
                z10 = false;
            } else if (iV0 == 0) {
                iC = aVarE.C(eVar, 0);
                i10 |= 1;
            } else if (iV0 == 1) {
                iC2 = aVarE.C(eVar, 1);
                i10 |= 2;
            } else {
                if (iV0 != 2) {
                    throw new k(iV0);
                }
                iC3 = aVarE.C(eVar, 2);
                i10 |= 4;
            }
        }
        aVarE.c(eVar);
        return new MliProgress.ReviewItems(i10, iC, iC2, iC3, null);
    }

    @Override // p044bk.j, p044bk.b
    public final e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.j
    public final void serialize(d encoder, MliProgress.ReviewItems value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        e eVar = descriptor;
        b bVarMo562e = encoder.mo562e(eVar);
        MliProgress.ReviewItems.write$Self$SV_MediaApi_release(value, bVarMo562e, eVar);
        bVarMo562e.c(eVar);
    }

    @Override // fk.C
    public /* bridge */ /* synthetic */ c[] typeParametersSerializers() {
        return C4960c0.f58308a;
    }
}
