package I;

import Sa.C2137k;
import com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl;
import com.apple.android.music.library.fragments.C3624g;
import com.apple.mediaservices.amsuikit.modalbottomsheet.ModalDialogForBottomSheetKt;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6743a;

    public /* synthetic */ e1(int i10) {
        this.f6743a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f6743a) {
            case 0:
                long j10 = ((O1.l) obj).f14406a;
                return new C1257p((int) (j10 >> 32), (int) (j10 & 4294967295L));
            case 1:
                O4.G it = (O4.G) obj;
                kotlin.jvm.internal.l.g(it, "it");
                return Integer.valueOf(it.f14633b.f16919e);
            case 2:
                return Unit.f62964a;
            case 3:
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1");
                try {
                    boolean z10 = false;
                    if (cVarJ0.H0() && ((int) cVarJ0.n0(0)) != 0) {
                        z10 = true;
                    }
                    return Boolean.valueOf(z10);
                } finally {
                    cVarJ0.close();
                }
            case 4:
                return EmojiGroupDao_Impl.deleteAllRecord$lambda$5("DELETE FROM emoji_group", (p295o5.a) obj);
            case 5:
                return Integer.valueOf(ModalDialogForBottomSheetKt.BottomSheet$lambda$5$lambda$4(((Integer) obj).intValue()));
            case 6:
                p088dk.a buildSerialDescriptor = (p088dk.a) obj;
                kotlin.jvm.internal.l.g(buildSerialDescriptor, "$this$buildSerialDescriptor");
                buildSerialDescriptor.a("JsonPrimitive", new gk.o(new M.b(5)), (12 & 8) == 0);
                buildSerialDescriptor.a("JsonNull", new gk.o(new C3624g(2)), (12 & 8) == 0);
                buildSerialDescriptor.a("JsonLiteral", new gk.o(new L0.m(3)), (12 & 8) == 0);
                buildSerialDescriptor.a("JsonObject", new gk.o(new L0.p(5)), (12 & 8) == 0);
                buildSerialDescriptor.a("JsonArray", new gk.o(new C2137k(3)), (12 & 8) == 0);
                return Unit.f62964a;
            case 7:
                V0.M graphicsLayer = (V0.M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.v0(false);
                return Unit.f62964a;
            default:
                p447w1.H.f((p447w1.L) obj);
                return Unit.f62964a;
        }
    }
}
