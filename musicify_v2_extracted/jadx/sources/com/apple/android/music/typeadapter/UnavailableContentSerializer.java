package com.apple.android.music.typeadapter;

import ek.d;
import gk.B;
import gk.k;
import gk.m;
import gk.p;
import gk.w;
import gk.y;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p042bi.x;
import p044bk.c;
import p088dk.e;
import p088dk.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0011\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/apple/android/music/typeadapter/UnavailableContentSerializer;", "Lbk/c;", "", "", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Ljava/util/List;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/util/List;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UnavailableContentSerializer implements c<List<? extends String>> {
    public static final UnavailableContentSerializer INSTANCE = new UnavailableContentSerializer();
    private static final e descriptor = h.b("UnavailableContent", new e[0]);

    private UnavailableContentSerializer() {
    }

    @Override // p044bk.j, p044bk.b
    public e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.b
    public List<String> deserialize(ek.c decoder) {
        Integer numI;
        l.g(decoder, "decoder");
        k kVar = decoder instanceof k ? (k) decoder : null;
        if (kVar == null) {
            throw new IllegalStateException("This serializer can only be used with JSON");
        }
        gk.l lVarA = kVar.A();
        boolean z10 = lVarA instanceof w;
        x xVar = x.f36258a;
        if (z10 || !(lVarA instanceof y)) {
            return xVar;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, gk.l> entry : ((y) lVarA).f58943a.entrySet()) {
            String key = entry.getKey();
            gk.l value = entry.getValue();
            if ((value instanceof B) && (numI = m.i((B) value)) != null && numI.intValue() == 1) {
                arrayList.add(key);
            }
        }
        return arrayList;
    }

    @Override // p044bk.j
    public void serialize(d encoder, List<String> value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        p pVar = encoder instanceof p ? (p) encoder : null;
        if (pVar == null) {
            throw new IllegalStateException("This serializer can only be used with JSON");
        }
        pVar.E(new y(p042bi.y.f36259a));
    }
}
