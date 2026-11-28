package p170I;

import com.apple.android.music.data.emoji.p584db.dao.EmojiGroupDao;
import com.apple.mediaservices.amskit.metrics.LoadURLMetricsEvent;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p150H.C1787a;
import p212K.C3039p1;
import p419U0.C6543c;
import p478X0.C7564a;
import p478X0.InterfaceC7566c;
import p602db.C18078d;
import p803oi.InterfaceC21233l;
import p921w1.C24246E;
import p921w1.C24250I;
import p921w1.C24252K;
import p921w1.InterfaceC24253L;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: I.b1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2097b1 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6779a;

    public /* synthetic */ C2097b1(int i10) {
        this.f6779a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f6779a) {
            case 0:
                C6543c c6543c = (C6543c) obj;
                return new C2137p(Float.intBitsToFloat((int) (c6543c.f22019a >> 32)), Float.intBitsToFloat((int) (4294967295L & c6543c.f22019a)));
            case 1:
                return new C3039p1(((Integer) obj).intValue());
            case 2:
                return Unit.f64582a;
            case 3:
                C18078d it = (C18078d) obj;
                C19981l.m26525g(it, "it");
                return it.f58212a;
            case 4:
                return EmojiGroupDao.buildFinalQuery$lambda$0((String) obj);
            case 5:
                InterfaceC24253L semantics = (InterfaceC24253L) obj;
                C19981l.m26525g(semantics, "$this$semantics");
                InterfaceC23823l<Object>[] interfaceC23823lArr = C24250I.f81937a;
                C24252K<Boolean> c24252k = C24246E.f81930a;
                InterfaceC23823l<Object> interfaceC23823l = C24250I.f81937a[0];
                semantics.mo11527d(c24252k, Boolean.TRUE);
                return Unit.f64582a;
            case 6:
                return LoadURLMetricsEvent._init_$lambda$2((LoadURLMetricsEvent) obj);
            default:
                InterfaceC7566c drawWithContent = (InterfaceC7566c) obj;
                C19981l.m26525g(drawWithContent, "$this$drawWithContent");
                float f10 = (-Float.intBitsToFloat((int) (drawWithContent.mo10050c() & 4294967295L))) * 2.0f;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (4294967295L & drawWithContent.mo10050c()));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (drawWithContent.mo10050c() >> 32));
                C7564a.b bVarMo10004E1 = drawWithContent.mo10004E1();
                long jM10022d = bVarMo10004E1.m10022d();
                bVarMo10004E1.m10019a().save();
                try {
                    bVarMo10004E1.f25717a.m10032g(0.0f, f10, fIntBitsToFloat2, fIntBitsToFloat, 1);
                    drawWithContent.mo10035Z1();
                    return Unit.f64582a;
                } finally {
                    C1787a.m3023i(bVarMo10004E1, jM10022d);
                }
        }
    }
}
