package com.apple.android.music.mediaapi.models;

import com.apple.android.music.mediaapi.models.internals.Relationship;
import ek.b;
import ek.d;
import fk.C;
import fk.C4958b0;
import fk.C4960c0;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p044bk.c;
import p044bk.k;
import p066ck.a;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/mediaapi/models/AutoPlay.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/AutoPlay;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/AutoPlay;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/AutoPlay;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@InterfaceC2824d
public /* synthetic */ class AutoPlay$$serializer implements C<AutoPlay> {
    public static final AutoPlay$$serializer INSTANCE;
    private static final e descriptor;

    static {
        AutoPlay$$serializer autoPlay$$serializer = new AutoPlay$$serializer();
        INSTANCE = autoPlay$$serializer;
        C4958b0 c4958b0 = new C4958b0("com.apple.android.music.mediaapi.models.AutoPlay", autoPlay$$serializer, 2);
        c4958b0.j("tracks", true);
        c4958b0.j(Relationship.STATION_RELATIONSHIP_KEY, true);
        descriptor = c4958b0;
    }

    private AutoPlay$$serializer() {
    }

    @Override // fk.C
    public final c<?>[] childSerializers() {
        c[] cVarArr = AutoPlay.$childSerializers;
        return new c[]{a.b(cVarArr[0]), a.b(cVarArr[1])};
    }

    @Override // p044bk.b
    public final AutoPlay deserialize(ek.c decoder) {
        l.g(decoder, "decoder");
        e eVar = descriptor;
        ek.a aVarE = decoder.e(eVar);
        c[] cVarArr = AutoPlay.$childSerializers;
        boolean z10 = true;
        int i10 = 0;
        MediaEntity[] mediaEntityArr = null;
        MediaEntity mediaEntity = null;
        while (z10) {
            int iV0 = aVarE.v0(eVar);
            if (iV0 == -1) {
                z10 = false;
            } else if (iV0 == 0) {
                mediaEntityArr = (MediaEntity[]) aVarE.z0(eVar, 0, cVarArr[0], mediaEntityArr);
                i10 |= 1;
            } else {
                if (iV0 != 1) {
                    throw new k(iV0);
                }
                mediaEntity = (MediaEntity) aVarE.z0(eVar, 1, cVarArr[1], mediaEntity);
                i10 |= 2;
            }
        }
        aVarE.c(eVar);
        return new AutoPlay(i10, mediaEntityArr, mediaEntity, null);
    }

    @Override // p044bk.j, p044bk.b
    public final e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.j
    public final void serialize(d encoder, AutoPlay value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        e eVar = descriptor;
        b bVarMo562e = encoder.mo562e(eVar);
        AutoPlay.write$Self$SV_MediaApi_release(value, bVarMo562e, eVar);
        bVarMo562e.c(eVar);
    }

    @Override // fk.C
    public /* bridge */ /* synthetic */ c[] typeParametersSerializers() {
        return C4960c0.f58308a;
    }
}
