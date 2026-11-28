package com.apple.android.music.utils;

import ai.InterfaceC8527d;
import ck.C10375a;
import com.apple.android.music.model.BaseResponse;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import dk.InterfaceC18177e;
import fk.C18523L;
import fk.C18540b0;
import fk.C18558k0;
import fk.C18566o0;
import fk.InterfaceC18513C;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p569bk.C10099k;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0002\u001a\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B1\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0002\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0015\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0018¨\u0006\u001c"}, m26487d2 = {"Lcom/apple/android/music/utils/StoreLoc;", "Lcom/apple/android/music/model/BaseResponse;", "<init>", "()V", "", "seen0", "", "", "loc", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/util/Map;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$app_fuseRelease", "(Lcom/apple/android/music/utils/StoreLoc;Lek/b;Ldk/e;)V", "write$Self", "key", "getValueByKey", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/util/Map;", "Companion", "b", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class StoreLoc extends BaseResponse {
    private static final InterfaceC10091c<Object>[] $childSerializers;
    public final Map<String, String> loc;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.apple.android.music.utils.StoreLoc$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC8527d
    public /* synthetic */ class C15524a implements InterfaceC18513C<StoreLoc> {

        /* JADX INFO: renamed from: a */
        public static final C15524a f52566a;
        private static final InterfaceC18177e descriptor;

        static {
            C15524a c15524a = new C15524a();
            f52566a = c15524a;
            C18540b0 c18540b0 = new C18540b0("com.apple.android.music.utils.StoreLoc", c15524a, 1);
            c18540b0.m24721j("loc", true);
            descriptor = c18540b0;
        }

        @Override // fk.InterfaceC18513C
        public final InterfaceC10091c<?>[] childSerializers() {
            return new InterfaceC10091c[]{C10375a.m14870b(StoreLoc.$childSerializers[0])};
        }

        @Override // p569bk.InterfaceC10090b
        public final Object deserialize(InterfaceC18340c decoder) {
            C19981l.m26525g(decoder, "decoder");
            InterfaceC18177e interfaceC18177e = descriptor;
            InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
            InterfaceC10091c[] interfaceC10091cArr = StoreLoc.$childSerializers;
            C18558k0 c18558k0 = null;
            boolean z10 = true;
            int i10 = 0;
            Map map = null;
            while (z10) {
                int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(interfaceC18177e);
                if (iMo24451v0 == -1) {
                    z10 = false;
                } else {
                    if (iMo24451v0 != 0) {
                        throw new C10099k(iMo24451v0);
                    }
                    map = (Map) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 0, interfaceC10091cArr[0], map);
                    i10 = 1;
                }
            }
            interfaceC18338aMo24117e.mo3436c(interfaceC18177e);
            return new StoreLoc(i10, map, c18558k0);
        }

        @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
        public final InterfaceC18177e getDescriptor() {
            return descriptor;
        }

        @Override // p569bk.InterfaceC10098j
        public final void serialize(InterfaceC18341d encoder, Object obj) {
            StoreLoc value = (StoreLoc) obj;
            C19981l.m26525g(encoder, "encoder");
            C19981l.m26525g(value, "value");
            InterfaceC18177e interfaceC18177e = descriptor;
            InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
            StoreLoc.write$Self$app_fuseRelease(value, interfaceC18339bMo24118e, interfaceC18177e);
            interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.StoreLoc$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MusicApp */
    public static final class Companion {
        /* JADX INFO: renamed from: a */
        public static boolean m19380a(StoreLoc storeLoc, String key) {
            Map<String, String> map;
            Set<String> setKeySet;
            C19981l.m26525g(key, "key");
            return (storeLoc == null || (map = storeLoc.loc) == null || (setKeySet = map.keySet()) == null || !setKeySet.contains(key)) ? false : true;
        }

        public final InterfaceC10091c<StoreLoc> serializer() {
            return C15524a.f52566a;
        }
    }

    static {
        C18566o0 c18566o0 = C18566o0.f59891a;
        $childSerializers = new InterfaceC10091c[]{new C18523L(c18566o0, c18566o0)};
    }

    public /* synthetic */ StoreLoc(int i10, Map map, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.loc = null;
        } else {
            this.loc = map;
        }
    }

    public static final boolean hasValue(StoreLoc storeLoc, String str) {
        INSTANCE.getClass();
        return Companion.m19380a(storeLoc, str);
    }

    public static final /* synthetic */ void write$Self$app_fuseRelease(StoreLoc self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        if (!output.mo24452u0(serialDesc) && self.loc == null) {
            return;
        }
        output.mo3434Z(serialDesc, 0, interfaceC10091cArr[0], self.loc);
    }

    public final String getValueByKey(String key) {
        C19981l.m26525g(key, "key");
        Map<String, String> map = this.loc;
        C19981l.m26522d(map);
        if (map.containsKey(key)) {
            return this.loc.get(key);
        }
        return null;
    }

    public StoreLoc() {
    }
}
