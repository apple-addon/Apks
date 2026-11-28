package I;

import H.C1151a;
import com.apple.android.music.data.emoji.db.dao.EmojiGroupDao;
import com.apple.mediaservices.amskit.metrics.LoadURLMetricsEvent;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6714a;

    public /* synthetic */ b1(int i10) {
        this.f6714a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f6714a) {
            case 0:
                U0.c cVar = (U0.c) obj;
                return new C1257p(Float.intBitsToFloat((int) (cVar.f21743a >> 32)), Float.intBitsToFloat((int) (4294967295L & cVar.f21743a)));
            case 1:
                return new K.p1(((Integer) obj).intValue());
            case 2:
                return Unit.f62964a;
            case 3:
                p079db.d it = (p079db.d) obj;
                kotlin.jvm.internal.l.g(it, "it");
                return it.f56706a;
            case 4:
                return EmojiGroupDao.buildFinalQuery$lambda$0((String) obj);
            case 5:
                p447w1.L semantics = (p447w1.L) obj;
                kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                p445vi.l<Object>[] lVarArr = p447w1.I.f80112a;
                p447w1.K<Boolean> k10 = p447w1.E.f80105a;
                p445vi.l<Object> lVar = p447w1.I.f80112a[0];
                semantics.d(k10, Boolean.TRUE);
                return Unit.f62964a;
            case 6:
                return LoadURLMetricsEvent._init_$lambda$2((LoadURLMetricsEvent) obj);
            default:
                X0.c drawWithContent = (X0.c) obj;
                kotlin.jvm.internal.l.g(drawWithContent, "$this$drawWithContent");
                float f10 = (-Float.intBitsToFloat((int) (drawWithContent.c() & 4294967295L))) * 2.0f;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (4294967295L & drawWithContent.c()));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (drawWithContent.c() >> 32));
                X0.a.b bVarE1 = drawWithContent.E1();
                long jD = bVarE1.d();
                bVarE1.a().save();
                try {
                    bVarE1.f25374a.g(0.0f, f10, fIntBitsToFloat2, fIntBitsToFloat, 1);
                    drawWithContent.Z1();
                    return Unit.f62964a;
                } finally {
                    C1151a.i(bVarE1, jD);
                }
        }
    }
}
