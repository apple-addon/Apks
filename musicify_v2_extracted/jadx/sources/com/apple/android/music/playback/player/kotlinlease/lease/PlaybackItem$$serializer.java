package com.apple.android.music.playback.player.kotlinlease.lease;

import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import ek.d;
import fk.C;
import fk.C4958b0;
import fk.C4960c0;
import fk.C4965h;
import fk.S;
import fk.k0;
import fk.o0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p044bk.c;
import p044bk.k;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem.$serializer", "Lfk/C;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@InterfaceC2824d
public /* synthetic */ class PlaybackItem$$serializer implements C<PlaybackItem> {
    public static final PlaybackItem$$serializer INSTANCE;
    private static final e descriptor;

    static {
        PlaybackItem$$serializer playbackItem$$serializer = new PlaybackItem$$serializer();
        INSTANCE = playbackItem$$serializer;
        C4958b0 c4958b0 = new C4958b0("com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem", playbackItem$$serializer, 12);
        c4958b0.j("audioTraits", true);
        c4958b0.j(GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS, true);
        c4958b0.j("hls-key-cert-url", true);
        c4958b0.j("hls-key-server-url", true);
        c4958b0.j("hls-playlist-url", true);
        c4958b0.j("is-itunes-stream", true);
        c4958b0.j("key-server-protocol-type", true);
        c4958b0.j("key-sever-protocol-type", true);
        c4958b0.j("mp-hls-key-cert-url", true);
        c4958b0.j("mp-hls-key-server-url", true);
        c4958b0.j("mp-hls-playlist-url", true);
        c4958b0.j(ReportConcernViewModel.REQUEST_PARAM_CREDITS_SONG_ID, false);
        c4958b0.l(new PlaybackItem$$serializer$annotationImpl$kotlinx_serialization_json_JsonIgnoreUnknownKeys$0());
        descriptor = c4958b0;
    }

    private PlaybackItem$$serializer() {
    }

    @Override // fk.C
    public final c<?>[] childSerializers() {
        c[] cVarArr = PlaybackItem.$childSerializers;
        c<?> cVarB = p066ck.a.b(cVarArr[0]);
        c<?> cVarB2 = p066ck.a.b(cVarArr[1]);
        o0 o0Var = o0.f58340a;
        return new c[]{cVarB, cVarB2, p066ck.a.b(o0Var), p066ck.a.b(o0Var), p066ck.a.b(o0Var), p066ck.a.b(C4965h.f58317a), p066ck.a.b(o0Var), p066ck.a.b(o0Var), p066ck.a.b(o0Var), p066ck.a.b(o0Var), p066ck.a.b(o0Var), S.f58280a};
    }

    @Override // p044bk.b
    public final PlaybackItem deserialize(ek.c decoder) {
        c[] cVarArr;
        l.g(decoder, "decoder");
        e eVar = descriptor;
        ek.a aVarE = decoder.e(eVar);
        c[] cVarArr2 = PlaybackItem.$childSerializers;
        String str = null;
        String str2 = null;
        String str3 = null;
        List list = null;
        List list2 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        Boolean bool = null;
        long jC0 = 0;
        int i10 = 0;
        boolean z10 = true;
        String str7 = null;
        String str8 = null;
        while (z10) {
            int iV0 = aVarE.v0(eVar);
            switch (iV0) {
                case -1:
                    z10 = false;
                    continue;
                case 0:
                    cVarArr = cVarArr2;
                    list = (List) aVarE.z0(eVar, 0, cVarArr[0], list);
                    i10 |= 1;
                    break;
                case 1:
                    cVarArr = cVarArr2;
                    list2 = (List) aVarE.z0(eVar, 1, cVarArr[1], list2);
                    i10 |= 2;
                    break;
                case 2:
                    cVarArr = cVarArr2;
                    str4 = (String) aVarE.z0(eVar, 2, o0.f58340a, str4);
                    i10 |= 4;
                    break;
                case 3:
                    cVarArr = cVarArr2;
                    str5 = (String) aVarE.z0(eVar, 3, o0.f58340a, str5);
                    i10 |= 8;
                    break;
                case 4:
                    cVarArr = cVarArr2;
                    str6 = (String) aVarE.z0(eVar, 4, o0.f58340a, str6);
                    i10 |= 16;
                    break;
                case 5:
                    cVarArr = cVarArr2;
                    bool = (Boolean) aVarE.z0(eVar, 5, C4965h.f58317a, bool);
                    i10 |= 32;
                    break;
                case 6:
                    cVarArr = cVarArr2;
                    str = (String) aVarE.z0(eVar, 6, o0.f58340a, str);
                    i10 |= 64;
                    break;
                case 7:
                    cVarArr = cVarArr2;
                    str7 = (String) aVarE.z0(eVar, 7, o0.f58340a, str7);
                    i10 |= 128;
                    break;
                case 8:
                    cVarArr = cVarArr2;
                    str8 = (String) aVarE.z0(eVar, 8, o0.f58340a, str8);
                    i10 |= 256;
                    break;
                case 9:
                    cVarArr = cVarArr2;
                    str2 = (String) aVarE.z0(eVar, 9, o0.f58340a, str2);
                    i10 |= 512;
                    break;
                case 10:
                    cVarArr = cVarArr2;
                    str3 = (String) aVarE.z0(eVar, 10, o0.f58340a, str3);
                    i10 |= 1024;
                    break;
                case 11:
                    jC0 = aVarE.C0(eVar, 11);
                    i10 |= com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    continue;
                default:
                    throw new k(iV0);
            }
            cVarArr2 = cVarArr;
        }
        aVarE.c(eVar);
        return new PlaybackItem(i10, list, list2, str4, str5, str6, bool, str, str7, str8, str2, str3, jC0, (k0) null);
    }

    @Override // p044bk.j, p044bk.b
    public final e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.j
    public final void serialize(d encoder, PlaybackItem value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        e eVar = descriptor;
        ek.b bVarMo562e = encoder.mo562e(eVar);
        PlaybackItem.write$Self$SV_MediaPlayback_fuseRelease(value, bVarMo562e, eVar);
        bVarMo562e.c(eVar);
    }

    @Override // fk.C
    public /* bridge */ /* synthetic */ c[] typeParametersSerializers() {
        return C4960c0.f58308a;
    }
}
