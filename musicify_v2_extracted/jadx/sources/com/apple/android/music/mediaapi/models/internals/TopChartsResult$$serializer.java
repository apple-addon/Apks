package com.apple.android.music.mediaapi.models.internals;

import com.apple.android.music.profiles.BaseProfileEpoxyController;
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
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/mediaapi/models/internals/TopChartsResult.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@InterfaceC2824d
public /* synthetic */ class TopChartsResult$$serializer implements C<TopChartsResult> {
    public static final TopChartsResult$$serializer INSTANCE;
    private static final e descriptor;

    static {
        TopChartsResult$$serializer topChartsResult$$serializer = new TopChartsResult$$serializer();
        INSTANCE = topChartsResult$$serializer;
        C4958b0 c4958b0 = new C4958b0("com.apple.android.music.mediaapi.models.internals.TopChartsResult", topChartsResult$$serializer, 6);
        c4958b0.j("songs", true);
        c4958b0.j("playlists", true);
        c4958b0.j(Relationship.ALBUMS_RELATIONSHIP_KEY, true);
        c4958b0.j(BaseProfileEpoxyController.MUSIC_VIDEOS, true);
        c4958b0.j("cityCharts", true);
        c4958b0.j("dailyGlobalTopCharts", true);
        descriptor = c4958b0;
    }

    private TopChartsResult$$serializer() {
    }

    @Override // fk.C
    public final c<?>[] childSerializers() {
        c[] cVarArr = TopChartsResult.$childSerializers;
        return new c[]{a.b(cVarArr[0]), a.b(cVarArr[1]), a.b(cVarArr[2]), a.b(cVarArr[3]), a.b(cVarArr[4]), a.b(cVarArr[5])};
    }

    @Override // p044bk.b
    public final TopChartsResult deserialize(ek.c decoder) {
        l.g(decoder, "decoder");
        e eVar = descriptor;
        ek.a aVarE = decoder.e(eVar);
        c[] cVarArr = TopChartsResult.$childSerializers;
        int i10 = 0;
        TopChartsEntity[] topChartsEntityArr = null;
        TopChartsEntity[] topChartsEntityArr2 = null;
        TopChartsEntity[] topChartsEntityArr3 = null;
        TopChartsEntity[] topChartsEntityArr4 = null;
        TopChartsEntity[] topChartsEntityArr5 = null;
        TopChartsEntity[] topChartsEntityArr6 = null;
        boolean z10 = true;
        while (z10) {
            int iV0 = aVarE.v0(eVar);
            switch (iV0) {
                case -1:
                    z10 = false;
                    break;
                case 0:
                    topChartsEntityArr = (TopChartsEntity[]) aVarE.z0(eVar, 0, cVarArr[0], topChartsEntityArr);
                    i10 |= 1;
                    break;
                case 1:
                    topChartsEntityArr2 = (TopChartsEntity[]) aVarE.z0(eVar, 1, cVarArr[1], topChartsEntityArr2);
                    i10 |= 2;
                    break;
                case 2:
                    topChartsEntityArr3 = (TopChartsEntity[]) aVarE.z0(eVar, 2, cVarArr[2], topChartsEntityArr3);
                    i10 |= 4;
                    break;
                case 3:
                    topChartsEntityArr4 = (TopChartsEntity[]) aVarE.z0(eVar, 3, cVarArr[3], topChartsEntityArr4);
                    i10 |= 8;
                    break;
                case 4:
                    topChartsEntityArr5 = (TopChartsEntity[]) aVarE.z0(eVar, 4, cVarArr[4], topChartsEntityArr5);
                    i10 |= 16;
                    break;
                case 5:
                    topChartsEntityArr6 = (TopChartsEntity[]) aVarE.z0(eVar, 5, cVarArr[5], topChartsEntityArr6);
                    i10 |= 32;
                    break;
                default:
                    throw new k(iV0);
            }
        }
        aVarE.c(eVar);
        return new TopChartsResult(i10, topChartsEntityArr, topChartsEntityArr2, topChartsEntityArr3, topChartsEntityArr4, topChartsEntityArr5, topChartsEntityArr6, null);
    }

    @Override // p044bk.j, p044bk.b
    public final e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.j
    public final void serialize(d encoder, TopChartsResult value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        e eVar = descriptor;
        b bVarMo562e = encoder.mo562e(eVar);
        TopChartsResult.write$Self$SV_MediaApi_release(value, bVarMo562e, eVar);
        bVarMo562e.c(eVar);
    }

    @Override // fk.C
    public /* bridge */ /* synthetic */ c[] typeParametersSerializers() {
        return C4960c0.f58308a;
    }
}
