package Sb;

import V0.AbstractC2555v;
import V0.C2558y;
import com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.ArtworkSerializer;
import com.apple.android.music.mediaapi.models.internals.Gradient;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class A2 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19330a;

    public /* synthetic */ A2(int i10) {
        this.f19330a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f19330a) {
            case 0:
                p447w1.L semantics = (p447w1.L) obj;
                kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                p447w1.H.c(semantics);
                return Unit.f62964a;
            case 1:
                ((Integer) obj).getClass();
                V.H h3 = V.c0.f23116a;
                return -1;
            case 2:
                X0.c drawWithContent = (X0.c) obj;
                kotlin.jvm.internal.l.g(drawWithContent, "$this$drawWithContent");
                drawWithContent.Z1();
                Float fValueOf = Float.valueOf(0.0f);
                long j10 = C2558y.f23304b;
                X0.e.J1(drawWithContent, AbstractC2555v.a.h(new Pair[]{new Pair(fValueOf, new C2558y(j10)), new Pair(Float.valueOf(0.85f), new C2558y(j10)), new Pair(Float.valueOf(1.0f), new C2558y(C2558y.f23310h))}, 0.0f, 0.0f, 14), 0L, 0L, 0.0f, null, null, 6, 62);
                return Unit.f62964a;
            case 3:
                return EmojiSubGroupDao.buildFinalQuery$lambda$0((String) obj);
            case 4:
                X0.e LinearProgressIndicator = (X0.e) obj;
                int i10 = LibraryComposeContentFragment.f44381U;
                kotlin.jvm.internal.l.g(LinearProgressIndicator, "$this$LinearProgressIndicator");
                return Unit.f62964a;
            case 5:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                int i11 = InternalDebugSettingsFragment.f49374l0;
                p202ja.B b10 = p202ja.B.f60375a;
                p202ja.B.b().h(p202ja.B.f60379e, bool);
                return Unit.f62964a;
            case 6:
                gk.g Json = (gk.g) obj;
                kotlin.jvm.internal.l.g(Json, "$this$Json");
                Json.f58912c = true;
                Json.f58913d = true;
                Json.f58910a = true;
                ik.e eVar = new ik.e();
                kotlin.jvm.internal.H h10 = kotlin.jvm.internal.G.f62970a;
                eVar.b(h10.b(Object.class), com.apple.android.music.utils.B0.a.f51062a);
                eVar.b(h10.b(Artwork.class), ArtworkSerializer.INSTANCE);
                eVar.b(h10.b(Gradient.class), Gradient.INSTANCE.serializer());
                Json.f58920k = eVar.a();
                return Unit.f62964a;
            case 7:
                V0.M graphicsLayer = (V0.M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.e(20);
                return Unit.f62964a;
            default:
                kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.Int");
                return new K1.j(((Integer) obj).intValue());
        }
    }
}
