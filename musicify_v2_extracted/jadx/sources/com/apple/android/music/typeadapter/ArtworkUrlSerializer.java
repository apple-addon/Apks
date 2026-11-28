package com.apple.android.music.typeadapter;

import ek.d;
import gk.B;
import gk.k;
import gk.m;
import gk.p;
import gk.w;
import gk.y;
import gk.z;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p044bk.c;
import p088dk.e;
import p088dk.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/apple/android/music/typeadapter/ArtworkUrlSerializer;", "Lbk/c;", "", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Ljava/lang/String;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/lang/String;", "FIELD_NAME_URL", "Ljava/lang/String;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ArtworkUrlSerializer implements c<String> {
    public static final String FIELD_NAME_URL = "url";
    public static final ArtworkUrlSerializer INSTANCE = new ArtworkUrlSerializer();
    private static final e descriptor = h.b("ArtworkUrl", new e[0]);

    private ArtworkUrlSerializer() {
    }

    @Override // p044bk.j, p044bk.b
    public e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.b
    public String deserialize(ek.c decoder) {
        l.g(decoder, "decoder");
        k kVar = decoder instanceof k ? (k) decoder : null;
        if (kVar == null) {
            throw new IllegalStateException("This serializer can only be used with JSON");
        }
        gk.l lVarA = kVar.A();
        if (!(lVarA instanceof w) && (lVarA instanceof y)) {
            for (Map.Entry<String, gk.l> entry : ((y) lVarA).f58943a.entrySet()) {
                String key = entry.getKey();
                gk.l value = entry.getValue();
                if ("url".equals(key) && (value instanceof B)) {
                    B b10 = (B) value;
                    if (b10.f()) {
                        return b10.d();
                    }
                }
            }
        }
        return null;
    }

    @Override // p044bk.j
    public void serialize(d encoder, String value) {
        l.g(encoder, "encoder");
        p pVar = encoder instanceof p ? (p) encoder : null;
        if (pVar == null) {
            throw new IllegalStateException("This serializer can only be used with JSON");
        }
        z zVar = new z();
        if (value != null) {
            zVar.b(m.c(value), "url");
        }
        pVar.E(zVar.a());
    }
}
