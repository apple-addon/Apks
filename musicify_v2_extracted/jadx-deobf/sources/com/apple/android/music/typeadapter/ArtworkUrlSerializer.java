package com.apple.android.music.typeadapter;

import dk.C18180h;
import dk.InterfaceC18177e;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;
import p660gk.AbstractC18803B;
import p660gk.AbstractC18817l;
import p660gk.C18818m;
import p660gk.C18828w;
import p660gk.C18830y;
import p660gk.C18831z;
import p660gk.InterfaceC18816k;
import p660gk.InterfaceC18821p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/android/music/typeadapter/ArtworkUrlSerializer;", "Lbk/c;", "", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Ljava/lang/String;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/lang/String;", "FIELD_NAME_URL", "Ljava/lang/String;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ArtworkUrlSerializer implements InterfaceC10091c<String> {
    public static final String FIELD_NAME_URL = "url";
    public static final ArtworkUrlSerializer INSTANCE = new ArtworkUrlSerializer();
    private static final InterfaceC18177e descriptor = C18180h.m24205b("ArtworkUrl", new InterfaceC18177e[0]);

    private ArtworkUrlSerializer() {
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public InterfaceC18177e getDescriptor() {
        return descriptor;
    }

    @Override // p569bk.InterfaceC10090b
    public String deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        InterfaceC18816k interfaceC18816k = decoder instanceof InterfaceC18816k ? (InterfaceC18816k) decoder : null;
        if (interfaceC18816k == null) {
            throw new IllegalStateException("This serializer can only be used with JSON");
        }
        AbstractC18817l abstractC18817lMo25057A = interfaceC18816k.mo25057A();
        if (!(abstractC18817lMo25057A instanceof C18828w) && (abstractC18817lMo25057A instanceof C18830y)) {
            for (Map.Entry<String, AbstractC18817l> entry : ((C18830y) abstractC18817lMo25057A).f60503a.entrySet()) {
                String key = entry.getKey();
                AbstractC18817l value = entry.getValue();
                if ("url".equals(key) && (value instanceof AbstractC18803B)) {
                    AbstractC18803B abstractC18803B = (AbstractC18803B) value;
                    if (abstractC18803B.mo25049f()) {
                        return abstractC18803B.mo25048d();
                    }
                }
            }
        }
        return null;
    }

    @Override // p569bk.InterfaceC10098j
    public void serialize(InterfaceC18341d encoder, String value) {
        C19981l.m26525g(encoder, "encoder");
        InterfaceC18821p interfaceC18821p = encoder instanceof InterfaceC18821p ? (InterfaceC18821p) encoder : null;
        if (interfaceC18821p == null) {
            throw new IllegalStateException("This serializer can only be used with JSON");
        }
        C18831z c18831z = new C18831z();
        if (value != null) {
            c18831z.m25080b(C18818m.m25061c(value), "url");
        }
        interfaceC18821p.mo25075E(c18831z.m25079a());
    }
}
