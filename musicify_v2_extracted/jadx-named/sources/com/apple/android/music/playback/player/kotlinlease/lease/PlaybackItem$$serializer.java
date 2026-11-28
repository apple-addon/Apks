package com.apple.android.music.playback.player.kotlinlease.lease;

import ai.InterfaceC8527d;
import ck.C10375a;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.google.android.exoplayer2.C16311C;
import dk.InterfaceC18177e;
import fk.C18529S;
import fk.C18540b0;
import fk.C18542c0;
import fk.C18551h;
import fk.C18558k0;
import fk.C18566o0;
import fk.InterfaceC18513C;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p569bk.C10099k;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m26487d2 = {"com/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem.$serializer", "Lfk/C;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC8527d
public /* synthetic */ class PlaybackItem$$serializer implements InterfaceC18513C<PlaybackItem> {
    public static final PlaybackItem$$serializer INSTANCE;
    private static final InterfaceC18177e descriptor;

    static {
        PlaybackItem$$serializer playbackItem$$serializer = new PlaybackItem$$serializer();
        INSTANCE = playbackItem$$serializer;
        C18540b0 c18540b0 = new C18540b0("com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem", playbackItem$$serializer, 12);
        c18540b0.m24721j("audioTraits", true);
        c18540b0.m24721j(GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS, true);
        c18540b0.m24721j("hls-key-cert-url", true);
        c18540b0.m24721j("hls-key-server-url", true);
        c18540b0.m24721j("hls-playlist-url", true);
        c18540b0.m24721j("is-itunes-stream", true);
        c18540b0.m24721j("key-server-protocol-type", true);
        c18540b0.m24721j("key-sever-protocol-type", true);
        c18540b0.m24721j("mp-hls-key-cert-url", true);
        c18540b0.m24721j("mp-hls-key-server-url", true);
        c18540b0.m24721j("mp-hls-playlist-url", true);
        c18540b0.m24721j(ReportConcernViewModel.REQUEST_PARAM_CREDITS_SONG_ID, false);
        c18540b0.m24723l(new C13509xee26a301());
        descriptor = c18540b0;
    }

    private PlaybackItem$$serializer() {
    }

    @Override // fk.InterfaceC18513C
    public final InterfaceC10091c<?>[] childSerializers() {
        InterfaceC10091c[] interfaceC10091cArr = PlaybackItem.$childSerializers;
        InterfaceC10091c<?> interfaceC10091cM14870b = C10375a.m14870b(interfaceC10091cArr[0]);
        InterfaceC10091c<?> interfaceC10091cM14870b2 = C10375a.m14870b(interfaceC10091cArr[1]);
        C18566o0 c18566o0 = C18566o0.f59891a;
        return new InterfaceC10091c[]{interfaceC10091cM14870b, interfaceC10091cM14870b2, C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(C18551h.f59868a), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C18529S.f59830a};
    }

    @Override // p569bk.InterfaceC10090b
    public final PlaybackItem deserialize(InterfaceC18340c decoder) {
        InterfaceC10091c[] interfaceC10091cArr;
        C19981l.m26525g(decoder, "decoder");
        InterfaceC18177e interfaceC18177e = descriptor;
        InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
        InterfaceC10091c[] interfaceC10091cArr2 = PlaybackItem.$childSerializers;
        String str = null;
        String str2 = null;
        String str3 = null;
        List list = null;
        List list2 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        Boolean bool = null;
        long jMo1928C0 = 0;
        int i10 = 0;
        boolean z10 = true;
        String str7 = null;
        String str8 = null;
        while (z10) {
            int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(interfaceC18177e);
            switch (iMo24451v0) {
                case -1:
                    z10 = false;
                    continue;
                case 0:
                    interfaceC10091cArr = interfaceC10091cArr2;
                    list = (List) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 0, interfaceC10091cArr[0], list);
                    i10 |= 1;
                    break;
                case 1:
                    interfaceC10091cArr = interfaceC10091cArr2;
                    list2 = (List) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 1, interfaceC10091cArr[1], list2);
                    i10 |= 2;
                    break;
                case 2:
                    interfaceC10091cArr = interfaceC10091cArr2;
                    str4 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 2, C18566o0.f59891a, str4);
                    i10 |= 4;
                    break;
                case 3:
                    interfaceC10091cArr = interfaceC10091cArr2;
                    str5 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 3, C18566o0.f59891a, str5);
                    i10 |= 8;
                    break;
                case 4:
                    interfaceC10091cArr = interfaceC10091cArr2;
                    str6 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 4, C18566o0.f59891a, str6);
                    i10 |= 16;
                    break;
                case 5:
                    interfaceC10091cArr = interfaceC10091cArr2;
                    bool = (Boolean) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 5, C18551h.f59868a, bool);
                    i10 |= 32;
                    break;
                case 6:
                    interfaceC10091cArr = interfaceC10091cArr2;
                    str = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 6, C18566o0.f59891a, str);
                    i10 |= 64;
                    break;
                case 7:
                    interfaceC10091cArr = interfaceC10091cArr2;
                    str7 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 7, C18566o0.f59891a, str7);
                    i10 |= 128;
                    break;
                case 8:
                    interfaceC10091cArr = interfaceC10091cArr2;
                    str8 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 8, C18566o0.f59891a, str8);
                    i10 |= 256;
                    break;
                case 9:
                    interfaceC10091cArr = interfaceC10091cArr2;
                    str2 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 9, C18566o0.f59891a, str2);
                    i10 |= 512;
                    break;
                case 10:
                    interfaceC10091cArr = interfaceC10091cArr2;
                    str3 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 10, C18566o0.f59891a, str3);
                    i10 |= 1024;
                    break;
                case 11:
                    jMo1928C0 = interfaceC18338aMo24117e.mo1928C0(interfaceC18177e, 11);
                    i10 |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    continue;
                default:
                    throw new C10099k(iMo24451v0);
            }
            interfaceC10091cArr2 = interfaceC10091cArr;
        }
        interfaceC18338aMo24117e.mo3436c(interfaceC18177e);
        return new PlaybackItem(i10, list, list2, str4, str5, str6, bool, str, str7, str8, str2, str3, jMo1928C0, (C18558k0) null);
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return descriptor;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, PlaybackItem value) {
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        InterfaceC18177e interfaceC18177e = descriptor;
        InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
        PlaybackItem.write$Self$SV_MediaPlayback_fuseRelease(value, interfaceC18339bMo24118e, interfaceC18177e);
        interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
    }

    @Override // fk.InterfaceC18513C
    public /* bridge */ /* synthetic */ InterfaceC10091c[] typeParametersSerializers() {
        return C18542c0.f59859a;
    }
}
