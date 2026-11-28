package p170I;

import com.apple.android.music.common.C12177y;
import com.apple.android.music.common.EnumC12179z;
import com.apple.android.music.data.emoji.p584db.dao.EmojiDao_Impl;
import com.apple.mediaservices.amskit.bindings.IdMSStaticBag;
import com.apple.mediaservices.amskit.idms.IdMSBagService;
import com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt;
import dk.AbstractC18176d;
import dk.C18173a;
import dk.C18180h;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p214K1.C3082n;
import p295O1.C4294h;
import p438V0.InterfaceC6967M;
import p660gk.C18831z;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;
import p985z1.C25653K;

/* JADX INFO: renamed from: I.W0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2085W0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6751a;

    public /* synthetic */ C2085W0(int i10) {
        this.f6751a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f6751a) {
            case 0:
                return Integer.valueOf((int) ((C2134o) obj).f6875a);
            case 1:
                C18173a buildClassSerialDescriptor = (C18173a) obj;
                C19981l.m26525g(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
                AbstractC18176d.i iVar = AbstractC18176d.i.f58471a;
                buildClassSerialDescriptor.m24194a("id", C18180h.m24204a("id", iVar), (12 & 8) == 0);
                buildClassSerialDescriptor.m24194a("name", C18180h.m24204a("name", iVar), (12 & 8) == 0);
                buildClassSerialDescriptor.m24194a("created", C18180h.m24204a("created", AbstractC18176d.g.f58469a), (12 & 8) == 0);
                return Unit.f64582a;
            case 2:
                return Float.valueOf(C4294h.m6477c(((C4294h) obj).f14582a));
            case 3:
                C12177y it = (C12177y) obj;
                C19981l.m26525g(it, "it");
                EnumC12179z enumC12179z = it.f43902a;
                return enumC12179z != null ? enumC12179z.m16209p() : "null";
            case 4:
                return EmojiDao_Impl.getAllEmojis$lambda$5("SELECT * FROM emoji WHERE variation_of_emoji_id = 0", (InterfaceC21050a) obj);
            case 5:
                return IdMSBagService.getStaticBag$lambda$0((IdMSStaticBag) obj);
            case 6:
                return VerifySMSViewKt.VerifyView$lambda$7$lambda$6$lambda$5((C18831z) obj);
            case 7:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9346P(1);
                return Unit.f64582a;
            case 8:
                ((Long) obj).longValue();
                return Unit.f64582a;
            case 9:
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("DELETE FROM cached_recommendation");
                try {
                    interfaceC21052cMo24558J0.mo13839H0();
                    return Unit.f64582a;
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
            default:
                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                C3082n.a aVar = (C19981l.m26521c(obj2, Boolean.FALSE) || obj2 == null) ? null : (C3082n.a) ((InterfaceC21233l) C25653K.f88197e.f11483b).invoke(obj2);
                C19981l.m26522d(aVar);
                Object obj3 = list.get(1);
                Boolean bool = obj3 != null ? (Boolean) obj3 : null;
                C19981l.m26522d(bool);
                return new C3082n(aVar.f10003a, bool.booleanValue());
        }
    }
}
