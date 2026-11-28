package com.apple.android.music.mediaapi.models.internals;

import com.apple.android.music.playback.model.GetTracksResponseConstants;
import dk.InterfaceC18177e;
import fk.C18556j0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;
import p660gk.AbstractC18817l;
import p660gk.C18809d;
import p660gk.C18830y;
import p660gk.InterfaceC18816k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/HeroSerializer;", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/Artwork;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "delegate", "Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class HeroSerializer implements InterfaceC10091c<Artwork> {
    public static final HeroSerializer INSTANCE = new HeroSerializer();
    private static final InterfaceC10091c<Artwork> delegate;
    private static final InterfaceC18177e descriptor;

    static {
        InterfaceC10091c<Artwork> interfaceC10091cSerializer = Artwork.INSTANCE.serializer();
        delegate = interfaceC10091cSerializer;
        InterfaceC18177e descriptor2 = interfaceC10091cSerializer.getDescriptor();
        C19981l.m26525g(descriptor2, "<this>");
        if (!descriptor2.mo24195b()) {
            descriptor2 = new C18556j0(descriptor2);
        }
        descriptor = descriptor2;
    }

    private HeroSerializer() {
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public InterfaceC18177e getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p569bk.InterfaceC10090b
    public Artwork deserialize(InterfaceC18340c decoder) {
        AbstractC18817l abstractC18817l;
        AbstractC18817l abstractC18817l2;
        C19981l.m26525g(decoder, "decoder");
        InterfaceC18816k interfaceC18816k = decoder instanceof InterfaceC18816k ? (InterfaceC18816k) decoder : null;
        if (interfaceC18816k != null) {
            AbstractC18817l abstractC18817lMo25057A = interfaceC18816k.mo25057A();
            if (abstractC18817lMo25057A instanceof C18830y) {
                if (((Map) abstractC18817lMo25057A).containsKey("url")) {
                    return (Artwork) interfaceC18816k.mo25058g().m25050a(delegate, abstractC18817lMo25057A);
                }
            } else if (abstractC18817lMo25057A instanceof C18809d) {
                for (AbstractC18817l abstractC18817l3 : ((C18809d) abstractC18817lMo25057A).f60463a) {
                    if ((abstractC18817l3 instanceof C18830y) && (abstractC18817l = (AbstractC18817l) ((C18830y) abstractC18817l3).get(GetTracksResponseConstants.RESPONSE_KEY_CONTENT)) != null && (abstractC18817l instanceof C18809d)) {
                        for (AbstractC18817l abstractC18817l4 : ((C18809d) abstractC18817l).f60463a) {
                            if ((abstractC18817l4 instanceof C18830y) && (abstractC18817l2 = (AbstractC18817l) ((C18830y) abstractC18817l4).get("artwork")) != null && (abstractC18817l2 instanceof C18830y)) {
                                return (Artwork) interfaceC18816k.mo25058g().m25050a(delegate, abstractC18817l2);
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    @Override // p569bk.InterfaceC10098j
    public void serialize(InterfaceC18341d encoder, Artwork value) {
        C19981l.m26525g(encoder, "encoder");
        if (value == null) {
            encoder.mo24116b0();
        } else {
            delegate.serialize(encoder, value);
        }
    }
}
