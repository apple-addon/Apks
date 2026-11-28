package I;

import com.apple.android.music.common.C3569y;
import com.apple.android.music.common.EnumC3570z;
import com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl;
import com.apple.mediaservices.amskit.bindings.IdMSStaticBag;
import com.apple.mediaservices.amskit.idms.IdMSBagService;
import com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class W0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6686a;

    public /* synthetic */ W0(int i10) {
        this.f6686a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f6686a) {
            case 0:
                return Integer.valueOf((int) ((C1255o) obj).f6810a);
            case 1:
                p088dk.a buildClassSerialDescriptor = (p088dk.a) obj;
                kotlin.jvm.internal.l.g(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
                dk.d.i iVar = dk.d.i.f56960a;
                buildClassSerialDescriptor.a("id", p088dk.h.a("id", iVar), (12 & 8) == 0);
                buildClassSerialDescriptor.a("name", p088dk.h.a("name", iVar), (12 & 8) == 0);
                buildClassSerialDescriptor.a("created", p088dk.h.a("created", dk.d.g.f56958a), (12 & 8) == 0);
                return Unit.f62964a;
            case 2:
                return Float.valueOf(O1.h.c(((O1.h) obj).f14399a));
            case 3:
                C3569y it = (C3569y) obj;
                kotlin.jvm.internal.l.g(it, "it");
                EnumC3570z enumC3570z = it.f42696a;
                return enumC3570z != null ? enumC3570z.p() : "null";
            case 4:
                return EmojiDao_Impl.getAllEmojis$lambda$5("SELECT * FROM emoji WHERE variation_of_emoji_id = 0", (p295o5.a) obj);
            case 5:
                return IdMSBagService.getStaticBag$lambda$0((IdMSStaticBag) obj);
            case 6:
                return VerifySMSViewKt.VerifyView$lambda$7$lambda$6$lambda$5((gk.z) obj);
            case 7:
                V0.M graphicsLayer = (V0.M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.P(1);
                return Unit.f62964a;
            case 8:
                ((Long) obj).longValue();
                return Unit.f62964a;
            case 9:
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("DELETE FROM cached_recommendation");
                try {
                    cVarJ0.H0();
                    return Unit.f62964a;
                } finally {
                    cVarJ0.close();
                }
            default:
                kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                K1.n.a aVar = (kotlin.jvm.internal.l.c(obj2, Boolean.FALSE) || obj2 == null) ? null : (K1.n.a) ((p308oi.l) p507z1.K.f86280e.f11357b).invoke(obj2);
                kotlin.jvm.internal.l.d(aVar);
                Object obj3 = list.get(1);
                Boolean bool = obj3 != null ? (Boolean) obj3 : null;
                kotlin.jvm.internal.l.d(bool);
                return new K1.n(aVar.f9891a, bool.booleanValue());
        }
    }
}
