package p170I;

import com.apple.android.music.data.emoji.p584db.dao.EmojiGroupDao_Impl;
import com.apple.android.music.library.fragments.C12749g;
import com.apple.mediaservices.amsuikit.modalbottomsheet.ModalDialogForBottomSheetKt;
import dk.C18173a;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p234L0.C3420m;
import p234L0.C3423p;
import p252M.C3564b;
import p295O1.C4298l;
import p298O4.C4350G;
import p388Sa.C5806k;
import p438V0.InterfaceC6967M;
import p660gk.C18820o;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: I.e1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2106e1 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6808a;

    public /* synthetic */ C2106e1(int i10) {
        this.f6808a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f6808a) {
            case 0:
                long j10 = ((C4298l) obj).f14589a;
                return new C2137p((int) (j10 >> 32), (int) (j10 & 4294967295L));
            case 1:
                C4350G it = (C4350G) obj;
                C19981l.m26525g(it, "it");
                return Integer.valueOf(it.f14820b.f17135e);
            case 2:
                return Unit.f64582a;
            case 3:
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1");
                try {
                    boolean z10 = false;
                    if (interfaceC21052cMo24558J0.mo13839H0() && ((int) interfaceC21052cMo24558J0.mo13845n0(0)) != 0) {
                        z10 = true;
                    }
                    return Boolean.valueOf(z10);
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
            case 4:
                return EmojiGroupDao_Impl.deleteAllRecord$lambda$5("DELETE FROM emoji_group", (InterfaceC21050a) obj);
            case 5:
                return Integer.valueOf(ModalDialogForBottomSheetKt.BottomSheet$lambda$5$lambda$4(((Integer) obj).intValue()));
            case 6:
                C18173a buildSerialDescriptor = (C18173a) obj;
                C19981l.m26525g(buildSerialDescriptor, "$this$buildSerialDescriptor");
                buildSerialDescriptor.m24194a("JsonPrimitive", new C18820o(new C3564b(5)), (12 & 8) == 0);
                buildSerialDescriptor.m24194a("JsonNull", new C18820o(new C12749g(2)), (12 & 8) == 0);
                buildSerialDescriptor.m24194a("JsonLiteral", new C18820o(new C3420m(3)), (12 & 8) == 0);
                buildSerialDescriptor.m24194a("JsonObject", new C18820o(new C3423p(5)), (12 & 8) == 0);
                buildSerialDescriptor.m24194a("JsonArray", new C18820o(new C5806k(3)), (12 & 8) == 0);
                return Unit.f64582a;
            case 7:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9356v0(false);
                return Unit.f64582a;
            default:
                C24249H.m30466f((InterfaceC24253L) obj);
                return Unit.f64582a;
        }
    }
}
