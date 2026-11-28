package com.apple.android.music.mediaapi.models.internals;

import E1.M;
import Gj.A;
import ek.d;
import fk.o0;
import gk.k;
import gk.m;
import gk.p;
import gk.y;
import gk.z;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p042bi.n;
import p044bk.c;
import p088dk.a;
import p088dk.e;
import p088dk.f;
import p088dk.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/AssetUrlsMapSerializer;", "Lbk/c;", "", "Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;", "", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Ljava/util/Map;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/util/Map;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AssetUrlsMapSerializer implements c<Map<AssetTokenFlavor, ? extends String>> {
    public static final AssetUrlsMapSerializer INSTANCE = new AssetUrlsMapSerializer();
    private static final e descriptor;

    static {
        e[] eVarArr = new e[0];
        if (A.Q("AssetUrlsMap")) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        a aVar = new a("AssetUrlsMap");
        descriptor$lambda$0(aVar);
        descriptor = new f("AssetUrlsMap", j.a.f56976a, aVar.f56942c.size(), n.m0(eVarArr), aVar);
    }

    private AssetUrlsMapSerializer() {
    }

    private static final Unit descriptor$lambda$0(a buildClassSerialDescriptor) {
        l.g(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
        buildClassSerialDescriptor.a("urls", p066ck.a.a(o0.f58340a).f58274c, (12 & 8) == 0);
        return Unit.f62964a;
    }

    @Override // p044bk.j, p044bk.b
    public e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.b
    public Map<AssetTokenFlavor, String> deserialize(ek.c decoder) {
        l.g(decoder, "decoder");
        k kVar = decoder instanceof k ? (k) decoder : null;
        if (kVar == null) {
            throw new IllegalStateException("Can only be used with JSON");
        }
        y yVarK = m.k(kVar.A());
        p064ci.c cVar = new p064ci.c();
        for (Map.Entry<String, gk.l> entry : yVarK.f58943a.entrySet()) {
            String key = entry.getKey();
            gk.l value = entry.getValue();
            m.l(value);
            cVar.put(AssetTokenFlavorKt.stringToFlavor(key), m.l(value).d());
        }
        return cVar.b();
    }

    @Override // p044bk.j
    public void serialize(d encoder, Map<AssetTokenFlavor, String> value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        p pVar = encoder instanceof p ? (p) encoder : null;
        if (pVar == null) {
            throw new IllegalStateException("Can only be used with JSON");
        }
        z zVar = new z();
        for (Map.Entry<AssetTokenFlavor, String> entry : value.entrySet()) {
            M.q(zVar, AssetTokenFlavorKt.flavorToString(entry.getKey()), entry.getValue());
        }
        pVar.E(zVar.a());
    }
}
