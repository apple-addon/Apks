package com.apple.android.music.utils;

import com.apple.android.music.model.BaseResponse;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import fk.C4958b0;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import p020ai.InterfaceC2824d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0002\u001a\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B1\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0002\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0015\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/apple/android/music/utils/StoreLoc;", "Lcom/apple/android/music/model/BaseResponse;", "<init>", "()V", "", "seen0", "", "", "loc", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/util/Map;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$app_fuseRelease", "(Lcom/apple/android/music/utils/StoreLoc;Lek/b;Ldk/e;)V", "write$Self", "key", "getValueByKey", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/util/Map;", "Companion", "b", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class StoreLoc extends BaseResponse {
    private static final p044bk.c<Object>[] $childSerializers;
    public final Map<String, String> loc;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC2824d
    public /* synthetic */ class a implements fk.C<StoreLoc> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f51185a;
        private static final p088dk.e descriptor;

        static {
            a aVar = new a();
            f51185a = aVar;
            C4958b0 c4958b0 = new C4958b0("com.apple.android.music.utils.StoreLoc", aVar, 1);
            c4958b0.j("loc", true);
            descriptor = c4958b0;
        }

        @Override // fk.C
        public final p044bk.c<?>[] childSerializers() {
            return new p044bk.c[]{p066ck.a.b(StoreLoc.$childSerializers[0])};
        }

        @Override // p044bk.b
        public final Object deserialize(ek.c decoder) {
            kotlin.jvm.internal.l.g(decoder, "decoder");
            p088dk.e eVar = descriptor;
            ek.a aVarE = decoder.e(eVar);
            p044bk.c[] cVarArr = StoreLoc.$childSerializers;
            fk.k0 k0Var = null;
            boolean z10 = true;
            int i10 = 0;
            Map map = null;
            while (z10) {
                int iV0 = aVarE.v0(eVar);
                if (iV0 == -1) {
                    z10 = false;
                } else {
                    if (iV0 != 0) {
                        throw new p044bk.k(iV0);
                    }
                    map = (Map) aVarE.z0(eVar, 0, cVarArr[0], map);
                    i10 = 1;
                }
            }
            aVarE.c(eVar);
            return new StoreLoc(i10, map, k0Var);
        }

        @Override // p044bk.j, p044bk.b
        public final p088dk.e getDescriptor() {
            return descriptor;
        }

        @Override // p044bk.j
        public final void serialize(ek.d encoder, Object obj) {
            StoreLoc value = (StoreLoc) obj;
            kotlin.jvm.internal.l.g(encoder, "encoder");
            kotlin.jvm.internal.l.g(value, "value");
            p088dk.e eVar = descriptor;
            ek.b bVarMo562e = encoder.mo562e(eVar);
            StoreLoc.write$Self$app_fuseRelease(value, bVarMo562e, eVar);
            bVarMo562e.c(eVar);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.StoreLoc$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MusicApp */
    public static final class Companion {
        public static boolean a(StoreLoc storeLoc, String key) {
            Map<String, String> map;
            Set<String> setKeySet;
            kotlin.jvm.internal.l.g(key, "key");
            return (storeLoc == null || (map = storeLoc.loc) == null || (setKeySet = map.keySet()) == null || !setKeySet.contains(key)) ? false : true;
        }

        public final p044bk.c<StoreLoc> serializer() {
            return a.f51185a;
        }
    }

    static {
        fk.o0 o0Var = fk.o0.f58340a;
        $childSerializers = new p044bk.c[]{new fk.L(o0Var, o0Var)};
    }

    public /* synthetic */ StoreLoc(int i10, Map map, fk.k0 k0Var) {
        if ((i10 & 1) == 0) {
            this.loc = null;
        } else {
            this.loc = map;
        }
    }

    public static final boolean hasValue(StoreLoc storeLoc, String str) {
        INSTANCE.getClass();
        return Companion.a(storeLoc, str);
    }

    public static final /* synthetic */ void write$Self$app_fuseRelease(StoreLoc self, ek.b output, p088dk.e serialDesc) {
        p044bk.c<Object>[] cVarArr = $childSerializers;
        if (!output.u0(serialDesc) && self.loc == null) {
            return;
        }
        output.Z(serialDesc, 0, cVarArr[0], self.loc);
    }

    public final String getValueByKey(String key) {
        kotlin.jvm.internal.l.g(key, "key");
        Map<String, String> map = this.loc;
        kotlin.jvm.internal.l.d(map);
        if (map.containsKey(key)) {
            return this.loc.get(key);
        }
        return null;
    }

    public StoreLoc() {
    }
}
