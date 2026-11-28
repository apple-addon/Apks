package com.apple.android.music.mediaapi.models.internals;

import bi.C10075n;
import ci.C10360c;
import ck.C10375a;
import dk.AbstractC18182j;
import dk.C18173a;
import dk.C18178f;
import dk.InterfaceC18177e;
import fk.C18566o0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p149Gj.C1708A;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;
import p660gk.AbstractC18817l;
import p660gk.C18818m;
import p660gk.C18830y;
import p660gk.C18831z;
import p660gk.InterfaceC18816k;
import p660gk.InterfaceC18821p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/AssetUrlsMapSerializer;", "Lbk/c;", "", "Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;", "", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Ljava/util/Map;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/util/Map;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AssetUrlsMapSerializer implements InterfaceC10091c<Map<AssetTokenFlavor, ? extends String>> {
    public static final AssetUrlsMapSerializer INSTANCE = new AssetUrlsMapSerializer();
    private static final InterfaceC18177e descriptor;

    static {
        InterfaceC18177e[] interfaceC18177eArr = new InterfaceC18177e[0];
        if (C1708A.m2860Q("AssetUrlsMap")) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        C18173a c18173a = new C18173a("AssetUrlsMap");
        descriptor$lambda$0(c18173a);
        descriptor = new C18178f("AssetUrlsMap", AbstractC18182j.a.f58488a, c18173a.f58453c.size(), C10075n.m14379m0(interfaceC18177eArr), c18173a);
    }

    private AssetUrlsMapSerializer() {
    }

    private static final Unit descriptor$lambda$0(C18173a buildClassSerialDescriptor) {
        C19981l.m26525g(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
        buildClassSerialDescriptor.m24194a("urls", C10375a.m14869a(C18566o0.f59891a).f59824c, (12 & 8) == 0);
        return Unit.f64582a;
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public InterfaceC18177e getDescriptor() {
        return descriptor;
    }

    @Override // p569bk.InterfaceC10090b
    public Map<AssetTokenFlavor, String> deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        InterfaceC18816k interfaceC18816k = decoder instanceof InterfaceC18816k ? (InterfaceC18816k) decoder : null;
        if (interfaceC18816k == null) {
            throw new IllegalStateException("Can only be used with JSON");
        }
        C18830y c18830yM25069k = C18818m.m25069k(interfaceC18816k.mo25057A());
        C10360c c10360c = new C10360c();
        for (Map.Entry<String, AbstractC18817l> entry : c18830yM25069k.f60503a.entrySet()) {
            String key = entry.getKey();
            AbstractC18817l value = entry.getValue();
            C18818m.m25070l(value);
            c10360c.put(AssetTokenFlavorKt.stringToFlavor(key), C18818m.m25070l(value).mo25048d());
        }
        return c10360c.m14842b();
    }

    @Override // p569bk.InterfaceC10098j
    public void serialize(InterfaceC18341d encoder, Map<AssetTokenFlavor, String> value) {
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        InterfaceC18821p interfaceC18821p = encoder instanceof InterfaceC18821p ? (InterfaceC18821p) encoder : null;
        if (interfaceC18821p == null) {
            throw new IllegalStateException("Can only be used with JSON");
        }
        C18831z c18831z = new C18831z();
        for (Map.Entry<AssetTokenFlavor, String> entry : value.entrySet()) {
            C0953M.m1676q(c18831z, AssetTokenFlavorKt.flavorToString(entry.getKey()), entry.getValue());
        }
        interfaceC18821p.mo25075E(c18831z.m25079a());
    }
}
