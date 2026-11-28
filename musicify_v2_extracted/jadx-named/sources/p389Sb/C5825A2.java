package p389Sb;

import com.apple.android.music.data.emoji.p584db.dao.EmojiSubGroupDao;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.ArtworkSerializer;
import com.apple.android.music.mediaapi.models.internals.Gradient;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.android.music.utils.C15483B0;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p214K1.C3078j;
import p437V.C6907H;
import p437V.C6930c0;
import p438V0.AbstractC7014v;
import p438V0.C7017y;
import p438V0.InterfaceC6967M;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7568e;
import p660gk.C18812g;
import p700ik.C19251e;
import p712ja.C19367B;
import p803oi.InterfaceC21233l;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: Sb.A2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5825A2 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19577a;

    public /* synthetic */ C5825A2(int i10) {
        this.f19577a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f19577a) {
            case 0:
                InterfaceC24253L semantics = (InterfaceC24253L) obj;
                C19981l.m26525g(semantics, "$this$semantics");
                C24249H.m30463c(semantics);
                return Unit.f64582a;
            case 1:
                ((Integer) obj).getClass();
                C6907H c6907h = C6930c0.f23413a;
                return -1;
            case 2:
                InterfaceC7566c drawWithContent = (InterfaceC7566c) obj;
                C19981l.m26525g(drawWithContent, "$this$drawWithContent");
                drawWithContent.mo10035Z1();
                Float fValueOf = Float.valueOf(0.0f);
                long j10 = C7017y.f23605b;
                InterfaceC7568e.m10037J1(drawWithContent, AbstractC7014v.a.m9465h(new Pair[]{new Pair(fValueOf, new C7017y(j10)), new Pair(Float.valueOf(0.85f), new C7017y(j10)), new Pair(Float.valueOf(1.0f), new C7017y(C7017y.f23611h))}, 0.0f, 0.0f, 14), 0L, 0L, 0.0f, null, null, 6, 62);
                return Unit.f64582a;
            case 3:
                return EmojiSubGroupDao.buildFinalQuery$lambda$0((String) obj);
            case 4:
                InterfaceC7568e LinearProgressIndicator = (InterfaceC7568e) obj;
                int i10 = LibraryComposeContentFragment.f45610U;
                C19981l.m26525g(LinearProgressIndicator, "$this$LinearProgressIndicator");
                return Unit.f64582a;
            case 5:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                int i11 = InternalDebugSettingsFragment.f50743l0;
                C19367B c19367b = C19367B.f61946a;
                C19367B.m25674b().m25683h(C19367B.f61950e, bool);
                return Unit.f64582a;
            case 6:
                C18812g Json = (C18812g) obj;
                C19981l.m26525g(Json, "$this$Json");
                Json.f60472c = true;
                Json.f60473d = true;
                Json.f60470a = true;
                C19251e c19251e = new C19251e();
                C19966H c19966h = C19965G.f64588a;
                c19251e.m25609b(c19966h.mo26494b(Object.class), C15483B0.a.f52440a);
                c19251e.m25609b(c19966h.mo26494b(Artwork.class), ArtworkSerializer.INSTANCE);
                c19251e.m25609b(c19966h.mo26494b(Gradient.class), Gradient.INSTANCE.serializer());
                Json.f60480k = c19251e.m25608a();
                return Unit.f64582a;
            case 7:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9350e(20);
                return Unit.f64582a;
            default:
                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.Int");
                return new C3078j(((Integer) obj).intValue());
        }
    }
}
